
<%@page import="com.mkjcstock.bean.general.stocksettings.assignprotoitem.PropertiesAssigningtoItemBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.assignprotoitem.AssignPro2itemService"%>
<%@page import="com.mkjcstock.service.general.stocksettings.genitemproperty.GenItemPropertySettingsService"%>
<%@page import="com.mkjcstock.bean.general.stocksettings.genericitemproperties.GenericItemPropertiesSettingsBean"%>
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
				<h3 class="card-title">GENERIC ITEM WISE PROPERTY LIST </h3>
				<!-- /.modal-content -->
			</div>
			<!-- /.card-header -->
			<div class="card-body table-responsive">
				<form autocomplete="off" class="submit-once" id="feeForm">
								
				<div class="row">	
				<div class="form-group col-lg-6">
						<label for="baseclassname">PROPERTY'S LIST</label>
						  <% 
						  GenItemPropertySettingsService ss=new GenItemPropertySettingsService();
                        		String statusvalue="active";
								GenericItemPropertiesSettingsBean inputBean1=new GenericItemPropertiesSettingsBean();
                        		inputBean1.setStatus(statusvalue);
                       List<GenericItemPropertiesSettingsBean> sb1=ss.getAllGenericNamePropertyList(inputBean1);
    		  Iterator<GenericItemPropertiesSettingsBean> irb=sb1.listIterator();
				while(irb.hasNext())
				{
					GenericItemPropertiesSettingsBean sbd=new GenericItemPropertiesSettingsBean();
					sbd=(GenericItemPropertiesSettingsBean)irb.next();
					%>
						<div class="form-check" >
                        <input type="checkbox" class="form-check-input" name="gitpid" id="class_<%= sbd.getGitpid()%>" 
                        data-acadid="<%= sbd.getGitpid() %>" value="<%= sbd.getGitpid() %>">
                        <label class="form-check-label" for="class_<%= sbd.getGitpid() %>"><%= sbd.getPropertyname()%></label>
                      </div>	
					
					<% }
					  %>
                      
					</div>
					
					<div class="form-group col-lg-6">
						<label for="commfeeid">GENERIC ITEM LIST</label>
						  <%
						  GenItemSettingsService stuservice = new GenItemSettingsService();
								GenericItemSettingsBean bean = new GenericItemSettingsBean();
										List<GenericItemSettingsBean> stucatbean = stuservice.getAllGenericNamelist(bean);
										Iterator<GenericItemSettingsBean> irbcate = stucatbean.listIterator();
										while (irbcate.hasNext()) {
											GenericItemSettingsBean sbd = new GenericItemSettingsBean();
											sbd = (GenericItemSettingsBean) irbcate.next();
								%>
						<div class="form-check">
                        <input type="radio" class="form-check-input" name="genitemid" id="comfee_<%= sbd.getGenitemid() %>" value="<%= sbd.getGenitemid() %>">
                        <label class="form-check-label" for="comfee_<%= sbd.getGenitemid() %>"><%= sbd.getGenitemname() %></label>
                      </div>	
										
                   
					<% }
					  %>
                      
					</div>
					</div>
					
					
  						
					<!-- <div id="importmessage" style="color:red;font-weight: bold;font-size:12px;"><marquee>The above is not for gender based fee (uniform fee, etc).</marquee></div> --> 
				</form>
			</div>
			<div class="card-footer justify-content-between" id="normalFeeFooter">
				<!-- <button type="button" class="btn btn-default">Close</button> -->
				
				<button type="reset" id="genericitemproperties" class="btn btn-dark ml-2" onclick="()"> 
                    <i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
                  </button>
				
				<button  type="button" class="btn btn-primary ml-8" id="normalSetBtn" onclick="addprosettoitem()">Set Property</button> 
				
				<button type="button" class="btn btn-light ml-8" id="downprotoitemreport">
				<i class="fas fa-file-excel"></i> &nbsp; EXCEL</button>
				
				


			</div>
		</div>
		 </section>
		<section class="col-lg-7 connectedSortable">
		<div class="card">
			<div class="card-header">
				<div class="card-tools">
				
				
				<%-- <div class="btn btn-light">
     	<i class="fas fa-file-pdf"></i> 
     	<%String setstatus="active"; %>
     	<a onclick="location.href='CommonFeeSetPrintClasReport?setstatus=<%=setstatus%>'">REPORT</a>
                
		</div> --%>
				
					<button type="button" class="btn btn-tool"
						data-card-widget="collapse">
						<i class="fas fa-minus"></i>
					</button>
					<button type="button" class="btn btn-tool"
						data-card-widget="remove">
						<i class="fas fa-times"></i>
					</button>
					
		
				</div>
				
				<h3 class="card-title">Assigned Properties Item List</h3>
				<div class="card-tools form-inline">
				
					
				</div>
				
			</div>
			<div class="card-body table-responsive p-0">
				 <table id="dataTable"
					class="table table-head-fixed table-hover text-nowrap display" style="width: 100%">
					<thead>
						<tr>
							<th>SI. NO.</th>
							<th>ITEM NAME</th>
							<th>PROPERTY</th>
							<th>ACTION</th>
						</tr>
					</thead>
					<tbody id="tbodyid">
						<%!int x1 = 1;%>
						<%
							int count1 = 0;
						%>
						<%
						AssignPro2itemService ss3 = new AssignPro2itemService();
						PropertiesAssigningtoItemBean inputBean=new PropertiesAssigningtoItemBean();
								List<PropertiesAssigningtoItemBean> l2 = ss3.getAllAssignedProertiestoGenericItems(inputBean);
								Iterator<PropertiesAssigningtoItemBean> itr2 = l2.listIterator();
								while (itr2.hasNext()) {
									if (count1 % 2 == 0) {
										PropertiesAssigningtoItemBean sb = (PropertiesAssigningtoItemBean) itr2.next();
						%>
						<tr>
							<td><%=x1%>.<%
								x1++;
							%></td>
						
							<td><%=sb.getGenericitemname()%></td>
							<TD><%=sb.getPropertyname() %></TD>
							
							<td>
                <button class="btn btn-warning" id="<%= sb.getProsid() %>"
                         onclick="deleteasspropertogenitem(this.id)">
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