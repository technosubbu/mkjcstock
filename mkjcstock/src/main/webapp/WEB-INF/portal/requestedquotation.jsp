
<%@page import="com.mkjcstock.bean.generalbean.GeneralBean"%>
<%@page
	import="com.mkjcstock.service.general.activeservice.GeneralService"%>
<%@page
	import="com.mkjcstock.export.download.accounts.quotationrequirement.QuotationRequirementFileDelivery"%>
<%@page
	import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
<%@page
	import="com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService"%>
<%@page
	import="com.mkjcstock.bean.quotation.register.QuotationRegisterBean"%>
<%@page
	import="com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService"%>
<%@page
	import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page
	import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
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
					<h3 class="card-title">Request for Approvals</h3>

					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-light"
								id="downprepquoteexceluser">
								<i class="fas fa-file-excel"></i> Detailed Report
							</button>
						</div>
					</div>

					<!-- <div class="card-tools">
						<div class="col">
							<button type="reset" id="quoteprep" class="btn btn-dark ml-2">
								<i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
							</button>
						</div>
					</div> -->

				</div>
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
						<th>SI. NO.</th>
						<th>ACA. YEAR</th>
						<th>DEPARTMENT</th>
						<th>ROOM (Room Purpose)</th>
						<th>QUOTATION NO</th>
						<th>TOTAL AMOUNT</th>
						<th>STATUS</th>
						<th>ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					<%!int x = 1;%>
					<%int count = 0;%>
					<%String depid = "";
					String sessionUser3 = (String) session.getAttribute("username");
					if (sessionUser3 != null && !sessionUser3.trim().isEmpty()) {
						GeneralService genService = new GeneralService();
						GeneralBean genGenMean = genService.getActiveDepid(sessionUser3);
						depid = genGenMean.getDepid();
					}QuotationRegisterService service = new QuotationRegisterService();
					QuotationRegisterBean quoteBean = new QuotationRegisterBean();
					quoteBean.setAcademystatus("active");
					List<QuotationRegisterBean> l = service.getAllQuotationRegisterDetailslist(quoteBean);
					Iterator<QuotationRegisterBean> itr = l.listIterator();
					while (itr.hasNext()) {
						if (count % 2 == 0) {
							QuotationRegisterBean sbean = (QuotationRegisterBean) itr.next();
					%>
					<tr>
						<td><%=x%>.<%x++;%></td>

						<td><%=sbean.getAcademicyear()%></td>
						<td><%=sbean.getDepartment()%></td>
						<td><%=sbean.getRoomnumber()%> (<%=sbean.getRoompurpose()%>)</td>
						<td><%=sbean.getQuotationno()%></td>
						<td><%=sbean.getTotalamount()%></td>
						<td><span><%=sbean.getStatus() %></span></td>
						<td>
						<button class="btn btn-warning" id="<%=sbean.getQureid()%>"
								onclick="changetherequeststatus(this.id,'request')">
								<i class="fas fa-sync"></i> Rollback
						</button>
						<button class="btn btn-success" id="<%=sbean.getQureid()%>"
								onclick="changetherequeststatus(this.id,'approved')">
								<i class="fas fa-check"></i> Approve
						</button>
						<button class="btn btn-danger" id="<%=sbean.getQureid()%>"
								onclick="changetherequeststatus(this.id,'rejected')">
								<i class="fas fa-times"></i> Reject
						</button>
						<button type="button" class="btn btn-light"
								id="<%=sbean.getQureid()%>" onclick="downindiquotereg(this.id)">
								<i class="fas fa-file-pdf"></i> PDF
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

			<div class="modal fade" id="pdfModal" tabindex="-1" role="dialog">
				<div class="modal-dialog modal-xl" role="document">
					<div class="modal-content">

						<div class="modal-header">
							<h5 class="modal-title">Requirement File</h5>
							<button type="button" class="close" data-dismiss="modal">
								<span>&times;</span>
							</button>
						</div>

						<div class="modal-body">
							<iframe id="pdfFrame"
								style="width: 100%; height: 600px; border: none;"> </iframe>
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
	<div id="updateacademicyear-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">

		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Update Quotation Information</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<div class="modal-body" id="updatedeptmodalbodycontent"></div>
					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Update"
							onclick="getupdquoteno()">
					</div>
				</form>
			</div>
		</div>
	</div>

	<%-- <div id="updatestaffphoto-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">

		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Change the Requirement (Attachment)</h4>
						Changed from "Update Department"
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<div class="modal-body" id="updateusercontent"></div>

					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Update"
							onclick="updatequoatefile()">
					</div>
				</form>
			</div>
		</div>
	</div> --%>

	<div id="viewquotationprep-modal" class="modal fade" tabindex="-1">

		<div class="modal-dialog modal-xl modal-dialog-scrollable">

			<div class="modal-content">

				<div class="modal-header">
					<h4 class="modal-title">Prepared Item Quotation Details</h4>

					<button type="button" class="close" data-dismiss="modal">
						<span>&times;</span>
					</button>
				</div>

				<div class="modal-body p-3" id="updateusercontent"
					style="max-height: 75vh; overflow-y: auto;"></div>

				<div class="modal-footer">

					<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>

				</div>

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