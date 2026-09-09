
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
		<section class="col-lg-5 connectedSortable">
		<div class="card">
			<div class="card-header">
			<div id="alertBox" class="alert" style="display:none;"></div>
				<h3 class="card-title">EMPTY CODE GENERIC ITEM LIST </h3>
				<!-- /.modal-content -->
			</div>
			<!-- /.card-header -->
			<div class="card-body table-responsive">
				<form autocomplete="off" class="submit-once" id="feeForm">
				<div class="row">	
				<div class="form-group col-lg-12">
						<label for="genitemname">GENERIC ITEM NAME</label>
						<select class="form-control getgenitemphoto" id="genitemname" name="genitemname" >
						<option value="">Select any one</option>
						  <%GenItemSettingsService ss=new GenItemSettingsService();
                        GenericItemSettingsBean inputBean1=new GenericItemSettingsBean();
              			List<GenericItemSettingsBean> sb1=ss.getEmptyGenericItemlist(inputBean1);
    		  			Iterator<GenericItemSettingsBean> irb=sb1.listIterator();
						while(irb.hasNext())
						{
						GenericItemSettingsBean sbd=new GenericItemSettingsBean();
						sbd=(GenericItemSettingsBean)irb.next();
						%>
						<option value="<%=sbd.getGenitemid()%>"> <%=sbd.getGenitemname() %></option>
						<% }%>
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
					
					<div class="row">
					<div class="col-12">
					<div class="form-group">
					<label for="genitemcode">ITEM CODE <small>(Only enter three characters)</small></label>
					<div class="input-group mb-3">
					
						<span class="input-group-text">
						<b style="font-weight: bold; color: red; font-size: 14px;">
						GI</b></span>
						<input type="text" class="form-control" 
						title="Enter the only three characters" 
						id="genitemcode" name="genitemcode" value="" maxlength="3" required="" 
						style="font-weight: bold; color: #333333; font-size: 22px;">
					</div>
					</div>				
					</div>
					</div>
								
					<!-- <div id="importmessage" style="color:red;font-weight: bold;font-size:12px;"><marquee>The above is not for gender based fee (uniform fee, etc).</marquee></div> --> 
				</form>
			</div>
			<div class="card-footer justify-content-between" id="normalFeeFooter">
				<!-- <button type="button" class="btn btn-default">Close</button> -->
			<button type="reset" id="genericitem" class="btn btn-dark ml-2"> 
                    <i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
                  </button>
			<button type="button" class="btn btn-primary ml-8" id="normalSetBtn" onclick="addgenitemcode()">Add Code</button> 
			
			</div>
		</div>
		 </section>
		<section class="col-lg-7 connectedSortable">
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
							<th>GENERIC ITEM</th>
							<th>ITEM CODE</th>
							<th>ACTION</th>
						</tr>
					</thead>
					<tbody id="tbodyid">
						<%!int x1 = 1;%>
						<%
							int count1 = 0;
						%>
						<%
						GenItemSettingsService ss3 = new GenItemSettingsService();
						GenericItemSettingsBean inputBean=new GenericItemSettingsBean();
								List<GenericItemSettingsBean> l2 = ss3.getAllGenericNamelist(inputBean);
								Iterator<GenericItemSettingsBean> itr2 = l2.listIterator();
								while (itr2.hasNext()) {
									if (count1 % 2 == 0) {
										GenericItemSettingsBean sb = (GenericItemSettingsBean) itr2.next();
						%>
						<tr>
							<td><%=x1%>.<%
								x1++;
							%></td>
							<td><%=sb.getGenitemname() %></td>
							<td><%=sb.getGenitemcode()%></td>
							<td>
                <button class="btn btn-warning" id="<%= sb.getGenitemid()%>"
                         onclick="delgenitemcode(this.id)">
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