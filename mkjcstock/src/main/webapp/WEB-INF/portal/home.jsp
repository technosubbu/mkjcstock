<%@page import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%
    response.setHeader("Cache-Control","no-cahe,no-store,must-revalidate");
    response.setHeader("Pragma","no-cache");
    response.setHeader("Expires","0");
    response.setDateHeader ("Expires", -1); 
%>

<!DOCTYPE html>
<html>
<%@page language="java" pageEncoding="UTF-8" %>
<%@page import="java.io.PrintWriter"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="jakarta.servlet.http.Cookie" %>

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>MKJC</title>

  
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/all.min.css">
  
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/tempusdominus-bootstrap-4.min.css">
  
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/adminlte.min.css">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/fontawesome.min.css">
  <link rel="icon" type="image/x-icon" href="<%= request.getContextPath() %>/assets/img/logo.png">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/dataTables.bootstrap4.min.css">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/responsive.bootstrap4.min.css">
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/sansuriya.css">
	
	<style>
	
	#scrolltobtn {
/*   display: none; */
  position: fixed;
  bottom: 35px;
  right: 30px;
  z-index: 99999999;
  font-size: 10px;
  border: none;
  outline: none;
  background-color: red;
  color: white;
  cursor: pointer;
  padding: 8px;
  border-radius: 50px;
}

#scrolltobtn:hover {
  background-color: #555;
}
body {
        background: #ececec;
        
    }
    /*Hidden class for adding and removing*/
    .lds-dual-ring.hidden {
        display: none;
    }


    /*Add an overlay to the entire page blocking any further presses to buttons or other elements.*/
    .overlay {
        position: fixed;
        top: 38%;
        left: 50%;
        width: 100%;
        height: 100vh;
        background: rgba(192,192,192,.8);
        z-index: 999;
        opacity: 1;
        transition: all 0.5s;
        z-index:3000;
    }

    /*Spinner Styles*/
    .lds-dual-ring {
        display: inline-block;
        width: 80px;
        height: 80px;
    }
    .lds-dual-ring:after {
        content: "";
        display: block;
        width: 64px;
        height: 64px;
        margin: 5% auto;
        border-radius: 50%;
        border: 6px solid #fff;
        border-color: #fff transparent #fff transparent;
        animation: lds-dual-ring 1.2s linear infinite;
    }
    @keyframes lds-dual-ring {
        0% {
            transform: rotate(0deg);
        }
        100% {
            transform: rotate(360deg);
        }
    }
    
    /* My company bar */
       .sansuriyabar.hidden{
      
		display: none;
		}
    .sansuriyabar
    {
       
    position:fixed;
    top: 38%;
    left: 38%;
        width: 50%;
    display:block;
    padding:5px;
    font-size:16px;
    line-height:16px;
    border-radius:30px;
    
    background: rgba(0,0,0,0.1);
    backdrop-filter: blur(10px);
      
    box-shadow:inset 0 1px 2px rgba(0,0,0,0.25),0 1px rgba(255,255,255,0.8);
    }
    .sansuriyabar span
    {
    position:relative;
    display:inline-block;
    vertical-align:middle;
    height:20px;
    border-radius:10px 10px;
    overflow:hidden;
    /* background-color: #f56982; */
    background-size: 100%;
    /*  background-image:linear-gradient(to bottom,#f2395a,#b90c2b); */
   /*  animation: sansuriyabar 10s infinite ease; */
    }
    .sansuriyabar span::after
    {
    position:absolute;
    top:0;
    left:0;
    right:0;
    bottom:0;
    content:"";
    background-size:100%;
    background-image:linear-gradient(45deg,#007bff 25%,
    								rgba(0,0,0,0) 25%,
    								rgba(0,0,0,0) 50%,
    								#007bff 50%,
    								#007bff 75%,
    								rgba(0,0,0,0) 75%,
    								rgba(0,0,0,0));
    								
    background-size:30px 30px;
    animation:sansuriyabar 0.8s infinite linear;
    }
    @keyframes sansuriyabar
    {
        0% {
            width: 0%;
        }
              
        100% {
            width: 100%;
        }
    }
    

    

</style>
	
</head>
<body onload="noBack();" onpageshow="if(event.persisted) noBack();" class="hold-transition sidebar-mini layout-fixed">
<%-- <p>Context Path: <%= request.getContextPath() %></p> --%>
<button id="scrolltobtn" title="Go to top">Top</button>
<%
String activesession=null;
 String user=null;
    if((session.getAttribute("uname"))==null)
    {
    	response.sendRedirect(request.getContextPath()+"/index.html");
    	
    }
    else
    %>
<%
user = (String) session.getAttribute("uname");
RequestDispatcher dis;
String userName = null;
String cokname=null;
String sessionID = null;
String value=null;
Cookie[] cookies = request.getCookies();
if(cookies !=null){
for(Cookie cookie : cookies){
	if(cookie.getName().equals("cookiename")) cokname = cookie.getValue();
	if(cookie.getName().equals("JSESSIONID")) sessionID = cookie.getValue();
}
}
if(cokname==null)

 response.sendRedirect(request.getContextPath()+"/index.html");
%>
<div class="wrapper">



  <!-- Navbar -->
  <nav class="main-header navbar navbar-expand navbar-white navbar-light">
    <!-- Left navbar links -->
    <ul class="navbar-nav">
      <li class="nav-item">
        <a class="nav-link" data-widget="pushmenu" href="#" role="button"><i class="fas fa-bars"></i></a>
      </li>
      <li class="nav-item d-none d-sm-inline-block">
      <script src="<%= request.getContextPath() %>/assets/js/moment.min.js"></script>
  <a href="<%=request.getContextPath()%>/HomeFile" class="nav-link">
  <i class="fa fa-home" aria-hidden="true"></i>
  Home</a>
</li>
       
     <% AcademicYearService ss=new AcademicYearService();
  List<AcademicYearBean> l=ss.getStatusBasedAcademicYearList("active");
      
	Iterator<AcademicYearBean> itr=l.listIterator();
	while(itr.hasNext())
	{
		AcademicYearBean sb=(AcademicYearBean)itr.next();
		activesession=sb.getAcademicyear();
	%>
      <li class="nav-item d-none d-sm-inline-block">
        <span class="nav-link" style="color:red"> <h3><%=activesession %></h3></span>
      </li>
       <%} 
                %>
      
    </ul>

    <!-- Right navbar links -->
    <ul class="navbar-nav ml-auto">
    
           
      
      <li class="nav-item">
        <a class="nav-link" data-widget="fullscreen" href="#" role="button">
          <i class="fas fa-expand-arrows-alt"></i>
        </a>
      </li>

      <li class="nav-item d-none d-md-inline-block d-sm-inline-block p-0">
        <div class="form-inline my-2 my-lg-0" id="clockdiv">
        
        <label><div id="clock" class="form-inline my-2 my-lg-0 "></div></label>
        
        </div>
      </li>
      
      <li class="nav-item">
      <!-- <form class="form-inline my-2 my-lg-0"> -->
        <!-- <input class="form-control mr-sm-2" type="search" placeholder="Search"> -->
        
        <form action="<%= request.getContextPath() %>/LogoutServlet" method="post">
    <input type="submit" class="btn btn-outline-success" value="Logout">
</form>
      <!-- </form> -->
    </li>
    </ul>
  </nav>
  <!-- /.navbar -->

  <!-- Main Sidebar Container -->
  <aside class="main-sidebar sidebar-dark-primary elevation-4" style="background-color: #2d625d"> <!-- dark -->
    <!-- Brand Logo -->
    <a href="" class="brand-link">
      <!-- <img src="img/collogo123.jpg" alt="Logo" class="brand-image img-circle elevation-3" style="opacity: .8"> -->
      <span class="brand-text font-weight-light"><h3><b>MKJC STOCK</b></h3></span>
    </a>

    <!-- Sidebar -->
    <div class="sidebar">
      <!-- Sidebar user panel (optional) -->
      <div class="user-panel mt-3 pb-3 mb-3 d-flex">
        <div class="image">
          <img src="img/collogo123.jpg" class="img-circle elevation-2" alt="User Image">
        </div>
        <div class="info">
          <a href="#" class="d-block" ><%=user %></a>  <!-- onclick="changeinadminpage()" -->
        </div>
      </div>

<!-- Sidebar Menu -->
      <nav class="mt-2">
        <ul class="nav nav-pills nav-sidebar flex-column" data-widget="treeview" role="menu" data-accordion="false">
                        
          <li class="nav-item">
            <a href="#" class="nav-link" style="background:#5b8c84;font-weight: bold; color:white;">
              <i class="fas fa-tachometer-alt nav-icon"></i>
              <p>
                DASHBOARD
                <i class="right fas fa-angle-left"></i>
              </p>
            </a>
            
            <ul class="nav nav-treeview">
           <li class="nav-item" id="generaldashboard">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>GENERAL</p>
                </a>
                </li>
                
                <li class="nav-item" id="academicdashboard">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>value1</p>
                </a>
                </li>
            </ul>
              </li>  
              
              <li class="nav-item">
                <a href="#" class="nav-link" style="background:#1e3934;font-weight: bold;color:white;">
                  <i class="fas fa-wrench nav-icon"></i>
                  <p>SETTINGS
                  
                  <i class="fas fa-angle-left right "></i><!-- <span class="right badge badge-danger">New</span> --></p>
                </a>
            
            <ul class="nav nav-treeview">
              <li class="nav-item">
                <a href="#" class="nav-link" style="background:#557a95;font-weight: bold; color: #F5F5F5;">
                  <i class="fas fa-hand-holding-usd nav-icon"></i>
                  <p>BASE
                  <i class="nav-icon fas fa-angle-left right"></i></p>
                </a>
                
                <ul class="nav nav-treeview">
                
                <li class="nav-item" id="academicyear">
                    <a href="#" class="nav-link">
                      <i class="far fa-circle nav-icon"></i>
                      <p>ACADEMIC YEAR</p>
                    </a>
                  </li>
                  
                 <li class="nav-item" id="villageortown">
                 <a href="#" class="nav-link">
                 <i class="far fa-circle nav-icon"></i>
                 <p>1</p>
                 </a>
                 </li>
                
                <li class="nav-item" id="staffcategory">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>2</p>
                </a>
                </li>
                
                <li class="nav-item" id="classes">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>3</p>
                </a>
                </li>
                
                <li class="nav-item" id="studentcategory">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>4</p>
                </a>
                </li>
                
                <li class="nav-item" id="accounttype">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>5</p>
                </a>
                </li>
                
                </ul>
                </ul>
                
                <ul class="nav nav-treeview">
            
              <li class="nav-item">
                <a href="#" class="nav-link" style="background:#5d5c61;font-weight: bold; color:white;">
                  <i class="fas fa-users nav-icon"></i>
                  <p>6
                  <i class="nav-icon fas fa-angle-left right"></i></p>
                </a>
            
            <ul class="nav nav-treeview">
              <li class="nav-item">
                <a href="#" class="nav-link">
                  <i class="fas fa-hand-holding-usd nav-icon"></i>
                  <p>7
                  <i class="nav-icon fas fa-angle-left right"></i></p>
                </a>
                <ul class="nav nav-treeview">
                <li class="nav-item" id="admissionfee">
                    <a href="#" class="nav-link">
                      <i class="far fa-circle nav-icon"></i>
                      <p>8</p>
                    </a>
                  </li>
                 <li class="nav-item" id="addcommonfeesetup">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>9</p>
                </a>
                </li>
                
                </ul>
                </ul>
            
            <ul class="nav nav-treeview">
              <li class="nav-item">
                <a href="#" class="nav-link">
                  <i class="fas fa-hand-holding-usd nav-icon"></i>
                  <p>10
                  <i class="nav-icon fas fa-angle-left right"></i></p>
                </a>
                <ul class="nav nav-treeview">
                <li class="nav-item" id="transportarea">
                    <a href="#" class="nav-link">
                      <i class="far fa-circle nav-icon"></i>
                      <p>11</p>
                    </a>
                  </li>
                 <li class="nav-item" id="transportareafeesetup">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>12</p>
                </a>
                </li>
                
                </ul>
                </ul>
                
                <ul class="nav nav-treeview">
              <li class="nav-item">
                <a href="#" class="nav-link">
                  <i class="fas fa-hand-holding-usd nav-icon"></i>
                  <p>13
                  <i class="nav-icon fas fa-angle-left right"></i></p>
                </a>
                <ul class="nav nav-treeview">
                <li class="nav-item" id="feecategory">
                    <a href="#" class="nav-link">
                      <i class="far fa-circle nav-icon"></i>
                      <p>14</p>
                    </a>
                  </li>
                 <li class="nav-item" id="tuitionfeesetup">
                <a href="#" class="nav-link">
                    <i class="far fa-circle nav-icon"></i>
                  <p>15</p>
                </a>
                </li>
                 
                </ul>
                </ul>
                
                </li>
                </ul>
                
          		</li>
              
               
                 
          	
          	
              
                     
             
          	
          	
          
          		
          
                  
           
          
          
          <!-- Dashboard Closed -->
          
                         
            
          		               
                </ul>
      </nav>
      <!-- /.sidebar-menu -->
    </div>
    <!-- /.sidebar -->
  </aside>

  <!-- Content Wrapper. Contains page content -->
  <div id="pagemaincontent" class="content-wrapper" style="background-color:#e3d6bb;">
    <!-- Content Header (Page header) -->
    <div class="content-header">
      <div class="container-fluid">
        <div class="row mb-2">
          <div class="col-sm-6">
            <h1 class="m-0">Dashboard</h1>
          </div><!-- /.col -->
          <!-- /.col -->
        </div><!-- /.row -->
      </div><!-- /.container-fluid -->
    </div>
    <!-- /.content-header -->

    <!-- Main content -->
    <section class="content">
     <!--  <div class="container-fluid"> -->
        <!-- Small boxes (Stat box) -->
        
        <!-- /.row -->
      
        <!-- </div> -->
        <!-- /.row (main row) -->
      <!-- /.container-fluid -->
    </section>
    <!-- /.content -->
    
    </div>
  
<!--  <div id="loader" class="lds-dual-ring hidden overlay"></div> -->
<div id="loader" class="sansuriyabar hidden">
    <span data-label="loading please wait..." style="width:100%"></span>
  </div>

  <!-- /.content-wrapper -->
  
 <!--  <div id="sidebar-overlay"></div> new overlay for dark mode -->
  
  <footer class="main-footer">
    <strong>Copyright &copy; 2026-2027 <a href="#">MKJC</a>.</strong>
    All rights reserved.
    <div class="float-right d-none d-sm-inline-block">
      <b>Version</b> 0.0.1 
    </div>
    
  </footer>
  </div>
<!-- ./wrapper -->

<!-- jQuery -->
<script src="<%= request.getContextPath() %>/assets/js/jquery/jquery.js"></script>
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
<script src="<%= request.getContextPath() %>/assets/js/client.js" type="text/javascript"></script>


	 <script>
	 
	 var contextPath = "${pageContext.request.contextPath}";
	 
	 </script>

</body>

</html>
