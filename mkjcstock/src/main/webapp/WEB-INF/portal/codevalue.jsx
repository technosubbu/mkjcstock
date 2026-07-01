<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Institution Building Map - Live Environment</title>
  <!-- Load D3.js v7 for robust map manipulation & zoom handling -->
  <script src="https://d3js.org/d3.v7.min.js"></script>
  <style>
    :root {
      --primary: #1a73e8;
      --success: #34a853;
      --warning: #fbbc05;
      --danger: #ea4335;
      --bg-dark: #202124;
      --text-main: #3c4043;
    }

    body {
      margin: 0;
      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
      background-color: #f8f9fa;
      color: var(--text-main);
      display: flex;
      height: 100vh;
      overflow: hidden;
    }

    /* Sidebar Information Panel UI */
    #sidebar {
      width: 320px;
      background: white;
      box-shadow: 2px 0 10px rgba(0,0,0,0.1);
      display: flex;
      flex-direction: column;
      z-index: 10;
    }

    .panel-header {
      padding: 20px;
      border-bottom: 1px solid #dadce0;
      background: #fafafa;
    }

    .panel-header h2 {
      margin: 0 0 5px 0;
      font-size: 1.2rem;
      color: var(--primary);
    }

    .panel-header p {
      margin: 0;
      font-size: 0.85rem;
      color: #70757a;
    }

    .room-details {
      padding: 20px;
      flex-grow: 1;
      overflow-y: auto;
    }

    .info-card {
      background: #f1f3f4;
      border-radius: 8px;
      padding: 15px;
      margin-bottom: 15px;
      border-left: 4px solid #dadce0;
    }

    .info-card.active {
      border-left-color: var(--primary);
      background: #e8f0fe;
    }

    .status-badge {
      display: inline-block;
      padding: 3px 8px;
      border-radius: 4px;
      font-size: 0.75rem;
      font-weight: bold;
      color: white;
      margin-top: 8px;
    }

    .status-available { background-color: var(--success); }
    .status-occupied { background-color: var(--danger); }

    /* Map Workspace Canvas and Interactions */
    #map-container {
      flex-grow: 1;
      position: relative;
      background: #eef2f5;
      cursor: grab;
    }

    #map-container:active {
      cursor: grabbing;
    }

    svg {
      width: 100%;
      height: 100%;
    }

    .grid-lines {
      stroke: #e0e0e0;
      stroke-width: 1px;
      stroke-dasharray: 4;
    }

    .corridor {
      fill: #ffffff;
      stroke: #d0d0d0;
      stroke-width: 2px;
    }

    /* Core Room Geometries with Transition Classes */
    .room {
      fill: #e8eaed;
      stroke: #bdc1c6;
      stroke-width: 2px;
      transition: all 0.2s ease-in-out;
    }

    .room:hover {
      fill: #d2e3fc !important;
      stroke: var(--primary);
      stroke-width: 3px;
      cursor: pointer;
    }

    .room.selected {
      fill: #aecbfa !important;
      stroke: var(--primary);
      stroke-width: 3px;
    }

    .room-label {
      font-size: 12px;
      font-weight: 600;
      fill: #5f6368;
      pointer-events: none;
      text-anchor: middle;
      dominant-baseline: middle;
    }

    /* UI Layout Floating Navigation Controls Overlay */
    .controls {
      position: absolute;
      bottom: 20px;
      right: 20px;
      display: flex;
      flex-direction: column;
      gap: 5px;
    }

    .btn-ctrl {
      width: 40px;
      height: 40px;
      background: white;
      border: 1px solid #dadce0;
      border-radius: 8px;
      font-size: 18px;
      font-weight: bold;
      cursor: pointer;
      box-shadow: 0 2px 5px rgba(0,0,0,0.1);
      display: flex;
      align-items: center;
      justify-content: center;
    }

    .btn-ctrl:hover {
      background: #f1f3f4;
    }
  </style>
</head>
<body>

  <!-- Navigation Panel Sidebar Layout -->
  <div id="sidebar">
    <div class="panel-header">
      <h2>Campus Map Viewer</h2>
      <p>Science & Technology Hub — Floor 1</p>
    </div>
    <div class="room-details" id="details-box">
      <div class="info-card">
        <h3>No Room Selected</h3>
        <p>Click on any structural room layout zone to read building data, schedules, and dynamic availability.</p>
      </div>
    </div>
  </div>

  <!-- Interactive Map Canvas -->
  <div id="map-container">
    <svg id="building-svg">
      <!-- Background structural grid layer -->
      <g class="grid-layer"></g>
      
      <!-- Zoomable main structural map viewport -->
      <g id="map-viewport">
        <!-- Main Hallway Corridor Structuring -->
        <rect class="corridor" x="50" y="200" width="700" height="80" />
        
        <!-- Interactive Layout Vector Rooms with HTML5 Data Bindings -->
        <rect id="rm-101" class="room" x="50" y="50" width="150" height="150" data-name="Lecture Hall 101" data-type="Auditorium" data-status="available" data-cap="120" data-event="Next: Chemistry Intro (02:00 PM)"/>
        <rect id="rm-102" class="room" x="200" y="50" width="120" height="150" data-name="Physics Lab B" data-type="Laboratory" data-status="occupied" data-cap="35" data-event="Current: Quantum Mech Lab"/>
        <rect id="rm-103" class="room" x="320" y="50" width="120" height="150" data-name="Computer Center" data-type="IT Facility" data-status="available" data-cap="60" data-event="Open Lab Session"/>
        
        <!-- Custom Complex Polygon Layout Structure (e.g. L-Shaped Admin Office) -->
        <polygon id="rm-104" class="room" points="500,50 750,50 750,200 630,200 630,130 500,130" data-name="Administration Complex" data-type="Office" data-status="occupied" data-cap="20" data-event="Staff Meeting in progress"/>
        
        <!-- South Side Structural Layout Zones -->
        <rect id="rm-105" class="room" x="50" y="280" width="200" height="140" data-name="Engineering Hall" data-type="Auditorium" data-status="available" data-cap="85" data-event="Next: Robotics Seminar"/>
        <rect id="rm-106" class="room" x="250" y="280" width="150" height="140" data-name="Faculty Lounge" data-type="Rest Area" data-status="available" data-cap="25" data-event="Free Access"/>
        <rect id="rm-107" class="room" x="400" y="280" width="350" height="140" data-name="Main Campus Library" data-type="Study Space" data-status="available" data-cap="200" data-event="Quiet Study Hours"/>

        <!-- Text Typography Labels (pointer-events disabled to protect geometry interactions) -->
        <text class="room-label" x="125" y="125">Room 101</text>
        <text class="room-label" x="260" y="125">Physics Lab</text>
        <text class="room-label" x="380" y="125">Comp Sci</text>
        <text class="room-label" x="650" y="90">Admin</text>
        <text class="room-label" x="400" y="240">MAIN CORRIDOR WALKWAY</text>
        <text class="room-label" x="150" y="350">Eng. Hall</text>
        <text class="room-label" x="325" y="350">Staff Room</text>
        <text class="room-label" x="575" y="350">Central Library Room</text>
      </g>
    </svg>

    <!-- Navigation Control Overlay Map Elements -->
    <div class="controls">
      <button class="btn-ctrl" id="zoom-in">+</button>
      <button class="btn-ctrl" id="zoom-out">−</button>
      <button class="btn-ctrl" id="zoom-reset">⟲</button>
    </div>
  </div>

  <script>
    // Initialize D3 Selection Handles
    const svg = d3.select("#building-svg");
    const viewport = d3.select("#map-viewport");

    // Dynamic background grid alignment setup
    const gridLayer = svg.select(".grid-layer");
    for(let i=0; i<2000; i+=40) {
      gridLayer.append("line").attr("class", "grid-lines").attr("x1", i).attr("y1", 0).attr("x2", i).attr("y2", 2000);
      gridLayer.append("line").attr("class", "grid-lines").attr("x1", 0).attr("y1", i).attr("x2", 2000).attr("y2", i);
    }

    // Configure Advanced D3 Zoom Behavior (Enables Pinch-to-zoom, Mousewheel, and Click-and-Drag)
    const zoomBehavior = d3.zoom()
      .scaleExtent([0.5, 5]) // Min zoom 50%, Max zoom 500%
      .on("zoom", (event) => {
        viewport.attr("transform", event.transform);
        gridLayer.attr("transform", event.transform);
      });

    svg.call(zoomBehavior);

    // Event Handlers for UI Navigation Control buttons
    d3.select("#zoom-in").on("click", () => svg.transition().duration(300).call(zoomBehavior.scaleBy, 1.3));
    d3.select("#zoom-out").on("click", () => svg.transition().duration(300).call(zoomBehavior.scaleBy, 0.7));
    d3.select("#zoom-reset").on("click", () => svg.transition().duration(400).call(zoomBehavior.transform, d3.zoomIdentity));

    // Dynamic State Selection Engine
    d3.selectAll(".room").on("click", function(event) {
      // Toggle selection class safely
      d3.selectAll(".room").classed("selected", false);
      const activeRoom = d3.select(this);
      activeRoom.classed("selected", true);

      // Extract raw data attributes directly from vector node configurations
      const name = activeRoom.attr("data-name");
      const type = activeRoom.attr("data-type");
      const status = activeRoom.attr("data-status");
      const capacity = activeRoom.attr("data-cap");
      const currentEvent = activeRoom.attr("data-event");

      // Inject dynamically compiled layout fields natively into the sidebar panel template
      const badgeClass = status === 'available' ? 'status-available' : 'status-occupied';
      const statusText = status.toUpperCase();

      const detailsHtml = `
        <div class="info-card active">
          <h3 style="margin-top:0; color: var(--primary);">${name}</h3>
          <p><strong>Zone Type:</strong> ${type}</p>
          <p><strong>Max Capacity:</strong> ${capacity} seats</p>
          <span class="status-badge ${badgeClass}">${statusText}</span>
        </div>
        <div class="info-card" style="border-left-color: var(--warning);">
          <h4>Schedule / Live Feed</h4>
          <p style="font-style: italic; margin-bottom:0;">${currentEvent}</p>
        </div>
      `;
      
      document.getElementById("details-box").innerHTML = detailsHtml;
    });
  </script>
</body>
</html>
