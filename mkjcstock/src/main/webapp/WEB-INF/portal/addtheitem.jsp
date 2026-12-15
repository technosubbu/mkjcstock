<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="com.mkjcstock.bean.calendar.CalendarBean"%>
<%@page import="com.mkjcstock.service.calendar.CalendarService"%>
<%@page
	import="com.mkjcstock.export.download.accounts.quotationrequirement.QuotationRequirementFileDelivery"%>
<%@page
	import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
<%@page
	import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page
	import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>
<%@page import="jakarta.servlet.*"%>
<%@page import="jakarta.servlet.http.*"%>
<%@page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title></title>
<link rel="stylesheet" href="assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/responsive.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/sansuriya.css">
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
					<h3 class="card-title">Item Name</h3>
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-primary" data-toggle="modal"
								data-target="#adddept-modal">
								<i class="fas fa-plus"></i> Add</button>
						</div>
					</div>
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-light"
								onclick="downcanitemreport()">
								<i class="fas fa-file-pdf"></i> &nbsp; PDF</button>
						</div>
					</div>
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-light"
								onclick="downitemchartreport()">
								<i class="fas fa-file-pdf"></i> &nbsp; ITEM NAME CHART PDF</button>
						</div>
					</div>

					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-light" data-toggle="modal"
								data-target="#additemphoto-modal">
								<i class="fas fa-image"></i> &nbsp; IMAGE ADD</button>
						</div>
					</div>

				</div>
			</div>
		</div>
	</div>
	<div id="adddept-modal" class="modal fade" id="modal-default"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form class="adddepartment" name="adddepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Add Canteen Item</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-group">
							<label for="setitemname">Item Name <span>**</span></label>
							<textarea class="form-control" rows="8" id="setitemname"
								name="setitemname" maxlength="250" title="Enter Item Name"
								required>DESCRIPTION</textarea>
						</div>
						<div class="form-group">
							<label for="setdescription">DESCRIPTION <span>**</span></label>
							<textarea class="form-control" rows="8" id="setdescription"
								name="setdescription" maxlength="254"
								title="Enter Item description" required>DESCRIPTION</textarea>
						</div>
					</div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Add"
							onclick="addcanteenitemtype()">
					</div>
				</form>
			</div>
		</div>
	</div>
	<div class="card">
		<div class="card-body table-responsive p-0">
			<table id="dataTable"
				class="table table-head-fixed table-hover text-nowrap"
				class="display" style="width: 100%">
				<thead>
					<tr>
						<th>SI.NO.</th>
						<th>Photo</th>
						<th>Item Name</th>
						<th>Description</th>
						<th>Status</th>
						<th>ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					<%!int x = 1;%>
					<%	int count = 0;		%>
					<%	CanteenItemTypeService service = new CanteenItemTypeService();
					List<ItemBean> l = service.getCanteenItemTypes();
					Iterator<ItemBean> itr = l.listIterator();
					while (itr.hasNext()) {
						if (count % 2 == 0) {
							ItemBean sbean = (ItemBean) itr.next();	%>
					<tr>
						<td><%=x%>.<%x++;%></td>
						<td class="pop">
					<img src=${pageContext.request.contextPath}/CanteenItemImageDelivery?file=<%=sbean.getFilename() %> 
                	id="<%=sbean.getItemid()%>" alt="Photo Not Available" title="Campus Cafe Item" 
                     width="150px" height="120px" style="border-radius: 20px;"> 
                   	</td>
						<td><%=sbean.getItemname()%></td>
						<td><%=sbean.getDescription()%></td>
						<td><span><%=sbean.getStatus()%></span></td>
						<td>
							<button class="btn btn-info" id="<%=sbean.getItemid()%>"
								data-toggle="modal" data-target="#updateacademicyear-modal"
								onclick="updatecanteenitemname(this.id)">
								<i class="fas fa-edit"></i> update
							</button>
							<button class="btn btn-warning" id="<%=sbean.getItemid()%>"
								onclick="delcanteentype(this.id)">
								<i class="fas fa-times"></i> delete
							</button>
						</td>
					</tr>
					<%	}	count++;	%>
					<%	}	%>
					<%	if (count == 0) {		%>
					<tr class="empty">
						<td>No Records Found</td>
					</tr>
					<%}%>
				</tbody>
				<%	x = 1;	%>
			</table>
		</div>
	</div>

	<div id="updateacademicyear-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Update Canteen Item</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body" id="updatedeptmodalbodycontent"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Update"
							onclick="updatcanteenitemnamedetails()">
					</div>
				</form>
			</div>
		</div>
	</div>

	<div id="additemphoto-modal" class="modal fade" id="modal-default"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form class="adddepartment" name="adddepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Add Item Photo</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-group">
							<label for="canitemid">Canteen Item</label> 
							<select class="form-control" id="canitemid" name="canitemid" required>
								<option value="">Select Any One</option>
								<option value="" disabled="disabled">Item Code - Item
									Name</option>
								<%CanteenItemTypeService depService = new CanteenItemTypeService();
								ItemBean dBean = new ItemBean();
								List<ItemBean> dListBean = depService.getCanteenItemTypes();
								Iterator<ItemBean> dItrBean = dListBean.listIterator();
								while (dItrBean.hasNext()) {
									ItemBean sbd = new ItemBean();
									sbd = (ItemBean) dItrBean.next();%>
								<option value="<%=sbd.getItemid()%>">
									<%=sbd.getItemid()%> --
									<%=sbd.getItemname()%>
								</option>
								<% 	}	%>
							</select>
						</div>
						<div class="form-group">
							<label for="genitemphotofile">Item Photo</label> <input
								type="file" class="form-control" id="genitemphotofile"
								name="genitemphotofile" accept="image/jpeg"
								onchange="genitemimgadd()" required>
						</div>
					</div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Add"
							onclick="addcanitmimage()">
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
	response.sendRedirect(request.getContextPath());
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
<script>
	var contextPathValue = "${pageContext.request.contextPath}";
</script>
<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>

</html>