(function ($, d3) {

    "use strict";

    function initFloorMap() {

        if ($("#pracayr").length === 0 || $("#floorname").length === 0) {
            return;
        }

        if (window.__mkjcFloorMapInitialized === true) {
            ensureMapContainer();
            return;
        }

        window.__mkjcFloorMapInitialized = true;

        console.log("Floor Map : initialized");

        ensureMapContainer();

        $(document)

            .off("change.floorMap", "#pracayr")

            .on("change.floorMap", "#pracayr", function () {

                console.log(

                    "Academic Year changed:",

                    $(this).val()

                );

                clearMap();

                resetFloorDropdown();

                loadFloors();

            });

        $(document)

            .off("change.floorMap", "#blockname")

            .on("change.floorMap", "#blockname", function () {

                console.log(

                    "Block changed:",

                    $(this).val()

                );

                clearMap();

                resetFloorDropdown();

                loadFloors();

            });


        /*

         * --------------------------------------------------------

         * FLOOR

         * --------------------------------------------------------

         */

        $(document)

            .off("change.floorMap", "#floorname")

            .on("change.floorMap", "#floorname", function () {

                var acadid = $("#pracayr").val();

                var bloid = $("#blockname").val();

                var floid = $(this).val();


                console.log(

                    "Floor changed:",

                    "acadid =", acadid,

                    "bloid =", bloid,

                    "floid =", floid

                );


                if (

                    !acadid ||

                    !bloid ||

                    !floid

                ) {

                    clearMap();

                    return;

                }


                loadFloorMap(

                    acadid,

                    bloid,

                    floid

                );

            });
    }


    /*

     * ============================================================

     * LOAD FLOORS

     * ============================================================

     */

    function loadFloors() {

        var acadid = $("#pracayr").val();

        var bloid = $("#blockname").val();


        console.log(

            "Loading floors:",

            acadid,

            bloid

        );


        resetFloorDropdown();


        clearMap();


        if (

            !acadid ||

            !bloid

        ) {

            return;

        }


        $.ajax({

            url:

                getContextPath() +

                "/GetFloorDetails",

            type: "POST",

            dataType: "json",

            data: {

                acadid: acadid,

                bloid: bloid

            },


            success: function (response) {

                console.log(

                    "GetFloorDetails SUCCESS:",

                    response

                );


                var floors = response;


                /*

                 * Support:

                 *

                 * [

                 *     {...},

                 *     {...}

                 * ]

                 *

                 * OR

                 *

                 * {

                 *     data: [...]

                 * }

                 */

                if (

                    response &&

                    !Array.isArray(response) &&

                    Array.isArray(response.data)

                ) {

                    floors = response.data;

                }


                if (!Array.isArray(floors)) {

                    console.error(

                        "Invalid floor response:",

                        response

                    );

                    showMapMessage(

                        "Unable to read floor details."

                    );

                    return;

                }


                $.each(

                    floors,

                    function (index, floor) {

                        $("#floorname").append(

                            $("<option>", {

                                value:

                                    floor.floid,

                                text:

                                    floor.floorname ||

                                    floor.alias ||

                                    ("Floor " + floor.floid)

                            })

                        );

                    }

                );


                console.log(

                    "Floors loaded:",

                    floors.length

                );

            },


            error: function (

                xhr,

                status,

                error

            ) {

                console.error(

                    "GetFloorDetails ERROR"

                );

                console.error(

                    "HTTP Status:",

                    xhr.status

                );

                console.error(

                    "Status:",

                    status

                );

                console.error(

                    "Error:",

                    error

                );

                console.error(

                    "Response:",

                    xhr.responseText

                );


                showMapMessage(

                    "Unable to load floors."

                );

            }

        });

    }


    /*

     * ============================================================

     * LOAD FLOOR MAP

     * ============================================================

     */

    function loadFloorMap(

        acadid,

        bloid,

        floid

    ) {

        console.log("Loading floor map:", acadid, bloid, floid);

        clearMap();

        showMapLoading();

        /* Load BOTH floor elements and room layouts. */

        var floorElements = $.ajax({

            url: getContextPath() + "/GetFloorPlotsDetails",

            type: "POST",

            dataType: "json",

            data: { acadid: acadid, bloid: bloid, floid: floid }

        });

        var roomLayouts = $.ajax({

            url: getContextPath() + "/GetRoomLayoutDetails",

            type: "POST",

            dataType: "json",

            data: { acadid: acadid, bloid: bloid, floid: floid }

        });

        $.when(floorElements, roomLayouts)

            .done(function (floorResponse, roomResponse) {

                var floorData = Array.isArray(floorResponse[0])

                    ? floorResponse[0] : [];

                var roomData = Array.isArray(roomResponse[0])

                    ? roomResponse[0] : [];

                console.log("Floor Elements:", floorData);

                console.log("Room Layouts:", roomData);

                roomData = roomData.map(function (d) {

                    return $.extend({}, d, {

                        elementid: d.elementid != null ? d.elementid : d.layoutid,

                        elementname: d.elementname || d.roomnumber || "",

                        shapetype: d.shapetype || "RECTANGLE"

                    });

                });

                var combined = floorData.concat(roomData);

                if (combined.length === 0) {

                    clearMap();

                    showMapMessage("No floor layout found.");

                    return;

                }

                drawFloorMap(combined);

            })

            .fail(function (xhr, status, error) {

                console.error("Floor map loading failed");

                console.error("HTTP Status:", xhr && xhr.status);

                console.error("Status:", status);

                console.error("Error:", error);

                console.error("Response:", xhr && xhr.responseText);

                clearMap();

                showMapMessage("Unable to load floor map.");

            });

    }


    function drawFloorMap(elements) {

        console.log("DRAW FLOOR MAP START");

        console.log("Elements:", elements);

        clearMap();

        if (!Array.isArray(elements) || elements.length === 0) {

            showMapMessage("No floor layout found.");

            return;

        }

        elements = elements.filter(function (d) {

            return d && String(d.status || "").toLowerCase() !== "inactive";

        });

        if (elements.length === 0) {

            showMapMessage("No active room layout found.");

            return;

        }

        elements.sort(function (a, b) {

            var za = number(a.zindex);

            var zb = number(b.zindex);

            if (za !== zb) {

                return za - zb;

            }

            return number(a.elementid) - number(b.elementid);

        });

        var bounds = calculateBounds(elements);

        var minX = bounds.minX;

        var minY = bounds.minY;

        var maxX = bounds.maxX;

        var maxY = bounds.maxY;

        console.log("Map bounds:", {

            minX: minX,

            minY: minY,

            maxX: maxX,

            maxY: maxY

        });

        var padding = 30;

        var mapWidth =

            (maxX - minX) + (padding * 2);

        var mapHeight =

            (maxY - minY) + (padding * 2);

        mapWidth = Math.max(mapWidth, 400);

        mapHeight = Math.max(mapHeight, 300);

        console.log("SVG viewBox:", mapWidth, mapHeight);

        var mapContainer = d3.select("#floorMap");

		console.log("========== MAP DOM DEBUG ==========");

		console.log(

		    "floorMap count:",

		    document.querySelectorAll("#floorMap").length

		);

		console.log(

		    "floorMap element:",

		    document.getElementById("floorMap")

		);

		console.log(

		    "floorMap width:",

		    $("#floorMap").width()

		);

		console.log(

		    "floorMap height:",

		    $("#floorMap").height()

		);

		console.log(

		    "Existing SVG:",

		    $("#floorMap").find("svg").length

		);

		console.log("==================================");

        if (mapContainer.empty()) {

            console.error("#floorMap container not found");

            return;

        }

        var svg = mapContainer

            .append("svg")

            .attr("class", "mkjc-floor-svg")

            .attr("width", "100%")

            .attr("height", Math.max(mapHeight, 450) + "px")

            .attr("viewBox", "0 0 " + mapWidth + " " + mapHeight)

            .attr("preserveAspectRatio", "xMidYMid meet")

            .style("display", "block")

            .style("visibility", "visible")

            .style("opacity", "1")

            .style("background", "#ffffff");

        svg.append("rect")

            .attr("x", 0)

            .attr("y", 0)

            .attr("width", mapWidth)

            .attr("height", mapHeight)

            .attr("fill", "#ffffff")

            .attr("stroke", "#cccccc")

            .attr("stroke-width", 1);

        var viewport = svg

            .append("g")

            .attr("class", "map-viewport");

        var contentGroup = viewport

            .append("g")

            .attr("class", "floor-content")

            .attr(

                "transform",

                "translate(" +

                (padding - minX) + "," +

                (padding - minY) + ")"

            );

        elements.forEach(function (element) {

            console.log(

                "Drawing element:",

                element.elementid,

                element.elementname,

                element.shapetype,

                element.posx,

                element.posy,

                element.width,

                element.height,

                element.fillcolor,

                element.strokecolor

            );

            drawElement(contentGroup, element);

        });



        var zoomBehavior = d3.zoom()

            .scaleExtent([0.5, 5])

            .on("zoom", function (event) {

                viewport.attr("transform", event.transform);

            });

			svg.call(zoomBehavior);

			window.floorMapZoomBehavior = zoomBehavior;

			createZoomControls(zoomBehavior);

			addMapStyles();

        console.log(

            "Floor map rendered:",

            elements.length,

            "elements"

        );

    }


    function calculateBounds(elements) {

        var minX = Infinity;

        var minY = Infinity;

        var maxX = -Infinity;

        var maxY = -Infinity;


        elements.forEach(function (d) {

            var x =

                number(d.posx);

            var y =

                number(d.posy);

            var width =

                number(d.width);

            var height =

                number(d.height);


            /*

             * Rectangle / circle bounds

             */

            minX =

                Math.min(

                    minX,

                    x

                );


            minY =

                Math.min(

                    minY,

                    y

                );


            maxX =

                Math.max(

                    maxX,

                    x + width

                );


            maxY =

                Math.max(

                    maxY,

                    y + height

                );


            /*

             * Polygon / line points

             */

            if (d.points) {

                var points =

                    parsePoints(

                        d.points

                    );


                points.forEach(

                    function (p) {

                        minX =

                            Math.min(

                                minX,

                                p[0]

                            );


                        minY =

                            Math.min(

                                minY,

                                p[1]

                            );


                        maxX =

                            Math.max(

                                maxX,

                                p[0]

                            );


                        maxY =

                            Math.max(

                                maxY,

                                p[1]

                            );

                    }

                );

            }

        });


        /*

         * Safety

         */

        if (

            !isFinite(minX) ||

            !isFinite(minY) ||

            !isFinite(maxX) ||

            !isFinite(maxY)

        ) {

            minX = 0;

            minY = 0;

            maxX = 500;

            maxY = 400;

        }


        return {

            minX: minX,

            minY: minY,

            maxX: maxX,

            maxY: maxY

        };

    }


    /*

     * ============================================================

     * CREATE GRID

     * ============================================================

     */

    function createGrid(

        svg,

        width,

        height

    ) {

        var gridGroup =

            svg.append("g")

                .attr(

                    "class",

                    "map-grid"

                );


        var gridSize = 40;


        /*

         * Vertical

         */

        for (

            var x = 0;

            x <= width;

            x += gridSize

        ) {

            gridGroup

                .append("line")

                .attr(

                    "x1",

                    x

                )

                .attr(

                    "y1",

                    0

                )

                .attr(

                    "x2",

                    x

                )

                .attr(

                    "y2",

                    height

                )

                .attr(

                    "stroke",

                    "#e8e8e8"

                )

                .attr(

                    "stroke-width",

                    1

                )

                .attr(

                    "stroke-dasharray",

                    "3 5"

                );

        }


        /*

         * Horizontal

         */

        for (

            var y = 0;

            y <= height;

            y += gridSize

        ) {

            gridGroup

                .append("line")

                .attr(

                    "x1",

                    0

                )

                .attr(

                    "y1",

                    y

                )

                .attr(

                    "x2",

                    width

                )

                .attr(

                    "y2",

                    y

                )

                .attr(

                    "stroke",

                    "#e8e8e8"

                )

                .attr(

                    "stroke-width",

                    1

                )

                .attr(

                    "stroke-dasharray",

                    "3 5"

                );

        }

    }


    /*

     * ============================================================

     * DRAW ELEMENT

     * ============================================================

     */

    function drawElement(

        container,

        d

    ) {

        var shapeType =

            String(

                d.shapetype || ""

            )

                .trim()

                .toUpperCase();


        switch (shapeType) {

            case "RECT":

            case "RECTANGLE":

                drawRectangle(

                    container,

                    d

                );

                break;


            case "POLYGON":

                drawPolygon(

                    container,

                    d

                );

                break;


            case "LINE":

            case "POLYLINE":

                drawLine(

                    container,

                    d

                );

                break;


            case "CIRCLE":

                drawCircle(

                    container,

                    d

                );

                break;


            default:

                console.warn(

                    "Unknown shape type:",

                    shapeType,

                    d

                );

                /*

                 * Fallback to rectangle

                 */

                drawRectangle(

                    container,

                    d

                );

                break;

        }

    }


    /*

     * ============================================================

     * DRAW RECTANGLE

     * ============================================================

     */

    function drawRectangle(

        container,

        d

    ) {

        var x =

            number(d.posx);

        var y =

            number(d.posy);

        var width =

            number(d.width);

        var height =

            number(d.height);

        var rotation =

            number(d.rotation);


        /*

         * COLORS FROM DATABASE

         */

        var fill =

            normalizeColor(

                d.fillcolor,

                "#ffffff"

            );


        var stroke =

            normalizeColor(

                d.strokecolor,

                "#333333"

            );


        /*

         * ELEMENT GROUP

         *

         * IMPORTANT:

         *

         * elementid comes from MySQL.

         */

        var group =

            container

                .append("g")

                .attr(

                    "class",

                    "floor-element"

                )

                .attr(

                    "data-elementid",

                    d.elementid

                )

                .attr(

                    "data-shapetype",

                    d.shapetype || ""

                );


        /*

         * RECTANGLE

         */

        var rect =

            group

                .append("rect")

                .attr(

                    "class",

                    "floor-element-shape"

                )

                .attr(

                    "x",

                    x

                )

                .attr(

                    "y",

                    y

                )

                .attr(

                    "width",

                    width

                )

                .attr(

                    "height",

                    height

                )

                /*

                 * DATABASE COLOR

                 */

                .attr(

                    "fill",

                    fill

                )

                .attr(

                    "stroke",

                    stroke

                )

                .attr(

                    "stroke-width",

                    2

                )

                .attr(

                    "fill-opacity",

                    1

                )

                .attr(

                    "stroke-opacity",

                    1

                );


        /*

         * ROTATION

         */

        if (rotation !== 0) {

            rect.attr(

                "transform",

                "rotate(" +

                rotation +

                " " +

                (x + width / 2) +

                " " +

                (y + height / 2) +

                ")"

            );

        }


        /*

         * EVENTS

         */

        attachElementEvents(

            rect,

            d,

            fill,

            stroke

        );


        /*

         * LABEL

         */

        drawLabel(

            group,

            d

        );

    }


    /*

     * ============================================================

     * DRAW POLYGON

     * ============================================================

     */

    function drawPolygon(

        container,

        d

    ) {

        var points =

            parsePoints(

                d.points

            );


        if (points.length < 3) {

            console.warn(

                "Polygon requires at least 3 points:",

                d

            );

            return;

        }


        var pointString =

            points

                .map(function (p) {

                    return (

                        p[0] +

                        "," +

                        p[1]

                    );

                })

                .join(" ");


        var fill =

            normalizeColor(

                d.fillcolor,

                "#ffffff"

            );


        var stroke =

            normalizeColor(

                d.strokecolor,

                "#333333"

            );


        var group =

            container

                .append("g")

                .attr(

                    "class",

                    "floor-element"

                )

                .attr(

                    "data-elementid",

                    d.elementid

                );


        var polygon =

            group

                .append("polygon")

                .attr(

                    "class",

                    "floor-element-shape"

                )

                .attr(

                    "points",

                    pointString

                )

                .attr(

                    "fill",

                    fill

                )

                .attr(

                    "stroke",

                    stroke

                )

                .attr(

                    "stroke-width",

                    2

                )

                .attr(

                    "fill-opacity",

                    1

                )

                .attr(

                    "stroke-opacity",

                    1

                );


        attachElementEvents(

            polygon,

            d,

            fill,

            stroke

        );


        drawLabel(

            group,

            d

        );

    }


    /*

     * ============================================================

     * DRAW LINE

     * ============================================================

     */

    function drawLine(

        container,

        d

    ) {

        var points =

            parsePoints(

                d.points

            );


        if (points.length < 2) {

            console.warn(

                "Line requires at least two points:",

                d

            );

            return;

        }


        var stroke =

            normalizeColor(

                d.strokecolor,

                "#333333"

            );


        var strokeWidth =

            number(d.height);


        if (

            strokeWidth <= 0

        ) {

            strokeWidth = 2;

        }


        var group =

            container

                .append("g")

                .attr(

                    "class",

                    "floor-element"

                )

                .attr(

                    "data-elementid",

                    d.elementid

                );


        var line =

            group

                .append("polyline")

                .attr(

                    "class",

                    "floor-element-shape"

                )

                .attr(

                    "points",

                    points

                        .map(function (p) {

                            return (

                                p[0] +

                                "," +

                                p[1]

                            );

                        })

                        .join(" ")

                )

                .attr(

                    "fill",

                    "none"

                )

                .attr(

                    "stroke",

                    stroke

                )

                .attr(

                    "stroke-width",

                    strokeWidth

                );


        attachElementEvents(

            line,

            d,

            "none",

            stroke

        );


        drawLabel(

            group,

            d

        );

    }


    /*

     * ============================================================

     * DRAW CIRCLE

     * ============================================================

     */

    function drawCircle(

        container,

        d

    ) {

        var x =

            number(d.posx);

        var y =

            number(d.posy);

        var width =

            number(d.width);

        var height =

            number(d.height);


        var cx =

            x +

            (width / 2);


        var cy =

            y +

            (height / 2);


        var radius =

            Math.min(

                width,

                height

            ) / 2;


        var fill =

            normalizeColor(

                d.fillcolor,

                "#ffffff"

            );


        var stroke =

            normalizeColor(

                d.strokecolor,

                "#333333"

            );


        var group =

            container

                .append("g")

                .attr(

                    "class",

                    "floor-element"

                )

                .attr(

                    "data-elementid",

                    d.elementid

                );


        var circle =

            group

                .append("circle")

                .attr(

                    "class",

                    "floor-element-shape"

                )

                .attr(

                    "cx",

                    cx

                )

                .attr(

                    "cy",

                    cy

                )

                .attr(

                    "r",

                    radius

                )

                .attr(

                    "fill",

                    fill

                )

                .attr(

                    "stroke",

                    stroke

                )

                .attr(

                    "stroke-width",

                    2

                );


        attachElementEvents(

            circle,

            d,

            fill,

            stroke

        );


        drawLabel(

            group,

            d

        );

    }


    /*

     * ============================================================

     * ELEMENT EVENTS

     * ============================================================

     */

    function attachElementEvents(

        element,

        d,

        originalFill,

        originalStroke

    ) {

        element

            .style(

                "cursor",

                "pointer"

            )


            /*

             * ----------------------------------------------------

             * MOUSE OVER

             * ----------------------------------------------------

             */

            .on(

                "mouseover",

                function () {

                    d3.select(this)

                        .attr(

                            "stroke-width",

                            3

                        );

                }

            )


            /*

             * ----------------------------------------------------

             * MOUSE OUT

             * ----------------------------------------------------

             */

            .on(

                "mouseout",

                function () {

                    /*

                     * If selected, don't remove

                     * selected border.

                     */

                    if (

                        this.__selectedElement

                    ) {

                        return;

                    }


                    d3.select(this)

                        .attr(

                            "stroke-width",

                            2

                        );

                }

            )


            /*

             * ----------------------------------------------------

             * CLICK

             * ----------------------------------------------------

             */

            .on(

                "click",

                function (event) {

                    event.stopPropagation();


                    selectElement(

                        this,

                        d,

                        originalFill,

                        originalStroke

                    );

                }

            );

    }


    /*

     * ============================================================

     * SELECT ELEMENT

     * ============================================================

     */

    function selectElement(

        element,

        d,

        originalFill,

        originalStroke

    ) {

        /*

         * Remove previous selection

         */

        d3.selectAll(

            ".floor-element-shape"

        )

            .each(function () {

                var node =

                    d3.select(this);


                var original =

                    this.__originalColors;


                if (original) {

                    node

                        .attr(

                            "fill",

                            original.fill

                        )

                        .attr(

                            "stroke",

                            original.stroke

                        )

                        .attr(

                            "stroke-width",

                            2

                        );

                }


                this.__selectedElement =

                    false;

            });


        /*

         * Store original colors

         */

        element.__originalColors = {

            fill:

                originalFill,

            stroke:

                originalStroke

        };


        /*

         * Selected appearance

         *

         * IMPORTANT:

         *

         * Keep original DB fill color.

         * Only change border.

         */

        d3.select(element)

            .attr(

                "fill",

                originalFill

            )

            .attr(

                "stroke",

                "#1a73e8"

            )

            .attr(

                "stroke-width",

                3

            );


        element.__selectedElement =

            true;


        /*

         * Details

         */

        showElementDetails(

            d

        );


        console.log(

            "Selected floor element:",

            d

        );

    }


    /*

     * ============================================================

     * DRAW LABEL

     * ============================================================

     */

    function drawLabel(

        container,

        d

    ) {

        if (

            !d.elementname ||

            String(d.elementname).trim() === ""

        ) {

            return;

        }


        var labelX =

            number(d.labelx);


        var labelY =

            number(d.labely);


        /*

         * If no label position supplied,

         * use element center.

         */

        if (

            labelX === 0 &&

            labelY === 0

        ) {

            labelX =

                number(d.posx) +

                number(d.width) / 2;


            labelY =

                number(d.posy) +

                number(d.height) / 2;

        }


        /*

         * Label group

         */

        var label =

            container

                .append("text")

                .attr(

                    "class",

                    "floor-element-label"

                )

                .attr(

                    "x",

                    labelX

                )

                .attr(

                    "y",

                    labelY

                )

                .attr(

                    "text-anchor",

                    "middle"

                )

                .attr(

                    "dominant-baseline",

                    "middle"

                )

                .attr(

                    "font-size",

                    getLabelFontSize(d)

                )

                .attr(

                    "font-weight",

                    "600"

                )

                .attr(

                    "fill",

                    "#333333"

                )

                .style(

                    "pointer-events",

                    "none"

                );


        /*

         * Support long room names.

         */

        var text =

            String(

                d.elementname

            ).trim();


        var lines =

            splitLabel(

                text,

                d

            );


        var lineHeight =

            14;


        var startY =

            labelY -

            ((lines.length - 1) *

                lineHeight / 2);


        lines.forEach(

            function (line, index) {

                label

                    .append("tspan")

                    .attr(

                        "x",

                        labelX

                    )

                    .attr(

                        "y",

                        startY +

                        (index * lineHeight)

                    )

                    .text(line);

            }

        );

    }


    /*

     * ============================================================

     * LABEL FONT SIZE

     * ============================================================

     */

    function getLabelFontSize(d) {

        var width =

            number(d.width);

        var height =

            number(d.height);


        var size = 11;


        if (

            width < 60 ||

            height < 40

        ) {

            size = 9;

        }


        if (

            width < 45 ||

            height < 30

        ) {

            size = 8;

        }


        return size + "px";

    }


    /*

     * ============================================================

     * SPLIT LABEL

     * ============================================================

     */

    function splitLabel(

        text,

        d

    ) {

        var width =

            number(d.width);


        /*

         * Short names don't need wrapping.

         */

        if (

            text.length <= 16

        ) {

            return [text];

        }


        /*

         * Approximate character count

         * based on database width.

         */

        var maxChars =

            Math.max(

                8,

                Math.floor(width / 7)

            );


        var words =

            text.split(/\s+/);


        var lines = [];

        var current = "";


        words.forEach(

            function (word) {

                var test =

                    current

                        ? current + " " + word

                        : word;


                if (

                    test.length >

                    maxChars

                ) {

                    if (current) {

                        lines.push(

                            current

                        );

                    }

                    current = word;

                } else {

                    current = test;

                }

            }

        );


        if (current) {

            lines.push(

                current

            );

        }


        /*

         * Maximum 4 lines

         */

        if (

            lines.length > 4

        ) {

            lines =

                lines.slice(0, 4);

            lines[3] =

                lines[3] + "...";

        }


        return lines;

    }


    /*

     * ============================================================

     * MAP TITLE

     * ============================================================

     */

    function drawMapTitle(

        svg,

        elements,

        mapWidth

    ) {

        if (

            !elements ||

            elements.length === 0

        ) {

            return;

        }


        var first =

            elements[0];


        var floorName =

            first.floorname ||

            "Floor";


        var blockName =

            first.blockname ||

            "Block";


        svg

            .append("text")

            .attr(

                "x",

                20

            )

            .attr(

                "y",

                25

            )

            .attr(

                "font-size",

                "16px"

            )

            .attr(

                "font-weight",

                "700"

            )

            .attr(

                "fill",

                "#343a40"

            )

            .text(

                floorName +

                " - " +

                blockName

            );

    }


    /*

     * ============================================================

     * ZOOM CONTROLS

     * ============================================================

     */

	function createZoomControls(zoomBehavior) {

	    var wrapper = $("#floorMapWrapper");

	    if (!wrapper.length) {
	        console.error("floorMapWrapper not found");
	        return;
	    }

	    // Remove old controls
	    wrapper.find(".mkjc-map-controls").remove();

	    // Make wrapper the positioning parent
	    wrapper.css("position", "relative");

	    var controls = $("<div>")
	        .addClass("mkjc-map-controls")
	        .css({
	            position: "absolute",
	            top: "10px",
	            right: "10px",
	            zIndex: "1000",
	            display: "flex",
	            flexDirection: "column",
	            gap: "4px"
	        });

	    var zoomIn = $("<button>")
	        .attr({
	            type: "button",
	            title: "Zoom in"
	        })
	        .addClass("mkjc-map-control")
	        .text("+");

	    var zoomOut = $("<button>")
	        .attr({
	            type: "button",
	            title: "Zoom out"
	        })
	        .addClass("mkjc-map-control")
	        .text("−");

	    var reset = $("<button>")
	        .attr({
	            type: "button",
	            title: "Reset zoom"
	        })
	        .addClass("mkjc-map-control")
	        .text("⟳");

	    controls.append(zoomIn);
	    controls.append(zoomOut);
	    controls.append(reset);

	    wrapper.append(controls);

	    /*
	     * Zoom In
	     */
	    zoomIn.off("click").on("click", function(e) {

	        e.preventDefault();
	        e.stopPropagation();

	        var svg = d3.select("#floorMap svg");

	        if (svg.empty()) {
	            return;
	        }

	        svg.transition()
	            .duration(250)
	            .call(
	                zoomBehavior.scaleBy,
	                1.3
	            );
	    });

	    /*
	     * Zoom Out
	     */
	    zoomOut.off("click").on("click", function(e) {

	        e.preventDefault();
	        e.stopPropagation();

	        var svg = d3.select("#floorMap svg");

	        if (svg.empty()) {
	            return;
	        }

	        svg.transition()
	            .duration(250)
	            .call(
	                zoomBehavior.scaleBy,
	                0.7
	            );
	    });

	    /*
	     * Reset
	     */
	    reset.off("click").on("click", function(e) {

	        e.preventDefault();
	        e.stopPropagation();

	        var svg = d3.select("#floorMap svg");

	        if (svg.empty()) {
	            return;
	        }

	        svg.transition()
	            .duration(300)
	            .call(
	                zoomBehavior.transform,
	                d3.zoomIdentity
	            );
	    });

	    console.log("Map zoom controls created");
	}

    /*

     * ============================================================

     * DETAILS PANEL

     * ============================================================

     */

    function showElementDetails(d) {

        /*

         * Your current JSP may not have details-box.

         *

         * In that case just log to console.

         */

        if (

            $("#details-box").length === 0

        ) {

            console.log(

                "Element details:",

                d

            );

            return;

        }


        var name =

            d.elementname ||

            "Unnamed Element";


        var type =

            d.shapetype ||

            "-";


        var status =

            d.status ||

            "-";


        var room =

            d.roomnumber ||

            "-";


        var space =

            d.spacetype ||

            "-";


        var description =

            d.spacedescription ||

            "-";


        var html =

            '<div class="info-card active">' +

                '<h3>' +

                    escapeHtml(name) +

                '</h3>' +

                '<p>' +

                    '<strong>Element ID:</strong> ' +

                    escapeHtml(

                        d.elementid || "-"

                    ) +

                '</p>' +

                '<p>' +

                    '<strong>Shape:</strong> ' +

                    escapeHtml(type) +

                '</p>' +

                '<p>' +

                    '<strong>Room:</strong> ' +

                    escapeHtml(room) +

                '</p>' +

                '<p>' +

                    '<strong>Area Type:</strong> ' +

                    escapeHtml(space) +

                '</p>' +

                '<p>' +

                    '<strong>Description:</strong> ' +

                    escapeHtml(description) +

                '</p>' +

                '<p>' +

                    '<strong>Status:</strong> ' +

                    escapeHtml(status) +

                '</p>' +

            '</div>';


        $("#details-box")

            .html(html);

    }


    /*

     * ============================================================

     * PARSE POINTS

     * ============================================================

     *

     * Supported:

     *

     * 1.

     * [[10,10],[100,10],[100,50]]

     *

     * 2.

     * 10,10 100,10 100,50

     *

     * 3.

     * 10,10;100,10;100,50

     *

     * ============================================================

     */

    function parsePoints(points) {

        if (

            points === null ||

            points === undefined

        ) {

            return [];

        }


        /*

         * Already an array

         */

        if (

            Array.isArray(points)

        ) {

            return points;

        }


        var value =

            String(points).trim();


        if (

            value === ""

        ) {

            return [];

        }


        /*

         * Try JSON

         */

        try {

            var json =

                JSON.parse(value);


            if (

                Array.isArray(json)

            ) {

                return json.map(

                    function (p) {

                        return [

                            number(p[0]),

                            number(p[1])

                        ];

                    }

                );

            }

        } catch (e) {

            /*

             * Not JSON.

             * Continue.

             */

        }


        /*

         * Replace semicolon

         */

        value =

            value.replace(

                /;/g,

                " "

            );


        /*

         * Split coordinate pairs

         */

        var pairs =

            value.split(

                /\s+/

            );


        var result = [];


        pairs.forEach(

            function (pair) {

                var parts =

                    pair.split(",");


                if (

                    parts.length >= 2

                ) {

                    result.push([

                        number(parts[0]),

                        number(parts[1])

                    ]);

                }

            }

        );


        return result;

    }


    /*

     * ============================================================

     * NUMBER

     * ============================================================

     */

    function number(value) {

        var n =

            parseFloat(value);


        if (

            isNaN(n)

        ) {

            return 0;

        }


        return n;

    }


    /*

     * ============================================================

     * COLOR

     * ============================================================

     */

    function normalizeColor(

        value,

        defaultColor

    ) {

        if (

            value === null ||

            value === undefined

        ) {

            return defaultColor;

        }


        value =

            String(value).trim();


        if (

            value === ""

        ) {

            return defaultColor;

        }


        /*

         * Remove accidental quotes

         */

        value =

            value.replace(

                /^["']|["']$/g,

                ""

            );


        return value;

    }


    /*

     * ============================================================

     * ESCAPE HTML

     * ============================================================

     */

    function escapeHtml(value) {

        return String(value)

            .replace(

                /&/g,

                "&amp;"

            )

            .replace(

                /</g,

                "&lt;"

            )

            .replace(

                />/g,

                "&gt;"

            )

            .replace(

                /"/g,

                "&quot;"

            )

            .replace(

                /'/g,

                "&#039;"

            );

    }


	function ensureMapContainer() {
	    var map = $("#floorMap");
	    if (!map.length) {
	        console.error("ERROR: #floorMap does not exist");
	        return $();
	    }
	    if (map.prop("tagName").toLowerCase() !== "div") {
	        console.warn("Replacing invalid #floorMap element");
	        var newMap = $("<div>", {
	            id: "floorMap"
	        });
	        map.replaceWith(newMap);
	        map = newMap;
	    }
	    map.css({
	        position: "relative",
	        width: "100%",
	        minHeight: "450px",
	        height: "450px",
	        overflow: "auto",
	        background: "#ffffff"
	    });
	    return map;
	}
    function clearMap() {

        var map = ensureMapContainer();

        if (!map) {
            return;
        }

        map.empty();

    }


    /*

     * ============================================================

     * RESET FLOOR DROPDOWN

     * ============================================================

     */

    function resetFloorDropdown() {

        if (

            $("#floorname").length === 0

        ) {

            return;

        }


        $("#floorname")

            .empty()

            .append(

                $("<option>", {

                    value: "",

                    text: "Select Any One"

                })

            );

    }


    /*

     * ============================================================

     * SHOW MAP LOADING

     * ============================================================

     */

    function showMapLoading() {

        var map = ensureMapContainer();

        if (!map) {
            return;
        }

        map.html(
            '<div class="text-center p-4">' +
                '<div class="mkjc-map-loading">Loading floor map...</div>' +
            '</div>'
        );

    }


    /*

     * ============================================================

     * SHOW MAP MESSAGE

     * ============================================================

     */

    function showMapMessage(
        message
    ) {

        var map = ensureMapContainer();

        if (!map) {
            return;
        }

        map.html(
            '<div class="text-center p-4 text-muted">' +
                escapeHtml(message) +
            '</div>'
        );

    }


    /*

     * ============================================================

     * CONTEXT PATH

     * ============================================================

     */

    function getContextPath() {

        /*

         * Your home.jsp should define:

         *

         * var contextPath =

         *     "${pageContext.request.contextPath}";

         *

         */

        if (

            typeof window.contextPath !==

            "undefined"

        ) {

            return window.contextPath;

        }


        /*

         * Fallback

         */

        var path =

            window.location.pathname;


        var parts =

            path.split("/");


        if (

            parts.length > 1 &&

            parts[1]

        ) {

            return "/" + parts[1];

        }
        return "";
    }
    
    function addMapStyles() {
        if (
            $("#mkjc-floor-map-style").length
		   ) {
            return;
        }
        var css =
            '<style id="mkjc-floor-map-style">' +
                '#floorMap {' +
                    'position: relative;' +
                    'width: 100%;' +
                    'min-height: 450px;' +
                    'text-align: center;' +
                '}' +
                '.mkjc-floor-svg {' +
                    'display: block;' +
                    'margin: 0 auto;' +
                    'width: 100%;' +
                    'height: 450px;' +
                    'min-height: 450px;' +
                    'background: #f8f9fa;' +
                    'border: 1px solid #d0d0d0;' +
                '}' +

                '.floor-element-shape {' +

                    'vector-effect: non-scaling-stroke;' +

                    'visibility: visible;' +

                    'opacity: 1;' +

                '}' +

                '.floor-element-label {' +

                    'font-family: Arial, Helvetica, sans-serif;' +

                    'user-select: none;' +

                '}' +

                '.mkjc-map-controls {' +

                    'position: absolute;' +

                    'right: 15px;' +

                    'bottom: 15px;' +

                    'display: flex;' +

                    'flex-direction: column;' +

                    'gap: 6px;' +

                    'z-index: 20;' +

                '}' +

                '.mkjc-map-control {' +

                    'width: 42px;' +

                    'height: 42px;' +

                    'border: 1px solid #ccc;' +

                    'background: #ffffff;' +

                    'border-radius: 5px;' +

                    'font-size: 20px;' +

                    'font-weight: bold;' +

                    'cursor: pointer;' +

                    'box-shadow: 0 2px 5px rgba(0,0,0,0.15);' +

                '}' +

                '.mkjc-map-control:hover {' +
                    'background: #f1f1f1;' +
                '}' +
                '.floor-element-shape:hover {' +
                    'filter: brightness(0.97);' +
                '}' +
            '</style>';
        $("head").append(css);

    }
	window.initFloorMap = function () {
        if (!window.jQuery || !window.d3) {
            console.error(
                "MKJC Floor Map: jQuery and D3 are required."
            );
            return;
        }
        initFloorMap();
    };
    $(document).ready(function () {
        initFloorMap();
    });
	})(jQuery, d3);
	window.clearMap = function () {
	    $("#floorMap").empty();
	};
	window.showMapLoading = function () {
	    if ($("#floorMap").length === 0) {
	        return;
	    }
	    $("#floorMap").html(
	        '<div class="text-center p-4">' +
	            '<div class="spinner-border text-primary" ' +
	                 'role="status">' +
	                '<span class="sr-only">' +
	                    'Loading...</span>' +
	            '</div>' +
	            '<div class="mt-2">' +
	                'Loading floor map...' +
	            '</div>' +
	        '</div>'
	    );
	};
	window.showMapMessage = function (message) {
	    if ($("#floorMap").length === 0) {
	        return;
	    }
	    $("#floorMap").html(
	        '<div class="text-center p-4 text-muted">' +
	            escapeMapHtml(message) +
	        '</div>'

	    );
	};
	window.escapeMapHtml = function (value) {

	    return String(value)

	        .replace(/&/g, "&amp;")

	        .replace(/</g, "&lt;")

	        .replace(/>/g, "&gt;")

	        .replace(/"/g, "&quot;")

	        .replace(/'/g, "&#039;");

	};