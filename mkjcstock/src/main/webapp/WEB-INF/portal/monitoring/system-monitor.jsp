<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="en">

<head> <meta charset="UTF-8"> <meta name="viewport" content="width=device-width, initial-scale=1">

<title>MKJC ERP | System Monitoring</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/all.min.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/tempusdominus-bootstrap-4.min.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/adminlte.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/fontawesome.min.css">
<link rel="icon" type="image/x-icon"
	href="<%=request.getContextPath()%>/assets/img/logo.png">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/responsive.bootstrap4.min.css">

<style> 
body { background: #f4f6f9; 
} 
.content-wrapper { min-height: 100vh; 
} 
.monitor-card { border-radius: 8px; border: none; 
box-shadow: 0 2px 8px rgba(0,0,0,.07);
 margin-bottom: 20px; background: #fff; 
 }
  .monitor-card .inner { padding: 18px; 
  } 
  .monitor-card h3 { font-size: 27px; font-weight: 700; } 
  .monitor-card p { font-size: 14px; margin-bottom: 0; } 
  .monitor-icon { font-size: 45px; opacity: .3; } 
  .monitor-title { font-size: 19px; font-weight: 600; margin-bottom: 18px; } 
  .status-indicator { 
  display: inline-block; 
  width: 9px; height: 9px; 
  border-radius: 50%; 
  background: #28a745; 
  margin-right: 5px; 
  } 
  .monitor-table td 
  { 
  padding: 12px !important; 
  }
   .progress { height: 12px; margin-top: 10px; } 
   .refresh-info { font-size: 12px; color: #777; } 
   .bg-monitor-blue { background: #2878d0; color: #fff; } 
   .bg-monitor-green { background: #28a745; color: #fff; } 
   .bg-monitor-orange { background: #f39c12; color: #fff; } 
   .bg-monitor-red { background: #dc3545; color: #fff; } 
   </style>

</head>

<body class="hold-transition sidebar-mini">

<div class="wrapper">

<!-- Main Content -->

<div class="content-wrapper">

    <section class="content-header">

        <div class="container-fluid">

            <h1>
                <i class="fas fa-server"></i>
                System Monitoring
            </h1>

            <p class="text-muted">
                MKJC ERP Infrastructure and Application Health
            </p>

        </div>

    </section>


    <section class="content">

        <div class="container-fluid">

            <!-- STATUS -->

            <div class="row">

                <div class="col-md-8">

                    <h4>
                        <span class="status-indicator"
                            id="serverStatusIndicator"></span>

                        <span id="serverStatus">Checking Server...</span>
                    </h4>

                </div>

                <div class="col-md-4 text-right">

                    <span class="refresh-info">
                        Last Updated:
                        <span id="lastUpdated">--</span>
                    </span>

                    <button class="btn btn-primary btn-sm"
                        id="refreshMonitoring">

                        <i class="fas fa-sync-alt"></i>
                        Refresh

                    </button>

                </div>

            </div>

            <br>

            <!-- SUMMARY CARDS -->

            <div class="row">

                <div class="col-lg-3 col-md-6">

                    <div class="monitor-card bg-monitor-blue">

                        <div class="inner">

                            <h3 id="heapUsed">--</h3>

                            <p>JVM Heap Used</p>

                            <i class="fas fa-memory monitor-icon"></i>

                        </div>

                    </div>

                </div>


                <div class="col-lg-3 col-md-6">

                    <div class="monitor-card bg-monitor-green">

                        <div class="inner">

                            <h3 id="cpuUsage">--</h3>

                            <p>CPU Usage</p>

                            <i class="fas fa-microchip monitor-icon"></i>

                        </div>

                    </div>

                </div>


                <div class="col-lg-3 col-md-6">

                    <div class="monitor-card bg-monitor-orange">

                        <div class="inner">

                            <h3 id="threadCount">--</h3>

                            <p>Active JVM Threads</p>

                            <i class="fas fa-project-diagram monitor-icon"></i>

                        </div>

                    </div>

                </div>


                <div class="col-lg-3 col-md-6">

                    <div class="monitor-card bg-monitor-red">

                        <div class="inner">

                            <h3 id="dbConnections">--</h3>

                            <p>Active DB Connections</p>

                            <i class="fas fa-database monitor-icon"></i>

                        </div>

                    </div>

                </div>

            </div>


            <!-- JVM MEMORY -->

            <div class="row">

                <div class="col-md-6">

                    <div class="monitor-card">

                        <div class="inner">

                            <h4 class="monitor-title">
                                <i class="fas fa-memory"></i>
                                JVM Memory
                            </h4>

                            <table class="table monitor-table">

                                <tr>
                                    <td>Heap Used</td>
                                    <td id="memoryUsed">--</td>
                                </tr>

                                <tr>
                                    <td>Heap Committed</td>
                                    <td id="memoryCommitted">--</td>
                                </tr>

                                <tr>
                                    <td>Heap Maximum</td>
                                    <td id="memoryMax">--</td>
                                </tr>

                                <tr>
                                    <td>Memory Usage</td>
                                    <td id="memoryPercent">--</td>
                                </tr>

                            </table>

                            <div class="progress">

                                <div id="memoryProgress"
                                    class="progress-bar progress-bar-info"
                                    style="width:0%">
                                </div>

                            </div>

                        </div>

                    </div>

                </div>


                <!-- THREADS -->

                <div class="col-md-6">

                    <div class="monitor-card">

                        <div class="inner">

                            <h4 class="monitor-title">
                                <i class="fas fa-code-branch"></i>
                                JVM Thread Statistics
                            </h4>

                            <table class="table monitor-table">

                                <tr>
                                    <td>Active Threads</td>
                                    <td id="activeThreads">--</td>
                                </tr>

                                <tr>
                                    <td>Peak Threads</td>
                                    <td id="peakThreads">--</td>
                                </tr>

                                <tr>
                                    <td>Daemon Threads</td>
                                    <td id="daemonThreads">--</td>
                                </tr>

                                <tr>
                                    <td>Total Started Threads</td>
                                    <td id="totalThreads">--</td>
                                </tr>

                            </table>

                        </div>

                    </div>

                </div>

            </div>


            <!-- GARBAGE COLLECTION AND DATABASE -->

            <div class="row">

                <div class="col-md-6">

                    <div class="monitor-card">

                        <div class="inner">

                            <h4 class="monitor-title">
                                <i class="fas fa-recycle"></i>
                                Garbage Collection
                            </h4>

                            <table class="table monitor-table">

                                <tr>
                                    <td>GC Count</td>
                                    <td id="gcCount">--</td>
                                </tr>

                                <tr>
                                    <td>GC Time</td>
                                    <td id="gcTime">--</td>
                                </tr>

                            </table>

                        </div>

                    </div>

                </div>


                <div class="col-md-6">

                    <div class="monitor-card">

                        <div class="inner">

                            <h4 class="monitor-title">
                                <i class="fas fa-database"></i>
                                HikariCP Connection Pool
                            </h4>

                            <table class="table monitor-table">

                                <tr>
                                    <td>Active Connections</td>
                                    <td id="hikariActive">--</td>
                                </tr>

                                <tr>
                                    <td>Idle Connections</td>
                                    <td id="hikariIdle">--</td>
                                </tr>

                                <tr>
                                    <td>Total Connections</td>
                                    <td id="hikariTotal">--</td>
                                </tr>

                                <tr>
                                    <td>Waiting Threads</td>
                                    <td id="hikariWaiting">--</td>
                                </tr>

                            </table>

                        </div>

                    </div>

                </div>

            </div>


<div class="row">

    <div class="col-md-3">

        <div class="monitor-card">

            <div class="inner">

                <h4>Active Sessions</h4>

                <h3 id="activeSessions">--</h3>

            </div>

        </div>

    </div>


    <div class="col-md-3">

        <div class="monitor-card">

            <div class="inner">

                <h4>Busy Tomcat Threads</h4>

                <h3 id="busyThreads">--</h3>

            </div>

        </div>

    </div>


    <div class="col-md-3">

        <div class="monitor-card">

            <div class="inner">

                <h4>Total Requests</h4>

                <h3 id="requestCount">--</h3>

            </div>

        </div>

    </div>


    <div class="col-md-3">

        <div class="monitor-card">

            <div class="inner">

                <h4>Request Errors</h4>

                <h3 id="errorCount">--</h3>

            </div>

        </div>

    </div>

</div>

<div class="monitor-card">

    <div class="inner">

        <h4>Database Health</h4>

        <h3 id="databaseStatus">--</h3>

    </div>

</div>


            <!-- SERVER INFORMATION -->

            <div class="row">

                <div class="col-md-12">

                    <div class="monitor-card">

                        <div class="inner">

                            <h4 class="monitor-title">
                                <i class="fas fa-server"></i>
                                Server Information
                            </h4>

                            <table class="table table-bordered monitor-table">

                                <tr>
                                    <td width="30%">Java Version</td>
                                    <td id="javaVersion">--</td>
                                </tr>

                                <tr>
                                    <td>Operating System</td>
                                    <td id="operatingSystem">--</td>
                                </tr>

                                <tr>
                                    <td>Available Processors</td>
                                    <td id="processors">--</td>
                                </tr>

                                <tr>
                                    <td>JVM Uptime</td>
                                    <td id="uptime">--</td>
                                </tr>

                            </table>

                        </div>

                    </div>

                </div>

            </div>

        </div>

    </section>

</div>


</div>

<!-- jQuery -->

<script src="<%=request.getContextPath()%>/assets/js/jquery/jquery.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery/jquery.min.js"></script>
	<!-- jQuery UI 1.11.4 -->
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-ui/jquery-ui.min.js"></script>
	<!-- Resolve conflict in jQuery UI tooltip with Bootstrap tooltip -->
	<script>
		$.widget.bridge('uibutton', $.ui.button)
	</script>
	<script
		src="<%=request.getContextPath()%>/assets/js/bootstrap.bundle.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
	<!-- Tempusdominus Bootstrap 4 -->
	<script src="<%=request.getContextPath()%>/assets/js/moment.min.js"></script>
	<!-- <script src="https://www.gstatic.com/charts/loader.js"></script> -->
	<script
		src="<%=request.getContextPath()%>/assets/js/tempusdominus-bootstrap-4.min.js"></script>

	<!-- AdminLTE App -->
	<script src="<%=request.getContextPath()%>/assets/js/adminlte.js"></script>
	<!-- AdminLTE for demo purposes -->

	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/form-validation.js"
		type="text/javascript"></script>
	
	<script>var contextPath="<%=request.getContextPath()%>
		";
	</script>
	


<script> 
$(document).ready(function() 
		{ 
	const contextPath = '${pageContext.request.contextPath}'; 
	const monitorUrl = contextPath + '/SystemMonitorServletDetails'; 
	function setText(id, value, suffix = '') 
	{ 
		$('#' + id).text( value !== undefined && value !== null ? value + suffix : 'N/A' ); 
		} function formatDuration(ms) 
		{ 
			if (ms == null) return 'N/A'; 
			let seconds = Math.floor(ms / 1000); 
			let hours = Math.floor(seconds / 3600); 
			let minutes = Math.floor((seconds % 3600) / 60); 
			seconds = seconds % 60; 
			return hours + 'h ' + minutes + 'm ' + seconds + 's'; } 
		function updateDashboard(data) { if (!data || data.status !== 'success') 
		{ 
			throw new Error('Invalid monitoring response'); 
			} 
		// ===================================== // MEMORY // ===================================== 
			const memory = data.memory; 
		setText('heapUsed', memory.usedHeap, ' MB'); 
			setText('memoryUsed', memory.usedHeap, ' MB'); 
			setText('memoryCommitted', memory.committedHeap, ' MB'); 
			setText('memoryMax', memory.maxHeap, ' MB');
			let heapPercentage = memory.maxHeap > 0 ? (memory.usedHeap / memory.maxHeap) * 100 : 0; 
			setText('memoryPercent', heapPercentage.toFixed(2), '%'); 
			$('#memoryProgress') .css('width', heapPercentage + '%'); 
			// ===================================== // CPU // ===================================== 
				setText('cpuUsage', data.system.cpuUsage, '%'); 
			// ===================================== // TOMCAT THREADS // ===================================== 
				const tomcat = data.tomcat; 
			setText('threadCount', tomcat.activeThreads); 
				setText('activeThreads', tomcat.activeThreads); 
				setText('peakThreads', tomcat.peakThreads); 
				setText('daemonThreads', 'N/A'); 
				setText('totalThreads', tomcat.totalThreads);
				// ===================================== // GARBAGE COLLECTION // ===================================== 
					const gc = data.garbageCollection; 
				setText('gcCount', gc.totalGCCount); 
				setText('gcTime', gc.totalGCTime, ' ms'); 
				// ===================================== // DATABASE CONNECTION POOL // ===================================== 
					const db = data.database; 
				setText('dbConnections', db.activeConnections); 
					setText('hikariActive', db.activeConnections); 
					setText('hikariIdle', db.idleConnections); 
					setText('hikariTotal', db.totalConnections); 
					setText('hikariWaiting', db.waitingThreads); 
					// ===================================== // SYSTEM INFORMATION // ===================================== 
						const system = data.system; 
					setText('javaVersion', 'Available from JVM'); 
					setText('operatingSystem', system.osName + ' ' + system.osVersion); 
					setText('processors', system.availableProcessors); 
					setText('uptime', formatDuration(memory.jvmUptime)); 
					// ===================================== // ADDITIONAL MONITORING INFORMATION // ===================================== 
						setText('activeSessions', data.activeSessions);
					setText('busyThreads', tomcat.busyThreads); 
					setText('requestCount', tomcat.requestCount); 
					setText('errorCount', tomcat.errorCount); 
					setText('databaseStatus', db.databaseStatus); 
					setText('usedRAM', system.usedRAM, ' MB'); 
					setText('freeRAM', system.freeRAM, ' MB'); 
					setText('totalRAM', system.totalRAM, ' MB'); 
					setText('usedDisk', system.usedDisk, ' GB'); 
					setText('freeDisk', system.freeDisk, ' GB'); 
					// ===================================== // SERVER STATUS // ===================================== 
						$('#serverStatus').text('Application Running'); 
					$('#serverStatusIndicator') .css('background', '#28a745'); 
					$('#lastUpdated').text(new Date().toLocaleString()); 
					} 
		// ===================================== // AJAX REQUEST // ===================================== 
			function loadMonitoring() 
			{ 
			$.ajax({ url: monitorUrl, 
				type: 'GET', 
				dataType: 'json', 
				cache: false, 
				success: function(response) 
				{ 
					try 
					{ 
						updateDashboard(response); 
						} 
					catch (error) 
					{ 
						console.error('Dashboard update error:', error); 
						$('#serverStatus').text('Invalid Monitoring Data'); 
						} 
					}, 
					error: function(xhr) 
					{ 
						$('#serverStatus').text('Monitoring Unavailable'); 
						$('#serverStatusIndicator') .css('background', '#dc3545'); 
						console.error( 'Monitoring AJAX Error:', xhr.status, xhr.responseText ); 
						} 
					}); 
			}
		$('#refreshMonitoring').click(function() 
				{ 
			loadMonitoring();
			}); 
		// Initial load loadMonitoring(); 
		// Refresh every 10 seconds 
		setInterval(loadMonitoring, 10000); });
</script>

</body> </html>