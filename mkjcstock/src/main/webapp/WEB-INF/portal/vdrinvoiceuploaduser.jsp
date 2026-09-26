<%@page import="com.mkjcstock.bean.generalbean.GeneralBean"%>
<%@page import="com.mkjcstock.service.general.activeservice.GeneralService"%>
<%@page
	import="com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean"%>
<%@page
	import="com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService"%>
<%@page
	import="com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean"%>
<%@page
	import="com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService"%>
<%@page
	import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean"%>
<%@page
	import="com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService"%>
<%@page
	import="com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService"%>
<%@page
	import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page
	import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>
<%@page import="jakarta.servlet.*"%>
<%@page import="jakarta.servlet.http.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Vendor Invoice Upload</title>
<link rel="stylesheet" href="assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/responsive.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/sansuriya.css">
<style>
.autocomplete-item {
	padding: 6px;
	cursor: pointer;
}

.autocomplete-item:hover, .autocomplete-item.active {
	background: #efefef;
}

table {
	width: 100% !important;
	table-layout: fixed;
	font-size: 12px;
}

.btn-xxs {
	padding: 1px 4px;
	font-size: 10px;
	line-height: 1;
	border-radius: 2px;
}

.table td {
	padding: .15rem .3rem !important;
}

/* Header */
.table-head-fixed thead th {
	position: sticky;
	top: 0;
	z-index: 20;
	font-size: 12px;
	font-weight: 600;
	text-transform: uppercase;
}

/* Hover */
.table-hover tbody tr:hover {
	background: #fff3cd;
}

/* Item Name */
.item-name {
	color: #0d6efd;
	font-weight: 600;
}

/* Quantity */
.qty {
	color: #6c757d;
}

/* Price */
.price {
	color: #17a2b8;
}

/* Amount */
.amount {
	color: #28a745;
	font-weight: bold;
}

/* Specifications box */
.spec-box {
	background: #f4f6f9;
	border-left: 4px solid #17a2b8;
	border-radius: 4px;
	padding: 6px 10px;
	font-size: 14px;
}

.spec-box strong {
	color: #343a40;
}

/* Edit button */
.btn-edit {
	background: #17a2b8;
	border-color: #17a2b8;
}

/* Delete button */
.btn-delete {
	background: #dc3545;
	border-color: #dc3545;
}

.table-head-fixed thead th {
	background: #fff;
	color: #000 !important;
}

#specification .badge {
	white-space: normal;
	word-break: break-word;
	line-height: 2;
}
</style>
</head>

<body>
	<%
	if ((session.getAttribute("username")) != null) {
	%>
	<%
	String user = (String) session.getAttribute("username");
	/* out.println(user); */
	String userName = null;
	String sessionID = null;
	Cookie[] cookies = request.getCookies();
	if (cookies != null) {
		for (Cookie cookie : cookies) {
			if (cookie.getName().equals("username"))
		userName = cookie.getValue();
			if (cookie.getName().equals("JSESSIONID"))
		sessionID = cookie.getValue();
		}
	}
	%>
	<%
	String datevalue = (String) (request.getAttribute("udatevalue") != null
			? request.getAttribute("udatevalue")
			: request.getSession().getAttribute("default_datevalue"));
	String ucusdetails = (String) (request.getAttribute("ucusdetails") != null
			? request.getAttribute("ucusdetails")
			: request.getSession().getAttribute("default_custid"));
	String ucusdetailsname = (String) (request.getAttribute("ucusdetailsname") != null
			? request.getAttribute("ucusdetailsname")
			: request.getSession().getAttribute("default_custname"));
	String gstbillno = (String) (request.getAttribute("gstbillno") != null
			? request.getAttribute("gstbillno")
			: request.getSession().getAttribute("default_billno"));
	String cgst = (String) (request.getAttribute("cgst") != null
			? request.getAttribute("cgst")
			: request.getSession().getAttribute("default_cgst"));
	String sgst = (String) (request.getAttribute("sgst") != null
			? request.getAttribute("sgst")
			: request.getSession().getAttribute("default_sgst"));

	String getdatevalue = (datevalue == null) ? "not set" : datevalue;
	String getucusdetails = (ucusdetails == null) ? "not set" : ucusdetails;
	String getucusdetailsname = (ucusdetailsname == null) ? "not set" : ucusdetailsname;
	String getgstbillno = (gstbillno == null) ? "not set" : gstbillno;
	String getcgst = (cgst == null) ? "not set" : cgst;
	String getsgst = (sgst == null) ? "not set" : sgst;
	String message = "";
	String errormessage = "";
	String umessage = "";
	String delmessage = "";
	String successMessage = "";
	String errorMessage = "";
	String getdelmessage = "";
	String geterror = request.getParameter("error");
	String getmessage = request.getParameter("message");
	String updatemessage = request.getParameter("updatemess");

	successMessage = (String) session.getAttribute("successMessage");
	errorMessage = (String) session.getAttribute("errorMessage");
	getdelmessage = (String) session.getAttribute("delmessage");

	if (successMessage != null) {
		message = successMessage;
		session.removeAttribute("successMessage");
	}
	if (errorMessage != null) {
		errormessage = errorMessage;
		session.removeAttribute("errorMessage");
	}

	if (getdelmessage != null) {
		delmessage = getdelmessage;
		session.removeAttribute("delmessage");
	}
	%>


	<%
	if (message != "") {
	%>
	<div class="alert alert-success" id="success-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Success! </strong>
		<%=message%>
	</div>
	<%
	}
	%>

	<%
	if (errormessage != "") {
	%>
	<div class="alert alert-warning" id="warning-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Warning! </strong>
		<%=errormessage%>
	</div>
	<%
	}
	%>

	<%
	if (umessage != "") {
	%>
	<div class="alert alert-info" id="info-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=umessage%>
	</div>
	<%
	}
	%>

	<%
	if (delmessage != "") {
	%>
	<div class="alert alert-danger" id="danger-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=delmessage%>
	</div>
	<%
	}
	%>
	<div class="row">
		<div class="col-12">
			<div class="card">
				<div class="card-header">
					<h3 class="card-title">
						<b>Upload Vendor's invoice</b>
					</h3>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="viewinvoicedetalfileuser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>View Invoices</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="vdrinvcfilereaderuser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>Invoice
									Reader</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="editvdrinvdetailsuser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b> Edit Invoice</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="invoiceexpenditureuser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b> Expense</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="itemmodelphotouser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b> Upload Model Photo</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="invoicewarrantdtluser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b> Warranty</b>
							</button>
						</div>
					</div>
					
			 	</div>
			</div>
		</div>

	</div>
	<div class="row">

		<div class="col-12">
			<!--    <div class="col-md-6 mx-auto"> -->
			<div class="card card-primary" id="billentrycard">
				<div class="card-header">
					<h3 class="card-title">Vendor Invoice Details</h3>
					<!-- /.modal-content -->
				</div>
				<!-- /.card-header -->
				<div class="card-body table-responsive">
					<form autocomplete="off">

						<div class="card col-12">
							<div class="card-body">
								<div class="row">

									<div class="col-2">
										<div class="form-group">
											<label for="pracayr">Academic Year<span>**</span></label> <select
												class="form-control" id="pracayr" name="pracayr">
												<option value="">Select Any One</option>
												<%
												AcademicYearService acaYearService = new AcademicYearService();
												AcademicYearBean rbean = new AcademicYearBean();
												String activestatus = "active";
												List<AcademicYearBean> rlistBean = acaYearService.getStatusBasedAcademicYearList(activestatus);
												Iterator<AcademicYearBean> racairb = rlistBean.listIterator();
												while (racairb.hasNext()) {
													AcademicYearBean sbd = new AcademicYearBean();
													sbd = (AcademicYearBean) racairb.next();
												%>
												<option value="<%=sbd.getAcadid()%>"><%=sbd.getAcademicyear()%></option>
												<%
												}
												%>
											</select>
										</div>
									</div>

									<div class="col-4">
										<div class="form-group">
											<label for="prltgetdept">Departments</label> <select
												class="form-control getdepquotpricltuplduser" id="prltgetdept"
												name="prltgetdept" required>
												<option value="">Select Any One</option>
												<%
												String sessionUser = (String) session.getAttribute("username");
												if (sessionUser != null && !sessionUser.trim().isEmpty()) {
													GeneralService depservice = new GeneralService();
													GeneralBean dbean = depservice.getActiveDepid(sessionUser);
													if (dbean != null && dbean.getDepid() != null) {
												%>
												<option value="<%=dbean.getDepid()%>"><%=dbean.getDepcode()%>
													--
													<%=dbean.getDepartmentname()%></option>
												<%
												} else {
												%>
												<option value="">No active department found</option>
												<%
												}
												} 
												else {
												%>
												<option value="">Session expired. Please log in
													again.</option>
												<%}%>
											</select>
										</div>
									</div>

									<div class="col-2">
										<div class="form-group">
											<label for="pllqouteno">Quotation No.</label> <select
												class="form-control getinvnoincr" id="pllqouteno"
												name="pllqouteno" required>
												<option value="">Select Any One</option>
											</select>
										</div>
									</div>

									<div class="col-4">
										<label for="prllvendorlist">Vendor List</label> <select
											class="form-control getvdrphotodetailsuser" id="prllvendorlist"
											name="prllvendorlist" required>
											<option value="">Select Any One</option>
											<%
											VendorProfileService vdrService = new VendorProfileService();
											VendorProfileBean vBean = new VendorProfileBean();
											List<VendorProfileBean> vdrBean = vdrService.getFilterBasedBusinessNameList(vBean);
											Iterator<VendorProfileBean> vdrItrBean = vdrBean.listIterator();
											while (vdrItrBean.hasNext()) {
												VendorProfileBean sbd = new VendorProfileBean();
												sbd = (VendorProfileBean) vdrItrBean.next();
											%>
											<option value="<%=sbd.getVdrid()%>">
												<%=sbd.getBusinessname()%>
											</option>
											<%
											}
											%>

										</select>
									</div>

								</div>
							</div>
						</div>
					</form>
					<div class="row">

						<div class="col-6">
							<div class="card card-primary">
								<div class="card-header">
									<b>Attachment</b>
								</div>
								<div class="card-body">

									<div class="row">

										<div class="col-6">
											<div class="form-group p-0 ginvno">
												<label for="ginvno">Invoice Number (MKJC)</label> <input
													type="text" class="form-control" id="ginvno" name="ginvno"
													style="font-weight: bold; color: red; font-size: 24px;"
													readonly value="">
											</div>
										</div>
										<div class="col-6">
											<div class="form-group">
												<label for="qattachment">Attachment (PDF Only)<span>**</span></label>
												<div class="input-group">

													<input type="file" class="form-control pdf-only-input"
														id="qattachment" name="qattachment" accept=".pdf" required>
												</div>

											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="col-6">
							<div class="card card-info">
								<div class="card-header">
									<b>Vendor Personal Information</b>
								</div>
								<div class="card-body">
									<div class="row">
										<div class="col-4">
											<div id="photoget1">
												<img src="default-user.jpg" alt="Business Logo">
											</div>
										</div>

										<div class="form-group col-8">
											<label for="gbusiname">Business Name</label>
											<div id="gbusiname"></div>
										</div>
									</div>
									<div class="row">
										<div class="col-6">
											<div class="form-group">
												<label for="gplgstno">GST No.</label>
												<div id="gplgstno"></div>
											</div>
										</div>
										<div class="6">
											<div class="form-group">
												<label for="gconpern">Contact No. (Contact Person)</label>
												<div id="gconpern"></div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-12">
							<div class="card card-primary">
								<div class="card-header">
									<b>Invoice View</b>
								</div>
								<div class="card-body table-responsive p-0">
									<table id="dataTable"
										class="table table-head-fixed table-hover text-nowrap"
										class="display" style="width: 100%">
										<thead>
											<tr>
												<th width="5%">SI. NO.</th>
												<th width="10%">MKJC INVOICE NO.</th>
												<th width="40%">VENDOR NAME</th>
												<th width="10%">ATTACHMENT</th>
												<th width="10%">USER NAME</th>
												<th width="25%">ACTION (attachments)</th>
											</tr>
										</thead>
										<tbody id="tbodyid">
											<tr  class="empty">
												<td colspan="6">No Records Found</td>
											</tr>
										</tbody>
									</table>
									<div class="modal fade" id="pdfModal" tabindex="-1"
										role="dialog">
										<div class="modal-dialog modal-xl" role="document">
											<div class="modal-content">
												<div class="modal-header">
													<h5 class="modal-title">Attachment</h5>
													<button type="button" class="close" data-dismiss="modal">
														<span>&times;</span>
													</button>
												</div>
												<div class="modal-body">
													<iframe id="pdfFrame"
														style="width: 100%; height: 600px; border: none;">
													</iframe>
												</div>
												<div class="modal-footer">
													<button type="button" class="btn btn-secondary"
														data-dismiss="modal">Close</button>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="card-footer justify-content-between">
					<!-- <button type="button" class="btn btn-default">Close</button> -->
					<input type="submit" class="btn btn-success ml-8"
						value="Attach File" onclick="addinvfileattachuser()">
				</div>
			</div>

		</div>

	</div>

	<div id="updatestaffphoto-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Change the Vendor's Invoice</h4>
						<%-- Changed from "Update Department" --%>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body" id="updateusercontent"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Update"
							onclick="changvdrinvfileuser()">
					</div>
				 </form>
			</div>
		</div>
	</div>
	<%
	} else {

	HttpSession session1 = request.getSession();
	session1.removeAttribute("username");

	session1.invalidate();
	response.sendRedirect(request.getContextPath() + "/index.html");

	}
	%>

</body>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
	type="text/javascript"></script>

<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>
<script>
	var contextPathValue = "${pageContext.request.contextPath}";
</script>

</html>