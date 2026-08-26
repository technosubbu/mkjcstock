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
						<b>Vendor Invoice's reader</b>
					</h3>
					<div class="card-tools">
						<div class="col">
							<button type="reset" id="invoicuplod" class="btn btn-dark ml-2">
								<i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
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
												class="form-control getdepquotpricltupld" id="prltgetdept"
												name="prltgetdept" required>
												<option value="">Select Any One</option>
												<%
												DepartmentSettingsService depService = new DepartmentSettingsService();
												DepartmentSettingsBean dBean = new DepartmentSettingsBean();
												List<DepartmentSettingsBean> dListBean = depService.getFilterBasedDepartmentNameList(dBean);
												Iterator<DepartmentSettingsBean> dItrBean = dListBean.listIterator();
												while (dItrBean.hasNext()) {
													DepartmentSettingsBean sbd = new DepartmentSettingsBean();
													sbd = (DepartmentSettingsBean) dItrBean.next();
												%>
												<option value="<%=sbd.getDepid()%>">
													<%=sbd.getDepcode()%> --
													<%=sbd.getDepartmentname()%>
												</option>
												<%
												}
												%>
											</select>
										</div>
									</div>

									<div class="col-2">
										<div class="form-group">
											<label for="pllqouteno">Quotation No.</label> <select
												class="form-control getquotbasitemname" id="pllqouteno"
												name="pllqouteno" required>
												<option value="">Select Any One</option>
											</select>
										</div>
									</div>

									<div class="col-4">
										<label for="plgenitemva">Generic Item Name</label> <select
											class="form-control getgenitembasedprop" id="plgenitemva"
											name="plgenitemva" required>
											<option value="">Select Any One</option>

										</select>
									</div>
								</div>
							</div>
						</div>
					</form>
					<div class="row">

						<div class="col-7">
							<div class="card card-primary">
								<div class="card-header">
									<b>Attachment</b>
								</div>
								<div class="card-body">

									<div class="row">

										<div class="col-4">
											<div class="form-group p-0">

												<input type="hidden" id="hfilename" name="hfilename"
													value=""> <label for="getinvoiceno">Invoice
													Number (MKJC)</label> <input type="text" class="form-control"
													id="getinvoiceno" name="getinvoiceno"
													style="font-weight: bold; color: red; font-size: 18px;"
													readonly value="">
											</div>
										</div>
										<div class="col-8">
											<div class="form-group">
												<label for="vendname">Vendor Name</label> <input type="text"
													class="form-control" id="vendname" name="vendname" readonly
													value="">
											</div>
										</div>
									</div>

									
				<div class="row">
										<iframe id="pdfFrame"
											style="width: 100%; height: 600px; border: none;"></iframe>

									</div> 


								</div>
							</div>
						</div>

						<div class="col-5">
							<div class="card card-info">
								<div class="card-header">
									<b>Vendor Personal Information</b>
									
								</div>
								<div class="card-body">
									<div class="row">
										<div class="col-12">
											<div class="card collapsed-card" id="pricingdetails">
												<div class="card-header">
													<div class="card-title">Pricing Details - (Step - 1)</div>

													<div class="card-tools">
														<button type="button" class="btn btn-tool"
															data-card-widget="maximize">
															<i class="fas fa-expand"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="collapse">
															<i class="fas fa-plus"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="remove">
															<i class="fas fa-times"></i>
														</button>
													</div>
												</div>

												<div class="card-body" id="invoiceContainer">
													<!-- Properties will be loaded here -->
												</div>
												<div class="card-footer">
													<input type="submit" class="btn btn-success ml-8"
														value="Add Rate Details" onclick="addinvoicdetails()">
												</div>
											</div>
										</div>
									</div>

									<div class="row">

										<div class="col-12">
											<div class="card collapsed-card" id="specdetails">
												<div class="card-header">
													<div class="card-title">Item Specification - (Step -
														2)</div>
													<div class="card-tools">

														<button type="button" class="btn btn-tool"
															data-card-widget="maximize">
															<i class="fas fa-expand"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="collapse">
															<i class="fas fa-plus"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="remove">
															<i class="fas fa-times"></i>
														</button>
													</div>
												</div>

												<div class="card-body" id="propertyContainer">
													<!-- Properties will be loaded here -->
												</div>
												<div class="card-footer">
													<input type="submit" class="btn btn-success ml-8"
														value="Add Specification" onclick="addvdrinvpropdetails()">
												</div>
											</div>
										</div>

									</div>

									<div class="row">
										<div class="col-12">
											<div class="card collapsed-card" id="serialnodetails">
												<div class="card-header">
													<div class="card-title">Generic Item Serial Nos. (comma Separated) - (Step - 3)</div>

													<div class="card-tools">

														<button type="button" class="btn btn-tool"
															data-card-widget="maximize">
															<i class="fas fa-expand"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="collapse">
															<i class="fas fa-plus"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="remove">
															<i class="fas fa-times"></i>
														</button>
													</div>
												</div>
												<div class="card-body" id="serialnoContainer">
													<div class="card-body">
														<label for="serialNos">Serial Nos.</label>
														<textarea id="serialNos" class="form-control" rows="5"
															placeholder="Serial Numbers (comma separated)"></textarea>
													</div>
												</div>
												<div class="card-footer">
													<input type="submit" class="btn btn-success ml-8"
														value="Add Serial Nos." onclick="addserialnos()">
												</div>
											</div>
										</div>
									</div>

									<div class="row">
										<div class="col-12">
											<div class="card collapsed-card" id="invinfodetails">
												<div class="card-header">
													<div class="card-title">Invoice Informations - (Step - 4)</div>
													<div class="card-tools">
														<button type="button" class="btn btn-tool"
															data-card-widget="maximize">
															<i class="fas fa-expand"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="collapse">
															<i class="fas fa-plus"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="remove">
															<i class="fas fa-times"></i>
														</button>
													</div>
												</div>
												<div class="card-body" id="serialnoContainer">
													<div class="card-body">
														<div class="row">
															<div class="col-6">
																<div class="form-group">
																	<label for="vdrinvoiceno">VENDOR's INVOICE NO.<span>**</span></label>
																	<input type="text" class="form-control"
																		id="vdrinvoiceno" name="vdrinvoiceno"
																		placeholder="Invoice's Number as it is"
																		maxlength="299" title="INVOICE NUMBER OF THE INVOICE"
																		required value="">
																</div>
															</div>
															<div class="col-6">
																<div class="form-group">
																	<label for="vdrinvoicedate">INVOICE's DATE<span>**</span></label>
																	<input type="date" class="form-control"
																		id="vdrinvoicedate" name="vdrinvoicedate"
																		title="INVOICE DATE" required value="">
																</div>
															</div>
														</div>
														<div class="row">
															<div class="col-6">
																<div class="form-group">
																	<label for="invtotalquantity">GRAND TOT. QTY.<span>**</span></label>
																	<input type="text" class="form-control"
																		id="invtotalquantity" name="invtotalquantity"
																		placeholder="180 kg or 20 nos or 200 l"
																		maxlength="299" title="Total Quantity" required
																		value="">
																</div>
															</div>
															<div class="col-6">
																<div class="form-group">
																	<label for="grtotamount">GRAND TOT. AMT<span>**</span></label>
																	<input type="text" class="form-control user-amount"
																		id="grtotamount" name="grtotamount"
																		placeholder="Invoice's Grand Total Amount as it is"
																		maxlength="299" title="Grand Total Amount" required
																		style="color:red;font-weight: bold;"
																		value="">
																</div>
															</div>
														</div>
													</div>
												</div>
												<div class="card-footer">
													<input type="submit" class="btn btn-success ml-8"
														value="Add Invoice Info." onclick="addinvoiceinfos()">
												</div>
											</div>
										</div>
									</div>
									
									<div class="row">
										<div class="col-12">
											<div class="card collapsed-card" id="specserialnodetails">
												<div class="card-header">
													<div class="card-title">Generic Item Specifications Serial Nos. (comma Separated) - (Step - 5)</div>

													<div class="card-tools">

														<button type="button" class="btn btn-tool"
															data-card-widget="maximize">
															<i class="fas fa-expand"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="collapse">
															<i class="fas fa-plus"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="remove">
															<i class="fas fa-times"></i>
														</button>
													</div>
												</div>
												<div class="card-body" id="specserialnoContainer">
												
												<div class="form-group">
													<label for="itemsepcs">Generic Item Specifications</label>
														<select class="form-control genitemspecs" id="itemsepcs" name="itemsepcs">
        												<option value="">Select Any One</option>
        												</select>
												</div>
												<div class="form-group">
													<label for="specserialNos">Serial Nos.</label>
														<textarea id="specserialNos" class="form-control" rows="5"
															placeholder="Serial Numbers (comma separated)"></textarea>
													</div>
												</div>
												<div class="card-footer">
													<input type="submit" class="btn btn-success ml-8"
														value="Add Serial Nos." onclick="addgenitemproperserialnos()">
												</div>
											</div>
										</div>
									</div>
									
									<div class="row">
										<div class="col-12">
											<div class="card collapsed-card" id="specpricingdetails">
												<div class="card-header">
													<div class="card-title">Item Specification Pricing Details - (Step - 6)</div>

													<div class="card-tools">
														<button type="button" class="btn btn-tool"
															data-card-widget="maximize">
															<i class="fas fa-expand"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="collapse">
															<i class="fas fa-plus"></i>
														</button>
														<button type="button" class="btn btn-tool"
															data-card-widget="remove">
															<i class="fas fa-times"></i>
														</button>
													</div>
												</div>

												<div class="card-body" id="invoicespecContainer">
													<!-- Properties will be loaded here -->
												</div>
												<div class="card-footer">
													<input type="submit" class="btn btn-success ml-8"
														value="Add Rate Details" onclick="addinvoicdetails()">
												</div>
											</div>
										</div>
									</div>
									
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- <div class="card-footer justify-content-between">
					<button type="button" class="btn btn-default">Close</button>
					<input type="submit" class="btn btn-success ml-8"
						value="Attach File" onclick="addinvfileattach()">
				</div> -->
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
							onclick="changvdrinvfile()">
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