/*document.addEventListener("DOMContentLoaded", function () {
    var printButton = document.getElementById("printBillButton");
    if (printButton) {
        printButton.addEventListener("click", function () {
            window.print();
        });
    }
});

document.addEventListener("DOMContentLoaded", function () {
    var printButton = document.getElementById("thermalprintBillButton");
    if (printButton) {
        printButton.addEventListener("click", function () {
            window.focus();
            window.print();
        });
    }
});*/

window.addEventListener("load", function () {
    var urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get("autoprint") === "true") {
        setTimeout(function () {
            window.focus();
            window.print();
            window.onafterprint = function () {
                window.close();
            };
        }, 500);
    }
});

