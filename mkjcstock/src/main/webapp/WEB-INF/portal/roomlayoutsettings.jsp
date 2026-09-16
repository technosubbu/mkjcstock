<%@page import="com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean"%>
<%@page import="com.mkjcstock.service.roomutilization.RoomUtilizationService"%>
<%@page import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
<%@page import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page
	import="com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean"%>
<%@page
	import="com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService"%>
<%@page
	import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean"%>
<%@page
	import="com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService"%>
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
.autocomplete-item {
	padding: 6px;
	cursor: pointer;
}

.autocomplete-item:hover, .autocomplete-item.active {
	background: #efefef;
}

table {
	width: 100% !important;
	table-layout: fixed;
	font-size: 12px;
}

.btn-xxs {
	padding: 1px 4px;
	font-size: 10px;
	line-height: 1;
	border-radius: 2px;
}

.table td {
	padding: .15rem .3rem !important;
}

/* Header */
.table-head-fixed thead th {
	position: sticky;
	top: 0;
	z-index: 20;
	font-size: 12px;
	font-weight: 600;
	text-transform: uppercase;
}

/* Hover */
.table-hover tbody tr:hover {
	background: #fff3cd;
}

/* Item Name */
.item-name {
	color: #0d6efd;
	font-weight: 600;
}

/* Quantity */
.qty {
	color: #6c757d;
}

/* Price */
.price {
	color: #17a2b8;
}

/* Amount */
.amount {
	color: #28a745;
	font-weight: bold;
}

/* Specifications box */
.spec-box {
	background: #f4f6f9;
	border-left: 4px solid #17a2b8;
	border-radius: 4px;
	padding: 6px 10px;
	font-size: 14px;
}

.spec-box strong {
	color: #343a40;
}

/* Edit button */
.btn-edit {
	background: #17a2b8;
	border-color: #17a2b8;
}

/* Delete button */
.btn-delete {
	background: #dc3545;
	border-color: #dc3545;
}

.table-head-fixed thead th {
	background: #fff;
	color: #000 !important;
}

#specification .badge {
	white-space: normal;
	word-break: break-word;
	line-height: 2;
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
	String delmessage = "";
	String successMessage = "";
	String errorMessage = "";
	String getdelmessage = "";
	String geterror = request.getParameter("error");
	String getmessage = request.getParameter("message");
	String updatemessage = request.getParameter("updatemess");

	successMessage = (String) session.getAttribute("successMessage");
	errorMessage = (String) session.getAttribute("errorMessage");
	getdelmessage = (String) session.getAttribute("delmessage");

	if (successMessage != null) {
		message = successMessage;
		session.removeAttribute("successMessage");
	}
	if (errorMessage != null) {
		errormessage = errorMessage;
		session.removeAttribute("errorMessage");
	}

	if (getdelmessage != null) {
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
	if (delmessage != "") {
	%>
	<div class="alert alert-danger" id="danger-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=delmessage%>
	</div>
	<%
	}
	%>
	<div class="row">
		<div class="col-12">
			<div class="card">
				<div class="card-header">
					<h3 class="card-title">
						<b>MAP Data</b>
					</h3>
					<div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-default"
								onclick="editquotepricelist()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>Edit Price
									List</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-default"
								onclick="vendrprilistupload()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>File(Price List) Attachment</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-default"
								onclick="vdrprilitviewddelete()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>View and Delete</b>
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col" id="adddept">
							<button type="button" class="btn btn-default"
								onclick="quotefintotamt()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>Quote Grand Total Amount</b>
							</button>
						</div>
					</div>

				</div>
			</div>
		</div>

	</div>
	<div class="row">

		<div class="col-12">
			<!--    <div class="col-md-6 mx-auto"> -->
			<div class="card card-info" id="billentrycard">
				<div class="card-header">
					<h3 class="card-title">MAP Data</h3>
					<!-- /.modal-content -->
				</div>
				<!-- /.card-header -->
				<div class="card-body table-responsive">
					<form autocomplete="off">
						
							<div class="card col-12">
								<div class="card-body">
									<div class="row">
										<div class="col-2">
											<div class="form-group">
												<label for="pracayr">Academic Year<span>**</span></label> <select
													class="form-control" id="pracayr" name="pracayr">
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

										<div class="col-3">
											<div class="form-group">
												<label for="blockname">Block</label> <select
													class="form-control getfloorbafloor" id="blockname"
													name="blockname" required>
													<option value="">Select Any One</option>
													<%
													BlockSettingsService blkService = new BlockSettingsService();
														BlockSettingsBean dBean = new BlockSettingsBean();
														String status="active";
														dBean.setStatus(status);
													List<BlockSettingsBean> dListBean = blkService.getFilterBasedBlockNameList(dBean);
													Iterator<BlockSettingsBean> dItrBean = dListBean.listIterator();
													while (dItrBean.hasNext()) {
														BlockSettingsBean sbd = new BlockSettingsBean();
														sbd = (BlockSettingsBean) dItrBean.next();%>
													<option value="<%=sbd.getBloid()%>"><%=sbd.getBlockname()%> -- (<%=sbd.getAlias()%>)</option>
													<%
													}
													%>
												</select>
											</div>
										</div>
						<div class="col-2">
						<div class="form-group">
                        <label for="floorname">FLOOR NAME<span>**</span></label>
                        <select class="form-control getroompurposebafloor" id="floorname" name="floorname">
        				<option value="">Select Any One</option>
        				   				</select>                   
                      </div>
                      </div>
                      
                      <div class="col-3">
				      <div class="form-group">
                      <label for="roompurpose">PURPOSE of ROOM<span>**</span></label>
                      <select class="form-control getroomnumberdetails" id="roompurpose" name="roompurpose">
        			   <option value="">Select Any One</option>
        			   </select>                   
                      </div>
                      </div>
                      
                      <div class="col-2">
                      <div class="form-group">
                      <label for="roomnumber">Room Number<span>**</span></label>
                      <select class="form-control" id="roomnumber" name="roomnumber">
        			   <option value="">Select Any One</option>
        			   </select>
        			  </div>
                      </div>
                      <!-- <input type="hidden" id="hiddenromid" value=""/> -->
                                         

									</div>
								</div>
							</div>
					</form>
				


				<div class="row">
					<div class="col-3">
						<div class="card card-info">
						<div class="card-header">
						<h6 class="card-title"><b>Room Details</b></h6>
						</div>
							<div class="card-body">
							<div class="row">
								<div class="col-12">
								<div class="form-group">
									<label for="roomutili">Room Utilization</label> 
									<input type="text" class="form-control" id="roomutili" 
									name="roomutili" maxlength="290" value="">
								</div>
								</div>
								</div>
								<div class="row">
								<div class="col-12">
								<div class="form-group">
                      			<label for="description">DESCRIPTION <span>**</span></label>
                      				<textarea class="form-control" rows="8" id="description"
                      				name="description" maxlength="250" 
                      				title="Enter the description" required>DESCRIPTION</textarea>
                      			</div>
								</div>
								</div>
							</div>
							<div class="card-footer">
							<input type="submit" class="btn btn-success ml-8" value="Add"
							onclick="addroomlayout()">
							</div>
						</div>

						<div class="card card-info">
							<div class="card-header"><b>Vendor Personal Information</b></div>

							<div class="card-body">
								<div class="row">
									<div class="col-4">
										<div id="photoget1">
											<img src="default-user.jpg" alt="Business Logo">
										</div>
									</div>

									<div class="form-group col-8">
										<label for="businame">Business Name</label>
										<div id="businame"></div>
									</div>
								</div>
								<div class="row">
									<div class="col-6">
										<div class="form-group">
											<label for="plgstno">GST No.</label>
											<div id="plgstno"></div>
										</div>
									</div>
									<div class="6">
										<div class="form-group">
											<label for="conpern">Contact No. (Contact Person)</label>
											<div id="conpern"></div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-12">
								<div class="card card-info">
									<div class="card-header"><b>Vendor Discount & Payment Terms and conditions</b></div>

									<div class="card-body">
										<div class="row">
											<div class="col-6">
												<div class="form-group">
													<label for="disper">Discount <small
														class="text-muted"> (Inclu. GST)</small></label>
													<div class="input-group ">
														<input type="number" class="form-control" id="disper"
															min="0" name="disper" placeholder="40" maxlength="3"
															autocomplete="off" title="Enter Discount Percentage"
															required value="">
														<div class="input-group-prepend">
															<span class="input-group-text">%</span>
														</div>
													</div>

												</div>
											</div>


											<div class="col-6">
												<div class="form-group">
													<label for="finamt">Final Amount <small
														class="text-muted"> (Inclu. GST)</small></label>
													<div class="input-group ">
														<input type="number" class="form-control" id="finamt"
															min="0" name="finamt" maxlength="10" autocomplete="off"
															title="Enter Final Amount" required value="">

													</div>

												</div>
											</div>
										</div>

										<div class="col-12">
											<div class="form-group">
												<label for="warterm">Warranty terms</label> <input
													type="text" class="form-control" id="warterm"
													name="warterm" placeholder="One year" maxlength="200"
													autocomplete="off" title="Warranty terms" required value="">
											</div>
										</div>

										<div class="col-12">
											<div class="form-group">
												<label for="payterm">Payment terms</label> <input
													type="text" class="form-control" id="payterm"
													name="payterm" placeholder="one month" maxlength="200"
													autocomplete="off" title="Payment terms" required value="">
											</div>
										</div>

										<!-- <div class="col-12">
											<div class="form-group">
							<label for="qattachment">Attachment (PDF Only)<span>**</span></label>
							<div class="input-group">
								
								<input type="file" class="form-control pdf-only-input"
									id="qattachment" name="qattachment" accept=".pdf" required>
							</div>
							Error message container
							<div class="pdf-error-msg"
								style="color: red; font-size: 14px; font-weight: bold; margin-top: 5px; display: none;">
								Invalid file type! Please select a PDF file only.</div>
						</div>
										</div> -->


									</div>

								</div>
							</div>

						</div>
					</div>

					<div class="col-9">
						<div class="card card-default">
								<div class="card-header">
									<b>Event Details</b>
								</div>

								<div class="card-body table-responsive p-0">
			<table id="dataTable"
				class="table table-head-fixed table-hover text-nowrap"
				class="display" style="width: 100%">
				<thead>
					<tr>
						<th width="5%">SI. NO.</th>
						<th width="10%">BLOCK</th>
						<th width="30%">FLOOR</th>
						<th width="30%">ROOM</th>
						<th width="10%">ROOM UTILIZATION</th>
						<th width="15%">ACTION</th>
					</tr>
				</thead>
				<tbody id="tbodyid">
					<%!int x = 1;%>
					<%
					int count = 0;
					%>
					<%
					RoomUtilizationService service = new RoomUtilizationService();
					RoomSettingsBean beanvalue=new RoomSettingsBean();
					beanvalue.setUsername(user);
					List<RoomSettingsBean> l = service.getAllRoomUtilizationonQuery(beanvalue);
					Iterator<RoomSettingsBean> itr = l.listIterator();
					while (itr.hasNext()) {
						if (count % 2 == 0) {
							RoomSettingsBean sbean = (RoomSettingsBean) itr.next();
					%>
					<tr>
						<td><%=x%>.<%x++;%></td>
						<td><%=sbean.getBlockname()%></td>
						<td><%=sbean.getFloorname()%></td>
						
						<td><%=sbean.getRoomnumber() %></td>
						<td><%=sbean.getRomutili() %></td>
						<td>
						<button class="btn btn-info" id="<%=sbean.getRomutid()%>"
								data-toggle="modal" data-target="#updateacademicyear-modal"
								onclick="updateeventdetails(this.id)">
								<i class="fas fa-edit"></i> update
						</button>
							
						<button class="btn btn-warning" id="<%=sbean.getRomutid()%>"
								onclick="delcalendarevent(this.id)">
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
						<td>No Records Found</td>
					</tr>
					<%}%>
				</tbody>
				<%
				x = 1;
				%>
			</table>
			
		
	</div>
							</div>


						<div class="col-12">
							<div class="card card-info">
							<div class="card-header"><b>Generic Item Amount Details</b></div>
								<div class="card-body">
									<div class="row">
										<div class="col-6">
											<div class="form-group">
												<label for="rankvalue">Spec. Rank</label> <select
													class="form-control" id="rankvalue" name="rankvalue">
													<option value="">Select any value</option>
													<option value="lower">Lower</option>
													<option value="standard">Standard</option>
													<option value="advanced">Advanced</option>
												</select>
											</div>
										</div>

										<div class="col-6">
											<div class="form-group">

												<label class="font-weight-bold">Unit</label>

												<div class="card card-outline card-info mb-0">
													<div class="card-body p-2">

														<label class="mr-3 mb-2"> <input type="radio"
															name="qtyUnit" value="nos" checked> <b>Nos.</b>
														</label> <label class="mr-3 mb-2"> <input type="radio"
															name="qtyUnit" value="kgs"> <b>Kgs.</b>
														</label> <label class="mr-3 mb-2"> <input type="radio"
															name="qtyUnit" value="ltr"> <b>L.</b>
														</label> <label class="mr-3 mb-2"> <input type="radio"
															name="qtyUnit" value="mtr"> <b>m.</b>
														</label> <label class="mr-3 mb-2"> <input type="radio"
															name="qtyUnit" value="ft"> <b>Ft.</b>
														</label> <label class="mb-2"> <input type="radio"
															name="qtyUnit" value="gms"> <b>gm.</b>
														</label>

													</div>
												</div>

											</div>
										</div>
									</div>

									<div class="row">
										<div class="col-6">
											<div class="card">
												<div class="card-header">

													<h3 class="card-title">Price List data <small>(Vendor)</small> </h3>
												</div>
												<div class="card-body">
												<div class="col-12">
												<div id="stockField" class="form-group"
												style="display: none;">
												<label for="stockvalue">Total Quantity</label>
												<div class="input-group">
													<input type="number" class="form-control" id="stockvalue"
														name="stockvalue" min="0"
														placeholder="Enter stock value..." maxlength="13"
														autocomplete="off" required
														style="color: blue; font-size: 15px; font-weight: bold;"
														onkeyup="clearunitamt()">
													<div class="input-group-prepend">
														<span class="input-group-text" id="unitLabel">Nos</span>
													</div>
												</div>

											</div>
											
											</div>
											<div class="col-12">
											<div class="form-group">
												<label for="nratevalue">MRP <small
													class="text-muted"> (Inclu. GST)</small></label>
												<div class="input-group ">
													<input type="number" class="form-control" id="nratevalue"
														min="0" name="nratevalue" placeholder="10000"
														maxlength="13" autocomplete="off" title="Enter Rate"
														onkeyup="chkventotal(this.value)" required value=""
														style="color: green; font-size: 15px; font-weight: bold;">
													<div class="input-group-prepend">
														<span class="input-group-text">Rs.</span>
													</div>
												</div>
												
											</div>
											</div>
											
											<div class="col-12">
											<div class="form-group">
												<label for="ntotamt">Total Amount <small
													class="text-muted">(Rs.)</small></label>
												<div class="input-group ">
													<input type="number" class="form-control" id="ntotamt"
														min="0" name="ntotamt" placeholder="10000" maxlength="13"
														autocomplete="off" title="Enter Total Amount" readonly
														value=""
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
										<div class="col-6">
											<div class="card">
												<div class="card-header">

													<h3 class="card-title">Quote. Data<small>(Incharge)</small></h3>
												</div>
												
												<div class="card-body">
												<div class="col-12">
											<div class="form-group">
												<label for="qouteqtyval">Quote. Quantity</label> <input
													type="text" id="qouteqtyval" name="qouteqtyval"
													class="form-control text-danger font-weight-bold w-100"
													style="font-size: 16px;" readonly="readonly" value="">
												<!-- <div id="oldquantity"></div> -->
											</div>
										</div>
										
										<div class="col-12">
											<div class="form-group">
												<label for="qapupri">Approx. Unit Price</label> <input
													type="text" id="qapupri" name="qapupri"
													class="form-control text-danger font-weight-bold w-100"
													style="font-size: 16px;" readonly="readonly" value="">
												<!-- <div id="oldquantity"></div> -->
											</div>
										</div>
										
										<div class="col-12">
											<div class="form-group">
												<label for="qatotamt">Total Amount</label> <input
													type="text" id="qatotamt" name="qatotamt"
													class="form-control text-danger font-weight-bold w-100"
													style="font-size: 16px;" readonly="readonly" value="">
												
											</div>
										</div>
										
												</div>
											</div>
										</div>
									</div>


									<div class="row">
										<div class="col-6">
											
										</div>
										
										<div class="row">
											
										</div>
										
									</div>
								</div>
							</div>
						</div>


					
					</div>
					</div>
					</div>
					<div class="card-footer justify-content-between">
						<!-- <button type="button" class="btn btn-default">Close</button> -->
						<input type="submit" class="btn btn-success ml-8" value="Add"
							onclick="addpricelist()">
					</div>
				</div>
				<!-- </div> -->
			
			</div>
			

			<%-- <div class="col-7">
			<div class="row">
				<div class="col-12">
					<div class="card card-info">
						<div class="card-header">

							<h3 class="card-title">
								<b>Added Item Details</b>
							</h3>
						</div>
						<div class="table-responsive"
							style="max-height: 600px; overflow-y: auto;">
							<table class="table table-hover table-sm table-head-fixed">
								<thead
									style="position: sticky; top: 0; z-index: 1020; background: #6c757d">
									<tr>
										<th>SI. NO.</th>
										<th class="text-center px-1"><input class="checkbox"
											type="checkbox" id="checkall" value=""
											title="If you want to tick all the Checkboxes, You must click here..."></th>
										<th>ITEM NAME</th>
										<th>QUANTITY</th>
										<th>UNIT PRICE</th>
										<th>AMOUNT</th>
										<th>ACTION</th>
									</tr>
								</thead>

								<tbody id="tbodyid">

									<%!int x = 1;
	int row = 0;%>

									<%
									QuotationPreparationService ss1 = new QuotationPreparationService();
									QuotationPreparationBean bbean1 = new QuotationPreparationBean();
									List<QuotationPreparationBean> l = ss1.getAllQuotePreparationNumberlist(bbean1);

									if (l != null && !l.isEmpty()) {
										for (QuotationPreparationBean gbean : l) {
											String rowClass = (row++ % 2 == 0) ? "" : "table-secondary";
									%>
									<!-- Item Row -->
									<tr class="<%=rowClass%>">

										<!-- SI NO -->
										<td rowspan="2" class="text-center align-middle"><%=x++%></td>

										<!-- Checkbox -->
										<td class="text-center px-1"><input
											class="checkbox checkvalue" type="checkbox" id="checkidvalue"
											value="<%=gbean.getQupreid()%>"></td>

										<td class="font-weight-bold text-primary"
											data-qupreid="<%=gbean.getQupreid()%>" data-toggle="modal"
											data-target="#updatestaffphoto-modal"
											style="cursor: pointer;"
											onclick="viewgenitempropdetails(this)"><%=gbean.getGenitemname()%>
										</td>

										<td class="text-center text-muted gqty"><%=gbean.getTotalquantity()%>
										</td>

										<td class="text-center text-dark gprice"><%=gbean.getUnitprice()%>
										</td>

										<td class="text-center font-weight-bold text-success gamount"><%=gbean.getTotalamount()%>
										</td>

										<!-- Action -->
										<td class="text-center align-middle">

											<button class="btn btn-info btn-xxs"
												id="<%=gbean.getQupreid()%>" onclick="shortupitemdeta(this)">
												<i class="fas fa-edit"></i>
											</button>

											<button class="btn btn-dark btn-xxs"
												id="<%=gbean.getQupreid()%>"
												onclick="delquoitemprop(this.id)">
												<i class="fas fa-trash"></i>
											</button>

										</td>

									</tr>

									<!-- Specification Row -->
									<tr>
										<td colspan="6" class="py-1">
											<div class="spec-box">
												(<strong>Specifications:</strong>
												<%=gbean.getGenitemproperty()%>)
												<button class="btn btn-info btn-xxs"
													id="<%=gbean.getQureid()%>"
													onclick="updaquoteprepspeci(this.id)" data-toggle="modal"
													data-target="#updateacademicyear-modal">

													<i class="fas fa-edit"></i>
												</button>
											</div>

										</td>

									</tr>

									<%
									}
									} else {
									%>

									<tr>
										<td colspan="7" class="text-center">No Records Found</td>
									</tr>
									<%
}
%>
								</tbody>

								<%
								x = 1;
								%>
								<%
								x = 1;
								%>

							</table>
						</div>
						<div class="card-footer bg-light">

							<div class="form-row align-items-end">

								<!-- Quotation Number -->
								<div class="col-lg-9 col-md-8 col-sm-12">
									<div class="form-group mb-0">
										<label for="qureidvalue" class="font-weight-bold">
											Quotation Number <span class="text-danger">*</span>
										</label> <select class="form-control" id="qureidvalue"
											name="qureidvalue">
											<option value="">Select Quotation Number</option>
											<option value="" disabled>(Room No) Quote No -->
												Department --> (Total Amount)</option>

											<%
											QuotationRegisterService quoteService = new QuotationRegisterService();
											QuotationRegisterBean qBean = new QuotationRegisterBean();

											List<QuotationRegisterBean> qRBean = quoteService.getAllQuotationNumberlist(qBean);
											Iterator<QuotationRegisterBean> itrqrb = qRBean.listIterator();

											while (itrqrb.hasNext()) {
												QuotationRegisterBean sbd = itrqrb.next();
											%>

											<option value="<%=sbd.getQureid()%>">(<%=sbd.getRoomnumber()%>)
												<%=sbd.getQuotationno()%> -->
												<%=sbd.getDepartment()%> -->
												<%=sbd.getTotalamount()%>
											</option>

											<%
											}
											%>

										</select>
									</div>
								</div>

								<!-- Add Button -->
								<div class="col-lg-3 col-md-4 col-sm-12 mt-3 mt-md-0">
									<button type="button" class="btn btn-success btn-block"
										onclick="addquoteitemtoquoteregis()">
										<i class="fa fa-plus mr-1"></i> Move
									</button>
								</div>

							</div>

						</div>
					</div>

					<div id="updateacademicyear-modal" class="modal fade"
						data-backdrop="false" tabindex="-1" aria-hidden="true">

						<div class="modal-dialog">
							<div class="modal-content">
								<form class="updatedepartment" name="updatedepartment"
									method="post" action="">
									<div class="modal-header">
										<h4 class="modal-title">Update Generic Item
											Specifications</h4>
										<button type="button" class="close" data-dismiss="modal"
											aria-label="Close">
											<span aria-hidden="true">&times;</span>
										</button>
									</div>

									<div class="modal-body" id="updatedeptmodalbodycontent"></div>
									<div class="modal-footer justify-content-between">
										<button type="button" class="btn btn-default"
											data-dismiss="modal">Close</button>
										<input type="button" class="btn btn-primary" value="Update"
											onclick="getgenitempropupdate()">
									</div>
								</form>
							</div>
						</div>
					</div>

					<div id="updatestaffphoto-modal" class="modal fade"
						data-backdrop="false" tabindex="-1" aria-hidden="true">

						<div class="modal-dialog">
							<div class="modal-content">
								<form class="updatedepartment" name="updatedepartment"
									method="post" action="">
									<div class="modal-header">
										<h4 class="modal-title">Item Details</h4>
										Changed from "Update Department"
										<button type="button" class="close" data-dismiss="modal"
											aria-label="Close">
											<span aria-hidden="true">&times;</span>
										</button>
									</div>

									<div class="modal-body" id="updateusercontent"></div>


								</form>
							</div>
						</div>
					</div>
				</div>
			</div>





		</div>
 --%>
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

})(jQuery);
</script>

</html>