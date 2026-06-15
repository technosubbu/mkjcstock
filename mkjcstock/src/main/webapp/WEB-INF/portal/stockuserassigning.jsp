<%@page import="com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.assignstafdept.AssignStaffintoDeptService"%>

<%@page import="com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService"%>
<%@page import="com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService"%>


<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>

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
    if((session.getAttribute("username"))!=null)
    {
    %>
<%
String user = (String) session.getAttribute("username");
/* out.println(user); */
String userName = null;
String sessionID = null;
Cookie[] cookies = request.getCookies();
if(cookies !=null){
for(Cookie cookie : cookies){
    if(cookie.getName().equals("username")) userName = cookie.getValue();
    if(cookie.getName().equals("JSESSIONID")) sessionID = cookie.getValue();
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
          <div class="col-12">
            <div class="card">
              <div class="card-header">
                <h3 class="card-title">Stock User Assigning List </h3>
          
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
    <button type="button" class="btn btn-light" onclick="downdeptinchnamereport()">
                    <i class="fas fa-file-pdf"></i> 
                  PDF
       </button>
</div>
</div>

<div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#adddept-modal">
                    <i class="fas fa-plus"></i> Add
                  </button>
</div>
</div>

<div class="card-tools">
<div class="col">
    <button type="button" class="btn btn-dark" id="userprofiles">
                    <i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
                  </button>
</div>
</div>
      
</div>
          </div>
            </div>
          </div>
          
<div id="adddept-modal" class="modal fade" id="modal-default" data-backdrop="false" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
          <div class="modal-content">
            <form class="adddepartment" name="adddepartment" method="post" action="">
                <div class="modal-header">
              <h4 class="modal-title">ASSIGN THE DEPARTMENT</h4>
              <button type="button" class="close" data-dismiss="modal" aria-label="Close">
              <span aria-hidden="true">&times;</span>
              </button>
            </div>
            
            <div class="modal-body">
            
            <div class="form-group">
                      <label for="departmentname">DEPARTMENT<span>**</span></label>
                                  			
            			<select class="form-control" id="departmentname" name="departmentname">
        				<option value="">Select Any One</option>
        					<% 
        					DepartmentSettingsService service=new DepartmentSettingsService();
                    		  DepartmentSettingsBean bean=new DepartmentSettingsBean();	  
        			   //String activestatus="active";
        			  // bean.setStatus(activestatus);
                       List<DepartmentSettingsBean> listBean=service.getFilterBasedDepartmentNameList(bean);
    		  		   Iterator<DepartmentSettingsBean> acairb=listBean.listIterator();
				       while(acairb.hasNext())
				    {
				    	   DepartmentSettingsBean sbd=new DepartmentSettingsBean();
					sbd=(DepartmentSettingsBean)acairb.next();
					%>
       		 <option value="<%=sbd.getDepid()%>"><%=sbd.getDepartmentname()%></option>
        			<%} %>
    			</select>                   
                      
                      </div>
                      
                                         
                      <div class="form-group">
                      <label for="stockusersname">STOCK USERS<span>**</span></label>
                                  			
            			<select class="form-control getstaffuserphoto" id="stockusersname" 
            			name="stockusersname">
        				<option value="">Select Any One</option>
        				<% 
        				StockUserProfilesService roomService=new StockUserProfilesService();
                    	StockUserProfileBean rbean=new StockUserProfileBean();	  
        			   //String activestatus="active";
        			  // bean.setStatus(activestatus);
                       List<StockUserProfileBean> rlistBean=roomService.getFilterBasedStockUserNameList(rbean);
    		  		   Iterator<StockUserProfileBean> racairb=rlistBean.listIterator();
				       while(racairb.hasNext())
				    {
				    	   StockUserProfileBean sbd=new StockUserProfileBean();
					sbd=(StockUserProfileBean)racairb.next();
					%>
       		 	<option value="<%=sbd.getUserid()%>"><%=sbd.getStaffname()%></option>
        			<%} %>	
    				</select>                   
                      
                      </div>
            		<div class="row">
                     <div class="col-6">
                      
    				<div class="card">
        <div class="card-header">
            Staff Photo
        </div>
        <div class="card-body">
            <div id="photoget1">
                <img src="default-user.jpg"
                     
                     alt="Staff Photo">
            	</div>
        			</div>
    					</div>
							</div>
							<div class="col-6">
                      <div class="form-group">
                      <label for="description">DESCRIPTION <span>**</span></label>
                      <textarea class="form-control" rows="8" id="description" name="description" maxlength="299" 
                      title="Enter stock user assigning description" required>DESCRIPTION</textarea>
                      </div>
							</div>
							</div>
            		</div>
              
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button" class="btn btn-primary" value="Add" onclick="addstaffuserassigning()">
            </div> 
              </form>
              </div>
              
            </div>
          </div>
           
      <div class="card">
            
              <div class="card-body table-responsive p-0 empbasic">
                <table id="dataTable" class="table table-head-fixed table-hover text-nowrap" class="display" style="width:100%">
                  <thead>
                    <tr>
                      <th>SI. NO.</th>
					  <th>DEPARTMENT</th>
					  <th>PHOTO</th>
                      <th>STAFF NAME</th>
                      <th>USER NAME</th>
                      <th>STATUS</th>
                      <th>ACTION</th>
                      </tr>
                  </thead>
                  <tbody id="tbodyid">
                    <%! int x = 1; %>
                      <%int count=0; %>
                  <% AssignStaffintoDeptService ss=new AssignStaffintoDeptService();
                  AssignUsertoDeptBean bbean=new AssignUsertoDeptBean();
     List<AssignUsertoDeptBean> l=ss.getAllAssignStockUserintoDepartment(bbean);
Iterator<AssignUsertoDeptBean> itr=l.listIterator();
while(itr.hasNext())
{
    if(count%2==0){
    	AssignUsertoDeptBean sb=(AssignUsertoDeptBean)itr.next();
%>
                    <tr>
                    <td><%=x %>.<%x++;%></td>
                      <td><%=sb.getDepartmentname()%></td>
                      <td class="pop">
				
                <img src=${pageContext.request.contextPath}/StockUserImageDelivery?file=<%=sb.getPhoto() %> 
                id="<%=sb.getUserid()%>" alt="Photo Not Available" title="Staff Photo" 
                     width="100px" height="100px"> 
                   	</td>
                      <td><%=sb.getStaffname() %></td>
                      <td title="<%=sb.getDescription() %>"><%=sb.getUsername() %></td>
                 
                      <td><span><%=sb.getStatus() %></span></td>
                      <td><button class="btn btn-info" id="<%=sb.getAsusdeid() %>" data-toggle="modal" 
                      data-target="#updatefloor-modal" onclick="updatestaffassign(this.id)">
                    <i class="fas fa-edit"></i> update
                  </button>
                  <button class="btn btn-warning" id="<%=sb.getAsusdeid() %>" 
                  onclick="deletestaffuserassign(this.id)">
                    <i class="fas fa-times"></i> delete
                  </button></td>
                    </tr>
                    <%}count++; %>
   <% }%>
   <% if(count==0){ %>
   <tr class="empty"><td>No Records Found</td></tr><%}%>
                  </tbody>
                  <%x=1;%>
                </table>
              </div>
              </div>
            <div id="updateacademicyear-modal" class="modal fade" data-backdrop="false" tabindex="-1" aria-hidden="true">
                      
        		<div class="modal-dialog">
          		<div class="modal-content">
            	<form class="updatedepartment" name="updatedepartment" method="post" action="">
                <div class="modal-header">
              	<h4 class="modal-title">Update User Department</h4> 
              	<button type="button" class="close" data-dismiss="modal" aria-label="Close">
             	<span aria-hidden="true">&times;</span>
             	</button>
            	</div>
 
            <div class="modal-body" id="updatedeptmodalbodycontent"> </div>
            
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button"  class="btn btn-primary" value="Update" onclick="updateuserdepartmentvalues()">
            </div> 
            </form>
              </div>
              </div>
          
            </div>
          
<%} 
    else
    {
        
        HttpSession session1 = request.getSession();
        session1.removeAttribute("username");
        
        session1.invalidate();
        response.sendRedirect(request.getContextPath());
    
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