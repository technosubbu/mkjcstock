<%@page import="com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService"%>
<%@page import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean"%>
<%@page import="java.util.List"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");

QuotationPreparationService service = new QuotationPreparationService();
List<QuotationPreparationBean> propertyList = null;
QuotationPreparationBean first = null;

if (acadIdParam != null && !acadIdParam.trim().isEmpty()) {

    try {
        propertyList = service.getQuotationItemProperties(acadIdParam);

        if (propertyList != null && !propertyList.isEmpty()) {
            first = propertyList.get(0);
%>

<!-- ================= ADMINLTE MODAL BODY ================= -->
<div class="modal-body" id="actualModalFormContent">

    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>

    <!-- ================= CARD ================= -->
    <div class="card card-primary card-outline">

        <!-- CARD HEADER -->
        <div class="card-header">
            <h3 class="card-title">
                <i class="fas fa-box-open"></i>
                Item Property Management
            </h3>
        </div>

        <!-- CARD BODY -->
        <div class="card-body">

            <!-- ================= TOP SECTION ================= -->
            <div class="row">

                <!-- IMAGE -->
                <div class="col-md-3 text-center">
                    <img
                        src=${pageContext.request.contextPath}/GenericItemImageDelivery?file=<%= first.getGenitemphoto() %>
                        class="img-fluid img-thumbnail elevation-2"
                        style="width:160px;height:160px;object-fit:contain;background:#fff;"
                    />
                </div>

                <!-- DETAILS -->
                <div class="col-md-3">
                    <label class="text-muted">Department</label>
                    <div class="h6 text-primary"><%= first.getDepartmenttype() %></div>
                </div>

                <div class="col-md-3">
                    <label class="text-muted">Department Code</label>
                    <div class="h6 text-primary"><%= first.getDepcode() %></div>
                </div>

                <div class="col-md-3">
                    <label class="text-muted">Item Name</label>
                    <div class="h6 text-primary"><%= first.getGenitemname() %></div>
                </div>

            </div>

            <hr>

            <!-- ================= TABLE ================= -->
            <div class="table-responsive">

                <table class="table table-bordered table-hover table-sm">

                    <thead class="text-dark">
                        <tr>
                            <th width="8%" class="text-center">SI</th>
                            <th width="35%" class="text-center">Property</th>
                            <th width="57%" class="text-center">Value</th>
                        </tr>
                    </thead>

                    <tbody>

                    <%
                        int i = 1;
                        for (QuotationPreparationBean bean : propertyList) {
                    %>

                        <tr>

                            <td class="text-center align-middle">
                                <%= i++ %>

                                <input type="hidden"
                                       name="qupripid" 
                                       value="<%= bean.getQupripid() %>">
                            </td>

                            <td class="align-middle">
                                <span class="font-weight-bold text-dark">
                                    <%= bean.getGenitemproperty() %>
                                </span>
                            </td>

                            <td>
                                <input type="text"
                                       class="form-control form-control-sm"
                                       name="propvalue" disabled="disabled"
                                       value="<%= bean.getPropvalue() %>"
                                       maxlength="300">
                            </td>

                        </tr>

                    <%
                        }
                    %>

                    </tbody>

                </table>

            </div>

        </div>

        <!-- CARD FOOTER -->
        <div class="card-footer text-right">
           

            <button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">
                Close
            </button>
        </div>

    </div>

</div>

<%
        } else {
%>

<div class="alert alert-warning text-center">
    No property details found.
</div>

<%
        }

    } catch (Exception e) {
        e.printStackTrace();
%>

<div class="alert alert-danger text-center">
    Error loading data.
</div>

<%
    }

} else {
%>

<div class="alert alert-danger text-center">
    Invalid ID.
</div>

<%
}
%>