<%@page import="com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean"%>
<%@page import="com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService"%>
<%@page import="com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService"%>
<%@page import="com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean"%>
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
String message="";
String errormessage="";
String umessage="";
String delmessage="";
String successMessage="";
String errorMessage="";
String getdelmessage="";
String geterror=request.getParameter("error");
String getmessage = request.getParameter("message");
String updatemessage=request.getParameter("updatemess");
successMessage = (String) session.getAttribute("successMessage");
errorMessage = (String) session.getAttribute("errorMessage");
getdelmessage = (String) session.getAttribute("delmessage");
if (successMessage !=null) {
	message = successMessage;
	session.removeAttribute("successMessage");
}
if (errorMessage !=null) {
	errormessage = errorMessage;
	session.removeAttribute("errorMessage");
}
if (getdelmessage !=null) {
	delmessage = getdelmessage;
	session.removeAttribute("delmessage");
}
%>
<% if (message!="") {%>
  <div class="alert alert-success" id="success-alert">
  <button type="button" class="close" data-dismiss="alert">x</button>
  <strong>Success! </strong> <%= message %>
</div>     
<% } %>
        
        <% if (errormessage!="") {%>
   <div class="alert alert-warning" id="warning-alert">
<button type="button" class="close" data-dismiss="alert">x</button>
  <strong>Warning! </strong> <%= errormessage %>
</div>
   <% } %>     
            
             <% if (umessage!="") {%>
   <div class="alert alert-info" id="info-alert">
<button type="button" class="close" data-dismiss="alert">x</button>
  <strong>Info! </strong> <%= umessage %>
</div>
   <% } %>
                
                  <% if (delmessage!="") {%>
   <div class="alert alert-danger" id="danger-alert">
<button type="button" class="close" data-dismiss="alert">x</button>
  <strong>Info! </strong> <%= delmessage %>
</div>
   <% } %>

	<div class="row">
		<section class="col-lg-4 connectedSortable">
		<div class="card">
			<div class="card-header">
			<div id="alertBox" class="alert" style="display:none;"></div>
				<h3 class="card-title">GENERIC ITEM SPECIFICATION LIST </h3>
				
			</div>
			
			<div class="card-body table-responsive">
				<form autocomplete="off" class="submit-once" id="feeForm">
				<div class="row">	
				<div class="form-group col-lg-12">
				<label for="genitemname">GENERIC ITEM SPECIFICATION</label>
					<select class="form-control genitmspecitmcode" id="genitemid" name="genitemname" >
						<option value="">Select any one</option>
						<%GenItemSettingsService ss=new GenItemSettingsService();
                        	GenericItemSettingsBean inputBean1=new GenericItemSettingsBean();
              				List<GenericItemSettingsBean> sb1=ss.getGenericItemSpecificationlist(inputBean1);
    		  				Iterator<GenericItemSettingsBean> irb=sb1.listIterator();
							while(irb.hasNext())
							{
							GenericItemSettingsBean sbd=new GenericItemSettingsBean();
							sbd=(GenericItemSettingsBean)irb.next();
						%>
						<option value="<%=sbd.getGitpid()%>" data-genitemid="<%=sbd.getGenitemid()%>"> 
						<%=sbd.getGenitemname()%>--(<%=sbd.getGenitemcode() %>)</option>
						<%}%>
                      </select>
					</div>
					</div>
					
					<div class="row">
					<div class="form-group col-lg-12">
					<div class="card">
        				<div class="card-header">
            				Generic Item Photo
        				</div>
        			<div class="card-body">
            		<div id="photoget1">
                		<img src="default-user.jpg" alt="Generic Item Photo">
            		</div>
        			</div>
    				</div>
					</div>
					</div>
																	
					<!-- <div id="importmessage" style="color:red;font-weight: bold;font-size:12px;"><marquee>The above is not for gender based fee (uniform fee, etc).</marquee></div> --> 
				</form>
			</div>
			
		</div>
		 </section>
		<section class="col-lg-8 connectedSortable">
		<div class="card">
			<div class="card-header">
				<div class="card-tools">
					<button type="button" class="btn btn-tool"
						data-card-widget="collapse">
						<i class="fas fa-minus"></i>
					</button>
					<button type="button" class="btn btn-tool"
						data-card-widget="remove">
						<i class="fas fa-times"></i>
					</button>
				</div>
				
				<h3 class="card-title">Assigned Generic Item Code</h3>
				<div class="card-tools form-inline">
									
				</div>
				
			</div>
			<div class="card-body p-0 custom-scrollbar">
				 <table id="dataTable"
					class="table table-head-fixed table-hover text-nowrap" style="width: 100%">
					<thead>
						<tr>
							<th>SI. NO.</th>
							<th>PHOTO</th>
							<th>GENERIC ITEM</th>
							<th>ITEM CODE</th>
							<th>ACTION</th>
						</tr>
					</thead>
					<tbody id="diffgenitemimg"></tbody>
				 </table> 
			</div>
		</div>
		</section>
	</div>
	<%
		} else {
			HttpSession session1 = request.getSession();
			session1.removeAttribute("username");
			System.out.println("College management User=" + session1.getAttribute("username"));
			session1.invalidate();
			response.sendRedirect(request.getContextPath() + "/index.html");

		}
	%>
</body>
<script src="<%= request.getContextPath() %>/assets/js/jquery.dataTables.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/dataTables.bootstrap4.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/dataTables.responsive.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/responsive.bootstrap4.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/jquery-validation/jquery.validate.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/jquery-validation/jquery.validate.min.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/jquery-validation/additional-methods.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/client.js" type="text/javascript"></script>

</html>