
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
 <link rel="stylesheet" href="css/dataTables.bootstrap4.min.css">
 <link rel="stylesheet" href="css/responsive.bootstrap4.min.css">
 <link rel="stylesheet" href="css/sansuriya.css">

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
//String delmessage=request.getParameter("delmessage");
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
                <div class="card">
    			
                <div class="card-body">
                <div class="row">
               <div class="col-lg-2 col-6">
            <!-- small box -->
            <div class="small-box bg-info">
              <div class="inner">
                <h3><% DashboardService ds=new DashboardService();
                String status="active";
                  int m=ds.getActiveDepartmentCount(status); %>
			 		<%=m%> 
				</h3>

                <h6><p>Total Departments</p></h6>
              </div>
              <div class="icon">
                <i class="ion ion-stats-bars"></i>
              </div>
              <!-- <a href="#" class="small-box-footer">More info <i class="fas fa-arrow-circle-right"></i></a> -->
            </div>
          </div>   
            
            <div class="col-lg-2 col-6">
            <!-- small box -->
            <div class="small-box bg-info">
              <div class="inner">
                 <h3><% DashboardService ds1=new DashboardService();
                
                  int a=ds1.getVendorCount(); %>
			 		<%=a%> 
				</h3>

                <h6><p>Total Vendors</p></h6>
              </div>
              <div class="icon">
                <i class="ion ion-stats-bars"></i>
              </div>
              <!-- <a href="#" class="small-box-footer">More info <i class="fas fa-arrow-circle-right"></i></a> -->
            </div>
          </div>
          
          <div class="col-lg-2 col-6">
            <!-- small box -->
            <div class="small-box bg-info">
              <div class="inner">
                 <h3><% DashboardService ds2=new DashboardService();
                
                  int b=ds2.getTotalInvoiceValue(); %>
			 		<%=b%> 
				</h3>

                <h6><p>Total Invoices current academic year</p></h6>
              </div>
              <div class="icon">
                <i class="ion ion-stats-bars"></i>
              </div>
              <!-- <a href="#" class="small-box-footer">More info <i class="fas fa-arrow-circle-right"></i></a> -->
            </div>
          </div>
          
          <div class="col-lg-2 col-6">
            <div class="small-box bg-info">
              <div class="inner">
                 <h4><b><% int c=ds.getTotalInvoicecostamt(); %>
			 		Rs. <%=c%> </b>
				</h4>

                <h6><p>Total Invoice value for the <b>current academic year</b></p></h6>
              </div>
              <div class="icon">
                <i class="ion ion-stats-bars"></i>
              </div>
               <a href="#" class="small-box-footer" id="invoicereport">More info <i class="fas fa-arrow-circle-right"></i></a>
            </div>
          </div>
          
          <div class="col-lg-2 col-6">
            <div class="small-box bg-info">
              <div class="inner">
                 <h4><b><% int d=ds.getCurrentMonthTotalInvoiceCost(); %>
			 		Rs. <%=d%> </b>
				</h4>

                <h6><p>Total invoice value for the <b>current month</b></p></h6>
              </div>
              <div class="icon">
                <i class="ion ion-stats-bars"></i>
              </div>
               <a href="#" class="small-box-footer" id="invoicereport">More info <i class="fas fa-arrow-circle-right"></i></a>
            </div>
          </div>
          
          
          
         <%--    <%
ArrayList<DashboardBean> staffList = ds.getStaffCountCategoryWise();

for(DashboardBean b : staffList)
{
%> --%>

<div class="col-lg-2 col-6">
    <div class="small-box bg-info">
        <div class="inner">

           <%--  <h3><%= b.getTotalcount() %></h3>

            <h6>
                <p><%= b.getCategory() %> STAFFS</p>
            </h6> --%>

        </div>

        <div class="icon">
            <i class="ion ion-person-stalker"></i>
        </div>
    </div>
</div>
</div>

<div class="row">
<div class="col-6">
    <div class="card">

        <div class="card-header bg-default">
            <h3 class="card-title"><B>Department wise Invoice count</B></h3>

            
        </div>

        <div class="card-body  p-0"><!-- table-responsive -->

            <table class="table table-bordered table-hover text-center">

                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Department</th>
                        <th>Invoice Count</th>
                        
                    </tr>
                </thead>

               <%--  <tbody>
                <%
                int i = 1;
                for(DashboardBean d : classList) {
                %>
                    <tr>
                        <td><%= i++ %></td>
                        <td><%= d.getBaseclassname() %></td>
                        <td><%= d.getTotalcount() %></td>
                        <td><%= d.getMale() %></td>
                        <td><%= d.getFemale() %></td>
                    </tr>
                <%
                }
                %>
                </tbody> --%>

            </table>
        </div>
    </div>
</div>

</div>

</div>
</div>

<%-- <div class="col-lg-2 col-6">
            <!-- small box -->
            <div class="small-box bg-info">
              <div class="inner">
                <h3><!-- &#x20b9; --> <% 
                  int b=ds.getTotalVillages(); %>
			 <%=b%> 
</h3>

                <h6><p>Total Areas Covered</p></h6>
              </div>
              <div class="icon">
                <i class="ion ion-stats-bars"></i>
              </div>
              <!-- <a href="#" class="small-box-footer">More info <i class="fas fa-arrow-circle-right"></i></a> -->
            </div>
          </div>

          </div> --%>

      <%-- <div class="row">
    <%
ArrayList<DashboardBean> genderList = ds.getStudentGenderWiseCount();

int male = 0;
int female = 0;
int other = 0;

for(DashboardBean c : genderList)
{	
    if(c.getCategory().equalsIgnoreCase("Male"))
        male = Integer.parseInt(c.getTotalcount());
    else if(c.getCategory().equalsIgnoreCase("Female"))
        female = Integer.parseInt(c.getTotalcount());
    else
        other = Integer.parseInt(c.getTotalcount());
}
%>

<div class="col-lg-3 col-6">
    <div class="small-box bg-success">
        <div class="inner">
            <h3>Male: <%= male %></h3>
            <h3>Female: <%= female %></h3>

            <% if(other > 0){ %>
                <h5>Other: <%= other %></h5>
            <% } %>

            <p>Students Gender Wise</p>
        </div>

        <div class="icon">
            <i class="ion ion-person-stalker"></i>
        </div>
    </div>
</div> --%>


<%-- 

<%
ArrayList<DashboardBean> list = ds.getReligionWiseStudentCount();

LinkedHashMap<String, Integer> religionMap = new LinkedHashMap<String, Integer>();

for(DashboardBean c : list)
{
    religionMap.put(c.getCategory(), Integer.parseInt(c.getTotalcount()));
}
%>

<div class="col-lg-4 col-6">
    <div class="small-box bg-info">
        <div class="inner">

            <%
            for(String religion : religionMap.keySet())
            {
            %>
                <h3><%= religion %>: <%= religionMap.get(religion) %></h3>
            <%
            }
            %>

            <p>Students Religion Wise</p>

        </div>

        <div class="icon">
            <i class="ion ion-university"></i>
        </div>
    </div>
</div>

<%
ArrayList<DashboardBean> list1 = ds.getCommunityWiseStudentCount();

LinkedHashMap<String, Integer> religionMap1 = new LinkedHashMap<String, Integer>();

for(DashboardBean c1 : list1)
{
    religionMap1.put(c1.getCategory(), Integer.parseInt(c1.getTotalcount()));
}
%>

<div class="col-lg-4 col-6">
    <div class="small-box bg-info">
        <div class="inner">

            <%
            for(String religion1 : religionMap1.keySet())
            {
            %>
                <h3><%= religion1 %>: <%= religionMap1.get(religion1) %></h3>
            <%
            }
            %>

            <p>Students Community Wise</p>

        </div>

        <div class="icon">
            <i class="ion ion-university"></i>
        </div>
    </div>
</div>

</div> --%>


<%-- <div class="row">
<%
ArrayList<DashboardBean> classList = ds.getClassStudentGenderWiseCount();
%>

<div class="col-6">
    <div class="card">

        <div class="card-header bg-primary">
            <h3 class="card-title"><B>Class Wise Student Count</B></h3>

            
        </div>

        <div class="card-body table-responsive p-0">

            <table class="table table-bordered table-hover text-center" id="gestudentTable">

                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Class Name</th>
                        <th>Total Students</th>
                        <th>Male</th>
                        <th>Female</th>
                    </tr>
                </thead>

                <tbody>
                <%
                int i = 1;
                for(DashboardBean d : classList) {
                %>
                    <tr>
                        <td><%= i++ %></td>
                        <td><%= d.getBaseclassname() %></td>
                        <td><%= d.getTotalcount() %></td>
                        <td><%= d.getMale() %></td>
                        <td><%= d.getFemale() %></td>
                    </tr>
                <%
                }
                %>
                </tbody>

            </table>
        </div>
    </div>
</div>

<%
ArrayList<DashboardBean> areaList = ds.getVillageWiseStudentCount();
%>

<div class="col-6">
    <div class="card">

        <div class="card-header bg-primary">
            <h3 class="card-title"><B>Area Wise Student Count</B></h3>

            
        </div>

        <div class="card-body table-responsive p-0">

            <table class="table table-bordered table-hover text-center" id="gestudentTable1">

                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Area Name</th>
                        <th>Total Students</th>
                      
                    </tr>
                </thead>

                <tbody>
                <%
                int ie = 1;
                for(DashboardBean e : areaList) {
                %>
                    <tr>
                        <td><%= ie++ %></td>
                        <td><%= e.getVillagename() %></td>
                        <td><%= e.getTotalcount() %></td>
                       
                    </tr>
                <%
                }
                %>
                </tbody>

            </table>
        </div>
    </div>
</div>

</div> --%>

<%-- <div class="row">
<%
ArrayList<DashboardBean> list2 = ds.getClassWiseReligionCount();

LinkedHashMap<String, HashMap<String, Integer>> data2 =
        new LinkedHashMap<String, HashMap<String, Integer>>();

LinkedHashSet<String> religions2 = new LinkedHashSet<String>();

for(DashboardBean b2 : list2)
{
    String cls = b2.getBaseclassname();
    String rel = b2.getCategory();
    int cnt = Integer.parseInt(b2.getTotalcount());

    religions2.add(rel);

    if(!data2.containsKey(cls))
        data2.put(cls, new HashMap<String, Integer>());

    data2.get(cls).put(rel, cnt);
}
%>

<div class="col-6">
    <div class="card">

        <div class="card-header bg-primary">
            <h3 class="card-title">Class Wise Religion Count</h3>
        </div>

        <div class="card-body">

            <table id="classReligionTable"
                   class="table table-bordered table-striped text-center">

                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Class</th>

                        <%
                        for(String rel : religions2)
                        {
                        %>
                            <th><%= rel %></th>
                        <%
                        }
                        %>

                        <th>Total</th>
                    </tr>
                </thead>

                <tbody>

                <%
                int i2 = 1;

                for(String cls : data2.keySet())
                {
                    HashMap<String, Integer> row = data2.get(cls);
                    int total = 0;
                %>

                    <tr>
                        <td><%= i2++ %></td>
                        <td><%= cls %></td>

                        <%
                        for(String rel : religions2)
                        {
                            int val = row.get(rel) == null ? 0 : row.get(rel);
                            total += val;
                        %>
                            <td><%= val %></td>
                        <%
                        }
                        %>

                        <td><b><%= total %></b></td>
                    </tr>

                <%
                }
                %>

                </tbody>

            </table>

        </div>
    </div>
</div> --%>
<%-- 
<%
ArrayList<DashboardBean> list3 = ds.getClassWiseCommunityCount();

LinkedHashMap<String, HashMap<String, Integer>> data3 =
        new LinkedHashMap<String, HashMap<String, Integer>>();

LinkedHashSet<String> communities = new LinkedHashSet<String>();

for(DashboardBean b3 : list3)
{
    String cls = b3.getBaseclassname();
    String com = b3.getCategory();
    int cnt = Integer.parseInt(b3.getTotalcount());

    communities.add(com);

    if(!data3.containsKey(cls))
        data3.put(cls, new HashMap<String, Integer>());

    data3.get(cls).put(com, cnt);
}
%>

<div class="col-6">
<div class="card">

<div class="card-header bg-primary">
    <h3 class="card-title">Class Wise Community Count</h3>
</div>

<div class="card-body">

<table id="communityTable" class="table table-bordered table-striped text-center">

<thead>
<tr>
    <th>S.No</th>
    <th>Class</th>

    <%
    for(String com : communities)
    {
    %>
        <th><%= com %></th>
    <%
    }
    %>

    <th>Total</th>
</tr>
</thead>

<tbody>

<%
int i3 = 1;

for(String cls : data3.keySet())
{
    HashMap<String, Integer> row = data3.get(cls);
    int total = 0;
%>

<tr>
    <td><%= i3++ %></td>
    <td><%= cls %></td>

    <%
    for(String com : communities)
    {
        int val = row.get(com) == null ? 0 : row.get(com);
        total += val;
    %>
        <td><%= val %></td>
    <%
    }
    %>

    <td><b><%= total %></b></td>
</tr>

<%
}
%>

</tbody>
</table>

</div>
</div>
</div>




</div> --%>
      
  <%-- <div class="row">
  <%
ArrayList<DashboardBean> bloodList = ds.getBloodGroupWiseStudentCount();
%>

<div class="col-12">
    <div class="card">

        <div class="card-header bg-primary">
            <h3 class="card-title">Blood Group Wise Student Count</h3>
        </div>

        <div class="card-body">

            <table id="bloodTable"
                   class="table table-bordered table-striped text-center">

                <thead>
                    <tr>
                        <th>S.No</th>
                        <th>Blood Group</th>
                        <th>Total Students</th>
                    </tr>
                </thead>

                <tbody>

                <%
                int i4 = 1;

                for(DashboardBean b4 : bloodList)
                {
                %>

                    <tr>
                        <td><%= i4++ %></td>
                        <td><%= b4.getCategory() %></td>
                        <td><%= b4.getTotalcount() %></td>
                    </tr>

                <%
                }
                %>

                </tbody>

            </table>

        </div>
    </div>
</div>


  </div>  --%>   
     
        
          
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
<script src="<%= request.getContextPath() %>/js/jquery.dataTables.min.js"></script>
<script src="<%= request.getContextPath() %>/js/dataTables.bootstrap4.min.js"></script>
<script src="<%= request.getContextPath() %>/js/dataTables.responsive.min.js"></script>
<script src="<%= request.getContextPath() %>/js/responsive.bootstrap4.min.js"></script>
<script src="<%= request.getContextPath() %>/js/jquery-validation/jquery.validate.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/js/jquery-validation/jquery.validate.min.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/js/jquery-validation/additional-methods.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/js/client.js" type="text/javascript"></script>
<script>
$(function () {
    $("#gestudentTable,#gestudentTable1,#classReligionTable,#communityTable,#bloodTable").DataTable({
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