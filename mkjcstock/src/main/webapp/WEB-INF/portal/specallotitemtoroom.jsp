<%@page
	import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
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

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Allocation of Item for Room</title>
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
						<b>ALLOCATION OF ROOMS FOR ITEM (for assembled items)</b>
					</h3>
					<div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-default"
								onclick="updateallocation()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>Update
									Allocation</b>
							</button>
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
					<h3 class="card-title">Vendor Invoice Details</h3>
				</div>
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
												class="form-control getdepquotpricltupldqc" id="prltgetdept"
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
									<div class="col-3">
										<div class="form-group">
											<label for="pllqouteno">Quotation No.</label> <select
												class="form-control getquotbasinvdetaqc" id="pllqouteno"
												name="pllqouteno" required>
												<option value="">Select Any One</option>
											</select>
										</div>
									</div>
									<div class="col-3">
										<label for="plgenitemva">Generic Item Name</label> <select
											class="form-control specgetitemallot" id="plgenitemva"
											name="plgenitemva" required>
											<option value="">Select Any One</option>
										</select>
									</div>
								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>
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

						<input type="hidden" id="hiddeninviddetails"
							name="hiddeninviddetails" value="" />

					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="row" id="invoiceqcdetails">
		<div class="col-12">
			<div class="card card-info">
				<div class="card-header">
					<div class="card-title">
						<b>Details</b>
					</div>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-5">
							<div class="card">
								<div class="card-header">
									<div class="card-title">
										<b>Requirement Based Site Details</b>
									</div>
								</div>
								<div class="card-body">
									<div class="col-12">
										<div class="form-group">
											<label for="nblock">Block</label> <input class="form-control"
												type="text" name="nblock" id="nblock" readonly value="">
										</div>
									</div>
									<div class="row">
										<div class="col-6">
											<div class="form-group">
												<label for="nfloor">Floor Number</label> <input
													class="form-control" type="text" name="nfloor" readonly
													id="nfloor" value="">
											</div>
										</div>
										<div class="col-6">
											<div class="form-group">
												<label for="nroomn">Room Number (Purpose)</label> <input
													class="form-control" type="text" name="nroomn" readonly
													id="nroomn" value="">
											</div>
										</div>
									</div>
									<div class="row">
										<div class="col-3" id="exist-img">

											<%--<div class="form-group">
											 <img src=${pageContext.request.contextPath}/GenericItemImageDelivery?file=<%=cb.getPhoto() %>
                     						id=<%=cb.getGenitemid()%> alt="Photo Not Available" title="Generic Item Photo" 
                     						width="100px" height="100px">  
										</div>--%>
										</div>
										<div class="col-5" id="model-img"></div>
										<div class="col-4" id="model-code">
											<div class="form-group">
												<label for="nitemcode">Item Code</label> <input
													class="form-control" type="text" name="nitemcode" readonly
													id="nitemcode" value="" style="color: red;">
											</div>
										</div>

									</div>

									<input type="hidden" id="hidromid" name="hidromid" value="" />
								</div>
							</div>

						</div>
						<div class="col-7">
							<div class="card">
								<div class="card-header">
									<div class="card-title">
										<b>Stock Details by Selected Item</b>
									</div>
								</div>
								<div class="card-body">

									<div class="form-group">
										<label for="upgenitemedit">Generic Item Specification</label>
										<select class="form-control getgenitmspecallotdetls"
											id="upgenitemedit" name="upgenitemedit">
											<option value="">Select Any One</option>
										</select>
									</div>

									<div class="row">
										<div class="col-3">
											<div class="form-group">
												<label for="spratotitem">Total</label> <input
													class="form-control" type="number" name="spratotitem" min="0"
													readonly id="spratotitem" value="">
											</div>
										</div>
										<div class="col-2">
											<div class="form-group">
												<label for="spratotitemunit">Unit</label> <input
													class="form-control" type="text" id="spratotitemunit"
													name="spratotitemunit" readonly value="">
											</div>
										</div>
										<div class="col-2">
											<div class="form-group">
												<label for="spradefitem">Defected</label> <input
													class="form-control" type="text" id="spradefitem"
													name="spradefitem" readonly value="">
											</div>
										</div>
										<div class="col-2">
											<div class="form-group">
												<label for="sputilacount">Utilised</label> <input
													class="form-control" type="text" id="sputilacount"
													name="sputilacount" readonly value="">
											</div>
										</div>
										<div class="col-3">
											<div class="form-group">
												<label for="spraremitem">Remaining</label> <input
													class="form-control" type="text" id="spraremitem"
													name="spraremitem" readonly value="">
											</div>
										</div>
									</div>
									<div class="row">
										<div class="col-3">
											<div class="form-group">
												<label for="spaldatevalue">Date Value</label> <input
													class="form-control" type="date" id="spaldatevalue"
													name="spaldatevalue" value="" />
											</div>
										</div>
										<div class="col-3">
											<div class="form-group">
												<label for="spracuralloc">Current Allocation</label> <input
													class="form-control" type="number" id="spracuralloc"
													name="spracuralloc" min="0" value=""
													onkeyup="stockallocation1(this.value)">
											</div>
										</div>
										<div class="col-6">
											<div class="form-group">
												<label for="spdescdet">Description</label>
												<textarea class="form-control" rows="4" id="spdescdet"
													name="spdescdet" placeholder="Enter the description details"
													maxlength="299" required="">DESCRIPTION</textarea>
											</div>
										</div>

									</div>
									<div class="card-footer justify-content-between">
										<input type="submit" class="btn btn-success ml-8"
											value="Allocate" onclick="addtoroomallocation()">
									</div>
								</div>
							</div>
						</div>
						<hr>
					</div>
				</div>
			</div>
		</div>
	</div>
	<div class="row">
		<div class="col-6">
			<div class="form-group">
				<label class="font-weight-bold">Item Serial Nos. <i
					class="fas fa-info-circle text-light" style="cursor: pointer;"
					title="Which serial number was allotted to the item in that specific room? (or) You can allot the same room and different room on the below the condition"></i>
				</label>
				<div class="card card-outline card-info mb-0">
					<div class="card-body p-0"
						style="max-height: 300px; overflow-y: auto; overflow-x: hidden;">
						<div class="table-responsive">
							<table class="table table-sm table-striped table-hover mb-0"
								id="serialNoTable">

								<thead class="bg-light"
									style="position: sticky; top: 0; z-index: 2;">
									<tr>
										<th style="width: 20%">Si. Nos.</th>
										<th style="width: 45%">Value</th>
										<th style="width: 35%">Action</th>
									</tr>
								</thead>

								<tbody id="dynamicspecSerialnoBody">
									<!-- jQuery will inject rows here dynamically -->
									<tr>
										<td colspan="3" class="text-center text-muted p-3">
											Select an item to view Serial Nos.</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>
		</div>


		<div class="col-6">
			<div class="card card-info">
				<div class="card-header">
					<div class="card-title">To be Allotted on different room</div>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-12">
							<div class="form-group">
								<label for="blockname">BLOCK NAME</label> <select
									class="form-control getfloorbafloor" id="blockname"
									name="blockname">
									<option value="">Select Any One</option>
									<%
									BlockSettingsService service = new BlockSettingsService();
									BlockSettingsBean bean = new BlockSettingsBean();
									List<BlockSettingsBean> listBean = service.getFilterBasedBlockNameList(bean);
									Iterator<BlockSettingsBean> acairb = listBean.listIterator();
									while (acairb.hasNext()) {
										BlockSettingsBean sbd = new BlockSettingsBean();
										sbd = (BlockSettingsBean) acairb.next();
									%>
									<option value="<%=sbd.getBloid()%>"><%=sbd.getBlockname()%></option>
									<%}%>
								</select>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-4">
							<div class="form-group">
								<label for="floorname">FLOOR NAME</label> <select
									class="form-control getroomdetails" id="floorname"
									name="floorname">
									<option value="">Select Any One</option>
								</select>
							</div>
						</div>
						<div class="col-8">
							<div class="form-group">
								<label for="roomnumber">Room Number & (Purpose)</label> <select
									class="form-control" id="roomnumber" name="roomnumber">
									<option value="">Select Any One</option>
								</select>
							</div>
						</div>
					</div>
				</div>

				<div class="card-footer justify-content-between">
					<input type="submit" class="btn btn-primary ml-8" value="Allocate"
						onclick="clicktoallot()">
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