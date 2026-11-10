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
						<b>ROOM SHIFTING</b>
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
					<h3 class="card-title">Site Details</h3>
					<!-- /.modal-content -->
				</div>
				<!-- /.card-header -->
				<div class="card-body table-responsive">
					<form autocomplete="off">
						<div class="card col-12">
							<div class="card-body">
								<div class="row">
									<div class="col-4">
										<div class="form-group">
											<label for="blockname">BLOCK NAME</label> <select
												class="form-control getfloorbafloor" id="blockname"
												name="blockname">
												<option value="">Select Any One</option>
												<%BlockSettingsService service = new BlockSettingsService();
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
									<div class="col-3">
										<div class="form-group">
											<label for="floorname">FLOOR NAME</label> <select
												class="form-control getroomdetails" id="floorname"
												name="floorname">
												<option value="">Select Any One</option>
											</select>
										</div>
									</div>
									<div class="col-4">
										<div class="form-group">
											<label for="roomnumber">Room Number & (Purpose)</label> <select
												class="form-control getalloteditemdetails" id="roomnumber" name="roomnumber">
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
	</div>

<div class="row" id="invoiceqcdetails">
		<div class="col-12">
			<div class="card card-info">
				<div class="card-header">
					<div class="card-title">
						<b>Generic Item Without Serial Number</b>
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
							<th width="10%">Item Name</th>
							<th width="30%">Item Properties</th>
							<th width="7%">Item Code</th>
							<th width="5%">Allot</th>
							<th width="5%">Shift</th>
							<th width="7%">do shift</th>
							<th width="7%">shift again</th>
						</tr>
						</thead>
						<tbody id="roomAllocationRows">
					
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
			
	<div id="updateroomshifting-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Room Shifting</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body" id="updatedeptmodalbodycontent"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-success" value="Shift"
							onclick="shifttoanotherroom()">
					</div>
				</form>
			</div>
		</div>
	</div>
	
	<div id="updateroomshiftagain-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Room Shifting</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body" id="updateshiftagain"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-success" value="Shift Again"
							onclick="shifttoanotherroom()">
					</div>
				</form>
			</div>
		</div>
	</div>
			
	<% } else {
	HttpSession session1 = request.getSession();
	session1.removeAttribute("username");
	session1.invalidate();
	response.sendRedirect(request.getContextPath() + "/index.html");
	} %>
</body>
<script src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
	type="text/javascript"></script>

<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>
<script>
	var contextPathValue = "${pageContext.request.contextPath}";
</script>

</html>