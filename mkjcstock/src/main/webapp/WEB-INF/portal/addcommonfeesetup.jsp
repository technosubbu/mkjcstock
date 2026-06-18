
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Daily Quick Entry</title>

<!-- <link href="http://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.3.0/css/font-awesome.css" 
  rel="stylesheet"  type='text/css'> -->
<script src="js/client.js" type="text/javascript"></script>
<link rel="stylesheet" href="css/sansuriya.css">
</head>
<body>
	<%
		if ((session.getAttribute("uname")) != null) {
	%>
	<%
		String user = (String) session.getAttribute("uname");
			/* out.println(user); */
			String userName = null;
			String sessionID = null;
			Cookie[] cookies = request.getCookies();
			if (cookies != null) {
				for (Cookie cookie : cookies) {
					if (cookie.getName().equals("uname"))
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
			String gdelmessage = "";
			String successMessage="";
			String errorMessage="";
			String geterror = request.getParameter("error");
			String getmessage = request.getParameter("message");
			String updatemessage = request.getParameter("updatemess");
			String delmessage = request.getParameter("delmessage");
			String getdatevalue = request.getParameter("datevalue");
			String getempid = request.getParameter("empid");
			successMessage = (String) session.getAttribute("successMessage");
			errorMessage = (String) session.getAttribute("errorMessage");
			if (getmessage != "" & getmessage != null) {
				message = "Employee KG  Added Successfully   ............";
			}
			if (geterror != "" & geterror != null) {
				errormessage = geterror + "Employee KG already added";
			}
			if (updatemessage != "" & updatemessage != null) {
				umessage = "KG VALUE updated Successfully   ............";
			}
			if (updatemessage == "" & updatemessage == null) {
				message = "failed";
			}

			
			if (successMessage !=null) {
				message = successMessage;
				session.removeAttribute("successMessage");
			}
			if (errorMessage !=null) {
				errormessage = errorMessage;
				session.removeAttribute("errorMessage");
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
		if (gdelmessage != "") {
	%>
	<div class="alert alert-danger" id="danger-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=gdelmessage%>
	</div>
	<%
		}
	%>

	<div class="row">
		<section class="col-lg-5 connectedSortable">
		<div class="card">
			<div class="card-header">
			<div id="alertBox" class="alert" style="display:none;"></div>
				<h3 class="card-title">Common Fee Setup for Classes (Whole academic year)</h3>
				<!-- /.modal-content -->
			</div>
			<!-- /.card-header -->
			<div class="card-body table-responsive">
				<form autocomplete="off" class="submit-once" id="feeForm">
								
				<div class="row">	
				<div class="form-group col-lg-6">
						<label for="baseclassname">CLASSES LIST</label>
						  <% 
                         AcademicClassesService ss=new AcademicClassesService();
                        		String statusvalue="active";
                        		BaseClassBean inputBean1=new BaseClassBean();
                        		inputBean1.setStatus(statusvalue);
                       List<BaseClassBean> sb1=ss.getAllAllreadyAssignedClasslist(inputBean1);
    		  Iterator<BaseClassBean> irb=sb1.listIterator();
				while(irb.hasNext())
				{
					BaseClassBean sbd=new BaseClassBean();
					sbd=(BaseClassBean)irb.next();
					%>
						<div class="form-check" >
                        <input type="checkbox" class="form-check-input" name="setclaid" id="class_<%= sbd.getSetclaid() %>" 
                        data-acadid="<%= sbd.getAcadid() %>" value="<%= sbd.getSetclaid() %>">
                        <label class="form-check-label" for="class_<%= sbd.getSetclaid() %>"><%= sbd.getAcademicyear() %> --> <%= sbd.getBaseclassname() %></label>
                      </div>	
					
					<% }
					  %>
                      
					</div>
					
					<div class="form-group col-lg-6">
						<label for="commfeeid">Fee Type</label>
						  <%
								CommonFeeService stuservice = new CommonFeeService();
							CommonFeeBean bean = new CommonFeeBean();
										List<CommonFeeBean> stucatbean = stuservice.getAllCommonFeelist(bean);
										Iterator<CommonFeeBean> irbcate = stucatbean.listIterator();
										while (irbcate.hasNext()) {
											CommonFeeBean sbd = new CommonFeeBean();
											sbd = (CommonFeeBean) irbcate.next();
								%>
						<div class="form-check">
                        <input type="radio" class="form-check-input" name="commfeeid" id="comfee_<%= sbd.getAdfid() %>" value="<%= sbd.getAdfid() %>">
                        <label class="form-check-label" for="comfee_<%= sbd.getAdfid() %>"><%= sbd.getCommonfee() %></label>
                      </div>	
										
                   
					<% }
					  %>
                      
					</div>
					</div>
					<div class="row">
					 <div class="form-group col-lg-12">
					<label for="actyid">ACCOUNT TYPE</label>
					
								<%
								AccountTypeService service = new AccountTypeService();
							AccountTypeBean newstatusvalue = new AccountTypeBean();
							List<AccountTypeBean> beanvalue = service.getAllaccounttypelist(newstatusvalue);
										Iterator<AccountTypeBean> irbnext = beanvalue.listIterator();
										while (irbnext.hasNext()) {
											AccountTypeBean sbd = new AccountTypeBean();
											sbd = (AccountTypeBean) irbnext.next();
								%>
									<div class="form-check">
                        <input type="radio" class="form-check-input" name="actyid" id="acty_<%= sbd.getActyid() %>" value="<%= sbd.getActyid() %>">
                        <label class="form-check-label" for="acty_<%= sbd.getActyid() %>"><%= sbd.getAccounttype()%></label>
                      </div>
								<%
									}
								%>
					
					</div>
					</div>
					<div class="form-group p-0" id="normalFeeGroup">
                        <label for="feesvalue">FEE</label><span> (whole academic year (active academic year only))</span>
                        <input type="number" class="form-control" id="feesvalue" name="feesvalue" min="0" max="30000"  required value="">
                              </div>
  						
					<div id="importmessage" style="color:red;font-weight: bold;font-size:12px;"><marquee>The above is not for gender based fee (uniform fee, etc).</marquee></div> 
				</form>
			</div>
			<div class="card-footer justify-content-between" id="normalFeeFooter">
				<!-- <button type="button" class="btn btn-default">Close</button> -->
				<button  type="button" class="btn btn-primary ml-8" id="normalSetBtn" onclick="addcommfeesetup()">Set Fee</button> 
				
				<button type="reset" class="btn btn-secondary ml-2" onclick="resetFeeForm()">Reset</button>
				
				


			</div>
		</div>
		 </section>
		<section class="col-lg-7 connectedSortable">
		<div class="card">
			<div class="card-header">
				<div class="card-tools">
				
				
				<div class="btn btn-light">
     	<i class="fas fa-file-pdf"></i> 
     	<%String setstatus="active"; %>
     	<a onclick="location.href='CommonFeeSetPrintClasReport?setstatus=<%=setstatus%>'">FEES REPORT</a>
                
		</div>
				
					<button type="button" class="btn btn-tool"
						data-card-widget="collapse">
						<i class="fas fa-minus"></i>
					</button>
					<button type="button" class="btn btn-tool"
						data-card-widget="remove">
						<i class="fas fa-times"></i>
					</button>
					
		
				</div>
				
				<h3 class="card-title">CLass wise Tuition fees list</h3>
				<div class="card-tools form-inline">
				
					
				</div>
				
			</div>
			<div class="card-body table-responsive p-0">
				<table id="dataTable"
					class="table table-head-fixed table-hover text-nowrap display" style="width: 100%">
					<thead>
						<tr>
							<th>SI. NO.</th>
							<th>CLASS NAME</th>
							<th>FEE TYPE</th>
							<th>ACCOUNT</th>
							<th>FEE AMOUNT</th>
							
							<th>ACTION</th>
						</tr>
					</thead>
					<tbody id="tbodyid">
						<%!int x1 = 1;%>
						<%
							int count1 = 0;
						%>
						<%
						CommonFeeService ss3 = new CommonFeeService();
						CommonFeeBean inputBean=new CommonFeeBean();
								List<CommonFeeBean> l2 = ss3.getCommonFeeSetupDetails(inputBean);
								Iterator<CommonFeeBean> itr2 = l2.listIterator();
								while (itr2.hasNext()) {
									if (count1 % 2 == 0) {
										CommonFeeBean sb = (CommonFeeBean) itr2.next();
						%>
						<tr>
							<td><%=x1%>.<%
								x1++;
							%></td>
						
							<td><%=sb.getAcademicyear()%> -- <%=sb.getBaseclassname()%></td>
							<TD><%=sb.getCommonfee() %></TD>
							<TD><%=sb.getAccounttype() %></TD>
							<td class="fees">Rs.<%=sb.getAmount()%></td>
							<td>
                <button class="btn btn-warning" data-id="<%= sb.getComfeesid() %>"
                         onclick="deletecommonfeesetup(this)">
                  <i class="fas fa-times"></i> delete
                </button></td>
						</tr>
						<%
							}
									count1++;
						%>
						<%
							}
						%>
						<%
							if (count1 == 0) {
						%>
						 <tr><td colspan="7" class="text-center text-danger">No Records Found</td></tr>
						<%
							}
						%>
					</tbody>
					<%
						x1 = 1;
					%>
				</table>
			</div>
		</div>
		</section>
	</div>
	
	

	
	<!-- main -->

	


	<%
		} else {
			HttpSession session1 = request.getSession();
			session1.removeAttribute("uname");
			System.out.println("College management User=" + session1.getAttribute("uname"));
			session1.invalidate();
			response.sendRedirect(request.getContextPath() + "/index.html");

		}
	%>

</body>
<script>function resetFeeForm() {
    document.getElementById("feeForm").reset();
}</script>
</html>