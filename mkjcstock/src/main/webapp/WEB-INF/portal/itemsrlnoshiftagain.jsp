<%@page import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
<%@page import="com.mkjcstock.bean.roomallocation.RoomAllocationBean"%>
<%@page import="com.mkjcstock.service.roomallocation.RoomAllocationService"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%String acadIdParam = (String) request.getAttribute("upacaid");
String hidroomidvalue = request.getParameter("ugroomidgetavlue");
System.out.println("room = "+ hidroomidvalue +";the get value is "+ request.getParameter("ugroomidgetavlue"));
String currentAcayear = "";
String currentDescription = "";
String currentStatus = "";
String hiddenAcadId = "";
RoomAllocationBean academicYear = null;
if (acadIdParam != null && !acadIdParam.isEmpty()) {
	try {
		String rsfsrnoid = acadIdParam;
		RoomAllocationService quoteNoService = new RoomAllocationService();
		RoomAllocationBean getBean = new RoomAllocationBean();
		getBean.setRsfsrnoid(rsfsrnoid);
		List<RoomAllocationBean> ll = quoteNoService.getRoomSrlnoItemShiftAgain(getBean);
		Iterator<RoomAllocationBean> itr1 = ll.listIterator();
		while (itr1.hasNext()) {
	RoomAllocationBean cb = (RoomAllocationBean) itr1.next();%>
	<div class="modal-body" id="actualModalFormContent">
		<input type="hidden" name="udepidvalue" id="udepidvalue" value="<%=acadIdParam%>"/>
		<input type="hidden" name="usromidvalue" id="usromidvalue" value="<%=hidroomidvalue%>"/>
		<div class="row">
		<div class="col-4">
			<div class="form-group">
				<label for="itmname">Serial Number (Item Name)</label> 
				<input class="form-control" type="text" id="itmname" name="itmname" readonly value="<%=cb.getSerialno()%> (<%=cb.getGenericitemname()%>)"/>
			</div>
		</div>
		<div class="col-6">
		<div class="form-group">
		<label for="itmproperties">Item Properties</label>
		<textarea id="itmproperties" name="itmproperties" class="form-control" disabled="disabled" rows="5"><%=cb.getItemproperties()%></textarea>
		</div>
		</div>
		<div class="col-2">
			<div class="form-group">
				<label for="itmcode">Item code</label> 
				<input class="form-control" type="text" id="itmcode" name="itmcode" readonly value="<%=cb.getGenitemmodelcode()%>"/>
			</div>
		</div>
		</div>
		</div>
		
		<div class="row">
		<div class="col-4">
		<div class="form-group">
			<label for="saalotrom">Item Shifted</label><small>(for This Room)</small>
			<input class="form-control" type="text" id="saalotrom" name="saalotrom" readonly 
			value="<%=cb.getShiftqty()%>--(<%=cb.getUnit()%>)"/>
		</div>
		</div>
		<div class="col-2">
		<div class="form-group">
			<label for="shftaginrom">Quantity to shift</label> 
			<input class="form-control" type="text" id="shftaginrom" 
			name="shftaginrom" onkeyup="shagcalcqtysft(this.value)" value=""/>
		</div>
		</div>
		<div class="col-3">
		<div class="form-group">
		<label for="usastatus">Status</label> <input type="text"
			class="form-control" id="usastatus" name="usastatus" readonly
			value="<%=cb.getStatus()%>">
		</div>
		</div>
		<div class="col-3">
		<div class="form-group">
		<label for="usadatevalue">Date Value</label> <input type="date"
			class="form-control" id="usadatevalue" name="usadatevalue"
			value="">
		</div>
		</div>
		</div>
		
		<div class="row">
		<div class="col-12">
		<div class="form-group">
		<label for="safromroom">Origin Room</label>
		<input type="text" class="form-control" id="safromroom" name="safromroom" readonly
		value="<%=cb.getFromblockname()%> - <%=cb.getFromfloorname()%> - Room Number (<%=cb.getFromroomnumber()%>) - (<%=cb.getFromroompurpose()%>)">
		</div>
		</div>
		</div>
		
		<div class="row">
		<div class="col-12">
		<div class="form-group">
		<label for="satoroom">Current Room</label>
		<input type="text" class="form-control" id="satoroom" name="satoroom" readonly
		value="<%=cb.getToblockname()%> - <%=cb.getTofloorname()%> - Room Number (<%=cb.getToroomnumber()%>) - (<%=cb.getToroompurpose()%>)">
		</div>
		</div>
		</div>
		
		<div class="card">
		<div class="card-body">
		<div class="row">
		<div class="col-4">
			<div class="form-group">
				<label for="sablockname1">BLOCK NAME</label> <select
					class="form-control sagetfloorbafloor1" id="sablockname1"
					name="sablockname1">
					<option value="">Select Any One</option>
					<%
					BlockSettingsService service = new BlockSettingsService();
					BlockSettingsBean bean = new BlockSettingsBean();
					List<BlockSettingsBean> listBean = service.getFilterBasedBlockNameList(bean);
					Iterator<BlockSettingsBean> acairb = listBean.listIterator();
					while (acairb.hasNext()) {
						BlockSettingsBean sbd = new BlockSettingsBean();
						sbd = (BlockSettingsBean) acairb.next();
					%>
					<option value="<%=sbd.getBloid()%>"><%=sbd.getBlockname()%></option>
					<%}%>
				</select>
			</div>
		</div>
		<div class="col-3">
			<div class="form-group">
				<label for="safloorname1">FLOOR NAME</label> <select
					class="form-control sagetroomdetails1" id="safloorname1" name="safloorname1">
					<option value="">Select Any One</option>
				</select>
			</div>
		</div>
		<div class="col-4">
			<div class="form-group">
				<label for="saroomnumber1">Room Number &amp; (Purpose)</label> 
				<select	class="form-control getalloteditmdtls" id="saroomnumber1"
					name="saroomnumber1">
					<option value="">Select Any One</option>
				</select>
			</div>
		</div>
		</div>
		</div>
		</div>
	
<%
}
} catch (Exception e) {
System.err.println("Error fetching update Business profile Page: " + e.getMessage());
}
}
%>