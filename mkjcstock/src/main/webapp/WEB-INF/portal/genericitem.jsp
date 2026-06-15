
<%@page import="com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService"%>
<%@page import="com.mkjcstock.utility.imagehandler.stockuserimages.StockUserImageDelivery"%>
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
                <h3 class="card-title">Stock User Profiles List</h3>
                
                
          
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
    <button type="button" class="btn btn-light" onclick="downstockuserreport()">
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

<div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-default" onclick="userassigning()">
                    <i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>USER ASSIGNING</b>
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
              <h4 class="modal-title">Add Stock Users</h4>
              <button type="button" class="close" data-dismiss="modal" aria-label="Close">
              <span aria-hidden="true">&times;</span>
              </button>
            </div>
            
            <div class="modal-body">
            		
            		<div class="form-group">
                      <label for="usertype">USER TYPE<span>**</span></label>
                     
                      <select class="form-control" id="usertype" name="usertype">
        				<option value="">Select Any One</option>
        				
       		 			<option value="admin">ADMIN</option>
       		 			<option value="user">USER</option>
        			
    			</select> 
                      </div>	
            
                      <div class="form-group">
                      <label for="staffname">STAFF NAME<span>**</span></label>
                      <input type="text" class="form-control" id="staffname" name="staffname" 
                      placeholder="STAFF NAME" maxlength="299" 
                      title="STAFF NAME MUST BE FULL NAME" required value="">
                      </div>
                      
                      <div class="form-group">
						<label for="userphotoattachmentfile">User Photo</label> <input
						type="file" class="form-control" id="userphotoattachmentfile"
						name="userphotoattachmentfile" accept="image/jpeg" 
						onchange="stockuserimageadd()"
						required>
						</div>
                      
                       <div class="form-group">
                      <label for="userEmail">EMAIL ID<span>**</span></label>
                      <input type="email" class="form-control email-validate" id="userEmail" name="userEmail" 
                      placeholder="email@domain.com" 
                      maxlength="99" title="Enter proper user email id" required value="">
                      <small class="errorMessage text-danger" style="display:none;"></small>
                      </div>
                      <!-- <div class="form-group">
                      <label for="blocode">BLOCK CODE<span>**</span></label>
                      <input type="text" class="form-control" id="blocode" name="blocode" placeholder="Enter block code" 
                      maxlength="7" title="block code" required value="">
                      </div> -->
                      <div class="form-group">
                      <label for="username">USER NAME<span>**</span></label>
                      <input type="text" class="form-control username-validate" id="username" name="username" 
                      placeholder="unique username" 
                      maxlength="20" title="Enter unique user name " required value="">
                      </div>
                      
                      <div class="form-group">
                      <label for="uppassword">PASSWORD<span>**</span></label>
                      <input type="password" class="form-control" id="uppassword" name="uppassword" 
                      placeholder="Enter your password" 
                      maxlength="20" title="Enter user password only alphabets and numbers " 
                      required value="">
                      </div>
                    
                      <div class="form-group">
                      <label for="description">DESCRIPTION <span>**</span></label>
                      <textarea class="form-control" rows="8" id="description" name="description" maxlength="299" 
                      title="Enter stock user description" required>DESCRIPTION</textarea>
                      </div>
                                      
                      </div>
              
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button" class="btn btn-primary" value="Add" onclick="addstockuserdetails()">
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
                      <th>STAFF NAME</th>
                      <th>PHOTO</th> 
                      <th>USERNAME</th>
                      <th>STATUS</th>
                      <th>ACTION</th>
                      </tr>
                  </thead>
                  <tbody id="tbodyid">
                    <%! int x = 1; %>
                      <%int count=0; %>
                  <% StockUserProfilesService ss=new StockUserProfilesService();
                  StockUserProfileBean bbean=new StockUserProfileBean();
     				List<StockUserProfileBean> l=ss.getFilterBasedStockUserNameList(bbean);
					Iterator<StockUserProfileBean> itr=l.listIterator();
					while(itr.hasNext())
					{
    				if(count%2==0){
    				StockUserProfileBean sb=(StockUserProfileBean)itr.next();
						%>
                    <tr>
                    <td><%=x %>.<%x++;%></td>
                      
                      <td><%=sb.getStaffname() %></td>
                      <td class="pop">
				
                <img src=${pageContext.request.contextPath}/StockUserImageDelivery?file=<%=sb.getPhoto() %> 
                id="<%=sb.getUserid()%>" alt="Photo Not Available" title="Staff Photo" 
                     width="100px" height="100px"> 
                   	</td>
                      <td><%=sb.getUsername()%></td>
                      <td><span><%=sb.getStatus() %></span></td>
                      <td><button class="btn btn-info" id="<%=sb.getUserid() %>" data-toggle="modal" 
                      data-target="#updateacademicyear-modal" onclick="updatestockuserpage(this.id)">
                    <i class="fas fa-edit"></i> update
                  </button>
                  <button class="btn btn-warning" id="<%=sb.getUserid() %>" onclick="deletestockuser(this.id)">
                    <i class="fas fa-times"></i> delete
                  </button>
                  <button class="btn btn-info" id="<%=sb.getUserid() %>" data-toggle="modal" 
                      data-target="#updatestaffphoto-modal" onclick="updatestockuserphoto(this.id)">
                    <i class="fas fa-edit"></i> update photo
                  </button>
                  </td>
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
              <h4 class="modal-title">Update Stock User Profile Information</h4> 
              <button type="button" class="close" data-dismiss="modal" aria-label="Close">
              <span aria-hidden="true">&times;</span>
              </button>
            </div>
 
            <div class="modal-body" id="updatedeptmodalbodycontent">
                </div>
            
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button"  class="btn btn-primary" value="Update" onclick="getupdatestockuserprofilevalues()">
            </div> 
            </form>
              </div>
              </div>
          
            </div>
            
            <div id="updatestaffphoto-modal" class="modal fade" data-backdrop="false" tabindex="-1" aria-hidden="true">
                      
        <div class="modal-dialog">
          <div class="modal-content">
            <form class="updatedepartment" name="updatedepartment" method="post" action="">
                <div class="modal-header">
              <h4 class="modal-title">Update Stock User Photo</h4> <%-- Changed from "Update Department" --%>
              <button type="button" class="close" data-dismiss="modal" aria-label="Close">
              <span aria-hidden="true">&times;</span>
              </button>
            </div>
 
            <div class="modal-body" id="updateusercontent">
            </div>
            
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button"  class="btn btn-primary" value="Update" onclick="updateuserstaffphoto()">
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