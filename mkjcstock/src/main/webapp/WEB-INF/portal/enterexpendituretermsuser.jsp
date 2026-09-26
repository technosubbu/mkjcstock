<%@page import="com.mkjcstock.bean.generalbean.GeneralBean"%>
<%@page import="com.mkjcstock.service.general.activeservice.GeneralService"%>
<%@page
	import="com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService"%>
<%@page
	import="com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean"%>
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
						<b>Invoice Expense Details</b>
					</h3>
					<div class="card-tools">
						<div class="col">
							<button type="reset" id="invoicuploduser" class="btn btn-dark ml-2">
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
			<div class="card card-primary">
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

									<div class="col-3">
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

									<div class="col-6">
										<div class="form-group">
											<label for="prltgetdept">Departments</label> <select
												class="form-control getdepquotpricltuplduser" id="prltgetdept"
												name="prltgetdept" required>
												<option value="">Select Any One</option>
												<%String sessionUser = (String) session.getAttribute("username");
									if (sessionUser != null && !sessionUser.trim().isEmpty()) {
									GeneralService depservice = new GeneralService();
									GeneralBean dbean = depservice.getActiveDepid(sessionUser);
									if (dbean != null && dbean.getDepid() != null) {%>
								<option value="<%=dbean.getDepid()%>">
									<%=dbean.getDepartmentname()%>
								</option>
								<%
								} else {
								%>
								<option value="">No active department found</option>
								<%
								}
								} else {
								%>
								<option value="">Session expired. Please log in again.</option>
								<%}%>
							</select>
										</div>
									</div>

									<div class="col-3">
										<div class="form-group">
											<label for="pllqouteno">Quotation No.</label> <select
												class="form-control getinvexpnslstuser" id="pllqouteno"
												name="pllqouteno" required>
												<option value="">Select Any One</option>
											</select>
										</div>
									</div>
								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>

		<!-- <div class="col-4">
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">Edit Properties(Specification)</h3>
				</div>
				<div class="card-body table-responsive">
					<div class="col-12">
						<label for="plgenitemva">Generic Item Name</label> <select
							class="form-control getitemindividetail" id="plgenitemva"
							name="plgenitemva" required>
							<option value="">Select Any One</option>
						</select>
					</div>
				</div>
			</div>
		</div> -->
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-default">
				<div class="card-header">
					<div class="card-title">
						<b>Vendor Invoice's Details</b>
					</div>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-3">
							<div class="form-group">
								<label for="imkjcinvno">MKJC Inv. No. </label> <input
									class="form-control" type="text" name="imkjcinvno"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="imkjcinvno" value="">
							</div>
						</div>

						<div class="col-7">
							<div class="form-group">
								<label for="ivdrbusname">Business Name (Vendor)</label> <input
									class="form-control" type="text" name="ivdrbusname"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrbusname" value="">
							</div>
						</div>

						<div class="col-2">
							<div class="form-group">
								<label for="iinvdate">Vendor Invoice Date</label> <input
									class="form-control" type="text" name="iinvdate"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="iinvdate" value="">
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrinvno">Vendor Invoice No. </label> <input
									class="form-control" type="text" name="ivdrinvno"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrinvno" value="">
							</div>
						</div>
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrtotamt">Grand Total Amount</label> <input
									class="form-control" type="text" name="ivdrtotamt"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrtotamt" value="">
							</div>
						</div>
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrtotqty">Invoice Total Quantity</label> <input
									class="form-control" type="text" name="ivdrtotqty"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrtotqty" value="">
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-6">
			<div class="card card-info">
				<div class="card-header">
					<div class="card-title">
						<b>Add the Expense</b>
					</div>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-12">
							<div class="form-group">
								<label class="font-weight-bold"><i>Expense
										Information</i></label>

								<div class="card card-outline card-info mb-0">
									<div class="card-body p-2">
										<input type="hidden" id="hiddeninvid" name="hiddeninvid"
											value="">
										<div class="row">
											<div class="col-6">
												<div class="form-group">
													<label for="excate">Expense Category<span>**</span></label>
													<select class="form-control" id="excate" name="excate">
														<option value="">Select Any One</option>
														<%
														IncExpenSettngsService incExpenService = new IncExpenSettngsService();
														IncomExpendSettingsBean iebean = new IncomExpendSettingsBean();
														String typebean = "expense";
														iebean.setType(typebean);
														List<IncomExpendSettingsBean> rIncBean = incExpenService.getAllAccountTypeList(iebean);
														Iterator<IncomExpendSettingsBean> itrBean = rIncBean.listIterator();
														while (itrBean.hasNext()) {
															IncomExpendSettingsBean sbd = new IncomExpendSettingsBean();
															sbd = (IncomExpendSettingsBean) itrBean.next();
														%>
														<option value="<%=sbd.getInexid()%>"><%=sbd.getCategory()%></option>
														<%
														}
														%>
													</select>
												</div>
											</div>

											<div class="col-6">
												<div class="form-group">
													<label for="vechitype">Vehicle Type <small
														class="text-muted">(Agency or Courier)</small></label> <input
														type="text" class="form-control" id="vechitype"
														name="vechitype" value="">
												</div>
											</div>
										</div>

										<div class="row">
										
											<div class="col-3">
												<label for="exunitvalue">Unit <small
													class="text-muted">(Carton, etc)</small></label> <input type="text"
													class="form-control" maxlength="79"
													title="Box or Carton etc..., or Enter what you see"
													id="exunitvalue" name="exunitvalue" value="">
											</div>
											<div class="col-3">
												<label for="exqty">Quantity</label> <input type="number"
													class="form-control" min="0" title="Enter the quantity on numbers"
													id="exqty" name="exqty" value="">
											</div>
											<div class="col-3">
												<label for="exweight">Weight</label> <input type="text"
													class="form-control" min="0" title="Enter the weight parameters here"
													placeholder="100 kgs"
													id="exweight" name="exweight" value="">
											</div>
											<div class="col-3">
												<label for="exgst">GST</label> <input type="number"
													class="form-control" title="Enter the GST percentage value on numbers" min="0"
													id="exgst" name="exgst" value="" 
													oninput="if(this.value.length > 3) this.value = this.value.slice(0, 3);">
											</div>
										</div>

										<div class="row">
											<div class="col-12">
												<div class="form-group">
													<label for="exgrdtotamt">Grand Total Amount<small
														class="text-muted"> (Inclu. GST)</small></label>
													<div class="input-group ">
														<input type="number" class="form-control" id="exgrdtotamt"
															min="1" max="100000" name="exgrdtotamt" placeholder="10000"
															autocomplete="off" title="Enter the grand total amount"
															required="" value=""
															oninput="if(this.value.length > 7) this.value = this.value.slice(0, 7);"
															style="color: green; font-size: 15px; font-weight: bold;">
														<div class="input-group-prepend">
															<span class="input-group-text">Rs.</span>
														</div>
													</div>
												</div>
											</div>
										</div>

										<div class="row">
											<div class="col-12">
												<div class="form-group">
													<label for="invexpns">UPLOAD DOCUMENT (PDF Only)<span>**</span></label>
													<div class="input-group">
														<input type="file" class="form-control pdf-only-input"
															id="invexpns" name="invexpns" accept=".pdf" required>
													</div>
													<!-- Error message container -->
													<div class="pdf-error-msg"
														style="color: red; font-size: 14px; font-weight: bold; margin-top: 5px; display: none;">
														Invalid file type! Please select a PDF file only.</div>
												</div>
											</div>
										</div>



										<div class="row">
											<div class="col-12">
												<div class="form-group">
													<label for="description">Description</label>
													<textarea id="description" name="description"
														class="form-control" rows="5">Description</textarea>
												</div>
											</div>
										</div>
									</div>
									<div class="card-footer">
										<button class="btn btn-success" onclick="addexpensedetlsuser()">
											<i class="fas fa-edit"></i> Add Expense
										</button>
									</div>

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
					<div class="card-title">
						<b>View the Expense Details</b>
					</div>
				</div>
				<div class="card-body">
					<table id="dataTable"
						class="table table-head-fixed table-hover text-wrap"
						class="display" style="width: 100%">
						<thead class="text-wrap">
							<tr>
								<th width="10%">SI. NO.</th>
								<th width="40%">CATEGORY NAME</th>
								<th width="30%">AMOUNT.</th>
								<th width="20%">ACTION</th>
							</tr>
						</thead>
						<tbody id="dynamicInvCateBody">
							<!-- jQuery will inject rows here dynamically -->
							<tr>
								<td colspan="4" class="text-center text-muted p-3">Select
									Quotation Number to view the Invoice Expense.</td>
							</tr>
						</tbody>

					</table>


				</div>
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