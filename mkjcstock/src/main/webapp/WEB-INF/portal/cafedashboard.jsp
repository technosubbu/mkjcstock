<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="com.mkjcstock.service.dashboard.DashboardService"%>
<%@page import="java.util.LinkedHashSet"%>
<%@page import="java.util.LinkedHashMap"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.google.gson.Gson"%>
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
 <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/dataTables.bootstrap4.min.css">
 <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/responsive.bootstrap4.min.css">
 <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sansuriya.css">
</head>
<body>
<%if((session.getAttribute("username"))!=null)
    {   %>
<%String user = (String) session.getAttribute("username");
/* out.println(user); */
String userName = null;
String sessionID = null;
Cookie[] cookies = request.getCookies();
if(cookies !=null){
for(Cookie cookie : cookies){
    if(cookie.getName().equals("username")) userName = cookie.getValue();
    if(cookie.getName().equals("JSESSIONID")) sessionID = cookie.getValue();
}
}%>
<%String message="";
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
if(getmessage!="" & getmessage!=null)
{
    message=getmessage+"  Added Successfully  ............"; 
}
if(geterror!="" & geterror !=null)
{
errormessage=geterror+" Academic Year already exist";    
}
if(updatemessage!="" & updatemessage!=null)
{
    umessage="Academic Year updated Successfully  ............"; 
    
}
if(updatemessage=="" & updatemessage==null)
{
    message="failed";
}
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
}%>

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
                <div class="card">
    			<div class="card-body">
                <div class="row">
            <div class="col-lg-3 col-6">
               <%CanteenItemTypeService service = new CanteenItemTypeService();
    			 double todayPurchaseAmount = service.getTodayTotalPurchaseAmount();%>
            
            <div class="small-box bg-info">
    			<div class="inner">
        			<h3>&#8377;<%= String.format("%.2f", todayPurchaseAmount) %></h3>
        			<p><b>Today's Total Purchase amount</b></p>
    			</div>
    
    			<div class="icon">
        		<i class="fas fa-shopping-cart" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div>   
         
         <div class="col-lg-3 col-6">
               <%double totalItemCount = service.getTodayTotalPurchaseItemCount();%>
            <div class="small-box bg-info">
    			<div class="inner">
        			<h3><%= String.format("%.2f", totalItemCount) %></h3>
        			<p><b>Today's Total Items Purchased count</b></p>
    			</div>
      			<div class="icon">
        		<i class="fas fa-boxes" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div> 
            
         <div class="col-lg-3 col-6">
               <%double curmnthtotpurval = service.getCurrentMonthTotalPurchaseAmount();%>
            <div class="small-box bg-info box-large">
    			<div class="inner">
        			<h3>&#8377; <%= String.format("%.2f", curmnthtotpurval) %></h3>
        			<p><b>Current Month's Total Purchases amount</b></p>
    			</div>
      			<div class="icon">
        		<i class="fas fa-shopping-cart" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div> 
         
         <div class="col-lg-3 col-6">
               <%double todayopeneditm = service.getTodayTotalItemsOpened();%>
            <div class="small-box bg-info box-large">
    			<div class="inner">
        			<h3><%= String.format("%.2f", todayopeneditm) %></h3>
        			<p><b>Items Open for Sales Today</b></p>
    			</div>
      			<div class="icon">
        		<i class="fas fa-boxes" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div>
  </div>

	<div class="row">
	<div class="col-lg-3 col-6">
               <%double todaySalesAmount = service.getTodayTotalSalesAmount();%>
            <div class="small-box bg-info">
    			<div class="inner">
        			<h3>&#8377;<%= String.format("%.2f", todaySalesAmount) %></h3>
        			<p><b>Today's Total Sales amount</b></p>
    			</div>
    
    			<div class="icon">
        		<i class="fas fa-shopping-bag" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div> 
         
         <div class="col-lg-3 col-6">
               <%double todaySalesitmcnt = service.getTodayTotalSalesItemCount();%>
            <div class="small-box bg-info">
    			<div class="inner">
        			<h3><%= String.format("%.2f", todaySalesitmcnt) %></h3>
        			<p><b>Today's Total Sales Item Count</b></p>
    			</div>
    
    			<div class="icon">
        		<i class="fas fa-shopping-bag" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div>
         
         <div class="col-lg-3 col-6">
               <%double curmnthtotsales = service.getCurrentMonthTotalSalesAmount();%>
            <div class="small-box bg-info box-large">
    			<div class="inner">
        			<h3>&#8377; <%= String.format("%.2f", curmnthtotsales) %></h3>
        			<p><b>Current Month's Total Sales amount</b></p>
    			</div>
      			<div class="icon">
        		<i class="fas fa-shopping-cart" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div> 
         
         <div class="col-lg-3 col-6">
               <%double todaycloseditm = service.getTodayTotalItemsClosed();%>
            <div class="small-box bg-info box-large">
    			<div class="inner">
        			<h3><%= String.format("%.2f", todaycloseditm) %></h3>
        			<p><b>Items closed after the Sales (Today)</b></p>
    			</div>
      			<div class="icon">
        		<i class="fas fa-boxes" style="font-size: 35px;"></i>
    			</div>
			</div>
         </div>
          
	</div>
	</div>
	</div>
	
  <div class="row">
	<div class="col-12">
    <div class="card">
        <div class="card-header bg-primary">
            <h3 class="card-title"><B>Item Opened for Invoice</B></h3>
        </div>
        <div class="card-body p-0">
            <table class="table table-bordered table-hover text-center" id="itemopened">
                <thead>
                    <tr>
                        <th>Sl. No.</th>
                        <th>Date Value</th>
                        <th>Invoice No.</th>
                        <th>Vendor Name</th>
                        <th>Item ID</th>
                        <th>Item Name</th>
                        <th>Total Item</th>
                        <th>Sales Price</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody id="tbodyidinstant1">
				<%!int x1 = 1;%>
				<%int count1 = 0;%>
				<%CanteenItemTypeService serviceDetails = new CanteenItemTypeService();
							ItemBean beanValue = new ItemBean();
							beanValue.setStatus("opened");
							List<ItemBean> l1 = serviceDetails.getTodayOpendClosed(beanValue);
							Iterator<ItemBean> itr1 = l1.iterator();
							while (itr1.hasNext()) {
							ItemBean sbean1 = itr1.next();%>
							<tr>
								<td><%=x1%>.<%x1++;%></td>
								<td><%=sbean1.getDatevalue()%></td>
								<td><%=sbean1.getInvoiceno()%></td>
								<td><%=sbean1.getVendorname()%></td>
								<td><%=sbean1.getItemid()%></td>
								<td><%=sbean1.getItemname()%></td>
								<td><%=sbean1.getRemitem()%></td>
								<td>Rs.<%=sbean1.getSaleprice()%></td>
								<td><span><%=sbean1.getStatus()%></span></td>
							</tr>
							<%
							count1++;
							}
							%>
							<%	if (count1 == 0) {		%>
							<tr class="empty">
								<td colspan="9" class="text-center">No Records Found</td>
							</tr>
							<%}%>
				</tbody>
				<%x1 = 1;%>
            </table>
        </div>
    </div>
</div>
</div>

<div class="row">
<div class="col-12">
    <div class="card">
        <div class="card-header bg-primary">
            <h3 class="card-title"><B>Item Closed for Invoice</B></h3>
        </div>
        <div class="card-body p-0">
            <table class="table table-bordered table-hover text-center" id="itemopenedcl">
                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Date Value</th>
                        <th>Invoice No.</th>
                        <th>Vendor Name</th>
                        <th>Item ID</th>
                        <th>Item Name</th>
                        <th>Total Item</th>
                        <th>Sales Price</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
				<%!int x2 = 1;%>
				<%int count2 = 0;%>
				<%CanteenItemTypeService serviceDetailsc = new CanteenItemTypeService();
					ItemBean beanValuec = new ItemBean();
							beanValuec.setStatus("closed");
							List<ItemBean> l2 = serviceDetailsc.getTodayOpendClosed(beanValuec);
							Iterator<ItemBean> itr2 = l2.iterator();
							while (itr2.hasNext()) {
								ItemBean sbean2 = itr2.next();%>
							<tr>
								<td><%=x2%>.<%x2++;%></td>
								<td><%=sbean2.getDatevalue()%></td>
								<td><%=sbean2.getInvoiceno()%></td>
								<td><%=sbean2.getVendorname()%></td>
								<td><%=sbean2.getItemid()%></td>
								<td><%=sbean2.getItemname()%></td>
								<td><%=sbean2.getRemitem()%></td>
								<td>Rs.<%=sbean2.getSaleprice()%></td>
								<td><span><%=sbean2.getStatus()%></span></td>
							</tr>
							<%
							count2++;
							}
							%>
							<%
							if (count2 == 0) {
							%>
							<tr class="empty">
								<td colspan="9" class="text-center">No Records Found</td>
							</tr>
							<%}%>
						</tbody>
						<%x2 = 1;%>
            </table>
        </div>
    </div>
</div>
</div>

<div class="row">
<div class="col-12">
    <div class="card">
        <div class="card-header bg-primary">
            <h3 class="card-title"><B>Vendor Wise Total Purchases</B></h3>
        </div>
        <div class="card-body p-0">
            <table class="table table-bordered table-hover text-center" id="vendorpurchases">
                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Vendor Name</th>
                        <th>Total Invoices</th>
                        <th>Total Purchases</th>
                    </tr>
                </thead>
                <tbody id="tbodyidpurchases">
				<%!int x3 = 1;%>
				<%int count3 = 0;%>
				<%CanteenItemTypeService servicevendpur = new CanteenItemTypeService();
					ItemBean beanpurtot = new ItemBean();
					List<ItemBean> l3 = servicevendpur.getTodayVendorWiseSummary(beanpurtot);
					Iterator<ItemBean> itr3 = l3.iterator();
					while (itr3.hasNext()) {
					ItemBean sbean3 = itr3.next();%>
							<tr>
								<td><%=x3%>.<%x3++;%></td>
								<td><%=sbean3.getVendorname()%></td>
								<td><%=sbean3.getTotalbills()%></td>
								<td>Rs. <%=sbean3.getTotalamount()%></td>
							</tr>
							<%	count3++;	}	%>
							<%	if (count3 == 0) {	%>
							<tr class="empty">
								<td colspan="4" class="text-center">No Records Found</td>
							</tr>
							<%}%>
						</tbody>
						<%x3 = 1;%>
            </table>
        </div>
    </div>
</div>
</div>


          
<%} 
    else
    {
        
        HttpSession session1 = request.getSession();
        session1.removeAttribute("username");
        System.out.println("College management User="+session1.getAttribute("username"));
        session1.invalidate();
        response.sendRedirect(request.getContextPath()+"/index.html");
    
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
<script>
$(function () {
    $("#itemopened,#vendorpurchases,#itemopenedcl").DataTable({
        responsive: true,
        autoWidth: false,
        paging: true,
        searching: true,
        ordering: true,
        info: true,
        lengthChange: true,
        pageLength: 10
    });
});
</script>
</html>