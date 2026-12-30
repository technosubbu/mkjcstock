<%@page
	import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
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
<title>View Raised Ticket Details</title>
<link rel="stylesheet" href="assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/responsive.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/sansuriya.css">
<style>
.room-item-img {
	display: block;
	width: 100% !important;
	height: 220px !important;
	max-width: 100%;
	object-fit: contain !important;
	object-position: center;
	border-radius: 6px;
	cursor: default !important;
	transform: none !important;
	transition: none !important;
}

.room-item-img:hover {
	transform: none !important;
	scale: 1 !important;
	zoom: 1 !important;
}

/* Three-column infinite grid */
#roomImages {
	display: grid;
	grid-template-columns: repeat(3, minmax(0, 1fr));
	gap: 15px;
	padding: 15px;
}

/* Item card */
#roomImages .card {
	width: 100%;
	height: 100%;
	margin: 0;
	overflow: visible !important;
	border-radius: 8px;
}

#roomImages .card-body {
	padding: 8px;
}

.item-name {
	font-size: 17px;
	font-weight: bold;
	color: #343a40;
	margin: 10px 0;
}

.item-qty {
	font-size: 15px;
	font-weight: 600;
	margin: 15px 0;
	color: #555;
}

.raise-ticket-btn {
	display: inline-block;
	min-width: 150px;
	margin: 10px auto;
	font-weight: 600;
	border-radius: 5px;
}
/* Tablet */
@media ( max-width : 768px) {
	#roomImages {
		grid-template-columns: repeat(2, minmax(0, 1fr));
	}
}

/* Mobile */
@media ( max-width : 480px) {
	#roomImages {
		grid-template-columns: repeat(1, minmax(0, 1fr));
	}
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
						<b>View Raised Grievance Details</b>
					</h3>
				</div>
			</div>
		</div>
	</div>
	<div class="row">
		<div class="col-12">
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">Site Details</h3>
				</div>
				<div class="card-body">
					<form autocomplete="off">
						<%-- <div class="row">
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
											sbd = (BlockSettingsBean) acairb.next();%>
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
									<label for="roomnumber">Room Number &amp; (Purpose)</label> <select
										class="form-control getmoreimgdetails" id="roomnumber"
										name="roomnumber">
										<option value="">Select Any One</option>
									</select>
								</div>
							</div>
						</div> --%>
						<div class="row">
							<div class="col-md-4">
								<div class="form-group mb-2">
									<label for="datedetails">Date</label> 
									<input type="date" class="form-control" id="datedetails" 
									name="datedetails" value=""/>
								</div>
							</div>

							<div class="col-md-2 d-flex align-items-end">
								<div class="form-group mb-2">
									<button type="button" title="View Details"
										class="btn btn-sm btn-info" onclick="getraisedticketdetails()">
										<i class="fas fa-eye"></i>&nbsp; View Details</button>
								</div>
							</div>
						</div>

					</form>
				</div>
			</div>
		</div>
	</div>

	<div id="updateacademicyear-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Raise Ticket</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body" id="updatedeptmodalbodycontent"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Add"
							onclick="raisegrievanceticket()">
					</div>
				</form>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">
						<b>View Raised Ticket Details</b>
					</h3>
				</div>
		<div class="card-body table-responsive p-0">
			<table id="dataTable"
				class="table table-head-fixed table-hover text-nowrap"
				class="display" style="width: 100%">
				<thead>
					<tr>
						<th>SI. NO.</th>
						<th>ACADEMIC YEAR</th>
						<th>ROOM (Room Purpose)</th>
						<th>PHOTO</th>
						<th>ITEM CODE</th>
						<th>ITEM NAME</th>
						<th>REPAIRED QTY</th>
						<th>ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					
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
<script src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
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