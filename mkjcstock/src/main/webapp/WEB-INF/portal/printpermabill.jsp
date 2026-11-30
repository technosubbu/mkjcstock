<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="java.util.List"%>
<%@page import="java.math.BigDecimal"%>
<%String billno = request.getParameter("billno");
ItemBean bill = null;
List<ItemBean> billList = null;
BigDecimal grandTotal = BigDecimal.ZERO;
if (billno != null && !billno.trim().isEmpty()) {
    ItemBean searchBean = new ItemBean();
    searchBean.setBillno(billno);
    CanteenItemTypeService service = new CanteenItemTypeService();
    billList = service.getPermaBillFullEntryDetails(searchBean);
    if (billList != null && !billList.isEmpty()) {
        bill = billList.get(0);
        for (ItemBean item : billList) {

            if (item.getTotalsaleprice() != null) {

                grandTotal = grandTotal.add(
                    new BigDecimal(item.getTotalsaleprice())
                );

            }
        }
    }
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>MKJC Canteen Bill</title>
    <meta charset="UTF-8">
    <link rel="stylesheet"
        href="<%=request.getContextPath()%>/assets/css/printpermabill.css">
    <script defer
        src="<%=request.getContextPath()%>/assets/js/printpermabill.js">
    </script>
</head>
<body>
<% if (bill != null) { %>
<div class="bill-container">
    <!-- Institution Header -->
    <div class="institution-header">
        <h2 class="institution-name">MKJC</h2>
        <h3 class="institution-subtitle">CANTEEN BILL</h3>
    </div>
    <!-- Bill Information -->
    <div class="bill-info">
        <div class="bill-info-left">
            <p>
                <strong>Bill Number:</strong>
                <%=bill.getBillno()%>
            </p>
            <p>
                <strong>Bill Date:</strong>
                <%=bill.getDatevalue()%>
            </p>
        </div>

        <%-- <div class="bill-info-right">

            <p>
                <strong>Status:</strong>
                <%=bill.getStatus()%>
            </p>

        </div> --%>

    </div>


    <!-- Bill Title -->

    <div class="bill-title">
        BILL DETAILS
    </div>


    <!-- Individual Item Details -->

    <table class="bill-table">

        <thead>

            <tr>

                <th class="sl-column">Sl.No</th>

                <th>Item Description</th>

                <th class="amount-column">
                    Unit Price (Rs.)
                </th>

                <th class="amount-column">
                    Amount (Rs.)
                </th>

            </tr>

        </thead>

        <tbody>

            <%
            int sno = 1;

            for (ItemBean item : billList) {
            %>

            <tr>

                <td class="text-center">
                    <%=sno++%>
                </td>

                <td>
                    <%=item.getItemname() != null ?
                        item.getItemname() : "-"%>
                </td>

                <td class="text-right">
                    <%=item.getItemquantity()%>
                </td>

                <td class="text-right">
                    <%=item.getTotalsaleprice()%>
                </td>

            </tr>

            <%
            }
            %>

        </tbody>

    </table>


    <!-- Amount Summary -->

    <table class="amount-section">

        <tr>

            <td>Total Number of Items</td>

            <td class="text-right">
                <%=billList.size()%>
            </td>

        </tr>

        <tr class="total-row">

            <td>Grand Total</td>

            <td class="text-right">
                Rs. <%=grandTotal.setScale(2,
                    java.math.RoundingMode.HALF_UP)%>
            </td>

        </tr>

    </table>


    <!-- Signature Section -->

    <!-- <div class="signature-section">

        <div class="signature-line">
            Customer Signature
        </div>

        <div class="signature-line">
            Authorized Signature
        </div>

    </div> -->


    <!-- Thank You -->

    <div class="thank-you">

        <strong>Thank You! Visit Again.</strong>

        <p>Have a Nice Day!</p>

    </div>

</div>


<!-- Print Button -->

<div class="no-print">

    <button type="button"
        class="btn-print"
        id="printBillButton">

        PRINT BILL

    </button>

</div>


<% } else { %>

<div class="bill-container">
    <h3 class="not-found">
        Bill details not found.
    </h3>
</div>
<% } %>
</body>
</html>