
<%@page import="com.mkjcstock.bean.calendar.CalendarBean"%>
<%@page import="com.mkjcstock.service.calendar.CalendarService"%>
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
						<b>MKJC Calendar Events</b>
					</h3>



				</div>
			</div>
		</div>

	</div>
	
	<div class="row">
		<div class="col-12">
			
			<div class="card card-primary" id="billentrycard">
				<div class="card-header">
					<h3 class="card-title">MKJC Calendar Events Details</h3>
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
											<label for="schetype">SCHEDULE TYPE<span>**</span></label> <select
												class="form-control" id="schetype" name="schetype">
												<option value="">Select Any One</option>
												<%
												CalendarService calenservice = new CalendarService();
												
												List<CalendarBean> rlistBean = calenservice.getScheduleTypes();
												Iterator<CalendarBean> racairb = rlistBean.listIterator();
												while (racairb.hasNext()) {
													CalendarBean sbd = new CalendarBean();
													sbd = (CalendarBean) racairb.next();
												%>
												<option value="<%=sbd.getSchid()%>"><%=sbd.getTypename()%></option>
												<%
												}
												%>
											</select>
										</div>
									</div>

								<div class="col-10">
										<div class="form-group">
											<label for="evetit">TITLE<span>**</span></label> 
											<input type="text" id="evetit" name="evetit" maxlength="240" name="eveplace" 
											class="form-control"
											value="">
										</div>
									</div>
								
								</div>
								<div class="row">
								<div class="col-6">
										<div class="form-group">
											<label for="eveplace">PLACE<span>**</span></label> 
											<input type="text" id="eveplace" maxlength="240" name="eveplace" 
											class="form-control"
											value="">
										</div>
								</div>
								
								<div class="col-6">
										<div class="form-group">
											<label for="tgetaudi">TARGET AUDIENCE<span><small>( Multiple Select - Ctrl+Select)</small></span></label> 
											<select multiple class="form-control" id="tgetaudi" name="tgetaudi">
											<option value="" disabled="disabled">Select any one</option>
											<option value="Teaching">Teaching</option>
											<option value="Non_Teaching">Non Teaching</option>
											<option value="Deans">Deans</option>
											<option value="HODS">HOD</option>
											<option value="Students">Students</option>
											<option value="UG_Students">UG Students</option>
											<option value="PG_Students">PG Students</option>
											<option value="Parents">Parents</option>
											</select>
										</div>
								</div>
									
								</div>
								
								
								<div class="row">
								<div class="col-3">
									<div class="form-group">
										<label for="startdatevalue">Starting Date</label>&nbsp;<small class="text-muted">(Event Start Date)</small>
										<input
											class="form-control font-weight-bold" type="date"
											id="startdatevalue" name="startdatevalue" value="" />
									</div>
									</div>
									
									<div class="col-3">
									<div class="form-group">
										<label for="enddatevalue">End Date</label>&nbsp;<small class="text-muted">(Event End Date)</small> 
										<input
											class="form-control font-weight-bold" type="date"
											id="enddatevalue" name="enddatevalue" value="" />
									</div>
									</div>
									
									<div class="col-3">
									<div class="form-group">
										<label for="starttime">Starting Time</label>&nbsp;
										<input
											class="form-control font-weight-bold" type="time"
											id="starttime" name="starttime" step="2" value="" />
									</div>
									</div>
									
									<div class="col-3">
									<div class="form-group">
										<label for="endtime">Ending Time</label>&nbsp;
										<input
											class="form-control font-weight-bold" type="time" step="2"
											id="endtime" name="endtime" value="" />
									</div>
									</div>
									</div>
									<div class="row">
									<div class="col-12">
									<div class="form-group">
                      					<label for="description">DESCRIPTION <span>**</span></label>
                      					<textarea class="form-control" rows="8" id="description" name="description" maxlength="150" 
                     					 title="Enter block description this block is admission block" required>DESCRIPTION</textarea>
                      				</div>
                      				</div>
									</div>
									
								</div>
								
								<div class="card-footer justify-content-between">
								<input type="button" class="btn btn-success ml-8" value="Add" onclick="addcalendarevent()">
								</div>
								
							</div>
							</form>
						</div>
					
					
					<div class="row">
						<div class="col-12">
							<div class="card card-default">
								<div class="card-header">
									<b>Event Details</b>
								</div>

								<div class="card-body table-responsive p-0">
			<table id="dataTable"
				class="table table-head-fixed table-hover text-nowrap"
				class="display" style="width: 100%">
				<thead>
					<tr>
						<th width="5%">SI. NO.</th>
						<th width="10%">PLACE</th>
						<th width="30%">TITLE</th>
						<th width="30%">TARGET AUDIENCE</th>
						<th width="5%">DATE</th>
						<th width="5%">TIME</th>
						<th width="15%">ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					<%!int x = 1;%>
					<%
					int count = 0;
					%>
					<%
					CalendarService service = new CalendarService();
					CalendarBean beanvalue=new CalendarBean();
					beanvalue.setUsername(user);
					List<CalendarBean> l = service.getActiveScheduleEvents(beanvalue);
					Iterator<CalendarBean> itr = l.listIterator();
					while (itr.hasNext()) {
						if (count % 2 == 0) {
							CalendarBean sbean = (CalendarBean) itr.next();
					%>
					<tr>
						<td><%=x%>.<%x++;%></td>
						<td><%=sbean.getPlace()%></td>
						<td><%=sbean.getTitle()%></td>
						<td title="<%=sbean.getDescription()%>">
						<%=sbean.getTargetaudi()%></td>
						<td><%=sbean.getStartdate() %>  -  <%=sbean.getEnddate() %></td>
						<td><%=sbean.getStarttime() %>  -  <%=sbean.getEndtime() %></td>
						<td>
						<button class="btn btn-info" id="<%=sbean.getEventid()%>"
								data-toggle="modal" data-target="#updateacademicyear-modal"
								onclick="updateeventdetails(this.id)">
								<i class="fas fa-edit"></i> update
						</button>
							
						<button class="btn btn-warning" id="<%=sbean.getEventid()%>"
								onclick="delcalendarevent(this.id)">
								<i class="fas fa-times"></i> delete
						</button>
						</td>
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

				</div>

				<!-- <div class="card-footer justify-content-between">
					<button type="button" class="btn btn-default">Close</button>
					<input type="submit" class="btn btn-success ml-8"
						value="Attach File" onclick="addinvfileattach()">
				</div> -->
			</div>

		</div>
<div id="updateacademicyear-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">

		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Update Events</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<div class="modal-body" id="updatedeptmodalbodycontent"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Update"
							onclick="updateventsdtls()">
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