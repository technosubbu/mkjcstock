<%@page import="com.mkjcstock.bean.roomallocation.RoomAllocationBean"%>
<%@page
	import="com.mkjcstock.service.roomallocation.RoomAllocationService"%>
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
						<b>UPDATE THE ALLOTTED ITEMS DETAILS</b>
					</h3>
					<!-- <div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-default"
								onclick="updateallocation()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>Update
									Allocation</b>
							</button>
						</div>
					</div> -->
				</div>
			</div>
		</div>

	</div>
	<div class="row">
		<div class="col-12">
			<!--    <div class="col-md-6 mx-auto"> -->
			<div class="card card-info">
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
											class="form-control getitemallot" id="plgenitemva"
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
						<b>Allotted Room Details</b>
					</div>
				</div>
				<div class="card-body">
					<table id="dataTable"
						class="table table-head-fixed table-hover text-nowrap"
						class="display" style="width: 100%">
						<thead>
							<tr>
								<th width="5%">SI. NO.</th>
								<th width="10%">Photo</th>
								<th width="12%">Room Number</th>
								<th width="10%">Allotted Date</th>
								<th width="39%">Item Properties</th>
								<th width="7%">Item Code</th>
								<th width="10%">Allotted (Unit)</th>
								<th width="7%">Action</th>
							</tr>
						</thead>
						<tbody id="roomAllocationRows">
							<%!int x = 1;%>
							<%
							int count = 0;
							%>
							<%
							RoomAllocationService ss = new RoomAllocationService();
							RoomAllocationBean rab = new RoomAllocationBean();
							List<RoomAllocationBean> l = ss.getRoomAllocationDetails(rab);
							Iterator<RoomAllocationBean> itr = l.listIterator();
							while (itr.hasNext()) {
								if (count % 2 == 0) {
									RoomAllocationBean sb = (RoomAllocationBean) itr.next();
							%>
							<tr class="room-allocation-row">
								<td><%=x%>.<%x++;%></td>
								<%-- let photo = filename ? `GenericItemSpecModelImageDelivery?file=${encodeURIComponent(filename)}` : ''; --%>

							<td><img src=${pageContext.request.contextPath}/GenericItemModelImageDelivery?file=<%=sb.getFilename() %> 
										alt="Item Image" class="img-thumbnail"
									style="max-height: 50px; min-width: 50px; object-fit: cover;">
									</td>
									
							
									
								<td title="(<%=sb.getBlockname()%> -- <%=sb.getFloorname()%>)">
									<%=sb.getRoomnumber()%> (<%=sb.getRoompurpose()%>)
								</td>
								<td><%=sb.getDatevalue()%></td>
								<td><%=sb.getItemproperties()%></td>
								<td><span><%=sb.getItemcode()%></span></td>
								<td><%=sb.getAllotedqty()%> (<%=sb.getInvunit()%>)</td>
								<td><button class="btn btn-warning"
										id="<%=sb.getGrialid()%>" onclick="delallottitm(this.id)">
										<i class="fas fa-times"></i> delete
									</button></td>
							</tr>
							<%
							}
							count++;
							%>
							<%
							}
							%>
							<%
							if (count == 0) {
							%>
							<tr class="empty">
								<td>No Records Found</td>
							</tr>
							<%}%>
						</tbody>
						<%
						x = 1;
						%>
					</table>
				</div>
			</div>
		</div>
	</div>

	<div class="row"></div>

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