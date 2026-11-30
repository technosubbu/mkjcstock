<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%String acadIdParam = (String) request.getAttribute("upacaid");
if (acadIdParam != null && !acadIdParam.trim().isEmpty()) {
	try {
		ItemBean searchBean = new ItemBean();
		searchBean.setBillno(acadIdParam.trim());
		CanteenItemTypeService service = new CanteenItemTypeService();
		List<ItemBean> cb = service.getPermaBillEntryDetails(searchBean);
		if (cb != null && !cb.isEmpty()) {
	ItemBean billDetails = cb.get(0);
%>
<div class="modal-body" id="actualModalFormContent">
	<input type="hidden" name="depid" id="udepid" value="<%=acadIdParam%>" />
	<div class="row">
		<div class="col-4">
			<div class="form-group">
				<label for="udatevalue">Date Value</label> <input type="text"
					class="form-control" id="udatevalue" name="udatevalue"
					value="<%=billDetails.getDatevalue()%>" readonly
					style="font-weight: bold; font-size: 15px;">
			</div>
		</div>
		<div class="col-4">
			<div class="form-group">
				<label for="ubillno">Bill Number</label> <input type="text"
					class="form-control" id="ubillno" name="ubillno"
					value="Bill No._<%=billDetails.getBillno()%>" readonly
					style="font-weight: bold; font-size: 15px;">
			</div>
		</div>
		<div class="col-4">
			<div class="form-group">
				<label for="utotqty">Total Quantity</label> <input type="text"
					class="form-control" id="utotqty" name="utotqty"
					value="<%=billDetails.getItemquantity()%>" readonly
					style="font-weight: bold; font-size: 15px;">
			</div>
		</div>
	</div>
	<div class="row">
		<div class="col-4">
			<div class="form-group">
				<label for="utotamount">Total Amount (Rs.)</label> <input
					type="text" class="form-control" id="utotamount" name="utotamount"
					value="<%=billDetails.getTotalsaleprice()%>" readonly
					style="font-weight: bold; font-size: 15px;">
			</div>
		</div>
		<div class="col-4">
			<div class="form-group">
				<label for="urecamount">Received (Rs.)</label> <input type="text"
					class="form-control" id="urecamount" name="urecamount"
					style="color: green; font-size: 15px; font-weight: bold;" value=""
					onkeyup="calculateBalanceAmount()">
			</div>
		</div>
		<div class="col-4">
			<div class="form-group">
				<label for="ubalamount">Balance (Rs.)</label> <input type="text"
					class="form-control" id="ubalamount" name="ubalamount" readonly
					style="font-weight: bold; font-size: 15px; color: red;" value="">
			</div>
		</div>
	</div>
	<div class="row">
		<div class="col-12">
			<div class="form-group">
				<label for="setdescription">DESCRIPTION</label>
				<textarea class="form-control" rows="8" id="setdescription"
					name="setdescription" maxlength="254"
					title="Enter Item description" required>DESCRIPTION</textarea>
			</div>
		</div>
	</div>
	<%} else {%>
	<div class="alert alert-warning">No bill details found.</div>
	<%}} catch (Exception e) {
		application.log("Error fetching canteen bill details", e); %>
	<div class="alert alert-danger">Unable to load details.</div>
	<%	}	}	%>
</div>