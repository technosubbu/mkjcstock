

document.addEventListener("DOMContentLoaded", function () {
    var printButton = document.getElementById("thermalprintBillButton");
    if (printButton) {
        printButton.addEventListener("click", function () {
            window.focus();
            window.print();
        });
    }
});

