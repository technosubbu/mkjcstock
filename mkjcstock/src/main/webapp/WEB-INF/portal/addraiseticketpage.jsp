<%@page import="com.mkjcstock.service.roomallocation.RoomAllocationService"%>
<%@page import="com.mkjcstock.bean.roomallocation.RoomAllocationBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%String ggrialid = (String) request.getParameter("ggrialid");
String gblockname = (String) request.getParameter("gblockname");
String gfloorname = (String) request.getParameter("gfloorname");
String groomnumber = (String) request.getParameter("groomnumber");
String groompurpose = (String) request.getParameter("groompurpose");
String genitemname = (String) request.getParameter("ggenitemname");
String ggenfilename = (String) request.getParameter("ggenfilename");

String gallotqty = (String) request.getParameter("ggallottedqty");%>
<div class="modal-body" id="actualModalFormContent">
	<input type="hidden" name="ugrialid" id="ugrialid"
		value="<%=ggrialid%>" />
	<div class="row">
		<div class="col-6">
			<div class="form-group">
				<label for="ublockname">Block Name</label> <input type="text"
					class="form-control" id="ublockname" name="ublockname"
					readonly="readonly" value="<%=gblockname%>">
			</div>
		</div>
		<div class="col-6">
			<div class="form-group">
				<label for="ufloorname">Floor Name</label> <input type="text"
					class="form-control" id="ufloorname" name="ufloorname"
					readonly="readonly" value="<%=gfloorname%>">
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-4">
			<div class="form-group">
				<label for="uroomnumber">Room Number</label> <input type="text"
					class="form-control" id="uroomnumber" name="uroomnumber"
					readonly="readonly" value="<%=groomnumber%>">
			</div>
		</div>

		<div class="col-4">
			<div class="form-group">
				<label for="uroompurpose">Room Purpose</label> <input type="text"
					class="form-control" id="uroompurpose" name="uroompurpose"
					readonly="readonly" value="<%=groompurpose%>">
			</div>
		</div>

		<div class="col-4">
			<div class="form-group">
				<label for="uroompurpose">Generic Item Name</label> <input
					type="text" class="form-control" id="uroompurpose"
					name="uroompurpose" readonly="readonly" value="<%=genitemname%>">
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-4">
			<div class="form-group">
				<img
					src=${pageContext.request.contextPath}/GenericItemImageDelivery?file=<%=ggenfilename%> alt="Photo Not Available"
					title="Generic Item Photo" width="150px" height="80px">
			</div>
		</div>

		<div class="col-4">
			<div class="form-group">
				<label for="altqty">Allotted Qty.</label> <input type="text"
					class="form-control" id="altqty" name="altqty" readonly="readonly"
					value="<%=gallotqty%>">
			</div>
		</div>

		<div class="col-4">
			<div class="form-group">
				<label for="defitm">Defected Item Count</label> <input type="text"
					class="form-control" id="defitm" name="defitm" onkeyup="caldefproduct(this.value)" value="">
			</div>
		</div>
	</div>
	
	<div class="row">
		<div class="col-12">
		<div class="form-group">
    		<label for="description">Description</label>
    		<textarea class="form-control" rows="8" id="description" name="description" 
    				placeholder="This is first academic year" 
    				maxlength="30" title="Enter Academic year description" 
    				required="required">Not working or Damaged</textarea>
    	</div>
		</div>
	</div>
	
	</div>