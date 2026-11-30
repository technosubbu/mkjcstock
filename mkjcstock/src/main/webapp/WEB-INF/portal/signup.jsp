<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>MKJC Stock User Registration.</title>

    <!-- Bootstrap 4 CDN -->
    
  
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/all.min.css">
  
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/tempusdominus-bootstrap-4.min.css">
  
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/adminlte.min.css">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/fontawesome.min.css">
  <link rel="icon" type="image/x-icon" href="<%= request.getContextPath() %>/assets/img/logo.png">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/dataTables.bootstrap4.min.css">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/responsive.bootstrap4.min.css">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/sansuriya.css">
	
    <style>
        body {
            background: #f4f6f9;
        }

        .signup-card {
            max-width: 450px;
            margin: 60px auto;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            background: #fff;
        }

        .title {
            font-weight: 600;
            text-align: center;
            margin-bottom: 20px;
        }
    </style>
</head>

<body style="background:#f4f6f9;">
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
<div class="signup-wrapper">

    <div class="signup-card">

        <!-- LOGO -->
        <div class="text-center mb-3">
            <img src="<%= request.getContextPath() %>/assets/img/logo.png"
                 alt="Logo"
                 style="width:80px; height:80px; object-fit:contain;">
        </div>

        <!-- TITLE -->
        <h4 class="title">Create Account for MKJC STOCK</h4>

        <form action="RegisterUser" method="post">

           <div class="form-group">
           <label for="type">Role</label>
                                <select name="type" class="form-control" id="type" required>
                                    <option value="">Select Role</option>
                                    <!-- <option value="admin">Admin</option>
                                    <option value="user">Users</option>
                                    <option value="calendar">Calendar</option>
                                    <option value="canteen">Canteen</option> -->
                                    <option value="canteenuser">Canteen User</option>
                                </select>
                            </div>
           
            <div class="form-group">
                <label for="mkjcuserstaffname">Staff Name</label>
                <input type="text" name="mkjcuserstaffname"
                       id="mkjcuserstaffname"
                       class="form-control"
                       placeholder="Salutation.First second third,degree"
                       required maxlength="300" value="">
            </div>

            <div class="form-group">
                <label for="mkjcuseruser">Username</label>
                <input type="text" name="mkjcuseruser"
                       id="mkjcuseruser"
                       class="form-control username-validate"
                       placeholder="Enter username"
                       required maxlength="300" value="">
            </div>

            <div class="form-group">
                <label for="userEmail">Email ID</label>
                <input type="email" class="form-control email-validate"
                       id="userEmail" name="userEmail"
                       placeholder="email@domain.com"
                       required maxlength="99" value="">
            </div>

            <div class="form-group">
                <label for="userpassword">Password</label>
                <input type="password" name="userpassword" id="userpassword"
                       class="form-control"
                       placeholder="Enter password"
                       required maxlength="300" value="">
            </div>

            <div class="form-group">
                <label for="ccpassword">Confirm Password</label>
                <input type="password" name="ccpassword" id="ccpassword"
                       class="form-control"
                       placeholder="Confirm password"
                       required maxlength="300" value="">
            </div>

            <button type="submit" class="btn btn-primary btn-block">
                Sign Up
            </button>

          <a href=${pageContext.request.contextPath}/ class="btn btn-link btn-block"> Already have an account? Login </a>

        </form>
    </div>
</div>

<!-- Bootstrap JS --><script src="<%= request.getContextPath() %>/assets/js/jquery/jquery.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/jquery/jquery.min.js"></script>
<!-- jQuery UI 1.11.4 -->
<script src="<%= request.getContextPath() %>/assets/js/jquery-ui/jquery-ui.min.js"></script>
<!-- Resolve conflict in jQuery UI tooltip with Bootstrap tooltip -->
<script>
  $.widget.bridge('uibutton', $.ui.button)
  
</script>
<script src="<%= request.getContextPath() %>/assets/js/bootstrap.bundle.min.js"></script>


<script src="<%= request.getContextPath() %>/assets/js/jquery.dataTables.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/dataTables.bootstrap4.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/dataTables.responsive.min.js"></script>
<script src="<%= request.getContextPath() %>/assets/js/responsive.bootstrap4.min.js"></script>
<!-- Tempusdominus Bootstrap 4 -->
<script src="<%= request.getContextPath() %>/assets/js/moment.min.js"></script>
<!-- <script src="https://www.gstatic.com/charts/loader.js"></script> -->
<script src="<%= request.getContextPath() %>/assets/js/tempusdominus-bootstrap-4.min.js"></script>

<!-- AdminLTE App -->
<script src="<%= request.getContextPath() %>/assets/js/adminlte.js"></script>
<!-- AdminLTE for demo purposes -->

<script src="<%= request.getContextPath() %>/assets/js/jquery-validation/jquery.validate.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/jquery-validation/jquery.validate.min.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/jquery-validation/additional-methods.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/form-validation.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/assets/js/login.js" type="text/javascript"></script>
</body>
</html>