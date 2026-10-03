<%@page import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
     pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Academic Year Details</title>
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
%>

<!-- Append this inside academicyear.jsp -->
<% if (session.getAttribute("successMessage") != null) { %>
    <input type="hidden" id="serverSuccessMessage" value="<%= session.getAttribute("successMessage") %>">
    <% session.removeAttribute("successMessage"); %>
<% } %>

<% if (session.getAttribute("errorMessage") != null) { %>
    <input type="hidden" id="serverErrorMessage" value="<%= session.getAttribute("errorMessage") %>">
    <% session.removeAttribute("errorMessage"); %>
<% } %>
<%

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
                <h3 class="card-title">Academic Year List</h3>
                
                
          
          <div class="card-tools">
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
</div>     
<div class="card-tools">
<div class="col" id="adddept">
    <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#adddept-modal">
                    <i class="fas fa-plus"></i> Add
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
              <h4 class="modal-title">Add Academic Year</h4>
              <button type="button" class="close" data-dismiss="modal" aria-label="Close">
              <span aria-hidden="true">&times;</span>
              </button>
            </div>
            
            <div class="modal-body">
            
                      <div class="form-group">
                      <label for="acayear">Academic Year <span>**</span></label>
                      <input type="text" class="form-control" id="acayear" name="abbre" placeholder="2026-2027" maxlength="20" title="Enter academic Year like 2026-2027,2027-2028" required value="">
                      </div>
                    
                      <div class="form-group">
                      <label for="description">Description <span>**</span></label>
                      <textarea class="form-control" rows="8" id="description" name="description"  placeholder="This is first academic year" maxlength="30" title="Enter Academic year description" required>DESCRIPTION</textarea>
                      </div>
                                                         
                      </div>
              
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button" class="btn btn-primary" value="Add" onclick="academicyear()">
            </div> 
              </form>
              </div>
              
            </div>
          </div>
      
      <%-- <%}%> --%>
      
      <div class="card">
            
              <div class="card-body table-responsive p-0 empbasic">
                <table id="dataTable" class="table table-head-fixed table-hover text-nowrap" class="display" style="width:100%">
                  <thead>
                    <tr>
                    <th>SI. NO.</th>
                      <th>MEMBER CODE</th>
                      <th>MEMBER NAME</th>
                      <th>DEPARTMENT</th>
                      <th>STATUS</th>
                      <th>ACTION</th>
                      </tr>
                  </thead>
                  <tbody id="tbodyid">
                    <%! int x = 1; %>
                      <%int count=0; %>
                  <% AcademicYearService ss=new AcademicYearService();
     List<AcademicYearBean> l=ss.getLibraryTrackList();
Iterator<AcademicYearBean> itr=l.listIterator();
while(itr.hasNext())
{
    if(count%2==0){
AcademicYearBean sb=(AcademicYearBean)itr.next();
%>
                    <tr>
                    <td><%=x %>.<%x++;%></td>
                      <%-- <td><input class="checkbox" type="checkbox" name="depcheckbox" value="<%=sb.getDepid() %>"></td> --%>
                        <td>
            <%= sb.getMemberCode() != null ? sb.getMemberCode() : "" %>
        </td>

        <td>
            <%= sb.getMemberName() != null ? sb.getMemberName() : "" %>
        </td>
        <td>
            <%= sb.getMemberPrivilegeName() != null
                    ? sb.getMemberPrivilegeName()
                    : "" %>
        </td>
                      <td><span><%=sb.getStatus() %></span></td>
                      <td><button class="btn btn-info" id="<%=sb.getAcadid() %>" data-toggle="modal" data-target="#updateacademicyear-modal" onclick="updateacademicyear(this.id)">
                    <i class="fas fa-edit"></i> update
                  </button>
                  <button class="btn btn-warning delitemvalue" id="<%=sb.getAcadid() %>" onclick="deleteitem(this.id)">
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
              <h4 class="modal-title">Update Academic Year</h4> <%-- Changed from "Update Department" --%>
              <button type="button" class="close" data-dismiss="modal" aria-label="Close">
              <span aria-hidden="true">&times;</span>
              </button>
            </div>
 
            <div class="modal-body" id="updatedeptmodalbodycontent">
                </div>
            
            <div class="modal-footer justify-content-between">
              <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
              <input type="button"  class="btn btn-primary" value="Update" onclick="updatedepart()">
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