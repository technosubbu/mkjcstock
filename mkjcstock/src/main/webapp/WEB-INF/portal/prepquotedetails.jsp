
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
					<h3 class="card-title">Prepared Quotation Details</h3>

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

					<div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-light" onclick="downquotereport()">
                    <i class="fas fa-file-pdf"></i> 
                  PDF
       </button>
</div>
</div>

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
								<label for="datevalue">Date (Requirement Received)<span>**</span></label> 
								<input type="date" class="form-control" id="datevalue"
									name="datevalue" value="">
									
							</div>
						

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
							<label for="deptvalue">Department<span>**</span></label> <select
								class="form-control getquotenoincr" id="deptvalue"
								name="deptvalue">
								<option value="">Select Any One</option>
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
								class="form-control" id="gquoteno" name="gquoteno"
								style="font-weight: bold; color: red; font-size: 24px;" readonly
								value="">
						</div>

						<div class="row">
							<div class="col-4">
								<div class="form-group">
									<label for="blockname">Block<span>**</span></label> <select
										class="form-control getfloorbafloor" id="blockname"
										name="blockname">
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
										class="form-control getroombasflorblk" id="floorname"
										name="floorname">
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
							<label for="totalamount">TOTAL AMOUNT (Approx. Value)<span>**</span></label>
							<div class="input-group mb-3">
								<span class="input-group-text"> <b
									style="font-weight: bold; color: red; font-size: 14px;">
										&#8377;</b></span> <input type="text" class="form-control user-amount"
									title="Enter total amount (Approximate)" id="totalamount" name="totalamount" value="" required
									style="font-weight: bold; color: #333333; font-size: 22px;">

							</div>
						</div>

						<div class="form-group">
							<label for="qattachment">UPLOAD DOCUMENT (PDF Only)<span>**</span></label>
							<div class="input-group">
								<!-- accept=".pdf" filters out non-PDF files in the file explorer window -->
								<input type="file" class="form-control pdf-only-input"
									id="qattachment" name="qattachment" accept=".pdf" required>
							</div>
							<!-- Error message container -->
							<div class="pdf-error-msg"
								style="color: red; font-size: 14px; font-weight: bold; margin-top: 5px; display: none;">
								Invalid file type! Please select a PDF file only.</div>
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
							onclick="addquotationfile()">
					</div>
				</form>
			</div>

		</div>
	</div>

	<div class="card">
	<div class="card-header">
	
	<div class="card-tools form-inline">
				
				<div class="form-group">
						<label for="tacayr">Academic Year</label>
						<select
								class="form-control" id="tacayr" name="tacayr">
								<option value="">Select Any One</option>
								<%
								AcademicYearService ayservice = new AcademicYearService();
								AcademicYearBean aybean = new AcademicYearBean();
								

								List<AcademicYearBean> rlBean = ayservice.getAcademicYearList();
								Iterator<AcademicYearBean> iraay = rlBean.listIterator();
								while (iraay.hasNext()) {
									AcademicYearBean sbd = new AcademicYearBean();
									sbd = (AcademicYearBean) iraay.next();
								%>
								<option value="<%=sbd.getAcadid()%>"><%=sbd.getAcademicyear()%></option>
								<%
								}
								%>
							</select>
					</div>
				
				<div class="form-group">
						<label for="tgetdept">Departments</label>
						<select class="form-control" id="tgetdept" name="tgetdept"  required>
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
					<option value="<%= sbd.getDepid() %>">
                <%= sbd.getDepcode() %> -- <%= sbd.getDepartmentname() %>
            </option>
					<% }
					  %>
                        </select>
					</div>
					
					<div class="form-group"><button class="btn btn-info" onclick="getacaddepdetails()">GET DETAILS</button></div>
					<div class="form-group"><button type="button" class="btn btn-secondary" onclick="loadallacaddept()">
    SHOW ALL
</button></div>
				</div></div>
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
						<th>ATTACHMENT</th>
						<th>TOTAL AMOUNT</th>
						<th>ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					<%!int x = 1;%>
					<%
					int count = 0;
					%>
					<%
					QuotationRegisterService service = new QuotationRegisterService();
					QuotationRegisterBean quoteBean = new QuotationRegisterBean();
					quoteBean.setAcademystatus("active");
					List<QuotationRegisterBean> l = service.getAllQuotationNumberlist(quoteBean);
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
						<td><%=sbean.getQuotationno() %></td>
						<td> 
    <a href="javascript:void(0)" 
       class="view-pdf-btn"
       style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
       data-depcode="<%=sbean.getDepcode()%>"
       data-file="<%=sbean.getFilename()%>">
        Requirement
    </a>
    
    and 
    
    <a href="javascript:void(0)" 
       class="btn btn-default"
       style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
       data-toggle="modal" 
       data-target="#viewquotationprep-modal"
       id="<%=sbean.getQureid()%>" 
       onclick="prevofquoteprep(this.id)">
        Preparations
    </a>
     
    
</td>
						<td><%=sbean.getTotalamount()%></td>

						<td><button class="btn btn-info" id="<%=sbean.getQureid()%>"
								data-toggle="modal" data-target="#updateacademicyear-modal"
								onclick="updatequotano(this.id)">
								<i class="fas fa-edit"></i> update
							</button>
							<button class="btn btn-warning" id="<%=sbean.getQureid()%>"
								onclick="delquoregstr(this.id)">
								<i class="fas fa-times"></i> delete
							</button>
							<button class="btn btn-info" id="<%=sbean.getQureid()%>"
								data-toggle="modal" data-target="#updatestaffphoto-modal"
								onclick="updatquoteattach(this.id)">
								<i class="fas fa-edit"></i> update attachment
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
                style="width:100%; height:600px; border:none;">
        </iframe>
      </div>

      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-dismiss="modal">
          Close
        </button>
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

	<div id="updatestaffphoto-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">

		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Change the Requirement (Attachment)</h4>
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
							onclick="updatequoatefile()">
					</div>
				</form>
			</div>
		</div>
	</div>
	
	<div id="viewquotationprep-modal" class="modal fade"
		data-backdrop="false" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form class="updatedepartment" name="updatedepartment" method="post"
					action="">
					<div class="modal-header">
						<h4 class="modal-title">Prepared Item Quotation Details</h4>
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
							onclick="updatequoatefile()">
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