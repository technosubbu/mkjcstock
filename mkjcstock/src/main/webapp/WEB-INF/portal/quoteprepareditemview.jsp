<%@page import="java.math.BigDecimal"%>
<%@page import="com.mkjcstock.utility.amount.scitonormal.NumberUtil"%>
<%@page import="java.util.*"%>
<%@page
	import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean"%>
<%@page
	import="com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<style>
.info-table th {
	width: 180px;
	background: #f4f6f9;
	font-weight: 600;
}

.table td, .table th {
	vertical-align: top;
}

.specification {
	line-height: 22px;
}

.card {
	box-shadow: none;
	border: 0;
}

.table thead th {
	text-align: center;
}

.text-right {
	text-align: right;
}

.text-center {
	text-align: center;
}
</style>

<%
String qureid = (String) request.getAttribute("upacaid");
String finalTotal="";
if (qureid == null)
	qureid = request.getParameter("upacaid");

QuotationPreparationBean headerBean = null;
List<QuotationPreparationBean> itemList = new ArrayList<>();

if (qureid != null && !qureid.trim().isEmpty()) {

	QuotationPreparationService service = new QuotationPreparationService();

	QuotationPreparationBean bean = new QuotationPreparationBean();

	bean.setQureid(qureid);

	headerBean = service.getQuotationPreparationHeader(bean);

	itemList = service.getQuotationPreparationItems(bean);

}
%>

<div class="container-fluid">

	<%
	if (headerBean != null) {
	%>

	<div class="card card-primary card-outline">

		<div class="card-header">

			<h5 class="mb-0">
				<i class="fas fa-file-alt"></i> Prepared Quotation Details
			</h5>

		</div>

		<div class="card-body">

			<table class="table table-bordered table-sm info-table">

				<tr>

					<th>Academic Year</th>

					<td><%=headerBean.getAcademicyear()%></td>

					<th>Date</th>

					<td><%=headerBean.getDatevalue() == null ? "-" : headerBean.getDatevalue()%></td>

				</tr>

				<tr>

					<th>Department</th>

					<td><%=headerBean.getDepartmenttype()%></td>

					<th>Prepared By</th>
 <%QuotationPreparationBean StaffBean = new QuotationPreparationBean();
 QuotationPreparationService serviceValue=new QuotationPreparationService();
 
 QuotationPreparationBean staffBean=serviceValue.getStaffNameValue(headerBean);
            String staffname= staffBean.getStaffname();
            %>
					<td><%=staffname%></td>

				</tr>

				<tr>

					<th>Block Name</th>

					<td><%=headerBean.getBlockname()%></td>

					<th>Floor Number</th>

					<td><%=headerBean.getFloorname()%></td>

				</tr>

				<tr>

					<th>Room Number</th>

					<td><%=headerBean.getRoomnumber()%></td>

					<th>Quotation Number</th>

					<td><%=headerBean.getQuotationno()%></td>

				</tr>

			</table>

			<br>

			<table class="table table-bordered table-hover table-striped">

				<thead class="text-dark">

					<tr>

						<th width="5%">SI</th>
						<th width="12%">Generic Item</th>
						<th width="35%">Specifications</th>
						<th width="10%">Qty.</th>
						<th width="12%">Unit Price</th>
						<th width="13%">Amount</th>
						<th width="13%">Action</th>
					</tr>

				</thead>

				<tbody>

					<%
					int sl = 1;

					double grand = 0;

					for (QuotationPreparationBean b : itemList) {

						double amt = 0;

						try {

							amt = Double.parseDouble(b.getTotalamount().replace("Rs.", "").replace(",", "").trim());

						} catch (Exception e) {
						}

						grand += amt;
						finalTotal=NumberUtil.toRsString(new BigDecimal(grand));
					%>

					<tr>

						<td class="text-center"><%=sl++%></td>

						<td><strong><%=b.getGenitemname()%></strong></td>

						<%-- <td class="specification"><%=b.getGenitemproperty() == null ? "-" : b.getGenitemproperty().replace(",", "<br>")%></td> --%>
						<td class="specification"><%=b.getGenitemproperty() == null ? "-" : b.getGenitemproperty()%></td>
						<td class="text-center"><%=b.getTotalquantity()%></td>

						<td class="text-right"><%=b.getUnitprice()%></td>

						<td class="text-right"><%=b.getTotalamount()%></td>
					<td class="text-right">
					<button class="btn btn-warning" id="<%=b.getQupreid()%>"
								onclick="delalreadyprepitem(this.id)">
								<i class="fas fa-times"></i> delete
							</button>
					</td>
					</tr>

					<%
}
%>

				</tbody>

				<tfoot>

					<tr>

						<th colspan="5" class="text-right">Grand Total</th>

						<th class="text-right"><%= finalTotal%>

						</th>

					</tr>

				</tfoot>

			</table>

		</div>

	</div>

	<%
	} else {
	%>

	<div class="alert alert-warning">

		<b>No quotation preparation found.</b> <br> Qureid :
		<%=qureid%>

	</div>

	<%
}
%>

</div>