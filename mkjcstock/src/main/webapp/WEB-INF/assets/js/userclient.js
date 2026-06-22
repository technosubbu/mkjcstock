

function showAlert(msg) {
	$('#alertBox').text(msg).fadeIn();
	setTimeout(() => { $('#alertBox').fadeOut(); }, 4000);
}
//alert box ends
$(document).ready(function() {
	var alertBox = $('#alertContainer .alert');
	if (alertBox.length) {
		$('html, body').animate({
			scrollTop: alertBox.first().offset().top - 100
		}, 500);
	}
});
//STATUS COLOUR CODE 
$(document).ready(function() {
	applyStatusColor();
});

$('form.submit-once').submit(function(e) {
	if ($(this).hasClass('form-submitted')) {
		e.preventDefault();
		return;
	}
	$(this).addClass('form-submitted');
});


//number only allowed
function isNumberKey(evt) {
	var charCode = (evt.which) ? evt.which : event.keyCode;
	if ((charCode < 48 || charCode > 57))
		return false;

	return true;
}

//end



$("#scrolltobtn").click(function() {
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
});

$("#topofthetable").click(function() {
	// $("html,body,table,tbody").animate({ scrollTop: 0 }, "slow");
	$('tbody#tobodyid').animate({ scrollTop: 0 }, "slow");
	return false;
});

// number only allowed delete and space bar
function alphaOnly(event) {
	var key = event.keyCode;
	return ((key >= 65 && key <= 90) || key == 8);
};



var res = {
	loader: $('<div />', { class: 'loadingimage' }),
	container: $('.loadingimage')
}


/* $(document).ready(function(){ */
setInterval('updateClock()', 1000);
/*
 * });
 */



function updateClock() {
	var currentTime = new Date();
	var currentHours = currentTime.getHours();
	var currentMinutes = currentTime.getMinutes();
	var currentSeconds = currentTime.getSeconds();

	// Pad the minutes and seconds with leading zeros, if required
	currentMinutes = (currentMinutes < 10 ? "0" : "") + currentMinutes;
	currentSeconds = (currentSeconds < 10 ? "0" : "") + currentSeconds;

	// Choose either "AM" or "PM" as appropriate
	var timeOfDay = (currentHours < 12) ? "AM" : "PM";

	// Convert the hours component to 12-hour format if needed
	currentHours = (currentHours > 12) ? currentHours - 12 : currentHours;

	// Convert an hours component of "0" to "12"
	currentHours = (currentHours == 0) ? 12 : currentHours;

	// Compose the string for display
	var currentTimeString = currentHours + ":" + currentMinutes + ":" + currentSeconds + " " + timeOfDay;


	$("#clock").html(currentTimeString);
}


function blinkme(selector) {
	$(selector).fadeOut('slow', function() {
		$(this).fadeIn('slow', function() {
			blinkme(this);

		})

	})
}
blinkme('.blinkme');

/* common search button */
$(document).ready(function() {
	$("#inputvalue").on("keyup", function() {
		var value = $(this).val().toLowerCase();
		$("#tbodyid tr").filter(function() {
			$(this).toggle($(this).text().toLowerCase().indexOf(value) > -1)
		});
	});
});



// Check all Checkboxes
$("#checkall").click(function() {
	$('input:checkbox').not(this).prop('checked', this.checked);
});

// department status colour change
$("td span:contains('inactive')").each(function() {
	$(this).html($(this).html().replace("inactive", "<span class='badge bg-danger badge-pill'>not in use</span>"));
});



$("td span:contains('active')").each(function() {
	$(this).html($(this).html().replace("active", "<span class='badge bg-success badge-pill'>active</span>"));
});

$("td span:contains('present')").each(function() {
	$(this).html($(this).html().replace("present", "<span class='badge bg-success badge-pill'>present</span>"));
});





$("td span:contains('absent')").each(function() {
	$(this).html($(this).html().replace("absent", "<span class='badge bg-danger badge-pill'>absent</span>"));
});



$("td span:contains('current')").each(function() {
	$(this).html($(this).html().replace("current", "<span class='badge badge-success badge-pill'>current</span>"));
});

$("td span:contains('hold')").each(function() {
	$(this).html($(this).html().replace("hold", "<span class='badge badge-danger badge-pill'>hold</span>"));
});

$("td span:contains('released')").each(function() {
	$(this).html($(this).html().replace("released", "<span class='badge badge-warning badge-pill'>released</span>"));
});

$("td span:contains('previous')").each(function() {
	$(this).html($(this).html().replace("previous", "<span class='badge badge-info badge-pill'>previous</span>"));
});

$("td span:contains('applied')").each(function() {
	$(this).html($(this).html().replace("applied", "<span class='badge badge-info badge-pill'>applied</span>"));
});

$("td span:contains('rejected')").each(function() {
	$(this).html($(this).html().replace("rejected", "<span class='badge badge-danger badge-pill'>rejected</span>"));
});

$("td span:contains('approved')").each(function() {
	$(this).html($(this).html().replace("approved", "<span class='badge badge-success badge-pill'>approved</span>"));
});

$("td span:contains('break')").each(function() {
	$(this).html($(this).html().replace("break", "<span class='badge badge-info badge-pill'>break</span>"));
});


$("td span:contains('COMPLETE')").each(function() {
	$(this).html($(this).html().replace("COMPLETE", "<span class='badge badge-success badge-pill'>COMPLETE</span>"));
});
$(function() {
	$("span:contains('**')").css('color', 'red');
});
$("td span:contains('UNPAID')").each(function() {
	$(this).html($(this).html().replace("UNPAID", "<span class='badge badge-danger badge-pill'>UNPAID</span>"));
});

$("td span:contains('PENDING')").each(function() {
	$(this).html($(this).html().replace("PENDING", "<span class='badge badge-warning badge-pill'>PENDING</span>"));
});

// for alert box for departments page
$(document).ready(function() {
	$("#success-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});


$(document).ready(function() {
	$("#warning-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});


$(document).ready(function() {
	$("#info-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});



$(document).ready(function() {
	$("#danger-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});
var appCtx = "<%= request.getContextPath() %>";
// department page



$(document).ready(function() {
	var table = $('#dataTable').DataTable();

});
$('#dataTable').DataTable({
	paging: false,
	/*
	  * ordering: true, info: true,
	  */

})
$('#stunamevalues').DataTable({
	paging: false,
	ordering: true,
	info: true,

})
$('#secsparevalues').DataTable({
	paging: false,
	ordering: true,
	info: true,

})

$(document).ready(function() {
	var loaderTemplate = $('#global-loader').outerHTML || $('#global-loader')[0].outerHTML;
	$(document).ajaxStart(function() {
		if ($('#global-loader').length === 0) {
			$('.content-wrapper').append(loaderTemplate);
		}
		$('#global-loader').css('display', 'flex');
	});
	$(document).ajaxStop(function() {
		$('#global-loader').hide();
	});

});

function loadStockData() {
	$.ajax({
		url: 'portal/HomeFile',
		type: 'GET',
		success: function(data) {
			// This replaces the content viewport layout cleanly
			$(".content-wrapper").html(data);

			// Re-append the script template right back into the wrapper structure 
			// so subsequent AJAX selections can show the spinner smoothly
			var loaderTemplate = '<div id="global-loader" class="loader-overlay"><div class="spinner-box"><div class="loading-spinner"></div><p class="loading-text">Loading Content...</p></div></div>';
			$(".content-wrapper").append(loaderTemplate);
		},
		error: function(xhr) {
			console.error("View update failure intercepted.");
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#academicyear").on("click", "#academicyear", function(e) {
		e.preventDefault();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "academicyear" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading academicyear:", status, error, xhr.responseText);
				alert("Error loading Academic Year content.");
			}
		});
	});
});

function addpendingcommonfee() {

	let selectedText = $('#settypestunamedetails').find("option:selected").text();
	let acadid = $('#acadid').val();
	var studid = $('#settypestunamedetails').val();
	var claid = $('#tclassDropdown option:selected').data('claid');
	let setclaid = $('#tclassDropdown').val();
	let datevalue = $('#datevalue').val();
	let adfid = $('#adfid').val();
	let comfeeid = $('#adfid option:selected').data('comfeeid');
	let code = $('#adfid option:selected').data('code');
	let codetext = $('#adfid').find("option:selected").text();
	let receivedamt = $('#pcfreceivamt').val();
	let totfee = $('#totfee').val();
	if (parseFloat(receivedamt) === 0) {
		$('#pcfreceivamt').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#acadid', msg: 'Select proper ACADEMIC YEAR' },
		{ val: setclaid, id: '#tclassDropdown', msg: 'Select proper Class' },
		{ val: claid, id: '#tclassDropdown', msg: 'Select proper Class' },
		{ val: studid, id: '#settypestunamedetails', msg: 'Select proper Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: totfee, id: '#totfee', msg: 'Enter Total fee' },
		{ val: adfid, id: '#adfid', msg: 'Select the proper fee category' },
		{ val: comfeeid, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: code, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: codetext, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#pcfreceivamt', msg: 'Enter Received amount' },

		{ val: selectedText, id: '#settypestunamedetails', msg: 'Select proper Student' }
	];

	// loop and validate
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();

			// smooth scroll to invalid element
			$('html, body').animate({
				scrollTop: $el.offset().top - 100 // adjust offset for header
			}, 400);
			/*$('html, body').animate({
					scrollTop: $('#acadid').offset().top
				}, 800);*/
			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#acadid, #tclassDropdown, #settypestunamedetails,#datevalue, #adfid, #pcfreceivamt').removeClass('green-border');

	$.ajax({
		url: "AddPendingComFees?studid=" + studid + "&acadid=" + acadid + "&claid=" + claid + "&adfid=" + adfid + "&comfeeid=" + comfeeid + "&setclaid=" + setclaid + "&code=" + code + "&codetext=" + codetext + "&receivedamt=" + receivedamt + "&selectedText=" + selectedText + "&datevalue=" + datevalue + "&totfee=" + totfee,

		type: "post",
		processData: false,
		contentType: false,
		beforeSend: function() {
			$('#loader').show();
		},
		success: function(data) {
			applyStatusColor();
			$('#loader').hide();
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}





function initializeStatusFieldBehavior() {
	console.log("statusField count:", $('#statusField').length);
	console.log("selectStatusDropdown count:", $('#selectStatusDropdown').length);

	var $statusDisplay = $('#statusField');
	var $statusDropdown = $('#selectStatusDropdown');
	var $originalStatusValue = $('#originalStatusValue');

	// IMPORTANT: Check if the elements exist before trying to bind events
	if ($statusDisplay.length === 0 || $statusDropdown.length === 0) {
		console.warn("initializeStatusFieldBehavior: Required elements (#statusField or #selectStatusDropdown) not found. Skipping binding.");
		return; // Exit if elements are missing
	}

	// Console log to confirm this function is called and finds the element
	console.log("initializeStatusFieldBehavior: Binding events for #statusField.");

	// Store the initial status text. This will be the value from the input field
	// when this function is called.
	var currentDisplayStatusText = $statusDisplay.val();

	// --- Click to Edit ---
	// Use .off().on() to ensure handlers are not duplicated if called multiple times
	$statusDisplay.off('click').on('click', function() {
		console.log("statusField clicked! Attempting to switch to dropdown.");
		$(this).hide();
		$statusDropdown.show();
		$statusDropdown.val(currentDisplayStatusText); // Set dropdown to current display value
		$statusDropdown.focus();
	});

	// --- Lose Focus (Blur) Event on Dropdown ---
	$statusDropdown.off('blur').on('blur', function() {
		console.log("Dropdown lost focus. Selected:", $(this).val());
		var selectedValue = $(this).val();
		if (selectedValue === "" || selectedValue === currentDisplayStatusText) {
			console.log("Blur: Reverting to original display.");
			$statusDropdown.hide();
			$statusDisplay.show();
		}
	});

	// --- Change Event on Dropdown (User Made a Selection) ---
	$statusDropdown.off('change').on('change', function() {
		console.log("Dropdown value changed!");
		var newSelectedValue = $(this).val();
		if (newSelectedValue !== "") {
			$statusDisplay.val(newSelectedValue);
			currentDisplayStatusText = newSelectedValue;
			console.log("New status selected:", newSelectedValue);
		} else {
			// If they selected "Select Any One" after having a value, revert to original
			$statusDisplay.val($originalStatusValue.val());
			currentDisplayStatusText = $originalStatusValue.val();
			console.log("Selected 'Select Any One', reverting to original:", currentDisplayStatusText);
		}
		$statusDropdown.hide();
		$statusDisplay.show();
	});

	// Optional: Reset on ESC key for convenience.
	// Attach this to document, and use a namespace for 'off' to avoid removing other keydown handlers
	$(document).off('keydown.statusField').on('keydown.statusField', function(e) {
		if (e.key === "Escape" && $statusDropdown.is(':visible')) {
			console.log("Escape key pressed. Reverting status.");
			$statusDropdown.val(currentDisplayStatusText); // Revert dropdown value
			$statusDropdown.hide();
			$statusDisplay.show();
			e.preventDefault(); // Prevent default browser action for Esc
		}
	});
}



function downacayearreport() {
	$.ajax({
		url: "GenerateAcademicReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}

			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Academic_Year_Report.pdf";

			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

$(document).ready(function() {
	$('#downloadacademicyearExcel').click(function() {
		window.location.href = contextPath + '/AcademicYearExcel';
	});
});

$(document).ready(function() {
	$(document).off("click", "#block").on("click", "#block", function(e) {
		e.preventDefault();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "block" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading site settings:", status, error, xhr.responseText);
				alert("Error loading Site Settings content.");
			}
		});
	});
});

function blockpage() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "blocksettings",

		},
		success: function(result) {

			$(".content-wrapper").html(result);

		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}


function createblock() {
	let blockname = $('#blockname').val();
	let alias = $('#alias').val();
	let description = $('#description').val();
	if (blockname === 'null' || blockname === '' || blockname === null || blockname === 0) {
		$('#blockname').addClass('green-border');
		alert("Enter proper block name");
	}

	else if (alias === 'null' || alias === '' || alias === null || alias === 0) {
		$('#alias').addClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Enter alias");
	}

	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#alias').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	$.ajax({
		url: "AddBlockSettings",
		type: "post",
		data: {
			blockname: blockname,
			alias: alias,
			description: description
		},
		success: function(data) {

			$('.content-wrapper').html(data);
		},
		error: function(error) {
			console.log('error shown');
		}
	})

}
function floorpage() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "floorsettings",

		},
		success: function(data) {

			$('.content-wrapper').html(data);

		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}


function initializeVillageFieldBehavior(initialVillageId) {
	var $villageDisplay = $('#uvillageDisplay');
	var $villageDropdown = $('#selectVillageDropdown');
	var $villageIdHidden = $('#villageIdHidden');
	var $originalVillageName = $('#originalVillageName');
	var $loadingIndicator = $('#villageLoadingIndicator');

	if ($villageDisplay.length === 0 || $villageDropdown.length === 0 || $villageIdHidden.length === 0) {
		//console.warn("initializeVillageFieldBehavior: Required elements not found. Skipping binding.");
		return;
	}

	//console.log("initializeVillageFieldBehavior: Binding events for #uvillageDisplay.");

	// Make sure hidden ID is initialized correctly
	if (!$villageIdHidden.val()) {
		$villageIdHidden.val(initialVillageId);
	}

	// --- Click to Edit ---
	$villageDisplay.off('click').on('click', function() {
		console.log("uvillageDisplay clicked → switching to dropdown");

		$(this).hide();
		$villageDropdown.hide();
		$loadingIndicator.show();

		if ($villageDropdown.find('option').length > 1) {
			// console.log("Villages already loaded, showing dropdown directly.");
			$loadingIndicator.hide();
			$villageDropdown.val($villageIdHidden.val());
			$villageDropdown.show().focus();
			return;
		}

		// AJAX fetch
		$.ajax({
			url: 'GetBlock',
			method: 'GET',
			dataType: 'json',
			success: function(data) {
				console.log("Blocks fetched:", data);
				$loadingIndicator.hide();

				$villageDropdown.empty().append($('<option>', {
					value: '',
					text: 'Select Any One'
				}));

				$.each(data, function(i, village) {
					$villageDropdown.append($('<option>', {
						value: village.bloid,
						text: village.blockname
					}));
				});

				$villageDropdown.val($villageIdHidden.val());
				$villageDropdown.show().focus();
			},
			error: function(xhr, status, error) {
				console.error("AJAX error:", status, error, xhr.responseText);
				$loadingIndicator.hide();
				alert("Failed to load list. Please try again later.");
				$villageDisplay.show();
			}
		});
	});

	// --- Blur Event ---
	$villageDropdown.off('blur').on('blur', function() {
		//console.log("Village dropdown lost focus. Keeping current ID:", $villageIdHidden.val());

		const hiddenId = $villageIdHidden.val();
		const hiddenName = $originalVillageName.val();

		// Just restore the visible display
		$(this).val(hiddenId);
		$villageDisplay.val(hiddenName);

		$villageDropdown.hide();
		$villageDisplay.show();
	});

	// --- Change Event ---
	$villageDropdown.off('change').on('change', function() {
		console.log("dropdown value changed!");

		var newSelectedId = $(this).val();
		var newSelectedName = $(this).find('option:selected').text();

		if (newSelectedId !== "") {
			$villageDisplay.val(newSelectedName);
			$villageIdHidden.val(newSelectedId);

			// Keep original name updated → ensures blur/ESC revert to latest valid selection
			$originalVillageName.val(newSelectedName);

			console.log("New  selected: ID=" + newSelectedId + ", Name=" + newSelectedName);
		} else {
			// If "Select Any One" chosen, restore last valid
			$villageDisplay.val($originalVillageName.val());
			$villageDropdown.val($villageIdHidden.val());
			console.log("Selected 'Select Any One' → reverting to last valid.");
		}

		$villageDropdown.hide();
		$villageDisplay.show();
	});

	// --- ESC Reset ---
	$(document).off('keydown.villageField').on('keydown.villageField', function(e) {
		if (e.key === "Escape" && $villageDropdown.is(':visible')) {
			console.log("Escape pressed → reverting to last valid selection.");

			$villageDropdown.val($villageIdHidden.val());
			$villageDisplay.val($originalVillageName.val());

			$villageDropdown.hide();
			$villageDisplay.show();
			e.preventDefault();
		}
	});
}

function roompurpose() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "roompurposesettings",
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function roomsettings() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "roomsettings",
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}


$(function() {

	// When Academic Year is changed
	$(document).on('change', '.getfloorbafloor', function() {
		let statusvalue = "active";

		const blockid = $('#blockname').val();

		// Reset dependent dropdown
		$('#floorname')
			.empty()
			.append('<option value="">Loading...</option>');

		$('#roompurpose')
			.empty()
			.append('<option value="">Loading...</option>');

		$('#roomnumber').val('');
		$('#cabinnumber').val('');


		if (!blockid) return;

		// AJAX → fetch dependent data
		$.ajax({
			url: 'GetFloorBlockBasedAjax',
			type: 'GET',
			dataType: 'json',
			data: {
				blockid: blockid,
				statusvalue: statusvalue
			},
			success: function(data) {

				const $class = $('#floorname');
				$class.empty()
					.append('<option value="">Select Floor</option>');

				$.each(data, function(_, cls) {
					$class.append(
						`<option value="${cls.floid}">
	                          
	                               ${cls.floorname}
	                            </option>`
					);
				});

			},
			error: function() {
				alert("Failed to load floors");
			}
		});
	});
});

function cabinsettings() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "cabinsettings",
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}



$(function() {

	// When Academic Year is changed
	$(document).on('change', '.getroompurposebafloor', function() {
		let statusvalue = "active";

		const blockid = $('#blockname').val();
		const floid = $('#floorname').val();
		// Reset dependent dropdown
		$('#roompurpose')
			.empty()
			.append('<option value="">Loading...</option>');
		$('#roomnumber').val('');
		$('#cabinnumber').val('');
		if (!blockid) return;
		if (!floid) return;

		// AJAX → fetch dependent data
		$.ajax({
			url: 'GetRoomBasedonPurpose',
			type: 'GET',
			dataType: 'json',
			data: {
				blockid: blockid,
				floid: floid,
				statusvalue: statusvalue
			},
			success: function(data) {

				const $class = $('#roompurpose');
				$class.empty()
					.append('<option value="">Select Purpose of room</option>');

				$.each(data, function(_, cls) {
					$class.append(
						`<option value="${cls.rpid}">
		                          
		                               ${cls.roompurpose}
		                            </option>`
					);
				});

			},
			error: function() {
				alert("Failed to load floors");
			}
		});
	});

});

$(function() {

	// When Academic Year is changed
	$(document).on('change', '.getroomnumberbarompur', function() {
		let statusvalue = "active";

		const blockid = $('#blockname').val();
		const floid = $('#floorname').val();
		const rpid = $('#roompurpose').val();
		// Reset dependent dropdown
		$('#roomnumber')
			.empty()
			.val('Loading please wait....!');
		$('#hiddenromid').val("");
		if (!blockid) return;
		if (!floid) return;
		if (!rpid) return;

		// AJAX → fetch dependent data
		$.ajax({
			url: 'GetRoomNumberBasedonPurpose',
			type: 'GET',
			dataType: 'json',
			data: {
				blockid: blockid,
				floid: floid,
				statusvalue: statusvalue,
				rpid: rpid
			},
			success: function(data) {
				const $room = $('#roomnumber');
				$room.empty();
				$('#hiddenromid').val("");

				$.each(data, function(_, cls) {
					// If single input
					$room.val(cls.roomnumber);
					$('#hiddenromid').val(cls.romid);
				});
			},
			error: function() {
				alert("Failed to load room numbers");
				$('#roomnumber').val('');
				$('#cabinnumber').val('');
			}
		});
	});
});

$(document).ready(function() {
	$('#downblockfileExcel').click(function() {
		window.location.href = contextPath + '/SiteSettingsExcel';
	});
});



$(document).ready(function() {
	$(document).off("click", "#department").on("click", "#department", function(e) {
		e.preventDefault();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "departmentsettings" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading Department settings:", status, error, xhr.responseText);
				alert("Error loading Department Settings content.");
			}
		});
	});
});

$('#depcode').on('keypress', function(e) {
	// Only allow capital letters (ASCII 65 to 90)
	if (e.which < 65 || e.which > 90) {
		e.preventDefault();
	}
});


$(document).ready(function() {
	$(document).off("click", "#userprofiles").on("click", "#userprofiles", function(e) {
		e.preventDefault();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "stockusersettings" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading user profiles:", status, error, xhr.responseText);
				alert("Error loading User profiles Settings content.");
			}
		});
	});
});

function stockuserimageadd() {
	$(document).ready(function() {

		var fd = new FormData();
		let filesize = ($("#userphotoattachmentfile")[0].files[0].size / 1024);
		if (filesize < 90) {
			fd.append('file', $('#userphotoattachmentfile')[0].files[0]);
		}
		else {
			alert("Image File maximum size must be 90 kb");
			$("#userphotoattachmentfile").val("");
			return false;
		}
	});
}

$(document).ready(function() {
	$('#username').on('input blur', function() {
		var inputVal = $(this).val();
		// Regex: 1st word -> exactly one space -> 2nd word (no leading/trailing spaces)
		//var regex = /^[^\s]+\s[^\s]+$/; // two words allowed
		var regex = /^[^\s]+$/;

		if (regex.test(inputVal)) {
			// Success: Apply Bootstrap valid state
			$(this).removeClass('is-invalid').addClass('is-valid');

		} else {
			// Failure: Apply Bootstrap invalid state (shows the error text)
			$(this).removeClass('is-valid').addClass('is-invalid');

		}
	});
});

function addstockuserdetails() {
	var fd = new FormData();
	fd.append('file', $('#userphotoattachmentfile')[0].files[0]);
	let staffname = $('#staffname').val();
	let staferrorvalue = 'ERROR';
	let emailid = $('#userEmail').val();

	//const emailInput = $(this).find('.email-validate').val().trim();
	const pattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
	// user name pattern check
	var usernamepattern = /^[^\s]+$/;

	if (!pattern.test(emailid)) {

		alert("Please enter a valid email before submitting");

		$('.email-validate')
			.removeClass('is-valid')
			.addClass('is-invalid');

		return false;
	}

	let usertype = $('#usertype').val();
	let username = $('#username').val();
	let password = $('#uppassword').val();
	let description = $('#description').val();
	let status = "created";

	if (!usernamepattern.test(username)) {
		alert("please enter a valid username that is single word");
		$('.username-validate')
			.removeClass('is-valid')
			.addClass('is-invalid');
		return false;
	}

	if ($('#userphotoattachmentfile').get(0).files.length === 0) {
		alert("Attach concern staff photo below 90 KB");
		$('#userphotoattachmentfile').addClass('green-border');
		return false;
	}

	else if (usertype === 'null' || usertype === '' || usertype === null || usertype === 0) {
		alert("Select Proper Staff type");
		$('#usertype').addClass('green-border');
		return false;
	}

	else if (staffname === 'null' || staffname === '' || staffname === null || staffname === 0 || staffname.startsWith(staferrorvalue)) {
		alert("Enter Proper Staff name");
		$('#staffname').addClass('green-border');
		return false;
	}

	else if (emailid === 'null' || emailid === '' || emailid === null || emailid === 0) {
		alert("Enter proper emailid");
		$('#userEmail').addClass('green-border');
		return false;
	}

	else if (username === 'null' || username === '' || username === null || username === 0) {
		alert("enter stock user name");
		$('#staffname').removeClass('green-border');
		$('#userEmail').removeClass('green-border');
		$('#username').addClass('green-border');
		return false;
	}

	else if (password === 'null' || password === '' || password === null || password === 0) {
		alert("Enter stock user password");
		$('#staffname').removeClass('green-border');
		$('#userEmail').removeClass('green-border');
		$('#username').removeClass('green-border');
		$('#uppassword').addClass('green-border');
		return false;
	}

	else if (description === 'null' || description === '' || description === null || description === 0) {
		alert("Enter Stock user name description");
		$('#description').addClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#userEmail').removeClass('green-border');
		$('#username').removeClass('green-border');
		$('#password').removeClass('green-border');
		return false;
	}

	else {
		$('#description').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#userEmail').removeClass('green-border');
		$('#username').removeClass('green-border');
		$('#password').removeClass('green-border');
		$('#usertype').removeClass('green-border');
		$.ajax({
			url: 'AddStockUserProfilesSettings?staffname=' + staffname + "&emailid=" + emailid + "&username=" + username + "&password=" + password + "&description=" + description + "&status=" + status + "&usertype=" + usertype,
			data: fd,
			type: "post",
			processData: false,
			contentType: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$(".content-wrapper").html(data);
				$(window).scrollTop(0);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});
	}
}

$(document).on('input', '.email-validate', function() {

	const pattern = /^[^\s@]+@[^\s@]+\.[a-zA-Z]{2,}$/;
	const emailValue = $(this).val().trim();

	if (pattern.test(emailValue)) {
		$(this).removeClass('is-invalid').addClass('is-valid');
	} else {
		$(this).removeClass('is-valid').addClass('is-invalid');
	}

});

function updatestockuserphoto(value) {

	var depid = value;
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestockuserphoto", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			//console.log("AJAX Response:", data);
			$("#updateusercontent").html(data);
			//initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#updatestaffphoto-modal').modal('show');
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

$(document).on("change", "#parentimageadd", function() {
	let file = this.files[0];

	if (file) {
		let fileSize = file.size / 1024;
		let fileType = file.type;

		if (fileSize > 90) {
			alert("Image File maximum size must be 90 KB");
			$("#parentimageadd").val("");
			$("#parentImagePreview").attr("src", "/assets/img/noimage.png");
			return;
		}

		if (!fileType.match("image.*")) {
			alert("Only image files are allowed!");
			$("#parentimageadd").val("");
			$("#parentImagePreview").attr("src", "/assets/img/noimage.png");
			return;
		}

		let reader = new FileReader();
		reader.onload = function(e) {
			$("#parentImagePreview").attr("src", e.target.result);
		};
		reader.readAsDataURL(file);
	}
});

$(document).on("click", "#removeParentImage", function() {
	$("#parentimageadd").val("");
	$("#parentImagePreview").attr("src", "/samridhi/assets/img/noimage.png");
});

function updateuserstaffphoto() {
	let guserid = $('#udepid').val();
	let username = $('#upusername').val();

	var fd = new FormData();

	let fileInput = $('#parentimageadd')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}

	// === Validations ===
	if (guserid === 'null' || guserid === '' || guserid === null || guserid === 0) {
		alert("Refresh and try again");
		return false;
	}

	else if (username === 'null' || username === '' || username === null || username === 0) {
		alert("Select proper student reset");
		$('#stunamevalue').addClass('green-border');
		return false;
	}
	else if ($('#parentimageadd').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#parentimageadd').addClass('green-border');

		return false;
	}
	// === If validations pass ===
	$('#upusername, #parentimageadd').removeClass('green-border');

	$.ajax({
		url: "UpdateStockUserPhoto?guserid=" + guserid + "&username=" + username,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		beforeSend: function() {
			$('#loader').show();
		},
		success: function(data) {
			$('#loader').hide();
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function getstockuserphoto(idvalue) {
	console.log(idvalue + " id value is");
	$.ajax({
		url: 'StockUserIDBasedDetails',
		method: 'GET',
		data: {
			stockuserid: idvalue
		},
		dataType: 'json',

		success: function(data) {
			console.log("Staff details fetched:", data);

			// $loadingIndicator.hide();

			const photo = data.data[0].qeukgempphoto;

			$('#photoget1').html(
				$('<img>', {
					src: 'StockUserImageDelivery?file=' + photo,
					width: 150,
					height: 200,
					alt: 'Staff Photo'
				})
			);
		},

		error: function(xhr, status, error) {
			console.error("Error retrieving photo:", error);
			//$loadingIndicator.hide();
		}
	});
}

function userassigning() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "stockuserassigning",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

$(function() {
	$(document).on('change', '.getstaffuserphoto', function() {
		const userid = $('#stockusersname').val();
		if (!userid) return;
		$.ajax({
			url: 'StockUserIDBasedDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				stockuserid: userid
			},
			success: function(data) {
				console.log("Staff details fetched:", data);
				const photo = data[0].photo;
				$('#photoget1').html(`<img src="StockUserImageDelivery?file=${photo}"
								                 class="staff-photo"
								                   alt="Staff Photo">`);
			},
			error: function() {
				alert("Failed to load floors");
			}
		});
	});

});


$(function() {
	$(document).on('change', '.getstafusrphoto', function() {
		const userid = $('#villageIdHidden').val();
		console.log("user id value " + userid);
		if (!userid) return;
		$.ajax({
			url: 'StockUserIDBasedDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				stockuserid: userid
			},
			success: function(data) {
				console.log("Staff details fetched:", data);
				const photo = data[0].photo;
				$('#photoget2').html(`
				<img src="StockUserImageDelivery?file=${photo}"
				class="staff-photo"
				alt="Staff Photo">
				 `);
			},
			error: function() {
				alert("Failed to load floors");
			}
		});
	});

});

function downdepartreport() {
	$.ajax({
		url: "GenerateDepartmentReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}
			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Stock_Department_Report.pdf";

			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

function downstockuserreport() {
	$.ajax({
		url: "GenerateStockUserReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}
			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Stock_User_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

function downdeptinchnamereport() {
	$.ajax({
		url: "GenerateUserAssigningReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}
			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Department_Incharges_Name_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#genericitem").on("click", "#genericitem", function(e) {
		e.preventDefault();
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "genericitem" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading Generic Item:", status, error, xhr.responseText);
				alert("Error loading Generic Item Settings content.");
			}
		});
	});
});


function genitemimgadd() {
	$(document).ready(function() {
		var fd = new FormData();
		let filesize = ($("#genitemphotofile")[0].files[0].size / 1024);
		if (filesize < 20) {
			fd.append('file', $('#genitemphotofile')[0].files[0]);
		}
		else {
			alert("Image File maximum size must be 20 kb");
			$("#genitemphotofile").val("");
			return false;
		}
	});
}

function updategenericitemphoto(value) {

	var depid = value;
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updategenericitemphoto", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			//console.log("AJAX Response:", data);
			$("#updateusercontent").html(data);
			//initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#updatestaffphoto-modal').modal('show');
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});

}

function updategenericitemnewphoto() {
	let ugenitemid = $('#undepid').val();
	let itemname = $('#ungenitemname').val();

	var fd = new FormData();

	let fileInput = $('#parentimageadd')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}


	// === Validations ===
	if (ugenitemid === 'null' || ugenitemid === '' || ugenitemid === null || ugenitemid === 0) {
		alert("Refresh and try again");
		return false;
	}

	else if (itemname === 'null' || itemname === '' || itemname === null || itemname === 0) {
		alert("Refrsh the page and try again");

		return false;
	}
	else if ($('#parentimageadd').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#parentimageadd').addClass('green-border');

		return false;
	}
	// === If validations pass ===
	$('#parentimageadd').removeClass('green-border');

	$.ajax({
		url: "UpdateGenItemPhoto?ugenitemid=" + ugenitemid + "&itemname=" + itemname,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		beforeSend: function() {
			$('#loader').show();
		},
		success: function(data) {
			$('#loader').hide();
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function signuppage() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "stockuserassigning",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#genericitemproperties").on("click", "#genericitemproperties", function(e) {
		e.preventDefault();
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "genericitemproperties" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading Generic Item:", status, error, xhr.responseText);
				alert("Error loading Generic Item Settings content.");
			}
		});
	});
});

function updategenericproperty(value) {
	var depid = value;

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updategenericitempropertycontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			//console.log("AJAX Response:", data);
			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function propertyassigning() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "geneitemprtyassign",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}


function depatassigntoitem() {
	$.ajax({
		url: "UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "geneitemdeptassign",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function downgenitemreport() {
	$.ajax({
		url: "GenerateGeneItemReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}
			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Generic_Item_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

function downassigngenitemdept() {
	$.ajax({
		url: "GenerateGeneItemReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}
			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Generic_Item_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

$(document).ready(function() {
	$('#downitemsetodept').click(function() {
		window.location.href = contextPath + '/GenItemtoDepartmentExcel';//AcademicYearExcel
	});
});

function downpropereport() {
	$.ajax({
		url: "GenerateGeneItemPropertyReport",
		type: "GET",
		data: {}, // No date parameters are needed
		// CRITICAL FIX: Direct the browser to parse the server data as binary, not text
		xhr: function() {
			var xhr = new window.XMLHttpRequest();
			xhr.responseType = 'blob';
			return xhr;
		},
		success: function(blob) {
			// Check if a valid file payload arrived
			if (!blob || blob.size === 0) {
				alert("No PDF generated.");
				return;
			}
			// Create a virtual download link in memory
			var link = document.createElement('a');
			link.href = window.URL.createObjectURL(blob);
			link.download = "Item_Property_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}


$(document).ready(function() {
	$('#downprotoitemreport').click(function() {
		window.location.href = contextPath + '/PropertytoItemSettingsExcel';//AcademicYearExcel
	});
});
