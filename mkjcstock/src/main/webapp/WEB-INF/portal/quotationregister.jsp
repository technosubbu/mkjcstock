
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
					<h3 class="card-title">Quotation Register</h3>

					<!-- <div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-light" onclick="downacayearreport()">
                    <i class="fas fa-file-pdf"></i> 
                  PDF
       </button>
</div>
</div>
            <div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-light" id="downloadacademicyearExcel">
                    <i class="fas fa-file-excel"></i> 
                    EXCEL
                  
       </button>
       
</div>
</div>  -->

					<!-- <div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-light" onclick="downstockuserreport()">
                    <i class="fas fa-file-pdf"></i> 
                  PDF
       </button>
</div>
</div> -->

					<div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-primary" data-toggle="modal"
								data-target="#adddept-modal">
								<i class="fas fa-plus"></i> Add
							</button>
						</div>
					</div>

					<!-- <div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-default">onclick="userassigning()"
                    <i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>others</b>
                  </button>
</div>
</div> -->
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
						<h4 class="modal-title">Add Quotation Register</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<div class="modal-body">

						<div class="form-group">
							<label for="acayr">Academic Year<span>**</span></label> <select
								class="form-control" id="acayr" name="acayr">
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

						<div class="form-group">
							<label for="dept">Department<span>**</span></label> <select
								class="form-control" id="dept" name="dept">
								<option value="" onchange="getquoteno()">Select Any One</option>
								<%
								DepartmentSettingsService depservice = new DepartmentSettingsService();
								DepartmentSettingsBean dbean = new DepartmentSettingsBean();

								List<DepartmentSettingsBean> dlistBean = depservice.getFilterBasedDepartmentNameList(dbean);
								Iterator<DepartmentSettingsBean> ditrBean = dlistBean.listIterator();
								while (ditrBean.hasNext()) {
									DepartmentSettingsBean sbd = new DepartmentSettingsBean();
									sbd = (DepartmentSettingsBean) ditrBean.next();
								%>
								<option value="<%=sbd.getDepid()%>"><%=sbd.getDepartmentname()%></option>
								<%
								}
								%>
							</select>
						</div>

						<div class="form-group p-0 gquoteno">
							<label for="gquoteno">Quotation Number</label> <input type="text"
								class="form-control" id="gquoteno" name="gquoteno" readonly required
								value="">
						</div>

						<div class="row">
							<div class="col-4">
								<div class="form-group">
									<label for="blockname">Block<span>**</span></label> <select
										class="form-control getfloorbafloor" id="blockname" name="blockname">
										<option value="">Select Any One</option>
										<%
										BlockSettingsService blkervice = new BlockSettingsService();
										BlockSettingsBean bbean = new BlockSettingsBean();

										List<BlockSettingsBean> bListBean = blkervice.getFilterBasedBlockNameList(bbean);
										Iterator<BlockSettingsBean> bitrBean = bListBean.listIterator();
										while (bitrBean.hasNext()) {
											BlockSettingsBean sbd = new BlockSettingsBean();
											sbd = (BlockSettingsBean) bitrBean.next();
										%>
										<option value="<%=sbd.getBloid()%>"><%=sbd.getBlockname()%></option>
										<%
										}
										%>
									</select>
								</div>
							</div>

							<div class="col-4">
								<div class="form-group">
									<label for="floorname">Floor<span>**</span></label> <select
										class="form-control getroombasflorblk" id="floorname" name="floorname">
										<option value="">Select Any One</option>
									</select>
								</div>
							</div>

							<div class="col-4">
								<div class="form-group">
									<label for="room">Room<span>**</span></label> <select
										class="form-control" id="room" name="room">
										<option value="">Select Any One</option>

									</select>
								</div>

							</div>

						</div>


						<div class="form-group">
							<label for="ownername">OWNER NAME<span>**</span></label> <input
								type="text" class="form-control" id="ownername" name="ownername"
								placeholder="Owner name ..." maxlength="39" title="OWNER NAME"
								required value="">
						</div>

						<div class="form-group">
							<label for="address">ADDRESS <span>**</span></label>
							<textarea class="form-control" rows="8" id="address"
								name="address" maxlength="299" title="Enter Business's address"
								required>address</textarea>
						</div>

						<div class="form-group">
							<label for="gstno">GST NO.<span>**</span></label> <input
								type="text" class="form-control" id="gstno" name="gstno"
								placeholder="GST Number ..." maxlength="59" title="GST Number"
								required value="">
						</div>

						<div class="form-group">
							<label for="pancard">PAN CARD.<span>**</span></label> <input
								type="text" class="form-control" id="pancard" name="pancard"
								placeholder="ABCD1234IK" maxlength="10" title="PAN CARD"
								required value="">
						</div>

						<div class="form-group">
							<label for="contactno">CONTACT NO.<span>**</span></label> <input
								type="text" class="form-control" id="contactno" name="contactno"
								placeholder="9876543210,9876543210" maxlength="35"
								title="Business Contact No." required value="">
						</div>

						<div class="form-group">
							<label for="contactpersonname">CONTACT PERSON NAME.<span>**</span></label>
							<input type="text" class="form-control" id="contactpersonname"
								name="contactpersonname" placeholder="Contact Person"
								maxlength="39" title="Business Contact Person Name" required
								value="">
						</div>

						<div class="form-group">
							<label for="conperconno">CONTACT NO.(Contact Person)<span>**</span></label>
							<input type="text" class="form-control" id="conperconno"
								name="conperconno"
								placeholder="9876543210,9876543210,9876543210" maxlength="59"
								title="Business Contact Person Name" required value="">
						</div>

						<div class="form-group">
							<label for="userEmail">EMAIL ID<span>**</span></label> <input
								type="email" class="form-control email-validate" id="userEmail"
								name="userEmail" placeholder="email@domain.com" maxlength="99"
								title="Enter proper user email id" required value=""> <small
								class="errorMessage text-danger" style="display: none;"></small>
						</div>

						<div class="form-group">
							<label for="description">DESCRIPTION <span>**</span></label>
							<textarea class="form-control" rows="8" id="description"
								name="description" maxlength="299"
								title="Enter stock user description" required>DESCRIPTION</textarea>
						</div>

					</div>

					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Add"
							onclick="addbususrprofl()">
					</div>
				</form>
			</div>

		</div>
	</div>

	<div class="card">

		<div class="card-body table-responsive p-0 empbasic">
			<%-- <table id="dataTable"
				class="table table-head-fixed table-hover text-nowrap"
				class="display" style="width: 100%">
				<thead>
					<tr>
						<th>SI. NO.</th>
						<th>BUSINESS NAME</th>
						<th>PHOTO</th>
						<th>CONTACT PERSON</th>
						<th>CONTACT NO.</th>
						<th>ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					<%!int x = 1;%>
					<%
					int count = 0;
					%>
					<%
					QuotationRegisterService ss = new QuotationRegisterService();
					QuotationRegisterBean bbean = new QuotationRegisterBean();
					List<QuotationRegisterBean> l = ss.getAllQuotationNumberlist(bbean);
					Iterator<QuotationRegisterBean> itr = l.listIterator();
					while (itr.hasNext()) {
						if (count % 2 == 0) {
							QuotationRegisterBean sb = (QuotationRegisterBean) itr.next();
					%>
					<tr>
						<td><%=x%>.<%x++;%></td>

						<td title="<%=sb.getContactno()%>"><%=sb.getBusinessname()%></td>
						<td class="pop"><img
							src=${pageContext.request.contextPath}/VendorPrfylImgDelivery?file=
							<%=sb.getBuilogo()%> id="<%=sb.getVdrid()%>"
							alt="Photo Not Available" title="Business Logo" width="100px"
							height="100px"></td>
						<td title="<%=sb.getContactPersonContactno()%>"><%=sb.getContactperson()%></td>
						<td><span><%=sb.getContactno()%></span></td>
						<td><button class="btn btn-info" id="<%=sb.getVdrid()%>"
								data-toggle="modal" data-target="#updateacademicyear-modal"
								onclick="upvendorprofil(this.id)">
								<i class="fas fa-edit"></i> update
							</button>
							<button class="btn btn-warning" id="<%=sb.getVdrid()%>"
								onclick="delvndrprfyl(this.id)">
								<i class="fas fa-times"></i> delete
							</button>
							<button class="btn btn-info" id="<%=sb.getVdrid()%>"
								data-toggle="modal" data-target="#updatestaffphoto-modal"
								onclick="updatvndrprfilphoto(this.id)">
								<i class="fas fa-edit"></i> update photo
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
			</table> --%>
		</div>
	</div>
	<div id="updateacademicyear-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">

		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Update Business Profile Information</h4>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<div class="modal-body" id="updatedeptmodalbodycontent"></div>

					<div class="modal-footer justify-content-between">
						<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
						<input type="button" class="btn btn-primary" value="Update"
							onclick="getupdatevenprofyl()">
					</div>
				</form>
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
						<h4 class="modal-title">Update Business Profile Photo</h4>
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
							onclick="updabusiprofyl()">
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
<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>
</html>