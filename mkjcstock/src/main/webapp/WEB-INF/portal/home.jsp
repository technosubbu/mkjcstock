<%@page import="java.util.Map"%>
<%@page
	import="com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService"%>
<%@page
	import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page
	import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%
response.setHeader("Cache-Control", "no-cahe,no-store,must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setHeader("Expires", "0");
response.setDateHeader("Expires", -1);
%>

<!DOCTYPE html>
<html>
<%@page language="java" pageEncoding="UTF-8"%>
<%@page import="java.io.PrintWriter"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="jakarta.servlet.http.Cookie"%>

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>MKJC</title>


<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/all.min.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/tempusdominus-bootstrap-4.min.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/adminlte.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/fontawesome.min.css">
<link rel="icon" type="image/x-icon"
	href="<%=request.getContextPath()%>/assets/img/logo.png">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/responsive.bootstrap4.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/sansuriya.css">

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
	background: rgba(192, 192, 192, .8);
	z-index: 999;
	opacity: 1;
	transition: all 0.5s;
	z-index: 3000;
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

@
keyframes lds-dual-ring { 0% {
	transform: rotate(0deg);
}
100%
{
transform:rotate(360deg);
}
}

/* Core anchor wrapper layer constraint */
.content-wrapper {
	position: relative;
	/* CRUCIAL: Keeps the absolute loader bounded inside this container */
	min-height: 200px;
	/* Prevents collapsing when the container goes empty during HTML replacement */
}

/* Localised element background blocker */
.loader-overlay {
	display: none;
	position: absolute;
	/* Changed from fixed to follow content-wrapper dimensions */
	top: 0;
	left: 0;
	width: 100%;
	height: 100%;
	background-color: rgba(255, 255, 255, 0.85);
	/* Smooth white overlay masking content changes */
	z-index: 999;
	/* Higher than content tables but lower than global dropdowns */
	justify-content: center;
	align-items: center;
	border-radius: 4px;
}

.spinner-box {
	text-align: center;
}

.loading-spinner {
	width: 40px;
	/* Marginally downscaled for inline component integration layouts */
	height: 40px;
	margin: 0 auto 12px auto;
	border: 4px solid #f3f3f3;
	border-top: 4px solid #0d6efd;
	border-radius: 50%;
	animation: spin-kf 1s linear infinite;
}

.loading-text {
	font-family: system-ui, -apple-system, sans-serif;
	margin: 0;
	color: #495057;
	font-size: 20px;
	font-weight: 500;
}

@
keyframes spin-kf { 0% {
	transform: rotate(0deg);
}
100%{
transform:rotate(360deg);
}
}
</style>
</head>
<body onload="noBack();" onpageshow="if(event.persisted) noBack();"
	class="hold-transition sidebar-mini layout-fixed">
	<%-- <p>Context Path: <%= request.getContextPath() %></p> --%>
	<button id="scrolltobtn" title="Go to top">Top</button>
	<%
	String activesession = null;
	String user = null;
	if ((session.getAttribute("username")) == null) {
		response.sendRedirect(request.getContextPath() + "/index.html");

	} else	%>
	<%	user = (String) session.getAttribute("username");
	String photovalue = user + ".jpeg";
	RequestDispatcher dis;
	String userName = null;
	String cokname = null;
	String sessionID = null;
	String value = null;
	Cookie[] cookies = request.getCookies();
	if (cookies != null) {
		for (Cookie cookie : cookies) {
			if (cookie.getName().equals("cookiename"))
		cokname = cookie.getValue();
			if (cookie.getName().equals("JSESSIONID"))
		sessionID = cookie.getValue();
		}
	}
	if (cokname == null)
		response.sendRedirect(request.getContextPath() + "/index.html");
	%>
	<div class="wrapper">
		<!-- Navbar -->
		<nav
			class="main-header navbar navbar-expand navbar-white navbar-light">
			<!-- Left navbar links -->
			<ul class="navbar-nav">
				<li class="nav-item"><a class="nav-link" data-widget="pushmenu"
					href="#" role="button"><i class="fas fa-bars"></i></a></li>
				<li class="nav-item d-none d-sm-inline-block"><script
						src="<%=request.getContextPath()%>/assets/js/moment.min.js"></script>
					<a href="<%=request.getContextPath()%>/HomeFile" class="nav-link">
						<i class="fa fa-home" aria-hidden="true"></i> Home
				</a></li>

				<%
				AcademicYearService cuacademicyear = new AcademicYearService();
				List<AcademicYearBean> l = cuacademicyear.getStatusBasedAcademicYearList("active");

				Iterator<AcademicYearBean> itraca = l.listIterator();
				while (itraca.hasNext()) {
					AcademicYearBean sb = (AcademicYearBean) itraca.next();
					activesession = sb.getAcademicyear();
				%>
				<li class="nav-item d-none d-sm-inline-block"><span
					class="nav-link" style="color: red">
						<h3><%=activesession%></h3>
				</span></li>
				<%
				}
				%>

			</ul>

			<!-- Right navbar links -->
			<ul class="navbar-nav ml-auto">
				<li class="nav-item"><a class="nav-link"
					data-widget="fullscreen" href="#" role="button"> <i
						class="fas fa-expand-arrows-alt"></i>
				</a></li>

				<li class="nav-item d-none d-md-inline-block d-sm-inline-block p-0">
					<div class="form-inline my-2 my-lg-0" id="clockdiv">

						<label><div id="clock" class="form-inline my-2 my-lg-0 "></div></label>

					</div>
				</li>

				<li class="nav-item">
					<!-- <form class="form-inline my-2 my-lg-0"> --> <!-- <input class="form-control mr-sm-2" type="search" placeholder="Search"> -->

					<form action="<%=request.getContextPath()%>/LogoutServlet"
						method="post">
						<input type="submit" class="btn btn-outline-success"
							value="Logout">
					</form> <!-- </form> -->
				</li>
			</ul>
		</nav>
		<!-- /.navbar -->

		<!-- Main Sidebar Container -->
		<aside class="main-sidebar sidebar-dark-primary elevation-4"
			style="background-color: #2d625d">
			<!-- dark -->
			<!-- Brand Logo -->
			<a href="" class="brand-link"> <!-- <img src="img/collogo123.jpg" alt="Logo" class="brand-image img-circle elevation-3" style="opacity: .8"> -->
				<span class="brand-text font-weight-light"><h3>
						<b>MKJC STOCK</b>
					</h3></span>
			</a>

			<!-- Sidebar -->
			<div class="sidebar">
				<!-- Sidebar user panel (optional) -->
				<div class="user-panel mt-3 pb-3 mb-3 d-flex">
					<div class="image">
						<!--  <img src="img/collogo123.jpg" class="img-circle elevation-2" alt="User Image"> -->
						<img src=${pageContext.request.contextPath}/StockUserImageDelivery?file=
							<%=photovalue%> alt="Photo Not Available" title="User Photo"
							width="100px" height="100px">
					</div>
					<div class="info">
						<a href="#" class="d-block"><%=user%></a>
						<!-- onclick="changeinadminpage()" -->
					</div>
				</div>

				<!-- Sidebar Menu -->
				<nav class="mt-2">
					<ul class="nav nav-pills nav-sidebar flex-column"
						data-widget="treeview" role="menu" data-accordion="false">

						<!-- <li class="nav-item">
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
              </li>  -->

						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #1e3934; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									DASHBOARD <i class="right fas fa-angle-left"></i>
								</p>
						</a>

							<ul class="nav nav-treeview">
								<li class="nav-item" id="dashbordpag"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>GENERAL</p>
								</a></li>

							</ul></li>
						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #5b8c84; font-weight: bold; color: white;">
								<i class="fas fa-wrench nav-icon"></i>
								<p>
									SETTINGS <i class="fas fa-angle-left right "></i>
									<!-- <span class="right badge badge-danger">New</span> -->
								</p>
						</a>

							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"
									style="background: #557a95; font-weight: bold; color: #F5F5F5;">
										<i class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											BASE <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>

									<ul class="nav nav-treeview">
										<li class="nav-item" id="academicyear"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ACADEMIC YEAR</p>
										</a></li>
										<li class="nav-item" id="block"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>SITE SETTINGS</p>
										</a></li>
									</ul>
							</ul>

							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"
									style="background: #5d5c61; font-weight: bold; color: white;">
										<i class="fas fa-users nav-icon"></i>
										<p>
											STOCK SETTINGS <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="department"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>DEPARTMENTS</p>
										</a></li>

										<li class="nav-item" id="userprofiles"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>USER PROFILE</p>
										</a></li>
									</ul>
							</ul>

							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											GENERIC ITEM <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="genericitem"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ITEM NAME</p>
										</a></li>
										<li class="nav-item" id="genericitemproperties"><a
											href="#" class="nav-link"> <i
												class="far fa-circle nav-icon"></i>
												<p>ITEM DETAILS (properties)</p>
										</a></li>

									</ul>
							</ul>

							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											ACCOUNTS SETTINGS <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="vendorprofile"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>VENDOR PROFILES</p></a></li>

										<li class="nav-item" id="expensecate"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>INCOME / EXPENDITURE CATEGORY</p></a></li>
									</ul>
							</ul></li>

						<%QuotationRegisterService quoteregservice1 = new QuotationRegisterService();
							Map<String, Long> statusCounts1 = quoteregservice1.getQuotationStatusCounts();
							long submittedCount1 = statusCounts1.getOrDefault("submitted", 0L);
							long requestedCount1 = statusCounts1.getOrDefault("request", 0L);
							long rejectedCount1 = statusCounts1.getOrDefault("rejected", 0L);
							long approvedCount1 = statusCounts1.getOrDefault("approved", 0L);
						%>

						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #1e3934; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									QUOTATION <i class="right fas fa-angle-left"></i>
								</p> <span title="Requested Quotaiton Count"
								class="badge rounded-pill bg-info fs-6" style="font-size: 14px;">
									<%=requestedCount1%>
							</span> <span title="Approved Quotaiton Count"
								class="badge rounded-pill bg-success fs-6"
								style="font-size: 14px;"> <%=approvedCount1%>
							</span> <span title="Rejected Quotaiton Count"
								class="badge rounded-pill bg-danger" style="font-size: 14px;">
									<%=rejectedCount1%>
							</span>
						</a>
							<ul class="nav nav-treeview">
								<li class="nav-item" id="quoteregister"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>REQUIREMENT</p>
								</a></li>

								<li class="nav-item" id="quoteprep"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>QUOTATION PREPARATIONS</p>
								</a></li>

								<%QuotationRegisterService quoteregservice = new QuotationRegisterService();
								Map<String, Long> statusCounts = quoteregservice.getQuotationStatusCounts();
								long submittedCount = statusCounts.getOrDefault("submitted", 0L);
								long requestedCount = statusCounts.getOrDefault("request", 0L);
								long rejectedCount = statusCounts.getOrDefault("rejected", 0L);
								long approvedCount = statusCounts.getOrDefault("approved", 0L);%>
								<li class="nav-item" id="requestedquotation"
									style="background: #1e3934; border: 1px solid #fff; border-radius: 6px;">
									<a href="#" class="nav-link"> 
									<i class="far fa-circle nav-icon"></i>
										<p>REQUESTED</p> 
									<span title="Requested Quotaiton Count"
										class="badge rounded-pill bg-info fs-6"
										style="font-size: 14px;"> <%=requestedCount%>
									</span> 
									<span title="Approved Quotaiton Count"
										class="badge rounded-pill bg-success fs-6"
										style="font-size: 14px;"> <%=approvedCount%>
									</span> 
									<span title="Rejected Quotaiton Count"
										class="badge rounded-pill bg-danger" style="font-size: 14px;">
											<%=rejectedCount%>
									</span>
								</a>
								</li>

								<li class="nav-item" id="pricelistprep"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>PRICE LIST PREPARATION</p>
								</a></li>

								<li class="nav-item" id="pricelistcompare"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>COMPARISON</p>
								</a></li>
							</ul></li>

						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #5b8c84; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									INVOICE <i class="right fas fa-angle-left"></i>
								</p>
						</a>

							<ul class="nav nav-treeview">
								<li class="nav-item" id="invoicuplod"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>UPLOAD INVOICE</p>
								</a></li>
								<li class="nav-item" id="itemcodeupdate"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>ADD GENERAL ITEM CODE – DIFFERENT MODELS</p>
								</a></li>
								<li class="nav-item" id="itemcodespec"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>ADD GENERAL ITEM SPEC. CODE - DIFFERENT MODELS</p>
								</a></li>
								<li class="nav-item"><a href="#" class="nav-link"
									style="background: #557a95; font-weight: bold; color: #F5F5F5;">
										<i class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											REPORT <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>

									<ul class="nav nav-treeview">
										<!-- Invoice Report -->
										<li class="nav-item" id="invoicereport"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>Invoice Summary</p>
										</a></li>
										<!-- Site Settings -->
										<li class="nav-item" id="datewiseinvoicereport"><a
											href="#" class="nav-link"> <i
												class="far fa-circle nav-icon"></i>
												<p>Date Wise</p>
										</a></li>
									</ul></li>
							</ul></li>

						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #1e3934; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									QUALITY CHECK <i class="right fas fa-angle-left"></i>
								</p>
						</a>
							<ul class="nav nav-treeview">
								<li class="nav-item" id="applyqc"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>MARK AS DEFECTED</p></a></li>
								<li class="nav-item" id="appviewrdelqc"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>UPLOAD, MODIFY, DELETE</p>
								</a></li>
								<li class="nav-item" id="reportqc"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>REPORT</p>
								</a></li>
							</ul>
							</li>

						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #5b8c84; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									ALLOT ITEMS TO ROOMS<i class="right fas fa-angle-left"></i>
								</p>
						</a>
							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											GENERAL <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="alotitemtoroom"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ALLOT</p>
										</a></li>
										<li class="nav-item" id="allotroomreport"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>REPORT</p>
										</a></li>
									</ul>
							</ul>

							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											CUSTOM BUILD ITEM<i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="specalotitemtoroom"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ALLOT</p>
										</a></li>
										<li class="nav-item" id="specallotroomreport"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>REPORT</p>
										</a></li>
									</ul>
							</ul></li>
						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #1e3934; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									ROOM SHIFTING <i class="right fas fa-angle-left"></i>
								</p>
						</a>
							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											GENERAL <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="roomshift"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ROOM SHIFTING (Without Serial No.)</p></a></li>
										<li class="nav-item" id="roomshiftwithsrlno"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ROOM SHIFTING (With Serial No.)</p></a></li>
									</ul>
							</ul>
							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											Custom - Generic Item <i
												class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="roomshiftspec"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ROOM SHIFTING (Without Serial No.)</p></a></li>
										<li class="nav-item" id="roomshiftspecsrlno"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>ROOM SHIFTING (With Serial No.)</p></a></li>
									</ul>
							</ul>
							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"> <i
										class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											REPORT <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="itmwosrlno"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>Location Wise Report (Excel)</p></a></li>
										<!-- <li class="nav-item" id="roomshiftwithsrlno"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>Report 2</p></a></li> -->
									</ul>
							</ul>
							</li>
							
							<li class="nav-item">
							<a href="#" class="nav-link"
							style="background: #5b8c84; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									MKJC Grievance<i class="right fas fa-angle-left"></i>
								</p>
							</a>
							<ul class="nav nav-treeview">
								<li class="nav-item" id="raiseticket">
								<a href="#"	class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>Raise Ticket</p>
								</a>
								</li>
								
								<li class="nav-item" id="viewraisedticket">
								<a href="#"	class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>View Raised Ticket</p>
								</a>
								</li>
							</ul>
							
							
							</li>
							
						<!-- <li class="nav-item"><a href="#" class="nav-link"
							style="background: #5b8c84; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									CAMPUS CAFE <i class="right fas fa-angle-left"></i>
								</p>
						</a>
							<ul class="nav nav-treeview">
								<li class="nav-item" id="canteenuser"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>Item Add</p>
								</a></li>
								<li class="nav-item" id="canteenbilling"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>Invoice Entry</p>
								</a></li>
								<li class="nav-item" id="mkjcbilling"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>Bill Entry</p>
								</a></li>
								<li class="nav-item" id="mkjcbillprintu"><a href="#"
									class="nav-link"> <i class="far fa-circle nav-icon"></i>
										<p>Bill Print</p>
								</a></li>
							</ul></li> -->
						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #1e3934; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									CALENDAR <i class="right fas fa-angle-left"></i>
								</p>
						</a>

							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"
									style="background: #557a95; font-weight: bold; color: #F5F5F5;">
										<i class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											Schedule Manager <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>

									<ul class="nav nav-treeview">
										<li class="nav-item" id="scheduletype"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>Schedule Type</p>
										</a></li>
										<li class="nav-item" id="scheduleevents"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>Schedule Events</p>
										</a></li>
									</ul></li>
							</ul></li>
						<li class="nav-item"><a href="#" class="nav-link"
							style="background: #5b8c84; font-weight: bold; color: white;">
								<i class="fas fa-tachometer-alt nav-icon"></i>
								<p>
									MKJC MAP <i class="right fas fa-angle-left"></i>
								</p>
						</a>
							<ul class="nav nav-treeview">
								<li class="nav-item"><a href="#" class="nav-link"
									style="background: #557a95; font-weight: bold; color: #F5F5F5;">
										<i class="fas fa-hand-holding-usd nav-icon"></i>
										<p>
											Map Manager <i class="nav-icon fas fa-angle-left right"></i>
										</p>
								</a>
									<ul class="nav nav-treeview">
										<li class="nav-item" id="roomlayout"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>Add Map Data</p>
										</a></li>

										<li class="nav-item" id="viewmapdetails"><a href="#"
											class="nav-link"> <i class="far fa-circle nav-icon"></i>
												<p>View Map</p>
										</a></li>

									</ul></li>
							</ul></li>
					</ul>
				</nav>
			</div>
		</aside>

		<!-- Content Wrapper. Contains page content -->
		<div id="pagemaincontent" class="content-wrapper"
			style="background-color: #e3d6bb;">
			<!-- Content Header (Page header) -->
			<div class="content-header">
				<div class="container-fluid">
					<div class="row mb-2">
						<div class="col-sm-6">
							<h1 class="m-0">Dashboard</h1>
						</div>
					</div>
				</div>
			</div>
			<section class="content"></section>
			<!-- /.content -->
			<div id="global-loader" class="loader-overlay">
				<div class="spinner-box">
					<i class="fa fa-spinner fa-spin"
						style="font-size: 42px; color: #007bff;"></i>
					<p class="loading-text">Loading please wait...</p>
				</div>
			</div>
		</div>

		<footer class="main-footer">
			<strong>Copyright &copy; 2026-2027 <a href="http://mkjc.in/">MKJC</a>.
			</strong> All rights reserved.
			<div class="float-right d-none d-sm-inline-block">
				<b>Version</b> 0.2.3 (Alpha)
			</div>

		</footer>
	</div>
	<!-- ./wrapper -->

	<!-- jQuery -->
	<script src="<%=request.getContextPath()%>/assets/js/jquery/jquery.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery/jquery.min.js"></script>
	<!-- jQuery UI 1.11.4 -->
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-ui/jquery-ui.min.js"></script>
	<!-- Resolve conflict in jQuery UI tooltip with Bootstrap tooltip -->
	<script>
		$.widget.bridge('uibutton', $.ui.button)
	</script>
	<script
		src="<%=request.getContextPath()%>/assets/js/bootstrap.bundle.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
	<!-- Tempusdominus Bootstrap 4 -->
	<script src="<%=request.getContextPath()%>/assets/js/moment.min.js"></script>
	<!-- <script src="https://www.gstatic.com/charts/loader.js"></script> -->
	<script src="<%=request.getContextPath()%>/assets/js/tempusdominus-bootstrap-4.min.js"></script>

	<!-- AdminLTE App -->
	<script src="<%=request.getContextPath()%>/assets/js/adminlte.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
		type="text/javascript"></script>
	<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/form-validation.js"
		type="text/javascript"></script>
	<script src="<%=request.getContextPath()%>/assets/js/map/d3.min.js"></script>
	<script>var contextPath="<%=request.getContextPath()%>";</script>
	<script src="<%=request.getContextPath()%>/assets/js/client.js"></script>
	<script src="<%=request.getContextPath()%>/assets/js/map/floor-map.js"></script>

</body>

</html>
