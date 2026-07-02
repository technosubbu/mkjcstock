<%@page import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean"%>
<%@page import="com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService"%>
<%@page
	import="com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService"%>
<%@page
	import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page
	import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%@page import="com.google.gson.Gson"%>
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
<title>Quotation Preparation</title>

 <link rel="stylesheet" href="assets/css/dataTables.bootstrap4.min.css">
 <link rel="stylesheet" href="assets/css/responsive.bootstrap4.min.css">
 <link rel="stylesheet" href="assets/css/sansuriya.css">
<style>
.form-control {
	width: 100%;
	padding: 6px;
	box-sizing: border-box;
}

.autocomplete-item {
	padding: 6px;
	cursor: pointer;
}

.autocomplete-item:hover, .autocomplete-item.active {
	background: #efefef;
}
</style>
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
	<%-- 	<% GstBillingBean gst = (GstBillingBean) request.getAttribute("gstBean");%> --%>
	<%
	String datevalue = (String) (request.getAttribute("udatevalue") != null
			? request.getAttribute("udatevalue")
			: request.getSession().getAttribute("default_datevalue"));
	String ucusdetails = (String) (request.getAttribute("ucusdetails") != null
			? request.getAttribute("ucusdetails")
			: request.getSession().getAttribute("default_custid"));
	String ucusdetailsname = (String) (request.getAttribute("ucusdetailsname") != null
			? request.getAttribute("ucusdetailsname")
			: request.getSession().getAttribute("default_custname"));
	String gstbillno = (String) (request.getAttribute("gstbillno") != null
			? request.getAttribute("gstbillno")
			: request.getSession().getAttribute("default_billno"));
	String cgst = (String) (request.getAttribute("cgst") != null
			? request.getAttribute("cgst")
			: request.getSession().getAttribute("default_cgst"));
	String sgst = (String) (request.getAttribute("sgst") != null
			? request.getAttribute("sgst")
			: request.getSession().getAttribute("default_sgst"));

	String getdatevalue = (datevalue == null) ? "not set" : datevalue;
	String getucusdetails = (ucusdetails == null) ? "not set" : ucusdetails;
	String getucusdetailsname = (ucusdetailsname == null) ? "not set" : ucusdetailsname;
	String getgstbillno = (gstbillno == null) ? "not set" : gstbillno;
	String getcgst = (cgst == null) ? "not set" : cgst;
	String getsgst = (sgst == null) ? "not set" : sgst;
	String message = "";
	String errormessage = "";
	String umessage = "";
	String gdelmessage = "";
	String successMessage="";
	String errorMessage="";
	String getdelmessage="";
	String filetoview = request.getParameter("filepathtoview");
	String geterror = request.getParameter("error");
	String getmessage = request.getParameter("message");
	String updatemessage = request.getParameter("updatemess");
	String delmessage = request.getParameter("delmessage");
	String billnovalue = request.getParameter("billno");
	String datevalueget = request.getParameter("datevalue");
	successMessage = (String) session.getAttribute("successMessage");
	errorMessage = (String) session.getAttribute("errorMessage");
	getdelmessage = (String) session.getAttribute("delmessage");
	if (getmessage != "" & getmessage != null) {
		message = getmessage + "  Added Successfully   ............";
	}
	if (geterror != "" & geterror != null) {
		errormessage = geterror + " Profile or GST No or Licence No already exist";
	}
	if (updatemessage != "" & updatemessage != null) {
		umessage = "Profile updated Successfully   ............";
	}
	if (updatemessage == "" & updatemessage == null) {
		message = "failed";
	}
	if (delmessage != "" & delmessage != null) {
		gdelmessage = "Profile deleted Successfully";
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

	<%
	if (message != "") {
	%>
	<div class="alert alert-success" id="success-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Success! </strong>
		<%=message%>
	</div>
	<%
	}
	%>

	<%
	if (errormessage != "") {
	%>
	<div class="alert alert-warning" id="warning-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Warning! </strong>
		<%=errormessage%>
	</div>
	<%
	}
	%>

	<%
	if (umessage != "") {
	%>
	<div class="alert alert-info" id="info-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=umessage%>
	</div>
	<%
	}
	%>

	<%
	if (gdelmessage != "") {
	%>
	<div class="alert alert-danger" id="danger-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=gdelmessage%>
	</div>
	<%
	}
	%>

	<div class="row">

		<section class="col-lg-5 connectedSortable"> <!--    <div class="col-md-6 mx-auto"> -->
		<div class="card card-secondary" id="billentrycard">
			<div class="card-header">
				<h3 class="card-title">Quotation Preparation</h3>
				<!-- /.modal-content -->
			</div>
			<!-- /.card-header -->
			<div class="card-body table-responsive">
				<form autocomplete="off">
				<div class="row">
				<div class="card col-12">
				<div class="card-body">
				<div class="row">
				<div class="col-6">
				<div class="form-group">
						<label for="acayr">Academic Year<span>**</span></label> <select
							class="form-control" id="acayr" name="acayr">
							<option value="">Select Any One</option>
							<%
							AcademicYearService acaYearService = new AcademicYearService();
							AcademicYearBean rbean = new AcademicYearBean();
							String activestatus = "active";
							List<AcademicYearBean> rlistBean = acaYearService.getStatusBasedAcademicYearList(activestatus);
							Iterator<AcademicYearBean> racairb = rlistBean.listIterator();
							while (racairb.hasNext()) {
								AcademicYearBean sbd = new AcademicYearBean();
								sbd = (AcademicYearBean) racairb.next();
							%>
							<option value="<%=sbd.getAcadid()%>"><%=sbd.getAcademicyear()%></option>
							<%
							}
							%>
						</select>
					</div>
				</div>
				<div class="col-6">
				<div class="form-group">
						<label for="tgetdept">Departments</label> <select
							class="form-control" id="tgetdept" name="tgetdept" onchange="changesomevalue()" required>
							<option value="">Select Any One</option>
							<%
							DepartmentSettingsService depService = new DepartmentSettingsService();
							DepartmentSettingsBean dBean = new DepartmentSettingsBean();

							List<DepartmentSettingsBean> dListBean = depService.getFilterBasedDepartmentNameList(dBean);
							Iterator<DepartmentSettingsBean> dItrBean = dListBean.listIterator();
							while (dItrBean.hasNext()) {
								DepartmentSettingsBean sbd = new DepartmentSettingsBean();
								sbd = (DepartmentSettingsBean) dItrBean.next();
							%>
							<option value="<%=sbd.getDepid()%>">
								<%=sbd.getDepcode()%> --
								<%=sbd.getDepartmentname()%>
							</option>
							<%
							}
							%>
						</select>
					</div>
				</div>
				</div>
				</div>
				</div>
				</div>
					

					
		<div class="row">
		<div class="col-6">
		<div class="card">
		<div class="card-body">
		<div class="col-12">
					<div class="form-group">
						<label>Choose Item</label><br>
						<!-- <label><input type="radio" name="optionsRadios" id="radiobutton" value="itemid" > Item SKU</label> -->
						<label><input type="radio" name="optionsRadios"
							id="radiobutton" value="itemname" checked> Item Name</label>

						<div id="textbox-container" style="margin-top: 10px;">
							<!-- existing SKU input (static) -->
							<!--  <input type="number" id="itemSkuInput" name="itemid" placeholder="Enter SKU No...." class="form-control" /> -->
							<input type="text" id="itemNameInput" name="itemname"
								placeholder="Enter Generic Item name..." class="form-control"
								value="" />

						</div>

						<!-- simple dropdown (kept as sibling so we can reuse for both inputs) -->
						<div id="autocompleteList" class="autocomplete-list"
							style="display: none; border: 1px solid #ccc; background: #fff; max-height: 200px; overflow: auto;"></div>
						<div id="selected-display" style="display: none; margin-top: 8px;">
							<div class="form-group">
								<label>Gen. Item Name</label><br>
								<h6 style="color: red">
									<strong id="sel-name"></strong>
								</h6>
							</div>
							<div class="form-group">
								<label>Dep. Code</label><br>
								<h4 style="color: red">
									<small>Code: <span id="sel-code"></span>
									</small>
								</h4>
							</div>
							<input type="hidden" id="hidden-itemid" name="itemid"> <input
								type="hidden" id="hidden-itemcode" name="itemcode">
						</div>
						<!-- image container -->
						
						<div class="col-6">
						<div id="sel-photo" >
							<img id="sel-img" src="" style="max-width:100px;height:auto">
						</div>
						</div>
						
						
						<div class="row"> 
    <div class="col-12"> 
        <div id="sel-photo" class="p-0 overflow-hidden"> 
            <img id="sel-img" src="" alt="item photo" > 
        </div> 
    </div> 
</div>
				</div>
					</div>
					</div>
					</div>
					</div>
					
					<div class="col-6">
					<div class="card">
					<div class="card-body">
					<div class="row">
					<div class="form-group">
						    <label for="meatype">Unit</label><br> <label>
						    <input
							type="radio" name="qtyUnit" value="nos" checked> Nos.</label> <label><input
							type="radio" name="qtyUnit" value="kgs"> Kgs.</label> <label><input
							type="radio" name="qtyUnit" value="ltr"> L.</label> 
							<label><input type="radio" name="qtyUnit" value="mtr"> m.</label>
							<label><input type="radio" name="qtyUnit" value="ft"> Ft.</label>
							<label><input type="radio" name="qtyUnit" value="gms"> gm.</label>
					</div>
					</div>
					<div class="row">
					<div id="stockField" class="form-group" style="display: none;">
						<label for="stockvalue">Total Quantity</label>
						<div class="input-group">
							<input type="number" class="form-control" id="stockvalue"
								name="stockvalue" min="0" placeholder="Enter stock value..."
								maxlength="13" autocomplete="off" required
								style="color: blue; font-size: 15px; font-weight: bold;"
								onkeyup="clearrateandtotamount()">
							<div class="input-group-prepend">
								<span class="input-group-text" id="unitLabel">Nos</span>
							</div>
						</div>
					</div>
					</div>
					<div class="row">
					<div class="form-group">
						<label for="ratevalue">Approx. Unit Price (Inclu. GST)</label>
						<div class="input-group ">
							<input type="number" class="form-control" id="ratevalue" min="0"
								name="ratevalue" placeholder="10000" maxlength="13"
								autocomplete="off" title="Enter Rate"
								onkeyup="dchecktotalamount(this.value)" required value=""
								style="color: green; font-size: 15px; font-weight: bold;">
							<div class="input-group-prepend">
								<span class="input-group-text">Rs.</span>
							</div>
						</div>
					</div>
					</div>
					<div class="row">
					<div class="form-group">
						<label for="totamt">Total Amount (Rs.)</label>
						<div class="input-group ">
							<input type="number" class="form-control" id="totamt" min="0"
								name="totamt" placeholder="10000" maxlength="13"
								autocomplete="off" title="Enter Total Amount" readonly value=""
								style="color: red; font-size: 15px; font-weight: bold;">
							<div class="input-group-prepend">
								<span class="input-group-text">Rs.</span>
							</div>
						</div>
					</div>
					</div>
					</div>
					</div>
					</div>
</div>
				<div class="row">
    <div class="col-12">
        <div class="card">
            <div class="card-header">
                Item Details
            </div>

            <div class="card-body" id="propertyContainer">
                <!-- Properties will be loaded here -->
            </div>

        </div>
    </div>
</div>	
				
				</form>
			</div>
			<div class="card-footer justify-content-between">
				<!-- <button type="button" class="btn btn-default">Close</button> -->
				<input type="submit" class="btn btn-success ml-8" value="Add"
					onclick="addquoteprep()">
			</div>
		</div>
		<!-- </div> --> </section>

		<section class="col-lg-7 connectedSortable">
		<div class="card card-secondary">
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
				<h3 class="card-title">
					<b>Added Item Details</b>
				</h3>
			</div>
			<div class="card-body">

				<table id="dataTable"
					class="table table-head-fixed table-hover text-nowrap"
					class="display">
					<thead>
						<tr>
							<th>SI. NO.</th>
							<!-- <th><input class="checkbox" type="checkbox" id="checkall" value="" title="If you want to tick all the Checkboxes, You must click here..."></th> -->
							<th>ITEM NAME</th>
							<th>QUANTITY</th>
							<th>RATE</th>
							<th>AMOUNT</th>
							<th>ACTION</th>
						</tr>
					</thead>
					 <%--  <tbody id="tbodyid">
						<%!int x = 1;%>
						<%
							int count = 0;
						%>
						<%
						QuotationPreparationService ss1 = new QuotationPreparationService();
						QuotationPreparationBean bbean=new QuotationPreparationBean();
								List<QuotationPreparationBean> l = ss1.getAllDummyGstBillItems(bbean);
								Iterator<QuotationPreparationBean> itr = l.listIterator();
								while (itr.hasNext()) {
									if (count % 2 == 0) {
										QuotationPreparationBean gbean = (QuotationPreparationBean) itr.next();
						%>
						<tr>
							<td><%=x%>.<%
								x++;
							%></td>
							<td><%=gbean.getItemcode()%></td>
							<td><%=gbean.getItemname()%></td>
							<td class="qty"><%=gbean.getQuantity()%></td>
							<td class="urate"><%=gbean.getRate()%></td>
							<td class="amt"><%=gbean.getTotalamount()%></td>

							<td>
							<button class="btn btn-info" id="<%=gbean.getItemid() %>" onclick="updatedummygstbill(this)">
                  					<i class="fas fa-edit"></i> update
                			</button>
							<button class="btn btn-dark"
									id="<%=gbean.getItemid()%>" onclick="deletedummygstbillitem(this.id)">
									<i class="fas fa-times"></i> delete
							</button>
							</td>
						</tr>
						<%
							}
									count++;
						%>
						<%
							}
						%>
						<%
							if (count == 0) {
						%>
						<tr class="empty">
							<td colspan="6">No Records Found</td>
						</tr>
						<%
							}
						%>
					</tbody> 
					<%
						x = 1;
					%> 
					--%>
				</table>


			</div>

		</div>

		<!-- new table -->


		<!-- <div class="card card-secondary">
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
				<h3 class="card-title">
					<b>Final Total</b>
				</h3>
			</div>
			<div class="card-body">
				<div class="row">

					
						<div class="card">
						<div class="card-body table-responsive p-0 empbasic">
				<table id="dataTable"
					class="table table-head-fixed table-hover text-nowrap"
					class="display">
					<thead>
						<tr>
							<td>TOTALAMOUNT</td>
							<td>CGSTRATE</td>
							<td>SGSTRATE</td>
							<td>RATE OF GST</td>
							<td>GRAND TOTAL</td>
						</tr>
					</thead>
					<tbody id="gstSummaryTbody">

						single summary row with stable ids so JS can update them
						<tr id="gstSummaryRow">
							<td id="totalAmount"></td>
							<td id="cgstAmountPercent"></td>
							percentage value (if you stored percent here)
							<td id="sgstAmountPercent"></td>
							<td id="rateOfGst"></td>
							<td id="grandTotal"></td>
						</tr>

					</tbody>


				</table>


			</div>

		</div> -->
		
		
		<!-- deleted --> <!-- <div class="card card-secondary">
			<div class="card-header">
				<h3 class="card-title">CUSTOMER DETAILS</h3>
				/.modal-content
			</div>
			<div class="card-body table-responsive">
				<form autocomplete="off">
					
							<div class="row">
			<div class="form-group col-sm-4"> 
					<label for="billnamevalue">BILL NAME</label>
					<textarea name="billnamevalue" id="billnamevalue" class="form-control" style="color:blue; font-size:18px; font-weight:bold;" 
					value="" maxlength="200"></textarea>
					</div>
					
					<div class="form-group col-sm-4"> 
					<label for="address">ADDRESS</label>
					<textarea name="address" id="address" class="form-control" style="color:blue; font-size:18px; font-weight:bold;"
					value="" maxlength="200"></textarea>
					</div>
					
					<div class="form-group col-sm-4"> 
					<label for="gstnovalue">GST NO</label>
					<input type="text" name="gstnovalue" id="gstnovalue" class="form-control" 
					value="" maxlength="200" style="color:red; font-size:20px; font-weight:bold;">
					</div>
  	</div>
  	<div class="row">
					<div class="form-group col-sm-4"> 
					<label for="mobno">MOBILE NO</label>
					<input type="text" name="mobno" id="mobno" class="form-control" 
					value="" maxlength="11" style="color:green; font-size:20px; font-weight:bold;">
					</div>
				<div class="form-group col-sm-4">
				<label for="firstdatevalue">DATE</label>
      <input type="date" id="firstdatevalue" class="form-control" name="firstdatevalue" value="" style="color:red;font-size:20px;font-weight:bold;">
      </div>
  		<div class="form-group col-sm-2">
							<label for="cgst">CGST</label> <input type="number"
								class="form-control" id="cgst" name="cgst" required
								value="">
					</div>
					<div class="form-group col-sm-2">
							<label for="sgst">SGST</label> <input type="number"
								class="form-control" id="sgst" name="sgst" required
								value="">
					</div>
					</div>
				</form>
				
			</div>
			<div class="card-footer"> <button class="btn btn-success" id="dummymoveAllBtn">Move GST Bill</button>
<div id="resultMessage" style="margin-top:10px; font-weight:bold;"></div></div>
		</div> --> </section>

	</div>
	<%
	} else {

	HttpSession session1 = request.getSession();
	session1.removeAttribute("username");

	session1.invalidate();
	response.sendRedirect(request.getContextPath() + "/index.html");

	}
	%>
</body>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>


<script>
$(function () {
  // Replace this with your real image servlet/prefix:
  // Examples:
  // var IMAGE_URL_PREFIX = '/DisplayImageServlet?name=';   // servlet that expects ?name=filename
  // var IMAGE_URL_PREFIX = '/displayImage?img=';          // servlet that expects ?img=filename
  // var IMAGE_URL_PREFIX = '/images/';                    // static folder
  var IMAGE_URL_PREFIX = '${pageContext.request.contextPath}/GenericItemImageDelivery?file=';

  var $container = $('#textbox-container');
  //var $sku = $('#itemSkuInput');
  var $sku = $('#itemNameInput');
  var $list = $('#autocompleteList');
  var $selected = $('#selected-display');
  var $selName = $('#sel-name'), $selCode = $('#sel-code'), $selId = $('#sel-id');
  var $hidId = $('#hidden-itemid'), $hidCode = $('#hidden-itemcode');

  var items = [], active = -1, timer = null;
  var DEBOUNCE = 250;
  var currentInput = $sku;

  $sku.on('input', function(){ 
	    this.value = this.value.replace(/[^a-zA-Z0-9 ]/g, ''); 
	});


  $('input[name="optionsRadios"]').on('change', function(){
    clearSelection();
    $('#sel-img').hide().attr('src', '');
    items = []; active = -1; $list.hide();
    if (this.value === 'itemname') {
      if ($('#itemNameInput').length === 0) {
        var $name = $('<input>', {
          type: 'text', id: 'itemNameInput', name: 'itemname', class: 'form-control',
          placeholder: 'Enter Item name...'
        });
        $sku.after($name); $sku.hide();
        $name.on('input', onInput).on('keydown', onKey);
      } else {
        $('#itemNameInput').show().val('').focus(); $sku.hide();
      }
      currentInput = $('#itemNameInput');
    } else {
      $('#itemNameInput').remove();
      $sku.show().val('').focus();
      currentInput = $sku;
    }
  });

  function onInput() {
    clearSelection();
    var q = $(this).val().trim();
    if (!q) { items = []; renderList(); return; }
    clearTimeout(timer);
    timer = setTimeout(function(){ fetchItems(q); }, DEBOUNCE);
  }

  function onKey(e) {
    if ($list.is(':hidden')) return;
    if (e.key === 'ArrowDown') { e.preventDefault(); if (active < items.length-1) active++; highlight(); }
    else if (e.key === 'ArrowUp') { e.preventDefault(); if (active > 0) active--; highlight(); }
    else if (e.key === 'Enter') { e.preventDefault(); if (active >= 0) choose(active); }
    else if (e.key === 'Escape') { $list.hide(); }
  }

  $sku.on('input', onInput).on('keydown', onKey);

  $(document).on('click', function(e){
    if (!$(e.target).closest('#textbox-container, #autocompleteList').length) $list.hide();
    
  
  });

  function fetchItems(q) {
    var type = $('input[name="optionsRadios"]:checked').val();
    let depid=$('#tgetdept').val();
    if (!depid) {
    	alert("Select concern department");
    	$('#tgetdept').addClass('green-border').focus();
    	return false;
    	};
    $.ajax({
      url: 'SearchGenericItem',
      method: 'GET',
      dataType: 'json',
      data: { genitemname: q, type: type,getdepid:depid },
      success: function (data) {
    	  $('#tgetdept').removeClass('green-border');
        items = $.isArray(data) ? data : [];
        if (type === 'itemid') {
          items = items.filter(function(it){ return String(it.iadpid).indexOf(String(q)) === 0; });
        } else {
          var low = String(q).toLowerCase();
          // client-side ensure starts-with any word too (backstop if DB didn't)
          items = items.filter(function(it){
            var nm = (it.genitemname || '').toLowerCase();
            if (nm.indexOf(low) === 0) return true; // starts-from-beginning
            // check word-starts
            var parts = nm.split(/\s+/);
            for (var i=0;i<parts.length;i++){
              if (parts[i].indexOf(low) === 0) return true;
            }
            return false;
          });
        }
        active = -1;
        renderList();
      },
      error: function () { items = []; renderList(); }
    });
  }

  function renderList() {
    $list.empty();
    if (!items.length) {
      // show "No results"
      var $no = $('<div class="autocomplete-item">').css({color:'#888'}).text('No results');
      $list.append($no).show();
      return;
    }
    items.forEach(function(it, i){
      var nameHtml = escapeHtml(it.genitemname || '');
     
      var codeHtml = escapeHtml(it.depcode || '');
      var idText = it.iadpid != null ? it.iadpid : '';
      // photo thumbnail (if present)
      var thumbHtml = '';
      if (it.photo) {
        // sanitize filename minimally
        var safe = it.photo;
        var imgUrl = IMAGE_URL_PREFIX + safe;
        // small thumbnail style (adjust size as desired)
        thumbHtml = '<img src="'+imgUrl+'" alt="" style="width:40px;height:40px;object-fit:cover;border-radius:4px;margin-right:8px;vertical-align:middle;">';
      } else {
        thumbHtml = '<div style="width:40px;height:40px;display:inline-block;margin-right:8px;vertical-align:middle;background:#f2f2f2;border-radius:4px;"></div>';
      }

      var $it = $('<div class="autocomplete-item">').css({display:'flex',alignItems:'center',gap:'8px'}).data('idx', i);
      // left: thumbnail; right: text
      var $txt = $('<div>').html('<div style="font-weight:600">'+nameHtml+'</div>' +
                                 '<div style="font-size:12px;color:#666">Code: '+codeHtml+' &nbsp; | &nbsp; ID: '+idText+'</div>');
      $it.append($(thumbHtml)).append($txt);
      $it.on('click', function(){ choose(i); });
      $list.append($it);
    });
    $list.show();
    highlight();
  }

  function highlight(){
    $list.children().removeClass('active').each(function(i){
      if (i === active) { $(this).addClass('active')[0].scrollIntoView({block:'nearest'}); }
    });
  }

  function choose(i) {var it = items[i];
  if (!it) return;

  // fill text fields
  $selName.text(it.genitemname || '');
  $selCode.text(it.depcode || '');
  $selId.text(it.iadpid || '');
  $hidId.val(it.iadpid || '');
  $hidCode.val(it.depcode || '');

  // show image if available
  if (it.photo) {
    // ensure you defined IMAGE_URL_PREFIX at top of script
    // example: var IMAGE_URL_PREFIX = '/DisplayImageServlet?name=';
	  $('#sel-img').hide().attr('src', '');
    var safe = encodeURIComponent(it.photo);
    var imgUrl = IMAGE_URL_PREFIX + safe;
    $('#sel-img').attr('src', imgUrl).show();
  } else {
    // hide if no photo
    $('#sel-img').hide().attr('src','');
  }

  $selected.show();

  // clear input and dropdown (discard previous input as requested)
  $(currentInput).val('');
  items = []; active = -1;
  renderList();
  }

  function clearSelection(){
    $selected.hide();
    $selName.text(''); $selCode.text(''); $selId.text('');
    $hidId.val(''); $hidCode.val('');
    $('#sel-img').hide().attr('src', '');
  }

  function escapeHtml(s){ if (s==null) return ''; return String(s).replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/"/g,'&quot;').replace(/'/g,'&#39;'); }
});
</script>
<script>
  $(function(){
	  var $stockField = $('#stockField');
	  var $input = $('#stockvalue');
	  var $unitLabel = $('#unitLabel');

	  // Mapping for display text
	  var unitMap = {
	    nos: 'nos',
	    kgs: 'kgs',
	    ltr: 'ltr',
	    mtr: 'mtr',
	    ft: 'ft',
	    gms: 'gms'
	  };

	  // When page loads -> show with default radio (nos)
	  var initial = $('input[name="qtyUnit"]:checked').val();
	  updateUnit(initial, false);

	  // When radio changes
	  $('input[name="qtyUnit"]').on('change', function(){
	    var val = $(this).val();
	    updateUnit(val, true);
	  });

	  function updateUnit(unit, animate){
	    // Update label text
	    $unitLabel.text(unitMap[unit] || 'Nos');
	    // Clear input value
	    $input.val('');
	    // Show with slide animation if needed
	    if (animate) {
	      $stockField.stop(true,true).slideUp(120, function(){
	        $(this).slideDown(180);
	        $input.focus();
	      });
	    } else {
	      $stockField.show();
	    }
	  }
	});
  </script>
<script>
$(function() {
  // whenever cgst changes, copy value to sgst
  $('#cgst').on('input', function() {
    $('#sgst').val($(this).val());
  });
});
</script>
<script>
(function($){
  // ------- CONFIG -------
  var DECIMALS = 2; // number of decimals to show
  var CURRENCY_PREFIX = 'Rs. '; // change if you want no prefix

  // helper: format to decimals
  function fmt(v){ return Number(v || 0).toFixed(DECIMALS); }
  function money(v){ return CURRENCY_PREFIX + fmt(v); }
  function parseNum(s){
    if (s == null) return 0;
    var cleaned = String(s).replace(/[^0-9.\-]+/g,'');
    var n = parseFloat(cleaned);
    return isNaN(n) ? 0 : n;
  }

  // Try to find your items table robustly:
  function findItemsTable(){
    // Prefer the card with title "Item Added for gst Bill Details"
    var $card = $('h3.card-title').filter(function(){ return $(this).text().trim().indexOf('Item Added for gst Bill Details') === 0; }).closest('.card');
    if ($card.length){
      var $t = $card.find('table').first();
      if ($t.length) return $t;
    }
    // fallback: the first table which contains a .amt cell
    var $fallback = $('table').filter(function(){
      return $(this).find('td.amt').length > 0;
    }).first();
    if ($fallback.length) return $fallback;
    // last resort: first table in DOM
    return $('table').first();
  }

  // Try to find the summary row robustly:
  function findGstSummaryRow(){
    // Prefer id if you added it: #gstSummaryRow
    if ($('#gstSummaryRow').length) return $('#gstSummaryRow');
    // Find the GST Bill List card and pick its table row
    var $card = $('h3.card-title').filter(function(){ return $(this).text().trim().indexOf('GST Bill List') === 0; }).closest('.card');
    if ($card.length){
      var $tr = $card.find('table tbody tr').first();
      if ($tr.length) return $tr;
    }
    // fallback: the last table's first tbody row
    var $tr = $('table').last().find('tbody tr').first();
    return $tr;
  }

  // The core calculation
  function recalcGstSummary(){
    var $itemsTable = findItemsTable();
    var total = 0;
    // iterate item rows in that table
    $itemsTable.find('tbody tr').each(function(){
      var $tr = $(this);
      if ($tr.hasClass('empty')) return; // skip "No Records Found" row
      // get .amt cell text
      var amtText = $tr.find('td.amt').first().text() || $tr.find('.amt').first().text();
      var amt = parseNum(amtText);
      // if row uses inputs (qty/rate) and amt is zero, try compute using qty * rate
      if (amt === 0) {
        var qty = parseNum($tr.find('input.qty-input').val() || $tr.find('td.qty').text());
        var rate = parseNum($tr.find('input.rate-input').val() || $tr.find('td.urate').text());
        if (qty && rate) amt = qty * rate;
      }
      total += amt;
    });

    // Read CGST/SGST percentage (prefer hidden inputs if present)
    var cgstPercent = parseNum($('#hiddencgst').val() || $('#cgst').val() || $('#cgstAmountPercent').text());
    var sgstPercent = parseNum($('#hiddensgst').val() || $('#sgst').val() || $('#sgstAmountPercent').text());

    // If the values read look like rupee amounts (e.g., >1000), we guess they are rupee amounts:
    // We'll check: if cgstPercent>100 (unlikely for percent) treat as rupee value.
    var cgstAmount = 0, sgstAmount = 0;
    if (cgstPercent > 100) {
      cgstAmount = cgstPercent; // already rupee
      cgstPercent = (total === 0) ? 0 : (cgstAmount/total * 100);
    } else {
      cgstAmount = total * cgstPercent / 100;
    }
    if (sgstPercent > 100) {
      sgstAmount = sgstPercent;
      sgstPercent = (total === 0) ? 0 : (sgstAmount/total * 100);
    } else {
      sgstAmount = total * sgstPercent / 100;
    }

    var rateOfGst = cgstAmount + sgstAmount;
    var grandTotal = total + rateOfGst;

    // Write into summary row cells
    var $summaryRow = findGstSummaryRow();
    if ($summaryRow && $summaryRow.length){
      // Attempt to set in order: total, cgst, sgst, rateOfGst, grandTotal
      var $cols = $summaryRow.find('td');
      if ($cols.length >= 5){
        $cols.eq(0).text(money(total));
        // show CGST rupee with percent in parentheses
        $cols.eq(1).text(money(cgstAmount) + ' (' + fmt(cgstPercent) + '%)');
        $cols.eq(2).text(money(sgstAmount) + ' (' + fmt(sgstPercent) + '%)');
        $cols.eq(3).text(money(rateOfGst));
        $cols.eq(4).text(money(grandTotal));
      } else {
        // if markup differs, try IDs
        $('#totalAmount').text(money(total));
        $('#cgstAmount').text(money(cgstAmount));
        $('#sgstAmount').text(money(sgstAmount));
        $('#rateOfGst').text(money(rateOfGst));
        $('#grandTotal').text(money(grandTotal));
      }
    } else {
      // no summary row found; optionally log for debugging
      console.warn('GST summary row not found  recalc values:', { total: total, cgstAmount: cgstAmount, sgstAmount: sgstAmount, grandTotal: grandTotal });
    }
  }

  // Run a calculation now
  $(function(){ recalcGstSummary(); });

  // Trigger recalculation when user changes inputs you control
  $(document).on('input', '#stockvalue, #ratevalue, .qty-input, .rate-input', function(){
    recalcGstSummary();
  });

  // If you have buttons that update/add/delete (updategstbill, addtempgstbill, deletegstbillitem etc),
  // call recalcGstSummary inside their success callbacks. But we also add a DOM observer fallback so you
  // don't *have to* change all the existing code.
  // MutationObserver: watches the items table body for added/removed/changed text content
  (function attachObserver(){
    var $itemsTable = findItemsTable();
    if (!$itemsTable || !$itemsTable.length) return;
    var target = $itemsTable.find('tbody')[0];
    if (!target) return;
    var mo = new MutationObserver(function(mutations){
      // simple debounce: wait 80ms after mutation, then recalc
      clearTimeout(window._gstRecalcTimer);
      window._gstRecalcTimer = setTimeout(function(){
        recalcGstSummary();
      }, 80);
    });
    mo.observe(target, { childList: true, subtree: true, characterData: true });
    // store so we can disconnect later if needed
    window.__gstMutationObserver = mo;
  })();

  // Expose function for manual calls (from your ajax success handlers)
  window.recalcGstSummary = recalcGstSummary;

})(jQuery);
</script>

</html>