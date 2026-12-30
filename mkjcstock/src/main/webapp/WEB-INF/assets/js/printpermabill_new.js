const SERVICE_UUID =
    "0000ff00-0000-1000-8000-00805f9b34fb";

const WRITE_UUID =
    "0000ff02-0000-1000-8000-00805f9b34fb";

let tvsPrinter = null;
let tvsCharacteristic = null;
let tvsServer = null;
let printingInProgress = false;
// Connect to TVS printer
async function connectTVSPrinter() {

    if (!navigator.bluetooth) {
        throw new Error(
            "Web Bluetooth unavailable. Please use supported Android Chrome."
        );
    }

    // First-time printer selection
    if (!tvsPrinter) {

        tvsPrinter = await navigator.bluetooth.requestDevice({

            filters: [
                {
                    namePrefix: "RP3230ABW"
                }
            ],

            optionalServices: [
                SERVICE_UUID
            ]

        });

        tvsPrinter.addEventListener(
            "gattserverdisconnected",
            function () {

                tvsCharacteristic = null;
                tvsServer = null;

                console.log("TVS printer disconnected");

            }
        );
    }

    // Reconnect if disconnected

    if (!tvsPrinter.gatt.connected) {

        tvsServer = await tvsPrinter.gatt.connect();

    } else {

        tvsServer = tvsPrinter.gatt;

    }

    const service =
        await tvsServer.getPrimaryService(SERVICE_UUID);

    tvsCharacteristic =
        await service.getCharacteristic(WRITE_UUID);

    console.log(
        "TVS Printer Connected:",
        tvsPrinter.name
    );

    return true;
}


// Send ESC/POS receipt bytes

async function sendTVSReceipt(bytes) {

    if (!tvsPrinter || !tvsPrinter.gatt.connected) {

        await connectTVSPrinter();

    }

    const characteristic = tvsCharacteristic;

    if (!characteristic) {
        throw new Error("Printer characteristic unavailable.");
    }

    const supportsWrite =
        characteristic.properties.write;

    const supportsWriteWithoutResponse =
        characteristic.properties.writeWithoutResponse;

    if (!supportsWrite && !supportsWriteWithoutResponse) {
        throw new Error("Printer does not support writing.");
    }

    const chunkSize = Math.min(
        180,
        characteristic.maxWriteValueLength || 20
    );

    for (let i = 0; i < bytes.length; i += chunkSize) {

        const chunk = bytes.slice(i, i + chunkSize);

        if (supportsWrite) {

            await characteristic.writeValueWithResponse(chunk);

        } else {

            await characteristic.writeValueWithoutResponse(chunk);

            // Allow printer time to receive BLE data
            await new Promise(resolve =>
                setTimeout(resolve, 15)
            );

        }

    }
}


// Main instant printing function

async function instantPrintBill(billno) {

    if (printingInProgress) {
        alert("Another bill is currently printing.");
        return;
    }

    printingInProgress = true;

    try {

        console.log("Printing bill:", billno);

        // Connect first while user click permission is active
        await connectTVSPrinter();

        // Fetch raw ESC/POS data from servlet

        const response = await fetch(
            contextPath +
            "/PrintThermalCanteenBill?billno=" +
            encodeURIComponent(billno)
        );

        if (!response.ok) {

            throw new Error(
                "Bill retrieval failed. HTTP " + response.status
            );

        }

        const bytes = new Uint8Array(
            await response.arrayBuffer()
        );

        if (bytes.length === 0) {
            throw new Error("Empty receipt data.");
        }

        console.log(
            "Receipt bytes:",
            bytes.length
        );

        // Direct Bluetooth printing

        await sendTVSReceipt(bytes);

        console.log("Bill printed successfully:", billno);

        alert("Bill printed successfully!");

    } catch (error) {

        console.error("TVS Printing Error:", error);

        alert("Print failed: " + error.message);

    } finally {

        printingInProgress = false;

    }

}
