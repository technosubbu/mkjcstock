<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.mkjcstock.service.general.academicyear.AcademicYearService" %>
<%@ page import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@ page import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService" %>
<%@ page import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@ page import="java.util.List" %>
<%response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setHeader("Expires", "0");
    response.setDateHeader("Expires", -1);
    if (session.getAttribute("username") == null) {
    	response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return;}
    AcademicYearService academicYearService = new AcademicYearService();
    List<AcademicYearBean> academicYears = academicYearService.getStatusBasedAcademicYearList("active");
    BlockSettingsService blockService = new BlockSettingsService();
    BlockSettingsBean blockFilter = new BlockSettingsBean();
    blockFilter.setStatus("active");
    List<BlockSettingsBean> blocks = blockService.getFilterBasedBlockNameList(blockFilter);
%>
<style>
#mkjcMapPage {
    width: 100%;
}
#mkjcMapPage .mkjc-map-header {
    border: 0;
    border-radius: 12px;
    overflow: hidden;
    margin-bottom: 16px;
    box-shadow: 0 4px 18px rgba(0,0,0,.08);
}
#mkjcMapPage .mkjc-map-header .card-header {
    border: 0;
    padding: 16px 20px;
    background: linear-gradient(135deg,#17a2b8 0%,#007bff 100%);
    color: #fff;
}
#mkjcMapPage .mkjc-map-header .card-title {
    margin: 0;
    font-size: 20px;
    font-weight: 700;
}
#mkjcMapPage .mkjc-map-header .subtitle {
    margin-top: 4px;
    font-size: 12px;
    opacity: .9;
}
#mkjcMapPage .mkjc-filter-card,
#mkjcMapPage .mkjc-map-card {
    border: 0;
    border-radius: 12px;
    box-shadow: 0 4px 20px rgba(0,0,0,.07);
}
#mkjcMapPage .mkjc-filter-card .card-body {
    padding: 18px;
}
#mkjcMapPage .mkjc-filter-title {
    margin-bottom: 14px;
    color: #495057;
    font-size: 12px;
    font-weight: 700;
    text-transform: uppercase;
    letter-spacing: .05em;
}
#mkjcMapPage label {
    color: #495057;
    font-size: 12px;
    font-weight: 700;
}

#mkjcMapPage .form-control {
    min-height: 40px;
    border-radius: 7px;
    border-color: #d8dde3;
    font-size: 13px;
    box-shadow: none;
}

#mkjcMapPage .form-control:focus {
    border-color: #17a2b8;
    box-shadow: 0 0 0 .15rem rgba(23,162,184,.12);
}

#mkjcMapPage .mkjc-map-card {
    overflow: hidden;
}

#mkjcMapPage .mkjc-map-card .card-header {
    background: #fff;
    border-bottom: 1px solid #edf0f2;
    padding: 13px 18px;
}

#mkjcMapPage .mkjc-map-card .card-title {
    margin: 0;
    color: #343a40;
    font-size: 15px;
    font-weight: 700;
}

#mkjcMapPage .mkjc-map-status {
    color: #6c757d;
    font-size: 11px;
}

#mkjcMapPage #floorMapWrapper {
    position: relative;
    width: 100%;
    min-height: 440px;
    max-height: 72vh;
    overflow: auto;
    padding: 12px;
    background: #f4f6f8;
    border: 1px solid #e1e5e9;
    border-radius: 8px;
}

#mkjcMapPage #floorMap {
    position: relative;
    width: 100%;
    min-height: 410px;
    overflow: auto;
    text-align: center;
    background: #fff;
    border-radius: 7px;
}

#mkjcMapPage .mkjc-map-help {
    margin-top: 10px;
    padding: 9px 12px;
    border: 1px solid #e9ecef;
    border-radius: 7px;
    background: #f8f9fa;
    color: #6c757d;
    font-size: 11px;
}

#mkjcMapPage .mkjc-map-help i {
    margin-right: 5px;
}

#floorMapWrapper {
    position: relative;
    width: 100%;
    height: 450px;
    min-height: 450px;
    overflow: auto;
    background: #ffffff;
    border: 1px solid #ddd;
    border-radius: 7px;
}

#floorMap {
    position: relative;
    width: 100%;
    height: 450px;
    min-height: 450px;
    overflow: auto;
    background: #ffffff;
}

#floorMap svg {
    display: block;
}

#resetFloorMap {
    position: absolute;
    top: 10px;
    right: 10px;
    z-index: 100;
    width: 42px;
    height: 42px;
}

#floorMapWrapper .mkjc-map-controls {
    position: absolute;
    top: 10px;
    right: 10px;
    z-index: 1000;
}

#floorMapWrapper .mkjc-map-control {
    width: 40px;
    height: 40px;
    margin-bottom: 4px;
    border: 1px solid #999;
    background: #ffffff;
    color: #333333;
    font-size: 22px;
    font-weight: bold;
    line-height: 38px;
    text-align: center;
    cursor: pointer;
    border-radius: 3px;
    padding: 0;
}

#floorMapWrapper .mkjc-map-control:hover {
    background: #eeeeee;
}

#floorMapWrapper .mkjc-map-control:active {
    background: #dddddd;
}

@media (max-width: 767.98px) {
    #mkjcMapPage .mkjc-map-header .card-title {
        font-size: 17px;
    }

    #mkjcMapPage #floorMapWrapper {
        min-height: 360px;
        max-height: 65vh;
    }

    #mkjcMapPage #floorMap {
        min-height: 330px;
    }
}
</style>

<div id="mkjcMapPage">

    <div class="card mkjc-map-header">

        <div class="card-header">

            <h3 class="card-title">
                <i class="fas fa-map-marked-alt mr-2"></i>
                View Map Details
            </h3>

            <div class="subtitle">
                Select academic year, block and floor to view the
                database-driven floor layout.
            </div>

        </div>

    </div>


    <div class="card mkjc-filter-card">

        <div class="card-body">

            <div class="mkjc-filter-title">
                <i class="fas fa-sliders-h mr-1"></i>
                Map Selection
            </div>

            <div class="row">

                <div class="col-md-4 col-lg-3">

                    <div class="form-group">

                        <label for="pracayr">
                            Academic Year
                        </label>

                        <select
                            class="form-control"
                            id="pracayr"
                            name="pracayr">

                            <option value="">
                                Select Academic Year
                            </option>

                            <%
                                if (academicYears != null) {
                                    for (AcademicYearBean ay : academicYears) {
                            %>

                            <option value="<%= ay.getAcadid() %>">
                                <%= ay.getAcademicyear() %>
                            </option>

                            <%
                                    }
                                }
                            %>

                        </select>

                    </div>

                </div>


                <div class="col-md-5 col-lg-5">

                    <div class="form-group">

                        <label for="blockname"> Block </label>

                        <select
                            class="form-control"
                            id="blockname"
                            name="blockname">

                            <option value="">
                                Select Block
                            </option>

                            <%
                                if (blocks != null) {
                                    for (BlockSettingsBean block : blocks) {
                            %>

                            <option value="<%= block.getBloid() %>">
                                <%= block.getBlockname() %>
                                <%
                                    if (block.getAlias() != null &&
                                        !block.getAlias().trim().isEmpty()) {
                                %>
                                    (<%= block.getAlias() %>)
                                <%
                                    }
                                %>
                            </option>

                            <%
                                    }
                                }
                            %>

                        </select>

                    </div>

                </div>


                <div class="col-md-3 col-lg-4">

                    <div class="form-group">

                        <label for="floorname">
                            Floor
                        </label>
                        <select class="form-control"
                            id="floorname"
                            name="floorname">

                            <option value="">
                                Select Floor
                            </option>

                        </select>

                    </div>

                </div>

            </div>

        </div>

    </div>


    <div class="card mkjc-map-card mt-3">

        <div class="card-header">

            <div class="d-flex justify-content-between align-items-center">

                <h3 class="card-title">
                    <i class="fas fa-drafting-compass mr-2 text-info"></i>
                    Floor Layout
                </h3>

                <span id="mkjcMapStatus" class="mkjc-map-status">
                    Ready
                </span>

            </div>

        </div>


        <div class="card-body">

            <div id="floorMapWrapper">

    <div id="floorMap"></div>
   

</div>


            <div class="mkjc-map-help">

                <i class="fas fa-info-circle"></i>

                Click a map element to view its details.
                Use the <b>+</b>, <b>−</b> and <b>⟳</b> controls
                to navigate the floor map.

            </div>

        </div>

    </div>

</div>
