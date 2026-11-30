document.addEventListener("DOMContentLoaded", function () {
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
});

