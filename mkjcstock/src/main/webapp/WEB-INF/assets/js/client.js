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

$("td span").each(function() {
	const html = $(this).html().replace(
		/\b(submitted)\b/gi,
		"<span class='badge bg-danger badge-pill'>submitted</span>"
	);

	$(this).html(html);
});

$("td span").each(function() {
	const html = $(this).html().replace(
		/\b(request)\b/gi,
		"<span class='badge bg-warning badge-pill'>requested</span>"
	);

	$(this).html(html);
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

// amount value checkup
$(document).on('input appropriatetychange paste', '.user-amount', function() {
	let inputField = $(this);


	setTimeout(function() {
		let currentRaw = inputField.val();


		let numbersOnly = currentRaw.replace(/[^0-9.]/g, '');


		let decimalCheck = numbersOnly.split('.');
		if (decimalCheck.length > 2) {
			numbersOnly = decimalCheck[0] + '.' + decimalCheck.slice(1).join('');
		}


		if (numbersOnly === '' || numbersOnly === '.') {
			inputField.val(numbersOnly);
			return;
		}


		let numericValue = parseFloat(numbersOnly);
		let maxLimit = 100000000;

		if (numericValue > maxLimit) {
			let maxFormatted = new Intl.NumberFormat('en-IN', {
				minimumFractionDigits: 2,
				maximumFractionDigits: 2
			}).format(maxLimit);
			inputField.val(maxFormatted);
			return;
		}


		let parts = numbersOnly.split('.');
		let integerPart = parseFloat(parts[0]) || 0;
		let formattedInteger = new Intl.NumberFormat('en-IN').format(integerPart);

		if (parts.length > 1) {

			let decimalPart = parts[1] ? parts[1].substring(0, 2) : '';
			inputField.val(formattedInteger + '.' + decimalPart);
		} else {
			inputField.val(formattedInteger);
		}
	}, 1);
});


$(document).on('keypress', '.user-amount', function(e) {
	let key = e.which || e.keyCode;

	if (key !== 8 && key !== 0 && key !== 44 && key !== 46 && (key < 48 || key > 57)) {
		e.preventDefault();
		return false;
	}
});


$(document).on('blur', '.user-amount', function() {
	let cleanValue = $(this).val().replace(/[^0-9.]/g, '');
	let numericValue = parseFloat(cleanValue);

	if (isNaN(numericValue) || numericValue < 0.01) {
		$(this).val('0.01');
	} else {
		let finalFormat = new Intl.NumberFormat('en-IN', {
			minimumFractionDigits: 2,
			maximumFractionDigits: 2
		}).format(numericValue);
		$(this).val(finalFormat);
	}
});
//pdf file upload
$('.pdf-only-input').on('change', function() {
	let file = this.files[0];
	let maxSizeInBytes = 2 * 1024 * 1024; // 2MB

	if (!file) return;

	let isPdf = file.type === "application/pdf";

	if (!isPdf) {
		$('.pdf-error-msg').fadeIn().text('Invalid file type! Only PDF files are allowed.');
		$(this).val('');
		this.setCustomValidity('Invalid file type. PDFs only.');
		return;
	}

	if (file.size > maxSizeInBytes) {
		$('.pdf-error-msg').fadeIn().text('File is too large! Maximum allowed size is 2 MB.');
		$(this).val('');
		this.setCustomValidity('File size exceeds 2 MB limit.');
		return;
	}

	$('.pdf-error-msg').fadeOut();
	this.setCustomValidity('');
});

//pdf file upload 5MB
$(document).on('change', '.pdf-only-inputqc', function() {
	const file = this.files && this.files[0];
	if (!file) return;
	const isPdf =
		file.type === 'application/pdf' || /\.pdf$/i.test(file.name);
	if (!isPdf) {
		alert('Invalid file type! Only PDF files are allowed.');
		this.value = '';
		return;
	}
	if (file.size > 5 * 1024 * 1024) 
		{
		alert('File is too large! Maximum allowed size is 5 MB.');
		this.value = '';
		}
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
			url: "portal/JSPFileHandler",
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

$(document).ready(function() {
	$(document).off("click", "#mkjclibrary").on("click", "#mkjclibrary", function(e) {
		e.preventDefault();

		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "mkjclibtrack" },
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
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#settypestunamedetails', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: totfee, id: '#totfee', msg: 'Enter Total fee' },
		{ val: adfid, id: '#adfid', msg: 'Select the appropriate fee category' },
		{ val: comfeeid, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: code, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: codetext, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#pcfreceivamt', msg: 'Enter Received amount' },

		{ val: selectedText, id: '#settypestunamedetails', msg: 'Select appropriate Student' }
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

function updateacademicyear(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "updateAcademicYearModalContent",
			upacaid: depid
		},
		success: function(data) {

			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
	// });
}


// add department
function academicyear() {
	var isFormValid = true;
	$(document).ready(function() {

		$(".modal-body input,textarea").each(function() {
			if (($(this).val()).length == 0) {
				$(this).addClass("highlight");
				isFormValid = false;
				$(this).focus();
			}
			else {
				$(this).removeClass("highlight");
			}
		});
		if (!isFormValid) {
			alert("Please fill in all the required fields (indicated by **)");
		}
		else {
			var acayear = $("#acayear").val();
			var description = $("#description").val();
			//var status=$("#acastatus").val();

			var dataString = "academicyear=" + acayear + "&description=" + description;

			$.ajax({
				type: "POST",
				url: "portal/AddAcademicYear",
				//url: "portal/DeleteAcademicYear",
				async: false,
				data: dataString,

				success: function(data) {

					$('.content-wrapper').html(data);
					var successMsg = $('#serverSuccessMessage').val();
					var errorMsg = $('#serverErrorMessage').val();

					// 3. Trigger Native AdminLTE Toasts
					if (successMsg) {
						$(document).Toasts('create', {
							class: 'bg-success',
							title: 'Operation Successful',
							autohide: true,
							delay: 4000,
							body: successMsg
						});
					} else if (errorMsg) {
						$(document).Toasts('create', {
							class: 'bg-danger',
							title: 'Database Error',
							autohide: true,
							delay: 5000,
							body: errorMsg
						});
					}

					$('html, body').animate({
						scrollTop: $el.offset().top - 100 // adjust offset for header
					}, 400);
				},
				error: function(xhr, status, error) {
					// Safe contextual network errors mapping
					var errorBody = (xhr.status === 403)
						? "Security Exception: You do not possess authorized privileges."
						: "An unexpected communication error occurred with the server.";

					$(document).Toasts('create', {
						class: 'bg-warning text-dark',
						title: 'System Alert',
						autohide: true,
						delay: 4000,
						body: errorBody
					});
				}
			});

		}
	});
	/* return isFormValid; */
	return true;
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

function updatedepart() {
	var contextPath = "${pageContext.request.contextPath}";
	let acaid = $("#udepid").val();
	let abbre1 = $("#uabbre").val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (abbre1 === 'null' || abbre1 === '' || abbre1 === null || abbre1 === 0) {
		$('#uabbre').addClass('green-border');
		alert("Enter appropriate academic year");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#uselectstatus').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#uselectstatus').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (acaid === 'null' || acaid === '' || acaid === null) {
		$('#uabbre').removeClass('green-border');
		$('#uselectstatus').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "gacadid=" + acaid + "&abbrevation=" + abbre1 + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateAcademicYear",
			async: true,
			data: dataString1,

			success: function(data) {

				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deleteitem(id) {

	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;

		$.ajax({
			url: "portal/DeleteAcademicYear",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {

				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}

		});
	}
	return false;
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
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
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "block" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function blockpage() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "blocksettings",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function createblock() {
	let blockname = $('#blockname').val();
	let alias = $('#alias').val();
	let description = $('#description').val();
	if (blockname === 'null' || blockname === '' || blockname === null || blockname === 0) {
		$('#blockname').addClass('green-border');
		alert("Enter appropriate block name");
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
		url: "portal/AddBlockSettings",
		type: "post",
		data: {
			blockname: blockname,
			alias: alias,
			description: description
		},
		success: function(data) {

			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	})

}

function updateblock(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateblockcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},

		success: function(data) {

			$("#updatedeptmodalbodycontent").html(data);

			initializeStatusFieldBehavior();

			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});

}

function updateblockvalues() {
	let blocid = $("#udepid").val();
	let blockname = $("#uabbre").val();
	let alias = $('#ualias').val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (blockname === 'null' || blockname === '' || blockname === null || blockname === 0) {
		$('#uabbre').addClass('green-border');
		alert("Enter appropriate Block name");
	}
	else if (alias === 'null' || alias === '' || alias === null || alias === 0) {
		$('#ualias').addClass('green-border');
		$('#uabbre').removeClass('green-border');
		alert("Enter appropriate alias");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#ualias').removeClass('green-border');
		$('#uabbre').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#ualias').removeClass('green-border');
		$('#uabbre').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#uselectstatus').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (blocid === 'null' || blocid === '' || blocid === null) {
		$('#ualias').removeClass('green-border');
		$('#uabbre').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#uselectstatus').removeClass('green-border');

		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "gblockid=" + blocid + "&blockname=" + blockname + "&alias=" + alias + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateBlockSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deleteblock(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;

		$.ajax({
			url: "portal/DeleteBlockSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function floorpage() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "floorsettings",

		},
		success: function(data) {

			$('.content-wrapper').html(data);

		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function createfloor() {
	let bloid = $('#blockname').val();
	let floorname = $('#floorname').val();
	let description = $('#description').val();
	if (bloid === 'null' || bloid === '' || bloid === null || bloid === 0) {
		$('#blockname').addClass('green-border');
		alert("Enter appropriate block name");
	}

	else if (floorname === 'null' || floorname === '' || floorname === null || floorname === 0) {
		$('#floorname').addClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Enter Floor Name");
	}

	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	$.ajax({
		url: "portal/AddFloorSettings",
		type: "post",
		data: {
			floorname: floorname,
			bloid: bloid,
			description: description
		},
		success: function(data) {

			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	})
}

function updatefloor(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatefloorcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},

		success: function(data) {
			//console.log("AJAX Response:", data);
			$("#updatedeptmodalbodycontent").html(data);

			initializeStatusFieldBehavior();
			initializeVillageFieldBehavior();

			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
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

function updatefloorvalues() {
	let floid = $("#udepid").val();
	let blocid = $("#villageIdHidden").val();
	let blockname = $("#uabbre").val();
	let description1 = $('#udescription').val();
	let sta1 = $("#statusField").val();

	if (blockname === 'null' || blockname === '' || blockname === null || blockname === 0) {
		$('#uabbre').addClass('green-border');
		$('#villageIdHidden').removeClass('green-border');
		alert("Enter appropriate Floor name");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#villageIdHidden').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#villageIdHidden').removeClass('green-border');
		$('#udescription').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (blocid === 'null' || blocid === '' || blocid === null) {
		$('#uabbre').removeClass('green-border');
		$('#villageIdHidden').removeClass('green-border');
		$('#udescription').removeClass('green-border');

		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "gblockid=" + blocid + "&floorname=" + blockname + "&description=" + description1 + "&depstatus=" + sta1 + "&floid=" + floid;
		$.ajax({
			type: "POST",
			url: "portal/UpdateFloorSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletefloor(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;

		$.ajax({
			url: "portal/DeleteFloorSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function roompurpose() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "roompurposesettings",
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function createroompurpose() {
	let roompurpose = $('#roompurpose').val();
	let description = $('#description').val();
	if (roompurpose === 'null' || roompurpose === '' || roompurpose === null || roompurpose === 0) {
		$('#roompurpose').addClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Enter Room Purpose");
	}

	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#roompurpose').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	$.ajax({
		url: "portal/AddRoomPurposeSettings",
		type: "post",
		data: {
			roompurpose: roompurpose,
			description: description
		},
		success: function(data) {

			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	})
}

function updateroompurpose(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateroompurposecontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updateroompurposevalues() {
	let rpid = $("#udepid").val();
	let roompurose = $("#uabbre").val();
	let description1 = $('#udescription').val();
	let sta1 = $("#statusField").val();
	console.log("rpid: " + rpid);
	if (roompurose === 'null' || roompurose === '' || roompurose === null || roompurose === 0) {
		$('#uabbre').addClass('green-border');
		alert("Enter appropriate Room Purpose");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (rpid === 'null' || rpid === '' || rpid === null) {
		$('#uabbre').removeClass('green-border');
		$('#villageIdHidden').removeClass('green-border');
		$('#udescription').removeClass('green-border');

		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "grpid=" + rpid + "&roompurose=" + roompurose + "&description=" + description1 + "&sta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateRoomPurposeSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deleteroompurpose(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteRoomPurposeSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}


function roomsettings() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "roomsettings",
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(function() {
	$(document).on('change', '.getfloorbafloor', function(e) {
		e.preventDefault();
		let statusvalue = "active";
		const blockid = $('#blockname').val();
		$('#floorname')
			.empty()
			.append('<option value="">Loading...</option>');
		$('#roomnumber').val('');
		$('#cabinnumber').val('');
		if (!blockid) return;
		$.ajax({
			url: 'portal/GetFloorBlockBasedAjax',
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
					$class.append(`<option value="${cls.floid}">
	                            ${cls.floorname}
	                            </option>`);
				});
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function createroomnumber() {
	let blockname = $('#blockname').val();
	let floorname = $('#floorname').val();
	let roompurpose = $('#roompurpose').val();
	let roomnumber = $('#roomnumber').val();
	let description = $('#description').val();
	if (blockname === 'null' || blockname === '' || blockname === null || blockname === 0) {
		$('#blockname').addClass('green-border');
		alert("Select appropriate Block");
	}
	else if (floorname === 'null' || floorname === '' || floorname === null || floorname === 0) {
		$('#floorname').addClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Select appropriate floorname");
	}
	else if (roompurpose === 'null' || roompurpose === '' || roompurpose === null || roompurpose === 0) {
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#roompurpose').addClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Select appropriate purpose of room");
	}
	else if (roomnumber === 'null' || roomnumber === '' || roomnumber === null || roomnumber === 0) {
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#roompurpose').removeClass('green-border');
		$('#roomnumber').addClass('green-border');
		alert("Enter room number like 01 or 10 or 100");
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#roompurpose').removeClass('green-border');
		$('#roomnumber').removeClass('green-border');
		$('#description').addClass('green-border');
		alert("Enter valid description");
	}
	$.ajax({
		url: "portal/AddRoomSettings",
		type: "post",
		data: {
			blockname: blockname,
			floorname: floorname,
			roompurpose: roompurpose,
			roomnumber: roomnumber,
			description: description
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	})
}

function updateroomnumber(value) {
	console.log("updated value: " + value);
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateroomnumbercontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdateroomnumbervalues() {
	let rpid = $("#udepid").val();
	let roompurose = $("#uabbre").val();
	let description1 = $('#udescription').val();
	let sta1 = $("#statusField").val();
	if (roompurose === 'null' || roompurose === '' || roompurose === null || roompurose === 0) {
		$('#uabbre').addClass('green-border');
		alert("Enter appropriate Room Purpose");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (rpid === 'null' || rpid === '' || rpid === null) {
		$('#uabbre').removeClass('green-border');
		$('#villageIdHidden').removeClass('green-border');
		$('#udescription').removeClass('green-border');

		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "groomid=" + rpid + "&description=" + description1 + "&sta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateRoomSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deleteroomnumber(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteRoomSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function cabinsettings() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "cabinsettings",
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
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
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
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
			url: 'portal/GetRoomNumberBasedonPurpose',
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

function createcabinname() {
	let blockname = $('#blockname').val();
	let floorname = $('#floorname').val();
	let roomnumber = $('#roomnumber').val();
	let roompurpose = $('#roompurpose').val();
	let cabin = $('#cabinnumber').val();
	let romid = $('#hiddenromid').val();
	let description = $('#description').val();

	if (blockname === 'null' || blockname === '' || blockname === null || blockname === 0) {
		$('#blockname').addClass('green-border');
		alert("Select Block Name");
	}
	else if (floorname === 'null' || floorname === '' || floorname === null || floorname === 0) {
		$('#floorname').addClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Select Floor Name");
	}
	else if (roomnumber === 'null' || roomnumber === '' || roomnumber === null || roomnumber === 0) {
		$('#roomnumber').addClass('green-border');
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Select Room Number");
	}
	else if (roompurpose === 'null' || roompurpose === '' || roompurpose === null || roompurpose === 0) {
		$('#roompurpose').addClass('green-border');
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Select Room Purpose");
	}
	else if (cabin === 'null' || cabin === '' || cabin === null || cabin === 0) {
		$('#cabinnumber').addClass('green-border');
		$('#roompurpose').removeClass('green-border');
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		alert("Enter Cabin number or Faculty name ");
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#cabinnumber').removeClass('green-border');
		$('#roompurpose').removeClass('green-border');
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else if (romid === 'null' || romid === '' || romid === null || romid === 0) {
		$('#romid').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {
		$('#cabinnumber').removeClass('green-border');
		$('#roompurpose').removeClass('green-border');
		$('#floorname').removeClass('green-border');
		$('#blockname').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$.ajax({
			url: "portal/AddCabinSettings",
			type: "post",
			data: {
				blockname: blockname,
				floorname: floorname,
				roomnumber: roomnumber,
				roompurpose: roompurpose,
				cabinname: cabin,
				description: description,
				romid: romid
			},
			success: function(data) {
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		})
	}
}

function updatecabin(value) {
	var depid = value;

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatecabincontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdatecabinnumbervalues() {
	let cabid = $("#udepid").val();
	let cabinnumber = $("#ucabin").val();
	let udescription = $('#udescription').val();
	let sta1 = $("#statusField").val();

	if (cabinnumber === 'null' || cabinnumber === '' || cabinnumber === null || cabinnumber === 0) {
		$('#ucabin').addClass('green-border');
		alert("Enter appropriate Cabin Number");
	}

	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#ucabin').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#ucabin').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');
		alert("Select appropriate Status");
	}

	else if (cabid === 'null' || cabid === '' || cabid === null) {
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "gcabid=" + cabid + "&cabinnumber=" + cabinnumber + "&description=" + udescription + "&sta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateCabinSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletecabinname(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteCabinSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

$(document).ready(function() {
	$('#downblockfileExcel').click(function() {
		window.location.href = contextPath + '/SiteSettingsExcel';
	});
});



$(document).ready(function() {
	$(document).off("click", "#department").on("click", "#department", function(e) {
		e.preventDefault();

		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "departmentsettings" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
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

function createdepartment() {
	let departmentname = $('#departmentname').val();
	let depcode = $('#depcode').val();
	let description = $('#description').val();
	if (departmentname === 'null' || departmentname === '' || departmentname === null || departmentname === 0) {
		$('#departmentname').addClass('green-border');
		alert("Enter appropriate department name");
	}

	else if (depcode === 'null' || depcode === '' || depcode === null || depcode === 0) {
		$('#depcode').addClass('green-border');
		$('#departmentname').removeClass('green-border');
		alert("Enter depcode");
	}

	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#depcode').removeClass('green-border');
		$('#departmentname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else {
		$('#departmentname').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#depcode').removeClass('green-border');
		$.ajax({
			url: "portal/AddDepartmentSettings",
			type: "post",
			data: {
				departmentname: departmentname,
				depcode: depcode,
				description: description
			},
			success: function(data) {

				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		})
	}

}

function updatedepartmentpage(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatedepartmentcontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdatedepartmentvalues() {
	let depid = $("#udepid").val();
	let departmentname = $("#uabbre").val();
	//let depcode=$('#udepcode').val();
	let udescription = $('#udescription').val();
	let sta1 = $("#statusField").val();

	if (departmentname === 'null' || departmentname === '' || departmentname === null || departmentname === 0) {
		$('#uabbre').addClass('green-border');
		alert("Enter appropriate Department Name");
	}


	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#depcode').removeClass('green-border');
		$('#uabbre').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#depcode').removeClass('green-border');
		$('#uabbre').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');
		alert("Select appropriate Status");
	}

	else if (depid === 'null' || depid === '' || depid === null) {
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "gdepid=" + depid + "&departmentname=" + departmentname + "&description=" + udescription + "&sta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateDepartmentSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletedepartment(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteDepartmentSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

$(document).ready(function() {
	$(document).off("click", "#userprofiles").on("click", "#userprofiles", function(e) {
		e.preventDefault();

		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "stockusersettings" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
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
		alert("Select appropriate Staff type");
		$('#usertype').addClass('green-border');
		return false;
	}

	else if (staffname === 'null' || staffname === '' || staffname === null || staffname === 0 || staffname.startsWith(staferrorvalue)) {
		alert("Enter appropriate Staff name");
		$('#staffname').addClass('green-border');
		return false;
	}

	else if (emailid === 'null' || emailid === '' || emailid === null || emailid === 0) {
		alert("Enter appropriate emailid");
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
			url: 'portal/AddStockUserProfilesSettings?staffname=' + staffname + "&emailid=" + emailid + "&username=" + username + "&password=" + password + "&description=" + description + "&status=" + status + "&usertype=" + usertype,
			data: fd,
			type: "post",
			processData: false,
			contentType: false,

			success: function(data) {

				$(".content-wrapper").html(data);
				$(window).scrollTop(0);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}

}

function updatestockuserpage(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestockusercontent", // This tells the servlet which content you need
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

$(document).on('input', '.email-validate', function() {

	const pattern = /^[^\s@]+@[^\s@]+\.[a-zA-Z]{2,}$/;
	const emailValue = $(this).val().trim();

	if (pattern.test(emailValue)) {
		$(this).removeClass('is-invalid').addClass('is-valid');
	} else {
		$(this).removeClass('is-valid').addClass('is-invalid');
	}

});

function getupdatestockuserprofilevalues() {
	let userid = $("#udepid").val();
	let staffname = $("#ustaffname").val();
	let emailid = $('#uuserEmail').val();
	let username = $('#uusername').val();
	let password = $('#upassword').val();
	let udescription = $('#udescription').val();
	let sta1 = $("#statusField").val();

	const pattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

	if (!pattern.test(emailid)) {
		//e.preventDefault();   // 
		alert("Please enter a valid email before submitting");
		$('.email-validate')
			.removeClass('is-valid')
			.addClass('is-invalid');
		return false;
	}

	if (staffname === 'null' || staffname === '' || staffname === null || staffname === 0) {
		$('#ustaffname').addClass('green-border');
		alert("Enter appropriate Staff Name");
	}

	else if (emailid === 'null' || emailid === '' || emailid === null || emailid === 0) {
		$('#uuserEmail').addClass('green-border');
		$('#ustaffname').removeClass('green-border');
		alert("Enter appropriate Email id");
	}
	else if (username === 'null' || username === '' || username === null || username === 0) {
		$('#username').addClass('green-border');
		$('#uuserEmail').removeClass('green-border');
		$('#ustaffname').removeClass('green-border');
	}
	else if (password === 'null' || password === '' || password === null || password === 0) {
		$('#username').removeClass('green-border');
		$('#uuserEmail').removeClass('green-border');
		$('#ustaffname').removeClass('green-border');
		$('#upassword').addClass('green-border');
		alert("Enter valid description");
	}
	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#username').removeClass('green-border');
		$('#uuserEmail').removeClass('green-border');
		$('#ustaffname').removeClass('green-border');
		$('#upassword').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#username').removeClass('green-border');
		$('#uuserEmail').removeClass('green-border');
		$('#ustaffname').removeClass('green-border');
		$('#upassword').removeClass('green-border');
		$('#udescription').addClass('green-border');
		$('#statusField').addClass();
		alert("Select appropriate Status");
	}
	else if (userid === 'null' || userid === '' || userid === null) {
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "guserid=" + userid + "&ustaffname=" + staffname + "&uemailid=" + emailid + "&uusername=" + username + "&upassword=" + password + "&udescription=" + udescription + "&usta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateStockUserProfilesSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletestockuser(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteStockUserProfilesSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function updatestockuserphoto(value) {

	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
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
		alert("Select appropriate student reset");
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
		url: "portal/UpdateStockUserPhoto?guserid=" + guserid + "&username=" + username,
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getstockuserphoto(idvalue) {

	$.ajax({
		url: 'StockUserIDBasedDetails',
		method: 'GET',
		data: {
			stockuserid: idvalue
		},
		dataType: 'json',

		success: function(data) {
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
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "stockuserassigning",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(function() {
	$(document).on('change', '.getstaffuserphoto', function() {
		const userid = $('#stockusersname').val();
		if (!userid) return;
		$.ajax({
			url: 'portal/StockUserIDBasedDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				stockuserid: userid
			},
			success: function(data) {
				console.log("Staff details fetched:", data);
				const photo = data[0].photo;
				$('#photoget1').html(`<img src="StockUserImageDelivery?file=${photo}"
						class="staff-photo" alt="Staff Photo">`);
			},
			error: function() {
				alert("Failed to load user photos");
			}
		});
	});
});

function addstaffuserassigning() {
	let depid = $('#departmentname').val();
	let userid = $('#stockusersname').val();
	let description = $('#description').val();

	if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		$('#departmentname').addClass('green-border');
		alert("Select appropriate department name");
	}
	else if (userid === 'null' || userid === '' || userid === null || userid === 0) {
		$('#stockusersname').addClass('green-border');
		$('#departmentname').removeClass('green-border');
		alert("Select appropriate Staff name");
	}

	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#stockusersname').removeClass('green-border');
		$('#departmentname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else {
		$('#stockusersname').removeClass('green-border');
		$('#departmentname').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$.ajax({
			url: "portal/AddAssignStafftoDept",
			type: "post",
			data: {
				depid: depid,
				userid: userid,
				description: description
			},
			success: function(data) {

				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		})
	}
}

$(function() {
	$(document).on('change', '.getstafusrphoto', function() {
		const userid = $('#villageIdHidden').val();

		if (!userid) return;
		$.ajax({
			url: 'portal/StockUserIDBasedDetails',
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

function updateuserdepartmentvalues() {
	let asusdeid = $('#udepid').val();
	let userid = $('#villageIdHidden').val();
	let description = $('#descriptionvalue').val();
	let statusfield = $('#statusField').val();

	if (asusdeid === 'null' || asusdeid === '' || asusdeid === null || asusdeid === 0) {
		alert("Refresh and try again");
		return false;
	}

	else if (userid === 'null' || userid === '' || userid === null || userid === 0) {
		alert("Select appropriate user id");
		$('#villageIdHidden').addClass('green-border');
		return false;
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		alert("Enter appropriate description");
		$('#villageIdHidden').removeClass('green-border');
		$('#descriptionvalue').addClass('green-border');
		return false;
	}
	else if (statusfield === 'null' || statusfield === '' || statusfield === null || statusfield === 0) {
		alert("Select the appropriate status");
		$('#villageIdHidden').removeClass('green-border');
		$('#descriptionvalue').removeClass('green-border');
		$('#statusField').addClass('green-border');
		return false;
	}
	else {
		// === If validations pass ===
		$('#villageIdHidden, #description,#statusField').removeClass('green-border');

		$.ajax({

			url: "portal/UpdateAssignStafftoDept",
			type: "post",
			async: true,
			data: {
				gasusdeid: asusdeid,
				userid: userid,
				description: description,
				statusfield: statusfield
			},
			success: function(data) {

				$(".content-wrapper").html(data);
				$(window).scrollTop(0);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletestaffuserassign(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteAssignStafftoDept",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function downdepartreport() {
	$.ajax({
		url: "portal/GenerateDepartmentReport",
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
			url: "portal/JSPFileHandler",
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

$(document).ready(function() {
	$(document).off("click", "#genericitemuser").on("click", "#genericitemuser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "genericitemuser" },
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

function addgenericitem() {
	var fd = new FormData();
	fd.append('file', $('#genitemphotofile')[0].files[0]);
	let genericitemname = $('#genitemname').val();
	let description = $('#description').val();
	let status = "created";
	if ($('#genitemphotofile').get(0).files.length === 0) {
		alert("Attach concern Generic Item photo below 20 KB");
		$('#genitemphotofile').addClass('green-border');
		return false;
	}
	else if (genericitemname === 'null' || genericitemname === '' || genericitemname === null || genericitemname === 0) {
		alert("Enter appropriate Generic Item Name");
		$('#genitemname').addClass('green-border');
		return false;
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		alert("Enter Item description");
		$('#description').addClass('green-border');
		$('#genitemname').removeClass('green-border');
		return false;
	}
	else {
		$('#description').removeClass('green-border');
		$('#genitemname').removeClass('green-border');

		$.ajax({
			url: 'portal/AddGenericItemProfilesSettings?genericitemname=' + genericitemname + "&description=" + description + "&status=" + status,
			data: fd,
			type: "post",
			processData: false,
			contentType: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {

				$(".content-wrapper").html(data);
				$(window).scrollTop(0);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function addgenericitemuser() {
	var fd = new FormData();
	fd.append('file', $('#genitemphotofile')[0].files[0]);
	let genericitemname = $('#genitemname').val();
	let description = $('#description').val();
	let status = "created";
	if ($('#genitemphotofile').get(0).files.length === 0) {
		alert("Attach concern Generic Item photo below 20 KB");
		$('#genitemphotofile').addClass('green-border');
		return false;
	}
	else if (genericitemname === 'null' || genericitemname === '' || genericitemname === null || genericitemname === 0) {
		alert("Enter appropriate Generic Item Name");
		$('#genitemname').addClass('green-border');
		return false;
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		alert("Enter Item description");
		$('#description').addClass('green-border');
		$('#genitemname').removeClass('green-border');
		return false;
	}
	else {
		$('#description').removeClass('green-border');
		$('#genitemname').removeClass('green-border');

		$.ajax({
			url: 'portal/AddGenericItemProfilesSettingsUser?genericitemname=' + genericitemname + "&description=" + description + "&status=" + status,
			data: fd,
			type: "post",
			processData: false,
			contentType: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {

				$(".content-wrapper").html(data);
				$(window).scrollTop(0);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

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

function updategenericitem(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updategenericitemcontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdategenitemdetails() {
	let genitemid = $("#udepid").val();
	let geneitemname = $("#ugenitemname").val();
	let udescription = $('#udescription').val();
	let sta1 = $("#statusField").val();

	if (geneitemname === 'null' || geneitemname === '' || geneitemname === null || geneitemname === 0) {
		$('#ustaffname').addClass('green-border');
		alert("Enter appropriate Staff Name");
	}

	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#ustaffname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {

		$('#ustaffname').removeClass('green-border');
		$('#udescription').addClass('green-border');
		$('#statusField').addClass();
		alert("Select appropriate Status");
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null) {
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "ggenitemid=" + genitemid + "&geneitemname=" + geneitemname + "&udescription=" + udescription + "&usta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateGenItemSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletegenericitem(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteGenItemSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function updategenericitemphoto(value) {

	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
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
		url: "portal/UpdateGenItemPhoto?ugenitemid=" + ugenitemid + "&itemname=" + itemname,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {

			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function signuppage() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "stockuserassigning",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#genericitemproperties").on("click", "#genericitemproperties", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "genericitemproperties" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function creategenericproperty() {
	let genitemproperty = $('#genitemproperty').val();
	let description = $('#description').val();

	if (genitemproperty === 'null' || genitemproperty === '' || genitemproperty === null || genitemproperty === 0) {
		$('#genitemproperty').addClass('green-border');
		alert("Enter appropriate Generic Item property name");
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {

		$('#genitemproperty').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else {
		$('#genitemproperty').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$.ajax({
			url: "portal/AddGenericItemPropertySettings",
			type: "post",
			data: {
				genitemproperty: genitemproperty,
				description: description
			},
			success: function(data) {
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		})
	}
}

function updategenericproperty(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdategenitemproperty() {
	let gitpid = $("#udepid").val();
	let propertyname = $("#ugenitemproperty").val();
	let udescription = $('#udescription').val();
	let sta1 = $("#statusField").val();

	if (propertyname === 'null' || propertyname === '' || propertyname === null || propertyname === 0) {
		$('#ugenitemproperty').addClass('green-border');
		alert("Enter appropriate property Name");
	}

	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#ugenitemproperty').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {

		$('#ugenitemproperty').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass();
		alert("Select appropriate Status");
	}
	else if (gitpid === 'null' || gitpid === '' || gitpid === null) {
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "gitpid=" + gitpid + "&appropriatetyname=" + propertyname + "&udescription=" + udescription + "&usta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateGenItemPropertySettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function deletegenericitemproperty(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteGenItemPropertySettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function propertyassigning() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "geneitemprtyassign",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addprosettoitem() {
	let gitpids = [];
	$("input[name='gitpid']:checked").each(function() {
		gitpids.push($(this).val());
	});
	let genitemid = $("input[name='genitemid']:checked").val();
	if (gitpids.length === 0) {
		alert("Please select concern properties (You can select multiple)");
		return;
	}
	if (!genitemid) {
		alert("Select appropriate generic item id");
		return;
	}
	$.ajax({
		url: "portal/AddProtoItem",
		type: "POST",
		data: {
			gitpids: gitpids.join(","),
			genitemid: genitemid
		},
		success: function(response) {

			$('.content-wrapper').html(response);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function deleteasspropertogenitem(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteAssignPropertySettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function depatassigntoitem() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "geneitemdeptassign",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function additemtodept() {
	let genitemids = [];
	$("input[name='genitemid']:checked").each(function() {
		genitemids.push($(this).val());
	});
	let depid = $("input[name='depid']:checked").val();
	if (genitemids.length === 0) {
		alert("Please select concern Generics Item (You can select multiple)");
		return;
	}
	if (!depid) {
		alert("Select appropriate Department");
		return;
	}
	$.ajax({
		url: "portal/AddGenitemtoDept",
		type: "POST",
		data: {
			genitemids: genitemids.join(","),
			depid: depid
		},
		success: function(response) {
			$('.content-wrapper').html(response);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function delalassitetodept(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteAssignGenitemtoDeptSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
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
			link.download = "Item_appropriatety_Report.pdf";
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

$(document).ready(function() {
	$(document).off("click", "#vendorprofile").on("click", "#vendorprofile", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "vendorprofilesettings" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});


function addbususrprofl() {

	var businame = $('#businessname').val();
	let ownername = $('#ownername').val();
	let address = $('#address').val();
	let gstno = $('#gstno').val();
	let pancard = $('#pancard').val();
	let contactno = $('#contactno').val();
	let conpernam = $('#contactpersonname').val();
	let conperconno = $('#conperconno').val();
	let emailid = $('#userEmail').val();
	let description = $('#description').val();

	var fd = new FormData();
	let fileInput = $('#userphotoattachmentfile')[0];
	if (fileInput.files.length === 0) {
		alert("Please select a business logo image.");
		$('#userphotoattachmentfile').addClass('green-border').focus();
		return false;
	}
	else {
		fd.append('file', fileInput.files[0]);
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: businame, id: '#businessname', msg: 'Enter Business name' },
		{ val: ownername, id: '#ownername', msg: 'Enter owner name' },
		{ val: address, id: '#address', msg: 'Enter Business Address' },
		{ val: gstno, id: '#gstno', msg: 'Enter GST Number.' },
		{ val: pancard, id: '#pancard', msg: 'Enter PAN Card Details' },
		{ val: contactno, id: '#contactno', msg: 'Enter Contact No.' },
		{ val: conpernam, id: '#contactpersonname', msg: 'Enter Contact Person Name' },
		{ val: conperconno, id: '#conperconno', msg: 'Enter Contact Person contact No.' },
		{ val: emailid, id: '#userEmail', msg: 'Enter Business Email id' },
		{ val: description, id: '#description', msg: 'Enter the Business description' }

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
	$('#businessname,#ownername,#address,#gstno,#pancard,#contactno,#contactpersonname,#conperconno,#userEmail,#description').removeClass('green-border');

	$.ajax({
		url: "portal/AddVendorProfilesSettings?businame=" + businame + "&ownername=" + ownername + "&address=" + address + "&gstno=" + gstno + "&pancard=" + pancard + "&contactno=" + contactno + "&conpernam=" + conpernam + "&conperconno=" + conperconno + "&emailid=" + emailid + "&description=" + description,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			applyStatusColor();

			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function upvendorprofil(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatevendorprofilecontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdatevenprofyl() {
	let vdrid = $("#udepid").val();
	let businesname = $("#ubusiname").val();
	let pancard = $("#upancard").val();
	let ownername = $("#uownername").val();
	let address = $("#uaddress").val();
	let gstno = $("#ugstno").val();
	let contactno = $("#ucontactno").val();
	let conpername = $("#ucontactperson").val();
	let contactpercontact = $("#ucontperconno").val();
	let emailid = $("#uemailid").val();
	let udescription = $('#udescription').val();
	let sta1 = $("#statusField").val();

	if (businesname === 'null' || businesname === '' || businesname === null || businesname === 0) {
		$('#ubusiname').addClass('green-border');
		alert("Enter appropriate Business Name");
	}

	if (pancard === 'null' || pancard === '' || pancard === null || pancard === 0) {
		$('#ubusiname').removeClass('green-border');
		$('#upancard').addClass('green-border');
		alert("Enter appropriate Pan Card");
	}

	if (ownername === 'null' || ownername === '' || ownername === null || ownername === 0) {
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').addClass('green-border');
		alert("Enter appropriate Owner Name");
	}

	if (address === 'null' || address === '' || address === null || address === 0) {
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').addClass('green-border');
		alert("Enter appropriate Address");
	}

	if (gstno === 'null' || gstno === '' || gstno === null || gstno === 0) {
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').addClass('green-border');
		alert("Enter appropriate GST No.");
	}

	if (contactno === 'null' || contactno === '' || contactno === null || contactno === 0) {
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').removeClass('green-border');
		$('#ucontactno').addClass('green-border');
		alert("Enter appropriate Contact No.");
	}

	if (conpername === 'null' || conpername === '' || conpername === null || conpername === 0) {
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').removeClass('green-border');
		$('#ucontactno').removeClass('green-border');
		$('#ucontactperson').addClass('green-border');
		alert("Enter appropriate Contact Person Name");
	}

	if (contactpercontact === 'null' || contactpercontact === '' || contactpercontact === null || contactpercontact === 0) {
		$('#ucontperconno').addClass('green-border');
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').removeClass('green-border');
		$('#ucontactno').removeClass('green-border');
		$('#ucontactperson').removeClass('green-border');
		alert("Enter appropriate Business Name");
	}

	if (emailid === 'null' || emailid === '' || emailid === null || emailid === 0) {
		$('#uemailid').addClass('green-border');
		$('#ucontperconno').removeClass('green-border');
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').removeClass('green-border');
		$('#ucontactno').removeClass('green-border');
		$('#ucontactperson').removeClass('green-border');
		alert("Enter appropriate Business Email Id");
	}

	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#uemailid').removeClass('green-border');
		$('#ucontperconno').removeClass('green-border');
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').removeClass('green-border');
		$('#ucontactno').removeClass('green-border');
		$('#ucontactperson').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {

		$('#uemailid').removeClass('green-border');
		$('#ucontperconno').removeClass('green-border');
		$('#ubusiname').removeClass('green-border');
		$('#upancard').removeClass('green-border');
		$('#uownername').removeClass('green-border');
		$('#uaddress').removeClass('green-border');
		$('#ugstno').removeClass('green-border');
		$('#ucontactno').removeClass('green-border');
		$('#ucontactperson').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass();
		alert("Select appropriate Status");
	}
	else if (vdrid === 'null' || vdrid === '' || vdrid === null) {
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "vdrid=" + vdrid + "&businesname=" + businesname + "&pancard=" + pancard + "&ownername=" + ownername + "&address=" + address + "&gstno=" + gstno + "&contactno=" + contactno + "&conpername=" + conpername + "&contactpercontact=" + contactpercontact + "&emailid=" + emailid + "&udescription=" + udescription + "&usta1=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateVendorProfilesSettings",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function updatvndrprfilphoto(value) {

	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatevendorprofilephoto", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updabusiprofyl() {
	let gvdrid = $('#udepid').val();
	let panno = $('#hpanid').val();

	var fd = new FormData();

	let fileInput = $('#parentimageadd')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}


	// === Validations ===
	if (gvdrid === 'null' || gvdrid === '' || gvdrid === null || gvdrid === 0) {
		alert("Refresh and try again");
		return false;
	}

	else if (panno === 'null' || panno === '' || panno === null || panno === 0) {
		alert("Refresh the page and try again");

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
		url: "portal/UpdateVendorPhoto?gvdrid=" + gvdrid + "&panno=" + panno,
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function delvndrprfyl(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteVendorProfilesSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

$(function() {

	$(document).on('change', '.getroombasflorblk', function() {
		const blockid = $('#blockname').val();
		const floid = $('#floorname').val();
		// Reset dependent dropdown
		$('#room')
			.empty()
			.append('<option value="">Loading...</option>');


		if (!blockid) return;

		// fetch dependent data
		$.ajax({
			url: 'portal/GetRoomBasedBlkFloor',
			type: 'GET',
			dataType: 'json',
			data: {
				blockid: blockid,
				floid: floid
			},
			success: function(data) {

				const $class = $('#room');
				$class.empty()
					.append('<option value="">Select Room</option>');

				$.each(data, function(_, cls) {
					$class.append(
						`<option value="${cls.romid}">${cls.roomnumber} -- ${cls.roompurpose}</option>`
					);
				});

			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});

});

$(document).ready(function() {
	$(document).off("click", "#quoteregister").on("click", "#quoteregister", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotationregister" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	$(document).off("click", "#quoteregisteruser").on("click", "#quoteregisteruser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotationregisteruser" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function getquoteno() {
	$(document).ready(function() {
		$('#gquoteno, .gquoteno').find('input').remove();
		$('#gquoteno, .gquoteno').find('label').remove();
		$('.gquoteno').remove();
		let staffcatidg = $('#stucate').val();
		$.ajax({
			method: 'POST',
			url: "GetQuoteNo",
			data: { stucatid: staffcatidg },
			dataType: 'json',

			success: function(json) {

				var info1 = json.data;
				//console.log(info1);
				$.each(info1, function(index, element) {
					$('#gquoteno').val(element.studentcodevalue);
				});
			},
			async: false,
			global: false,
			error: function() {
				$('#loader').hide();
				$('#stucate').after('<input type="text" disabled="disabled" value="No Value"/>');
			}
		});
	});
}

$(document)
	.off('change', '.getquotenoincr')
	.on('change', '.getquotenoincr', function(e) {
		e.preventDefault();
		const deptid = $('#deptvalue').val();
		// Reset dependent dropdown
		$('#gquoteno').val('Loading');
		if (!deptid) return;
		// fetch dependent data
		$.ajax({
			url: 'portal/GetQuoteNo',
			type: 'GET',
			dataType: 'json',
			data: {
				deptid: deptid
			},
			success: function(data) {
				$('#gquoteno').val(data.quotationno);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});

function addquotationfile() {
	var fd = new FormData();

	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	var acadid = $('#acayr').val();
	let depid = $('#deptvalue').val();
	let datevalue = $('#datevalue').val();
	let quotano = $('#gquoteno').val();
	let romid = $('#room').val();
	let totalamount = $('#totalamount').val();
	let description = $('#description').val();
	if (quotano === 'null' || quotano === '' || quotano === null) {
		$('#deptvalue').addClass('green-border');
		alert("Refresh the page and try again...!");
		return false;
	}
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattachment').addClass('green-border');
		return false;
	}
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	$('.green-border').removeClass('green-border');
	const checks = [
		{ val: datevalue, id: '#datevalue', msg: 'Select the appropriate date value' },
		{ val: acadid, id: '#acayr', msg: 'Select appropriate academic year' },
		{ val: depid, id: '#deptvalue', msg: 'Select appropriate Department' },
		{ val: romid, id: '#room', msg: 'Select appropriate values or check block and concern floors' },
		{ val: totalamount, id: '#totalamount', msg: 'Enter appropriate amount' },
		{ val: description, id: '#description', msg: 'Enter the appropriate description' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);
			return false;
		}
	}
	// === If validations pass ===
	$('#datevalue,#acayr, #deptvalue, #room,#totalamount, #description').removeClass('green-border');
	$.ajax({
		url: "AddQuotationRegisterValues?acadid=" + acadid + "&quotano=" + quotano + "&depid=" + depid + "&datevalue=" + datevalue + "&romid=" + romid + "&totalamount=" + totalamount + "&description=" + description,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function addquotationfileuser() {
	var fd = new FormData();
	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	let datevalue = $('#datevalue').val();
	let quotano = $('#gquoteno').val();
	let romid = $('#room').val();
	let totalamount = $('#totalamount').val();
	let description = $('#description').val();
	if (quotano === 'null' || quotano === '' || quotano === null) {
		$('#deptvalue').addClass('green-border');
		alert("Refresh the page and try again...!");
		return false;
	}
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattachment').addClass('green-border');
		return false;
	}
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	$('.green-border').removeClass('green-border');
	const checks = [
		{ val: datevalue, id: '#datevalue', msg: 'Select the appropriate date value' },
		{ val: romid, id: '#room', msg: 'Select appropriate values or check block and concern floors' },
		{ val: totalamount, id: '#totalamount', msg: 'Enter appropriate amount' },
		{ val: description, id: '#description', msg: 'Enter the appropriate description' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);
			return false;
		}
	}
	// === If validations pass ===
	$('#datevalue, #room,#totalamount, #description').removeClass('green-border');
	$.ajax({
		url: "AddQuotationRegisterValuesUser?&quotano=" + quotano + "&datevalue=" + datevalue + "&romid=" + romid + "&totalamount=" + totalamount + "&description=" + description,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function updatequotano(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatequotano", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function changethestatus(value) {
	if (confirm("Are you sure?, Do you want to do?")) {
		var staqureid = value;
		$.ajax({
			url: "portal/UpdateQuotationStatus",
			type: "POST",
			data: {
				getqureid: staqureid
			},
			success: function(data) {
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function changetherequeststatus(value, setstatus) {
	if (confirm("Are you sure?, Do you want to do?")) {
		var staqureid = value;
		$.ajax({
			url: "portal/UpdateRequestQuotationStatus",
			type: "POST",
			data: {
				getqureid: staqureid,
				getsetstatus: setstatus
			},
			success: function(data) {
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function changetherequeststatus(value, setstatus) {
	if (confirm("Are you sure?, Do you want to do?")) {
		var staqureid = value;
		$.ajax({
			url: "portal/UpdateRequestQuotationStatus",
			type: "POST",
			data: {
				getqureid: staqureid,
				getsetstatus: setstatus
			},
			success: function(data) {
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function changetherequeststatususer(value, setstatus) {
	if (confirm("Are you sure?, Do you want to do?")) {
		var staqureid = value;
		$.ajax({
			url: "portal/UpdateRequestQuotationStatusUser",
			type: "POST",
			data: {
				getqureid: staqureid,
				getsetstatus: setstatus
			},
			success: function(data) {
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function updatequotanouser(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "updatequotanouser",
			upacaid: depid
		},
		success: function(data) {
			//console.log("AJAX Response:", data);
			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getupdquoteno() {
	let qureid = $("#udepid").val();
	let datevalue = $("#udatevalue").val();
	let totalamount = $("#utotamtv").val()
		.replace(/^Rs\.?\s*/, "")
		.replace(/,/g, "");
	let description = $("#udescription").val();
	if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		alert("Refresh the page and try again");
	}
	else if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		$('#udatevalue').addClass('green-border');
		alert("Enter the date value ");
	}
	else if (totalamount === 'null' || totalamount === '' || totalamount === null || totalamount === 0.0) {
		$('#udatevalue').removeClass('green-border');
		$('#utotamtv').addClass('green-border');
		alert("Enter total amount");
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#udatevalue').removeClass('green-border');
		$('#utotamtv').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else {
		dataString1 = "vqureid=" + qureid + "&datevalue=" + datevalue + "&totalamount=" + totalamount + "&description=" + description,
			$.ajax({
				type: "POST",
				url: "portal/UpdateQuotationRegisterSettings",
				async: true,
				data: dataString1,
				success: function(data) {
					isFormValid1 = data;

					$('.content-wrapper').html(data);
					$('html, body').animate({
						scrollTop: $el.offset().top - 100 // adjust offset for header
					}, 400);
				},
				error: function(xhr, status, error) {
					if (xhr.status === 403) {
						alert("Security Error: You are not authorized.");
					} else {
						alert("An unexpected error occurred. Please try again.");
					}
				}
			});
	}
}

function getupdquotenouser() {
	let qureid = $("#udepid").val();
	let datevalue = $("#udatevalue").val();
	let totalamount = $("#utotamtv").val()
		.replace(/^Rs\.?\s*/, "")
		.replace(/,/g, "");
	let description = $("#udescription").val();
	if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		alert("Refresh the page and try again");
	}
	else if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		$('#udatevalue').addClass('green-border');
		alert("Enter the date value ");
	}
	else if (totalamount === 'null' || totalamount === '' || totalamount === null || totalamount === 0.0) {
		$('#udatevalue').removeClass('green-border');
		$('#utotamtv').addClass('green-border');
		alert("Enter total amount");
	}
	else if (description === 'null' || description === '' || description === null || description === 0) {
		$('#udatevalue').removeClass('green-border');
		$('#utotamtv').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else {
		dataString1 = "vqureid=" + qureid + "&datevalue=" + datevalue + "&totalamount=" + totalamount + "&description=" + description,
			$.ajax({
				type: "POST",
				url: "portal/UpdateQuotationRegisterSettingsUser",
				async: true,
				data: dataString1,
				success: function(data) {
					isFormValid1 = data;
					$('.content-wrapper').html(data);
				},
				error: function(xhr, status, error) {
					if (xhr.status === 403) {
						alert("Security Error: You are not authorized.");
					} else {
						alert("An unexpected error occurred. Please try again.");
					}
				}
			});
	}
}

function delquoregstr(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteQuotationRegisterSettings",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function delquoregstruser(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteQuotationRegisterSettingsUser",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}


function updatquoteattach(value) {

	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatequoateattach", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updatquoteattachuser(value) {

	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatequoateattachuser", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updatequoatefile() {

	let qureid = $('#udepid').val();
	var fd = new FormData();

	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');

		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}

	$.ajax({
		url: "UpdateQuoteAttachFile?qureid=" + qureid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,

		success: function(data) {

			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {

			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function updatequoatefileuser() {
	let qureid = $('#udepid').val();
	var fd = new FormData();
	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');
		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}
	$.ajax({
		url: "UpdateQuoteAttachFileUser?qureid=" + qureid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

$(document).on("click", ".view-pdf-btn", function(e) {
	e.preventDefault();
	var depcode = $(this).data("depcode");
	var fileName = $(this).data("file");
	var pdfUrl = contextPathValue
		+ "/QuotationRequirementFileDelivery"
		+ "?depcode=" + encodeURIComponent(depcode)
		+ "&file=" + encodeURIComponent(fileName);
	//console.log(pdfUrl);
	$("#pdfFrame").attr("src", pdfUrl);
	$("#pdfModal").modal("show");
});

function getacaddepdetails() {
	let acayearid = $('#tacayr').val();
	let depid = $('#tgetdept').val();
	// Runs if either acayearid OR depid has a value
	if (acayearid || depid) {
		//console.log("Proceeding with available filters...");
		// Put your AJAX or data loading function here
	} else {
		alert("Please select at least one filter to proceed.");
	}
	$.ajax({
		url: "GetRequirmentFileDetails",
		type: "GET",
		data: {
			gacadid: acayearid,
			gdepid: depid
		},
		success: function(html) {
			//  Replace ALL existing rows
			$("#tbodyid").html(html);
		},
		error: function() {
			alert("Error loading details");
		}
	});
}

function loadallacaddept() {
	$.ajax({
		url: "GetRequirmentFileDetails",
		type: "GET",
		success: function(html) {
			$("#tbodyid").html(html);
		}
	});
}

function downquotereport() {
	$.ajax({
		url: "GenerateQuotationReport",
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
			link.download = "Quotation_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			//console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

function downquotereportuser() {
	$.ajax({
		url: "GenerateQuotationReportUser",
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
			link.download = "Quotation_Report.pdf";
			// Append, programmatically click, and clean up the DOM element
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);
		},
		error: function(xhr, status, error) {
			//console.error("Error details: ", error);
			alert("Failed to generate report.");
		}
	});
}

function vendorprofiledown() {
	//console.log("Button clicked!"); // Check if this logs

	// Debug contextPath
	if (typeof contextPath !== 'undefined') {

		//console.log("URL:", contextPath + '/VendorProfileExcel');
		window.location.href = contextPath + '/VendorProfileExcel';
	} else {
		console.error("contextPath is not defined!");
	}
}

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#quoteprep").on("click", "#quoteprep", function(e) {
		e.preventDefault();

		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotepreparation" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#quoteprepuser").on("click", "#quoteprepuser", function(e) {
		e.preventDefault();

		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotepreparationuser" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {

	$(document).off("click", "#requestforapproval").on("click", "#requestforapproval", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "requestforapproval" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#requestedquotation").on("click", "#requestedquotation", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "requestedquotation" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function changesomevalue() {
	$('#selected-display').hide();
	$('#sel-img').hide();
	$('#itemNameInput').val('');
	$('#totamt').val("0");
	$('#ratevalue').val("0");
	$('#stockvalue').val("");
}
function clearrateandtotamount() {
	$('#totamt').val("0");
	$('#ratevalue').val("0");
}
function dchecktotalamount(amount) {
	let gramvalue;
	let calculations;
	let finalstockvalue;
	let itemid = $('#hidden-itemid').val();
	let stockValue = $('#stockvalue').val();
	let unit = $('#unitLabel').text();
	let finalunitvalue = stockValue + ' ' + unit;
	let rate = $('#ratevalue').val();

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [

		{ val: itemid, id: '#radiobutton', msg: 'Select appropriate Item' },
		{ val: stockValue, id: '#stockvalue', msg: 'Enter valid stock unit with quantity' },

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
			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#radiobutton, #stockvalue, #ratevalue').removeClass('green-border');
	let convertstockvalue = parseFloat(stockValue);
	let amountval = parseFloat(amount);

	if (unit === 'gms') {
		gramvalue = (convertstockvalue / 1000).toFixed(3);
		calculations = gramvalue * amountval;
	}
	else {
		calculations = convertstockvalue * amountval;
	}
	finalstockvalue = calculations;
	let ratevalue = parseFloat(rate);
	// $('#totamt').val(calculations);

	if (ratevalue === 0.0 || rate === null || rate === "") {
		$('#totamt').val("0");
	}
	else {
		$('#totamt').val(calculations.toFixed(2));
	}
}

$(document).ready(function() {
	// Targets the specific ID on mouse entering and leaving
	$('#sel-img').on('mouseenter', function() {
		$(this).addClass('zoom-active');
	}).on('mouseleave', function() {
		$(this).removeClass('zoom-active');
	});
});

$(document)
	.off('click', '.autocomplete-item')
	.on('click', '.autocomplete-item', function() {
		let depid = $('#tgetdept').val();
		let itemid = $('#hidden-itemid').val();
		$.ajax({
			url: 'portal/GetGenItemProperDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				depid: depid,
				giadpid: itemid
			},
			success: function(data) {
				var html = '<table class="table table-bordered">';
				html += '<thead><tr><th width="35%">property</th><th>Value</th></tr></thead><tbody>';

				$.each(data, function(index, item) {

					html += `<tr>
					            <td>${item.propertyname}</td>
					            <td>
					                <input type="text"
					                       class="form-control propertyValue"
					                       data-prosid="${item.prosid}"
					                       data-gitpid="${item.gitpid}">
					            </td>
					        </tr>`;
				});

				html += '</tbody></table>';
				$("#propertyContainer").html(html);
				loademptyproperty(itemid, depid);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});

function loademptyproperty(itemidvalue, depid) {
	console.log("generated item value " + itemidvalue);
	$.ajax({
		url: 'portal/GetEmptyGenItemProperDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			genitemid: itemidvalue,
			gdepid: depid
		},
		success: function(data) {
			var html = '<table class="table table-bordered">';
			html += '<thead><tr><th width="35%">property</th><th>Value</th></tr></thead><tbody>';

			$.each(data, function(index, item) {

				html += `<tr>
							            <td>${item.propertyname}</td>
							            <td>
							                <input type="text"
							                       class="form-control newpropertyValue"
							                       data-newprosid="${item.prosid}"
							                       data-newgitpid="${item.gitpid}">
							            </td>
							        </tr>`;
			});

			html += '</tbody></table>';
			$("#newPropertyContainer").html(html);

		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});

}

function addquoteprep() {
	let acadid = $('#acayr').val();
	let depid = $('#tgetdept').val();
	let iadpid = $('#hidden-itemid').val();
	let stockQty = $.trim($('#stockvalue').val() || '');
	let stockUnit = $.trim($('#unitLabel').text() || '');
	let unitprice = $.trim($('#ratevalue').val() || '');
	let totamt = $.trim($('#totamt').val() || '');
	$('#acayr, #tgetdept, #itemNameInput, #stockvalue, #ratevalue, .propertyValue')
		.removeClass('green-border');
	if (!acadid || acadid === 'null' || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#acayr')
			.addClass('green-border')
			.focus();
		return false;
	}
	if (!depid || depid === 'null' || depid === '0') {
		alert("Select appropriate Department");
		$('#tgetdept')
			.addClass('green-border')
			.focus();
		return false;
	}
	if (!iadpid || iadpid === 'null' || iadpid === '0') {
		alert("Select or Enter appropriate Item");
		$('#itemNameInput')
			.addClass('green-border')
			.focus();
		return false;
	}
	if (!stockQty ||
		stockQty.toLowerCase() === 'null' ||
		!$.isNumeric(stockQty) ||
		parseFloat(stockQty) <= 0) {
		alert("Enter the total quantity");
		$('#stockvalue')
			.addClass('green-border')
			.focus();
		return false;
	}

	if (!stockUnit ||
		stockUnit.toLowerCase() === 'null') {
		alert("Select appropriate quantity unit");
		$('#stockvalue')
			.addClass('green-border')
			.focus();
		return false;
	}

	if (!unitprice ||
		!$.isNumeric(unitprice) ||
		parseFloat(unitprice) <= 0) {
		alert("Enter how much cost for single unit or pc");
		$('#ratevalue')
			.addClass('green-border')
			.focus();
		return false;
	}

	if (!totamt ||
		!$.isNumeric(totamt) ||
		parseFloat(totamt) <= 0) {

		alert("Check the total quantity and unit price");

		$('#stockvalue, #ratevalue')
			.addClass('green-border');

		return false;
	}
	let appropriatetyList = [];
	let isPropertyValid = true;
	console.log(
		"Property fields found:",
		$('.propertyValue').length
	);
	$(".propertyValue").each(function() {
		let $input = $(this);
		let val = $.trim($input.val() || '');
		let propertyName = $input
			.closest('tr')
			.find('td:first')
			.text()
			.trim();
		if (!val || val.toLowerCase() === 'null') {
			alert("Please enter a value for " + propertyName);
			$input
				.addClass('green-border')
				.focus();

			isPropertyValid = false;

			return false;
		}

		let prosid = $input.attr('data-prosid');
		let gitpid = $input.attr('data-gitpid');
		console.log("Property:", {
			propertyName: propertyName,
			prosid: prosid,
			gitpid: gitpid,
			value: val
		});

		if (!prosid ||
			prosid === 'null' ||
			!gitpid ||
			gitpid === 'null') {

			console.error(
				"Invalid property IDs:",
				{
					propertyName: propertyName,
					prosid: prosid,
					gitpid: gitpid
				}
			);
			alert(
				"Invalid property configuration for " +
				propertyName
			);
			$input
				.addClass('green-border')
				.focus();
			isPropertyValid = false;

			return false;
		}

		appropriatetyList.push({
			prosid: prosid,
			gitpid: gitpid,
			value: val
		});
	});
	if (!isPropertyValid) {
		return false;
	}
	if (appropriatetyList.length === 0) {
		alert("The property list table contains no data.");
		return false;
	}

	let requestData = {
		acadid: acadid,
		depid: depid,
		iadpid: iadpid,
		stockUnit: stockUnit,
		stockQty: stockQty,
		unitprice: unitprice,
		totamt: totamt,
		appropriatetyList:
			appropriatetyList
	};
	console.log(
		"Add Quotation Preparation Request:",
		requestData
	);
	console.log(
		"JSON:",
		JSON.stringify(requestData)
	);
	$.ajax({
		type: "POST",
		url: "portal/AddQuotationPreparation",
		contentType:
			"application/json; charset=utf-8",
		dataType: "html",
		data:
			JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper')
				.html(data);
			$('html, body').animate({
				scrollTop:
					$('.content-wrapper')
						.offset()
						.top - 100
			}, 400);
		},
		error: function(
			xhr,
			status,
			error
		) {
			console.error("AddQuotationPreparation Error:", xhr.responseText);

			console.error(
				"Status:",
				status
			);

			console.error(
				"Error:",
				error
			);
			if (xhr.status === 403) {
				alert(
					"Security Error: You are not authorized."
				);
			} else {
				alert(
					"An unexpected error occurred. Please try again."
				);
			}
		}
	});
	return false;
}

function addquoteprepuser() {
	let acadid = $('#acayr').val();
	let depid = $('#tgetdept').val();
	let iadpid = $('#hidden-itemid').val();
	let stockQty = $.trim($('#stockvalue').val() || '');
	let stockUnit = $.trim($('#unitLabel').text() || '');
	let unitprice = $.trim($('#ratevalue').val() || '');
	let totamt = $.trim($('#totamt').val() || '');
	$('#acayr, #tgetdept, #itemNameInput, #stockvalue, #ratevalue, .propertyValue')
		.removeClass('green-border');
	if (!acadid || acadid === 'null' || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#acayr')
			.addClass('green-border')
			.focus();
		return false;
	}
	if (!depid || depid === 'null' || depid === '0') {
		alert("Select appropriate Department");
		$('#tgetdept')
			.addClass('green-border')
			.focus();
		return false;
	}
	if (!iadpid || iadpid === 'null' || iadpid === '0') {
		alert("Select or Enter appropriate Item");
		$('#itemNameInput')
			.addClass('green-border')
			.focus();
		return false;
	}
	if (!stockQty ||
		stockQty.toLowerCase() === 'null' ||
		!$.isNumeric(stockQty) ||
		parseFloat(stockQty) <= 0) {
		alert("Enter the total quantity");
		$('#stockvalue')
			.addClass('green-border')
			.focus();
		return false;
	}

	if (!stockUnit ||
		stockUnit.toLowerCase() === 'null') {
		alert("Select appropriate quantity unit");
		$('#stockvalue')
			.addClass('green-border')
			.focus();
		return false;
	}

	if (!unitprice ||
		!$.isNumeric(unitprice) ||
		parseFloat(unitprice) <= 0) {
		alert("Enter how much cost for single unit or pc");
		$('#ratevalue')
			.addClass('green-border')
			.focus();
		return false;
	}

	if (!totamt ||
		!$.isNumeric(totamt) ||
		parseFloat(totamt) <= 0) {

		alert("Check the total quantity and unit price");

		$('#stockvalue, #ratevalue')
			.addClass('green-border');

		return false;
	}
	let appropriatetyList = [];
	let isPropertyValid = true;

	$(".propertyValue").each(function() {
		let $input = $(this);
		let val = $.trim($input.val() || '');
		let propertyName = $input
			.closest('tr')
			.find('td:first')
			.text()
			.trim();
		if (!val || val.toLowerCase() === 'null') {
			alert("Please enter a value for " + propertyName);
			$input
				.addClass('green-border')
				.focus();

			isPropertyValid = false;

			return false;
		}
		let prosid = $input.attr('data-prosid');
		let gitpid = $input.attr('data-gitpid');
		if (!prosid ||
			prosid === 'null' ||
			!gitpid ||
			gitpid === 'null') {
			alert(
				"Invalid property configuration for " +
				propertyName
			);
			$input
				.addClass('green-border')
				.focus();
			isPropertyValid = false;

			return false;
		}

		appropriatetyList.push({
			prosid: prosid,
			gitpid: gitpid,
			value: val
		});
	});
	if (!isPropertyValid) {
		return false;
	}
	if (appropriatetyList.length === 0) {
		alert("The property list table contains no data.");
		return false;
	}
	let requestData = {
		acadid: acadid,
		depid: depid,
		iadpid: iadpid,
		stockUnit: stockUnit,
		stockQty: stockQty,
		unitprice: unitprice,
		totamt: totamt,
		appropriatetyList:
			appropriatetyList
	};
	$.ajax({
		type: "POST",
		url: "portal/AddQuotationPreparationUser",
		contentType:
			"application/json; charset=utf-8",
		dataType: "html",
		data:
			JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper')
				.html(data);
			$('html, body').animate({
				scrollTop:
					$('.content-wrapper')
						.offset()
						.top - 100
			}, 400);
		},
		error: function(
			xhr,
			status,
			error
		) {

			if (xhr.status === 403) {
				alert(
					"Security Error: You are not authorized."
				);
			} else {
				alert(
					"An unexpected error occurred. Please try again."
				);
			}
		}
	});
	return false;
}

function shortupitemdeta(btn) {

	var tr = $(btn).closest("tr");
	if (tr.hasClass("editing")) {
		return;
	}
	tr.addClass("editing");
	var qtyTd = tr.find(".gqty");
	var priceTd = tr.find(".gprice");
	var amountTd = tr.find(".gamount");

	// Save original values
	tr.data("qty", qtyTd.html());
	tr.data("price", priceTd.html());
	tr.data("amount", amountTd.html());
	tr.data("action", $(btn).parent().html());

	// Save Primary Key
	var qupre = $(btn).attr("id");
	tr.data("qupre", qupre);

	// Quantity
	var qtyText = $.trim(qtyTd.text());

	var arr = qtyText.split(" ");

	var qty = arr[0];
	var unit = arr.slice(1).join(" ");

	tr.data("unit", unit);

	// Price
	var price = priceTd.text()
		.replace("Rs.", "")
		.replace(/,/g, "")
		.trim();

	qtyTd.html(
		"<input type='number' class='form-control form-control-sm qtyBox' style='width:70px;display:inline-block' value='" + qty + "'> " + unit
	);

	priceTd.html(
		"<input type='number' step='0.01' class='form-control form-control-sm priceBox' style='width:90px' value='" + price + "'>"
	);

	function calculate() {

		var q = parseFloat(tr.find(".qtyBox").val()) || 0;
		var p = parseFloat(tr.find(".priceBox").val()) || 0;

		var calcQty = q;

		if (unit.toLowerCase() == "gms" || unit.toLowerCase() == "gm") {
			calcQty = q / 1000;
		}

		var total = calcQty * p;

		amountTd.html("<b>Rs." + total.toFixed(2) + "</b>");
	}

	tr.off("keyup change", ".qtyBox,.priceBox");

	tr.on("keyup change", ".qtyBox,.priceBox", calculate);

	calculate();

	$(btn).parent().html(
		'<button class="btn btn-success btn-xxs mr-1" id="' + qupre + '" onclick="itemsaveRow(this)">' +
		'<i class="fas fa-save"></i></button>' +

		'<button class="btn btn-secondary btn-xxs" onclick="itemcancelRow(this)">' +
		'<i class="fas fa-times"></i></button>'
	);

}

function shortupitemdetauser(btn) {
	var tr = $(btn).closest("tr");
	if (tr.hasClass("editing")) {
		return;
	}
	tr.addClass("editing");
	var qtyTd = tr.find(".gqty");
	var priceTd = tr.find(".gprice");
	var amountTd = tr.find(".gamount");

	// Save original values
	tr.data("qty", qtyTd.html());
	tr.data("price", priceTd.html());
	tr.data("amount", amountTd.html());
	tr.data("action", $(btn).parent().html());
	// Save Primary Key
	var qupre = $(btn).attr("id");
	tr.data("qupre", qupre);
	// Quantity
	var qtyText = $.trim(qtyTd.text());
	var arr = qtyText.split(" ");
	var qty = arr[0];
	var unit = arr.slice(1).join(" ");
	tr.data("unit", unit);
	// Price
	var price = priceTd.text()
		.replace("Rs.", "")
		.replace(/,/g, "")
		.trim();
	qtyTd.html(
		"<input type='number' class='form-control form-control-sm qtyBox' style='width:70px;display:inline-block' value='" + qty + "'> " + unit
	);

	priceTd.html(
		"<input type='number' step='0.01' class='form-control form-control-sm priceBox' style='width:90px' value='" + price + "'>"
	);

	function calculate() {

		var q = parseFloat(tr.find(".qtyBox").val()) || 0;
		var p = parseFloat(tr.find(".priceBox").val()) || 0;

		var calcQty = q;

		if (unit.toLowerCase() == "gms" || unit.toLowerCase() == "gm") {
			calcQty = q / 1000;
		}

		var total = calcQty * p;

		amountTd.html("<b>Rs." + total.toFixed(2) + "</b>");
	}

	tr.off("keyup change", ".qtyBox,.priceBox");

	tr.on("keyup change", ".qtyBox,.priceBox", calculate);

	calculate();

	$(btn).parent().html(
		'<button class="btn btn-success btn-xxs mr-1" id="' + qupre + '" onclick="itemsaveRowuser(this)">' +
		'<i class="fas fa-save"></i></button>' +

		'<button class="btn btn-secondary btn-xxs" onclick="itemcancelRow(this)">' +
		'<i class="fas fa-times"></i></button>'
	);

}

function itemcancelRow(btn) {
	var tr = $(btn).closest("tr");
	tr.find(".gqty").html(tr.data("qty"));
	tr.find(".gprice").html(tr.data("price"));
	tr.find(".gamount").html(tr.data("amount"));
	$(btn).parent().html(tr.data("action"));
	tr.removeClass("editing");
}

function itemsaveRow(btn) {
	var tr = $(btn).closest("tr");
	var qupre = tr.data("qupre");   // Primary Key
	var unit = tr.data("unit");     // gms, nos, kg...
	var qty = parseFloat(tr.find(".qtyBox").val()) || 0;
	var price = parseFloat(tr.find(".priceBox").val()) || 0;
	// Save quantity exactly as entered
	var totalQty = qty + " " + unit;
	// Quantity used only for calculation
	var calcQty = qty;
	if (unit.toLowerCase() == "gms" || unit.toLowerCase() == "gm") {
		calcQty = qty / 1000;
	}
	var amount = calcQty * price;
	$.ajax({
		type: "POST",
		url: "portal/UpdateQuotationPreparationItem",
		data: {
			qupre: qupre,
			totalquantity: totalQty,
			unitprice: price,
			totalamount: amount
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function() {
			alert("Unable to update.");
		}
	});
}

function itemsaveRowuser(btn) {
	var tr = $(btn).closest("tr");
	var qupre = tr.data("qupre");   // Primary Key
	var unit = tr.data("unit");     // gms, nos, kg...
	var qty = parseFloat(tr.find(".qtyBox").val()) || 0;
	var price = parseFloat(tr.find(".priceBox").val()) || 0;
	// Save quantity exactly as entered
	var totalQty = qty + " " + unit;
	// Quantity used only for calculation
	var calcQty = qty;
	if (unit.toLowerCase() == "gms" || unit.toLowerCase() == "gm") {
		calcQty = qty / 1000;
	}
	var amount = calcQty * price;
	$.ajax({
		type: "POST",
		url: "portal/UpdateQuotationPreparationItemUser",
		data: {
			qupre: qupre,
			totalquantity: totalQty,
			unitprice: price,
			totalamount: amount
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function() {
			alert("Unable to update.");
		}
	});
}

function updaquoteprepspeci(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatequotaprepdetails", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			//console.log("AJAX Response:", data);
			$("#updatedeptmodalbodycontent").html(data);
			//initializeStatusFieldBehavior();

			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updaquoteprepspeciuser(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "updatequotaprepdetailsuser",
			upacaid: depid
		}, success: function(data) {
			$("#updatedeptmodalbodycontent").html(data);
			$('#updateacademicyear-modal').modal('show');
		}, error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function getgenitempropupdate() {
	var qupripid = [];
	var propvalue = [];
	$("input[name='qupripid']").each(function() {
		qupripid.push($(this).val());
	});
	$("input[name='propvalue']").each(function() {
		propvalue.push($(this).val());
	});
	$.ajax({
		type: "POST",
		url: "portal/UpdateQuotationPreparationItemProp",
		traditional: true, // Important for sending arrays
		data: {
			qupripid: qupripid,
			propvalue: propvalue
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred.");
			}
		}
	});
}

function getgenitempropupdateuser() {
	var qupripid = [];
	var propvalue = [];
	$("input[name='qupripid']").each(function() {
		qupripid.push($(this).val());
	});
	$("input[name='propvalue']").each(function() {
		propvalue.push($(this).val());
	});
	$.ajax({
		type: "POST",
		url: "portal/UpdateQuotationPreparationItemPropUser",
		traditional: true, // Important for sending arrays
		data: {
			qupripid: qupripid,
			propvalue: propvalue
		},
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred.");
			}
		}
	});
}

function delquoitemprop(qupre) {
	if (!confirm("Are you sure you want to delete this quotation prepared item?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteQuotationPreparationItem",
		data: {
			qupre: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function delquoitempropuser(qupre) {
	if (!confirm("Are you sure you want to delete this quotation prepared item?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteQuotationPreparationItemUser",
		data: {
			qupre: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function viewgenitempropdetails(value) {
	var qupreid = $(value).data("qupreid");
	var depid = qupreid;
	alert(depid);
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "viewprepareditemdetails", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addquoteitemtoquoteregis() {

	let qureidvalue = $('#qureidvalue').val();
	var selectedItems = [];
	$(".checkvalue:checked").each(function() {
		selectedItems.push($(this).val());
	});
	if (selectedItems.length == 0) {
		alert("Please select at least one item.");
		return;
	}
	alert("You have selected " + selectedItems.length + " items");
	// Remove error borders from everything before starting validation
	$('#qureidvalue, #checkidvalue').removeClass('green-border');
	// --- Primary Form Fields Validation ---
	if (qureidvalue === 'null' || qureidvalue === '' || qureidvalue === null || qureidvalue === 0) {
		alert("Select appropriate quotation number");
		$('#qureidvalue').addClass('green-border');
		return false;
	}
	else if (selectedItems.length === 0) {
		$('#checkidvalue').addClass('green-border');
		$('#qureidvalue').removeClass('green-border');
		alert("Select appropriate items to move on concern quotation");
		return false;
	}

	let requestData = {
		qureidvalue: qureidvalue,
		selectedItems: selectedItems
	};
	$.ajax({
		type: "POST",
		url: "portal/AddPrepItemMovedtoQuote",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addquoteitemtoquoteregisuser() {

	let qureidvalue = $('#qureidvalue').val();
	var selectedItems = [];
	$(".checkvalue:checked").each(function() {
		selectedItems.push($(this).val());
	});
	if (selectedItems.length == 0) {
		alert("Please select at least one item.");
		return;
	}
	alert("You have selected " + selectedItems.length + " items");
	// Remove error borders from everything before starting validation
	$('#qureidvalue, #checkidvalue').removeClass('green-border');
	// --- Primary Form Fields Validation ---
	if (qureidvalue === 'null' || qureidvalue === '' || qureidvalue === null || qureidvalue === 0) {
		alert("Select appropriate quotation number");
		$('#qureidvalue').addClass('green-border');
		return false;
	}
	else if (selectedItems.length === 0) {
		$('#checkidvalue').addClass('green-border');
		$('#qureidvalue').removeClass('green-border');
		alert("Select appropriate items to move on concern quotation");
		return false;
	}

	let requestData = {
		qureidvalue: qureidvalue,
		selectedItems: selectedItems
	};
	$.ajax({
		type: "POST",
		url: "portal/AddPrepItemMovedtoQuoteUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function downpdfquotprep() {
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

function viewprepquotelist() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "prepquotedetails",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function viewprepquotelistuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "prepquotedetailsuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function prevofquoteprep(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "quoteprepareditemview",
			upacaid: depid
		},
		success: function(data) {
			$("#updateusercontent").empty();
			$("#updateusercontent").append(data);
			$("#viewquotationprep-modal").modal("show");
		},
		error: function(xhr, status, error) {
			console.log("AJAX Error");
			console.log("Status :", status);
			console.log("Error :", error);
			//console.log("Response :", xhr.responseText);
		}
	});
}

function delalreadyprepitem(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		let qupreid = id;
		$.ajax({
			type: "POST",
			url: "portal/DeleteAlrPrepQuoteItemDetails",
			traditional: true, // Important for sending arrays
			data: {
				qupreid: qupreid,
			},
			success: function(data) {
				/*$('.content-wrapper').html(data);*/
				$('.modal.show').one('hidden.bs.modal', function() {
					$('.content-wrapper').html(data);
				}).modal('hide');
			},
			error: function(xhr) {
				if (xhr.status == 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred.");
				}
			}
		});
	}
	return false;
}

function downindiquotereg(value) {
	let qureid = value;
	$.ajax({
		url: "GeneratePreparedQuotationReport",
		type: "GET",
		data: { qureid: qureid }, // No date parameters are needed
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
			link.download = "Prepared_Quotation_Report.pdf";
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

function getquoteindividetails() {
	let acayearid = $('#tacayr').val();
	let depid = $('#tgetdept').val();
	// Runs if either acayearid OR depid has a value
	if (acayearid || depid) {
		//console.log("Proceeding with available filters...");
		// Put your AJAX or data loading function here
	} else {
		alert("Please select at least one filter to proceed.");
	}
	$.ajax({
		url: "GetQuotationRegisterInfoDetails",
		type: "GET",
		data: {
			gacadid: acayearid,
			gdepid: depid
		},
		success: function(html) {
			//  Replace ALL existing rows
			$("#tbodyid").html(html);
		},
		error: function() {
			alert("Error loading details");
		}
	});
}

function loadallquotedetails() {
	$.ajax({
		url: "GetQuotationRegisterInfoDetails",
		type: "GET",
		success: function(html) {
			$("#tbodyid").html(html);
		}
	});
}

$(document).ready(function() {
	$('#downprepquoteexcel').click(function() {
		window.location.href = contextPath + '/portal/PrepQuoteExcel';
	});
});

$(document).ready(function() {
	$('#downprepquoteexceluser').click(function() {
		window.location.href = contextPath + '/portal/PrepQuoteExcelUser';
	});
});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#pricelistprep").on("click", "#pricelistprep", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotepricelistprep" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#pricelistprepuser").on("click", "#pricelistprepuser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotepricelistprepuser" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document)
	.off('change', '.getvendorprofiledetails')
	.on('change', '.getvendorprofiledetails', function(e) {
		e.preventDefault();
		const vendorid = $('#prlvendorlist option:selected').val();
		if (!vendorid) {
			alert("Please select which vendor details you need to enter");
			$('#prlvendorlist').addClass('green-border');
			return;
		}
		$.ajax({
			url: 'portal/VendorIDBasedDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				stockuserid: vendorid
			},
			success: function(data) {
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contactPersonContactno;
				const gstno = data[0].gstno;

				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
								                 class="business-logo"
								                 alt="business-logo" style="width:80px;height:100px;">
								        `);
				$('#businame').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#conpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#plgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);
			},
			error: function() {
				alert("Failed to load Business logo");
			}
		});
	});

$(document)
	.off('change', '.getquoteprepvalue')
	.on('change', '.getquoteprepvalue', function(e) {
		e.preventDefault();
		const qupreid = $('#plqouteno').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#plqouteno').addClass('green-border');
			return;
		}
		$('#plqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');

				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option value="${item.qupreid}">
							${item.genitemname}
							</option>`
					);
				});
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

$(document)
	.off('change', '.getprepgeniteminfo')
	.on('change', '.getprepgeniteminfo', function(e) {
		e.preventDefault();
		const qupreid = $('#plgenitemva option:selected').val();

		if (!qupreid) {
			alert("Please select which vendor details you need to enter");
			$('#plgenitemva').addClass('green-border');
			return;
		}
		$('#plgenitemva').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuotePrepNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqupreid: qupreid
			},
			success: function(data) {
				const photo = data[0].photo || '';
				const specification = data[0].genitemproperty || 'N/A';

				//const totalquantity = data[0].totalquantity|| '0.0';;
				const unitprice = data[0].unitprice || '0.0';;
				const totalamount = data[0].totalamount || '0.0';

				const totalquantity = data[0].totalquantity || '0.0';

				let qtyParts = totalquantity.trim().split(/\s+/);

				let quantity = qtyParts[0];
				let oldUnit = qtyParts[1] || '';

				/*	$('#oldquantity').html(`
						<span class="badge badge-light text-danger font-weight-bold">
							Old Value is = ${quantity} ${oldUnit}
						</span>
					`);
	
					$('#oldquantity').data('oldunit', oldUnit);
					*/

				$('#qouteqtyval').val(`${quantity} ${oldUnit}`);
				$('#oldquantity').data('oldunit', oldUnit);
				$('#qapupri').val(`${unitprice}`);
				$('#qatotamt').val(`${totalamount}`)
				$('#itempva').html(`<img src="GenericItemImageDelivery?file=${photo}"
					class="business-logo"
					alt="business-logo" style="width:80px;height:100px;">`);
				$('#specification').html(`
				    <span class="badge badge-light font-weight-bold w-100 text-left" style="font-size: 16px;">
				        ${specification}
				    </span>
				`);

			},
			error: function() {
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

function clearunitamt() {

	// let oldUnit = $('#oldquantity').data('oldunit');
	let currentUnit = $('#unitLabel').text().trim();

	let getoldunit = $('#qouteqtyval').val();
	let parts = getoldunit.split(/\s+/);


	let oldUnit = parts[1];

	//console.log("Old Unit:", oldUnit);
	//console.log("Current Unit:", currentUnit);

	if (oldUnit && oldUnit.toLowerCase() !== currentUnit.toLowerCase()) {

		alert("Unit should be " + oldUnit.toUpperCase());

		// change prepend back to old unit
		$('#unitLabel').text(oldUnit);

		// select old radio button
		$('input[name="qtyUnit"][value="' + oldUnit + '"]')
			.prop('checked', true);

		$('#stockvalue').val('');

		return false;
	}

	// Same unit
	$('#ntotamt').val("0");
	$('#nratevalue').val("0");
}

$(document)
	.off('change', '.getdepquoteno')
	.on('change', '.getdepquoteno', function(e) {
		e.preventDefault();
		$('#photoget1').html(`<img src=""`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#disper').val("");
		$('#finamt').val("");
		$('#warterm').val("");
		$('#payterm').val("");
		$('#rankvalue').val("");
		$('#stockvalue').val("");
		$('#nratevalue').val("");
		$('#ntotamt').val("");
		$('#qouteqtyval').val("");
		$('#qapupri').val("");
		$('#qatotamt').val("");

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();

		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}

		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');

		$.ajax({
			url: 'portal/DepIDBasedQuoteNoDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid
			},
			success: function(data) {
				$('#plqouteno').empty();
				$('#plqouteno').append('<option value="">Select Quotation Number</option>');
				$.each(data, function(index, item) {
					$('#plqouteno').append(
						`<option value="${item.qureid}">
											${item.quotationno}
											</option>`
					);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
				$('#photoget1').html(`<img src=""`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#disper').val("");
				$('#finamt').val("");
				$('#warterm').val("");
				$('#payterm').val("");
				$('#rankvalue').val("");
				$('#stockvalue').val("");
				$('#nratevalue').val("");
				$('#ntotamt').val("");
				$('#qouteqtyval').val("");
				$('#qapupri').val("");
				$('#qatotamt').val("");
			}
		});
	});

$(document)
	.off('change', '.getdepquotenouser')
	.on('change', '.getdepquotenouser', function(e) {
		e.preventDefault();
		$('#photoget1').html(`<img src=""`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#disper').val("");
		$('#finamt').val("");
		$('#warterm').val("");
		$('#payterm').val("");
		$('#rankvalue').val("");
		$('#stockvalue').val("");
		$('#nratevalue').val("");
		$('#ntotamt').val("");
		$('#qouteqtyval').val("");
		$('#qapupri').val("");
		$('#qatotamt').val("");

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();

		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}

		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');

		$.ajax({
			url: 'portal/DepIDBasedQuoteNoDetailsUser',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid
			},
			success: function(data) {
				$('#plqouteno').empty();
				$('#plqouteno').append('<option value="">Select Quotation Number</option>');
				$.each(data, function(index, item) {
					$('#plqouteno').append(
						`<option value="${item.qureid}">
												${item.quotationno}
												</option>`
					);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
				$('#photoget1').html(`<img src=""`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#disper').val("");
				$('#finamt').val("");
				$('#warterm').val("");
				$('#payterm').val("");
				$('#rankvalue').val("");
				$('#stockvalue').val("");
				$('#nratevalue').val("");
				$('#ntotamt').val("");
				$('#qouteqtyval').val("");
				$('#qapupri').val("");
				$('#qatotamt').val("");
			}
		});
	});

function getquoteattachfile() {
	$(document).ready(function() {
		var fd = new FormData();
		let filesize = ($("#venpriclist")[0].files[0].size / 1024);
		if (filesize < 2048) {
			fd.append('file', $('#venpriclist')[0].files[0]);
		}
		else {
			alert("PDF File maximum size must be 2 MB");
			$("#venpriclist").val("");
			return false;
		}
	});
}

function chkventotal(amount) {
	let gramvalue;
	let calculations;
	let finalstockvalue;
	let stockValue = $('#stockvalue').val();
	let unit = $('#unitLabel').text();
	let finalunitvalue = stockValue + ' ' + unit;
	let rate = $('#ratevalue').val();

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: stockValue, id: '#stockvalue', msg: 'Enter valid stock unit with quantity' },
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
			return false; // stop validation here
		}
	}
	// === If validations pass ===
	$('#radiobutton, #stockvalue, #ratevalue').removeClass('green-border');
	let convertstockvalue = parseFloat(stockValue);
	let amountval = parseFloat(amount);

	if (unit === 'gms') {
		gramvalue = (convertstockvalue / 1000).toFixed(3);
		calculations = gramvalue * amountval;
	}
	else {
		calculations = convertstockvalue * amountval;
	}
	finalstockvalue = calculations;
	let ratevalue = parseFloat(rate);
	// $('#totamt').val(calculations);

	if (ratevalue === 0.0 || rate === null || rate === "") {
		$('#ntotamt').val("0");
	}
	else {
		$('#ntotamt').val(calculations.toFixed(2));
	}
}

function addpricelist() {

	var fd = new FormData();

	/*
	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}*/

	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let datevalue = $('#datevalue').val();
	let vdrid = $('#prlvendorlist').val();
	let discount = $('#disper').val();
	let finalamt = $('#finamt').val();
	let warrterms = $('#warterm').val();
	let paymentterms = $('#payterm').val();
	let qureid = $('#plqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let techspec = $('#rankvalue').val();
	let stockValue = $('#stockvalue').val();
	let unit = $('#unitLabel').text();
	let finalunitvalue = stockValue + ' ' + unit;
	let mrpvalue = $('#nratevalue').val();
	let totalamount = $('#ntotamt').val();
	let quotano = "";
	let romid = "";
	let description = "";
	$('.green-border').removeClass('green-border');

	// Quotation validation
	if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#plqouteno').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}

	/*// File validation
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattachment').addClass('green-border').focus();
		return false;
	}*/

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';// || Number(v) === 0;
	}

	const checks = [
		{ val: datevalue, id: '#datevalue', msg: 'Select the appropriate date value' },
		{ val: acadid, id: '#pracayr', msg: 'Select appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select appropriate Department' },
		{ val: vdrid, id: '#prlvendorlist', msg: 'Select appropriate Vendor' },
		{ val: discount, id: '#disper', msg: 'Enter discount percentage' },
		{ val: finalamt, id: '#finamt', msg: 'Enter final amount' },
		{ val: warrterms, id: '#warterm', msg: 'Enter warranty terms' },
		{ val: paymentterms, id: '#payterm', msg: 'Enter payment terms' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select quotation item' },
		{ val: techspec, id: '#rankvalue', msg: 'Select technical specification' },
		{ val: stockValue, id: '#stockvalue', msg: 'Enter stock quantity' },
		{ val: mrpvalue, id: '#nratevalue', msg: 'Enter rate/MRP' },
		{ val: totalamount, id: '#ntotamt', msg: 'Enter appropriate amount' },
		{ val: finalunitvalue, id: '#stockvalue', msg: 'Enter stock quantity' }
	];

	for (const check of checks) {
		if (isEmpty(check.val)) {

			alert(check.msg);

			const $el = $(check.id);

			$el.addClass('green-border').focus();

			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);

			return false;
		}
	}

	// Append values to FormData
	fd.append('acadid', acadid);
	fd.append('depid', depid);
	fd.append('datevalue', datevalue);
	fd.append('vdrid', vdrid);
	fd.append('discount', discount);
	fd.append('finalamt', finalamt);
	fd.append('warrterms', warrterms);
	fd.append('paymentterms', paymentterms);
	fd.append('qureid', qureid);
	fd.append('qupreid', qupreid);
	fd.append('techspec', techspec);
	fd.append('stockvalue', finalunitvalue);
	fd.append('mrpvalue', mrpvalue);
	fd.append('totalamount', totalamount);


	// === If validations pass ===
	$('#datevalue,#pracayr,#prltgetdept,#prlvendorlist,#disper,#finamt,#warterm,#payterm,#plqouteno,#plgenitemva,#rankvalue,#stockvalue,#nratevalue,#ntotamt,#qattachment')
		.removeClass('green-border');
	$.ajax({
		url: "AddQuotationPriceList?acadid=" + acadid + "&quotano=" + quotano + "&depid=" + depid + "&datevalue=" + datevalue + "&romid=" + romid + "&totalamount=" + totalamount + "&description=" + description,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function addpricelistuser() {

	var fd = new FormData();
	/*
	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}*/

	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let datevalue = $('#datevalue').val();
	let vdrid = $('#prlvendorlist').val();
	let discount = $('#disper').val();
	let finalamt = $('#finamt').val();
	let warrterms = $('#warterm').val();
	let paymentterms = $('#payterm').val();
	let qureid = $('#plqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let techspec = $('#rankvalue').val();
	let stockValue = $('#stockvalue').val();
	let unit = $('#unitLabel').text();
	let finalunitvalue = stockValue + ' ' + unit;
	let mrpvalue = $('#nratevalue').val();
	let totalamount = $('#ntotamt').val();
	let quotano = "";
	let romid = "";
	let description = "";
	$('.green-border').removeClass('green-border');

	// Quotation validation
	if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#plqouteno').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}

	/*// File validation
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattachment').addClass('green-border').focus();
		return false;
	}*/

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';// || Number(v) === 0;
	}

	const checks = [
		{ val: datevalue, id: '#datevalue', msg: 'Select the appropriate date value' },
		{ val: acadid, id: '#pracayr', msg: 'Select appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select appropriate Department' },
		{ val: vdrid, id: '#prlvendorlist', msg: 'Select appropriate Vendor' },
		{ val: discount, id: '#disper', msg: 'Enter discount percentage' },
		{ val: finalamt, id: '#finamt', msg: 'Enter final amount' },
		{ val: warrterms, id: '#warterm', msg: 'Enter warranty terms' },
		{ val: paymentterms, id: '#payterm', msg: 'Enter payment terms' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select quotation item' },
		{ val: techspec, id: '#rankvalue', msg: 'Select technical specification' },
		{ val: stockValue, id: '#stockvalue', msg: 'Enter stock quantity' },
		{ val: mrpvalue, id: '#nratevalue', msg: 'Enter rate/MRP' },
		{ val: totalamount, id: '#ntotamt', msg: 'Enter appropriate amount' },
		{ val: finalunitvalue, id: '#stockvalue', msg: 'Enter stock quantity' }
	];

	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);

			return false;
		}
	}

	// Append values to FormData
	fd.append('acadid', acadid);
	fd.append('depid', depid);
	fd.append('datevalue', datevalue);
	fd.append('vdrid', vdrid);
	fd.append('discount', discount);
	fd.append('finalamt', finalamt);
	fd.append('warrterms', warrterms);
	fd.append('paymentterms', paymentterms);
	fd.append('qureid', qureid);
	fd.append('qupreid', qupreid);
	fd.append('techspec', techspec);
	fd.append('stockvalue', finalunitvalue);
	fd.append('mrpvalue', mrpvalue);
	fd.append('totalamount', totalamount);

	// === If validations pass ===
	$('#datevalue,#pracayr,#prltgetdept,#prlvendorlist,#disper,#finamt,#warterm,#payterm,#plqouteno,#plgenitemva,#rankvalue,#stockvalue,#nratevalue,#ntotamt,#qattachment')
		.removeClass('green-border');
	$.ajax({
		url: "AddQuotationPriceListUser?acadid=" + acadid + "&quotano=" + quotano + "&depid=" + depid + "&datevalue=" + datevalue + "&romid=" + romid + "&totalamount=" + totalamount + "&description=" + description,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function editquotepricelist() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "editquotepricelistprep",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function editquotepricelistuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "editquotepricelistprepuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.editprepquotevalue')
	.on('change', '.editprepquotevalue', function(e) {
		e.preventDefault();

		$('#photoget1').html(`<img src=""`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#specification').html(`<span class="badge badge-light font-weight-bold w-100 text-left"
			 					   style="font-size: 16px;"></span>`);
		$('#disper').val("");
		$('#finamt').val("");
		$('#warterm').val("");
		$('#payterm').val("");
		$('#rankvalue').val("");
		$('#stockvalue').val("");
		$('#nratevalue').val("");
		$('#ntotamt').val("");
		$('#qouteqtyval').val("");
		$('#qapupri').val("");
		$('#qatotamt').val("");
		const qupreid = $('#plqouteno').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#plqouteno').addClass('green-border');
			return;
		}
		$('#plqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasVendorDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option value="${item.qupreid}">
									${item.genitemname}
									</option>`
					);
				});
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

$(document)
	.off('change', '.getvdrbasprepitemdetls')
	.on('change', '.getvdrbasprepitemdetls', function(e) {
		e.preventDefault();

		$('#photoget1').html(`<img src=""`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);

		const qureid = $('#plqouteno').val();
		const acadid = $('#pracayr').val();
		const depid = $('#prltgetdept').val();
		const vdrid = $('#prlvendorlist').val();
		if (!qureid) {
			alert("Please select quotation number");
			$('#plqouteno').addClass('green-border');
			return;
		}
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!vdrid) {
			alert("Please select Vendor profile");
			$('#prlvendorlist').addClass('green-border');
			return;
		}
		$('#plqouteno').removeClass('green-border');
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prlvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/GetVendorBasPrepItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
				acadid: acadid,
				depid: depid,
				vdrid: vdrid
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contactPersonContactno;
				const gstno = data[0].gstno;

				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
												                 class="business-logo"
												                 alt="business-logo" style="width:80px;height:100px;">
												        `);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);


				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option value="${item.qupreid}">
												${item.genitemname}
												</option>`
					);
				});
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
				$('#photoget1').html(`<img src="" class="business-logo"
						alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
			}
		});
	});

$(document)
	.off('change', '.getprepitmbasquvenpri')
	.on('change', '.getprepitmbasquvenpri', function(e) {
		e.preventDefault();

		$('#stockvalue').val("");
		$('#nratevalue').val("");
		$('#ntotamt').val("");
		$('#disper').val("");
		$('#finamt').val("");
		$('#warterm').val("");
		$('#payterm').val("");
		$('#rankvalue').val("");
		$('#datevalue').val("");
		$('#hiddenqplid').val("");

		const qupreid = $('#plgenitemva option:selected').val();
		const qureid = $('#plqouteno').val();
		const acadid = $('#pracayr').val();
		const depid = $('#prltgetdept').val();
		const vdrid = $('#prlvendorlist').val();
		if (!qureid) {
			alert("Please select quotation number");
			$('#plqouteno').addClass('green-border');
			return;
		}
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!vdrid) {
			alert("Please select Vendor profile");
			$('#prlvendorlist').addClass('green-border');
			return;
		}

		if (!qupreid) {
			alert("Please select which vendor details you need to enter");
			$('#plgenitemva').addClass('green-border');
			return;
		}
		$('#plgenitemva').removeClass('green-border');
		$('#plqouteno').removeClass('green-border');
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prlvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteItemNoBasPriceDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqupreid: qupreid,
				getqureid: qureid,
				acadid: acadid,
				depid: depid,
				vdrid: vdrid
			},
			success: function(data) {
				if (!Array.isArray(data) || data.length === 0) {
					alert("No data found");
					return;
				}
				const photo = data[0].photo || '';
				const specification = data[0].genitemproperty || 'N/A';

				//const totalquantity = data[0].totalquantity|| '0.0';;
				const unitprice = data[0].unitprice || '0.0';;
				const totalamount = data[0].totalamount || '0.0';
				const totalquantity = data[0].totalquantity || '0.0';
				let qtyParts = totalquantity.trim().split(/\s+/);
				let quantity = qtyParts[0];
				let oldUnit = qtyParts[1] || '';
				let oldrank = data[0].techspecs || '';
				//let oldqty = data[0].oldtotquan||'';

				let oldqty = data[0].oldtotquan || '';

				let quantity1 = oldqty.trim().split(/\s+/);
				let qtyvalue = quantity1[0];

				$('#stockvalue').val(qtyvalue);
				//console.log(qtyvalue + " final quantity");

				let oldmrp = data[0].oldmrp || '';
				let oldtotamt = data[0].oldtotamt || '';

				let olddisc = data[0].olddisc || '';
				let oldfinamt = data[0].oldfinamt || '';
				let oldwarr = data[0].oldwarranty || '';
				let payterm = data[0].oldpayterms || '';
				let datevalue = data[0].datevalue || '';
				let qplid = data[0].qplid || '';
				$('#qouteqtyval').val(`${quantity} ${oldUnit}`);

				$('#oldquantity').data('oldunit', oldUnit);
				$('#qapupri').val(`${unitprice}`);
				$('#qatotamt').val(`${totalamount}`)

				$('#itempva').html(`<img src="GenericItemImageDelivery?file=${photo}"
									 class="business-logo"
									 alt="business-logo" style="width:80px;height:100px;">`);

				$('#specification').html(`<span class="badge badge-light font-weight-bold w-100 text-left"
					 style="font-size: 16px;">
					        ${specification}
					    </span>`);

				$('#stockvalue').val(qtyvalue);
				$('#nratevalue').val(oldmrp);
				$('#ntotamt').val(oldtotamt);
				$('#disper').val(olddisc);
				$('#finamt').val(oldfinamt);
				$('#warterm').val(oldwarr);
				$('#payterm').val(payterm);
				$('#rankvalue').val(oldrank);
				$('#datevalue').val(datevalue);
				$('#hiddenqplid').val(qplid);
				$('#oldtotquanvalue').html(`<span class="badge badge-light text-danger font-weight-bold">
						Old Value is = ${qtyvalue}
						</span>`);
				$('#oldmrpvalue').html(`<span class="badge badge-light text-danger font-weight-bold">
							Old Value is = ${oldmrp}
							</span>`);
			},
			error: function() {
				alert("Failed to load item price list");
				$('#stockvalue').val("");
				$('#nratevalue').val("");
				$('#ntotamt').val("");
				$('#disper').val("");
				$('#finamt').val("");
				$('#warterm').val("");
				$('#payterm').val("");
				$('#rankvalue').val("");
				$('#datevalue').val("");
				$('#hiddenqplid').val("");
			}
		});
	});

function updateprepvendrpriclist() {

	let qplid = $('#hiddenqplid').val();
	let datevalue = $('#datevalue').val();
	let quantity = $("#stockvalue").val();
	let unit = $("#unitLabel").text();
	let totalquantity = quantity + " " + unit;
	let mrpvalue = $('#nratevalue').val();
	// Change ID if different
	let discount = $('#disper').val();
	let finalamount = $('#finamt').val();

	let techspecs = $('#rankvalue').val();
	let warrentyterms = $('#warterm').val();
	let paymentterms = $('#payterm').val();


	// Remove previous validation styles
	$('#hiddenqplid, #datevalue, #nratevalue, #stockvalue, #totamt, #disper, #finamt, #rankvalue, #warterm, #payterm')
		.removeClass('green-border');


	// Validation
	if (!qplid || qplid === "0") {
		alert("Invalid Price List selected.");
		$('#hiddenqplid').addClass('green-border');
		return false;
	}

	if (!datevalue) {
		alert("Date is required.");
		$('#datevalue').addClass('green-border');
		return false;
	}

	if (!mrpvalue) {
		alert("MRP Value is required.");
		$('#nratevalue').addClass('green-border');
		return false;
	}

	if (!totalquantity) {
		alert("Total Quantity is required.");
		$('#stockvalue').addClass('green-border');
		return false;
	}
	if (!discount) {
		alert("Discount is required.");
		$('#disper').addClass('green-border');
		return false;
	}

	if (!finalamount) {
		alert("Final Amount is required.");
		$('#finamt').addClass('green-border');
		return false;
	}

	if (!techspecs) {
		alert("Technical Specifications are required.");
		$('#techspecs').addClass('green-border');
		return false;
	}

	if (!warrentyterms) {
		alert("Warranty Terms are required.");
		$('#warterm').addClass('green-border');
		return false;
	}

	if (!paymentterms) {
		alert("Payment Terms are required.");
		$('#payterm').addClass('green-border');
		return false;
	}


	// JSON data matching servlet
	let requestData = {
		stockQty: quantity,
		stockUnit: unit,
		qplid: qplid,
		datevalue: datevalue,
		mrpvalue: mrpvalue,
		totalquantity: totalquantity,
		discount: discount,
		finalamount: finalamount,
		techspecs: techspecs,
		warrentyterms: warrentyterms,
		paymentterms: paymentterms
	};
	$.ajax({
		type: "POST",
		url: "portal/UpdateQuoteVendorPriceList",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updateprepvendrpriclistuser() {

	let qplid = $('#hiddenqplid').val();
	let datevalue = $('#datevalue').val();
	let quantity = $("#stockvalue").val();
	let unit = $("#unitLabel").text();
	let totalquantity = quantity + " " + unit;
	let mrpvalue = $('#nratevalue').val();
	// Change ID if different
	let discount = $('#disper').val();
	let finalamount = $('#finamt').val();

	let techspecs = $('#rankvalue').val();
	let warrentyterms = $('#warterm').val();
	let paymentterms = $('#payterm').val();

	// Remove previous validation styles
	$('#hiddenqplid, #datevalue, #nratevalue, #stockvalue, #totamt, #disper, #finamt, #rankvalue, #warterm, #payterm')
		.removeClass('green-border');

	// Validation
	if (!qplid || qplid === "0") {
		alert("Invalid Price List selected.");
		$('#hiddenqplid').addClass('green-border');
		return false;
	}

	if (!datevalue) {
		alert("Date is required.");
		$('#datevalue').addClass('green-border');
		return false;
	}

	if (!mrpvalue) {
		alert("MRP Value is required.");
		$('#nratevalue').addClass('green-border');
		return false;
	}

	if (!totalquantity) {
		alert("Total Quantity is required.");
		$('#stockvalue').addClass('green-border');
		return false;
	}
	if (!discount) {
		alert("Discount is required.");
		$('#disper').addClass('green-border');
		return false;
	}

	if (!finalamount) {
		alert("Final Amount is required.");
		$('#finamt').addClass('green-border');
		return false;
	}

	if (!techspecs) {
		alert("Technical Specifications are required.");
		$('#techspecs').addClass('green-border');
		return false;
	}

	if (!warrentyterms) {
		alert("Warranty Terms are required.");
		$('#warterm').addClass('green-border');
		return false;
	}

	if (!paymentterms) {
		alert("Payment Terms are required.");
		$('#payterm').addClass('green-border');
		return false;
	}

	// JSON data matching servlet
	let requestData = {
		stockQty: quantity,
		stockUnit: unit,
		qplid: qplid,
		datevalue: datevalue,
		mrpvalue: mrpvalue,
		totalquantity: totalquantity,
		discount: discount,
		finalamount: finalamount,
		techspecs: techspecs,
		warrentyterms: warrentyterms,
		paymentterms: paymentterms
	};
	$.ajax({
		type: "POST",
		url: "portal/UpdateQuoteVendorPriceListUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function vendrprilistupload() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "quotepricelistupload",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function vendrprilistuploaduser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "quotepricelistuploaduser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getdepquotpricltupld')
	.on('change', '.getdepquotpricltupld', function(e) {
		e.preventDefault();
		let rows = "";
		if (rows === "") {
			rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
		}
		$("#tbodyid").html(rows);
		$('#photoget1').html(`<img src=""class="business-logo"
											alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$.ajax({
			url: 'portal/DepIDBasedPriceListDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid
			},
			success: function(data) {
				$('#pllqouteno').empty();
				$('#pllqouteno').append('<option value="">Select Quotation Number</option>');
				$.each(data, function(index, item) {
					$('#pllqouteno').append(
						`<option value="${item.qureid}">${item.quotationno}</option>`);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
			}
		});
	});

$(document)
	.off('change', '.getdepquotpricltuplduser')
	.on('change', '.getdepquotpricltuplduser', function(e) {
		e.preventDefault();
		let rows = "";
		if (rows === "") {
			rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
		}
		$("#tbodyid").html(rows);
		$('#photoget1').html(`<img src=""class="business-logo"
				alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const status = 'approved';
		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$.ajax({
			url: 'portal/DepIDBasedPriceListDetailsUser',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid,
				getstavalue: status
			},
			success: function(data) {
				$('#pllqouteno').empty();
				$('#pllqouteno').append('<option value="">Select Quotation Number</option>');
				$.each(data, function(index, item) {
					$('#pllqouteno').append(`<option value="${item.qureid}">${item.quotationno}</option>`);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
			}
		});
	});

$(document)
	.off('change', '.getvendorlist')
	.on('change', '.getvendorlist', function(e) {
		e.preventDefault();

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();

		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}

		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!qureid) {
			alert("Please select which quotation do you need?");
			$('#pllqouteno').addClass('green-border');
			return;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/QuoteIDBasedVendorDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid,
				qureid: qureid
			},
			success: function(data) {

				$('#prllvendorlist').empty();
				$('#prllvendorlist').append('<option value="">Select Vendor Name</option>');

				$.each(data, function(index, item) {
					$('#prllvendorlist').append(
						`<option value="${item.qplid}"  data-vdrid="${item.vdrid}" >
												${item.businessname}
												</option>`
					);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
			}
		});
	});

$(document)
	.off('change', '.getvdrdetails')
	.on('change', '.getvdrdetails', function(e) {
		e.preventDefault();

		$('#photoget1').html(`<img src=""class="business-logo"
		alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();
		const qplid = $('#prllvendorlist option:selected').val();
		const vdrid = $('#prllvendorlist').find(':selected').data('vdrid');
		if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!qplid) {
			alert("Please select Vendor profile");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		if (!vdrid) {
			alert("Please select Vendor profile or Refresh and try again");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/QuoteIDBasedIndiVendorDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
				acadid: acadid,
				depid: depid,
				qplid: qplid,
				vdrid: vdrid
			},
			success: function(data) {
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contperconta;
				const gstno = data[0].gstno;
				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
														                 class="business-logo"
														                 alt="business-logo" style="width:80px;height:100px;">
														        `);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);
				// Second AJAX
				loadVendorAttachments(qureid, acadid, depid, qplid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
				$('#photoget1').html(`<img src=""class="business-logo"
						alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
			}
		});
	});

$(document)
	.off('change', '.getvdrdetailsuser')
	.on('change', '.getvdrdetailsuser', function(e) {
		e.preventDefault();

		$('#photoget1').html(`<img src=""class="business-logo"
			alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();
		const qplid = $('#prllvendorlist option:selected').val();
		const vdrid = $('#prllvendorlist').find(':selected').data('vdrid');
		const statusvalue = 'approved';
		if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!qplid) {
			alert("Please select Vendor profile");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		if (!vdrid) {
			alert("Please select Vendor profile or Refresh and try again");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/QuoteIDBasedIndiVendorDetailsUser',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
				acadid: acadid,
				depid: depid,
				qplid: qplid,
				vdrid: vdrid,
				gstatusvalue: statusvalue
			},
			success: function(data) {
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contperconta;
				const gstno = data[0].gstno;
				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
										class="business-logo"
										alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);
				// Second AJAX
				loadVendorAttachmentsuser(qureid, acadid, depid, qplid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
				$('#photoget1').html(`<img src=""class="business-logo"
							alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
			}
		});
	});

function loadVendorAttachments(qureid, acadid, depid, qplid) {
	$.ajax({
		url: 'portal/QplistBasedFileDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
			qplid: qplid
		},
		success: function(data) {

			let rows = "";

			$.each(data, function(i, obj) {

				rows += `<tr>
	                        <td>${i + 1}</td>
	                        <td>${obj.businessname}</td>
							<td>
							<a href="javascript:void(0)"
							           class="viewpricelist-pdf-btn"
							           style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
							          
							           data-file="${obj.filename}">
							            Attachment
							        </a></td>
	                        <td>${obj.username}</td>
	                        <td>
	                            <button class="btn btn-info"
	                                    id="${obj.qplfid}"
	                                    onclick="updavdrfleattach(this.id)"> 
	                                <i class="fas fa-edit"></i> Update Attachment
	                            </button>
	                        </td>
	                    </tr>`;
			});

			if (rows === "") {
				rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#tbodyid").html(rows);
		}
	});
}

function loadVendorAttachmentsuser(qureid, acadid, depid, qplid) {
	$.ajax({
		url: 'portal/QplistBasedFileDetailsUser',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
			qplid: qplid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				rows += `<tr>
	                        <td>${i + 1}</td>
	                        <td>${obj.businessname}</td>
							<td>
							<a href="javascript:void(0)"
							           class="viewpricelist-pdf-btn"
							           style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
							          
							           data-file="${obj.filename}">
							            Attachment
							        </a></td>
	                        <td>${obj.username}</td>
	                        <td>
	                            <button class="btn btn-info"
	                                    id="${obj.qplfid}"
	                                    onclick="updavdrfleattachuser(this.id)"> 
	                                <i class="fas fa-edit"></i> Update Attachment
	                            </button>
	                        </td>
	                    </tr>`;
			});

			if (rows === "") {
				rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#tbodyid").html(rows);
		}
	});
}

function addquopricelistattachmentuser() {
	var fd = new FormData();
	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qplid = $('#prllvendorlist').val();
	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#plqouteno').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	// File validation
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattachment').addClass('green-border').focus();
		return false;
	}
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: qplid, id: '#prllvendorlist', msg: 'Select the appropriate value' },
		{ val: acadid, id: '#pracayr', msg: 'Select appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select appropriate Department' },
		{ val: qureid, id: '#plqouteno', msg: 'Select appropriate value' },
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);
			return false;
		}
	}
	// Append values to FormData
	fd.append('acadid', acadid);
	fd.append('depid', depid);
	fd.append('qplid', qplid);
	fd.append('qureid', qureid);
	// === If validations pass ===
	$('#prllvendorlist,#pracayr,#prltgetdept,#plqouteno')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddQuotationPriceListAttachmentUser",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function getacaddepdetails() { //USE THIS

	let acayearid = $('#tacayr').val();
	let depid = $('#tgetdept').val();

	// Runs if either acayearid OR depid has a value
	if (acayearid || depid) {
		//console.log("Proceeding with available filters...");
		// Put your AJAX or data loading function here
	} else {
		alert("Please select at least one filter to proceed.");
	}
	$.ajax({
		url: "GetRequirmentFileDetails",
		type: "GET",
		data: {
			gacadid: acayearid,
			gdepid: depid
		},
		success: function(html) {
			//  Replace ALL existing rows
			$("#tbodyid").html(html);
		},
		error: function() {
			alert("Error loading details");
		}
	});
}

$(document).on("click", ".viewpricelist-pdf-btn", function(e) {
	e.preventDefault();
	var fileName = $(this).data("file");
	var pdfUrl = contextPathValue
		+ "/VendorPriceListFileDelivery"
		+ "?file=" + encodeURIComponent(fileName);
	$("#pdfFrame").attr("src", pdfUrl);
	$("#pdfModal").modal("show");
});

function updavdrfleattach(value) {

	var depid = value;
	alert(depid);
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatevdrfilattach", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updavdrfleattachuser(value) {

	var depid = value;
	alert(depid);
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatevdrfilattachuser", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updavdrprcattac() {

	let qplfid = $('#udepid').val();
	var fd = new FormData();
	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');

		return false;
	}
	if (qplfid === 'null' || qplfid === '' || qplfid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}
	$.ajax({
		url: "UpdateVdrPriceListFile?uqplfid=" + qplfid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,

		success: function(data) {

			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {

			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function updavdrprcattacuser() {
	let qplfid = $('#udepid').val();
	var fd = new FormData();
	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');

		return false;
	}
	if (qplfid === 'null' || qplfid === '' || qplfid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}
	$.ajax({
		url: "UpdateVdrPriceListFileUser?uqplfid=" + qplfid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function vdrprilitviewddelete() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "qutpricelistviewddel",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function vdrprilitviewddeleteuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "qutpricelistviewddeluser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getvendorlistpricelist')
	.on('change', '.getvendorlistpricelist', function(e) {
		e.preventDefault();

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();

		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}

		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!qureid) {
			alert("Please select which quotation do you need?");
			$('#pllqouteno').addClass('green-border');
			return;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/QuoteIDBasedVendorDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid,
				qureid: qureid,
			},
			success: function(data) {

				$('#prllvendorlist').empty();
				$('#prllvendorlist').append('<option value="">Select Vendor Name</option>');

				$.each(data, function(index, item) {
					$('#prllvendorlist').append(
						`<option value="${item.vdrid}">
													${item.businessname}
													</option>`
					);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
			}
		});
	});

$(document).on("click", ".viewquote-pdf-btn", function(e) {
	e.preventDefault();

	var depcode = $(this).data("depcode");
	var fileName = $(this).data("file");
	var pdfUrl = contextPathValue
		+ "/QuotationRequirementFileDelivery"
		+ "?depcode=" + encodeURIComponent(depcode)
		+ "&file=" + encodeURIComponent(fileName);


	$("#pdfFrame").attr("src", pdfUrl);
	$("#pdfModal").modal("show");
});

$(document)
	.off('change', '.getvdrdetlspricelist')
	.on('change', '.getvdrdetlspricelist', function(e) {
		e.preventDefault();
		$('#quotePrepLink').html('');
		$('#photoget1').html(`<img src=""class="business-logo"
			alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();
		const vdrid = $('#prllvendorlist option:selected').val();

		if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		if (!vdrid) {
			alert("Please select Vendor profile");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/QuoteIDBasedIndiVendorDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
				acadid: acadid,
				depid: depid,
				vdrid: vdrid
			},
			success: function(data) {
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contperconta;
				const gstno = data[0].gstno;

				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
															                 class="business-logo"
															                 alt="business-logo" style="width:80px;height:100px;">
															        `);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);
				$('#quotePrepLink').html(`<a href="javascript:void(0)" id="quotePrepLink" 
									class="viewQuotePrep-pdf" 
									style="text-decoration: underline; color: #0d6efd; cursor: pointer;" 
									onclick="downindiquotereg(${qureid})">Incharge Prepared
									</a>`);
				// Second AJAX
				loadVendorpricelistdetails(qureid, acadid, depid, vdrid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
				$('#photoget1').html(`<img src=""`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
			}
		});
	});
function loadVendorpricelistdetails(qureid, acadid, depid, vdrid) {

	$.ajax({
		url: 'portal/VdrBasedPricedPricListDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
			vdrid: vdrid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				rows += `
		                    <tr>
		                        <td>${i + 1}</td>
		                        <td>${obj.genitemname}</td>
								<td>${obj.genitemproperty}</td>
								<td>${obj.vdrtotqty}</td>
								<td>Rs.${obj.vdrtotamt} (Rs.${obj.vdrmrp})</td>
								<td>${obj.vdrdiscount}%</td>
								<td>Rs. ${obj.vdrfinamt}</td>
								<td>
		                            <button class="btn btn-danger"
		                                    id="${obj.qplid}"
		                                    onclick="delvendorpricelist(this.id)"> 
		                                <i class="fas fa-multiply"></i> Delete
		                            </button>
		                        </td>
		                    </tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#tbodyid").html(rows);
			const fileObj = data.find(item => item.filename);

			if (fileObj) {
				$("#priceListLink")
					.attr("data-file", fileObj.filename)
					.text("Vendor's Price List");
			}
			else {

				$("#priceListLink")
					.attr("data-file", null)
					.text("");
			}

			const fileObjQuo = data.find(item1 => item1.quotefileattachment);
			if (fileObjQuo) {
				$("#quotationLink")
					.attr("data-file", fileObjQuo.quotefileattachment)
					.attr("data-depcode", fileObjQuo.depcode)
					.text("Requirement");

			}
			else {

				$("#quotationLink")
					.attr("data-file", null)
					.attr("data-depcode", null)
					.text("");
			}
		}
	});
}

function delvendorpricelist(qplid) {
	if (!confirm("Are you sure you want to delete this price list?")) {
		return;
	}
	$.ajax({
		url: 'portal/DelVendorPriceListAttach',
		type: 'POST',
		data: {
			values: qplid
		},
		success: function(response) {
			loadVendorpricelistdetails(
				$("#qureid").val(),
				$("#acadid").val(),
				$("#depid").val(),
				$("#vdrid").val()
			);
		},
		error: function() {
			alert("Unable to delete Price List");
		}
	});
}

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#pricelistcompare").on("click", "#pricelistcompare", function(e) {
		e.preventDefault();

		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "quotepricelistcompare" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document)
	.off('change', '.getcomparedetails')
	.on('change', '.getcomparedetails', function(e) {
		e.preventDefault();
		const qureid = $('#plqouteno').val();
		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();

		if (!qureid) {
			alert("Please select quotation number");
			$('#plqouteno').addClass('green-border');
			return;
		}
		if (!acadid) {
			alert("Please select appropriate academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select appropriate department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		$('#plqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteCompareDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
				getacadid: acadid,
				getdepid: depid
			},
			success: function(data) {
				$("#comparisonTableContainer").empty();
				$("#checkQuoteBasedVendorDetails").empty();
				// No records validation
				if (!data || !Array.isArray(data) || data.length === 0) {
					$("#comparisonTableContainer").html(
						'<div class="text-center text-danger mt-3"><b>No Records Found</b></div>'
					);
					return;
				}
				// Group item wise
				let groupedData = {};
				$.each(data, function(i, item) {
					if (!groupedData[item.qupre]) {
						groupedData[item.qupre] = [];
					}
					groupedData[item.qupre].push(item);
				});
				$.each(groupedData, function(qupre, itemList) {
					let itemName = itemList[0].genitemname;
					// vendors
					let vendors = [];
					$.each(itemList, function(i, item) {
						if (!vendors.includes(item.businessname)) {
							vendors.push(item.businessname);
						}
					});
					let html = "";
					// Item heading
					html += `<div class="card mt-3">
						<div class="card-header bg-primary text-white">
							<b>Item : ${itemName}</b>
						</div>
						<div class="table-responsive">
						<table class="table table-bordered table-striped">
						<thead>
						<tr>
						<th>Description</th>
						<th>Quotation Preparation</th>`;
					$.each(vendors, function(i, vendor) {
						html += "<th>" + vendor + "</th>";
					});
					html += `</tr></thead><tbody>`;
					let rows = [
						{
							title: "Generic Item",
							qp: "genitemname",
							field: "genitemname"
						},
						{
							title: "Specification (Item Properties)",
							qp: "genitemproperty",
							field: "genitemproperty"
						},
						{
							title: "Quantity",
							qp: "qpquantity",
							field: "vdrtotqty"
						},
						{
							title: "MRP - Unit Price (Rs.)",
							qp: "unitprice",
							field: "vdrmrp"
						},
						{
							title: "Total Amount (Rs.)",
							qp: "qptotalamount",
							field: "vdrtotamt"
						},
						{
							title: "Discount (%)",
							qp: "",
							field: "vdrdiscount"
						},
						{
							title: "Final Amount (Rs.)",
							qp: "",
							field: "vdrfinamt"
						},
						{
							title: "Technical Specs",
							qp: "",
							field: "techspecs"
						},
						{
							title: "Warranty",
							qp: "",
							field: "warrentyterms"
						},
						{
							title: "Payment Terms",
							qp: "",
							field: "paymentterms"
						},
						{
							title: "Rating",
							qp: "",
							field: "vendorRating"
						},
						{
							title: "Recommendation",
							qp: "",
							field: "recommendation"
						}
					];

					$.each(rows, function(i, row) {
						html += "<tr>";
						html += "<td><b>" + row.title + "</b></td>";
						// quotation preparation
						html += "<td>";
						html += row.qp ?
							(itemList[0][row.qp] || "-")
							:
							"-";
						html += "</td>";
						// vendor values
						$.each(vendors, function(i, vendorName) {
							let value = "-";
							$.each(itemList, function(j, item) {
								if (item.businessname == vendorName) {
									value = item[row.field] || "-";
									return false;
								}
							});
							if (row.field == "recommendation"
								&& value == "Recommended") {
								html +=
									"<td class='bg-success text-white text-center'>"
									+ "<b>" + value + "</b>"
									+ "</td>";
							}
							else if (row.field == "vendorRating") {
								html +=
									"<td class='text-center'>"
									+ "⭐ " + value + "%"
									+ "</td>";
							}
							else {
								html += "<td>" + value + "</td>";
							}
						});
						html += "</tr>";
					});
					html += `
						</tbody>
						</table>
						</div>
					</div>`;
					$("#comparisonTableContainer").append(html);
				});
				fnliseprcelstvdr(qureid, acadid, depid);
				getvendpricelistdtls(qureid, acadid, depid); //not prepared yet
				//GetQuoteVendorStatusDetails //not prepared yet

			},
			error: function(xhr, status, error) {
				alert("Failed to load price list comparison details");
			}
		});
	});

function fnliseprcelstvdr(qureid, acadid, depid) {
	let statusvalue = "submitted";
	$.ajax({
		//url: 'portal/VdrBasedPricedPricListDetails',
		url: 'portal/QuotIDBasVendrDetilfinCompare',
		type: 'GET',
		dataType: 'json',
		data: {
			qureid: qureid,
			getacadid: acadid,
			getdepid: depid,
			getstatus: statusvalue
		},
		success: function(data) {
			$('#prllvendorlist').empty();
			$('#prllvendorlist').append('<option value="">Select Vendor Name</option>' +
				'<option value="" disabled="disabled">Vendor name (Grand Total Amount)</option>');
			$.each(data, function(index, item) {
				$('#prllvendorlist').append(
					`<option value="${item.vdrid}">${item.businessname}--(Rs. ${item.grandtotalamount})</option>`
				);
			});
		},
		error: function() {
			alert("Failed to load Vendor Details");
		}
	});
}

function getvendpricelistdtls(qureid, acadid, depid) {

	$.ajax({
		//url: 'portal/VdrBasedPricedPricListDetails',
		url: 'portal/QuotIDBasVendrDetilfinCompare',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			getacadid: acadid,
			getdepid: depid
		},
		success: function(data) {
			$("#checkQuoteBasedVendorDetails").empty();
			// No records validation
			if (!data || !Array.isArray(data) || data.length === 0) {
				$("#checkQuoteBasedVendorDetails").html(
					'<div class="text-center text-danger mt-3"><b>No Records Found</b></div>'
				);
				return;
			}
			var html = '<table class="table table-bordered">';
			html += '<thead><tr><th width="60%">Vendor Name</th>' +
				'<th>Grand Total Amount</th>' +
				'<th>Status</th>' +
				'</tr></thead><tbody>';

			$.each(data, function(index, item) {

				html += `<tr>
					<td>${item.businessname}</td>
					<td>
					Rs.${item.grandtotalamount}
					</td>
					<td>${item.status}</td></tr>`;
			});

			html += '</tbody></table>';

			$("#propertyContainer").html(html);
			$("#checkQuoteBasedVendorDetails").append(html);
		},
		error: function(xhr, status, error) {

			alert("Failed to load price list comparison details");
		}
	});
}

function quotefintotamt() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "qutegrandtotamtenter",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function quotefintotamtuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "qutegrandtotamtenteruser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function quotegrandtotamt() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	const qureid = $('#pllqouteno option:selected').val();
	const vdrid = $('#prllvendorlist option:selected').val();
	let grandtotamt = $('#grandtotalamount').val();
	const amt = parseFloat(grandtotamt);
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		$('#pracayr').addClass('green-border');
		alert("Select appropriate Academic Year");
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate Quotation Register");
		return false;
	}
	else if (vdrid === 'null' || vdrid === '' || vdrid === null || vdrid === 0) {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#prllvendorlist').addClass('green-border');
		alert("Select appropriate Vendor Register");
		return false;
	}
	else if (!grandtotamt || grandtotamt === 'null' || amt === 0) {
		$('#grandtotalamount').addClass('green-border').focus();
		alert("Enter the appropriate total amount...!");
		return false;
	}

	let requestData = {
		getacadid: acadid,
		getdepid: depid,
		getqureid: qureid,
		getvdrid: vdrid,
		getgrandtotamt: grandtotamt
	};
	$.ajax({
		type: "POST",
		url: "portal/UpdatQuteGrdTotAmt",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function quotegrandtotamtuser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	const qureid = $('#pllqouteno option:selected').val();
	const vdrid = $('#prllvendorlist option:selected').val();
	let grandtotamt = $('#grandtotalamount').val();
	const amt = parseFloat(grandtotamt);
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		$('#pracayr').addClass('green-border');
		alert("Select appropriate Academic Year");
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate Quotation Register");
		return false;
	}
	else if (vdrid === 'null' || vdrid === '' || vdrid === null || vdrid === 0) {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#prllvendorlist').addClass('green-border');
		alert("Select appropriate Vendor Register");
		return false;
	}
	else if (!grandtotamt || grandtotamt === 'null' || amt === 0) {
		$('#grandtotalamount').addClass('green-border').focus();
		alert("Enter the appropriate total amount...!");
		return false;
	}

	let requestData = {
		getacadid: acadid,
		getdepid: depid,
		getqureid: qureid,
		getvdrid: vdrid,
		getgrandtotamt: grandtotamt
	};
	$.ajax({
		type: "POST",
		url: "portal/UpdatQuteGrdTotAmtUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updtfinavdrstatus() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#plqouteno').val();
	let vdrid = $('#prllvendorlist').val();
	// Remove error borders from everything before starting validation
	$('#pracayr, #prltgetdept,#plqouteno,#prllvendorlist').removeClass('green-border');
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').addClass('green-border');
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		alert("Select appropriate quotation number");
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#qureidvalue').addClass('green-border');
		return false;
	}
	else if (vdrid === 'null' || vdrid === '' || vdrid === null || vdrid === 0) {
		alert("Select appropriate Vendor Details");
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#qureidvalue').removeClass('green-border');
		$('#prllvendorlist').addClass('green-border');
		return false;
	}
	// --- All Checks Passed, Submit AJAX ---
	let requestData = {
		guacadid: acadid,
		gudepid: depid,
		guqureid: qureid,
		guvdrid: vdrid
	};
	$.ajax({
		type: "POST",
		url: "portal/UpdatVendorPriceListStatus",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

/*$(document)
	.off('change', '#downVendorPriAllListExcel')
	.on('change', '#downVendorPriAllListExcel', function(e) {

		e.preventDefault();

		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#plqouteno').val();
		let url = contextPath 
				+ '/portal/VendorPriceListCompareExcel'
				+ '?acadid=' + encodeURIComponent(acadid)
				+ '&depid=' + encodeURIComponent(depid)
				+ '&qureid=' + encodeURIComponent(qureid);
		window.location.href = url;
	});*/

$(document)
	.off('click', '#downVendorPriAllListExcel')
	.on('click', '#downVendorPriAllListExcel', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#plqouteno').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select Department");
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/VendorPriceListCompareExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downRecomVendorPriListExcel')
	.on('click', '#downRecomVendorPriListExcel', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#plqouteno').val();
		let status = $('#vendorStatusExcel').val();
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select Department");
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}
		if (status == null || status.trim() === "") {
			alert("Please select Vendor Status");
			return false;
		}
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/VendorPriceListCompareUsrDefinedExcel'
		});
		form.append(
			$('<input>', {
				type: 'hidden',
				name: 'acadid',
				value: acadid
			})
		);
		form.append(
			$('<input>', {
				type: 'hidden',
				name: 'depid',
				value: depid
			})
		);
		form.append(
			$('<input>', {
				type: 'hidden',
				name: 'qureid',
				value: qureid
			})
		);
		form.append(
			$('<input>', {
				type: 'hidden',
				name: 'status',
				value: status
			})
		);
		$('body').append(form);
		form.submit();
	});

function delqotationstatusstatus() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#plqouteno').val();
	let prstatus = "submitted";
	// Remove error borders from everything before starting validation
	$('#pracayr, #prltgetdept,#plqouteno').removeClass('green-border');
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').addClass('green-border');
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		alert("Select appropriate quotation number");
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#qureidvalue').addClass('green-border');
		return false;
	}

	// --- All Checks Passed, Submit AJAX ---
	let requestData = {
		guacadid: acadid,
		gudepid: depid,
		guqureid: qureid,
		prstatus: prstatus
	};
	$.ajax({
		type: "POST",
		url: "portal/RevokeVendorPriceListStatus",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#invoicuplod").on("click", "#invoicuplod", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "vdrinvoiceupload" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#invoicuploduser").on("click", "#invoicuploduser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "vdrinvoiceuploaduser" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document)
	.off('change', '.getvdrphotodetails')
	.on('change', '.getvdrphotodetails', function(e) {
		e.preventDefault();

		$('#photoget1').html(`<img src=""class="business-logo"
			alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();
		const vdrid = $('#prllvendorlist option:selected').val();
		/*if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}*/
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}

		if (!vdrid) {
			alert("Please select Vendor profile or Refresh and try again");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		if (!qureid) {
			alert("Please select proper quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/GetIDBasedVendorPersonalDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				//getqureid: qureid,
				acadid: acadid,
				depid: depid,
				qureid: qureid,
				vdrid: vdrid
			},
			success: function(data) {
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contactPersonContactno;
				const gstno = data[0].gstno;
				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
				class="business-logo"
				alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);
				// Second AJAX
				loadInvoiceAttachments(acadid, depid, qureid, vdrid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
				$('#photoget1').html(`<img src=""class="business-logo"
							alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
			}
		});
	});

$(document)
	.off('change', '.getvdrphotodetailsuser')
	.on('change', '.getvdrphotodetailsuser', function(e) {
		e.preventDefault();
		$('#photoget1').html(`<img src=""class="business-logo"
				alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);

		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		const qureid = $('#pllqouteno option:selected').val();
		const vdrid = $('#prllvendorlist option:selected').val();
		/*if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}*/
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}

		if (!vdrid) {
			alert("Please select Vendor profile or Refresh and try again");
			$('#prllvendorlist').addClass('green-border');
			return;
		}
		if (!qureid) {
			alert("Please select proper quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');
		$.ajax({
			url: 'portal/GetIDBasedVendorPersonalDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				//getqureid: qureid,
				acadid: acadid,
				depid: depid,
				qureid: qureid,
				vdrid: vdrid
			},
			success: function(data) {
				const photo = data[0].builogo || '';
				const businame = data[0].businessname;
				const contactno = data[0].contactPersonContactno;
				const gstno = data[0].gstno;
				$('#photoget1').html(`<img src="VendorPrfylImgDelivery?file=${photo}"
					class="business-logo"
					alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold">${businame}</span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold">${contactno}</span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold">${gstno}</span>`);
				// Second AJAX
				loadInvoiceAttachmentsuser(acadid, depid, qureid, vdrid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
				$('#photoget1').html(`<img src=""class="business-logo"
								alt="business-logo" style="width:80px;height:100px;">`);
				$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
				$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
			}
		});
	});

$(document)
	.off('change', '.getinvnoincr')
	.on('change', '.getinvnoincr', function(e) {
		e.preventDefault();
		const deptid = $('#prltgetdept').val();
		// Reset dependent dropdown
		$('#ginvno').val('Loading');
		if (!deptid) return;
		// fetch dependent data
		$.ajax({
			url: 'portal/GetInstiInvoiceNo',
			type: 'GET',
			dataType: 'json',
			data: {
				deptid: deptid
			},
			success: function(data) {
				$('#ginvno').val(data.invoiceno);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});

function addinvfileattach() {
	var fd = new FormData();
	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let vdrid = $('#prllvendorlist').val();
	let invno = $('#ginvno').val();

	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (invno === 'null' || invno === '' || invno === null) {
		$('#ginvno').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	// File validation
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern (invoice) file");
		$('#qattachment').addClass('green-border').focus();
		return false;
	}
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select appropriate department' },
		{ val: qureid, id: '#pllqouteno', msg: 'Select appropriate quotation number' },
		{ val: vdrid, id: '#prllvendorlist', msg: 'Select appropriate vendor name' },
		{ val: invno, id: '#ginvno', msg: 'Refresh and try again.' },
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);
			return false;
		}
	}
	// Append values to FormData
	fd.append('acadid', acadid);
	fd.append('depid', depid);
	fd.append('qureid', qureid);
	fd.append('vdrid', vdrid);
	fd.append('invno', invno);
	// === If validations pass ===
	$('#pracayr,#prltgetdept,#pllqouteno,#prllvendorlist,#ginvno')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddInvoiceFileAttachment",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function addinvfileattachuser() {
	var fd = new FormData();
	let fileInput = $('#qattachment')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let vdrid = $('#prllvendorlist').val();
	let invno = $('#ginvno').val();

	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (invno === 'null' || invno === '' || invno === null) {
		$('#ginvno').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	// File validation
	if ($('#qattachment').get(0).files.length === 0) {
		alert("Attach concern (invoice) file");
		$('#qattachment').addClass('green-border').focus();
		return false;
	}
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select appropriate department' },
		{ val: qureid, id: '#pllqouteno', msg: 'Select appropriate quotation number' },
		{ val: vdrid, id: '#prllvendorlist', msg: 'Select appropriate vendor name' },
		{ val: invno, id: '#ginvno', msg: 'Refresh and try again.' },
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			$('html, body').animate({
				scrollTop: $el.offset().top - 100
			}, 400);
			return false;
		}
	}
	// Append values to FormData
	fd.append('acadid', acadid);
	fd.append('depid', depid);
	fd.append('qureid', qureid);
	fd.append('vdrid', vdrid);
	fd.append('invno', invno);
	// === If validations pass ===
	$('#pracayr,#prltgetdept,#pllqouteno,#prllvendorlist,#ginvno')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddInvoiceFileAttachmentUser",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

$(document).on("click", ".viewinvoice-pdf-btn", function(e) {
	e.preventDefault();
	var fileName = $(this).data("file");
	var pdfUrl = contextPathValue
		+ "/InvoiceFileDelivery"
		+ "?file=" + encodeURIComponent(fileName);
	$("#pdfFrame").attr("src", pdfUrl);
	$("#pdfModal").modal("show");
});

function loadInvoiceAttachments(acadid, depid, qureid, vdrid) {
	$.ajax({
		url: 'portal/InvoiceFileAttachDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			getacadid: acadid,
			getdepid: depid,
			getvdrid: vdrid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				rows += `<tr>
				                        <td>${i + 1}</td>
										<td>${obj.invoiceno}</td>
										<td>${obj.businessname}</td>
										<td>
										<a href="javascript:void(0)"
										           class="viewinvoice-pdf-btn"
										           style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
										           data-file="${obj.filename}">
										            Attachment
										        </a></td>
				                        <td>${obj.username}</td>
				                        <td>
				                            <button class="btn btn-info"
				                                    id="${obj.invfaid}"
				                                    onclick="updainvoicefileattach(this.id)"> 
				                                <i class="fas fa-edit"></i> Update
				                            </button>
											<button class="btn btn-danger"
											id="${obj.invfaid}"
											onclick="delvdrinvfile(this.id)"> 
											<i class="fas fa-times"></i> Delete</button>
				                        </td>
				                    </tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#tbodyid").html(rows);
		}
	});
}

function loadInvoiceAttachmentsuser(acadid, depid, qureid, vdrid) {
	$.ajax({
		url: 'portal/InvoiceFileAttachDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			getacadid: acadid,
			getdepid: depid,
			getvdrid: vdrid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				rows += `<tr>
				                        <td>${i + 1}</td>
										<td>${obj.invoiceno}</td>
										<td>${obj.businessname}</td>
										<td>
										<a href="javascript:void(0)"
										           class="viewinvoice-pdf-btn"
										           style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
										           data-file="${obj.filename}">
										            Attachment
										        </a></td>
				                        <td>${obj.username}</td>
				                        <td>
				                            <button class="btn btn-info"
				                                    id="${obj.invfaid}"
				                                    onclick="updainvoicefileattach(this.id)"> 
				                                <i class="fas fa-edit"></i> Update
				                            </button>
											<button class="btn btn-danger"
											id="${obj.invfaid}"
											onclick="delvdrinvfileuser(this.id)"> 
											<i class="fas fa-times"></i> Delete</button>
				                        </td>
				                    </tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#tbodyid").html(rows);
		}
	});
}

function updainvoicefileattach(value) {
	var depid = value;
	//alert(depid);
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatevdrinvoicefile", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function changvdrinvfile() {
	let invfaid = $('#udepid').val();
	var fd = new FormData();
	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');
		return false;
	}
	if (invfaid === 'null' || invfaid === '' || invfaid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}
	$.ajax({
		url: "UpdateVdrInvoiceFile?uinvfaid=" + invfaid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function changvdrinvfileuser() {
	let invfaid = $('#udepid').val();
	var fd = new FormData();
	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');
		return false;
	}
	if (invfaid === 'null' || invfaid === '' || invfaid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}
	$.ajax({
		url: "UpdateVdrInvoiceFileUser?uinvfaid=" + invfaid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function delvdrinvfile(qupre) {
	if (!confirm("Are you sure you want to delete this item?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteVdrInvoiceFile",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function delvdrinvfileuser(qupre) {
	if (!confirm("Are you sure you want to delete this item?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteVdrInvoiceFileUser",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function viewinvoicedetalfile() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "vendrinvcview",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function viewinvoicedetalfileuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "vendrinvcviewuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getvdrinvocdetails')
	.on('change', '.getvdrinvocdetails', function(e) {
		e.preventDefault();
		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$.ajax({
			url: 'portal/InvoiceFileAttachDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid
			},
			success: function(data) {
				let rows = "";
				$.each(data, function(i, obj) {
					rows += `<tr>
							  <td>${i + 1}</td>
							<td>${obj.invoiceno}</td>
							<td>${obj.businessname}</td>
							<td>
							<a href="javascript:void(0)"
								class="viewinvoice-pdf-btn"
								style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
								data-file="${obj.filename}">
								Attachment
								</a></td>
							    <td>${obj.username}</td>
							<td>
							    <button class="btn btn-info"
							    id="${obj.invfaid}"
							    onclick="updateindivdrinvoifile(this.id)"> 
							    <i class="fas fa-edit"></i> Update
							    </button>
								<button class="btn btn-danger"
								id="${obj.invfaid}"
								onclick="delindivdrinvfile(this.id)"> 
								<i class="fas fa-times"></i> Delete</button>
							    </td></tr>`;
				});
				if (rows === "") {
					rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
				}
				$("#tbodyid").html(rows);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

$(document)
	.off('change', '.getvdrinvocdetailsuser')
	.on('change', '.getvdrinvocdetailsuser', function(e) {
		e.preventDefault();
		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		if (!acadid) {
			alert("Please select academic year");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select Department");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$.ajax({
			url: 'portal/InvoiceFileAttachDetailsUser',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid
			},
			success: function(data) {
				let rows = "";
				$.each(data, function(i, obj) {
					rows += `<tr>
								  <td>${i + 1}</td>
								<td>${obj.invoiceno}</td>
								<td>${obj.businessname}</td>
								<td>
								<a href="javascript:void(0)"
									class="viewinvoice-pdf-btn"
									style="text-decoration:underline; color:#0d6efd; cursor:pointer;"
									data-file="${obj.filename}">
									Attachment
									</a></td>
								    <td>${obj.username}</td>
								<td>
								    <button class="btn btn-info"
								    id="${obj.invfaid}"
								    onclick="updateindivdrinvoifile(this.id)"> 
								    <i class="fas fa-edit"></i> Update
								    </button>
									<button class="btn btn-danger"
									id="${obj.invfaid}"
									onclick="delindivdrinvfileuser(this.id)"> 
									<i class="fas fa-times"></i> Delete</button>
								    </td></tr>`;
				});
				if (rows === "") {
					rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
				}
				$("#tbodyid").html(rows);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

function updateindivdrinvoifile(value) {
	var depid = value;
	//alert(depid);
	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatindivdrinvoicfile", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function changindivdrinvfile() {
	let invfaid = $('#udepid').val();
	var fd = new FormData();
	let fileInput = $('#qattach1')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	if ($('#qattach1').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#qattach1').addClass('green-border');
		return false;
	}
	if (invfaid === 'null' || invfaid === '' || invfaid === null) {
		{
			alert('Refresh the page and try again.');
		}
	}
	$.ajax({
		url: "UpdateIndiVdrInvoiceFile?uinvfaid=" + invfaid,
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function delindivdrinvfile(qupre) {
	if (!confirm("Are you sure you want to delete this item?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteIndiVdrInvoiceFile",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function delindivdrinvfileuser(qupre) {
	if (!confirm("Are you sure you want to delete this item?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteIndiVdrInvoiceFileUser",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function vdrinvcfilereader() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "vdrinvoicefilereader",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function vdrinvcfilereaderuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "vdrinvoicefilereaderuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getquotbasitemname')
	.on('change', '.getquotbasitemname', function(e) {
		e.preventDefault();
		const qupreid = $('#pllqouteno').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
								${item.genitemname}
								</option>`
					);
				});
				loadinvoicefile(qupreid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

function loadinvoicefile(qupreid) {
	$("#hfilename").val("");
	$("#hinvfaid").val("");
	let quoteno = qupreid;
	let fileName;
	let invfaid;
	$.ajax({
		url: 'portal/InvoiceFileAttachDetails',
		type: 'GET',
		dataType: 'json',
		data: { getqureid: quoteno },
		success: function(data) {
			$.each(data, function(i, obj) {
				fileName = `${obj.filename}`;
				var pdfUrl = contextPathValue
					+ "/InvoiceFileDelivery"
					+ "?file=" + encodeURIComponent(fileName);
				$("#pdfFrame").attr("src", pdfUrl);
				//$("#pdfModal").modal("show");
			});
			$.each(data, function(i, obj) {
				invoicno = `${obj.invoiceno}`;
				vendorname = `${obj.businessname}`;
				invfaid = `${obj.invfaid}`;
				$('#getinvoiceno').val(invoicno);
				$('#vendname').val(vendorname);
			});
			$("#hfilename").val(fileName);
			$("#hinvfaid").val(invfaid);
		},
		error: function(xhr, status, error) {
			alert("Failed to load Prepared Generic Item List");
			$("#hfilename").val("");
			$("#hinvfaid").val("");
		}
	});
}

//now to be use
$(document)
	.off('change', '.getgenitembasedprop')
	.on('change', '.getgenitembasedprop', function(e) {
		e.preventDefault();
		let depid = $('#prltgetdept').val();
		let acadid = $('#pracayr').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();
		//let genitemname = $("#plgenitemva>option:selected").text();
		// Change this line in your jQuery change handler:
		let genitemname = $("#plgenitemva>option:selected").text().trim(); // Add .trim() here!
		let qureid = $('#pllqouteno').val();
		let filename = $('#hfilename').val();
		$.ajax({
			url: 'portal/GetInvGenPrptDetals',
			type: 'GET',
			dataType: 'json',
			data: {
				depid: depid,
				acadid: acadid,
				genitemidvalue: genitemid,
				qureid: qureid,
				getvqupreid: qupreid
			},
			success: function(data) {
				// 1. Handle Empty Array []
				if (!data || data.length === 0) {
					$("#propertyContainer").html('<div class="text-muted text-center p-3">No price list values found.</div>');
					return;
				}
				// 2. Initialize Table Structure
				var html = '<table class="table table-bordered mb-0">';
				html += '<thead><tr><th width="35%">Property</th><th width="25%">Current Value</th><th>Invoice Details</th></tr></thead>';
				html += '<tbody>';
				// 3. Loop and Generate Rows
				$.each(data, function(index, item) {
					var name = item.propertyname || '';
					var val = item.propertyvalue || '';
					var qupripid = item.qupripid || '';
					var gitpid = item.gitpid || '';
					html += `<tr><td>${name}</td>
					         <td>${val}</td>
					         <td><input type="text"
					              class="form-control vdrinvpropval"
					              data-qupripid="${qupripid}"
					              data-gitpid="${gitpid}" 
					              value=""></td></tr>`;
				});
				html += '</tbody></table>';
				// 4. Inject into the card-body container
				$("#propertyContainer").html(html);
				loadinvitemproperty();
				loadinvoicepdf(genitemname, filename);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					$("#propertyContainer").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
				} else {
					$("#propertyContainer").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
				}
			}
		});
	});

function loadinvitemproperty() {

	let depid = $('#prltgetdept').val();
	let acadid = $('#pracayr').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	//let genitemname = $("#plgenitemva>option:selected").text();
	// Change this line in your jQuery change handler:
	//	let genitemname = $("#plgenitemva>option:selected").text().trim(); // Add .trim() here!
	let qureid = $('#pllqouteno').val();
	//let filename = $('#hfilename').val();
	$.ajax({
		url: 'portal/GetInvoiceGenItemPropertyDetals',
		type: 'GET',
		dataType: 'json',
		data: {
			depid: depid,
			acadid: acadid,
			genitemidvalue: genitemid,
			qureid: qureid,
			getvqupreid: qupreid
		},
		success: function(datavalue) {
			// 1. Handle Empty Array []
			if (!datavalue || datavalue.length === 0) {
				$("#itemsepcs").html('<div class="text-muted text-center p-3">No list values found.</div>');
				return;
			}
			$('#itemsepcs').empty();
			$('#itemsepcs').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			// Check whether there is at least one valid specification
			let hasValue = false;
			$.each(datavalue, function(index, item) {
				let val = item.invoicepropertyvalue;
				if (val != null && String(val).trim() !== '') {
					hasValue = true;
				}
			});
			if (!hasValue) {
				// No specification values found
				$('#itemsepcs').append(
					$('<option>', {
						value: '',
						text: 'Please follow Step 2'
					})
				);
			} else {
				// Add only valid specification values
				$.each(datavalue, function(index, item) {
					let val = item.invoicepropertyvalue;
					if (val == null || String(val).trim() === '') {
						return;
					}
					val = String(val).trim();
					let qupripid = item.qupripid || '';
					let gitpid = item.gitpid || '';
					let invitpropid = item.invitpropid || '';
					let option = $('<option>', {
						value: gitpid,
						text: val
					});
					option.attr('data-qupripid', qupripid);
					option.attr('data-invitpropid', invitpropid);
					$('#itemsepcs').append(option);
				});
			}
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				$("#itemsepcs").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
			} else {
				$("#itemsepcs").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
			}
		}
	});
}

function loadinvoicepdf(genitemname, filename) {
	let genname = genitemname;
	let filenamevalue = filename;
	if (!genname || genname === "Select Any One" || !filenamevalue) {
		return;
	}
	$("#invoiceContainer").html('<div class="text-center p-3"><i class="fa fa-spinner fa-spin"></i> Extracting specifications from scanned PDF...</div>');
	$.ajax({
		url: 'portal/GetDetailsFrmVdrInvoice',
		type: 'GET',
		dataType: 'json',
		data: {
			itemName: genname,
			fileName: filenamevalue
		},
		success: function(data) {
			if (data && data.found) {
				var html = '<div class="row g-3">';
				var fields = [
					{ label: "HSN / SAC Code", id: "invHsn", val: data.hsn },
					{ label: "Quantity", id: "invQty", val: data.qty },
					{ label: "Unit", id: "invUnit", val: data.unit },
					{ label: "Rate", id: "invRate", val: data.rate },
					{ label: "Discount %", id: "invDisc", val: data.disc },
					{ label: "GST %", id: "invGst", val: data.gst },
					{ label: "CGST %", id: "invCgst", val: data.cgst },
					{ label: "SGST %", id: "invSgst", val: data.sgst },
					{ label: "IGST %", id: "invIgst", val: data.igst },
					{ label: "Total Amount (Incl. Tax)", id: "invAmount", val: data.amount }
				];
				const fourColumnFields = [
					"gst",
					"cgst",
					"sgst",
					"igst"
				];
				$.each(fields, function(i, field) {
					let colClass = "col-md-4"; // Default: 3 columns per row
					if (fourColumnFields.includes(field.id)) {
						colClass = "col-md-3"; // 4 columns per row
					}
					html += `<div class="${colClass} mb-3">
				            <label class="form-label fw-bold text-secondary" for="${field.id}">
				                ${field.label}
				            </label>
				            <input type="text"
				                   id="${field.id}"
				                   name="${field.id}"
				                   class="form-control bg-light border-primary"
				                   value="${field.val || ''}"
				                   placeholder="Not detected">
				        </div>`;
				});
				html += '</div>';
				// Inject the generated input fields into the card-body
				$("#invoiceContainer").html(html);
				// Populate Serial Numbers textarea
				if (data.serialNos && $.trim(data.serialNos) !== "") {
					var serials = data.serialNos.split(",");
					var formatted = "";
					$.each(serials, function(index, serial) {
						formatted += $.trim(serial);
						// Add comma if not the last serial
						if (index < serials.length - 1) {
							formatted += ",";
						}
						// New line after every 2 serials
						if ((index + 1) % 2 === 0 && index < serials.length - 1) {
							formatted += "\n";
						} else if (index < serials.length - 1 && (index + 1) % 2 !== 0) {
							formatted += " ";
						}
					});
					$("#serialNos").val(formatted);
				} else {
					$("#serialNos").val("");
				}
			} else {
				var errorhtml = '<div class="row g-3">';
				var fields = [
					{ label: "HSN / SAC Code", id: "invHsn", val: "" },
					{ label: "Quantity", id: "invQty", val: "" },
					{ label: "Unit", id: "invUnit", val: "" },
					{ label: "Rate", id: "invRate", val: "" },
					{ label: "Discount %", id: "invDisc", val: "" },
					{ label: "GST %", id: "invGst", val: "" },
					{ label: "CGST %", id: "invCgst", val: "" },
					{ label: "SGST %", id: "invSgst", val: "" },
					{ label: "IGST %", id: "invIgst", val: "" },
					{ label: "Total Amount", id: "invAmount", val: "" }
				];
				const newfourColumnFields = ["gst", "cgst", "sgst", "igst"];
				$.each(fields, function(i, field) {
					let colClass = "col-md-4"; // Default: 3 columns per row
					if (newfourColumnFields.includes(field.id)) {
						colClass = "col-md-3"; // 4 columns per row
					}
					errorhtml += `<div class="${colClass} mb-3">
												    <label class="form-label fw-bold text-secondary" for="${field.id}">
												       ${field.label}
												     </label>
												      <input type="text" id="${field.id}" 
															 name="${field.id}"
															 class="form-control bg-light border-primary"
															 value="${field.val || ''}"
															 placeholder="Not detected">
															        </div>`;
				});
				errorhtml += '</div>';
				$("#invoiceContainer").html(errorhtml
					/*'<div class="alert alert-warning m-0"><i class="fa fa-exclamation-triangle"></i> Chosen item name could not be mapped to an entry inside the uploaded invoice file.</div>'*/
				);
				$("#serialNos").val("");
			}
		},
		error: function(xhr, status, error) {
			// Read the exact technical text returned from your servlet container
			let errorMessage = "An unexpected error occurred.";
			try {
				if (xhr.responseText) {
					errorMessage = xhr.responseText;
				}
			} catch (e) { }
			$("#invoiceContainer").html(`<div class="alert alert-danger m-0">
							            <h5><i class="fa fa-times-circle"></i> OCR Script Execution Failure</h5>
							            <p class="mb-1"><strong>Status Code:</strong> ${xhr.status} (${status})</p>
							            <p class="mb-0 small text-dark bg-white p-2 border"><strong>Server Error Details:</strong> ${errorMessage}</p>
							        </div>`);
		}
	});
}

$(document)
	.off('change', '.genitemspecs')
	.on('change', '.genitemspecs', function(e) {

		e.preventDefault();

		let depid = $('#prltgetdept').val();
		let acadid = $('#pracayr').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();

		let genitemname = $("#itemsepcs>option:selected").text().trim();

		let qureid = $('#pllqouteno').val();
		let filename = $('#hfilename').val();

		$.ajax({
			url: 'portal/GetInvGenPrptDetals',
			type: 'GET',
			dataType: 'json',
			data: {
				depid: depid,
				acadid: acadid,
				genitemidvalue: genitemid,
				qureid: qureid,
				getvqupreid: qupreid
			},
			success: function(data) {

				if (!data || data.length === 0) {
					$("#propertyContainer").html(
						'<div class="text-muted text-center p-3">' +
						'No price list values found.' +
						'</div>'
					);
					return;
				}

				// ONE function
				loadInvoiceDetails(genitemname, filename);
			}
		});
	});

function loadInvoiceDetails(genitemname, filename) {

	let genname = $.trim(genitemname);
	let filenamevalue = filename;

	if (!genname ||
		genname === "Select Any One" ||
		!filenamevalue) {
		return;
	}

	// Loading messages
	$("#specserialNos").val("Extracting serial numbers...");

	$("#invoicespecContainer").html(
		'<div class="text-center p-3">' +
		'<i class="fa fa-spinner fa-spin"></i> ' +
		'Extracting invoice details from scanned PDF...' +
		'</div>'
	);

	$.ajax({
		url: 'portal/GetDetailsFrmVdrInvoice',
		type: 'GET',
		dataType: 'json',

		data: {
			itemName: genname,
			fileName: filenamevalue
		},

		success: function(data) {

			/*
			 * =====================================================
			 * 1. SERIAL NUMBERS
			 * =====================================================
			 */

			if (data && data.found === true) {

				if (data.serialNos &&
					$.trim(data.serialNos) !== "") {

					let serials = data.serialNos.split(",");
					let formatted = "";

					$.each(serials, function(index, serial) {

						formatted += $.trim(serial);

						if (index < serials.length - 1) {
							formatted += ",";
						}

						if ((index + 1) % 2 === 0 &&
							index < serials.length - 1) {

							formatted += "\n";

						} else if (
							index < serials.length - 1 &&
							(index + 1) % 2 !== 0
						) {

							formatted += " ";
						}
					});

					$("#specserialNos").val(formatted);

				} else {

					$("#specserialNos").val(
						"Item found, but serial numbers not detected"
					);
				}

			} else {

				$("#specserialNos").val(
					"Item not found in invoice"
				);
			}


			/*
			 * =====================================================
			 * 2. INVOICE SPECIFICATION / PRICING
			 * =====================================================
			 */

			if (data && data.found === true) {

				let html = '<div class="row g-3">';

				let fields = [
					/*{
						label: "HSN / SAC Code",
						id: "ocrInvHsn",
						val: data.hsn
					},*/
					{
						label: "Quantity",
						id: "ocrInvQty",
						val: data.qty
					},
					{
						label: "Unit",
						id: "ocrInvUnit",
						val: data.unit
					},
					{
						label: "Rate",
						id: "ocrInvRate",
						val: data.rate
					},
					{
						label: "Discount %",
						id: "ocrInvDisc",
						val: data.disc
					},
					{
						label: "GST %",
						id: "ocrInvGst",
						val: data.gst
					},
					{
						label: "CGST %",
						id: "ocrInvCgst",
						val: data.cgst
					},
					{
						label: "SGST %",
						id: "ocrInvSgst",
						val: data.sgst
					},
					{
						label: "IGST %",
						id: "ocrInvIgst",
						val: data.igst
					},
					{
						label: "Total Amount",
						id: "ocrInvAmount",
						val: data.amount
					}
				];

				let fourColumnFields = [
					"ocrInvGst",
					"ocrInvCgst",
					"ocrInvSgst",
					"ocrInvIgst"
				];

				$.each(fields, function(i, field) {

					let colClass = "col-md-4";

					if (fourColumnFields.includes(field.id)) {
						colClass = "col-md-3";
					}

					html += `
							<div class="${colClass} mb-3">

								<label
									class="form-label fw-bold text-secondary"
									for="${field.id}">
									${field.label}
								</label>

								<input
									type="text"
									id="${field.id}"
									name="${field.id}"
									class="form-control bg-light border-primary"
									value="${field.val || ''}"
									placeholder="Not detected">

							</div>
						`;
				});

				html += '</div>';

				$("#invoicespecContainer").html(html);

			} else {

				/*
				 * Item not found
				 */

				let html = '<div class="row g-3">';

				let fields = [
					/*{
						label: "HSN / SAC Code",
						id: "ocrInvHsn"
					},*/
					{
						label: "Quantity",
						id: "ocrInvQty"
					},
					{
						label: "Unit",
						id: "ocrInvUnit"
					},
					{
						label: "Rate",
						id: "ocrInvRate"
					},
					{
						label: "Discount %",
						id: "ocrInvDisc"
					},
					{
						label: "GST %",
						id: "ocrInvGst"
					},
					{
						label: "CGST %",
						id: "ocrInvCgst"
					},
					{
						label: "SGST %",
						id: "ocrInvSgst"
					},
					{
						label: "IGST %",
						id: "ocrInvIgst"
					},
					{
						label: "Total Amount (Incl. Tax)",
						id: "ocrInvAmount"
					}
				];

				$.each(fields, function(i, field) {

					let colClass = "col-md-4";

					if (
						field.id === "ocrInvGst" ||
						field.id === "ocrInvCgst" ||
						field.id === "ocrInvSgst" ||
						field.id === "ocrInvIgst"
					) {
						colClass = "col-md-3";
					}

					html += `
							<div class="${colClass} mb-3">

								<label
									class="form-label fw-bold text-secondary"
									for="${field.id}">
									${field.label}
								</label>

								<input
									type="text"
									id="${field.id}"
									name="${field.id}"
									class="form-control bg-light border-primary"
									value=""
									placeholder="Not detected">

							</div>
						`;
				});

				html += '</div>';

				$("#invoicespecContainer").html(html);
			}
		},

		error: function(xhr, status, error) {

			let errorMessage = "An unexpected error occurred.";

			try {
				if (xhr.responseText) {
					errorMessage = xhr.responseText;
				}
			} catch (e) {
			}

			$("#invoicespecContainer").html(`
					<div class="alert alert-danger m-0">

						<h5>
							<i class="fa fa-times-circle"></i>
							OCR Script Execution Failure
						</h5>

						<p class="mb-1">
							<strong>Status Code:</strong>
							${xhr.status} (${status})
						</p>

						<p class="mb-0 small text-dark bg-white p-2 border">
							<strong>Server Error Details:</strong>
							${errorMessage}
						</p>

					</div>
				`);

			$("#specserialNos").val(
				"OCR processing failed"
			);
		}
	});
}



function loadgenitempropinvoicepdf(genitemname, filename) {
	let genname = genitemname;
	let filenamevalue = filename;
	if (!genname || genname === "Select Any One" || !filenamevalue) {
		return;
	}
	$("#invoiceContainer").html('<div class="text-center p-3"><i class="fa fa-spinner fa-spin"></i> Extracting specifications from scanned PDF...</div>');
	$.ajax({
		url: 'portal/GetDetailsFrmVdrInvoice',
		type: 'GET',
		dataType: 'json',
		data: {
			itemName: genname,
			fileName: filenamevalue
		},
		success: function(data) {
			if (data && data.found === true) {
				if (data.serialNos && $.trim(data.serialNos) !== "") {

					var serials = data.serialNos.split(",");
					var formatted = "";

					$.each(serials, function(index, serial) {

						formatted += $.trim(serial);

						if (index < serials.length - 1) {
							formatted += ",";
						}

						if ((index + 1) % 2 === 0 &&
							index < serials.length - 1) {

							formatted += "\n";

						} else if (
							index < serials.length - 1 &&
							(index + 1) % 2 !== 0
						) {

							formatted += " ";
						}
					});

					$("#specserialNos").val(formatted);

				} else {

					$("#specserialNos").val("Item found, but serial numbers not detected");

				}

			} else {

				console.log("OCR ITEM NOT FOUND");
				$("#specserialNos").val("Item not found in invoice");

			}
		},
		error: function(xhr, status, error) {
			// Read the exact technical text returned from your servlet container
			let errorMessage = "An unexpected error occurred.";
			try {
				if (xhr.responseText) {
					errorMessage = xhr.responseText;
				}
			} catch (e) { }
			$("#specserialNos").html(`<div class="alert alert-danger m-0">
							            <h5><i class="fa fa-times-circle"></i> OCR Script Execution Failure</h5>
							            <p class="mb-1"><strong>Status Code:</strong> ${xhr.status} (${status})</p>
							            <p class="mb-0 small text-dark bg-white p-2 border"><strong>Server Error Details:</strong> ${errorMessage}</p>
							        </div>`);
		}
	});
}

function addinvoicdetails() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#getinvoiceno').val();
	let invhsn = $('#invHsn').val();
	let invqty = $('#invQty').val();
	let invunit = $('#invUnit').val();
	let invrate = $('#invRate').val();
	let invgst = $('#invGst').val();
	let invigst = $('#invIgst').val();
	let invdiscount = $('#invDisc').val();
	let invtotal = $('#invAmount').val();
	let invfaid = $('#hinvfaid').val();

	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (invtotal === 'null' || invtotal === '' || invtotal === null) {
		$('#invAmount').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	if (invgst === 'null' || invgst === '' || invgst === null) {
		$('#invGst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	if (invigst === 'null' || invigst === '' || invigst === null) {
		$('#invIgst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#getinvoiceno', msg: 'invoice refresh and try again' },
		{ val: invhsn, id: '#invHsn', msg: 'hsn Refresh and try again' },
		{ val: invqty, id: '#invQty', msg: 'quantiy Refresh and try again' },
		{ val: invunit, id: '#invUnit', msg: 'unit Refresh and try again' },
		{ val: invrate, id: '#invRate', msg: 'rate Refresh and try again' },
		//{ val: invdiscount, id: '#invDisc', msg: 'Refresh and try again.' },
		{ val: invtotal, id: '#invAmount', msg: 'total Refresh and try again' },
		{ val: invfaid, id: '#hinvfaid', msg: 'Refresh and try again' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	// Append values to FormData
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno)
	fd.append('ginvhsn', invhsn);
	fd.append('ginvqty', invqty);
	fd.append('ginvunit', invunit);
	fd.append('ginvrate', invrate);
	fd.append('ginvdiscount', invdiscount);
	fd.append('ginvtotal', invtotal);
	fd.append('ginvgst', invgst);
	fd.append('ginvigst', invigst);
	fd.append('ghinvfaid', invfaid)
	$('#invHsn,#invQty,#invUnit,#invrate,#invdiscount,#invtotal,#invGst,#invIgst,#hinvfaid')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddInvoiceDetails",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function addinvoicdetailsuser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#getinvoiceno').val();
	let invhsn = $('#invHsn').val();
	let invqty = $('#invQty').val();
	let invunit = $('#invUnit').val();
	let invrate = $('#invRate').val();
	let invgst = $('#invGst').val();
	let invigst = $('#invIgst').val();
	let invdiscount = $('#invDisc').val();
	let invtotal = $('#invAmount').val();
	let invfaid = $('#hinvfaid').val();

	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (invtotal === 'null' || invtotal === '' || invtotal === null) {
		$('#invAmount').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	if (invgst === 'null' || invgst === '' || invgst === null) {
		$('#invGst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	if (invigst === 'null' || invigst === '' || invigst === null) {
		$('#invIgst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#getinvoiceno', msg: 'invoice refresh and try again' },
		{ val: invhsn, id: '#invHsn', msg: 'hsn Refresh and try again' },
		{ val: invqty, id: '#invQty', msg: 'quantiy Refresh and try again' },
		{ val: invunit, id: '#invUnit', msg: 'unit Refresh and try again' },
		{ val: invrate, id: '#invRate', msg: 'rate Refresh and try again' },
		//{ val: invdiscount, id: '#invDisc', msg: 'Refresh and try again.' },
		{ val: invtotal, id: '#invAmount', msg: 'total Refresh and try again' },
		{ val: invfaid, id: '#hinvfaid', msg: 'Refresh and try again' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	// Append values to FormData
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno)
	fd.append('ginvhsn', invhsn);
	fd.append('ginvqty', invqty);
	fd.append('ginvunit', invunit);
	fd.append('ginvrate', invrate);
	fd.append('ginvdiscount', invdiscount);
	fd.append('ginvtotal', invtotal);
	fd.append('ginvgst', invgst);
	fd.append('ginvigst', invigst);
	fd.append('ghinvfaid', invfaid)
	$('#invHsn,#invQty,#invUnit,#invrate,#invdiscount,#invtotal,#invGst,#invIgst,#hinvfaid')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddInvoiceDetailsUser",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function addvdrinvpropdetails() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();

	$('#pllqouteno, #plgenitemva,#pracayr,#prltgetdept, .vdrinvpropval').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === 0) {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === 0) {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}

	// --- Dynamic DB Table Properties Validation ---
	var appropriatetyList = [];
	var isPropertyValid = true;

	$(".vdrinvpropval").each(function() {
		let $input = $(this);
		let val = $input.val() ? $input.val().trim() : '';
		let propertyName = $input.closest('tr').find('td:first').text().trim();

		if (val === '' || val === 'null' || val === null) {
			alert("Please enter a value for " + propertyName);
			$input.addClass('green-border').focus();
			isPropertyValid = false;
			return false; // Breaks jQuery loop
		}

		appropriatetyList.push({
			qupripid: $input.data("qupripid"),
			gitpid: $input.data("gitpid"),
			value: val
		});
	});

	// If table properties validation failed, halt processing
	if (!isPropertyValid) {
		return false;
	}
	if (appropriatetyList.length === 0) {
		alert("The property list table contains no data.");
		return false;
	}

	let requestData = {
		giacadid: acadid,
		gidepid: depid,
		giqureid: qureid,
		gigenitemid: genitemid,
		giqupreid: qupreid,
		appropriatetyList: appropriatetyList
	};

	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvProperties",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addvdrinvpropdetailsuser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	$('#pllqouteno, #plgenitemva,#pracayr,#prltgetdept, .vdrinvpropval').removeClass('green-border');
	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === 0) {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === 0) {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}

	// --- Dynamic DB Table Properties Validation ---
	var appropriatetyList = [];
	var isPropertyValid = true;

	$(".vdrinvpropval").each(function() {
		let $input = $(this);
		let val = $input.val() ? $input.val().trim() : '';
		let propertyName = $input.closest('tr').find('td:first').text().trim();

		if (val === '' || val === 'null' || val === null) {
			alert("Please enter a value for " + propertyName);
			$input.addClass('green-border').focus();
			isPropertyValid = false;
			return false; // Breaks jQuery loop
		}

		appropriatetyList.push({
			qupripid: $input.data("qupripid"),
			gitpid: $input.data("gitpid"),
			value: val
		});
	});

	// If table properties validation failed, halt processing
	if (!isPropertyValid) {
		return false;
	}
	if (appropriatetyList.length === 0) {
		alert("The property list table contains no data.");
		return false;
	}

	let requestData = {
		giacadid: acadid,
		gidepid: depid,
		giqureid: qureid,
		gigenitemid: genitemid,
		giqupreid: qupreid,
		appropriatetyList: appropriatetyList
	};

	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvPropertiesUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

/*function addserialnos() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let serialnos = $('#serialNos').val();

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept, #serialNos').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === 0) {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === 0) {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === 0) {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === 0) {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (serialnos === 'null' || serialnos === '' || serialnos === null || serialnos === 0) {
		$('#serialNos').addClass('green-border');
		alert("Please enter the Serial Numbers");
		return false;
	}

	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"rawSerialNos": serialnos  // Sent as a raw string to parse in the servlet
	};

	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvSerialNos",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}*/

function addserialnos() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let serialnos = $('#serialNos').val();

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept, #serialNos').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	// Added .trim() check here to catch whitespace-only inputs safely
	else if (serialnos === 'null' || serialnos === null || serialnos.trim() === '') {
		$('#serialNos').addClass('green-border');
		alert("Please enter the Serial Numbers");
		return false;
	}

	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"rawSerialNos": serialnos.trim()  // Pass clean trimmed text string down stream
	};
	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvSerialNos",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addserialnosuser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let serialnos = $('#serialNos').val();

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept, #serialNos').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	// Added .trim() check here to catch whitespace-only inputs safely
	else if (serialnos === 'null' || serialnos === null || serialnos.trim() === '') {
		$('#serialNos').addClass('green-border');
		alert("Please enter the Serial Numbers");
		return false;
	}
	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"rawSerialNos": serialnos.trim()  // Pass clean trimmed text string down stream
	};
	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvSerialNosUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addinvoiceinfos() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let invoiceno = $('#vdrinvoiceno').val();
	let invoicedate = $('#vdrinvoicedate').val();
	let invqty = $('#invtotalquantity').val();
	let grdtotal = $('#grtotamount').val();

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}

	else if (invoiceno === 'null' || invoiceno === null || invoiceno.trim() === '') {
		$('#vdrinvoiceno').addClass('green-border');
		alert("Enter the proper Invoice Number");
		return false;
	}
	else if (invoicedate === 'null' || invoicedate === null || invoicedate.trim() === '') {
		$('#vdrinvoicedate').addClass('green-border');
		alert("Select the proper Invoice date");
		return false;
	}
	else if (invqty === 'null' || invqty === null || invqty.trim() === '') {
		$('#invtotalquantity').addClass('green-border');
		alert("Enter Vendor's Invoice Quantity");
		return false;
	}
	else if (grdtotal === 'null' || grdtotal === null || grdtotal.trim() === '') {
		$('#grtotamount').addClass('green-border');
		alert("Enter Vendor's Grand Total Amount");
		return false;
	}
	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"giinvoiceno": invoiceno,
		"giinvoicedate": invoicedate,
		"giinvqty": invqty,
		"gigrdtotal": grdtotal
	};
	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvoiceInformation",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);

			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addinvoiceinfosuser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let invoiceno = $('#vdrinvoiceno').val();
	let invoicedate = $('#vdrinvoicedate').val();
	let invqty = $('#invtotalquantity').val();
	let grdtotal = $('#grtotamount').val();

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}

	else if (invoiceno === 'null' || invoiceno === null || invoiceno.trim() === '') {
		$('#vdrinvoiceno').addClass('green-border');
		alert("Enter the proper Invoice Number");
		return false;
	}
	else if (invoicedate === 'null' || invoicedate === null || invoicedate.trim() === '') {
		$('#vdrinvoicedate').addClass('green-border');
		alert("Select the proper Invoice date");
		return false;
	}
	else if (invqty === 'null' || invqty === null || invqty.trim() === '') {
		$('#invtotalquantity').addClass('green-border');
		alert("Enter Vendor's Invoice Quantity");
		return false;
	}
	else if (grdtotal === 'null' || grdtotal === null || grdtotal.trim() === '') {
		$('#grtotamount').addClass('green-border');
		alert("Enter Vendor's Grand Total Amount");
		return false;
	}
	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"giinvoiceno": invoiceno,
		"giinvoicedate": invoicedate,
		"giinvqty": invqty,
		"gigrdtotal": grdtotal
	};
	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvoiceInformationUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);

			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function editvdrinvdetails() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "editvdrinvoiceinfos",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function editvdrinvdetailsuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "editvdrinvoiceinfosuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getquotbasinvdetauser')
	.on('change', '.getquotbasinvdetauser', function(e) {
		e.preventDefault();
		$('#invoicealltheitem').show();
		$('#invoiceindividualitem').hide();
		const qupreid = $('#pllqouteno').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetailsUser',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
								${item.genitemname}
								</option>`
					);
				});
				loadthevdrinvoiceinformationuser(qupreid);
				loadvdrinvoiceitemserialno(qupreid);
				loadvdrinvoiceitempropserialno(qupreid);
				loadvdrinvoicegeneralinformation(qupreid);
				loadvdrinvoicefile(qupreid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

function loadthevdrinvoiceinformationuser(qupreid) {
	let qureid = qupreid;
	if (!qureid) {
		alert("Refresh and try again");
		$('#pllqouteno').addClass('green-border');
		return;
	}
	$('#pracayr').removeClass('green-border');
	$('#prltgetdept').removeClass('green-border');
	$('#pllqouteno').removeClass('green-border');

	$.ajax({
		url: 'portal/VendorInvoiceDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qupreid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {

				let itemName = obj.itemname || 'Unknown Item';
				let propValue = obj.propvalue ? `<br><small class="text-dark text-bold">${obj.propvalue}</small>` : '';
				let hsnCode = obj.hsncode || '-';
				let invQty = obj.invqty || '0';
				let invUnit = obj.invunit || '';
				let invRate = obj.invrate || '0.00';
				let igst = obj.igstpercentage || '0';
				let gst = obj.gstpercentage || '0';
				let totalAmount = obj.totalamount || '0.00';
				let invId = obj.invid || '';

				rows += `<tr>
		                            <td>${i + 1}</td>
		                            <td>
		                                <strong>${itemName}</strong>
		                                ${propValue}
		                            </td>
		                            <td>${hsnCode}</td>
		                            <td class="text-center">${invQty} ${invUnit}</td>
		                            <td class="text-right">Rs. ${invRate}</td>
		                            <td class="text-center">${igst}%</td>
		                            <td class="text-center">${gst}%</td>
		                            <td class="text-right font-weight-bold text-danger">
		                                 Rs. ${totalAmount}
		                            </td>
		                            <td class="text-center">
		                               
		                                <button
		                                    class="btn btn-sm btn-danger"
		                                    onclick="delinvdetlinfouser('${invId}')">
		                                    <i class="fas fa-trash"></i>
		                                </button>
		                            </td>
		                        </tr>`;
			});

			if (rows === "") {
				rows = `<tr>
		                            <td colspan="9" class="text-center text-muted p-3">
		                                No Records Found
		                            </td>
		                        </tr>`;
			}
			$("#tbodyid").html(rows);
		},
		error: function(xhr, status, error) {
			alert("Failed to load Prepared Generic Item List");
		}
	});
}

$(document)
	.off('change', '.getquotbasinvdeta')
	.on('change', '.getquotbasinvdeta', function(e) {
		e.preventDefault();
		$('#invoicealltheitem').show();
		$('#invoiceindividualitem').hide();
		const qupreid = $('#pllqouteno').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
								${item.genitemname}
								</option>`
					);
				});
				loadthevdrinvoiceinformation(qupreid);
				loadvdrinvoiceitemserialno(qupreid);
				loadvdrinvoiceitempropserialno(qupreid);
				loadvdrinvoicegeneralinformation(qupreid);
				loadvdrinvoicefile(qupreid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

function loadthevdrinvoiceinformation(qupreid) {
	let qureid = qupreid;
	if (!qureid) {
		alert("Refresh and try again");
		$('#pllqouteno').addClass('green-border');
		return;
	}
	$('#pracayr').removeClass('green-border');
	$('#prltgetdept').removeClass('green-border');
	$('#pllqouteno').removeClass('green-border');

	$.ajax({
		url: 'portal/VendorInvoiceDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qupreid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {

				let itemName = obj.itemname || 'Unknown Item';
				let propValue = obj.propvalue ? `<br><small class="text-dark text-bold">${obj.propvalue}</small>` : '';
				let hsnCode = obj.hsncode || '-';
				let invQty = obj.invqty || '0';
				let invUnit = obj.invunit || '';
				let invRate = obj.invrate || '0.00';
				let igst = obj.igstpercentage || '0';
				let gst = obj.gstpercentage || '0';
				let totalAmount = obj.totalamount || '0.00';
				let invId = obj.invid || '';
				rows += `<tr><td>${i + 1}</td>
	                            <td>
	                                <strong>${itemName}</strong>
	                                ${propValue}
	                            </td>
	                            <td>${hsnCode}</td>
	                            <td class="text-center">${invQty} ${invUnit}</td>
	                            <td class="text-right">Rs. ${invRate}</td>
	                            <td class="text-center">${igst}%</td>
	                            <td class="text-center">${gst}%</td>
	                            <td class="text-right font-weight-bold text-danger">
	                                 Rs. ${totalAmount}
	                            </td>
	                            <td class="text-center">
	                               
	                                <button
	                                    class="btn btn-sm btn-danger"
	                                    onclick="delinvdetlinfo('${invId}')">
	                                    <i class="fas fa-trash"></i>
	                                </button>
	                            </td>
	                        </tr>`;
			});

			if (rows === "") {
				rows = `<tr>
	                            <td colspan="9" class="text-center text-muted p-3">
	                                No Records Found
	                            </td>
	                        </tr>`;
			}
			$("#tbodyid").html(rows);
		},
		error: function(xhr, status, error) {
			alert("Failed to load Prepared Generic Item List");
		}
	});
}


function loadvdrinvoiceitemserialno(qupreid) {
	let qureid = qupreid;
	if (!qureid) {
		alert("Refresh and try again");
		$('#pllqouteno').addClass('green-border');
		return;
	}
	$('#pracayr').removeClass('green-border');
	$('#prltgetdept').removeClass('green-border');
	$('#pllqouteno').removeClass('green-border');
	$.ajax({
		url: 'portal/VendorInvoiceItemSerialNoDetails',
		type: 'GET',
		dataType: 'json',
		data: { getqureid: qupreid },
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				rows += `<tr>
            <td class="align-middle text-center">
                ${i + 1}
            </td>
            <td class="align-middle">
                <div class="font-weight-bold">
                    ${obj.itemname}
                </div>
				<br>
				<small class="text-dark text-bold">${obj.propvalue || ""}</small>
            </td>
            <td> 
                <div style="max-height:140px;overflow-y:auto;font-size:13px;">
                    ${obj.serialno || ""}
                </div>
            </td></tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="4" class="text-center">
                    No Records Found
                </td>
            </tr>`;
			}
			$("#tbodyserialid").html(rows);
		},
		error: function(xhr, status, error) {
			//console.log(xhr.responseText);
			alert("Failed to load Prepared Generic Item List");
		}
	});
}

function loadvdrinvoiceitempropserialno(qupreid) {
	let qureid = qupreid;
	if (!qureid) {
		alert("Refresh and try again");
		$('#pllqouteno').addClass('green-border');
		return;
	}

	$('#pracayr').removeClass('green-border');
	$('#prltgetdept').removeClass('green-border');
	$('#pllqouteno').removeClass('green-border');

	$.ajax({
		url: 'portal/VendorInvoiceItemSpecSerialNoDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qupreid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				rows += `
        <tr>
            <td class="align-middle text-center">
                ${i + 1}
            </td>
            <td class="align-middle">
                <div class="font-weight-bold">
                    ${obj.itemname}
                </div>
				<br>
				<small class="text-dark text-bold">${obj.propvalue || ""}</small>
            </td>
            <td>
                <div style="max-height:140px;overflow-y:auto;font-size:13px;">
                    ${obj.specserialno || ""}
                </div>
            </td>
            
        </tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="3" class="text-center">
                    No Records Found
                </td>
            </tr>`;
			}
			$("#tbodyspecserialid").html(rows);
		},
		error: function(xhr, status, error) {
			//console.log(xhr.responseText);
			alert("Failed to load Prepared Generic Item List");
		}
	});
}

function loadvdrinvoicegeneralinformation(qupreid) {
	$('#viinvnoo').val("");
	$('#viinvdateo').val("");
	$('#vigrdtotqtyo').val("");
	$('#vigrdtotamto').val("");
	let qureid = qupreid;
	if (!qureid) {
		alert("Refresh and try again");
		$('#pllqouteno').addClass('green-border');
		return;
	}
	$('#pracayr').removeClass('green-border');
	$('#prltgetdept').removeClass('green-border');
	$('#pllqouteno').removeClass('green-border');

	$.ajax({
		url: 'portal/VendorInvoiceGeneralDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qupreid
		},
		success: function(data) {
			$.each(data, function(i, obj) {
				$('#viinvnoo').val(obj.invoiceno);
				$('#viinvdateo').val(obj.invdate);
				$('#vigrdtotqtyo').val(obj.invgrdqty);
				$('#vigrdtotamto').val("Rs. " + obj.invgrdtotal);
			});
		},
		error: function(xhr, status, error) {
			//console.log(xhr.responseText);
			alert("Failed to load Prepared Generic Item List");
			$('#viinvnoo').val("");
			$('#viinvdateo').val("");
			$('#vigrdtotqtyo').val("");
			$('#vigrdtotamto').val("");
		}
	});
}

$(document)
	.off('change', '.getitemindividetail')
	.on('change', '.getitemindividetail', function(e) {
		e.preventDefault();
		$('#invoiceindividualitem').show();
		$('#invoicealltheitem').hide();
		$('#hiddeninvid').val("");
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let gtqureid = $('#pllqouteno').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();

		if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
			alert("Select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
			$('#prltgetdept').addClass('green-border');
			alert("Select appropriate Department");
			return false;
		}
		else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
			$('#pllqouteno').addClass('green-border');
			alert("Select appropriate quotation no details");
			return false;
		}
		else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Select appropriate Generic Item Details");
			return false;
		}
		else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		$.ajax({
			url: 'portal/VendorInvoiceIndiviItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid,
				getgtqureid: gtqureid,
				getgenitemid: genitemid,
				getqupreid: qupreid
			},
			success: function(data) {
				if (data && data.length > 0) {
					$.each(data, function(i, obj) {

						let formattedDate = 'N/A';

						// 2. Check if the date is valid, then format to YYYY-MM-DD
						if (obj.invdate && obj.invdate !== 'N/A') {
							let parts = obj.invdate.split('-');
							formattedDate = `${parts[2]}-${parts[1]}-${parts[0]}`;
						}
						// Pricing Information
						$('#hiddeninvid').val(obj.invid || '');
						$('#vihsnsac').val(obj.hsncode || '');
						$('#viqty').val(obj.invqty || '0');
						$('#vidisc').val(obj.invdiscount || '0.00');
						$('#viunit').val(obj.invunit || '');
						$('#virate').val(obj.invrate || '0.00');
						$('#vitotamt').val(obj.totalamount || '0.00');
						// GST Information Split
						$('#viigst').val(obj.igstpercentage || '0.00');
						$('#vigst').val(obj.gstpercentage || '0');
						// Calculated fallback logic if CGST/SGST keys don't exist in bean
						var halfGst = obj.gstpercentage ? (parseFloat(obj.gstpercentage) / 2).toFixed(2) : '0.00';
						$('#vicgst').val(halfGst);
						$('#visgst').val(halfGst);
						// Serial Numbers
						// $('#viserialno').val(obj.serialno || 'No serial numbers tracked.');	
						// Invoice General Header Details
						$('#viinvno').val(obj.invoiceno || 'N/A');
						$('#viinvdate').val(formattedDate || 'N/A');
						$('#vigrdtotqty').val(obj.invgrdqty || 'N/A');
						$('#vigrdtotamt').val(obj.invgrdtotal || 'N/A');
					});
				} else {
					$('#hiddeninvid').val("");
					alert("No details found for the selected individual item.");
					// Reset fields
					$('#vihsnsac, #viqty, #vidisc, #viunit, #virate, #vitotamt, #viigst, #vigst, #vicgst, #visgst, #viinvno, #viinvdate, #vigrdtotqty, #vigrdtotamt').val('');
				}
				loadItemSpecifications(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemserialnos(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemspecserialnos(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemspecdetailsonly(gtqureid, acadid, depid, qupreid, genitemid);

			},
			error: function(xhr, status, error) {
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

function loadItemSpecifications(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicPropertyBody");
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading specifications...</td></tr>');
	$.ajax({
		url: 'VendorInvoiceItemPropertyDetails',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					// Safe fallbacks to prevent rendering undefined properties
					var propId = item.invitpropid || '';
					var propName = item.itempropertyname || 'Unknown Property';
					var propVal = item.propvalue || '';
					var rowHtml =
						'<tr class="property-row" data-id="' + propId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + propName + '</td>' +
						'    <td>' +
						'        <input type="text" class="form-control form-control-sm prop-input-value" value="' + propVal + '" />' +
						'    </td>' +
						'    <td class="text-center">' +
						'    <button class="btn btn-info btn-sm" onclick="updateindivdrinvoi(this, \'' + propId + '\')">' +
						'            <i class="fas fa-edit"></i>' +
						'    </button>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-warning p-3">No dynamic properties defined for this item.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading specifications.</td></tr>');
		}
	});
}

function loadItemSpecificationsqc(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicPropertyBody");
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading specifications...</td></tr>');
	$.ajax({
		url: 'VendorInvoiceItemPropertyDetails',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					// Safe fallbacks to prevent rendering undefined properties
					var propId = item.invitpropid || '';
					var propName = item.itempropertyname || 'Unknown Property';
					var propVal = item.propvalue || '';
					var rowHtml =
						'<tr class="property-row" data-id="' + propId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + propName + '</td>' +
						'    <td>' +
						'        <input type="text" class="form-control form-control-sm prop-input-value" value="' + propVal + '" />' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-warning p-3">No dynamic properties defined for this item.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading specifications.</td></tr>');
		}
	});
}

function loaditemserialnos(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicSerialnoBody");
	// Displays loading spinner across the modified 3-column layout
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
	$.ajax({
		url: 'VdrInvcItemSralNofrUpdat',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var snId = item.invsnid || '';
					var serialVal = item.serialno || '';
					var rowLabel = 'Serial No ' + (index + 1);
					var rowHtml =
						'<tr class="serial-row" data-snid="' + snId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
						'    <td><input type="text" class="form-control form-control-sm serial-input-value" value="' + serialVal + '" /></td><td>' +
						'    <button class="btn btn-info btn-sm btn-update-serial" onclick="updatesingleserialno(this, \'' + snId + '\')">' +
						'            <i class="fas fa-edit"></i>' +
						'        </button>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3">No serial numbers found for this item.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
		}
	});
}

function loaditemserialnosqc(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicSerialnoBody");
	// Displays loading spinner across the modified 3-column layout
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
	$.ajax({
		url: 'VdrInvcItemSralNofrUpdat',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var snId = item.invsnid || '';
					var serialVal = item.serialno || '';
					var rowLabel = 'Serial No ' + (index + 1);
					var rowHtml =
						'<tr class="serial-row" data-snid="' + snId + '">' +
						'<td class="align-middle font-weight-bold text-muted">' + rowLabel + '</td>' +
						'<td><input type="text" class="form-control form-control-sm serial-input-value" readonly value="' + serialVal + '" /></td>' +
						'<td><button class="btn btn-info btn-sm btn-update-serial" onclick="addtoqcdefectserialno(this, \'' + snId + '\')">' +
						'<i class="fas fa-bug"></i></button></td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3">No serial numbers found for this item.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
		}
	});
}

function loaditemspecserialnos(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicspecSerialnoBody");
	// Displays loading spinner across the modified 3-column layout
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
	$.ajax({
		url: 'VdrInvcItemSpecSralNofrUpdat', // need to change based on the item specifications
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var snId = item.invpropsnid || '';
					var propval = item.propvalue || '';
					var serialVal = item.serialno || '';
					var rowLabel = 'Serial No ' + (index + 1);
					var rowHtml =
						'<tr class="serial-row" data-invpropsnid="' + snId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
						'<td class="align-middle font-weight-bold text-muted text-sm">' + propval + '</td>' +
						'    <td>' +
						'        <input type="text" class="form-control form-control-sm serial-input-value" value="' + serialVal + '" />' +
						'    </td>' +
						'    <td>' +
						'        <button class="btn btn-info btn-sm btn-update-serial" onclick="updatesinglespecserialno(this, \'' + snId + '\')">' +
						'            <i class="fas fa-edit"></i>' +
						'        </button>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="4" class="text-center text-danger p-3">No serial numbers found for this item specification.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
		}
	});
}

function loaditemspecserialnosqc(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicspecSerialnoBody");
	// Displays loading spinner across the modified 3-column layout
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
	$.ajax({
		url: 'VdrInvcItemSpecSralNofrUpdat',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var snId = item.invpropsnid || '';
					var propval = item.propvalue || '';
					var serialVal = item.serialno || '';
					var rowLabel = 'Serial No ' + (index + 1);
					var rowHtml =
						'<tr class="serial-row" data-invpropsnid="' + snId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
						'<td class="align-middle font-weight-bold text-muted text-sm">' + propval + '</td>' +
						'    <td>' +
						'        <input type="text" class="form-control form-control-sm serial-input-value" value="' + serialVal + '" />' +
						'    </td>' +
						'    <td>' +
						'        <button class="btn btn-info btn-sm btn-update-serial" onclick="addqcinvprpdetails(this, \'' + snId + '\')">' +
						'            <i class="fas fa-bug"></i>' +
						'        </button>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="4" class="text-center text-danger p-3">No serial numbers found for this item specification.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
		}
	});
}

function loaditemspecdetailsonly(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	$.ajax({
		url: 'portal/GetInvoiceGenItemPropertyDetals',
		type: 'GET',
		dataType: 'json',
		data: {
			depid: adepid,
			acadid: aacadid,
			genitemidvalue: agenitemid,
			qureid: aqureid,
			getvqupreid: aqupreid
		},
		success: function(datavalue) {
			// 1. Handle Empty Array []
			if (!datavalue || datavalue.length === 0) {
				$("#upgenitemedit").html('<div class="text-muted text-center p-3">No list values found.</div>');
				return;
			}
			$('#upgenitemedit').empty();
			$('#upgenitemedit1').empty();
			$('#upgenitemedit').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			$('#upgenitemedit1').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			// Check whether there is at least one valid specification
			let hasValue = false;
			$.each(datavalue, function(index, item) {
				let val = item.invoicepropertyvalue;
				if (val != null && String(val).trim() !== '') {
					hasValue = true;
				}
			});
			if (!hasValue) {
				// No specification values found
				$('#itemsepcs').append(
					$('<option>', {
						value: '',
						text: 'Please go on below sub module'
					})
				);
			} else {
				// Add only valid specification values
				$.each(datavalue, function(index, item) {
					let val = item.invoicepropertyvalue;
					if (val == null || String(val).trim() === '') {
						return;
					}
					val = String(val).trim();
					let qupripid = item.qupripid || '';
					let gitpid = item.gitpid || '';
					let invitpropid = item.invitpropid || '';
					let option = $('<option>', {
						value: gitpid,
						text: val
					});
					option.attr('data-qupripid', qupripid);
					option.attr('data-invitpropid', invitpropid);
					$('#upgenitemedit').append(option);
					$('#upgenitemedit1').append(option);
				});
			}
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				$("#upgenitemedit").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
				$("#upgenitemedit1").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
			} else {
				$("#upgenitemedit").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
				$("#upgenitemedit1").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
			}
		}
	});
}

function loaditemspecdetailsonlyqc(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	$.ajax({
		url: 'portal/GetInvoiceGenItemPropertyDetals',
		type: 'GET',
		dataType: 'json',
		data: {
			depid: adepid,
			acadid: aacadid,
			genitemidvalue: agenitemid,
			qureid: aqureid,
			getvqupreid: aqupreid
		},
		success: function(datavalue) {
			// 1. Handle Empty Array []
			if (!datavalue || datavalue.length === 0) {
				$("#upgenitemedit").html('<div class="text-muted text-center p-3">No list values found.</div>');
				return;
			}
			$('#upgenitemedit').empty();
			$('#upgenitemedit1').empty();
			$('#upgenitemedit').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			$('#upgenitemedit1').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			// Check whether there is at least one valid specification
			let hasValue = false;
			$.each(datavalue, function(index, item) {
				let val = item.invoicepropertyvalue;
				if (val != null && String(val).trim() !== '') {
					hasValue = true;
				}
			});
			if (!hasValue) {
				// No specification values found
				$('#itemsepcs').append(
					$('<option>', {
						value: '',
						text: 'Please go on below sub module'
					})
				);
			} else {
				// Add only valid specification values
				$.each(datavalue, function(index, item) {
					let val = item.invoicepropertyvalue;
					if (val == null || String(val).trim() === '') {
						return;
					}
					val = String(val).trim();
					let qupripid = item.qupripid || '';
					let gitpid = item.gitpid || '';
					let invitpropid = item.invitpropid || '';
					let option = $('<option>', {
						value: gitpid,
						text: val
					});
					option.attr('data-qupripid', qupripid);
					option.attr('data-invitpropid', invitpropid);
					$('#upgenitemedit').append(option);
					$('#upgenitemedit1').append(option);
				});
			}
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				$("#upgenitemedit").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
				$("#upgenitemedit1").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
			} else {
				$("#upgenitemedit").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
				$("#upgenitemedit1").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
			}
		}
	});
}

$(document)
	.off('change', '.updategenitemspecdetail')
	.on('change', '.updategenitemspecdetail', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let gtqureid = $('#pllqouteno').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();
		let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');

		if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
			alert("Select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
			$('#prltgetdept').addClass('green-border');
			alert("Select appropriate Department");
			return false;
		}
		else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
			$('#pllqouteno').addClass('green-border');
			alert("Select appropriate quotation no details");
			return false;
		}
		else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Select appropriate Generic Item Details");
			return false;
		}
		else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}

		else if (invitpropid === 'null' || invitpropid === '' || invitpropid === null) {
			$('#upgenitemedit').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		var $tbody = $("#dynamicspecSerialnoBody");
		// Displays loading spinner across the modified 3-column layout
		$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
		$.ajax({
			url: 'VdrInvcItemSpecSralNofrUpdat', // need to change based on the item specifications
			type: 'GET',
			data: {
				getgtqureid: gtqureid,
				getacadid: acadid,
				getdepid: depid,
				getqupreid: qupreid,
				getgenitemid: genitemid,
				getinvitpropid: invitpropid
			},
			dataType: 'json',
			success: function(data) {
				$tbody.empty();
				if (data && data.length > 0) {
					$.each(data, function(index, item) {
						var snId = item.invpropsnid || '';
						var propval = item.propvalue || '';
						var serialVal = item.serialno || '';
						var rowLabel = 'Serial No ' + (index + 1);
						var rowHtml =
							'<tr class="serial-row" data-invpropsnid="' + snId + '">' +
							'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
							'<td class="align-middle font-weight-bold text-muted text-sm">' + propval + '</td>' +
							'<td><input type="text" class="form-control form-control-sm serial-input-value" value="' + serialVal + '" />' +
							'</td>' +
							'<td><button class="btn btn-info btn-sm btn-update-serial" onclick="updatesinglespecserialno(this, \'' + snId + '\')">' +
							'      <i class="fas fa-edit"></i></button></td>' +
							'</tr>';
						$tbody.append(rowHtml);

						//VdrInvcItemSpecAmountDetails:// need to write separate method here
					});
				} else {
					$tbody.html('<tr><td colspan="4" class="text-center text-danger p-3">No serial numbers found for this item specification.</td></tr>');
				}
				loadvdrgenitemspecdetails();
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error: ", error);
				$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
			}
		});
	});

function loaditemspecinvoicepdf(genitemname, filename) {
	let genname = genitemname;
	let filenamevalue = filename;
	if (!genname || genname === "Select Any One" || !filenamevalue) {
		return;
	}
	$("#invoicespecContainer").html('<div class="text-center p-3"><i class="fa fa-spinner fa-spin"></i> Extracting specifications from scanned PDF...</div>');
	$.ajax({
		url: 'portal/GetDetailsFrmVdrInvoice',
		type: 'GET',
		dataType: 'json',
		data: {
			itemName: genname,
			fileName: filenamevalue
		},
		success: function(data) {
			if (data && data.found) {
				var html = '<div class="row g-3">';
				var fields = [
					{ label: "HSN / SAC Code", id: "invHsn", val: data.hsn },
					{ label: "Quantity", id: "invQty", val: data.qty },
					{ label: "Unit", id: "invUnit", val: data.unit },
					{ label: "Rate", id: "invRate", val: data.rate },
					{ label: "Discount %", id: "invDisc", val: data.disc },
					{ label: "GST %", id: "invGst", val: data.gst },
					{ label: "CGST %", id: "invCgst", val: data.cgst },
					{ label: "SGST %", id: "invSgst", val: data.sgst },
					{ label: "IGST %", id: "invIgst", val: data.igst },
					{ label: "Total Amount", id: "invAmount", val: data.amount }
				];
				const fourColumnFields = [
					"gst",
					"cgst",
					"sgst",
					"igst"
				];
				$.each(fields, function(i, field) {
					let colClass = "col-md-4"; // Default: 3 columns per row
					if (fourColumnFields.includes(field.id)) {
						colClass = "col-md-3"; // 4 columns per row
					}
					html += `<div class="${colClass} mb-3">
					            <label class="form-label fw-bold text-secondary" for="${field.id}">
					                ${field.label}
					            </label>
					            <input type="text"
					                   id="${field.id}"
					                   name="${field.id}"
					                   class="form-control bg-light border-primary"
					                   value="${field.val || ''}"
					                   placeholder="Not detected">
					        </div>`;
				});
				html += '</div>';

			} else {
				var errorhtml = '<div class="row g-3">';
				var fields = [
					{ label: "HSN / SAC Code", id: "invHsn", val: "" },
					{ label: "Quantity", id: "invQty", val: "" },
					{ label: "Unit", id: "invUnit", val: "" },
					{ label: "Rate", id: "invRate", val: "" },
					{ label: "Discount %", id: "invDisc", val: "" },
					{ label: "GST %", id: "invGst", val: "" },
					{ label: "CGST %", id: "invCgst", val: "" },
					{ label: "SGST %", id: "invSgst", val: "" },
					{ label: "IGST %", id: "invIgst", val: "" },
					{ label: "Total Amount", id: "invAmount", val: "" }
				];
				const newfourColumnFields = ["gst", "cgst", "sgst", "igst"];
				$.each(fields, function(i, field) {
					let colClass = "col-md-4"; // Default: 3 columns per row
					if (newfourColumnFields.includes(field.id)) {
						colClass = "col-md-3"; // 4 columns per row
					}
					errorhtml += `<div class="${colClass} mb-3">
													    <label class="form-label fw-bold text-secondary" for="${field.id}">
													       ${field.label}
													     </label>
													      <input type="text" id="${field.id}" 
																 name="${field.id}"
																 class="form-control bg-light border-primary"
																 value="${field.val || ''}"
																 placeholder="Not detected">
																        </div>`;
				});
				errorhtml += '</div>';
				$("#invoicespecContainer").html(errorhtml);
				/*'<div class="alert alert-warning m-0"><i class="fa fa-exclamation-triangle"></i> Chosen item name could not be mapped to an entry inside the uploaded invoice file.</div>'*/

				$("#serialNos").val("");
			}
		},
		error: function(xhr, status, error) {
			// Read the exact technical text returned from your servlet container
			let errorMessage = "An unexpected error occurred.";
			try {
				if (xhr.responseText) {
					errorMessage = xhr.responseText;
				}
			} catch (e) { }
			$("#invoicespecContainer").html(`<div class="alert alert-danger m-0">
							<h5><i class="fa fa-times-circle"></i> OCR Script Execution Failure</h5>
								<p class="mb-1"><strong>Status Code:</strong> ${xhr.status} (${status})</p>
								<p class="mb-0 small text-dark bg-white p-2 border"><strong>Server Error Details:</strong> ${errorMessage}</p>
						</div>`);
		}
	});
}

function additemspecinvoicdetails() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#getinvoiceno').val();
	let invhsn = $('#invHsn').val();
	let invqty = $('#invQty').val();
	let invunit = $('#invUnit').val();
	let invrate = $('#invRate').val();
	let invgst = $('#invGst').val();
	let invigst = $('#invIgst').val();
	let invdiscount = $('#invDisc').val();
	let invtotal = $('#invAmount').val();

	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (invtotal === 'null' || invtotal === '' || invtotal === null) {
		$('#invAmount').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	if (invgst === 'null' || invgst === '' || invgst === null) {
		$('#invGst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	if (invigst === 'null' || invigst === '' || invigst === null) {
		$('#invIgst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#getinvoiceno', msg: 'invoice refresh and try again' },
		{ val: invhsn, id: '#invHsn', msg: 'hsn Refresh and try again' },
		{ val: invqty, id: '#invQty', msg: 'quantiy Refresh and try again' },
		{ val: invunit, id: '#invUnit', msg: 'unit Refresh and try again' },
		{ val: invrate, id: '#invRate', msg: 'rate Refresh and try again' },
		//{ val: invdiscount, id: '#invDisc', msg: 'Refresh and try again.' },
		{ val: invtotal, id: '#invAmount', msg: 'total Refresh and try again' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	// Append values to FormData
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno)
	fd.append('ginvhsn', invhsn);
	fd.append('ginvqty', invqty);
	fd.append('ginvunit', invunit);
	fd.append('ginvrate', invrate);
	fd.append('ginvdiscount', invdiscount);
	fd.append('ginvtotal', invtotal);
	fd.append('ginvgst', invgst);
	fd.append('ginvigst', invigst)
	$('#invHsn,#invQty,#invUnit,#invrate,#invdiscount,#invtotal,#invGst,#invIgst')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddInvoiceDetails",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function updateinvpricinfo() {
	let invid = $('#hiddeninvid').val();
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let gtqureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let hsnno = $('#vihsnsac').val();
	let qty = $('#viqty').val();
	let unit = $('#viunit').val();
	let rate = $('#virate').val();
	let discount = $('#vidisc').val();
	let totamt = $('#vitotamt').val();
	let igst = $('#viigst').val();
	let gst = $('#vigst').val();
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation no details");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item Details");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again ");
		return false;
	}
	else if (hsnno === 'null' || hsnno === '' || hsnno === null || hsnno === '0') {
		$('#vihsnsac').addClass('green-border');
		alert("Enter the Proper Value ");
		return false;
	}
	else if (qty === 'null' || qty === '' || qty === null || qty === '0') {
		$('#viqty').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (unit === 'null' || unit === '' || unit === null || unit === '0') {
		$('#viunit').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (rate === 'null' || rate === '' || rate === null || rate === '0') {
		$('#virate').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (discount === 'null' || discount === '' || discount === null || discount === '0') {
		$('#vidisc').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (totamt === 'null' || totamt === '' || totamt === null || totamt === '0') {
		$('#vitotamt').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (igst === 'null' || igst === '' || igst === null || igst === '0') {
		$('#viigst').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (gst === 'null' || gst === '' || gst === null || gst === '0') {
		$('#vigst').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}

	else if (invid === 'null' || invid === '' || invid === null || invid === '0') {
		$('#hiddeninvid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else {
		$('#pracayr, #prltgetdept, #pllqouteno, #plgenitemva, #vihsnsac, #viqty, #viunit, #virate, #vidisc, #vitotamt, #viigst, #vigst, #hiddeninvid').removeClass('green-border');
		let dataString1 = "invid=" + encodeURIComponent(invid) +
			"&acadid=" + encodeURIComponent(acadid) +
			"&depid=" + encodeURIComponent(depid) +
			"&qureid=" + encodeURIComponent(gtqureid) +
			"&genitemid=" + encodeURIComponent(genitemid) +
			"&hsnid=" + encodeURIComponent(hsnno) +
			"&quantity=" + encodeURIComponent(qty) +
			"&unit=" + encodeURIComponent(unit) +
			"&rate=" + encodeURIComponent(rate) +
			"&discount=" + encodeURIComponent(discount) +
			"&totalamount=" + encodeURIComponent(totamt) +
			"&igst=" + encodeURIComponent(igst) +
			"&gstrate=" + encodeURIComponent(gst);
		$.ajax({
			type: "POST",
			url: "portal/UpdatGenItemInvDetl",
			async: true,
			data: dataString1,
			success: function(data) {
				//$('#invoicePriceCardWrapper').load(window.location.href + ' #invoicePriceCardWrapper > *');
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: 0 // Smooth scroll back to top to read messages
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function updateinvpricinfouser() {
	let invid = $('#hiddeninvid').val();
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let gtqureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let hsnno = $('#vihsnsac').val();
	let qty = $('#viqty').val();
	let unit = $('#viunit').val();
	let rate = $('#virate').val();
	let discount = $('#vidisc').val();
	let totamt = $('#vitotamt').val();
	let igst = $('#viigst').val();
	let gst = $('#vigst').val();

	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation no details");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item Details");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again ");
		return false;
	}
	else if (hsnno === 'null' || hsnno === '' || hsnno === null || hsnno === '0') {
		$('#vihsnsac').addClass('green-border');
		alert("Enter the Proper Value ");
		return false;
	}
	else if (qty === 'null' || qty === '' || qty === null || qty === '0') {
		$('#viqty').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (unit === 'null' || unit === '' || unit === null || unit === '0') {
		$('#viunit').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (rate === 'null' || rate === '' || rate === null || rate === '0') {
		$('#virate').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (discount === 'null' || discount === '' || discount === null || discount === '0') {
		$('#vidisc').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (totamt === 'null' || totamt === '' || totamt === null || totamt === '0') {
		$('#vitotamt').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (igst === 'null' || igst === '' || igst === null || igst === '0') {
		$('#viigst').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}
	else if (gst === 'null' || gst === '' || gst === null || gst === '0') {
		$('#vigst').addClass('green-border');
		alert("Enter the Proper Value");
		return false;
	}

	else if (invid === 'null' || invid === '' || invid === null || invid === '0') {
		$('#hiddeninvid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else {
		$('#pracayr, #prltgetdept, #pllqouteno, #plgenitemva, #vihsnsac, #viqty, #viunit, #virate, #vidisc, #vitotamt, #viigst, #vigst, #hiddeninvid').removeClass('green-border');
		let dataString1 = "invid=" + encodeURIComponent(invid) +
			"&acadid=" + encodeURIComponent(acadid) +
			"&depid=" + encodeURIComponent(depid) +
			"&qureid=" + encodeURIComponent(gtqureid) +
			"&genitemid=" + encodeURIComponent(genitemid) +
			"&hsnid=" + encodeURIComponent(hsnno) +
			"&quantity=" + encodeURIComponent(qty) +
			"&unit=" + encodeURIComponent(unit) +
			"&rate=" + encodeURIComponent(rate) +
			"&discount=" + encodeURIComponent(discount) +
			"&totalamount=" + encodeURIComponent(totamt) +
			"&igst=" + encodeURIComponent(igst) +
			"&gstrate=" + encodeURIComponent(gst);
		$.ajax({
			type: "POST",
			url: "portal/UpdatGenItemInvDetlUser",
			async: true,
			data: dataString1,
			success: function(data) {
				//$('#invoicePriceCardWrapper').load(window.location.href + ' #invoicePriceCardWrapper > *');
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: 0 // Smooth scroll back to top to read messages
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function addgenitemproperserialnos() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let serialnos = $('#specserialNos').val();
	let qupripid = $('#itemsepcs').find(':selected').data('qupripid');
	let gitpid = $('#itemsepcs').val();
	let invitpropid = $('#itemsepcs').find(':selected').data('invitpropid');

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept, #serialNos').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	// Added .trim() check here to catch whitespace-only inputs safely
	else if (serialnos === 'null' || serialnos === null || serialnos.trim() === '') {
		$('#serialNos').addClass('green-border');
		alert("Please enter the Serial Numbers");
		return false;
	}
	else if (qupripid === 'null' || qupripid === null) {
		$('#itemsepcs').addClass('green-border');
		alert("Please select appropriate value");
		return false;
	}
	else if (gitpid === 'null' || gitpid === null || gitpid.trim() === '') {
		$('#itemsepcs').addClass('green-border');
		alert("Please select appropriate value");
		return false;
	}

	else if (invitpropid === 'null' || invitpropid === null) {
		$('#itemsepcs').addClass('green-border');
		alert("Please select appropriate value");
		return false;
	}

	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"qupripid": qupripid,
		"gitpid": gitpid,
		"invitpropid": invitpropid,
		"rawSerialNos": serialnos.trim()  // Pass clean trimmed text string down stream
	};

	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvSpecSerialNos",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addgenitemproperserialnosuser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let serialnos = $('#specserialNos').val();
	let qupripid = $('#itemsepcs').find(':selected').data('qupripid');
	let gitpid = $('#itemsepcs').val();
	let invitpropid = $('#itemsepcs').find(':selected').data('invitpropid');

	$('#pllqouteno, #plgenitemva, #pracayr, #prltgetdept, #serialNos').removeClass('green-border');

	// --- Primary Form Fields Validation ---
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	// Added .trim() check here to catch whitespace-only inputs safely
	else if (serialnos === 'null' || serialnos === null || serialnos.trim() === '') {
		$('#serialNos').addClass('green-border');
		alert("Please enter the Serial Numbers");
		return false;
	}
	else if (qupripid === 'null' || qupripid === null) {
		$('#itemsepcs').addClass('green-border');
		alert("Please select appropriate value");
		return false;
	}
	else if (gitpid === 'null' || gitpid === null || gitpid.trim() === '') {
		$('#itemsepcs').addClass('green-border');
		alert("Please select appropriate value");
		return false;
	}

	else if (invitpropid === 'null' || invitpropid === null) {
		$('#itemsepcs').addClass('green-border');
		alert("Please select appropriate value");
		return false;
	}

	// --- CONSTRUCT THE JSON PAYLOAD REQUEST OBJECT ---
	let requestData = {
		"giacadid": acadid,
		"gidepid": depid,
		"giqureid": qureid,
		"gigenitemid": genitemid,
		"giqupreid": qupreid,
		"qupripid": qupripid,
		"gitpid": gitpid,
		"invitpropid": invitpropid,
		"rawSerialNos": serialnos.trim()  // Pass clean trimmed text string down stream
	};

	$.ajax({
		type: "POST",
		url: "portal/AddVdrInvSpecSerialNosUser",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updateindivdrinvoi(buttonElement, propId) {
	if (!propId || propId.trim() === "") {
		alert("Invalid Property Selection. Please refresh and try again.");
		return false;
	}
	// Wrap the clicked button in a jQuery object
	let $button = $(buttonElement);
	// Move up to the containing table row, then search downward for the class
	let $currentRow = $button.closest("tr");
	let updatedValue = $currentRow.find(".prop-input-value").val();

	// Secondary fallback validation
	if (updatedValue === undefined || updatedValue === null) {
		alert("Unable to read specification value.");
		return false;
	}

	let dataString = "invitpropid=" + encodeURIComponent(propId) +
		"&propvalue=" + encodeURIComponent(updatedValue);

	$.ajax({
		type: "POST",
		url: "portal/UpdatGenItemInvPropValue",
		async: true,
		data: dataString,
		success: function(response) {
			if (response.trim() === "SUCCESS") {
				// Flash the updated row green as feedback
				$currentRow.css("background-color", "#d4edda");
				setTimeout(function() {
					$currentRow.css("background-color", "");
				}, 1000);
			} else {
				alert("Failed to update specification property: " + response);
			}
		},
		error: function(xhr, status, error) {
			alert("A network connection error occurred while modifying item property.");
		}
	});
}

function updateinvcgeninfo() {
	let invid = $('#hiddeninvid').val();
	let invNo = $('#viinvno').val();
	let invDate = $('#viinvdate').val();
	let grandQty = $('#vigrdtotqty').val();
	let grandAmt = $('#vigrdtotamt').val();

	// Validation checks
	if (!invNo || invNo.trim() === "" || invNo === 'null') {
		alert("Enter a valid Vendor Invoice Number.");
		$('#viinvno').addClass('green-border');
		return false;
	}
	if (!invDate || invDate.trim() === "" || invDate === 'null') {
		alert("Enter a valid Vendor Invoice Date.");
		$('#viinvdate').addClass('green-border');
		return false;
	}

	$('#viinvno, #viinvdate, #vigrdtotqty, #vigrdtotamt').removeClass('green-border');
	let dataString = "invid=" + encodeURIComponent(invid) +
		"&invno=" + encodeURIComponent(invNo) +
		"&invdate=" + encodeURIComponent(invDate) +
		"&invqty=" + encodeURIComponent(grandQty) +
		"&grandtotamt=" + encodeURIComponent(grandAmt);
	$.ajax({
		type: "POST",
		url: "portal/UpdatInvGenDetails",
		async: true,
		data: dataString,
		success: function(response) {
			if (response.trim() === "SUCCESS") {
				// Reload only the localized form component contents layout wrapper
				$('#vendorInvoiceMasterWrapper').load(window.location.href + ' #vendorInvoiceMasterWrapper > *', function() {
					alert("Vendor invoice master records saved successfully!");
				});
			} else {
				alert("Master update failed: " + response);
			}
		},
		error: function(xhr, status, error) {
			alert("A communication exception occurred while syncing master records.");
		}
	});
}

function updatesingleserialno(buttonElement, snId) {
	let $button = $(buttonElement);
	let $currentRow = $button.closest("tr");
	let updatedSerialVal = $currentRow.find(".serial-input-value").val();
	if (!updatedSerialVal || updatedSerialVal.trim() === "") {
		alert("Serial number cannot be blank.");
		return false;
	}
	let dataString = "invsnid=" + encodeURIComponent(snId) +
		"&serialno=" + encodeURIComponent(updatedSerialVal.trim());
	$.ajax({
		type: "POST",
		url: "portal/UpdateSingleSerialNumber",
		async: true,
		data: dataString,
		success: function(response) {
			if (response.trim() === "SUCCESS") {
				$currentRow.css("background-color", "#d4edda");
				setTimeout(function() { $currentRow.css("background-color", ""); }, 1000);
			} else {
				alert("Failed to update serial: " + response);
			}
		},
		error: function() {
			alert("Network connection error.");
		}
	});
}

function updatesinglespecserialno(buttonElement, snId) {
	let $button = $(buttonElement);
	let $currentRow = $button.closest("tr");
	let updatedSerialVal = $currentRow.find(".serial-input-value").val();
	if (!updatedSerialVal || updatedSerialVal.trim() === "") {
		alert("Serial number cannot be blank.");
		return false;
	}
	let dataString = "invpropsnid=" + encodeURIComponent(snId) +
		"&serialno=" + encodeURIComponent(updatedSerialVal.trim());
	$.ajax({
		type: "POST",
		url: "portal/UpdateSingleSpecSerialNumber",
		async: true,
		data: dataString,
		success: function(response) {
			if (response.trim() === "SUCCESS") {
				$currentRow.css("background-color", "#d4edda");
				setTimeout(function() { $currentRow.css("background-color", ""); }, 1000);
			} else {
				alert("Failed to update serial: " + response);
			}
		},
		error: function() {
			alert("Network connection error.");
		}
	});
}



function delinvdetlinfo(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteInvDetlInformations",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function addtoqcdefect() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#hiddeninvid').val();
	let invsnid = 'NA';
	let defectproduct = $('#difproduct').val();
	let description = $('#descdet').val();
	if (acadid === 'null' || acadid === '' || acadid === null) {
		$('#pracayr').addClass('green-border').focus();
		alert("Select the Academic year...!");
		return false;
	}
	if (depid === 'null' || depid === '' || depid === null) {
		$('#prltgetdept').addClass('green-border').focus();
		alert("Select the department...!");
		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#pllqouteno').addClass('green-border').focus();
		alert("Select the Quotation Register");
		return false;
	}
	if (qupreid === 'null' || qupreid === '' || qupreid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the Quotation Register");
		return false;
	}
	if (genitemid === 'null' || genitemid === '' || genitemid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the Generic Item");
		return false;
	}
	if (invoiceno === 'null' || invoiceno === '' || invoiceno === null) {
		alert("Refresh and try again");
		return false;
	}
	if (defectproduct === 'null' || defectproduct === '' || defectproduct === null || defectproduct === '0') {
		alert("Mention Defect product count");
		$('#difproduct').addClass('green-border').focus();
		return false;
	}

	if (description === 'null' || description === '' || description === null || description === '0') {
		alert("Enter the Description");
		$('#descdet').addClass('green-border').focus();
		return false;
	}
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#hiddeninvid', msg: 'Refresh and try again' },
		{ val: defectproduct, id: '#difproduct', msg: 'Enter the Defect Product' },
		{ val: description, id: '#descdet', msg: 'Enter the description Details' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	// Append values to FormData
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno);
	fd.append('ginvsnid', invsnid);
	fd.append('gdefectproduct', defectproduct);
	fd.append('gdescription', description);
	$('#pracayr,#prltgetdept,#qureid,#plgenitemva,#plgenitemva').removeClass('green-border');
	$.ajax({
		url: "portal/AddQualityCheck",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function addtoqcdefectserialno(buttonele, invsnid) {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#hiddeninvid').val();
	let getinvsnid = invsnid;
	if (acadid === 'null' || acadid === '' || acadid === null) {
		$('#pracayr').addClass('green-border').focus();
		alert("Select the Academic year...!");
		return false;
	}
	if (depid === 'null' || depid === '' || depid === null) {
		$('#prltgetdept').addClass('green-border').focus();
		alert("Select the department...!");
		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#pllqouteno').addClass('green-border').focus();
		alert("Select the Quotation Register");
		return false;
	}
	if (qupreid === 'null' || qupreid === '' || qupreid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the Quotation Register");
		return false;
	}
	if (genitemid === 'null' || genitemid === '' || genitemid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the Generic Item");
		return false;
	}
	if (invoiceno === 'null' || invoiceno === '' || invoiceno === null) {
		alert("Refresh and try again");
		return false;
	}
	if (getinvsnid === 'null' || getinvsnid === '' || getinvsnid === null || getinvsnid === '0') {
		alert("Refresh and try again");
		return false;
	}

	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#hiddeninvid', msg: 'Refresh and try again' },
		{ val: getinvsnid, id: '#di', msg: 'Refresh and try again' },
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno);
	fd.append('ginvsnid', invsnid);

	$('#pracayr,#prltgetdept,#qureid,#plgenitemva,#plgenitemva').removeClass('green-border');
	$.ajax({
		url: "portal/AddQualityCheckSerialNo",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function delinvdetlinfouser(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteInvDetlInformationsUser",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

$(document).off("click", "#expensecate").on("click", "#expensecate", function(e) {
	e.preventDefault();
	// Optional: Add a loading state for better UX
	var $wrapper = $(".content-wrapper");
	$.ajax({
		url: "portal/JSPFileHandler",
		type: "GET",
		data: { page: "incomexpendisetngs" },
		dataType: "html", // Explicitly expect HTML response
		success: function(result) {
			$wrapper.html(result);
		},
		error: function(xhr, status, error) {
			// Clear the loading spinner on error
			$wrapper.empty();
			// Enhanced error handling
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized to view this page.");
			} else if (xhr.status === 404) {
				alert("Error: The requested page could not be found.");
			} else {
				alert("An unexpected error occurred. Please try again later.");
			}
		}
	});
});

function addaccsettings() {
	let actype = $('#actype').val();
	let category = $('#category').val();
	let description = $('#description').val();
	let accsetstatus = "active";
	$('#actype, #category, #description').removeClass('green-border');
	// --- Primary Form Fields Validation ---
	if (actype === 'null' || actype === '' || actype === null || actype === '0') {
		alert("Select appropriate account type");
		$('#actype').addClass('green-border');
		return false;
	}
	else if (category === 'null' || category === '' || category === null || category === '0') {
		$('#category').addClass('green-border');
		alert(" Enter proper category");
		return false;
	}
	else if (description === 'null' || description === '' || description === null || description === '0') {
		$('#description').addClass('green-border');
		alert("Enter proper description");
		return false;
	}
	$.ajax({
		url: "portal/AddIncomExpensDetals",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify({
			actype: actype,
			category: category,
			description: description,
			accsetstatus: accsetstatus
		}),
		success: function(data) {
			$('.content-wrapper').html(data);

			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updaincdexpen(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateincmexpenscontent", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updataccsetngs() {
	let inexid = $("#udepid").val();
	let utype = $("#utype").val();
	let ucategory = $("#ucategory").val();
	let udescription = $("#udescription").val();

	let sta1 = $("#statusField").val();

	if (utype === 'null' || utype === '' || utype === null || utype === 0) {
		$('#utype').addClass('green-border');
		alert("Select Appropriate type");
	}
	else if (ucategory === 'null' || ucategory === '' || ucategory === null || ucategory === 0) {
		$('#ucategory').addClass('green-border');
		alert("Enter appropriate Category");
	}
	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#statusField').addClass();
		alert("Select appropriate Status");
	}
	else if (inexid === 'null' || inexid === '' || inexid === null) {
		alert("Refresh the page and try again");
	}
	else {
		$('#utype, #ucategory, #udescription').removeClass('green-border');
		dataString1 = "inexid=" + inexid + "&utype=" + utype + "&ucategory=" + ucategory + "&udescription=" + udescription + "&ustatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateIncomExpensDetals",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100 // adjust offset for header
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function delincexpensdetl(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteIncomandExpenseDetls",
		data: {
			diinexid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function incomexpendown() {
	// Debug contextPath
	if (typeof contextPath !== 'undefined') {
		window.location.href = contextPath + '/IncomExpensSetngsExcel';
	} else {
		console.error("contextPath is not defined!");
	}
}

function invoiceexpenditure() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "enterexpenditureterms",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function invoiceexpenditureuser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "enterexpendituretermsuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addexpensedetls() {

	var fd = new FormData();
	let fileInput = $('#invexpns')[0];
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let inexid = $('#excate').val();
	let selcategory = $('#excate').find("option:selected").text();
	let vehicletype = $('#vechitype').val();
	let unit = $('#exunitvalue').val();
	let quantity = $('#exqty').val();
	let weight = $('#exweight').val();
	let gst = $('#exgst').val();
	let grandtotamt = $('#exgrdtotamt').val();
	let description = $('#description').val();
	let status = "active";


	// Remove previous validation borders
	$('#pracayr, #prltgetdept, #pllqouteno, #excate, #examount, #description, #invexpns')
		.removeClass('green-border');


	// =========================================================
	// VALIDATION
	// =========================================================

	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {

		alert("Select appropriate Academic Year");

		$('#pracayr').addClass('green-border');

		return false;
	}


	if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select Proper Department");
		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select proper Quotation Number");
		return false;
	}
	if (inexid === 'null' || inexid === '' || inexid === null || inexid === '0') {
		$('#excate').addClass('green-border');
		alert("Select proper Expense Category");
		return false;
	}
	if (selcategory === 'null' ||
		selcategory === '' ||
		selcategory === null ||
		selcategory === '0') {
		$('#excate').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	if (vehicletype === 'null' ||
		vehicletype === '' ||
		vehicletype === null ||
		vehicletype === '0') {
		$('#vechitype').addClass('green-border');
		alert("Enter appropriate vehicle type");
		return false;
	}
	if (unit === 'null' ||
		unit === '' ||
		unit === null ||
		unit === '0') {

		$('#exunitvalue').addClass('green-border');

		alert("Enter appropriate unit");

		return false;
	}
	if (quantity === 'null' ||
		quantity === '' ||
		quantity === null) {
		$('#exqty').addClass('green-border');
		alert("Enter appropriate quantity in numbers");
		return false;
	}
	if (weight === 'null' ||
		weight === '' ||
		weight === null) {
		$('#exweight').addClass('green-border');
		alert("Enter appropriate weight");
		return false;
	}

	if (gst === 'null' ||
		gst === '' ||
		gst === null) {
		$('#exgst').addClass('green-border');
		alert("Enter appropriate GST Value");
		return false;
	}

	if (grandtotamt === 'null' ||
		grandtotamt === '' ||
		grandtotamt === null) {
		$('#exgrdtotamt').addClass('green-border');
		alert("Enter appropriate total amount");
		return false;
	}

	if (description === 'null' ||
		description === '' ||
		description === null ||
		description === '0') {
		$('#description').addClass('green-border');
		alert("Enter proper description");
		return false;
	}

	// =========================================================
	// FILE VALIDATION
	// =========================================================

	if (!fileInput || fileInput.files.length === 0) {
		alert("Attach concern file");
		$('#invexpns').addClass('green-border');
		return false;
	}
	// =========================================================
	// CREATE JSON OBJECT
	// =========================================================
	let jsonData = {
		acadid: acadid,
		depid: depid,
		qureid: qureid,
		inexid: inexid,
		selexcategory: selcategory,
		exvehicletype: vehicletype,
		exunit: unit,
		exquantity: quantity,
		exweight: weight,
		exgst: gst,
		exgrandtotamt: grandtotamt,
		description: description,
		accsetstatus: status
	};
	// =========================================================
	// ADD JSON TO FORMDATA
	// =========================================================
	fd.append(
		'data',
		new Blob(
			[JSON.stringify(jsonData)],
			{
				type: 'application/json'
			}
		)
	);
	// =========================================================
	// ADD FILE TO FORMDATA
	// =========================================================
	fd.append(
		'file',
		fileInput.files[0]
	);
	// =========================================================
	// AJAX REQUEST
	// =========================================================
	$.ajax({
		url: "portal/AddInvoiceExpenseDetals",
		type: "POST",
		data: fd,
		// IMPORTANT:
		// Do NOT set contentType to application/json
		contentType: false,
		// IMPORTANT:
		// jQuery must NOT convert FormData to query string
		processData: false,
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert(
					"Security Error: You are not authorized."
				);
			} else {
				console.error(
					"Error:",
					xhr.responseText
				);
				alert(
					"An unexpected error occurred. Please try again."
				);
			}
		}
	});


	return false;
}

function addexpensedetlsuser() {
	var fd = new FormData();
	let fileInput = $('#invexpns')[0];
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let inexid = $('#excate').val();
	let selcategory = $('#excate').find("option:selected").text();
	let vehicletype = $('#vechitype').val();
	let unit = $('#exunitvalue').val();
	let quantity = $('#exqty').val();
	let weight = $('#exweight').val();
	let gst = $('#exgst').val();
	let grandtotamt = $('#exgrdtotamt').val();
	let description = $('#description').val();
	let status = "active";
	// Remove previous validation borders
	$('#pracayr, #prltgetdept, #pllqouteno, #excate, #examount, #description, #invexpns')
		.removeClass('green-border');
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select Proper Department");
		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null || qureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select proper Quotation Number");
		return false;
	}
	if (inexid === 'null' || inexid === '' || inexid === null || inexid === '0') {
		$('#excate').addClass('green-border');
		alert("Select proper Expense Category");
		return false;
	}
	if (selcategory === 'null' ||
		selcategory === '' ||
		selcategory === null ||
		selcategory === '0') {
		$('#excate').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	if (vehicletype === 'null' ||
		vehicletype === '' ||
		vehicletype === null ||
		vehicletype === '0') {
		$('#vechitype').addClass('green-border');
		alert("Enter appropriate vehicle type");
		return false;
	}
	if (unit === 'null' ||
		unit === '' ||
		unit === null ||
		unit === '0') {
		$('#exunitvalue').addClass('green-border');
		alert("Enter appropriate unit");
		return false;
	}
	if (quantity === 'null' ||
		quantity === '' ||
		quantity === null) {
		$('#exqty').addClass('green-border');
		alert("Enter appropriate quantity in numbers");
		return false;
	}
	if (weight === 'null' ||
		weight === '' ||
		weight === null) {
		$('#exweight').addClass('green-border');
		alert("Enter appropriate weight");
		return false;
	}

	if (gst === 'null' ||
		gst === '' ||
		gst === null) {
		$('#exgst').addClass('green-border');
		alert("Enter appropriate GST Value");
		return false;
	}

	if (grandtotamt === 'null' ||
		grandtotamt === '' ||
		grandtotamt === null) {
		$('#exgrdtotamt').addClass('green-border');
		alert("Enter appropriate total amount");
		return false;
	}

	if (description === 'null' ||
		description === '' ||
		description === null ||
		description === '0') {
		$('#description').addClass('green-border');
		alert("Enter proper description");
		return false;
	}

	// =========================================================
	// FILE VALIDATION
	// =========================================================

	if (!fileInput || fileInput.files.length === 0) {
		alert("Attach concern file");
		$('#invexpns').addClass('green-border');
		return false;
	}
	// =========================================================
	// CREATE JSON OBJECT
	// =========================================================
	let jsonData = {
		acadid: acadid,
		depid: depid,
		qureid: qureid,
		inexid: inexid,
		selexcategory: selcategory,
		exvehicletype: vehicletype,
		exunit: unit,
		exquantity: quantity,
		exweight: weight,
		exgst: gst,
		exgrandtotamt: grandtotamt,
		description: description,
		accsetstatus: status
	};
	// =========================================================
	// ADD JSON TO FORMDATA
	// =========================================================
	fd.append(
		'data',
		new Blob(
			[JSON.stringify(jsonData)],
			{
				type: 'application/json'
			}
		)
	);
	// =========================================================
	// ADD FILE TO FORMDATA
	// =========================================================
	fd.append(
		'file',
		fileInput.files[0]
	);
	// =========================================================
	// AJAX REQUEST
	// =========================================================
	$.ajax({
		url: "portal/AddInvoiceExpenseDetalsUser",
		type: "POST",
		data: fd,
		// IMPORTANT:
		// Do NOT set contentType to application/json
		contentType: false,
		// IMPORTANT:
		// jQuery must NOT convert FormData to query string
		processData: false,
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert(
					"Security Error: You are not authorized."
				);
			} else {
				console.error(
					"Error:",
					xhr.responseText
				);
				alert(
					"An unexpected error occurred. Please try again."
				);
			}
		}
	});
	return false;
}

$(document)
	.off('change', '.getinvexpnslst')
	.on('change', '.getinvexpnslst', function(e) {
		e.preventDefault();
		let qureid = $("#pllqouteno").val();
		if (!qureid) {
			alert("Please select a quotation.");
			return;
		}
		var $tbody = $("#dynamicInvCateBody");
		$tbody.html(
			'<tr>' +
			'<td colspan="4" class="text-center p-3">' +
			'<i class="fas fa-spinner fa-spin"></i> Loading expenditure...' +
			'</td>' +
			'</tr>'
		);
		$.ajax({
			url: "QuoteBasedInvoiceExpenseDetails",
			type: "GET",
			dataType: "json",
			data: {
				getqureid: qureid
			},
			success: function(data) {
				$tbody.empty();
				if (Array.isArray(data) && data.length > 0) {
					$.each(data, function(index, item) {
						var invedidvalue = item.invexid || "";
						var expenseCate = item.category || "";
						var expenseamount = item.expenseamt || "";
						var rowHtml =
							'<tr class="serial-row" data-invexid="' + invedidvalue + '">' +
							'<td>' + (index + 1) + '</td>' +
							'<td>' + expenseCate + '</td>' +
							'<td>' +
							'<input type="text" class="form-control form-control-sm prop-input-value" value="' + expenseamount + '">' +
							'</td>' +
							'<td class="text-center">' +
							'<button type="button" class="btn btn-info btn-sm me-1" onclick="updatvdrinexpense(this,\'' + invedidvalue + '\')">' +
							'<i class="fas fa-edit"></i>' +
							'</button>' +
							'<button type="button" class="btn btn-danger btn-sm" onclick="delinvexpninfo(' + invedidvalue + ')">' +
							'<i class="fas fa-trash"></i>' +
							'</button>' +
							'</td>' +
							'</tr>';
						$tbody.append(rowHtml);
					});

					loadvdrinvoicefile(qureid);
				} else {
					$tbody.html(
						'<tr>' +
						'<td colspan="4" class="text-center text-warning p-3">' +
						'No invoice expense details found.' +
						'</td>' +
						'</tr>'
					);
					loadvdrinvoicefile(qureid);
				}
			},
			error: function(xhr, status, error) {
				console.log(xhr.responseText);
				$tbody.html(
					'<tr>' +
					'<td colspan="4" class="text-center text-danger p-3">' +
					'Failed to load invoice expense details.' +
					'</td>' +
					'</tr>'
				);
			}
		});
	});

$(document)
	.off('change', '.getinvexpnslstuser')
	.on('change', '.getinvexpnslstuser', function(e) {
		e.preventDefault();
		let qureid = $("#pllqouteno").val();
		if (!qureid) {
			alert("Please select a quotation.");
			return;
		}
		var $tbody = $("#dynamicInvCateBody");
		$tbody.html(
			'<tr>' +
			'<td colspan="4" class="text-center p-3">' +
			'<i class="fas fa-spinner fa-spin"></i> Loading expenditure...' +
			'</td>' +
			'</tr>'
		);
		$.ajax({
			url: "QuoteBasedInvoiceExpenseDetails",
			type: "GET",
			dataType: "json",
			data: {
				getqureid: qureid
			},
			success: function(data) {
				$tbody.empty();
				if (Array.isArray(data) && data.length > 0) {
					$.each(data, function(index, item) {
						var invedidvalue = item.invexid || "";
						var expenseCate = item.category || "";
						var expenseamount = item.expenseamt || "";
						var rowHtml =
							'<tr class="serial-row" data-invexid="' + invedidvalue + '">' +
							'<td>' + (index + 1) + '</td>' +
							'<td>' + expenseCate + '</td>' +
							'<td>' +
							'<input type="text" class="form-control form-control-sm prop-input-value" value="' + expenseamount + '">' +
							'</td>' +
							'<td class="text-center">' +
							'<button type="button" class="btn btn-info btn-sm me-1" onclick="updatvdrinexpense(this,\'' + invedidvalue + '\')">' +
							'<i class="fas fa-edit"></i>' +
							'</button>' +
							'<button type="button" class="btn btn-danger btn-sm" onclick="delinvexpninfouser(' + invedidvalue + ')">' +
							'<i class="fas fa-trash"></i>' +
							'</button>' +
							'</td>' +
							'</tr>';
						$tbody.append(rowHtml);
					});

					loadvdrinvoicefile(qureid);
				} else {
					$tbody.html(
						'<tr>' +
						'<td colspan="4" class="text-center text-warning p-3">' +
						'No invoice expense details found.' +
						'</td>' +
						'</tr>'
					);
					loadvdrinvoicefile(qureid);
				}
			},
			error: function(xhr, status, error) {
				console.log(xhr.responseText);
				$tbody.html(
					'<tr>' +
					'<td colspan="4" class="text-center text-danger p-3">' +
					'Failed to load invoice expense details.' +
					'</td>' +
					'</tr>'
				);
			}
		});
	});

function updatvdrinexpense(buttonElement, invexid) {
	if (!invexid || $.trim(invexid) === "") {
		alert("Invalid expense record.");
		return;
	}
	var $currentRow = $(buttonElement).closest("tr");
	// Get the edited amount
	var expenseamt = $.trim($currentRow.find(".prop-input-value").val());
	if (expenseamt === "") {
		alert("Please enter the expense amount.");
		$currentRow.find(".prop-input-value").focus();
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/UpdateInvoiceExpenseDetls",
		data: {
			invexid: invexid,
			expenseamt: expenseamt
		},
		success: function(response) {
			if ($.trim(response) === "SUCCESS") {
				$currentRow.css("background-color", "#d4edda");
				setTimeout(function() {
					$currentRow.css("background-color", "");
				}, 1000);
			} else {
				alert("Failed to update invoice expense.\n" + response);
			}
		},
		error: function(xhr, status, error) {
			console.error(xhr.responseText);
			alert("Unable to update invoice expense.");
		}
	});
}

function delinvexpninfo(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DelInvExpenseDetails",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function delinvexpninfouser(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DelInvExpenseDetailsUser",
		data: {
			dinvfaid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function loadvdrinvoicefile(qupreid) {
	$("#hfilename").val("");
	let quoteno = qupreid;
	let fileName;
	$("#hfilename").val("");
	$('#imkjcinvno').val("");
	$('#ivdrbusname').val("");
	$('#iinvdate').val("");
	$('#ivdrinvno').val("");
	$('#ivdrtotamt').val("");
	$('#ivdrtotqty').val("");
	$.ajax({
		url: 'portal/GetVdrInvoiceDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: quoteno,
		},
		success: function(data) {
			/*$.each(data, function(i, obj) {
				fileName = `${obj.filename}`;
				var pdfUrl = contextPathValue
					+ "/InvoiceFileDelivery"
					+ "?file=" + encodeURIComponent(fileName);
				$("#pdfFrame").attr("src", pdfUrl);
				//$("#pdfModal").modal("show");
			});*/

			$.each(data, function(i, obj) {
				invoicno = `${obj.invoiceno}`;
				vendorname = `${obj.businessname}`;
				let mkjcinvno = `${obj.mkjcinvoiceno}`;
				let invdate = `${obj.invdate}`;
				let grdtotamt = `${obj.grdtotamt}`;
				let invtotqty = `${obj.invqty}`;

				$('#imkjcinvno').val(mkjcinvno);
				$('#ivdrbusname').val(vendorname);
				$('#iinvdate').val(invdate);
				$('#ivdrinvno').val(invoicno);
				$('#ivdrtotamt').val(grdtotamt);
				$('#ivdrtotqty').val(invtotqty);
			});
			//$("#hfilename").val(fileName);
		},
		error: function(xhr, status, error) {
			//console.log(xhr.responseText);
			alert("Failed to load Prepared Generic Item List");
			$("#hfilename").val("");
			$('#imkjcinvno').val("");
			$('#ivdrbusname').val("");
			$('#iinvdate').val("");
			$('#ivdrinvno').val("");
			$('#ivdrtotamt').val("");
			$('#ivdrtotqty').val("");
		}
	});
}

function itemmodelphoto() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "uploaditemmodelphotos",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function itemmodelphotouser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "uploaditemmodelphotosuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getinvitemphotodetail')
	.on('change', '.getinvitemphotodetail', function(e) {
		e.preventDefault();
		$('#invoiceindividualitem').show();
		$('#invoicealltheitem').hide();
		$('#hiddeninvid').val("");
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let gtqureid = $('#pllqouteno').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();

		if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
			alert("Select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
			$('#prltgetdept').addClass('green-border');
			alert("Select appropriate Department");
			return false;
		}
		else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
			$('#pllqouteno').addClass('green-border');
			alert("Select appropriate quotation no details");
			return false;
		}
		else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Select appropriate Generic Item Details");
			return false;
		}
		else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		$.ajax({
			url: 'portal/VendorInvoiceIndiviItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid,
				getgtqureid: gtqureid,
				getgenitemid: genitemid,
				getqupreid: qupreid
			},
			success: function(data) {
				if (data && data.length > 0) {
					$.each(data, function(i, obj) {

						let formattedDate = 'N/A';

						// 2. Check if the date is valid, then format to YYYY-MM-DD
						if (obj.invdate && obj.invdate !== 'N/A') {
							let parts = obj.invdate.split('-');
							formattedDate = `${parts[2]}-${parts[1]}-${parts[0]}`;
						}
						// Pricing Information
						$('#hiddeninvid').val(obj.invid || '');
						$('#vihsnsac').val(obj.hsncode || '');
						$('#viqty').val(obj.invqty || '0');
						$('#vidisc').val(obj.invdiscount || '0.00');
						$('#viunit').val(obj.invunit || '');
						$('#virate').val(obj.invrate || '0.00');
						$('#vitotamt').val(obj.totalamount || '0.00');

						// GST Information Split
						$('#viigst').val(obj.igstpercentage || '0.00');
						$('#vigst').val(obj.gstpercentage || '0');

						// Calculated fallback logic if CGST/SGST keys don't exist in bean
						var halfGst = obj.gstpercentage ? (parseFloat(obj.gstpercentage) / 2).toFixed(2) : '0.00';
						$('#vicgst').val(halfGst);
						$('#visgst').val(halfGst);

						// Serial Numbers
						// $('#viserialno').val(obj.serialno || 'No serial numbers tracked.');	

						// Invoice General Header Details
						$('#viinvno').val(obj.invoiceno || 'N/A');
						$('#viinvdate').val(formattedDate || 'N/A');
						$('#vigrdtotqty').val(obj.invgrdqty || 'N/A');
						$('#vigrdtotamt').val(obj.invgrdtotal || 'N/A');
					});
				} else {
					$('#hiddeninvid').val("");
					alert("No details found for the selected individual item.");
					// Reset fields
					$('#vihsnsac, #viqty, #vidisc, #viunit, #virate, #vitotamt, #viigst, #vigst, #vicgst, #visgst, #viinvno, #viinvdate, #vigrdtotqty, #vigrdtotamt').val('');
				}
				loadinvItemSpecifications(gtqureid, acadid, depid, qupreid, genitemid);

			},
			error: function(xhr, status, error) {
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

function loadinvItemSpecifications(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicPropertyBody");
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading specifications...</td></tr>');
	$.ajax({
		url: 'VendorInvoiceItemPropertyDetails',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					// Safe fallbacks to prevent rendering undefined properties
					var propId = item.invitpropid || '';
					var propName = item.itempropertyname || 'Unknown Property';
					var propVal = item.propvalue || '';
					var rowHtml =
						'<tr class="property-row" data-id="' + propId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + propName + '</td>' +
						'    <td>' +
						'       <span>' + propVal + '</span>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-warning p-3">No dynamic properties defined for this item.</td></tr>');
			}
			loaditemspecdetailsonly(qureid, acadid, depid, qupreid, genitemid)
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading specifications.</td></tr>');
		}
	});
}

/*$("#itemImage").change(function () {
	const file = this.files[0];
	if (file) {
		const reader = new FileReader();
		reader.onload = function (e) {
			$("#previewImage")
				.attr("src", e.target.result)
				.show();
		};
		reader.readAsDataURL(file);
	}
});*/

$("#itemImage").on("change", function() {
	var file = this.files[0];
	if (!file) {
		return;
	}
	var maxSize = 50 * 1024; // 50 KB
	if (file.size > maxSize) {
		alert("Image size should not exceed 50 KB.");
		// Clear the selected file
		$(this).val("");
		// Hide and clear preview
		$("#previewImage")
			.attr("src", "")
			.hide();
		return;
	}
	// Preview image
	var reader = new FileReader();
	reader.onload = function(e) {
		$("#previewImage")
			.attr("src", e.target.result)
			.show();
	};
	reader.readAsDataURL(file);
});

function loaditemmodelimage(qureid, acadid, depid) {
	$.ajax({
		url: 'ItemModelImageDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				let displayBrand = (obj.brandvalue) ? `${obj.brandvalue}` : 'N/A';
				let imageUrl = `GenericItemModelImageDelivery?file=${encodeURIComponent(obj.filename)}`;
				rows += `
                    <tr>
                        <td>${i + 1}</td>
                        <td><img src="${imageUrl}" alt="Item Image" class="img-thumbnail" 
						style="max-height: 50px; min-width: 50px; object-fit: cover;">
                        </td>
                        <td>${obj.genitemname}</td>
                        <td>${displayBrand}</td>
                        <td>
                            <button class="btn btn-danger btn-sm"
                                    id="${obj.itmmdlimgid}"
									onclick="delitmmdl(this.id)"> 
								<i class="fas fa-trash"></i> Delete
                            </button>
                        </td>
                    </tr>`;
			});

			if (rows === "") {
				rows = `<tr class="empty"><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}

			// Targets the exact tbody ID from your HTML layout
			$("#item-model-info").html(rows);
		},
		error: function(xhr, status, error) {
			console.error("Failed to load item model images: ", error);
		}
	});
}

$("#btnUpload").click(function() {
	var file = $("#itemImage")[0].files[0];
	if (!file) {
		alert("Please select an image.");
		return;
	}
	var genitemid =
		$("#plgenitemva option:selected").data("genitemid");
	var formData = new FormData();
	formData.append("itemImage", file);
	formData.append("qureid", $("#pllqouteno").val());
	formData.append("genitemid", genitemid);
	formData.append("acadid", $("#pracayr").val());
	formData.append("depid", $("#prltgetdept").val());
	$.ajax({
		url: "AddGenItemPhotoUpload",
		type: "POST",
		data: formData,
		processData: false,
		contentType: false,
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Upload failed.");
		}
	});
});

$("#btnUploaduser").click(function() {
	var file = $("#itemImage")[0].files[0];
	if (!file) {
		alert("Please select an image.");
		return;
	}
	var genitemid =
		$("#plgenitemva option:selected").data("genitemid");
	var formData = new FormData();
	formData.append("itemImage", file);
	formData.append("qureid", $("#pllqouteno").val());
	formData.append("genitemid", genitemid);
	formData.append("acadid", $("#pracayr").val());
	formData.append("depid", $("#prltgetdept").val());
	$.ajax({
		url: "AddGenItemPhotoUploadUser",
		type: "POST",
		data: formData,
		processData: false,
		contentType: false,
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Upload failed.");
		}
	});
});

function delitmmdl(itemidvalue) {
	var itmmdlimgid = itemidvalue;
	if (!itmmdlimgid) {
		alert("Generic Item Model Image ID is missing.");
		return;
	}
	if (!confirm("Are you sure you want to delete this image?")) {
		return;
	}
	$.ajax({
		url: "DeleteGenItemModelImage",
		type: "POST",
		data: {
			itmmdlimgid: itmmdlimgid
		},
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Image deletion failed.");
		}
	});
}

function invoicewarrantdtl() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "enterwarrantyterms",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function invoicewarrantdtluser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "enterwarrantytermsuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getwarindiitemdetails')
	.on('change', '.getwarindiitemdetails', function(e) {
		e.preventDefault();
		const qupreid = $('#pllqouteno').val();
		const acadid = $('#pracayr').val();
		const depid = $('#prltgetdept').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
								${item.genitemname}
								</option>`
					);
				});
				loaditemmodelimage(qupreid, acadid, depid)
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

$(document)
	.off('change', '.getwarindiitemdetailsuser')
	.on('change', '.getwarindiitemdetailsuser', function(e) {
		e.preventDefault();
		const qupreid = $('#pllqouteno').val();
		const acadid = $('#pracayr').val();
		const depid = $('#prltgetdept').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetailsUser',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
									${item.genitemname}
									</option>`
					);
				});
				loaditemmodelimage(qupreid, acadid, depid)
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

$(document)
	.off('change', '#viinstaldate, #duraterm, #durationno')
	.on('change', '#viinstaldate, #duraterm, #durationno', function() {
		let installDate = $('#viinstaldate').val();
		let term = $('#duraterm').val();
		let duration = $('#durationno').val();
		if (!installDate) {
			$('#viinstaldate').addClass('green-border');
			return;
		}
		if (!term) {
			$('#duraterm').addClass('green-border');
			return;
		}
		if (duration === '' || duration === null) {
			$('#durationno').addClass('green-border');
			return;
		}
		$('#viinstaldate, #duraterm, #durationno').removeClass('green-border');
		// HTML date input gives YYYY-MM-DD
		let expiryDate = new Date(installDate + 'T00:00:00');
		duration = parseInt(duration, 10);
		// Calculate based on term
		if (term === 'days') {
			expiryDate.setDate(expiryDate.getDate() + duration);
		} else if (term === 'months') {
			expiryDate.setMonth(expiryDate.getMonth() + duration);
		} else if (term === 'years') {
			expiryDate.setFullYear(expiryDate.getFullYear() + duration);
		}
		// Format DD/MM/YYYY
		let day = String(expiryDate.getDate()).padStart(2, '0');
		let month = String(expiryDate.getMonth() + 1).padStart(2, '0');
		let year = expiryDate.getFullYear();
		//let formattedDate = day + '/' + month + '/' + year;
		let formattedDate = year + '-' + month + '-' + day;
		// Set expiry date
		$('#viexpirdate').val(formattedDate);
	});

function enteritemwartyinfodetl() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let gtqureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let datedetl = $('#iinvdate').val();
	let instldate = $('#viinstaldate').val();
	let durationterm = $('#duraterm').val();
	let durationno = $('#durationno').val();
	let wartydate = $('#viexpirdate').val();
	let description = $('#description').val();
	$('#pracayr, #prltgetdept, #pllqouteno, #plgenitemva, #iinvdate, #viinstaldate, #duraterm, #durationno, #viexpirdate, #description').removeClass('green-border');
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the appropriate department' },
		{ val: gtqureid, id: '#qureid', msg: 'Select the appropriate quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the appropriate generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the appropriate generic item' },
		{ val: datedetl, id: '#iinvdate', msg: 'Invoice Date is missing or Refresh and try again' },
		{ val: instldate, id: '#viinstaldate', msg: 'Installation Date is missing' },
		{ val: durationterm, id: '#duraterm', msg: 'Select the appropriate duration term' },
		{ val: durationno, id: '#durationno', msg: 'Select the appropriate duration number' },
		{ val: wartydate, id: '#viexpirdate', msg: 'Refresh and try again' },
		{ val: description, id: '#description', msg: 'Enter the appropriate description' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	fd.append('waacadid', acadid);
	fd.append('wadepid', depid);
	fd.append('wagtqureid', gtqureid);
	fd.append('wagenitemid', genitemid);
	fd.append('wagqupreid', qupreid);
	fd.append('waqupreid', qupreid)
	fd.append('wadatedetl', datedetl);
	fd.append('wainstldate', instldate);
	fd.append('wadurationterm', durationterm);
	fd.append('wadurationno', durationno);
	fd.append('wawartydate', wartydate);
	fd.append('wadescription', description);
	$.ajax({
		type: "POST",
		url: "portal/AddWarrantyDetails",
		data: fd,
		async: true,
		processData: false,
		contentType: false,
		success: function(data) {
			//$('#invoicePriceCardWrapper').load(window.location.href + ' #invoicePriceCardWrapper > *');
			$(".content-wrapper").html(data);
			$('html, body').animate({
				scrollTop: 0 // Smooth scroll back to top to read messages
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function enteritemwartyinfodetluser() {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let gtqureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let datedetl = $('#iinvdate').val();
	let instldate = $('#viinstaldate').val();
	let durationterm = $('#duraterm').val();
	let durationno = $('#durationno').val();
	let wartydate = $('#viexpirdate').val();
	let description = $('#description').val();
	$('#pracayr, #prltgetdept, #pllqouteno, #plgenitemva, #iinvdate, #viinstaldate, #duraterm, #durationno, #viexpirdate, #description').removeClass('green-border');
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the appropriate academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the appropriate department' },
		{ val: gtqureid, id: '#qureid', msg: 'Select the appropriate quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the appropriate generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the appropriate generic item' },
		{ val: datedetl, id: '#iinvdate', msg: 'Invoice Date is missing or Refresh and try again' },
		{ val: instldate, id: '#viinstaldate', msg: 'Installation Date is missing' },
		{ val: durationterm, id: '#duraterm', msg: 'Select the appropriate duration term' },
		{ val: durationno, id: '#durationno', msg: 'Select the appropriate duration number' },
		{ val: wartydate, id: '#viexpirdate', msg: 'Refresh and try again' },
		{ val: description, id: '#description', msg: 'Enter the appropriate description' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	fd.append('waacadid', acadid);
	fd.append('wadepid', depid);
	fd.append('wagtqureid', gtqureid);
	fd.append('wagenitemid', genitemid);
	fd.append('wagqupreid', qupreid);
	fd.append('waqupreid', qupreid)
	fd.append('wadatedetl', datedetl);
	fd.append('wainstldate', instldate);
	fd.append('wadurationterm', durationterm);
	fd.append('wadurationno', durationno);
	fd.append('wawartydate', wartydate);
	fd.append('wadescription', description);
	$.ajax({
		type: "POST",
		url: "portal/AddWarrantyDetails",
		data: fd,
		async: true,
		processData: false,
		contentType: false,
		success: function(data) {
			//$('#invoicePriceCardWrapper').load(window.location.href + ' #invoicePriceCardWrapper > *');
			$(".content-wrapper").html(data);
			$('html, body').animate({
				scrollTop: 0 // Smooth scroll back to top to read messages
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function viewinvwarinfo() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "viewinvwarterms",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function viewinvwarinfouser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "viewinvwartermsuser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(document)
	.off('change', '.getwarrantyinfo')
	.on('change', '.getwarrantyinfo', function(e) {
		e.preventDefault();
		const qureid = $('#pllqouteno').val();

		if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
								${item.genitemname}
								</option>`
					);
				});
				loadwarinfos(qureid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

$(document)
	.off('change', '.getwarrantyinfouser')
	.on('change', '.getwarrantyinfouser', function(e) {
		e.preventDefault();
		const qureid = $('#pllqouteno').val();

		if (!qureid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qureid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
									${item.genitemname}
									</option>`
					);
				});
				loadwarinfosuser(qureid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

function loadwarinfos(qureid, acadid, depid) {
	$.ajax({
		url: 'GetQuotWarntyInfo',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				let imageUrl = `GenericItemModelImageDelivery?file=${encodeURIComponent(obj.genitemmodelimage)}`;
				rows += `<tr><td>${i + 1}</td>
					<td><img src="${imageUrl}" alt="Item Image" class="img-thumbnail" style="max-height: 50px; min-width: 50px; object-fit: cover;">
	                </td>
					<td>${obj.genericitem}</td>        
					<td>${obj.installationdate}</td>
	                        <td>${obj.durationno} ${obj.durationterm} </td>
							<td title="${obj.description}">${obj.warrantydate}</td>
	                        <td><button class="btn btn-danger btn-sm"
	                                    id="${obj.invwaid}"
										onclick="delitmwarinfos(this.id)"> 
									<i class="fas fa-trash"></i> Delete
	                            </button></td></tr>`;
			});
			if (rows === "") {
				rows = `<tr class="empty"><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#item-model-info").html(rows);
		},
		error: function(xhr, status, error) {
			console.error("Failed to load item model images: ", error);
		}
	});
}

function loadwarinfosuser(qureid, acadid, depid) {
	$.ajax({
		url: 'GetQuotWarntyInfo',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				let imageUrl = `GenericItemModelImageDelivery?file=${encodeURIComponent(obj.genitemmodelimage)}`;
				rows += `<tr><td>${i + 1}</td>
					<td><img src="${imageUrl}" alt="Item Image" class="img-thumbnail" style="max-height: 50px; min-width: 50px; object-fit: cover;">
	                </td>
					<td>${obj.genericitem}</td>        
					<td>${obj.installationdate}</td>
	                        <td>${obj.durationno} ${obj.durationterm} </td>
							<td title="${obj.description}">${obj.warrantydate}</td>
	                        <td><button class="btn btn-danger btn-sm"
	                                    id="${obj.invwaid}"
										onclick="delitmwarinfosuser(this.id)"> 
									<i class="fas fa-trash"></i> Delete
	                            </button></td></tr>`;
			});
			if (rows === "") {
				rows = `<tr class="empty"><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}
			$("#item-model-info").html(rows);
		},
		error: function(xhr, status, error) {
			console.error("Failed to load item model images: ", error);
		}
	});
}

function delitmwarinfos(itemidvalue) {
	var invwaid = itemidvalue;
	if (!invwaid) {
		alert("Item Based Warranty information is missed");
		return;
	}
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		url: "DeleteGenItemWarInfos",
		type: "POST",
		data: {
			diinvwaid: invwaid
		},
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Image deletion failed.");
		}
	});
}

function delitmwarinfosuser(itemidvalue) {
	var invwaid = itemidvalue;
	if (!invwaid) {
		alert("Item Based Warranty information is missed");
		return;
	}
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		url: "DeleteGenItemWarInfosUser",
		type: "POST",
		data: {
			diinvwaid: invwaid
		},
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Image deletion failed.");
		}
	});
}

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#invoicereport").on("click", "#invoicereport", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "vdrinvoicereport" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#invoicereportuser").on("click", "#invoicereportuser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "vdrinvoicereportuser" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document)
	.off('click', '#downAcaYearExcelInvDetls')
	.on('click', '#downAcaYearExcelInvDetls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		/*if (depid == null || depid.trim() === "") {
			alert("Please select Department");
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}*/
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/InvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downdepwiseexclinvdls')
	.on('click', '#downdepwiseexclinvdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/InvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downdepwiseexclinvdlsuser')
	.on('click', '#downdepwiseexclinvdlsuser', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/InvoiceReportExcelUser'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downqutenowiexclinvdls')
	.on('click', '#downqutenowiexclinvdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();

		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').removeClass('green-border');
			$('#pllqouteno').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/InvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downallvdrexclinvdls')
	.on('click', '#downallvdrexclinvdls', function(e) {
		e.preventDefault();
		let vdrid = $('#prllvendorlist').val();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		$('#prllvendorlist').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/InvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));

		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downfiltrvdrexclinvdls')
	.on('click', '#downfiltrvdrexclinvdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		let vdrid = $('#prllvendorlist').val();

		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');

		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/InvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));

		$('body').append(form);
		form.submit();
	});

$(document).ready(function() {
	$(document).off("click", "#datewiseinvoicereport").on("click", "#datewiseinvoicereport", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "datewisevdrinvoicereport" },
			dataType: "html",
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document)
	.off('click', '#downAcaYeardateExcelInvDetls')
	.on('click', '#downAcaYeardateExcelInvDetls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let startdate = $('#startdatevalue').val();
		let enddate = $('#enddatevalue').val();
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (startdate == null || startdate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').addClass('green-border');
			alert("Enter Starting Date Value");
			return false;
		}
		if (enddate == null || enddate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').removeClass('green-border');
			$('#enddatevalue').addClass('green-border');
			alert("Enter Ending Date Value");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#startdatevalue').removeClass('green-border');
		$('#enddatevalue').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/DateWiseInvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'startdate',
			value: startdate
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'enddate',
			value: enddate
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downdepwisedateexclinvdls')
	.on('click', '#downdepwisedateexclinvdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let startdate = $('#startdatevalue').val();
		let enddate = $('#enddatevalue').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}

		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		if (startdate == null || startdate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').addClass('green-border');
			alert("Enter Starting Date Value");
			return false;
		}
		if (enddate == null || enddate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').removeClass('green-border');
			$('#enddatevalue').addClass('green-border');
			alert("Enter Ending Date Value");
			return false;
		}

		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#startdatevalue').removeClass('green-border');
		$('#enddatevalue').removeClass('green-border');
		/*if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}*/
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/DateWiseInvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'startdate',
			value: startdate
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'enddate',
			value: enddate
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downallvdrdateexclinvdls')
	.on('click', '#downallvdrdateexclinvdls', function(e) {
		e.preventDefault();
		let vdrid = $('#prllvendorlist').val();
		let startdate = $('#startdatevalue').val();
		let enddate = $('#enddatevalue').val();
		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		if (startdate == null || startdate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').addClass('green-border');
			alert("Enter Starting Date Value");
			return false;
		}
		if (enddate == null || enddate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').removeClass('green-border');
			$('#enddatevalue').addClass('green-border');
			alert("Enter Ending Date Value");
			return false;
		}
		$('#prllvendorlist').removeClass('green-border');
		$('#startdatevalue').removeClass('green-border');
		$('#enddatevalue').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/DateWiseInvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'startdate',
			value: startdate
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'enddate',
			value: enddate
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downfiltrvdrdateexclinvdls')
	.on('click', '#downfiltrvdrdateexclinvdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		let vdrid = $('#prllvendorlist').val();
		let startdate = $('#startdatevalue').val();
		let enddate = $('#enddatevalue').val();
		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		if (startdate == null || startdate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').addClass('green-border');
			alert("Enter Starting Date Value");
			return false;
		}
		if (enddate == null || enddate.trim() === "") {
			$('#pracayr').removeClass('green-border');
			$('#startdatevalue').removeClass('green-border');
			$('#enddatevalue').addClass('green-border');
			alert("Enter Ending Date Value");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#prllvendorlist').removeClass('green-border');
		$('#startdatevalue').removeClass('green-border');
		$('#enddatevalue').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/DateWiseInvoiceReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'startdate',
			value: startdate
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'enddate',
			value: enddate
		}));

		$('body').append(form);
		form.submit();
	});

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#dashbordpag").on("click", "#dashbordpag", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "dashboardpage" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function additemspecinvoiceamtdetails() {
	let acadid = $('#pracayr').val();
	console.log("selected academic year " + acadid);
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#getinvoiceno').val();
	//let invhsn = $('#ocrInvHsn').val();
	let invqty = $('#ocrInvQty').val();
	let invunit = $('#ocrInvUnit').val();
	let invrate = $('#ocrInvRate').val();
	let invgst = $('#ocrInvGst').val();
	let invigst = $('#ocrInvIgst').val();
	let invdiscount = $('#ocrInvDisc').val();
	let invtotal = $('#ocrInvAmount').val();
	let qupripid = $('#itemsepcs').find(':selected').data('qupripid');
	let gitpid = $('#itemsepcs').val();
	let invitpropid = $('#itemsepcs').find(':selected').data('invitpropid');

	$('.green-border').removeClass('green-border');

	// Quotation validation
	if (invtotal === 'null' || invtotal === '' || invtotal === null) {
		$('#ocrInvAmount').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}

	if (invgst === 'null' || invgst === '' || invgst === null) {
		$('#ocrInvGst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}

	if (invigst === 'null' || invigst === '' || invigst === null) {
		$('#ocrInvIgst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}

	var fd = new FormData();

	function isEmpty(v) {
		return v === undefined ||
			v === null ||
			v === '' ||
			v === 'null' ||
			Number(v) === 0;
	}

	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#getinvoiceno', msg: 'invoice refresh and try again' },
		//{ val: invhsn, id: '#ocrInvHsn', msg: 'hsn Refresh and try again' },
		{ val: invqty, id: '#ocrInvQty', msg: 'quantiy Refresh and try again' },
		{ val: invunit, id: '#ocrInvUnit', msg: 'unit Refresh and try again' },
		{ val: invrate, id: '#ocrInvRate', msg: 'rate Refresh and try again' },
		//	{ val: invdiscount, id: '#ocrInvDisc', msg: 'Refresh and try again.' },
		{ val: invtotal, id: '#ocrInvAmount', msg: 'total Refresh and try again' },
		{ val: qupripid, id: '#itemsepcs', msg: 'Select the appropriate item specification' },
		{ val: gitpid, id: '#itemsepcs', msg: 'Refresh and try again' },
		{ val: invitpropid, id: '#itemsepcs', msg: 'Refresh and try again' },
	];

	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	// Append values to FormData
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno);
	//fd.append('ginvhsn', invhsn);
	fd.append('ginvqty', invqty);
	fd.append('ginvunit', invunit);
	fd.append('ginvrate', invrate);
	fd.append('ginvdiscount', invdiscount);
	fd.append('ginvtotal', invtotal);
	fd.append('ginvgst', invgst);
	fd.append('ginvigst', invigst);
	fd.append('gqupripid', qupripid);
	fd.append('ggitpid', gitpid);
	fd.append('ginvitpropid', invitpropid);

	$('#ocrInvHsn,#ocrInvQty,#ocrInvUnit,#ocrInvRate,#ocrInvDisc,#ocrInvAmount,#ocrInvGst,#ocrInvIgst,#itemsepcs')
		.removeClass('green-border');

	$.ajax({
		url: "portal/AddItemSpecInvoiceDetails",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function additemspecinvoiceamtdetailsuser() {
	let acadid = $('#pracayr').val();
	console.log("selected academic year " + acadid);
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#getinvoiceno').val();
	let invqty = $('#ocrInvQty').val();
	let invunit = $('#ocrInvUnit').val();
	let invrate = $('#ocrInvRate').val();
	let invgst = $('#ocrInvGst').val();
	let invigst = $('#ocrInvIgst').val();
	let invdiscount = $('#ocrInvDisc').val();
	let invtotal = $('#ocrInvAmount').val();
	let qupripid = $('#itemsepcs').find(':selected').data('qupripid');
	let gitpid = $('#itemsepcs').val();
	let invitpropid = $('#itemsepcs').find(':selected').data('invitpropid');
	$('.green-border').removeClass('green-border');
	// Quotation validation
	if (invtotal === 'null' || invtotal === '' || invtotal === null) {
		$('#ocrInvAmount').addClass('green-border').focus();
		alert("Refresh the page and try again...!");
		return false;
	}
	if (invgst === 'null' || invgst === '' || invgst === null) {
		$('#ocrInvGst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	if (invigst === 'null' || invigst === '' || invigst === null) {
		$('#ocrInvIgst').addClass().focus();
		alert("Refresh the page and try again");
		return false;
	}
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined ||
			v === null ||
			v === '' ||
			v === 'null' ||
			Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#getinvoiceno', msg: 'invoice refresh and try again' },
		//{ val: invhsn, id: '#ocrInvHsn', msg: 'hsn Refresh and try again' },
		{ val: invqty, id: '#ocrInvQty', msg: 'quantiy Refresh and try again' },
		{ val: invunit, id: '#ocrInvUnit', msg: 'unit Refresh and try again' },
		{ val: invrate, id: '#ocrInvRate', msg: 'rate Refresh and try again' },
		//	{ val: invdiscount, id: '#ocrInvDisc', msg: 'Refresh and try again.' },
		{ val: invtotal, id: '#ocrInvAmount', msg: 'total Refresh and try again' },
		{ val: qupripid, id: '#itemsepcs', msg: 'Select the appropriate item specification' },
		{ val: gitpid, id: '#itemsepcs', msg: 'Refresh and try again' },
		{ val: invitpropid, id: '#itemsepcs', msg: 'Refresh and try again' },
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno);
	fd.append('ginvqty', invqty);
	fd.append('ginvunit', invunit);
	fd.append('ginvrate', invrate);
	fd.append('ginvdiscount', invdiscount);
	fd.append('ginvtotal', invtotal);
	fd.append('ginvgst', invgst);
	fd.append('ginvigst', invigst);
	fd.append('gqupripid', qupripid);
	fd.append('ggitpid', gitpid);
	fd.append('ginvitpropid', invitpropid);
	$('#ocrInvHsn,#ocrInvQty,#ocrInvUnit,#ocrInvRate,#ocrInvDisc,#ocrInvAmount,#ocrInvGst,#ocrInvIgst,#itemsepcs')
		.removeClass('green-border');
	$.ajax({
		url: "portal/AddItemSpecInvoiceDetailsUser",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function loadvdrgenitemspecdetails() {
	$('#ivdrqty').val("");
	$('#ivdrunit').val("");
	$('#ivdrdis').val("");
	$('#ivdrrate').val("");
	$('#ivdrgst').val("");
	$('#ivdrigst').val("");
	$('#igetvdrtotamt').val("");
	$('#itspecinvid').val("");
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let gitpid = $('#upgenitemedit').val();
	let qupripid = $('#upgenitemedit').find(':selected').data('qupripid');
	let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');

	if (acadid === 'null' || acadid === '' || acadid === null) {
		$('#pracayr').addClass('green-border').focus();
		alert("Select the appropriate academic year...!");
		return false;
	}

	else if (depid === 'null' || depid === '' || depid === null) {
		$('#prltgetdept').addClass('green-border').focus();
		alert("Select the appropriate Department...!");
		return false;
	}

	else if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#pllqouteno').addClass('green-border').focus();
		alert("Select the appropriate Quotation...!");
		return false;
	}

	else if (genitemid === 'null' || genitemid === '' || genitemid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the appropriate Generic Item...!");
		return false;
	}

	else if (gitpid === 'null' || gitpid === '' || gitpid === null) {
		$('#upgenitemedit').addClass('green-border').focus();
		alert("Select the appropriate Generic Item Specification...!");
		return false;
	}

	if (qupripid === 'null' || qupripid === '' || qupripid === null) {
		$('#upgenitemedit').addClass('green-border').focus();
		alert("Select the appropriate Generic Item Specification or Refresh the page and try again...!");
		return false;
	}

	else if (invitpropid === 'null' || invitpropid === '' || invitpropid === null) {
		$('#upgenitemedit').addClass('green-border').focus();
		alert("Select the appropriate Generic Item Specification or Refresh the page and try again...!");
		return false;
	}
	else {
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		$('#upgenitemedit').removeClass('green-border');
		$.ajax({
			url: 'portal/VdrInvcItemSpecAmountDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid,
				getqureid: qureid,
				getgenitemid: genitemid,
				getgitpid: gitpid,
				getqupripid: qupripid,
				getinvitpropid: invitpropid
			},
			success: function(data) {
				$.each(data, function(i, obj) {
					$('#ivdrqty').val(obj.invqty);
					$('#ivdrunit').val(obj.invunit);
					$('#ivdrdis').val(obj.invdiscount);
					$('#ivdrrate').val(obj.rate);
					$('#ivdrgst').val(obj.gstrate);
					$('#ivdrigst').val(obj.igst);
					$('#igetvdrtotamt').val(obj.totalamount);
					$('#itspecinvid').val(obj.itspecinvid);
				});
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load the details");
				$('#ivdrqty, #ivdrunit, #ivdrdis, #ivdrrate, #ivdrgst, #ivdrigst, #igetvdrtotamt')
					.prop('readonly', false)
					.val('')
					.prop('readonly', true);

			}
		});
	}
}

function updatgenitemspecdetails() {
	let invid = $('#hiddeninvid').val();
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let gtqureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');
	let qupripid = $('#upgenitemedit').find(':selected').data('qupripid');
	let gitpid = $('#upgenitemedit').val();
	let specqty = $('#ivdrqty').val();
	let specunit = $('#ivdrunit').val();
	let specdiscnt = $('#ivdrdis').val();
	let specrate = $('#ivdrrate').val();
	let specgst = $('#ivdrgst').val();
	let specigst = $('#ivdrigst').val();
	let spectotamt = $('#igetvdrtotamt').val();
	let itspecinvid = $('#itspecinvid').val();

	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation no details");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item Details");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (specqty === 'null' || specqty === '' || specqty === null || specqty === '0') {
		$('#ivdrqty').addClass('green-border');
		alert("Enter the Proper Quantity");
		return false;
	}
	else if (specunit === 'null' || specunit === '' || specunit === null || specunit === '0') {
		$('#ivdrunit').addClass('green-border');
		alert("Enter the Proper Unit");
		return false;
	}
	else if (specrate === 'null' || specrate === '' || specrate === null || specrate === '0') {
		$('#ivdrrate').addClass('green-border');
		alert("Enter the Proper Rate");
		return false;
	}
	else if (specdiscnt === 'null' || specdiscnt === '' || specdiscnt === null || specdiscnt === '0') {
		$('#ivdrdis').addClass('green-border');
		alert("Enter the Proper Discount");
		return false;
	}
	else if (spectotamt === 'null' || spectotamt === '' || spectotamt === null || spectotamt === '0') {
		$('#ivdrtotamt').addClass('green-border');
		alert("Enter the Proper Total Amount");
		return false;
	}
	else if (specigst === 'null' || specigst === '' || specigst === null || specigst === '0') {
		$('#ivdrigst').addClass('green-border');
		alert("Enter the Proper IGST Value");
		return false;
	}
	else if (specgst === 'null' || specgst === '' || specgst === null || specgst === '0') {
		$('#ivdrgst').addClass('green-border');
		alert("Enter the Proper GST Value");
		return false;
	}
	else if (invid === 'null' || invid === '' || invid === null || invid === '0') {
		$('#hiddeninvid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (invitpropid === 'null' || invitpropid === '' || invitpropid === null || invitpropid === '0') {
		$('#upgenitemedit').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (qupripid === 'null' || qupripid === '' || qupripid === null || qupripid === '0') {
		$('#upgenitemedit').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (gitpid === 'null' || gitpid === '' || gitpid === null || gitpid === '0') {
		$('#upgenitemedit').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (itspecinvid === 'null' || itspecinvid === '' || itspecinvid === null || itspecinvid === '0') {
		$('#itspecinvid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else {
		// Remove validation borders
		$('#pracayr, #prltgetdept, #pllqouteno, #plgenitemva, ' +
			'#ivdrqty, #ivdrunit, #ivdrrate, #ivdrdis, #ivdrtotamt, ' +
			'#ivdrigst, #ivdrgst, #hiddeninvid,#itspecinvid').removeClass('green-border');
		let dataString1 =
			"invid=" + encodeURIComponent(invid) +
			"&acadid=" + encodeURIComponent(acadid) +
			"&depid=" + encodeURIComponent(depid) +
			"&qureid=" + encodeURIComponent(gtqureid) +
			"&genitemid=" + encodeURIComponent(genitemid) +
			"&quantity=" + encodeURIComponent(specqty) +
			"&unit=" + encodeURIComponent(specunit) +
			"&rate=" + encodeURIComponent(specrate) +
			"&discount=" + encodeURIComponent(specdiscnt) +
			"&totalamount=" + encodeURIComponent(spectotamt) +
			"&igst=" + encodeURIComponent(specigst) +
			"&gstrate=" + encodeURIComponent(specgst) +
			"&itspecinvid=" + encodeURIComponent(itspecinvid);
		$.ajax({
			type: "POST",
			url: "portal/UpdatInvoiceGenItemSpecDetls",
			async: true,
			data: dataString1,
			success: function(data) {
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: 0
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function updatgenitemspecdetailsuser() {
	let invid = $('#hiddeninvid').val();
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let gtqureid = $('#pllqouteno').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let qupreid = $('#plgenitemva').val();
	let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');
	let qupripid = $('#upgenitemedit').find(':selected').data('qupripid');
	let gitpid = $('#upgenitemedit').val();
	let specqty = $('#ivdrqty').val();
	let specunit = $('#ivdrunit').val();
	let specdiscnt = $('#ivdrdis').val();
	let specrate = $('#ivdrrate').val();
	let specgst = $('#ivdrgst').val();
	let specigst = $('#ivdrigst').val();
	let spectotamt = $('#igetvdrtotamt').val();
	let itspecinvid = $('#itspecinvid').val();
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#pracayr').addClass('green-border');
		return false;
	}
	else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
		$('#prltgetdept').addClass('green-border');
		alert("Select appropriate Department");
		return false;
	}
	else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
		$('#pllqouteno').addClass('green-border');
		alert("Select appropriate quotation no details");
		return false;
	}
	else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Select appropriate Generic Item Details");
		return false;
	}
	else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
		$('#plgenitemva').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (specqty === 'null' || specqty === '' || specqty === null || specqty === '0') {
		$('#ivdrqty').addClass('green-border');
		alert("Enter the Proper Quantity");
		return false;
	}
	else if (specunit === 'null' || specunit === '' || specunit === null || specunit === '0') {
		$('#ivdrunit').addClass('green-border');
		alert("Enter the Proper Unit");
		return false;
	}
	else if (specrate === 'null' || specrate === '' || specrate === null || specrate === '0') {
		$('#ivdrrate').addClass('green-border');
		alert("Enter the Proper Rate");
		return false;
	}
	else if (specdiscnt === 'null' || specdiscnt === '' || specdiscnt === null || specdiscnt === '0') {
		$('#ivdrdis').addClass('green-border');
		alert("Enter the Proper Discount");
		return false;
	}
	else if (spectotamt === 'null' || spectotamt === '' || spectotamt === null || spectotamt === '0') {
		$('#ivdrtotamt').addClass('green-border');
		alert("Enter the Proper Total Amount");
		return false;
	}
	else if (specigst === 'null' || specigst === '' || specigst === null || specigst === '0') {
		$('#ivdrigst').addClass('green-border');
		alert("Enter the Proper IGST Value");
		return false;
	}
	else if (specgst === 'null' || specgst === '' || specgst === null || specgst === '0') {
		$('#ivdrgst').addClass('green-border');
		alert("Enter the Proper GST Value");
		return false;
	}
	else if (invid === 'null' || invid === '' || invid === null || invid === '0') {
		$('#hiddeninvid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (invitpropid === 'null' || invitpropid === '' || invitpropid === null || invitpropid === '0') {
		$('#upgenitemedit').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (qupripid === 'null' || qupripid === '' || qupripid === null || qupripid === '0') {
		$('#upgenitemedit').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (gitpid === 'null' || gitpid === '' || gitpid === null || gitpid === '0') {
		$('#upgenitemedit').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (itspecinvid === 'null' || itspecinvid === '' || itspecinvid === null || itspecinvid === '0') {
		$('#itspecinvid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else {
		// Remove validation borders
		$('#pracayr, #prltgetdept, #pllqouteno, #plgenitemva, ' +
			'#ivdrqty, #ivdrunit, #ivdrrate, #ivdrdis, #ivdrtotamt, ' +
			'#ivdrigst, #ivdrgst, #hiddeninvid,#itspecinvid').removeClass('green-border');
		let dataString1 =
			"invid=" + encodeURIComponent(invid) +
			"&acadid=" + encodeURIComponent(acadid) +
			"&depid=" + encodeURIComponent(depid) +
			"&qureid=" + encodeURIComponent(gtqureid) +
			"&genitemid=" + encodeURIComponent(genitemid) +
			"&quantity=" + encodeURIComponent(specqty) +
			"&unit=" + encodeURIComponent(specunit) +
			"&rate=" + encodeURIComponent(specrate) +
			"&discount=" + encodeURIComponent(specdiscnt) +
			"&totalamount=" + encodeURIComponent(spectotamt) +
			"&igst=" + encodeURIComponent(specigst) +
			"&gstrate=" + encodeURIComponent(specgst) +
			"&itspecinvid=" + encodeURIComponent(itspecinvid);
		$.ajax({
			type: "POST",
			url: "portal/UpdatInvoiceGenItemSpecDetlsUser",
			async: true,
			data: dataString1,
			success: function(data) {
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: 0
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function uplditmspecimg() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "uploditmspecmdlimg",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function uplditmspecimguser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "uploditmspecmdlimguser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$("#btnitmspecUpload").click(function() {
	var file = $("#itemImage")[0].files[0];
	if (!file) {
		alert("Please select an image.");
		return;
	}
	var genitemid = $("#plgenitemva option:selected").data("genitemid");
	let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');
	let qupripid = $('#upgenitemedit').find(':selected').data('qupripid');
	let gitpid = $('#upgenitemedit').val();
	var formData = new FormData();
	formData.append("itemImage", file);
	formData.append("qureid", $("#pllqouteno").val());
	formData.append("genitemid", genitemid);
	formData.append("acadid", $("#pracayr").val());
	formData.append("depid", $("#prltgetdept").val());
	formData.append("getinvitpropid", invitpropid);
	formData.append("getqupripid", qupripid);
	formData.append("getgitpid", gitpid);
	$.ajax({
		url: "AddGenItemSpecPhotoUpload",
		type: "POST",
		data: formData,
		processData: false,
		contentType: false,
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Upload failed.");
		}
	});
});

$("#btnitmspecUploaduser").click(function() {
	var file = $("#itemImage")[0].files[0];
	if (!file) {
		alert("Please select an image.");
		return;
	}
	var genitemid = $("#plgenitemva option:selected").data("genitemid");
	let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');
	let qupripid = $('#upgenitemedit').find(':selected').data('qupripid');
	let gitpid = $('#upgenitemedit').val();
	var formData = new FormData();
	formData.append("itemImage", file);
	formData.append("qureid", $("#pllqouteno").val());
	formData.append("genitemid", genitemid);
	formData.append("acadid", $("#pracayr").val());
	formData.append("depid", $("#prltgetdept").val());
	formData.append("getinvitpropid", invitpropid);
	formData.append("getqupripid", qupripid);
	formData.append("getgitpid", gitpid);
	$.ajax({
		url: "AddGenItemSpecPhotoUploadUser",
		type: "POST",
		data: formData,
		processData: false,
		contentType: false,
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Upload failed.");
		}
	});
});

$(document)
	.off('change', '.getwarindiitemspecdetls')
	.on('change', '.getwarindiitemspecdetls', function(e) {
		e.preventDefault();
		const qupreid = $('#pllqouteno').val();
		const acadid = $('#pracayr').val();
		const depid = $('#prltgetdept').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
								${item.genitemname}
								</option>`
					);
				});
				loaditemspecmodelimage(qupreid, acadid, depid)
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

function loaditemspecmodelimage(qureid, acadid, depid) {
	$.ajax({
		url: 'ItemSpecModelImageDetails',
		type: 'GET',
		dataType: 'json',
		data: {
			getqureid: qureid,
			acadid: acadid,
			depid: depid,
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				let displayBrand = (obj.brandvalue) ? `${obj.brandvalue}` : 'N/A';
				let imageUrl = `GenericItemSpecModelImageDelivery?file=${encodeURIComponent(obj.filename)}`;
				rows += `
	                    <tr>
	                        <td>${i + 1}</td>
	                        <td><img src="${imageUrl}" alt="Item Image" class="img-thumbnail" style="max-height: 50px; min-width: 50px; object-fit: cover;">
	                            
	                        </td>
	                        <td>${obj.genitemname}</td>
	                        <td>${displayBrand}</td>
	                        <td>
	                            <button class="btn btn-danger btn-sm"
	                                    id="${obj.itmpropmdlimgid}"
										onclick="delitmspecmdl(this.id)"> 
									<i class="fas fa-trash"></i> Delete
	                            </button>
	                        </td>
	                    </tr>`;
			});

			if (rows === "") {
				rows = `<tr class="empty"><td colspan="5" class="text-center">No Records Found</td></tr>`;
			}

			// Targets the exact tbody ID from your HTML layout
			$("#item-model-info").html(rows);
		},
		error: function(xhr, status, error) {
			console.error("Failed to load item model images: ", error);
		}
	});
}

function delitmspecmdl(itemidvalue) {
	var itmpropmdlimgid = itemidvalue;
	if (!itmpropmdlimgid) {
		alert("Generic Item Specification Model loading is error.");
		return;
	}
	if (!confirm("Are you sure you want to delete this image?")) {
		return;
	}
	$.ajax({
		url: "DelGenItemSpecModlImg",
		type: "POST",
		data: {
			itmpropmdlimgid: itmpropmdlimgid
		},
		success: function(response) {
			$(".content-wrapper").html(response);
		},
		error: function() {
			alert("Image deletion failed.");
		}
	});
}

function updatesinglequoteprep() {
	let acadid = $('#acayr').val();
	let depid = $('#tgetdept').val();
	let iadpid = $('#hidden-itemid').val();

	// Remove previous error borders
	$('#acayr, #tgetdept, #itemNameInput, #stockvalue, #ratevalue, .newpropertyValue')
		.removeClass('green-border');

	// Academic Year
	if (!acadid || acadid === 'null' || acadid === '0') {
		alert("Select appropriate Academic Year");
		$('#acayr').addClass('green-border').focus();
		return false;
	}

	// Department
	if (!depid || depid === 'null' || depid === '0') {
		alert("Select appropriate Department");
		$('#tgetdept').addClass('green-border').focus();
		return false;
	}

	// Item
	if (!iadpid || iadpid === 'null' || iadpid === '0') {
		alert("Select or Enter appropriate Item");
		$('#itemNameInput').addClass('green-border').focus();
		return false;
	}

	let appropriatetyList = [];
	let isPropertyValid = true;

	// IMPORTANT:
	// Search globally, not only inside #newPropertyContainer
	$(".newpropertyValue").each(function() {

		let $input = $(this);

		let val = $.trim($input.val() || '');

		let propertyName = $input
			.closest('tr')
			.find('td:first')
			.text()
			.trim();

		// Validate value
		if (val === '' || val.toLowerCase() === 'null') {

			alert("Please enter a value for " + propertyName);

			$input
				.addClass('green-border')
				.focus();

			isPropertyValid = false;

			return false;
		}

		// IMPORTANT:
		// Use attr() to verify the actual HTML attributes
		let prosid = $input.attr('data-newprosid');
		let gitpid = $input.attr('data-newgitpid');

		console.log("Property:", {
			propertyName: propertyName,
			value: val,
			prosid: prosid,
			gitpid: gitpid
		});

		appropriatetyList.push({
			prosid: prosid,
			gitpid: gitpid,
			value: val
		});
	});

	// Validation failed
	if (!isPropertyValid) {
		return false;
	}

	// Debug
	console.log(
		"Number of property inputs:",
		$(".newpropertyValue").length
	);

	console.log(
		"Property List:",
		appropriatetyList
	);

	// No properties
	if (appropriatetyList.length === 0) {
		alert("The property list table contains no data.");
		return false;
	}
	let requestData = {
		acadid: acadid,
		depid: depid,
		iadpid: iadpid,
		appropriatetyList: appropriatetyList
	};
	console.log(
		"Final Request:",
		JSON.stringify(requestData)
	);
	$.ajax({
		type: "POST",
		url: "portal/AddSingleQuotationPreparation",
		contentType: "application/json; charset=utf-8",
		dataType: "html",
		data: JSON.stringify(requestData),
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", xhr.responseText);
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
	return false;
}

$(document).ready(function() {
	$(document).off("click", "#scheduletype").on("click", "#scheduletype", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "scheduletype" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function addscheduletype() {
	var scheduletype = $('#setscheduletype').val();
	let description = $('#setdescription').val();
	$('#actype, #category, #description').removeClass('green-border');
	// --- Primary Form Fields Validation ---
	if (scheduletype === 'null' || scheduletype === '' || scheduletype === null || scheduletype === '0') {
		alert("Enter Appropriate Schedule Type");
		$('#setscheduletype').addClass('green-border');
		return false;
	}
	else if (description === 'null' || description === '' || description === null || description === '0') {
		$('#setdescription').addClass('green-border');
		alert("Enter proper description");
		return false;
	}
	$.ajax({
		url: "portal/AddScheduleType",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify({
			scheduletype: scheduletype,
			description: description
		}),
		success: function(data) {
			$('.content-wrapper').html(data);

			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updatescheduletype(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatescheduletype", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updatschdletypedetails() {
	let inexid = $("#udepid").val();
	let utype = $("#utypename").val();
	let udescription = $("#udescription").val();
	let sta1 = $("#statusField").val();

	if (utype === 'null' || utype === '' || utype === null || utype === 0) {
		$('#utypename').addClass('green-border');
		alert("Select Schedule type");
	}
	else if (udescription === 'null' || udescription === '' || udescription === null || udescription === 0) {
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}
	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#statusField').addClass();
		alert("Select appropriate Status");
	}
	else if (inexid === 'null' || inexid === '' || inexid === null) {
		alert("Refresh the page and try again");
	}
	else {
		$('#utypename, #udescription').removeClass('green-border');
		dataString1 = "inexid=" + inexid + "&utype=" + utype + "&udescription=" + udescription + "&ustatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "portal/UpdateScheduleType",
			async: true,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);

			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
}

function delscheduletype(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteScheduleTypeDetls",
		data: {
			diinexid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#scheduleevents").on("click", "#scheduleevents", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "calendareventaddition" },
			dataType: "html",
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

function addcalendarevent() {
	let scheduletype = $('#schetype').val();
	let eventtitle = $('#evetit').val();
	let eventplace = $('#eveplace').val();
	let targetaudi = $('#tgetaudi').val();
	targetaudi = targetaudi ? targetaudi.join(',') : '';
	let startdate = $('#startdatevalue').val();
	let enddate = $('#enddatevalue').val();
	let starttime = $('#starttime').val();
	let endtime = $('#endtime').val();
	let description = $('#description').val();
	$('#schetype, #evetit,#eveplace,#startdatevalue,#enddatevalue,#starttime,#endtime,#tgetaudi, #description').removeClass('green-border');
	// --- Primary Form Fields Validation ---

	if (!scheduletype || scheduletype === '0' || scheduletype === 'null') {
		alert("Enter Appropriate Schedule Type");
		$('#schetype').addClass('green-border');
		return false;
	}
	else if (!eventtitle || eventtitle === '0' || eventtitle === 'null') {
		alert("Enter Appropriate Event Title");
		$('#evetit').addClass('green-border');
		return false;
	}
	else if (!eventplace || eventplace === '0' || eventplace === 'null') {
		alert("Enter Appropriate Event Place");
		$('#eveplace').addClass('green-border');
		return false;
	}
	else if (!targetaudi || targetaudi.length === 0) {
		alert("Enter Appropriate Target Audience");
		$('#tgetaudi').addClass('green-border');
		return false;
	}
	else if (!startdate || startdate === '0' || startdate === 'null') {
		alert("Enter Start Date");
		$('#startdatevalue').addClass('green-border');
		return false;
	}
	else if (!enddate || enddate === '0' || enddate === 'null') {
		alert("Enter End Date");
		$('#enddatevalue').addClass('green-border');
		return false;
	}
	else if (!starttime || starttime === '0' || starttime === 'null') {
		alert("Enter Start Time");
		$('#starttime').addClass('green-border');
		return false;
	}
	else if (!endtime || endtime === '0' || endtime === 'null') {
		alert("Enter End Time");
		$('#endtime').addClass('green-border');
		return false;
	}
	else if (!description || description === '0' || description === 'null') {
		alert("Enter proper description");
		$('#description').addClass('green-border');
		return false;
	}
	else {
		$('#schetype, #evetit,#eveplace,#startdatevalue,#enddatevalue,#starttime,#endtime,#tgetaudi, #description').removeClass('green-border');
		$.ajax({
			url: "portal/AddCalendarEvent",
			type: "POST",
			contentType: "application/json",
			dataType: "html",
			data: JSON.stringify({
				scheduletype: scheduletype,
				eventtitle: eventtitle,
				eventplace: eventplace,
				targetaudi: targetaudi,
				startdate: startdate,
				enddate: enddate,
				starttime: starttime,
				endtime: endtime,
				description: description
			}),
			success: function(data) {
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $('.content-wrapper').offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
		return true;
	}
}

function updateeventdetails(value) {
	var depid = value;

	$.ajax({
		url: "portal/UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateeventtypedetails", // This tells the servlet which content you need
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
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updateventsdtls() {
	let inexid = $("#udepid").val();
	// let utype = $("#utypename").val();
	let utitle = $("#utitle").val();
	let uplace = $("#uplace").val();
	let utargetaudi = $("#utargetaudi").val();
	let ustartdate = $("#ustartdate").val();
	let uenddate = $("#uenddate").val();
	let ustarttime = $("#ustarttime").val();
	let uendtime = $("#uendtime").val();
	let udescription = $("#udescription").val();
	let sta1 = $("#statusField").val();
	// Remove previous validation borders
	$(
		"#utitle, #uplace, #utargetaudi, " +
		"#ustartdate, #uenddate, #ustarttime, #uendtime, #udescription, #statusField"
	).removeClass("green-border");


	// -----------------------------------------
	// VALIDATION
	// -----------------------------------------
	if (!utitle || utitle === '0' || utitle === 'null') {

		$('#utitle').addClass('green-border');
		alert("Enter valid Event Title");
		return false;

	}
	else if (!uplace || uplace === '0' || uplace === 'null') {

		$('#uplace').addClass('green-border');
		alert("Enter valid Event Place");
		return false;

	}
	else if (!utargetaudi || utargetaudi === '0' || utargetaudi === 'null') {

		$('#utargetaudi').addClass('green-border');
		alert("Select Target Audience");
		return false;

	}
	else if (!ustartdate || ustartdate === '0' || ustartdate === 'null') {

		$('#ustartdate').addClass('green-border');
		alert("Enter Start Date");
		return false;

	}
	else if (!uenddate || uenddate === '0' || uenddate === 'null') {

		$('#uenddate').addClass('green-border');
		alert("Enter End Date");
		return false;

	}
	else if (!ustarttime || ustarttime === '0' || ustarttime === 'null') {

		$('#ustarttime').addClass('green-border');
		alert("Enter Start Time");
		return false;

	}
	else if (!uendtime || uendtime === '0' || uendtime === 'null') {

		$('#uendtime').addClass('green-border');
		alert("Enter End Time");
		return false;

	}
	else if (!udescription || udescription === '0' || udescription === 'null') {

		$('#udescription').addClass('green-border');
		alert("Enter valid description");
		return false;

	}
	else if (!sta1 || sta1 === '0' || sta1 === 'null') {

		$('#statusField').addClass('green-border');
		alert("Select appropriate Status");
		return false;

	}
	else if (!inexid || inexid === '0' || inexid === 'null') {

		alert("Refresh the page and try again");
		return false;
	}

	$.ajax({
		type: "POST",
		url: "portal/UpdateCalendarEvent",
		async: true,
		contentType: "application/json",
		dataType: "html",
		data: JSON.stringify({
			eventid: inexid,
			title: utitle,
			place: uplace,
			targetaudi: utargetaudi,
			startdate: ustartdate,
			enddate: uenddate,
			starttime: ustarttime,
			endtime: uendtime,
			description: udescription,
			status: sta1
		}),
		success: function(data) {
			isFormValid1 = data;
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
	return true;
}

function delcalendarevent(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteCalendarEvent",
		data: {
			diinexid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function itemcodegenerator() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "gencodegenerator",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function itemcodegeneratoruser() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "gencodegeneratoruser",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

$(function() {
	$(document).on('change', '.getgenitemphoto', function() {
		const genitemid = $('#genitemname').val();
		if (!genitemid) return;
		$.ajax({
			url: 'portal/GetGenItemDetailsItmId',
			type: 'GET',
			dataType: 'json',
			data: { getgenitemid: genitemid },
			success: function(data) {
				const photo = data[0].photo;
				$('#photoget1').html(`<img src="GenericItemImageDelivery?file=${photo}"
								class="item-photo" alt="item photo" 
								style="width: 250px; border-radius: 5px; height:250px;">`);
			},
			error: function() {
				alert("Failed to load Generic Item Photos");
			}
		});
	});
});

function addgenitemcode() {

	let genitemname = $('#genitemname').val();
	let genitemcode = $('#genitemcode').val();
	if (!genitemname || genitemname === '0' || genitemname === 'null') {
		$('#genitemname').addClass('green-border');
		alert("Select proper Generic Item name");
		return false;
	}
	else if (!genitemcode || genitemcode === '0' || genitemcode === 'null') {
		$('#genitemcode').addClass('green-border');
		alert("Enter the proper generic item code");
		return false;
	}
	$.ajax({
		url: "portal/AddGenitemCode",
		type: "POST",
		data: {
			genitemname: genitemname,
			genitemcode: genitemcode
		},
		success: function(response) {
			$('.content-wrapper').html(response);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addgenitemcodeuser() {
	let genitemname = $('#genitemname').val();
	let genitemcode = $('#genitemcode').val();
	if (!genitemname || genitemname === '0' || genitemname === 'null') {
		$('#genitemname').addClass('green-border');
		alert("Select proper Generic Item name");
		return false;
	}
	else if (!genitemcode || genitemcode === '0' || genitemcode === 'null') {
		$('#genitemcode').addClass('green-border');
		alert("Enter the proper generic item code");
		return false;
	}
	$.ajax({
		url: "portal/AddGenitemCodeUser",
		type: "POST",
		data: {
			genitemname: genitemname,
			genitemcode: genitemcode
		},
		success: function(response) {
			$('.content-wrapper').html(response);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function delgenitemcode(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteGenItemCode",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

function delgenitemcodeuser(id) {
	if (confirm("Are you sure?, Do you want to delete this?")) {
		var value = id;
		$.ajax({
			url: "portal/DeleteGenItemCodeUser",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
				$('html, body').animate({
					scrollTop: $el.offset().top - 100
				}, 400);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	}
	return false;
}

$(document).ready(function() {
	$(document).off("click", "#itemcodeupdate").on("click", "#itemcodeupdate", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "itemspeccodegenerator" },
			dataType: "html",
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	$(document).off("click", "#itemcodeupdateuser").on("click", "#itemcodeupdateuser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "itemspeccodegeneratoruser" },
			dataType: "html",
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(function() {
	$(document).on('change', '.getgenitemspecphoto', function() {
		const genitemid = $('#genitemname').val();
		if (!genitemid) return;
		$.ajax({
			url: 'portal/GetGenItemDetailsItmId',
			type: 'GET',
			dataType: 'json',
			data: { getgenitemid: genitemid },
			success: function(data) {
				const photo = data[0].photo;
				$('#photoget1').html(`<img src="GenericItemImageDelivery?file=${photo}"
									class="item-photo" 
									style= "width: 250px; 
									border-radius: 5px;
									height:250px;"
									alt="item photo">`);
			},
			error: function() { alert("Failed to load Generic Item Photos"); }
		});
		loaddiffgenitmimg(genitemid);
	});
});

function loaddiffgenitmimg(genitemid) {
	$.ajax({
		url: 'portal/GetDiffItemPhotoDetails',
		type: 'GET',
		dataType: 'json',
		data: { ngenitemid: genitemid },
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				// Convert null, undefined, or empty values to ""
				let filename = obj.filename || "";
				let genitemname = obj.genitemname || "";
				let itemcode = obj.itemcode || "";
				let idvalue = obj.itmmdlimgid;
				let photo = filename ? `GenericItemModelImageDelivery?file=${encodeURIComponent(filename)}` : '';
				rows += `<tr><td>${i + 1}</td>
				                    <td>${photo ? `<img src="${photo}" 
					                                    class="item-photo"
					                                    style="width:150px; height:150px; border-radius:5px;"
					                                    alt="item photo">`: `<span>No Photo</span>`
					}
					                    </td>
					                    <td>${genitemname}</td>
					                    <td><input type="text"
					                               name="itemcode"
					                               id="itemcode_${i}"
					                               value="${itemcode}">
					                    </td>
										<td><button class="btn btn-info btn-sm"
										                onclick="updateitemmodelcode(this, '${idvalue}')">
										            <i class="fas fa-edit"></i>
										        </button>
										<button class="btn btn-danger btn-sm"
											onclick="deleteitemmodelcode(this, '${idvalue}')">
											<i class="fas fa-trash"></i>
										</button></td></tr>`;
			});
			if (rows === "") {
				rows = `<tr>
					                    <td colspan="5" class="text-center">
					                        No Records Found
					                    </td>
					                </tr>`;
			}
			$("#diffgenitemimg").html(rows);
		}
	});
}

function updateitemmodelcode(buttonElement, propId) {
	if (!propId || String(propId).trim() === "") {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Invalid Item Selection. Please refresh and try again.'
		});

		return false;
	}

	let $button = $(buttonElement);
	let $currentRow = $button.closest("tr");

	// Get item code from the input in this row
	let updatedValue = $currentRow.find('input[name="itemcode"]').val();

	if (updatedValue === undefined || updatedValue === null) {

		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Item Code Error',
			autohide: true,
			delay: 4000,
			body: 'Unable to read Item Code.'
		});

		return false;
	}

	updatedValue = $.trim(updatedValue);

	if (updatedValue === "") {

		$(document).Toasts('create', {
			class: 'bg-warning',
			title: 'Item Code Required',
			autohide: true,
			delay: 4000,
			body: 'Please enter Item Code.'
		});

		return false;
	}

	$.ajax({

		type: "POST",

		url: "portal/UpdatGenItemModelItemCode",

		data: {
			itmmdlimgid: propId,
			propvalue: updatedValue
		},

		success: function(response) {

			response = $.trim(response);

			// ==========================================
			// SUCCESS
			// ==========================================
			if (response === "SUCCESS") {

				// Flash updated row green
				$currentRow.css("background-color", "#d4edda");

				setTimeout(function() {
					$currentRow.css("background-color", "");
				}, 1000);

				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Item Code updated successfully.'
				});

			}

			// ==========================================
			// GENERIC ITEM CODE NOT AVAILABLE
			// ==========================================
			else if (
				response === "GENERIC_ITEM_CODE_NOT_AVAILABLE"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Generic Item Code Missing',
					autohide: true,
					delay: 5000,
					body: 'Generic item code is not available. Item Code was not updated.'
				});

			}

			// ==========================================
			// FILENAME NOT AVAILABLE
			// ==========================================
			else if (
				response === "FILENAME_NOT_AVAILABLE"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Filename Missing',
					autohide: true,
					delay: 5000,
					body: 'Filename is not available. Item Code was not updated.'
				});

			}

			// ==========================================
			// ITEM CODE PREFIX MISMATCH
			// ==========================================
			else if (
				response === "ITEM_CODE_PREFIX_MISMATCH"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Item Code Mismatch',
					autohide: true,
					delay: 5000,
					body: 'The first 5 characters of the Item Code do not match the Generic Item Code. Item Code was not updated.'
				});

			}

			// ==========================================
			// ITEM CODE NOT AVAILABLE
			// ==========================================
			else if (
				response === "ITEM_CODE_NOT_AVAILABLE"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Item Code Required',
					autohide: true,
					delay: 4000,
					body: 'Please enter an Item Code.'
				});

			}

			// ==========================================
			// ITEM CODE INVALID
			// ==========================================
			else if (
				response === "ITEM_CODE_INVALID"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Item Code',
					autohide: true,
					delay: 4000,
					body: 'Item Code must contain at least 5 characters.'
				});

			}

			// ==========================================
			// RECORD NOT FOUND
			// ==========================================
			else if (
				response === "RECORD_NOT_FOUND"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Record Not Found',
					autohide: true,
					delay: 5000,
					body: 'The selected Item Model Image record was not found.'
				});

			}

			// ==========================================
			// UPDATE FAILED
			// ==========================================
			else if (
				response === "FAILED_TO_UPDATE"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Update Failed',
					autohide: true,
					delay: 5000,
					body: 'The Item Code could not be updated.'
				});

			}

			// ==========================================
			// SYSTEM ERROR
			// ==========================================
			else if (
				response === "SYSTEM_ERROR"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while updating the Item Code.'
				});

			}

			// ==========================================
			// UNKNOWN RESPONSE
			// ==========================================
			else {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Update Failed',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},

		// ==========================================
		// AJAX / NETWORK ERROR
		// ==========================================
		error: function(xhr, status, error) {

			console.error("Update error:", error);

			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: 'A network connection error occurred while updating Item Code.'
			});
		}
	});

	return false;
}

function deleteitemmodelcode(buttonElement, propId) {
	if (!propId || String(propId).trim() === "") {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Invalid Item Selection. Please refresh and try again.'
		});
		return false;
	}

	let $button = $(buttonElement);
	let $currentRow = $button.closest("tr");

	// Get current item code from this row
	let currentValue =
		$currentRow.find('input[name="itemcode"]').val();

	if (currentValue === undefined || currentValue === null) {

		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Item Code Error',
			autohide: true,
			delay: 4000,
			body: 'Unable to read Item Code.'
		});

		return false;
	}

	currentValue = $.trim(currentValue);

	if (currentValue === "") {

		$(document).Toasts('create', {
			class: 'bg-warning',
			title: 'Item Code Empty',
			autohide: true,
			delay: 4000,
			body: 'There is no Item Code to delete.'
		});

		return false;
	}

	// Confirmation before deleting
	if (!confirm("Are you sure you want to delete this Item Code?")) {
		return false;
	}

	$.ajax({
		type: "POST",
		url: "portal/DeleteGenItemModelItemCode",
		data: {
			itmmdlimgid: propId
		},
		success: function(response) {
			response = $.trim(response);
			// ==========================================
			// SUCCESS
			// ==========================================
			if (response === "SUCCESS") {
				// Clear item code from current row
				$currentRow
					.find('input[name="itemcode"]')
					.val("");
				// Flash row green
				$currentRow.css(
					"background-color",
					"#d4edda"
				);
				setTimeout(function() {
					$currentRow.css(
						"background-color",
						""
					);
				}, 1000);
				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Item Code deleted successfully.'
				});

			}

			// ==========================================
			// RECORD NOT FOUND
			// ==========================================
			else if (response === "RECORD_NOT_FOUND") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Record Not Found',
					autohide: true,
					delay: 5000,
					body: 'The selected Item Model Image record was not found.'
				});

			}

			// ==========================================
			// ITEM CODE ALREADY EMPTY
			// ==========================================
			else if (response === "ITEM_CODE_EMPTY") {
				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Item Code Empty',
					autohide: true,
					delay: 4000,
					body: 'The Item Code is already empty.'
				});
			}
			// ==========================================
			// DELETE FAILED
			// ==========================================
			else if (response === "FAILED_TO_DELETE") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'The Item Code could not be deleted.'
				});
			}
			// ==========================================
			// SYSTEM ERROR
			// ==========================================
			else if (response === "SYSTEM_ERROR") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while deleting the Item Code.'
				});
			}
			// ==========================================
			// UNKNOWN RESPONSE
			// ==========================================
			else {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},
		error: function(xhr, status, error) {
			console.error("Delete error:", error);
			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: 'A network connection error occurred while deleting Item Code.'
			});
		}
	});
	return false;
}

$(document).ready(function() {
	$(document).off("click", "#itemcodespec").on("click", "#itemcodespec", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "genitmspeccodegener" },
			dataType: "html",
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(document).ready(function() {
	$(document).off("click", "#itemcodespecuser").on("click", "#itemcodespecuser", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "genitmspeccodegeneruser" },
			dataType: "html",
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(function() {
	$(document).on('change', '.genitmspecitmcode', function() {
		const gitpid = $(this).val();
		const genitemid = $(this).find('option:selected').data('genitemid');
		// Clear previous photo/message
		$('#photoget1').html('');
		if (!gitpid || !genitemid) {
			$('#photoget1').html(
				'<div style="color:#888; padding:20px;">No item selected.</div>'
			);
			return;
		}
		$.ajax({
			url: 'portal/GetGenItemDetailsItmId',
			type: 'GET',
			dataType: 'json',
			data: {
				getgenitemid: genitemid
			},
			success: function(data) {
				// CASE 1: No data returned
				if (!data || data.length === 0) {
					$('#photoget1').html(
						'<div style="color:#888; padding:20px;">No item details found.</div>'
					);
					return;
				}
				// Get first record
				const item = data[0];
				// CASE 2: Data exists but photo is empty/null
				if (!item.photo || item.photo.trim() === '') {
					$('#photoget1').html(
						'<div style="color:#888; padding:20px;">No photo available.</div>'
					);
					return;
				}
				// CASE 3: Photo exists
				const photo = item.photo;
				const img = $('<img>', {
					src: 'GenericItemImageDelivery?file=' + encodeURIComponent(photo),
					class: 'item-photo',
					alt: 'Item photo'
				}).css({
					width: '250px',
					height: '250px',
					borderRadius: '5px',
					objectFit: 'contain'
				});
				// CASE 4: Photo file does not exist / cannot load
				img.on('error', function() {
					$('#photoget1').html(
						'<div style="color:#888; padding:20px;">Photo not available.</div>'
					);
				});
				$('#photoget1').html(img);
			},
			error: function(xhr, status, error) {
				$('#photoget1').html(
					'<div style="color:red; padding:20px;">Unable to load item photo.</div>'
				);
			}
		});
		// Call only when genitemid exists
		if (genitemid) {
			loaddiffgenitmspecimg(genitemid, gitpid);
		}
	});
});

function loaddiffgenitmspecimg(genitemid, gitpid) {
	$.ajax({
		url: 'portal/GetDiffItemSpecPhotoDetls',
		type: 'GET',
		dataType: 'json',
		data: {
			ngenitemid: genitemid,
			ngetgitpid: gitpid
		},
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				// Convert null, undefined, or empty values to ""
				let filename = obj.filename || "";
				let genitemname = obj.brandvalue || "";
				let itemcode = obj.itemcode || "";
				let idvalue = obj.itmpropmdlimgid;
				let photo = filename ? `GenericItemSpecModelImageDelivery?file=${encodeURIComponent(filename)}` : '';
				rows += `<tr><td>${i + 1}</td>
					     <td>${photo ? `<img src="${photo}" 
						class="item-photo"
						style="width:150px; height:150px; border-radius:5px;"
						alt="item photo">`: `<span>No Photo</span>`
					}
									                    </td>
									                    <td>${genitemname}</td>
									                    <td><input type="text"
									                               name="itemcode"
									                               id="itemcode_${i}"
									                               value="${itemcode}">
									                    </td>
														<td><button class="btn btn-info btn-sm"
														                onclick="updateitemspecmodelcode(this, '${idvalue}')">
														            <i class="fas fa-edit"></i>
														        </button>
														<button class="btn btn-danger btn-sm"
															onclick="deleteitemspecmodelcode(this, '${idvalue}')">
															<i class="fas fa-trash"></i>
														</button></td></tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="5" class="text-center">
						No Records Found</td></tr>`;
			}
			$("#diffgenitemimg").html(rows);
		}
	});
}

function updateitemspecmodelcode(buttonElement, propId) {
	if (!propId || String(propId).trim() === "") {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Invalid Item Selection. Please refresh and try again.'
		});
		return false;
	}
	let $button = $(buttonElement);
	let $currentRow = $button.closest("tr");
	let updatedValue = $currentRow.find('input[name="itemcode"]').val();

	if (updatedValue === undefined || updatedValue === null) {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Item Code Error',
			autohide: true,
			delay: 4000,
			body: 'Unable to read Item Code.'
		});
		return false;
	}
	updatedValue = $.trim(updatedValue);
	if (updatedValue === "") {
		$(document).Toasts('create', {
			class: 'bg-warning',
			title: 'Item Code Required',
			autohide: true,
			delay: 4000,
			body: 'Please enter Item Code.'
		});

		return false;
	}

	$.ajax({
		type: "POST",
		url: "portal/UpdatGenItemSpecModelItemCode",
		data: {
			itmpropmdlimgid: propId,
			propvalue: updatedValue
		},
		success: function(response) {
			response = $.trim(response);
			// ==========================================
			// SUCCESS
			// ==========================================
			if (response === "SUCCESS") {
				// Flash updated row green
				$currentRow.css("background-color", "#d4edda");
				setTimeout(function() {
					$currentRow.css("background-color", "");
				}, 1000);
				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Item Code updated successfully.'
				});
			}
			// ==========================================
			// GENERIC ITEM CODE NOT AVAILABLE
			// ==========================================
			else if (
				response === "GENERIC_ITEM_CODE_NOT_AVAILABLE"
			) {
				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Generic Item Code Missing',
					autohide: true,
					delay: 5000,
					body: 'Generic item code is not available. Item Code was not updated.'
				});
			}
			// ==========================================
			// FILENAME NOT AVAILABLE
			// ==========================================
			else if (
				response === "FILENAME_NOT_AVAILABLE"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Filename Missing',
					autohide: true,
					delay: 5000,
					body: 'Filename is not available. Item Code was not updated.'
				});

			}

			// ==========================================
			// ITEM CODE PREFIX MISMATCH
			// ==========================================
			else if (
				response === "ITEM_CODE_PREFIX_MISMATCH"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Item Code Mismatch',
					autohide: true,
					delay: 5000,
					body: 'The first 5 characters of the Item Code do not match the Generic Item Code. Item Code was not updated.'
				});

			}

			// ==========================================
			// ITEM CODE NOT AVAILABLE
			// ==========================================
			else if (
				response === "ITEM_CODE_NOT_AVAILABLE"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Item Code Required',
					autohide: true,
					delay: 4000,
					body: 'Please enter an Item Code.'
				});

			}

			// ==========================================
			// ITEM CODE INVALID
			// ==========================================
			else if (
				response === "ITEM_CODE_INVALID"
			) {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Item Code',
					autohide: true,
					delay: 4000,
					body: 'Item Code must contain at least 5 characters.'
				});

			}

			// ==========================================
			// RECORD NOT FOUND
			// ==========================================
			else if (
				response === "RECORD_NOT_FOUND"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Record Not Found',
					autohide: true,
					delay: 5000,
					body: 'The selected Item Model Image record was not found.'
				});

			}

			// ==========================================
			// UPDATE FAILED
			// ==========================================
			else if (
				response === "FAILED_TO_UPDATE"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Update Failed',
					autohide: true,
					delay: 5000,
					body: 'The Item Code could not be updated.'
				});

			}

			// ==========================================
			// SYSTEM ERROR
			// ==========================================
			else if (
				response === "SYSTEM_ERROR"
			) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while updating the Item Code.'
				});

			}

			// ==========================================
			// UNKNOWN RESPONSE
			// ==========================================
			else {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Update Failed',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},
		// ==========================================
		// AJAX / NETWORK ERROR
		// ==========================================
		error: function(xhr, status, error) {
			console.error("Update error:", error);
			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: 'A network connection error occurred while updating Item Code.'
			});
		}
	});
	return false;
}

function deleteitemspecmodelcode(buttonElement, propId) {
	if (!propId || String(propId).trim() === "") {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Invalid Item Selection. Please refresh and try again.'
		});
		return false;
	}
	let $button = $(buttonElement);
	let $currentRow = $button.closest("tr");
	// Get current item code from this row
	let currentValue =
		$currentRow.find('input[name="itemcode"]').val();
	if (currentValue === undefined || currentValue === null) {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Item Code Error',
			autohide: true,
			delay: 4000,
			body: 'Unable to read Item Code.'
		});
		return false;
	}
	currentValue = $.trim(currentValue);
	if (currentValue === "") {
		$(document).Toasts('create', {
			class: 'bg-warning',
			title: 'Item Code Empty',
			autohide: true,
			delay: 4000,
			body: 'There is no Item Code to delete.'
		});
		return false;
	}
	// Confirmation before deleting
	if (!confirm("Are you sure you want to delete this Item Code?")) {
		return false;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteGenSpecItemModelItemCode",
		data: {
			itmpropmdlimgid: propId
		},
		success: function(response) {
			response = $.trim(response);
			// ==========================================
			// SUCCESS
			// ==========================================
			if (response === "SUCCESS") {
				// Clear item code from current row
				$currentRow
					.find('input[name="itemcode"]')
					.val("");
				// Flash row green
				$currentRow.css(
					"background-color",
					"#d4edda"
				);
				setTimeout(function() {
					$currentRow.css(
						"background-color",
						""
					);
				}, 1000);
				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Item Code deleted successfully.'
				});
			}
			// ==========================================
			// RECORD NOT FOUND
			// ==========================================
			else if (response === "RECORD_NOT_FOUND") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Record Not Found',
					autohide: true,
					delay: 5000,
					body: 'The selected Item Model Image record was not found.'
				});

			}
			// ==========================================
			// ITEM CODE ALREADY EMPTY
			// ==========================================
			else if (response === "ITEM_CODE_EMPTY") {
				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Item Code Empty',
					autohide: true,
					delay: 4000,
					body: 'The Item Code is already empty.'
				});
			}
			// ==========================================
			// DELETE FAILED
			// ==========================================
			else if (response === "FAILED_TO_DELETE") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'The Item Code could not be deleted.'
				});
			}
			// ==========================================
			// SYSTEM ERROR
			// ==========================================
			else if (response === "SYSTEM_ERROR") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while deleting the Item Code.'
				});
			}
			// ==========================================
			// UNKNOWN RESPONSE
			// ==========================================
			else {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},
		error: function(xhr, status, error) {
			console.error("Delete error:", error);
			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: 'A network connection error occurred while deleting Item Code.'
			});
		}
	});
	return false;
}

$(document).ready(function() {
	// Standardized delegated event unbinding to prevent memory leaks or dual triggers
	$(document).off("click", "#roomlayout").on("click", "#roomlayout", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "roomlayoutsettings" },
			dataType: "html", // Best Practice: Explicitly tell jQuery to expect HTML text back
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				if (xhr.status === 403) {
					alert("Security Error: You are not authorized.");
				} else if (xhr.status === 404) {
					alert("Error: The requested page could not be found.");
				} else {
					alert("An unexpected error occurred. Please try again.");
				}
			}
		});
	});
});

$(function() {
	// 1. Listen for changes on the source dropdowns that determine the room number
	$(document).on('change', '#blockname, #floorname, #roompurpose', function() {
		let statusvalue = "active";

		const blockid = $('#blockname').val();
		const floid = $('#floorname').val();
		const rpid = $('#roompurpose').val();

		const $room = $('#roomnumber');

		// Reset dependent dropdown with a loading state option
		$room.empty().append('<option value="">Loading please wait....!</option>');
		$('#hiddenromid').val("");

		// Prevent AJAX if any required field is empty
		if (!blockid || !floid || !rpid) {
			$room.empty().append('<option value="">Select Any One</option>');
			return;
		}
		// AJAX → fetch dependent data
		$.ajax({
			url: 'portal/GetRoomNumberBasedonPurpose',
			type: 'GET',
			dataType: 'json',
			data: {
				blockid: blockid,
				floid: floid,
				statusvalue: statusvalue,
				rpid: rpid
			},
			success: function(data) {
				$room.empty();
				$room.append('<option value="">Select Any One</option>');
				$('#hiddenromid').val("");

				// 2. Loop through data and append option tags to the select dropdown
				$.each(data, function(_, cls) {
					$room.append(`<option value="${cls.romid}">${cls.roomnumber}</option>`);
				});
			},
			error: function() {
				alert("Failed to load room numbers");
				$room.empty().append('<option value="">Select Any One</option>');
				$('#cabinnumber').val('');
			}
		});
	});

	// 3. Optional: If you still need to update #hiddenromid when they pick a room
	$(document).on('change', '#roomnumber', function() {
		$('#hiddenromid').val($(this).val());
	});
});

function addroomlayout() {
	let acadid = $('#pracayr').val();
	let blockid = $('#blockname').val();
	let floid = $('#floorname').val();
	let rpid = $('#roompurpose').val();
	let romid = $('#roomnumber').val();
	let romutili = $('#roomutili').val();
	let description = $('#description').val();
	$('#pracayr, #blockname, #floorname, #roompurpose, #roomnumber, #roomutili, #description')
		.removeClass('green-border');
	if (!acadid || acadid === '0' || acadid === 'null') {
		$('#pracayr').addClass('green-border');
		alert("Select appropriate Academic Year");
		return false;
	}
	if (!blockid || blockid === '0' || blockid === 'null') {
		$('#blockname').addClass('green-border');
		alert("Enter the proper Block name");
		return false;
	}
	if (!floid || floid === '0' || floid === 'null') {
		$('#floorname').addClass('green-border');
		alert("Select appropriate Floor name");
		return false;
	}
	if (!rpid || rpid === '0' || rpid === 'null') {
		$('#roompurpose').addClass('green-border');
		alert("Select appropriate Room purpose");
		return false;
	}

	if (!romid || romid === '0' || romid === 'null') {
		$('#roomnumber').addClass('green-border');
		alert("Select appropriate Room Number");
		return false;
	}

	if (!romutili || romutili === '0' || romutili === 'null') {
		$('#roomutili').addClass('green-border');
		alert("Enter the details");
		return false;
	}

	$.ajax({
		url: "portal/AddRoomUtilization",
		type: "POST",
		contentType: "application/json; charset=UTF-8",
		dataType: "text",

		data: JSON.stringify({
			acadid: acadid,
			blockid: blockid,
			floid: floid,
			rpid: rpid,
			romid: romid,
			romutili: romutili,
			description: description
		}),

		success: function(response) {
			response = $.trim(response);
			// ==========================================
			// SUCCESS
			// ==========================================
			if (response &&
				response !== "FAILED" &&
				response !== "SYSTEM_ERROR" &&
				response !== "VALIDATION_ERROR" &&
				response !== "INVALID_JSON" &&
				response !== "INVALID_ACADEMIC_YEAR" &&
				response !== "INVALID_BLOCK" &&
				response !== "INVALID_FLOOR" &&
				response !== "INVALID_ROOM_PURPOSE" &&
				response !== "INVALID_ROOM_NUMBER" &&
				response !== "INVALID_ROOM_UTILIZATION") {

				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Room utilization added successfully.'
				});

				// Only do this if the returned value is really HTML.
				// $('.content-wrapper').html(response);
			}

			// ==========================================
			// INVALID ACADEMIC YEAR
			// ==========================================
			else if (response === "INVALID_ACADEMIC_YEAR") {

				$('#pracayr').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Academic Year',
					autohide: true,
					delay: 4000,
					body: 'Please select an appropriate Academic Year.'
				});
			}

			// ==========================================
			// INVALID BLOCK
			// ==========================================
			else if (response === "INVALID_BLOCK") {

				$('#blockname').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Block',
					autohide: true,
					delay: 4000,
					body: 'Please select an appropriate Block.'
				});
			}

			// ==========================================
			// INVALID FLOOR
			// ==========================================
			else if (response === "INVALID_FLOOR") {

				$('#floorname').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Floor',
					autohide: true,
					delay: 4000,
					body: 'Please select an appropriate Floor.'
				});
			}

			// ==========================================
			// INVALID ROOM PURPOSE
			// ==========================================
			else if (response === "INVALID_ROOM_PURPOSE") {
				$('#roompurpose').addClass('green-border');
				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Room Purpose',
					autohide: true,
					delay: 4000,
					body: 'Please select an appropriate Room Purpose.'
				});
			}
			// ==========================================
			// INVALID ROOM NUMBER
			// ==========================================
			else if (response === "INVALID_ROOM_NUMBER") {

				$('#roomnumber').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Room Number',
					autohide: true,
					delay: 4000,
					body: 'Please select an appropriate Room Number.'
				});
			}

			// ==========================================
			// INVALID ROOM UTILIZATION
			// ==========================================
			else if (response === "INVALID_ROOM_UTILIZATION") {

				$('#roomutili').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Room Utilization',
					autohide: true,
					delay: 4000,
					body: 'Please enter the Room Utilization details.'
				});
			}

			// ==========================================
			// FAILED
			// ==========================================
			else if (response === "FAILED") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Operation Failed',
					autohide: true,
					delay: 5000,
					body: 'Room utilization could not be added.'
				});
			}

			// ==========================================
			// VALIDATION ERROR
			// ==========================================
			else if (response === "VALIDATION_ERROR") {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Validation Error',
					autohide: true,
					delay: 5000,
					body: 'Please check the entered values.'
				});
			}

			// ==========================================
			// INVALID JSON
			// ==========================================
			else if (response === "INVALID_JSON") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Invalid Request',
					autohide: true,
					delay: 5000,
					body: 'Invalid data was sent to the server.'
				});
			}

			// ==========================================
			// SYSTEM ERROR
			// ==========================================
			else if (response === "SYSTEM_ERROR") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while adding room utilization.'
				});
			}

			// ==========================================
			// UNKNOWN RESPONSE
			// ==========================================
			else {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Unexpected Response',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},

		error: function(xhr, status, error) {
			if (xhr.status === 403) {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Security Error',
					autohide: true,
					delay: 5000,
					body: 'You are not authorized.'
				});

			} else {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Connection Error',
					autohide: true,
					delay: 5000,
					body: 'An unexpected error occured'
				});
			}
		}
	});
}

function updatromlay(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "updatromlayout",
			upacaid: depid
		},
		success: function(data) {
			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updatromlaydetl() {
	let romutid = $("#udepid").val();
	let uromuti = $("#uromuti").val();
	let udescription = $("#udescription").val();
	let sta1 = $("#statusField").val();
	// Remove previous validation borders
	$("#utitle, #uromuti, #udescription,#statusField").removeClass("green-border");
	if (!romutid || romutid === '0' || romutid === 'null') {
		$('#udepid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (!uromuti || uromuti === '0' || uromuti === 'null') {
		$('#uromuti').addClass('green-border');
		alert("Enter the Room utilization");
		return false;
	}
	else if (!udescription || udescription === '0' || udescription === 'null') {
		$('#udescription').addClass('green-border');
		alert("Enter the description details");
		return false;
	}
	else if (!sta1 || sta1 === '0' || sta1 === 'null') {
		$('#statusField').addClass('green-border');
		alert("Select appropriate Status");
		return false;
	}
	$.ajax({
		type: "POST",
		url: "portal/UpdateRoomUtilization",
		async: true,
		contentType: "application/json",
		dataType: "html",
		data: JSON.stringify({
			romutid: romutid,
			uromuti: uromuti,
			udescription: udescription,
			status: sta1
		}),
		success: function(data) {
			isFormValid1 = data;
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
	return true;
}

function delromlay(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteRoomUtilization",
		data: {
			romutid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function roomplotdesigns() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "roomplotsettings",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function floorplotdesigns() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "floorplotsettings",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function elementtype() {
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "elementtypesettings",
		},
		success: function(result) {
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function addspaceorareas() {
	let typeofspace = $.trim($('#typeofspace').val());
	let description = $.trim($('#description').val());

	console.log("type of space:", typeofspace);
	console.log("description:", description);

	// Remove previous validation borders
	$('#typeofspace, #description').removeClass('green-border');

	// Validate Space / Areas
	if (!typeofspace || typeofspace === '0') {
		$('#typeofspace').addClass('green-border');

		alert("Enter appropriate Space or Areas");
		return false;
	}

	// Validate Description
	if (!description || description === '0') {
		$('#description').addClass('green-border');

		alert("Enter the Description");
		return false;
	}

	$.ajax({
		url: "portal/AddSpaceorAreas",
		type: "POST",
		contentType: "application/json; charset=UTF-8",
		dataType: "text",
		data: JSON.stringify({
			typeofspace: typeofspace,
			description: description
		}),

		success: function(response) {
			response = $.trim(response);

			// SUCCESS
			if (
				response &&
				response !== "FAILED" &&
				response !== "SYSTEM_ERROR" &&
				response !== "VALIDATION_ERROR" &&
				response !== "INVALID_JSON" &&
				response !== "INVALID_SPACE_OR_AREAS" &&
				response !== "INVALID_TYPE"
			) {
				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Space or Areas added successfully.'
				});
			}

			// INVALID SPACE / AREAS
			else if (response === "INVALID_SPACE_OR_AREAS") {
				$('#typeofspace').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Space or Areas',
					autohide: true,
					delay: 4000,
					body: 'Please select an appropriate Space or Areas.'
				});
			}

			// INVALID TYPE
			else if (response === "INVALID_TYPE") {
				$('#typeofspace').addClass('green-border');

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Type',
					autohide: true,
					delay: 4000,
					body: 'Please select a valid Space or Areas type.'
				});
			}

			// FAILED
			else if (response === "FAILED") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Operation Failed',
					autohide: true,
					delay: 5000,
					body: 'Space or Areas could not be added.'
				});
			}

			// VALIDATION ERROR
			else if (response === "VALIDATION_ERROR") {
				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Validation Error',
					autohide: true,
					delay: 5000,
					body: 'Please check the entered values.'
				});
			}

			// INVALID JSON
			else if (response === "INVALID_JSON") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Invalid Request',
					autohide: true,
					delay: 5000,
					body: 'Invalid data was sent to the server.'
				});
			}

			// SYSTEM ERROR
			else if (response === "SYSTEM_ERROR") {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while adding Space or Areas.'
				});
			}

			// UNEXPECTED RESPONSE
			else {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Unexpected Response',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},

		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Security Error',
					autohide: true,
					delay: 5000,
					body: 'You are not authorized.'
				});
			} else {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Connection Error',
					autohide: true,
					delay: 5000,
					body: 'An unexpected error occurred.'
				});
			}
		}
	});

	return false;
}

function updtspaceorarea(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "updatspaceorarea",
			upacaid: depid
		},
		success: function(data) {
			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updatromlaydetl() {
	let romutid = $("#udepid").val();
	let uromuti = $("#uromuti").val();
	let udescription = $("#udescription").val();
	let sta1 = $("#statusField").val();
	// Remove previous validation borders
	$("#utitle, #uromuti, #udescription,#statusField").removeClass("green-border");
	if (!romutid || romutid === '0' || romutid === 'null') {
		$('#udepid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (!uromuti || uromuti === '0' || uromuti === 'null') {
		$('#uromuti').addClass('green-border');
		alert("Enter the Room utilization");
		return false;
	}
	else if (!udescription || udescription === '0' || udescription === 'null') {
		$('#udescription').addClass('green-border');
		alert("Enter the description details");
		return false;
	}
	else if (!sta1 || sta1 === '0' || sta1 === 'null') {
		$('#statusField').addClass('green-border');
		alert("Select appropriate Status");
		return false;
	}
	$.ajax({
		type: "POST",
		url: "portal/UpdateRoomUtilization",
		async: true,
		contentType: "application/json",
		dataType: "html",
		data: JSON.stringify({
			romutid: romutid,
			uromuti: uromuti,
			udescription: udescription,
			status: sta1
		}),
		success: function(data) {
			isFormValid1 = data;
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.content-wrapper').offset().top - 100
			}, 400);
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
	return true;
}

function delromlay(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteRoomUtilization",
		data: {
			romutid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function updeledetailspage(value) {
	var depid = value;
	$.ajax({
		url: "portal/UpdateAcademicFileHandler",
		type: "POST",
		data: {
			page: "updatspaceorarea",
			upacaid: depid
		},
		success: function(data) {
			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});
}

function updeledetailsondb() {
	let spaceid = $("#udepid").val();
	let utype = $("#utypevalue").val();
	let udescription = $("#udescription").val();
	let sta1 = $("#statusField").val();

	// Remove previous validation borders
	$("#utype, #udescription,#statusField").removeClass("green-border");
	if (!spaceid || spaceid === '0' || spaceid === 'null') {
		$('#udepid').addClass('green-border');
		alert("Refresh and try again");
		return false;
	}
	else if (!utype || utype === '0' || utype === 'null') {
		$('#utypevalue').addClass('green-border');
		alert("Enter the type");
		return false;
	}
	else if (!udescription || udescription === '0' || udescription === 'null') {
		$('#udescription').addClass('green-border');
		alert("Enter the description details");
		return false;
	}
	else if (!sta1 || sta1 === '0' || sta1 === 'null') {
		$('#statusField').addClass('green-border');
		alert("Select appropriate Status");
		return false;
	}
	$.ajax({
		type: "POST",
		url: "portal/UpdateSpaceorAreas",
		async: true,
		contentType: "application/json; charset=UTF-8",
		dataType: "html",
		data: JSON.stringify({
			spaceid: spaceid,
			utype: utype,
			udescription: udescription,
			status: sta1
		}),
		success: function(data) {
			$(".content-wrapper").html(data);
		},
		error: function(xhr, status, error) {
			console.error("Status:", xhr.status);
			console.error("Error:", error);
			console.error("Response:", xhr.responseText);

			if (xhr.status === 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("An unexpected error occurred. Please try again.");
			}
		}
	});

	return true;
}

function delspaceorarea(qupre) {
	if (!confirm("Are you sure you want to delete this?")) {
		return;
	}
	$.ajax({
		type: "POST",
		url: "portal/DeleteSpaceorAreas",
		data: {
			getspaceid: qupre
		},
		async: true,
		success: function(data) {
			$('.content-wrapper').html(data);
		},
		error: function(xhr) {
			if (xhr.status == 403) {
				alert("Security Error: You are not authorized.");
			} else {
				alert("Unable to delete the record.");
			}
		}
	});
}

function addfloormapdetails() {

	let academicYear = $.trim($('#pracayr').val());
	let blockId = $.trim($('#blockname').val());
	let floorId = $.trim($('#floorname').val());

	let elementType = $.trim($('#elementtype').val());
	let elementName = $.trim($('#elementname').val());
	let shapeType = $.trim($('#shapetype').val());

	let posX = $.trim($('#posx').val());
	let posY = $.trim($('#posy').val());
	let width = $.trim($('#width').val());
	let height = $.trim($('#height').val());

	let rotation = $.trim($('#rotation').val());
	let zIndex = $.trim($('#zindex').val());

	let fillColor = $.trim($('#fillcolor').val());
	let strokeColor = $.trim($('#strokecolor').val());

	let labelX = $.trim($('#labelx').val());
	let labelY = $.trim($('#labely').val());

	let points = $.trim($('#points').val());



	// -----------------------------------------
	// Remove previous validation borders
	// -----------------------------------------
	$(
		'#pracayr, #blockname, #floorname, ' +
		'#elementtype, #elementname, #shapetype, ' +
		'#posx, #posy, #width, #height, ' +
		'#rotation, #zindex, #fillcolor, #strokecolor, ' +
		'#labelx, #labely, #points'
	).removeClass('green-border');


	// -----------------------------------------
	// Academic Year Validation
	// -----------------------------------------
	if (!academicYear || academicYear === '0') {

		$('#pracayr').addClass('green-border');

		alert("Select Academic Year");
		$('#pracayr').focus();

		return false;
	}


	// -----------------------------------------
	// Block Validation
	// -----------------------------------------
	if (!blockId || blockId === '0') {

		$('#blockname').addClass('green-border');

		alert("Select Block");
		$('#blockname').focus();

		return false;
	}


	// -----------------------------------------
	// Floor Validation
	// -----------------------------------------
	if (!floorId || floorId === '0') {

		$('#floorname').addClass('green-border');

		alert("Select Floor");
		$('#floorname').focus();

		return false;
	}


	// -----------------------------------------
	// Element Type Validation
	// -----------------------------------------
	if (!elementType || elementType === '0') {

		$('#elementtype').addClass('green-border');

		alert("Select Space or Area");
		$('#elementtype').focus();

		return false;
	}


	// -----------------------------------------
	// Element Name Validation
	// -----------------------------------------
	if (!elementName || elementName === '0') {

		$('#elementname').addClass('green-border');

		alert("Enter Element Name");
		$('#elementname').focus();

		return false;
	}


	// -----------------------------------------
	// Shape Type Validation
	// -----------------------------------------
	if (!shapeType || shapeType === '0') {

		$('#shapetype').addClass('green-border');

		alert("Select Shape Type");
		$('#shapetype').focus();

		return false;
	}


	// -----------------------------------------
	// Numeric Validation
	// -----------------------------------------
	if (posX === '' || isNaN(posX)) {

		$('#posx').addClass('green-border');

		alert("Enter valid Position X");
		$('#posx').focus();

		return false;
	}


	if (posY === '' || isNaN(posY)) {

		$('#posy').addClass('green-border');

		alert("Enter valid Position Y");
		$('#posy').focus();

		return false;
	}


	if (width === '' || isNaN(width)) {

		$('#width').addClass('green-border');

		alert("Enter valid Width");
		$('#width').focus();

		return false;
	}


	if (height === '' || isNaN(height)) {

		$('#height').addClass('green-border');

		alert("Enter valid Height");
		$('#height').focus();

		return false;
	}


	if (rotation === '' || isNaN(rotation)) {

		$('#rotation').addClass('green-border');

		alert("Enter valid Rotation");
		$('#rotation').focus();

		return false;
	}


	if (zIndex === '' || isNaN(zIndex)) {

		$('#zindex').addClass('green-border');

		alert("Enter valid Z-Index");
		$('#zindex').focus();

		return false;
	}


	if (labelX === '' || isNaN(labelX)) {

		$('#labelx').addClass('green-border');

		alert("Enter valid Label X Coordinate");
		$('#labelx').focus();

		return false;
	}


	if (labelY === '' || isNaN(labelY)) {

		$('#labely').addClass('green-border');

		alert("Enter valid Label Y Coordinate");
		$('#labely').focus();

		return false;
	}


	// -----------------------------------------
	// Polygon / Custom validation
	// -----------------------------------------
	if (
		(shapeType === 'polygon' || shapeType === 'custom') &&
		!points
	) {

		$('#points').addClass('green-border');

		alert("Enter Shape Points for Polygon / Custom Shape");
		$('#points').focus();

		return false;
	}


	// -----------------------------------------
	// JSON data
	// -----------------------------------------
	let requestData = {

		pracayr: academicYear,
		blockname: blockId,
		floorname: floorId,

		elementtype: elementType,
		elementname: elementName,
		shapetype: shapeType,

		posx: posX,
		posy: posY,

		width: width,
		height: height,

		rotation: rotation,
		zindex: zIndex,

		fillcolor: fillColor,
		strokecolor: strokeColor,

		labelx: labelX,
		labely: labelY,

		points: points
	};


	console.log("Floor Map Request:", requestData);
	// -----------------------------------------
	// AJAX
	// -----------------------------------------
	$.ajax({
		url: "portal/AddFloorPlotDetails",
		type: "POST",
		contentType: "application/json; charset=UTF-8",
		dataType: "text",
		data: JSON.stringify(requestData),
		// -------------------------------------
		// SUCCESS
		// -------------------------------------
		success: function(response) {
			response = $.trim(response);
			console.log("Server Response:", response);
			// ---------------------------------
			// SUCCESS
			// ---------------------------------
			if (
				response &&
				response !== "FAILED" &&
				response !== "SYSTEM_ERROR" &&
				response !== "VALIDATION_ERROR" &&
				response !== "INVALID_JSON" &&
				response !== "INVALID_ACADEMIC_YEAR" &&
				response !== "INVALID_BLOCK" &&
				response !== "INVALID_FLOOR" &&
				response !== "INVALID_ELEMENT_TYPE" &&
				response !== "INVALID_ELEMENT_NAME" &&
				response !== "INVALID_SHAPE_TYPE" &&
				response !== "INVALID_POINTS"
			) {
				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Floor element added successfully.'
				});
				// Optional:
				// clear form after successful insert
				clearFloorMapForm();
				// Optional:
				// reload table
				// loadFloorMapDetails();
			}
			// ---------------------------------
			// Academic Year
			// ---------------------------------
			else if (response === "INVALID_ACADEMIC_YEAR") {

				$('#pracayr').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Academic Year',

					autohide: true,

					delay: 4000,

					body: 'Please select a valid Academic Year.'

				});
			}


			// ---------------------------------
			// Block
			// ---------------------------------
			else if (response === "INVALID_BLOCK") {

				$('#blockname').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Block',

					autohide: true,

					delay: 4000,

					body: 'Please select a valid Block.'

				});
			}


			// ---------------------------------
			// Floor
			// ---------------------------------
			else if (response === "INVALID_FLOOR") {

				$('#floorname').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Floor',

					autohide: true,

					delay: 4000,

					body: 'Please select a valid Floor.'

				});
			}


			// ---------------------------------
			// Element Type
			// ---------------------------------
			else if (response === "INVALID_ELEMENT_TYPE") {

				$('#elementtype').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Space / Area',

					autohide: true,

					delay: 4000,

					body: 'Please select a valid Space or Area.'

				});
			}


			// ---------------------------------
			// Element Name
			// ---------------------------------
			else if (response === "INVALID_ELEMENT_NAME") {

				$('#elementname').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Element Name',

					autohide: true,

					delay: 4000,

					body: 'Please enter the element name.'

				});
			}


			// ---------------------------------
			// Shape Type
			// ---------------------------------
			else if (response === "INVALID_SHAPE_TYPE") {

				$('#shapetype').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Shape',

					autohide: true,

					delay: 4000,

					body: 'Please select a valid shape type.'

				});
			}


			// ---------------------------------
			// Points
			// ---------------------------------
			else if (response === "INVALID_POINTS") {

				$('#points').addClass('green-border');

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Invalid Shape Points',

					autohide: true,

					delay: 4000,

					body: 'Please enter valid shape points.'

				});
			}


			// ---------------------------------
			// FAILED
			// ---------------------------------
			else if (response === "FAILED") {

				$(document).Toasts('create', {

					class: 'bg-danger',

					title: 'Operation Failed',

					autohide: true,

					delay: 5000,

					body: 'Floor element could not be added.'

				});
			}


			// ---------------------------------
			// VALIDATION ERROR
			// ---------------------------------
			else if (response === "VALIDATION_ERROR") {

				$(document).Toasts('create', {

					class: 'bg-warning',

					title: 'Validation Error',

					autohide: true,

					delay: 5000,

					body: 'Please check the entered values.'

				});
			}


			// ---------------------------------
			// INVALID JSON
			// ---------------------------------
			else if (response === "INVALID_JSON") {

				$(document).Toasts('create', {

					class: 'bg-danger',

					title: 'Invalid Request',

					autohide: true,

					delay: 5000,

					body: 'Invalid data was sent to the server.'

				});
			}


			// ---------------------------------
			// SYSTEM ERROR
			// ---------------------------------
			else if (response === "SYSTEM_ERROR") {

				$(document).Toasts('create', {

					class: 'bg-danger',

					title: 'System Error',

					autohide: true,

					delay: 5000,

					body: 'A system error occurred while adding the floor element.'

				});
			}


			// ---------------------------------
			// UNEXPECTED RESPONSE
			// ---------------------------------
			else {

				$(document).Toasts('create', {

					class: 'bg-danger',

					title: 'Unexpected Response',

					autohide: true,

					delay: 5000,

					body: 'Unexpected response received: ' + response

				});

			}

		},


		// -------------------------------------
		// AJAX ERROR
		// -------------------------------------
		error: function(xhr, status, error) {

			console.error(
				"AJAX Error:",
				xhr.status,
				status,
				error,
				xhr.responseText
			);


			if (xhr.status === 403) {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Security Error',
					autohide: true,
					delay: 5000,
					body: 'You are not authorized.'
				});
			}
			else if (xhr.status === 404) {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Servlet Not Found',
					autohide: true,
					delay: 5000,
					body: 'AddFloorMapDetails servlet was not found.'
				});
			}
			else {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Connection Error',
					autohide: true,
					delay: 5000,
					body: 'An unexpected error occurred.'
				});
			}
		}
	});
	return false;
}

$(document).ready(function() {

	$(document)
		.off("click.mkjcViewMap", "#viewmapdetails")
		.on("click.mkjcViewMap", "#viewmapdetails", function(e) {

			e.preventDefault();

			var url =
				(window.contextPath ||
					window.appCtx ||
					"") +
				"/portal/JSPFileHandler";

			$.ajax({

				url: url,
				type: "GET",

				data: {
					page: "viewmapdetails"
				},

				dataType: "html",
				cache: false,

				beforeSend: function() {

					$(".content-wrapper")
						.addClass("mkjc-page-loading");
				},

				success: function(result) {

					$(".content-wrapper").html(result);

					/*
					 * The JSP is injected after document.ready.
					 * Initialize the floor map only after its DOM exists.
					 */
					if (typeof window.initFloorMap === "function") {
						window.initFloorMap();
					}

					$("html, body").animate({
						scrollTop: 0
					}, 250);
				},

				error: function(xhr, status, error) {

					console.error(
						"View Map JSP ERROR:",
						xhr.status,
						status,
						error,
						xhr.responseText
					);

					var message =
						"Unable to open View Map.";

					if (xhr.status === 403) {
						message =
							"Security Error: You are not authorized.";
					} else if (xhr.status === 404) {
						message =
							"View Map page was not found.";
					}

					if ($.fn.Toasts) {

						$(document).Toasts("create", {
							class: "bg-danger",
							title: "View Map",
							autohide: true,
							delay: 5000,
							body: message
						});

					} else {
						alert(message);
					}
				},

				complete: function() {

					$(".content-wrapper")
						.removeClass("mkjc-page-loading");
				}
			});
			return false;
		});
});

$(document).ready(function() {
	$(document).off("click", "#applyqc").on("click", "#applyqc", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "applyqualitycheck" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

$(document)
	.off('change', '.getitemindividetailqc')
	.on('change', '.getitemindividetailqc', function(e) {
		e.preventDefault();
		$('#invoiceindividualitem').show();
		$('#invoicealltheitem').hide();
		$('#hiddeninvid').val("");
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let gtqureid = $('#pllqouteno').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();
		if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
			alert("Select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
			$('#prltgetdept').addClass('green-border');
			alert("Select appropriate Department");
			return false;
		}
		else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
			$('#pllqouteno').addClass('green-border');
			alert("Select appropriate quotation no details");
			return false;
		}
		else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Select appropriate Generic Item Details");
			return false;
		}
		else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		$.ajax({
			url: 'portal/VendorInvoiceIndiviItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid,
				getgtqureid: gtqureid,
				getgenitemid: genitemid,
				getqupreid: qupreid
			},
			success: function(data) {
				if (data && data.length > 0) {
					$.each(data, function(i, obj) {
						let formattedDate = 'N/A';
						if (obj.invdate && obj.invdate !== 'N/A') {
							let parts = obj.invdate.split('-');
							formattedDate = `${parts[2]}-${parts[1]}-${parts[0]}`;
						}
						$('#hiddeninvid').val(obj.invid || '');
						$('#vihsnsac').val(obj.hsncode || '');
						$('#viqty').val(obj.invqty || '0');
						$('#vidisc').val(obj.invdiscount || '0.00');
						$('#viunit').val(obj.invunit || '');
						$('#virate').val(obj.invrate || '0.00');
						$('#vitotamt').val(obj.totalamount || '0.00');
						$('#viigst').val(obj.igstpercentage || '0.00');
						$('#vigst').val(obj.gstpercentage || '0');
						var halfGst = obj.gstpercentage ? (parseFloat(obj.gstpercentage) / 2).toFixed(2) : '0.00';
						$('#vicgst').val(halfGst);
						$('#visgst').val(halfGst);
						// Serial Numbers
						// $('#viserialno').val(obj.serialno || 'No serial numbers tracked.');	
						// Invoice General Header Details
						$('#viinvno').val(obj.invoiceno || 'N/A');
						$('#viinvdate').val(formattedDate || 'N/A');
						$('#vigrdtotqty').val(obj.invgrdqty || 'N/A');
						$('#vigrdtotamt').val(obj.invgrdtotal || 'N/A');
					});
				} else {
					$('#hiddeninvid').val("");
					alert("No details found for the selected individual item.");
					// Reset fields
					$('#vihsnsac, #viqty, #vidisc, #viunit, #virate, #vitotamt, #viigst, #vigst, #vicgst, #visgst, #viinvno, #viinvdate, #vigrdtotqty, #vigrdtotamt').val('');
				}
				loadItemSpecificationsqc(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemserialnosqc(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemspecserialnosqc(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemspecdetailsonlyqc(gtqureid, acadid, depid, qupreid, genitemid);
			},
			error: function(xhr, status, error) {
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

$(document)
	.off('change', '.getquotbasinvdetaqc')
	.on('change', '.getquotbasinvdetaqc', function(e) {
		e.preventDefault();
		$('#invoicealltheitem').show();
		$('#invoiceindividualitem').hide();
		const qupreid = $('#pllqouteno').val();
		if (!qupreid) {
			alert("Please select quotation number");
			$('#pllqouteno').addClass('green-border');
			return;
		}
		$('#pllqouteno').removeClass('green-border');
		$.ajax({
			url: 'portal/GetQuoteNoBasGenItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getqureid: qupreid,
			},
			success: function(data) {
				$('#plgenitemva').empty();
				$('#plgenitemva').append('<option value="">Select Item</option>');
				$.each(data, function(index, item) {
					$('#plgenitemva').append(
						`<option data-genitemid="${item.genitemid}" value="${item.qupreid}">
									${item.genitemname}
									</option>`
					);
				});
				loadthevdrinvoiceinformationqc(qupreid);
				loadvdrinvoiceitemserialno(qupreid);
				loadvdrinvoiceitempropserialno(qupreid);
				loadvdrinvoicegeneralinformation(qupreid);
				loadvdrinvoicefile(qupreid);
			},
			error: function(xhr, status, error) {
				//console.log(xhr.responseText);
				alert("Failed to load Quote Based Invoice Details");
			}
		});
	});

$(document)
	.off('change', '.getdepquotpricltupldqc')
	.on('change', '.getdepquotpricltupldqc', function(e) {
		e.preventDefault();
		let rows = "";
		if (rows === "") {
			rows = `<tr><td colspan="5" class="text-center">No Records Found</td></tr>`;
		}
		$("#tbodyid").html(rows);
		$('#photoget1').html(`<img src=""class="business-logo"
													alt="business-logo" style="width:80px;height:100px;">`);
		$('#gbusiname').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gconpern').html(`<span class="text-danger font-weight-bold"></span>`);
		$('#gplgstno').html(`<span class="text-danger font-weight-bold"></span>`);
		const acadid = $('#pracayr option:selected').val();
		const depid = $('#prltgetdept option:selected').val();
		if (!acadid) {
			alert("select which academic year do you need to get the value of the quotation number.");
			$('#pracayr').addClass('green-border');
			return;
		}
		if (!depid) {
			alert("Please select which department do you need for get quotation number");
			$('#prltgetdept').addClass('green-border');
			return;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$.ajax({
			url: 'portal/DepIDBasedPriceListDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getdeid: depid,
				getacadeid: acadid
			},
			success: function(data) {
				$('#pllqouteno').empty();
				$('#pllqouteno').append('<option value="">Select Quotation Number</option>');
				$.each(data, function(index, item) {
					$('#pllqouteno').append(
						`<option value="${item.qureid}">${item.quotationno}</option>`);
				});
			},
			error: function() {
				alert("Failed to load Quotation Number");
			}
		});
	});
function loadthevdrinvoiceinformationqc(qupreid) {
	let qureid = qupreid;
	if (!qureid) {
		alert("Refresh and try again");
		$('#pllqouteno').addClass('green-border');
		return;
	}
	$('#pracayr').removeClass('green-border');
	$('#prltgetdept').removeClass('green-border');
	$('#pllqouteno').removeClass('green-border');
	$.ajax({
		url: 'portal/VendorInvoiceDetails',
		type: 'GET',
		dataType: 'json',
		data: { getqureid: qupreid },
		success: function(data) {
			let rows = "";
			$.each(data, function(i, obj) {
				let itemName = obj.itemname || 'Unknown Item';
				let propValue = obj.propvalue ? `<br><small class="text-dark text-bold">${obj.propvalue}</small>` : '';
				let hsnCode = obj.hsncode || '-';
				let invQty = obj.invqty || '0';
				let invUnit = obj.invunit || '';
				let invRate = obj.invrate || '0.00';
				let igst = obj.igstpercentage || '0';
				let gst = obj.gstpercentage || '0';
				let totalAmount = obj.totalamount || '0.00';
				let invId = obj.invid || '';
				rows += `<tr><td>${i + 1}</td>
				                            <td><strong>${itemName}</strong>${propValue}</td>
				                            <td>${hsnCode}</td>
				                            <td class="text-center">${invQty} ${invUnit}</td>
				                            <td class="text-right">Rs. ${invRate}</td>
				                            <td class="text-center">${igst}%</td>
				                            <td class="text-center">${gst}%</td>
				                            <td class="text-right font-weight-bold text-danger">Rs. ${totalAmount}</td></tr>`;
			});
			if (rows === "") {
				rows = `<tr><td colspan="9" class="text-center text-muted p-3">
				                                No Records Found
				                            </td></tr>`;
			}
			$("#tbodyid").html(rows);
		},
		error: function(xhr, status, error) {
			alert("Failed to load Prepared Generic Item List");
		}
	});
}

function addqcinvprpdetails(buttonele, invpropsnid) {
	let acadid = $('#pracayr').val();
	let depid = $('#prltgetdept').val();
	let qureid = $('#pllqouteno').val();
	let qupreid = $('#plgenitemva').val();
	let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
	let invoiceno = $('#hiddeninvid').val();
	//let getinvsnid=invsnid;
	let getinvpropsnid = invpropsnid;

	if (acadid === 'null' || acadid === '' || acadid === null) {
		$('#pracayr').addClass('green-border').focus();
		alert("Select the Academic year...!");
		return false;
	}
	if (depid === 'null' || depid === '' || depid === null) {
		$('#prltgetdept').addClass('green-border').focus();
		alert("Select the department...!");
		return false;
	}
	if (qureid === 'null' || qureid === '' || qureid === null) {
		$('#pllqouteno').addClass('green-border').focus();
		alert("Select the Quotation Register");
		return false;
	}
	if (qupreid === 'null' || qupreid === '' || qupreid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the Quotation Register");
		return false;
	}
	if (genitemid === 'null' || genitemid === '' || genitemid === null) {
		$('#plgenitemva').addClass('green-border').focus();
		alert("Select the Generic Item");
		return false;
	}
	if (invoiceno === 'null' || invoiceno === '' || invoiceno === null) {
		alert("Refresh and try again");
		return false;
	}
	if (getinvpropsnid === 'null' || getinvpropsnid === '' || getinvpropsnid === null || getinvpropsnid === '0') {
		alert("Refresh and try again");
		return false;
	}
	var fd = new FormData();
	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}
	const checks = [
		{ val: acadid, id: '#pracayr', msg: 'Select the proper academic year' },
		{ val: depid, id: '#prltgetdept', msg: 'Select the proper department' },
		{ val: qureid, id: '#qureid', msg: 'Select the proper quotaion number' },
		{ val: genitemid, id: '#plgenitemva', msg: 'Select the proper generic item name' },
		{ val: qupreid, id: '#plgenitemva', msg: 'Select the proper generic item' },
		{ val: invoiceno, id: '#hiddeninvid', msg: 'Refresh and try again' },
		//{ val: getinvsnid, id:'#di', msg:'Refresh and try again'},
		{ val: getinvpropsnid, id: '#getinvpropsnid', msg: 'Refresh and try again' }
	];
	for (const check of checks) {
		if (isEmpty(check.val)) {
			alert(check.msg);
			const $el = $(check.id);
			$el.addClass('green-border').focus();
			return false;
		}
	}
	fd.append('gacadid', acadid);
	fd.append('gdepid', depid);
	fd.append('gqureid', qureid);
	fd.append('ggenitemid', genitemid);
	fd.append('gqupreid', qupreid);
	fd.append('ginvoiceno', invoiceno);
	fd.append('ggetinvpropsnid', getinvpropsnid);
	$('#pracayr,#prltgetdept,#qureid,#plgenitemva,#plgenitemva').removeClass('green-border');
	$.ajax({
		url: "portal/AddQualitySpecSerialNo",
		data: fd,
		type: "post",
		processData: false,
		contentType: false,
		success: function(data) {
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#appviewrdelqc").on("click", "#appviewrdelqc", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "viewordelqualitycheck" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

$(document)
	.off('change', '.getitemqcvwrdel')
	.on('change', '.getitemqcvwrdel', function(e) {
		e.preventDefault();
		$('#invoiceindividualitem').show();
		$('#invoicealltheitem').hide();
		$('#invoiceqcdetails').show();
		$('#hiddeninvid').val("");
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let gtqureid = $('#pllqouteno').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();
		if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
			alert("Select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
			$('#prltgetdept').addClass('green-border');
			alert("Select appropriate Department");
			return false;
		}
		else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
			$('#pllqouteno').addClass('green-border');
			alert("Select appropriate quotation no details");
			return false;
		}
		else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Select appropriate Generic Item Details");
			return false;
		}
		else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		$.ajax({
			url: 'portal/VendorInvoiceIndiviItemDetails',
			type: 'GET',
			dataType: 'json',
			data: {
				getacadid: acadid,
				getdepid: depid,
				getgtqureid: gtqureid,
				getgenitemid: genitemid,
				getqupreid: qupreid
			},
			success: function(data) {
				if (data && data.length > 0) {
					$.each(data, function(i, obj) {
						let formattedDate = 'N/A';
						if (obj.invdate && obj.invdate !== 'N/A') {
							let parts = obj.invdate.split('-');
							formattedDate = `${parts[2]}-${parts[1]}-${parts[0]}`;
						}
						$('#hiddeninvid').val(obj.invid || '');
						$('#vihsnsac').val(obj.hsncode || '');
						$('#viqty').val(obj.invqty || '0');
						$('#vidisc').val(obj.invdiscount || '0.00');
						$('#viunit').val(obj.invunit || '');
						$('#virate').val(obj.invrate || '0.00');
						$('#vitotamt').val(obj.totalamount || '0.00');
						$('#viigst').val(obj.igstpercentage || '0.00');
						$('#vigst').val(obj.gstpercentage || '0');
						var halfGst = obj.gstpercentage ? (parseFloat(obj.gstpercentage) / 2).toFixed(2) : '0.00';
						$('#vicgst').val(halfGst);
						$('#visgst').val(halfGst);
						// Serial Numbers
						// $('#viserialno').val(obj.serialno || 'No serial numbers tracked.');	
						// Invoice General Header Details
						$('#viinvno').val(obj.invoiceno || 'N/A');
						$('#viinvdate').val(formattedDate || 'N/A');
						$('#vigrdtotqty').val(obj.invgrdqty || 'N/A');
						$('#vigrdtotamt').val(obj.invgrdtotal || 'N/A');
					});
				} else {
					$('#hiddeninvid').val("");
					alert("No details found for the selected individual item.");
					// Reset fields
					$('#vihsnsac, #viqty, #vidisc, #viunit, #virate, #vitotamt, #viigst, #vigst, #vicgst, #visgst, #viinvno, #viinvdate, #vigrdtotqty, #vigrdtotamt').val('');
				}
				loaditemqcdetails(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemqcsrlnodtls(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemserialnosqc(gtqureid, acadid, depid, qupreid, genitemid);
				loaditemspecdetailsonlyvddelqc(gtqureid, acadid, depid, qupreid, genitemid);
				loadgenitmspecdtls(gtqureid, acadid, depid, qupreid, genitemid);
				//loaditemspecserialnosqc(gtqureid, acadid, depid, qupreid, genitemid);
				//loaditemspecdetailsonlyqc(gtqureid, acadid, depid, qupreid, genitemid);
			},
			error: function(xhr, status, error) {
				alert("Failed to load Prepared Generic Item List");
			}
		});
	});

function loaditemqcdetails(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#dynamicPropertyBody");
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading specifications...</td></tr>');
	$.ajax({
		url: 'GetGenItemQualityCheckDetails',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$('#defprocnt, #udescription')
				.val("")
				.prop('readonly', true);
			$('#hiddenqcid').val('');
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var deftprdcnt = item.dfctprodcnt || '0';
					var qcdes = item.qcdescription || 'Unknown Property';
					var qcidval = item.qcid;
					$('#defprocnt, #udescription')
						.val("")
						.prop('readonly', false);
					$('#defprocnt').val(deftprdcnt);
					$('#udescription').val(qcdes);
					$('#hiddenqcid').val(qcidval);
				});
			} else {
				$('#defprocnt')
					.val("0")
					.prop('readonly', true);
				$('#udescription')
					.val("Not Applied or Quality Check passed")
					.prop('readonly', true);
				$('#hiddenqcid').val('');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading specifications.</td></tr>');
		}
	});
}

function updateitemqltycheck() {
	const hidqcid = $.trim($('#hiddenqcid').val() || '');
	const deftproductValue = $('#defprocnt').val();
	const udescription = $.trim($('#udescription').val() || '');
	if (hidqcid === '') {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Please select a valid quality check item and try again.'
		});

		return false;
	}
	if (deftproductValue === undefined ||
		deftproductValue === null ||
		$.trim(String(deftproductValue)) === ''
	) {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Item Code Error',
			autohide: true,
			delay: 4000,
			body: 'Unable to find Defect product count.'
		});

		return false;
	}

	const deftproduct = Number(deftproductValue);

	if (!Number.isFinite(deftproduct) || deftproduct < 0) {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Count',
			autohide: true,
			delay: 4000,
			body: 'Please enter a valid Defect product count.'
		});

		return false;
	}

	if (udescription === '') {
		$(document).Toasts('create', {
			class: 'bg-warning',
			title: 'Description',
			autohide: true,
			delay: 4000,
			body: 'Please enter the description.'
		});
		$('#udescription').focus();
		return false;
	}
	$.ajax({
		type: 'POST',
		url: 'portal/UpdatGenItemQualityCheck',
		data: {
			gethidqcid: hidqcid,
			getdeftproduct: deftproduct,
			getudescription: udescription
		},
		dataType: 'text',
		success: function(response) {
			response = $.trim(response || '');
			if (response === 'SUCCESS') {
				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Quality Check updated successfully.'
				});
				if (
					typeof $currentRow !== 'undefined' &&
					$currentRow &&
					$currentRow.length
				) {
					$currentRow.css('background-color', '#d4edda');
					setTimeout(function() {
						$currentRow.css('background-color', '');
					}, 1000);
				}
				return;
			}

			if (response === 'INVALID_REQUEST') {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Invalid Details',
					autohide: true,
					delay: 5000,
					body: 'Generic Item Quality Check parameters are empty.'
				});

				return;
			}
			if (response === 'SYSTEM_ERROR') {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while updating the Generic Item Quality Check.'
				});
				return;
			}

			if (response === 'FAILED_TO_UPDATE') {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Update Failed',
					autohide: true,
					delay: 5000,
					body: 'The Generic Item Quality Check could not be updated.'
				});
				return;
			}
			if (response === '') {
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Update Failed',
					autohide: true,
					delay: 5000,
					body: 'The server returned an empty response.'
				});
				return;
			}
			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Update Failed',
				autohide: true,
				delay: 5000,
				body: 'Unexpected response received: ' + response
			});
		},
		error: function(xhr, status, error) {
			let errorMessage =
				'A network connection error occurred while updating the Generic Item Quality Check.';
			if (xhr.status === 404) {
				errorMessage = 'Update URL was not found. Please check the servlet URL.';
			}
			else if (xhr.status === 500) {
				errorMessage = 'A server error occurred while updating the Generic Item Quality Check.';
			}
			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: errorMessage
			});
		},
		complete: function() {
			// Enable button again
			// $updateButton.prop('disabled', false);
		}
	});
	return false;
}

function loaditemqcsrlnodtls(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#genItemSrlNo");
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
	$.ajax({
		url: 'GetGenItemQualityCheckSiNoDetails',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var snId = item.qcseid || '';
					var serialVal = item.serialno || '';
					var rowLabel = 'Serial No ' + (index + 1);
					var rowHtml =
						'<tr class="serial-row" data-snid="' + snId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
						'    <td><input type="text" class="form-control form-control-sm serial-input-value" readonly value="' + serialVal + '" /></td><td>' +
						'    <button class="btn btn-danger btn-sm btn-update-serial" onclick="delgenitemserlno(this, \'' + snId + '\')">' +
						'            <i class="fas fa-times"></i>' +
						'        </button>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3">No serial numbers found for this item.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
		}
	});
}

function delgenitemserlno(buttonElement, qcseid) {
	if (!qcseid || String(qcseid).trim() === "") {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Invalid Item Selection. Please refresh and try again.'
		});

		return false;
	}

	// Confirmation before deleting
	if (!confirm("Are you sure you want to delete this Generic Item Serial No.?")) {
		return false;
	}

	$.ajax({
		type: "POST",
		url: "portal/DeleteGenItemSrlNoQC",
		data: {
			getqcseid: qcseid
		},
		success: function(response) {

			response = $.trim(response);

			if (response === "SUCCESS") {

				// Remove ONLY the clicked row
				$(buttonElement).closest('tr').remove();

				// Re-number remaining rows
				$("#genItemSrlNo tr.serial-row").each(function(index) {
					$(this).find("td:first").text("Serial No " + (index + 1));
				});

				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Generic Item Serial No deleted successfully.'
				});

				// If no rows remain
				if ($("#genItemSrlNo tr.serial-row").length === 0) {
					$("#genItemSrlNo").html(
						'<tr>' +
						'<td colspan="3" class="text-center text-muted p-3">' +
						'No serial numbers found for this item.' +
						'</td>' +
						'</tr>'
					);
				}
			}

			else if (response === "RECORD_NOT_FOUND") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Record Not Found',
					autohide: true,
					delay: 5000,
					body: 'The selected Serial No. record was not found.'
				});

			}

			else if (response === "ITEM_CODE_EMPTY") {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Item Code Empty',
					autohide: true,
					delay: 4000,
					body: 'The Item Code is already empty.'
				});

			}

			else if (response === "FAILED_TO_DELETE") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'The Serial No. could not be deleted.'
				});

			}

			else if (response === "SYSTEM_ERROR") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while deleting the Serial No.'
				});

			}

			else {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},

		error: function(xhr, status, error) {

			console.error("Delete error:", error);

			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: 'A network connection error occurred while deleting Serial No.'
			});
		}
	});

	return false;
}


function loaditemspecdetailsonlyvddelqc(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	$.ajax({
		url: 'portal/GetInvoiceGenItemPropertyDetals',
		type: 'GET',
		dataType: 'json',
		data: {
			depid: adepid,
			acadid: aacadid,
			genitemidvalue: agenitemid,
			qureid: aqureid,
			getvqupreid: aqupreid
		},
		success: function(datavalue) {
			// 1. Handle Empty Array []
			if (!datavalue || datavalue.length === 0) {
				$("#upgenitemedit").html('<div class="text-muted text-center p-3">No list values found.</div>');
				return;
			}
			$('#upgenitemedit').empty();
			$('#upgenitemedit1').empty();
			$('#upgenitemedit').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			$('#upgenitemedit1').append(
				$('<option>', {
					value: '',
					text: 'Select Specifications'
				})
			);
			// Check whether there is at least one valid specification
			let hasValue = false;
			$.each(datavalue, function(index, item) {
				let val = item.invoicepropertyvalue;
				if (val != null && String(val).trim() !== '') {
					hasValue = true;
				}
			});
			if (!hasValue) {
				// No specification values found
				$('#itemsepcs').append(
					$('<option>', {
						value: '',
						text: 'Please go on below sub module'
					})
				);
			} else {
				$.each(datavalue, function(index, item) {
					let val = item.invoicepropertyvalue;
					if (val == null || String(val).trim() === '') {
						return;
					}
					val = String(val).trim();
					let qupripid = item.qupripid || '';
					let gitpid = item.gitpid || '';
					let invitpropid = item.invitpropid || '';
					let option = $('<option>', {
						value: gitpid,
						text: val
					});
					option.attr('data-qupripid', qupripid);
					option.attr('data-invitpropid', invitpropid);
					$('#upgenitemedit').append(option);
					$('#upgenitemedit1').append(option);
				});
			}
		},
		error: function(xhr, status, error) {
			if (xhr.status === 403) {
				$("#upgenitemedit").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
				$("#upgenitemedit1").html('<div class="alert alert-danger m-0">Security Error: You are not authorized.</div>');
			} else {
				$("#upgenitemedit").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
				$("#upgenitemedit1").html('<div class="alert alert-danger m-0">An unexpected error occurred. Please try again.</div>');
			}
		}
	});
}

$(document)
	.off('change', '.updategenitemspecdetailqcvddel')
	.on('change', '.updategenitemspecdetailqcvddel', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let gtqureid = $('#pllqouteno').val();
		let genitemid = $('#plgenitemva').find(':selected').data('genitemid');
		let qupreid = $('#plgenitemva').val();
		let invitpropid = $('#upgenitemedit').find(':selected').data('invitpropid');

		if (acadid === 'null' || acadid === '' || acadid === null || acadid === '0') {
			alert("Select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		else if (depid === 'null' || depid === '' || depid === null || depid === '0') {
			$('#prltgetdept').addClass('green-border');
			alert("Select appropriate Department");
			return false;
		}
		else if (gtqureid === 'null' || gtqureid === '' || gtqureid === null || gtqureid === '0') {
			$('#pllqouteno').addClass('green-border');
			alert("Select appropriate quotation no details");
			return false;
		}
		else if (genitemid === 'null' || genitemid === '' || genitemid === null || genitemid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Select appropriate Generic Item Details");
			return false;
		}
		else if (qupreid === 'null' || qupreid === '' || qupreid === null || qupreid === '0') {
			$('#plgenitemva').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		else if (invitpropid === 'null' || invitpropid === '' || invitpropid === null) {
			$('#upgenitemedit').addClass('green-border');
			alert("Refresh and try again ");
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		$('#plgenitemva').removeClass('green-border');
		var $tbody = $("#dynamicspecSerialnoBody");
		$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
		$.ajax({
			url: 'VdrInvcItemSpecSralNofrUpdat',
			type: 'GET',
			data: {
				getgtqureid: gtqureid,
				getacadid: acadid,
				getdepid: depid,
				getqupreid: qupreid,
				getgenitemid: genitemid,
				getinvitpropid: invitpropid
			},
			dataType: 'json',
			success: function(data) {
				$tbody.empty();
				if (data && data.length > 0) {
					$.each(data, function(index, item) {
						var snId = item.invpropsnid || '';
						var propval = item.propvalue || '';
						var serialVal = item.serialno || '';
						var rowLabel = 'Serial No ' + (index + 1);
						var rowHtml =
							'<tr class="serial-row" data-invpropsnid="' + snId + '">' +
							'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
							'<td class="align-middle font-weight-bold text-muted text-sm">' + propval + '</td>' +
							'<td>' + serialVal +
							'</td>' +

							'</tr>';
						$tbody.append(rowHtml);

					});
				} else {
					$tbody.html('<tr><td colspan="4" class="text-center text-danger p-3">No serial numbers found for this item specification.</td></tr>');
				}
				loadvdrgenitemspecdetails();
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error: ", error);
				$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
			}
		});
	});

function loadgenitmspecdtls(qureid, acadid, depid, qupreid, genitemid) {
	let aqureid = qureid;
	let aacadid = acadid;
	let adepid = depid;
	let aqupreid = qupreid;
	let agenitemid = genitemid;
	var $tbody = $("#genItemSpecSrlNo");
	$tbody.html('<tr><td colspan="3" class="text-center p-3"><i class="fas fa-spinner fa-spin"></i> Loading serial numbers...</td></tr>');
	$.ajax({
		url: 'GetGenItemQualityCheckSpecSiNoDetails',
		type: 'GET',
		data: {
			getgtqureid: aqureid,
			getacadid: aacadid,
			getdepid: adepid,
			getqupreid: aqupreid,
			getgenitemid: agenitemid
		},
		dataType: 'json',
		success: function(data) {
			$tbody.empty();
			if (data && data.length > 0) {
				$.each(data, function(index, item) {
					var snId = item.qcspseid || '';
					var serialVal = item.serialno || '';
					var rowLabel = 'Serial No ' + (index + 1);
					var rowHtml =
						'<tr class="serial-row" data-snid="' + snId + '">' +
						'    <td class="align-middle font-weight-bold text-muted text-sm">' + rowLabel + '</td>' +
						'    <td><input type="text" class="form-control form-control-sm serial-input-value" readonly value="' + serialVal + '" /></td><td>' +
						'    <button class="btn btn-danger btn-sm btn-update-serial" onclick="delgenitemspecserlno(this, \'' + snId + '\')">' +
						'            <i class="fas fa-times"></i>' +
						'        </button>' +
						'    </td>' +
						'</tr>';
					$tbody.append(rowHtml);
				});
			} else {
				$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3">No serial numbers found for this item.</td></tr>');
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error: ", error);
			$tbody.html('<tr><td colspan="3" class="text-center text-danger p-3"><i class="fas fa-exclamation-triangle"></i> Error loading serial numbers.</td></tr>');
		}
	});
}

function delgenitemspecserlno(buttonElement, qcseid) {
	if (!qcseid || String(qcseid).trim() === "") {
		$(document).Toasts('create', {
			class: 'bg-danger',
			title: 'Invalid Selection',
			autohide: true,
			delay: 4000,
			body: 'Invalid Item Selection. Please refresh and try again.'
		});
		return false;
	}
	// Confirmation before deleting
	if (!confirm("Are you sure you want to delete this Generic Item Serial No.?")) {
		return false;
	}

	$.ajax({
		type: "POST",
		url: "portal/DeleteGenItemSpecSrlNoQC",
		data: {
			getqcspseid: qcseid
		},
		success: function(response) {

			response = $.trim(response);

			if (response === "SUCCESS") {

				// Remove ONLY the clicked row
				$(buttonElement).closest('tr').remove();

				// Re-number remaining rows
				$("#genItemSrlNo tr.serial-row").each(function(index) {
					$(this).find("td:first").text("Serial No " + (index + 1));
				});

				$(document).Toasts('create', {
					class: 'bg-success',
					title: 'Operation Successful',
					autohide: true,
					delay: 4000,
					body: 'Generic Item Serial No deleted successfully.'
				});

				// If no rows remain
				if ($("#genItemSrlNo tr.serial-row").length === 0) {
					$("#genItemSrlNo").html(
						'<tr>' +
						'<td colspan="3" class="text-center text-muted p-3">' +
						'No serial numbers found for this item.' +
						'</td>' +
						'</tr>'
					);
				}
			}

			else if (response === "RECORD_NOT_FOUND") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Record Not Found',
					autohide: true,
					delay: 5000,
					body: 'The selected Serial No. record was not found.'
				});

			}

			else if (response === "ITEM_CODE_EMPTY") {

				$(document).Toasts('create', {
					class: 'bg-warning',
					title: 'Item Code Empty',
					autohide: true,
					delay: 4000,
					body: 'The Item Code is already empty.'
				});

			}

			else if (response === "FAILED_TO_DELETE") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'The Serial No. could not be deleted.'
				});

			}

			else if (response === "SYSTEM_ERROR") {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'System Error',
					autohide: true,
					delay: 5000,
					body: 'A system error occurred while deleting the Serial No.'
				});

			}

			else {

				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Delete Failed',
					autohide: true,
					delay: 5000,
					body: 'Unexpected response received: ' + response
				});
			}
		},

		error: function(xhr, status, error) {

			console.error("Delete error:", error);

			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Connection Error',
				autohide: true,
				delay: 5000,
				body: 'A network connection error occurred while deleting Serial No.'
			});
		}
	});

	return false;
}

$(document).ready(function() {
	$(document).off("click", "#reportqc").on("click", "#reportqc", function(e) {
		e.preventDefault();
		$.ajax({
			url: "portal/JSPFileHandler",
			type: "GET",
			data: { page: "qualitycheckreport" },
			success: function(result) {
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

$(document)
	.off('click', '#downAcaYearExcelqcdtls')
	.on('click', '#downAcaYearExcelqcdtls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		/*if (depid == null || depid.trim() === "") {
			alert("Please select Department");
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}*/
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downdepwiseexclqcdls')
	.on('click', '#downdepwiseexclqcdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downqutenowiexclqcdls')
	.on('click', '#downqutenowiexclqcdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').removeClass('green-border');
			$('#pllqouteno').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downallvdrexclqcdls')
	.on('click', '#downallvdrexclqcdls', function(e) {
		e.preventDefault();
		let vdrid = $('#prllvendorlist').val();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		$('#prllvendorlist').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downAcaYearExcelqcsralnodtls')
	.on('click', '#downAcaYearExcelqcsralnodtls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		/*if (depid == null || depid.trim() === "") {
			alert("Please select Department");
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}*/
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSerialNoReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downdepwiseexclqcserialnodls')
	.on('click', '#downdepwiseexclqcserialnodls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSerialNoReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downqutenowiexclqcsrlnodls')
	.on('click', '#downqutenowiexclqcsrlnodls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').removeClass('green-border');
			$('#pllqouteno').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSerialNoReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downallvdrexclsrlnoqcdls')
	.on('click', '#downallvdrexclsrlnoqcdls', function(e) {
		e.preventDefault();
		let vdrid = $('#prllvendorlist').val();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		$('#prllvendorlist').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSerialNoReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downAcaYearExcelqcspecdtls')
	.on('click', '#downAcaYearExcelqcspecdtls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		/*if (depid == null || depid.trim() === "") {
			alert("Please select Department");
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select Quotation Number");
			return false;
		}*/
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSpecificationReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downdepwiseexclqcspecdls')
	.on('click', '#downdepwiseexclqcspecdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSpecificationReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		/*form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));*/
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downqutenowiexclqcspecdls')
	.on('click', '#downqutenowiexclqcspecdls', function(e) {
		e.preventDefault();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		// Null / Empty validation
		if (acadid == null || acadid.trim() === "") {
			alert("Please select appropriate Academic Year");
			$('#pracayr').addClass('green-border');
			return false;
		}
		if (depid == null || depid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').addClass('green-border');
			return false;
		}
		if (qureid == null || qureid.trim() === "") {
			alert("Please select appropriate Department");
			$('#pracayr').removeClass('green-border');
			$('#prltgetdept').removeClass('green-border');
			$('#pllqouteno').addClass('green-border');
			return false;
		}
		$('#pracayr').removeClass('green-border');
		$('#prltgetdept').removeClass('green-border');
		$('#pllqouteno').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSpecificationReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		$('body').append(form);
		form.submit();
	});

$(document)
	.off('click', '#downallvdrexclspecqcdls')
	.on('click', '#downallvdrexclspecqcdls', function(e) {
		e.preventDefault();
		let vdrid = $('#prllvendorlist').val();
		let acadid = $('#pracayr').val();
		let depid = $('#prltgetdept').val();
		let qureid = $('#pllqouteno').val();
		if (vdrid == null || vdrid.trim() === "") {
			alert("Please select appropriate Vendor");
			$('#prllvendorlist').addClass('green-border');
			return false;
		}
		$('#prllvendorlist').removeClass('green-border');
		let form = $('<form>', {
			method: 'GET',
			action: contextPath + '/portal/QualityControlSpecificationReportExcel'
		});
		form.append($('<input>', {
			type: 'hidden',
			name: 'acadid',
			value: acadid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'depid',
			value: depid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'qureid',
			value: qureid
		}));
		form.append($('<input>', {
			type: 'hidden',
			name: 'vdrid',
			value: vdrid
		}));
		$('body').append(form);
		form.submit();
	});
	//delete quality check
	function delqualitycheckentries() {
		let gqcid=$('#hiddenqcid').val();
		if (!gqcid || String(gqcid).trim() === "") {
			$(document).Toasts('create', {
				class: 'bg-danger',
				title: 'Invalid Selection',
				autohide: true,
				delay: 4000,
				body: 'Please refresh and try again (or) No defected product available.'
			});
			return false;
		}
		if (!confirm("Are you sure you want to delete this?")) {
			return false;
		}
		$.ajax({
			type: "POST",
			url: "portal/DeleteGenItemQC",
			data: {
				getqcid: gqcid
			},
			success: function(response) {
				response = $.trim(response);
				if (response === "SUCCESS") {
					// Remove ONLY the clicked row
				$(document).Toasts('create', {
						class: 'bg-success',
						title: 'Operation Successful',
						autohide: true,
						delay: 4000,
						body: 'Generic Item (Defect Item) deleted successfully.'
					});
						
				}
				else if (response === "RECORD_NOT_FOUND") {
					$(document).Toasts('create', {
						class: 'bg-danger',
						title: 'Record Not Found',
						autohide: true,
						delay: 5000,
						body: 'The selected record was not found.'
					});
				}
				else if (response === "ITEM_CODE_EMPTY") {
					$(document).Toasts('create', {
						class: 'bg-warning',
						title: 'Item Code Empty',
						autohide: true,
						delay: 4000,
						body: 'The defected item is already empty.'
					});
				}
				else if (response === "FAILED_TO_DELETE") {
					$(document).Toasts('create', {
						class: 'bg-danger',
						title: 'Delete Failed',
						autohide: true,
						delay: 5000,
						body: 'The defected item could not be deleted.'
					});
				}
				else if (response === "SYSTEM_ERROR") {
					$(document).Toasts('create', {
						class: 'bg-danger',
						title: 'System Error',
						autohide: true,
						delay: 5000,
						body: 'A system error occurred while deleting the Serial No.'
					});
				}
				else {
					$(document).Toasts('create', {
						class: 'bg-danger',
						title: 'Delete Failed',
						autohide: true,
						delay: 5000,
						body: 'Unexpected response received: ' + response
					});
				}
			},
			error: function(xhr, status, error) {
				console.error("Delete error:", error);
				$(document).Toasts('create', {
					class: 'bg-danger',
					title: 'Connection Error',
					autohide: true,
					delay: 5000,
					body: 'A network connection error occurred while deleting defected item.'
				});
			}
		});
		return false;
	}
	
	function uplodqltychkimg()
	{
	let qcid=$('#hiddenqcid').val();
	var file = $("#qattachment")[0].files[0];
	
	if (!file) {
		alert("Please select an PDF.");
		return;
			}
		//var genitemid = $("#plgenitemva option:selected").data("genitemid");
		var formData = new FormData();
		formData.append("itemImage", file);
		formData.append("getqcidv",qcid);
		
		$.ajax({
			url: "AddGenItemQCAttachUpload",
			type: "POST",
			data: formData,
			processData: false,
			contentType: false,
			success: function(response) {
				$(".content-wrapper").html(response);
			},
			error: function() {
				alert("Upload failed.");
			}
		});
	}
	
$(document).ready(function() {
	$(document).off("click", "#villageortown").on("click", "#villageortown", function(e) {
		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "portal/JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "villagename" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

$(document).ready(function() {
	// Store the current value before editing
	$(document).on("focusin mousedown", ".date-field", function() {
		if ($(this).data("old-val") === undefined) {
			$(this).data("old-val", this.value);
			//console.log("Stored:", this.value);
		}
	});
	// Restore old value on ESC
	$(document).on("keydown", ".date-field", function(e) {
		if (e.key === "Escape" || e.keyCode === 27) {

			e.preventDefault();

			var oldVal = $(this).data("old-val");

			if (oldVal !== undefined) {
				$(this).val(oldVal);
				$(this).trigger("change");
				console.log("Restored:", oldVal);
			}
			$(this).blur();
		}
	});
	// After a normal change, make the new value the old value
	$(document).on("change", ".date-field", function() {
		$(this).data("old-val", this.value);
	});
	// Remove stored value when leaving the field
	$(document).on("blur", ".date-field", function() {
		$(this).removeData("old-val");
	});

});

function addvillageortown() {

	let villagename = $('#villagenamevalue').val();
	let areatype = $('#areatype').val();
	let description = $('#description').val();
	if (villagename === 'null' || villagename === '' || villagename === null || villagename === 0) {
		alert("Enter appropriate village name and town name");
		$('#villagenamevalue').addClass('green-border');
		$("#villagenamevalue").fadeIn("slow");
		return false;
	}
	else if (areatype === 'null' || areatype === '' || areatype === null) {
		alert("Select appropriate Area Type");
		$('#villagenamevalue').removeClass('green-border');
		$('#areatype').addClass('green-border');
		$("#description").fadeIn("slow");
		return false;
	}

	else if (description === 'null' || description === '' || description === null) {
		alert("Enter appropriate description");
		$('#villagenamevalue').removeClass('green-border');
		$('#areatype').removeClass('green-border');
		$('#description').addClass('green-border');
		$("#description").fadeIn("slow");
		return false;
	}

	else {
		$('#villagenamevalue').removeClass('green-border');
		$('#areatype').removeClass('green-border');
		$('#description').removeClass('green-border');
		var dataString = "villagename=" + villagename + "&areatype=" + areatype + "&description=" + description;
		$.ajax({
			type: "POST",
			url: "AddVillageName",
			async: false,
			data: dataString,
			success: function(data) {
				$('.content-wrapper').html(data);
			}
		});

	}
}

function updatevillageortown(value) {
	var depid = value;
	console.log("Clicked update village button. ID:", depid);

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateVillageTownModalContent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#updatedeptmodalbodycontent").html(data);
			initializeStatusFieldBehavior();
			$('#updatevillageortown-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function updatevillagename() {
	let villid = $("#udepid").val();
	let villagename = $("#uabbre").val();
	let areatype = $("#uareatype").val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (villagename === 'null' || villagename === '' || villagename === null || villagename === 0) {
		$('#uabbre').addClass('green-border');
		alert("Enter appropriate village name");
	}
	else if (areatype === 'null' || areatype === '' || areatype === null || areatype === 0) {
		$('#uabbre').removeClass('green-border');
		$('#uareatype').addClass('green-border');
		alert("Enter valid area type");
	}
	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#uselectstatus').removeClass('green-border');
		$('#uareatype').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#uabbre').removeClass('green-border');
		$('#uareatype').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (villid === 'null' || villid === '' || villid === null) {
		$('#uabbre').removeClass('green-border');
		$('#uareatype').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "villid=" + villid + "&areatype=" + areatype + "&villagename=" + villagename + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "UpdateVillageName",
			async: false,
			data: dataString1,

			success: function(data) {

				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
			}
		});
	}
}

function villagenamedelete(id) {

	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var value = id;

		$.ajax({
			url: "DeleteVillageName",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
			}

		});
	}
	return false;
}

/*$(document).ready(function(){
	  $("#staffcategory").unbind("click").click(function(e){
	  e.preventDefault();
		e.stopPropagation();
$.ajax({url: "staffcategory.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});*/


$(document).ready(function() {
	$(document).off("click", "#staffcategory").on("click", "#staffcategory", function(e) {
		//$("#staffcategory").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		e.stopPropagation();
		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "staffcategory" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading staff category page:", status, error, xhr.responseText);
				alert("Error loading staff category content.");
			}
		});
	});
});

function addstaffcategory() {
	let staffcategory = $('#stcatname').val();
	let description = $('#description').val();
	if (staffcategory === 'null' || staffcategory === '' || staffcategory === null || staffcategory === 0) {
		alert("Enter appropriate Staff Category details");
		$('#stcatname').addClass('green-border');
		$("#stcatname").fadeIn("slow");
		return false;
	}
	else if (description === 'null' || description === '' || description === null) {
		alert("Enter appropriate description");
		$('#stcatname').removeClass('green-border');
		$('#description').addClass('green-border');
		$("#description").fadeIn("slow");
		return false;
	}
	else {
		$('#stcatname').removeClass('green-border');
		$('#description').removeClass('green-border');
		var dataString = "staffcategory=" + staffcategory + "&description=" + description;
		$.ajax({
			type: "POST",
			url: "AddStaffCategory",
			async: false,
			data: dataString,
			success: function(data) {
				$('.content-wrapper').html(data);
			}
		});

	}
}

/*//VILLAGE UPDATE
$(document).ready(function(){
	
	$(".updatestaffcategory").click(function(){
			  
	 $("#updatedept-modal").modal("show") 
		 var stcatid=$(this).attr('id'); 
	$.ajax({
	url:"staffcategory.jsp",
	type:"post",
	data:"stcatid="+stcatid,
	async: false,
	success:function(data){
	$(".content-wrapper").html(data);
	}
	});
	});
});*/

function openupdatestaffcategory(value) {
	/*$(document).on("click", ".updateacayear", function(e){
		e.preventDefault();
		e.stopPropagation();*/

	var depid = value;
	console.log("Clicked update village button. ID:", depid);

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestaffcategorymodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			initializeStatusFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
	// });
}

function updatestaffcategory() {
	let stcatid = $("#hiddenid").val();
	let staffcategory = $("#ustcatname").val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (staffcategory === 'null' || staffcategory === '' || staffcategory === null || staffcategory === 0) {
		$('#ustcatname').addClass('green-border');
		alert("Enter appropriate Staff Category");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#ustcatname').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#ustcatname').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (stcatid === 'null' || stcatid === '' || stcatid === null) {
		$('#ustcatname').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "stcatid=" + stcatid + "&staffcategory=" + staffcategory + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "UpdateStaffCategory",
			async: false,
			data: dataString1,

			success: function(data) {

				isFormValid1 = data;
				$('.content-wrapper').html(data);
			}
		});
	}
}

function staffcategorydelete(id) {

	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var value = id;

		$.ajax({
			url: "DeleteStaffCategory",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
			}

		});
	}
	return false;
}

//staff Basic Details
/*$(document).ready(function(){
	  $("#staffbasicdetails").unbind("click").click(function(e){
	  e.preventDefault();
		e.stopPropagation();
	    
  $.ajax({url: "staffbasicdetails.jsp", 
  	
		success: function(result){
	$(".content-wrapper").html(result);
  }   
  });
});
});*/


$(document).ready(function() {
	$(document).off("click", "#staffbasicdetails").on("click", "#staffbasicdetails", function(e) {

		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "staffbasicdetails" }, // Tell the servlet which page to load
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading staff basic details page:", status, error, xhr.responseText);
				alert("Error loading staff basic details page content.");
			}
		});
	});
});

//staff code and increase value
function getstaffcode() {
	$(document).ready(function() {
		$('#gstaffcode, .gstaffcode').find('input').remove();
		$('#gstaffcode, .gstaffcode').find('label').remove();
		$('.gstaffcode').remove();
		let staffcatidg = $('#staffcate').val();
		$.ajax({
			method: 'POST',
			url: "GetStaffCIncr",
			data: { staffcatidg: staffcatidg },
			dataType: 'json',
			success: function(json) {
				var info1 = json.data;
				console.log(info1);
				$.each(info1, function(index, element) {
					$('#staffcate').after('<div class="form-group p-0 gstaffcode"><label for="gstaffcode">STAFF CODE</label><input class="form-control p-0" type="text" id="gstaffcode" name="gstaffcode"style="color:red;font-weight: bold;font-size:25px;" value="' + element.staffcodevalue + '" readonly/></div>');
				});
			},
			async: false,
			global: false,
			error: function() {
				$('#staffcate').after('<input type="text" disabled="disabled" value="No Value"/>');
			}
		});
	});
}

function maristachange() {
	$(document).ready(function() {

		$("#spousename").val('');
		let maritsta = $('#maritsta').val();

		if (maritsta === 'married') {

			$("#spousename").val('').prop('readonly', false); // Update the input value with the server's response

		}

		else if ((maritsta === 'unmarried')) {
			$("#spousename").val('Not Applicable').prop('readonly', true);
		}
		else {

			$("#spousename").val('').prop('readonly', true);
		}
	});
}

function staffimageadd() {
	$(document).ready(function() {

		var fd = new FormData();
		let filesize = ($("#staffphotoattachmentfile")[0].files[0].size / 1024);
		if (filesize < 90) {
			fd.append('file', $('#staffphotoattachmentfile')[0].files[0]);
		}
		else {
			alert("Image File maximum size must be 90 kb");
			$("#staffphotoattachmentfile").val("");
			return false;
		}
	});
}

function addempdetails() {
	var fd = new FormData();
	fd.append('file', $('#staffphotoattachmentfile')[0].files[0]);

	let staffcate = $('#staffcate').val();
	let staffcode = $('#gstaffcode').val();
	let staferrorvalue = 'ERROR';

	let staffname = $('#staffname').val();
	let edate = $('#edate').val();

	let gender = $('#gender').val();
	let fathername = $('#fathername').val();
	let mothername = $('#mothername').val();
	let maritsta = $('#maritsta').val();
	let spousename = $('#spousename').val();
	let religion = $('#religion').val();
	let community = $('#community').val();
	let caste = $('#caste').val();
	let blood = $('#blood').val();
	let bloodvalue = encodeURIComponent(blood);
	let empmob = $('#empmob').val();
	let empmoba = $('#empmoba').val();
	let commadd = $('#commadd').val();
	let permaadd = $('#permaadd').val();
	let village = $('#getvillage').val();
	let dateofjoin = $('#dateofjoin').val();
	let aatharno = $('#aatharno').val();
	let pan = $('#pan').val();
	let status = "active";

	if ($('#staffphotoattachmentfile').get(0).files.length === 0) {
		alert("Attach concern staff photo below 90 KB");
		$('#staffphotoattachmentfile').addClass('green-border');
		return false;
	}

	else if (staffcate === 'null' || staffcate === '' || staffcate === null || staffcate === 0) {
		alert("Select appropriate Staff Category");
		$('#staffcate').addClass('green-border');
		return false;
	}
	else if (staffcode === 'null' || staffcode === '' || staffcode === null || staffcode === 0 || staffcode.startsWith(staferrorvalue)) {
		alert("Refresh the page and try again");
		$('#staffcode').addClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (staffname === 'null' || staffname === '' || staffname === null || staffname === 0) {
		alert("Enter appropriate Staff name");
		$('#staffname').addClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (edate === 'null' || edate === '' || edate === null || edate === 0) {
		alert("Enter appropriate Staff date of birth");
		$('#edate').addClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (gender === 'null' || gender === '' || gender === null || gender === 0) {
		alert("Select appropriate gender");
		$('#gender').addClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (fathername === 'null' || fathername === '' || fathername === null || fathername === 0) {
		alert("Enter appropriate father name");
		$('#fathername').addClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (mothername === 'null' || mothername === '' || mothername === null || mothername === 0) {
		alert("Enter appropriate mother name");
		$('#mothername').addClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (maritsta === 'null' || maritsta === '' || maritsta === null || maritsta === 0) {
		alert("Select appropriate Status");
		$('#maritsta').addClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (spousename === 'null' || spousename === '' || spousename === null || spousename === 0) {
		alert("Enter appropriate spouce name");
		$('#spousename').addClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}


	else if (religion === 'null' || religion === '' || religion === null || religion === 0) {
		alert("Select appropriate religion");
		$('#religion').addClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (community === 'null' || community === '' || community === null || community === 0) {
		alert("select appropriate community");
		$('#community').addClass('green-border');
		$('#religion').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (caste === 'null' || caste === '' || caste === null || caste === 0) {
		alert("Enter appropriate caste");
		$('#caste').addClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (blood === 'null' || blood === '' || blood === null || blood === 0) {
		alert("Select appropriate blood group");
		$('#blood').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');

		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (empmob === 'null' || empmob === '' || empmob === null || empmob === 0) {
		alert("Enter appropriate staff mobile no");
		$('#empmob').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (empmoba === 'null' || empmoba === '' || empmoba === null || empmoba === 0) {
		alert("Enter appropriate staff alternate mobile no");
		$('#empmoba').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (commadd === 'null' || commadd === '' || commadd === null || commadd === 0) {
		alert("Enter appropriate staff communication address");
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#commadd').addClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (permaadd === 'null' || permaadd === '' || permaadd === null || permaadd === 0) {
		alert("Enter appropriate staff permanent address");
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#permaadd').addClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (village === 'null' || village === '' || village === null || village === 0) {
		alert("Enter appropriate staff area");
		$('#getvillage').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (dateofjoin === 'null' || dateofjoin === '' || dateofjoin === null || dateofjoin === 0) {
		alert("Enter appropriate staff dateof joining");
		$('#dateofjoin').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (aatharno === 'null' || aatharno === '' || aatharno === null || aatharno === 0) {
		alert("Enter appropriate staff aathaar no");
		$('#aatharno').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#dateofjoin').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (pan === 'null' || pan === '' || pan === null || pan === 0) {
		alert("Enter appropriate staff PAN no");
		$('#pan').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#aatharno').removeClass('green-border');
		$('#dateofjoin').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}


	else {
		$('#pan').removeClass('green-border');
		$('#aatharno').removeClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#dateofjoin').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');


		$.ajax({
			url: 'AddStaffBasicDetails?staffcate=' + staffcate + "&staffcode=" + staffcode + "&staffname=" + staffname + "&edate=" + edate +
				"&gender=" + gender + "&fathername=" + fathername + "&mothername=" + mothername +
				"&maritsta=" + maritsta + "&spousename=" + spousename +
				"&religion=" + religion + "&community=" + community + "&caste=" + caste + "&blood=" + bloodvalue +
				"&empmob=" + empmob + "&empmoba=" + empmoba + "&commadd=" + commadd +
				"&permaadd=" + permaadd + "&village=" + village + "&dateofjoin=" + dateofjoin +
				"&aatharno=" + aatharno + "&pan=" + pan + "&status=" + status,
			data: fd,
			type: "post",
			processData: false,
			contentType: false,

			success: function(data) {
				$(".content-wrapper").html(data);
				$(window).scrollTop(0);
			}
		});
	}

}


/*//update staff form
$(document).ready(function(){
	
	$(".editstaffform").click(function(){
	var empid=$(this).attr('id'); 
	
	let status="active";
	$.ajax({
	url:"staffbasicdetails.jsp",
	data:"staffidvalue="+empid+"&status="+status,
	type:"post",	
	async: false,
	success:function(data){
	$(".content-wrapper").html(data);
	}
	
	});
	});
});*/

function openupdatestaffstaffpersonal(value) {

	var depid = value;
	console.log("Clicked update village button. ID:", depid);

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestaffpersonaldetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			//initializeStatusFieldBehavior();
			initializeVillageFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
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


// update the staff form
$(document).ready(function() {
	let uempid = $("#ustaffidval").val();

	$("#admitstaffupdateform").validate({
		rules: {

			uempname: {
				required: true,
				maxlength: 49
			},
			udob: {
				required: true,

			},
			ugendervalue: {
				required: true,
			},

			ufathername: {
				required: true,
				maxlength: 19
			},

			umothername: {
				required: true,
			},
			umarit:
			{
				required: true,

			},

			uspouse: {
				required: true,
			},
			ureligion: { required: true, },
			ucommunity: { required: true, },
			ucaste: { required: true, maxlength: 49 },



			ublood:
			{
				required: true,
			},
			umobno: {
				required: true,
				maxlength: 10,
				digits: true
			},

			ualmobno: {
				required: true,
				maxlength: 10,
				digits: true
			},
			ucommadd: {
				required: true,
				maxlength: 199
			},
			upermaadd:
			{
				required: true,
				maxlength: 199
			},
			villid:
			{
				required: true
			},

			udoj:
			{
				required: true
			},
			uaathar: {
				required: true,
				digits: true,
				maxlength: 12
			},
			upan: {
				required: true,
			}


		},
		messages: {

			uempname: {
				required: "Enter appropriate Staff Name with initial",
				maxlength: "You crossed Maximum length"
			},

			ugendervalue: {
				required: "Select appropriate gender",
			},

			ufathername: {
				required: "Enter appropriate Staff's Father name",
				maxlength: "You crossed maximum length"
			},

			umothername: {
				required: "Enter appropriate Staff's Mother name",
			},
			umarit:
			{
				required: "select appropriate marital status",

			},

			uspouse: {
				required: "Enter spouse name husband name or wife name",
			},
			ureligion: { required: "Enter appropriate religion", },
			ucommunity: { required: "Enter appropriate community", },
			ucaste: {
				required: "Enter appropriate caste or subcaste",
				maxlength: "You crossed maximum length(49)",
			},


			ublood:
			{
				required: "Select appropriate staff's blood group",
			},
			umobno: {
				required: "Enter staff mobile no",
				maxlength: "You crossed maximum length",
				digits: "Enter numbers only"
			},

			ualmobno: {
				required: "Enter Staff alternate mobile no",
				maxlength: "you crossed maximum length",
				digits: "Enter numbers only"
			},
			ucommadd: {
				required: "Enter appropriate Communication address",
				maxlength: "You crossed maximum length"
			},
			upermaadd:
			{
				required: "Enter appropriate permanent address",
				maxlength: "You crossed maximum length"
			},

			uaathar: {
				required: "enter appropriate aadhaar no",
				digits: "Number only allowed",
				maxlength: "You crossed maximum length"
			},

			upan: {
				required: "Enter appropriate pan number",
			},
		},
		submitHandler: function(form) {
			values = $(form).serialize();
			$.ajax({
				url: "UpdateStaffBasicDetails?uempidvalue=" + uempid,
				type: "post",
				data: values,
				success: function(data) {
					$(".content-wrapper").html(data);

					$(window).scrollTop(0);
				}
			});
		}
	});
});

//Staff delete
function deleteempdetails(id) {

	if (confirm("Are you sure, Do you want to delete?")) {
		var value = id;

		$.ajax({
			url: "DeleteStaff",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
			}

		});
	}
	return false;
}

/*//ADD EMPLOYEE BANK TYPE
$(document).ready(function(){
	  $("#staffbankinfo").unbind("click").click(function(e){
	  e.preventDefault();
		e.stopPropagation();
$.ajax({url: "staffbankdetails.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});*/


$(document).ready(function() {
	$(document).off("click", "#staffbankinfo").on("click", "#staffbankinfo", function(e) {


		e.preventDefault(); // Prevent default link behavior
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "staffbankdetails" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading staff basic details page:", status, error, xhr.responseText);
				alert("Error loading staff basic details page content.");
			}
		});
	});
});


function updatestaffbankdetails(value) {

	var depid = value;
	console.log("Clicked add / update staff bank details button. ID:", depid);

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestaffbankdetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			//initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function addbankdetails() {
	let hiempidval = $(':hidden#hiddenid').val();
	let accholdname = $('#accholdname').val();
	let bankname = $('#bankname').val();
	let accno = $('#accno').val();
	let ifsc = $('#ifsc').val();
	if (accholdname === 'null' || accholdname === '' || accholdname === null) {
		$('#accholdname').addClass('green-border');
		alert("Enter appropriate Account holder name");
	}
	else if (bankname === 'null' || bankname === '' || bankname === null) {
		$('#accholdname').removeClass('green-border');
		$('#bankname').addClass('green-border');
		alert("Enter Full bank name");
	}
	else if (accno === 'null' || accno === '' || accno === null) {
		$('#accholdname').removeClass('green-border');
		$('#bankname').removeClass('green-border');
		$('#accno').addClass('green-border');
		alert("Enter full account no");
	}
	else if (ifsc === 'null' || ifsc === '' || ifsc === null) {
		$('#accholdname').removeClass('green-border');
		$('#bankname').removeClass('green-border');
		$('#accno').removeClass('green-border');
		$('#ifsc').addClass('green-border');
		alert("Enter full IFS CODE");
		return false;
	}
	else if (hiempidval === 'null' || hiempidval === '' || hiempidval === null || hiempidval === 0) {
		$('#accholdname').removeClass('green-border');
		$('#bankname').removeClass('green-border');
		$('#accno').removeClass('green-border');
		$('#ifsc').removeClass('green-border');

		alert("Refresh the whole page and try again");
	}
	else {
		$('#accholdname').removeClass('green-border');
		$('#bankname').removeClass('green-border');
		$('#accno').removeClass('green-border');
		$('#ifsc').removeClass('green-border');
		dataString1 = "accholdname=" + accholdname + "&bankname=" + bankname + "&accno=" + accno + "&ifsc=" + ifsc + "&hiempidval=" + hiempidval;
		$.ajax({
			type: "POST",
			url: "UpdateStaffBankDetails",
			async: false,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
			}
		});
	}
}

$(document).ready(function() {
	$(document).off("click", "#classes").on("click", "#classes", function(e) {
		e.preventDefault(); // Prevent default link behavior
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "classesfile" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading classes page:", status, error, xhr.responseText);
				alert("Error loading classes page content.");
			}
		});
	});
});
function addbaseclassfile() {
	let classnamefile = $('#baseclasnameget').val();

	if (classnamefile === 'null' || classnamefile === '' || classnamefile === null || classnamefile === 0) {
		alert("Enter appropriate class name details");
		$('#baseclasnameget').addClass('green-border');
		$("#baseclasnameget").fadeIn("slow");
		return false;
	}
	else {
		$('#baseclasnameget').removeClass('green-border');
		var dataString = "baseclassname=" + classnamefile;
		$.ajax({
			type: "POST",
			url: "AddBaseClasses",
			async: false,
			data: dataString,
			success: function(data) {
				$('.content-wrapper').html(data);
			}
		});
	}
}

function openupdatebaseclassdetails(value) {
	var depid = value;
	console.log("Clicked add / update staff bank details button. ID:", depid);
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatebaseclassmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			//initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});

}

function updatebaseclasses() {
	let baclaid = $("#hiddenid").val();
	let baseclassname = $("#utbaseclassname").val();

	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		$('#utbaseclassname').addClass('green-border');
		alert("Enter appropriate base class name");
	}
	else if (baclaid === 'null' || baclaid === '' || baclaid === null) {
		$('#utbaseclassname').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "baclaid=" + baclaid + "&baseclassname=" + baseclassname;
		$.ajax({
			type: "POST",
			url: "UpdateBaseClasses",
			async: false,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
			}
		});
	}
}

function baseclassnamedelete(id) {

	if (confirm("Are you sure, Do you want to delete?")) {
		var value = id;

		$.ajax({
			url: "DeleteBaseClasses",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
			}
		});
	}
	return false;
}

function assignclassincharge() {

	$.ajax({
		url: "JSPFileHandler", // Target the new dispatcher servlet
		type: "GET", // Use GET for simply loading the page
		data: { page: "assignstaffintoclass" }, // Tell the servlet which page to load
		success: function(result) {
			//initializeStatusFieldBehavior();
			$("#setstaffwithclass").html(result);

		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading classes page:", status, error, xhr.responseText);
			alert("Error loading classes page content.");
		}
	});
}

function quckentryempphoto(idvalue) {
	$('#photogetvalue').val();
	let empidvalue = idvalue;
	console.log(idvalue);
	const imageDeliveryUrlBase = contextPath + "/ImageDelivery?file=";

	$('.empohoto-container').remove();
	$('#empohoto').remove();
	$('.empohoto').remove();

	if (empidvalue === 'null' || empidvalue === '' || empidvalue === null || empidvalue === 0) {
		$('#assignstaffintoclass').addClass('green-border');
		alert("Select appropriate staff");
	} else {
		$('#assignstaffintoclass').removeClass('green-border');

		$.ajax({
			method: "GET",
			url: "IDBasedStaffDetails", // Your backend to get the image file name
			data: { empidvalue: empidvalue },
			dataType: 'json',
			success: function(json) {
				var info1 = json.data;

				if (!info1 || info1.length === 0) {
					$('#photogetvalue').after('<div class="form-group p-0 empohoto-container"><p>No photo records found.</p></div>');
				} else {
					$.each(info1, function(index, element) {
						var finalFileValue = element.qeukgempphoto;
						var newImageUrl = imageDeliveryUrlBase + finalFileValue;
						console.log(newImageUrl);
						// Create and append new image
						var imgTag = $('<img>', {
							id: 'staffidvaluephoto',
							src: newImageUrl,
							class: 'empohoto',
							alt: 'Staff Photo',
							style: 'max-width: 150px; border-radius: 5px;max-height:150px;'
						});
						$('#photogetvalue').after(imgTag);
					});
				}
			},
			error: function(xhr, status, error) {
				console.error("AJAX error fetching staff photo:", status, error);
				console.log("Response text:", xhr.responseText);
				$('#photogetvalue').after('<div class="form-group p-0 empohoto-container"><p style="color: red;">Error loading photo.</p></div>');
			}
		});
	}
}

function assignstaffintoclass() {
	let baseclassid = $('#nonassclassname').val();
	let staffid = $('#asstaffname').val();
	if (baseclassid === 'null' || baseclassid === '' || baseclassid === null || baseclassid === 0) {
		alert("Select appropriate class");
		$('#nonassclassname').addClass('green-border');
		$("#nonassclassname").fadeIn("slow");
		return false;
	}
	else if (staffid === 'null' || staffid === '' || staffid === null || staffid === 0) {
		alert("Select concern Staff");
		$('#nonassclassname').removeClass('green-border');
		$('#asstaffname').addClass('green-border');
		$("#asstaffname").fadeIn("slow");
		return false;
	}
	else {
		$('#nonassclassname').removeClass('green-border');
		$('#asstaffname').removeClass('green-border');

		var dataString = "baseclassid=" + baseclassid + "&staffid=" + staffid;
		$.ajax({
			type: "POST",
			url: "AddAssignClastoStaff",
			async: false,
			data: dataString,
			success: function(data) {
				$('.content-wrapper').html(data);
			}
		});
	}
}

function updateassignstaffdetails(value) {
	var depid = value;
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateassignstaffmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			//initializeStatusFieldBehavior();
			//initializeVillageFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function initializestockuserFieldBehavior(initialVillageId) {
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
			url: 'GetStockUsersList',
			method: 'GET',
			dataType: 'json',
			success: function(data) {

				$loadingIndicator.hide();

				$villageDropdown.empty().append($('<option>', {
					value: '',
					text: 'Select Any One'
				}));

				$.each(data, function(i, village) {
					$villageDropdown.append($('<option>', {
						value: village.userid,
						text: village.staffname
					}));
				});

				$villageDropdown.val($villageIdHidden.val());
				$villageDropdown.show().focus();
			},
			error: function(xhr, status, error) {
				$loadingIndicator.hide();
				alert("Failed to load list. Please try again later.");
				$villageDisplay.show();
			}
		});
	});

	// --- Blur Event ---
	$villageDropdown.off('blur').on('blur', function() {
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

function updatestaffassign(value) {
	var depid = value;
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestockuserassigningcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			$("#updatedeptmodalbodycontent").html(data);

			initializeStatusFieldBehavior();
			initializestockuserFieldBehavior();

			$('#updateacademicyear-modal').modal('show');
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function updatechangedassignstaff() {
	let setclaid = $("#hiddenid").val();
	let newstaffname = $("#nasstaffname").val();

	if (newstaffname === 'null' || newstaffname === '' || newstaffname === null || newstaffname === 0) {
		$('#nasstaffname').addClass('green-border');
		alert("Enter appropriate staff name");
	}


	else if (setclaid === 'null' || setclaid === '' || setclaid === null) {

		$('#nasstaffname').removeClass('green-border');

		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "setclaid=" + setclaid + "&newstaffname=" + newstaffname;
		$.ajax({
			type: "POST",
			url: "UpdateAssignClasstoStaff",
			async: false,
			data: dataString1,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
			}
		});
	}
}

function assignedclassdelete(id) {

	if (confirm("Are you sure, Do you want to delete?")) {
		var value = id;

		$.ajax({
			url: "DeleteAssignClasses",
			type: "post",
			data: "values=" + value,
			async: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$(".content-wrapper").html(data);
			}

		});
	}
	return false;
}

/*$(document).ready(function(){
	  $("#studentcategory").unbind("click").click(function(e){*/

$(document).ready(function() {
	$(document).off("click", "#studentcategory").on("click", "#studentcategory", function(e) {

		e.preventDefault();
		e.stopPropagation();
		$.ajax({
			url: "JSPFileHandler", type: "GET", async: false, data: { page: "studentcategory" }, beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result)
			},

			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading student category page:", status, error, xhr.responseText);
				alert("Error loading student category content.");
			}
		});
	});
});

function addstudentcategory() {
	let code = $('#stucatcode').val();
	let studentcategory = $('#stucatname').val();
	let description = $('#description').val();

	if (code === 'null' || code === '' || code === null || code === 0) {
		alert("Enter appropriate Student code details");
		$('#stucatcode').addClass('green-border');
		$("#stcatname").fadeIn("slow");
		return false;
	}

	else if (studentcategory === 'null' || studentcategory === '' || studentcategory === null || studentcategory === 0) {
		alert("Enter appropriate Student Category details");
		$('#stucatname').addClass('green-border');
		$('#stucatcode').removeClass('green-border');
		$("#stcatname").fadeIn("slow");
		return false;
	}
	else if (description === 'null' || description === '' || description === null) {
		alert("Enter appropriate description");
		$('#stucatname').removeClass('green-border');
		$('#stucatcode').removeClass('green-border');
		$('#description').addClass('green-border');
		$("#description").fadeIn("slow");
		return false;
	}
	else {
		$('#stucatname').removeClass('green-border');
		$('#stucatcode').removeClass('green-border');
		$('#description').removeClass('green-border');
		var dataString = "code=" + code + "&studentcategory=" + studentcategory + "&description=" + description;
		$.ajax({
			type: "POST",
			url: "AddStudentCategory",
			async: false,
			data: dataString,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});
	}
}

function openupdatestudentcategory(value) {

	var depid = value;

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestudentcategorymodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div
		},
		success: function(data) {

			$('#loader').hide();
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			initializeStatusFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {

			$('#loader').hide();
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function updatestudentcategory() {
	let stucatid = $("#hiddenid").val();
	let stucatcode = $('#ustucode').val();
	let studentcategory = $("#ustucatname").val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (stucatcode === 'null' || stucatcode === '' || stucatcode === null || stucatcode === 0) {
		$('#ustucode').addClass('green-border');
		alert("Enter appropriate Student Category Code");
	}

	else if (studentcategory === 'null' || studentcategory === '' || studentcategory === null || studentcategory === 0) {
		$('#ustucode').removeClass('green-border');
		$('#ustucatname').addClass('green-border');
		alert("Enter appropriate Staff Category");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#ustucode').removeClass('green-border');
		$('#ustucatname').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#ustucode').removeClass('green-border');
		$('#ustucatname').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (stucatid === 'null' || stucatid === '' || stucatid === null) {
		$('#ustucode').removeClass('green-border');
		$('#ustucatname').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {
		dataString1 = "stucatcode=" + stucatcode + "&stucatid=" + stucatid + "&studentcategory=" + studentcategory + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "UpdateStudentCategory",
			async: false,
			data: dataString1,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {

				$('#loader').hide();
				isFormValid1 = data;
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});
	}
}

function studentcategorydelete(id) {

	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var value = id;

		$.ajax({
			url: "DeleteStudentCategory",
			type: "post",
			data: "values=" + value,
			async: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}

		});
	}
	return false;
}

$(document).ready(function() {
	$("#studentbasicdetails").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentbasicdetails" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading student basic details page:", status, error, xhr.responseText);
				alert("Error loading student basic details page content.");
			}
		});
	});
});

function getstudentcode() {
	$(document).ready(function() {
		$('#gstucode, .gstucode').find('input').remove();
		$('#gstucode, .gstucode').find('label').remove();
		$('.gstucode').remove();
		let staffcatidg = $('#stucate').val();
		$.ajax({
			method: 'POST',
			url: "GetStudentsIncr",
			data: { stucatid: staffcatidg },
			dataType: 'json',
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(json) {
				$('#loader').hide();
				var info1 = json.data;
				//console.log(info1);
				$.each(info1, function(index, element) {
					$('#stucate').after('<div class="form-group p-0 gstucode"><label for="gstucode">Student Roll No' +
						'</label><input class="form-control p-0" type="text" id="gstucode" name="gstucode" ' +
						'style="color:red;font-weight: bold;font-size:25px;" value="' + element.studentcodevalue + '" readonly/></div>');
				});
			},
			async: false,
			global: false,
			error: function() {
				$('#loader').hide();
				$('#stucate').after('<input type="text" disabled="disabled" value="No Value"/>');
			}
		});
	});
}

function getstudentcodeinthevalue() {
	$(document).ready(function() {
		$('#gstucode').val('');
		let staffcatidg = $('#stucate').val();
		$.ajax({
			method: 'POST',
			url: "GetStudentsIncr",
			data: { stucatid: staffcatidg },
			dataType: 'json',
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(json) {
				$('#loader').hide();
				var info1 = json.data;
				//console.log(info1);
				$.each(info1, function(index, element) {
					$('#gstucode').val(element.studentcodevalue);
				});
			},
			async: false,
			global: false,
			error: function() {
				$('#loader').hide();
				$('#gstucode').val('No Value');
			}
		});
	});
}

function studentimageadd() {
	$(document).ready(function() {

		var fd = new FormData();
		let filesize = ($("#studentphotoattachmentfile")[0].files[0].size / 1024);
		if (filesize < 90) {
			fd.append('file', $('#studentphotoattachmentfile')[0].files[0]);
		}
		else {
			alert("Image File maximum size must be 90 kb");
			$("#studentphotoattachmentfile").val("");
			return false;
		}
	});
}

function addstudentdetails() {
	var fd = new FormData();
	fd.append('file', $('#studentphotoattachmentfile')[0].files[0]);

	let staffcate = $('#stucate').val();
	let staffcode = $('#gstucode').val();
	let staferrorvalue = 'ERROR';
	let doaofadmission = $('#doaofadmission').val();
	let staffname = $('#stuname').val();
	let edate = $('#edate').val();
	let claid = $('#baseclasslist option:selected').data('claid');
	let setclaid = $('#baseclasslist').val();
	let gender = $('#gender').val();
	let fathername = $('#fathername').val();
	let mothername = $('#mothername').val();
	let focc = $('#fathocc').val();
	let fedu = $('#fatheredu').val();
	let mocc = $('#momocc').val();
	let medu = $('#momedu').val();

	let religion = $('#religion').val();
	let community = $('#community').val();
	let caste = $('#caste').val();
	let blood = $('#blood').val();
	let bloodvalue = encodeURIComponent(blood);
	let empmob = $('#empmob').val();
	let empmoba = $('#empmoba').val();
	let commadd = $('#commadd').val();
	let permaadd = $('#permaadd').val();
	let village = $('#getvillage').val();
	let dateofjoin = $('#dateofjoin').val();
	let aatharno = $('#aatharno').val();
	//let pan=$('#pan').val();
	let status = "allotted";

	if ($('#studentphotoattachmentfile').get(0).files.length === 0) {
		alert("Attach concern student photo below 90 KB");
		$('#studentphotoattachmentfile').addClass('green-border');
		return false;
	}

	else if (claid === 'null' || claid === '' || claid === null || claid === 0) {
		alert("select appropriate class");
		$('#baseclasslist').addClass('green-border');
		return false;
	}

	else if (setclaid === 'null' || setclaid === '' || setclaid === null || setclaid === 0) {
		alert("select appropriate class");
		$('#baseclasslist').addClass('green-border');
		return false;
	}

	else if (doaofadmission === 'null' || doaofadmission === '' || doaofadmission === null || doaofadmission === 0) {
		alert("enter student admission date");
		$('#doaofadmission').addClass('green-border');
		return false;
	}

	else if (staffcate === 'null' || staffcate === '' || staffcate === null || staffcate === 0) {
		alert("Select appropriate Student Category");
		$('#staffcate').addClass('green-border');
		return false;
	}
	else if (staffcode === 'null' || staffcode === '' || staffcode === null || staffcode === 0 || staffcode.startsWith(staferrorvalue)) {
		alert("Refresh the page and try again");
		$('#staffcode').addClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (staffname === 'null' || staffname === '' || staffname === null || staffname === 0) {
		alert("Enter appropriate student name");
		$('#staffname').addClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (edate === 'null' || edate === '' || edate === null || edate === 0) {
		alert("Enter appropriate student date of birth");
		$('#edate').addClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		$('#doa').removeClass('green-border');
		return false;
	}
	else if (gender === 'null' || gender === '' || gender === null || gender === 0) {
		alert("Select appropriate gender");
		$('#gender').addClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (fathername === 'null' || fathername === '' || fathername === null || fathername === 0) {
		alert("Enter appropriate father name");
		$('#fathername').addClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (mothername === 'null' || mothername === '' || mothername === null || mothername === 0) {
		alert("Enter appropriate mother name");
		$('#mothername').addClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (focc === 'null' || focc === '' || focc === null || focc === 0) {
		alert("Enter father occupation details");
		$('#fathocc').addClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (fedu === 'null' || fedu === '' || fedu === null || fedu === 0) {
		alert("Enter appropriate spouce name");
		$('#fatheredu').addClass('green-border');
		$('#fathocc').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (mocc === 'null' || mocc === '' || mocc === null || mocc === 0) {
		alert("Enter father occupation details");
		$('#momocc').addClass('green-border');
		$('#fatheredu').removeClass('green-border');
		$('#fathocc').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (medu === 'null' || medu === '' || medu === null || medu === 0) {
		alert("Enter appropriate spouce name");
		$('#momedu').addClass('green-border');
		$('#momocc').removeClass('green-border');
		$('#fatheredu').removeClass('green-border');
		$('#fathocc').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (religion === 'null' || religion === '' || religion === null || religion === 0) {
		alert("Select appropriate religion");
		$('#religion').addClass('green-border');
		//$('#spousename').removeClass('green-border');
		//$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (community === 'null' || community === '' || community === null || community === 0) {
		alert("select appropriate community");
		$('#community').addClass('green-border');
		$('#religion').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		//$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (caste === 'null' || caste === '' || caste === null || caste === 0) {
		alert("Enter appropriate caste");
		$('#caste').addClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		// $('#spousename').removeClass('green-border');
		// $('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (blood === 'null' || blood === '' || blood === null || blood === 0) {
		alert("Select appropriate blood group");
		$('#blood').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');

		//$('#spousename').removeClass('green-border');
		//$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (empmob === 'null' || empmob === '' || empmob === null || empmob === 0) {
		alert("Enter appropriate mobile no");
		$('#empmob').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#blood').removeClass('green-border');
		// $('#spousename').removeClass('green-border');
		// $('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	else if (empmoba === 'null' || empmoba === '' || empmoba === null || empmoba === 0) {
		alert("Enter appropriate alternate mobile no");
		$('#empmoba').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		// $('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (commadd === 'null' || commadd === '' || commadd === null || commadd === 0) {
		alert("Enter appropriate staff communication address");
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#commadd').addClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		// $('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (permaadd === 'null' || permaadd === '' || permaadd === null || permaadd === 0) {
		alert("Enter appropriate permanent address");
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#permaadd').addClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		//$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	else if (village === 'null' || village === '' || village === null || village === 0) {
		alert("Enter appropriate area");
		$('#getvillage').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		//$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}
	/*else if(dateofjoin==='null' || dateofjoin===''||dateofjoin===null || dateofjoin===0)
		{
		alert("Enter appropriate staff dateof joining");
		$('#dateofjoin').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		$('#spousename').removeClass('green-border');
		$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		  return false;
		}*/

	else if (aatharno === 'null' || aatharno === '' || aatharno === null || aatharno === 0) {
		alert("Enter appropriate aathaar no");
		$('#aatharno').addClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		//$('#dateofjoin').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		// $('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		return false;
	}

	/* else if(pan==='null' || pan===''||pan===null || pan===0)
		 {
		 alert("Enter appropriate staff PAN no");
		 $('#pan').addClass('green-border');
		 $('#caste').removeClass('green-border');
		 $('#community').removeClass('green-border');
		 $('#religion').removeClass('green-border');
		 $('#aatharno').removeClass('green-border');
		 $('#dateofjoin').removeClass('green-border');
		 $('#getvillage').removeClass('green-border');
		 $('#permaadd').removeClass('green-border');
		 $('#commadd').removeClass('green-border');
		 $('#empmoba').removeClass('green-border');
		 $('#empmob').removeClass('green-border');
		 $('#blood').removeClass('green-border');
		 $('#spousename').removeClass('green-border');
		 $('#maritsta').removeClass('green-border');
		 $('#mothername').removeClass('green-border');
		 $('#fathername').removeClass('green-border');
		 $('#gender').removeClass('green-border');
		 $('#edate').removeClass('green-border');
		 $('#staffname').removeClass('green-border');
		 $('#staffcode').removeClass('green-border');
		 $('#staffcate').removeClass('green-border');
		   return false;
		 }*/


	else {
		//$('#pan').removeClass('green-border');
		$('#aatharno').removeClass('green-border');
		$('#caste').removeClass('green-border');
		$('#community').removeClass('green-border');
		$('#religion').removeClass('green-border');
		// $('#dateofjoin').removeClass('green-border');
		$('#getvillage').removeClass('green-border');
		$('#permaadd').removeClass('green-border');
		$('#commadd').removeClass('green-border');
		$('#empmoba').removeClass('green-border');
		$('#empmob').removeClass('green-border');
		$('#blood').removeClass('green-border');
		//$('#spousename').removeClass('green-border');
		//$('#maritsta').removeClass('green-border');
		$('#mothername').removeClass('green-border');
		$('#fathername').removeClass('green-border');
		$('#gender').removeClass('green-border');
		$('#edate').removeClass('green-border');
		$('#staffname').removeClass('green-border');
		$('#staffcode').removeClass('green-border');
		$('#staffcate').removeClass('green-border');
		$('#doaofadmission').removeClass('green-border');
		$('#baseclasslist').removeClass('green-border');

		$.ajax({
			url: 'AddStudentBasicDetails?staffcate=' + staffcate + "&staffcode=" + staffcode + "&staffname=" + staffname + "&edate=" + edate +
				"&gender=" + gender + "&fathername=" + fathername + "&mothername=" + mothername +
				"&religion=" + religion + "&community=" + community + "&caste=" + caste + "&blood=" + bloodvalue +
				"&empmob=" + empmob + "&empmoba=" + empmoba + "&commadd=" + commadd +
				"&permaadd=" + permaadd + "&village=" + village + "&doaofadmission=" + doaofadmission +
				"&aatharno=" + aatharno + "&status=" + status + "&focc=" + focc + "&fedu=" + fedu + "&mocc=" + mocc + "&medu=" + medu + "&claid=" + claid + "&setclaid=" + setclaid,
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

function openupdatestudentpersonal(value) {

	var depid = value;
	console.log("Clicked update village button. ID:", depid);
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestudentpersonaldetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			//initializeStatusFieldBehavior();
			initializeVillageFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

$(document).ready(function() {
	let uempid = $("#ustaffidval").val();

	$("#admitstudentpersonalupdateform").validate({
		ignore: [],
		rules: {

			uaddate: {
				required: true,
			},

			uempname: {
				required: true,
				maxlength: 49
			},
			udob: {
				required: true,

			},
			ugendervalue: {
				required: true,
			},

			ufathername: {
				required: true,
				maxlength: 49
			},

			umothername: {
				required: true,
			},
			ufathernameedu: {
				required: true,
				maxlength: 49
			},

			ufatherocc: {
				required: true,
				maxlength: 49
			},
			umothernameedu: {
				required: true,
				maxlength: 49
			},
			umotherocc: {
				required: true,
				maxlength: 49
			},
			ureligion: { required: true, },
			ucommunity: { required: true, },
			ucaste: { required: true, maxlength: 49 },

			ublood:
			{
				required: true,
			},
			umobno: {
				required: true,
				maxlength: 10,
				digits: true
			},

			ualmobno: {
				required: true,
				maxlength: 10,
				digits: true
			},
			ucommadd: {
				required: true,
				maxlength: 199
			},
			upermaadd:
			{
				required: true,
				maxlength: 199
			},
			villid:
			{
				required: true
			},


			uaathar: {
				required: true,
				digits: true,
				maxlength: 12
			}



		},
		messages: {

			uaddate: {
				required: "select appropriate admission date",
			},
			uempname: {
				required: "Enter appropriate Student Name followed by initial",
				maxlength: "You crossed Maximum length"
			},

			ugendervalue: {
				required: "Select appropriate gender",
			},

			ufathername: {
				required: "Enter appropriate Student's Father name",
				maxlength: "You crossed maximum length"
			},

			umothername: {
				required: "Enter appropriate Student's Mother name",
			},
			ufathernameedu: {
				required: "Enter appropriate Student's Father education",
				maxlength: "You crossed maximum length"
			},

			ufatherocc: {
				required: "Enter appropriate Student's Father occupation",
				maxlength: "You crossed maximum length"
			},
			umothernameedu: {
				required: "Enter appropriate Student's Mother education",
				maxlength: "You crossed maximum length"
			},
			umotherocc: {
				required: "Enter appropriate Student's Mother occupation",
				maxlength: "You crossed maximum length"
			},
			ureligion: { required: "Enter appropriate religion", },
			ucommunity: { required: "Enter appropriate community", },
			ucaste: {
				required: "Enter appropriate caste or subcaste",
				maxlength: "You crossed maximum length(49)",
			},


			ublood:
			{
				required: "Select appropriate Student's blood group",
			},
			umobno: {
				required: "Enter mobile no",
				maxlength: "You crossed maximum length",
				digits: "Enter numbers only"
			},

			ualmobno: {
				required: "Enter alternate mobile no",
				maxlength: "you crossed maximum length",
				digits: "Enter numbers only"
			},
			ucommadd: {
				required: "Enter appropriate Communication address",
				maxlength: "You crossed maximum length"
			},
			upermaadd:
			{
				required: "Enter appropriate permanent address",
				maxlength: "You crossed maximum length"
			},

			uaathar: {
				required: "enter appropriate aadhaar no",
				digits: "Number only allowed",
				maxlength: "You crossed maximum length"
			}


		},
		submitHandler: function(form) {
			values = $(form).serialize();
			$.ajax({
				url: "UpdateStudentBasicDetails?uempidvalue=" + uempid,
				type: "post",
				data: values,
				success: function(data) {
					$(".content-wrapper").html(data);

					$(window).scrollTop(0);
				}
			});
		}
	});
});

function removedstudentstatus(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;
		console.log("Clicked update village button. ID:", depid);
		$.ajax({
			url: "UpdateDeleteStudentStatus", // This targets your servlet
			type: "POST",
			data: {
				page: "studentbasicdetails", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}

$(document).ready(function() {
	$("#studentparentphoto").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentparentadmissionno" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading student basic details page:", status, error, xhr.responseText);
				alert("Error loading student basic details page content.");
			}
		});
	});
});

function studentparentimage() {
	let fileInput = $("#parentimageadd")[0];
	let file = fileInput.files[0];

	if (file) {
		let fileSize = file.size / 1024; // KB
		let fileType = file.type;

		if (fileSize > 900) {
			alert("Image File maximum size must be 900 KB");
			$("#parentimageadd").val("");
			$("#parentImagePreview").attr("src", "/samridhi/assets/img/noimage.png");
			return false;
		}

		if (!fileType.match("image.*")) {
			alert("Only image files are allowed!");
			$("#parentimageadd").val("");
			$("#parentImagePreview").attr("src", "/samridhi/assets/img/noimage.png");
			return false;
		}

		// Preview with FileReader
		let reader = new FileReader();
		reader.onload = function(e) {
			$("#parentImagePreview").attr("src", e.target.result);
		}
		reader.readAsDataURL(file);
	} else {
		$("#parentImagePreview").attr("src", "/samridhi/assets/img/noimage.png");
	}
}

// Remove button

function getsinglestudentdetails(idvalue) {
	$('#pcontactno').val('');
	$('#scontactno').val('');
	$('#areaname').val('');
	$('#photogetvalue').html('');
	let studid = String(idvalue).trim();
	console.log("1. Student ID received:", studid);

	if (!studid || studid === 'null' || studid === '0') {
		alert("Please select a appropriate Student.");
		return;
	}

	console.log("2. Input validation passed. Fetching students photo...");

	$.ajax({
		method: "GET",
		url: "IDBasedStudentDetails",
		data: { studid: studid },
		dataType: 'json',
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(json) {
			$('#loader').hide();
			console.log("3. AJAX Success. Response:", json);

			const info1 = json.data;
			if (!info1 || info1.length === 0) {
				$('#photogetvalue').html('<p>No photo available.</p>');
				return;
			}

			const student = info1[0]; // first object
			const sturollno = student.qsturollno;
			const photoFileName = student.qstuphoto;
			const pcontact = student.qstupcontactno;
			const scontactno = student.qstuscontactno;
			const villagename = student.qstuvillagename;

			console.log("4. Final image URL:", '/samridhi/StudentImageDelivery?file=' + photoFileName);

			// Append image directly
			$('#photogetvalue').html('<img src="/samridhi/StudentImageDelivery?rollno=' + sturollno + '&file=' + encodeURIComponent(photoFileName) + '" width="150" height="200" onerror="this.src=\'/samridhi/assets/img/noimage.png\'" />');
			$('#pcontactno').val(pcontact);
			$('#scontactno').val(scontactno);
			$('#areaname').val(villagename);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error retrieving photo info:", error);
			$('#photogetvalue').html('<p class="text-red-500">Error loading photo.</p>');
		}
	});

}

function addparentimagedetailsandadmisiondate() {
	var fd = new FormData();

	let fileInput = $('#parentimageadd')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}

	let selectedText = $('#stunamevalue').find("option:selected").text();
	let stuidvalue = $('#stunamevalue').val();
	//let admissiondate = $('#admissiondate').val();
	let partsfileget = encodeURIComponent(selectedText);

	// === Validations ===
	if (stuidvalue === 'null' || stuidvalue === '' || stuidvalue === null || stuidvalue === 0) {
		alert("Select appropriate Student");
		$('#stunamevalue').addClass('green-border');
		return false;
	}
	/* else if (admissiondate === 'null' || admissiondate === '' || admissiondate === null || admissiondate === 0) {
		 alert("Select appropriate student Admission date");
		 $('#admissiondate').addClass('green-border');
		 $('#stunamevalue').removeClass('green-border');
		 return false;
	 }*/
	else if (partsfileget === 'null' || partsfileget === '' || partsfileget === null || partsfileget === 0) {
		alert("Select appropriate student reset");
		$('#stunamevalue').addClass('green-border');
		return false;
	}

	// === If validations pass ===
	$('#stunamevalue, #parentimageadd').removeClass('green-border');

	$.ajax({
		url: "UpdateStudentParentPhoto?stuidvalue=" + stuidvalue + "&rollno=" + partsfileget,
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

$(document).ready(function() {
	$("#movestudentintoclass").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "movestudentintoclasses" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function setallotstudents() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	let acadid = selectedOption.getAttribute("data-acadid");

	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	} else if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Refresh and try again");
		$('#baseclassname').addClass('green-border');
		return false;
	}

	var selectedIds = [];
	$('.stucheckboxid:checked').each(function() {
		selectedIds.push($(this).val());
	});
	console.log(selectedIds);
	if (selectedIds.length === 0) {
		alert("Please select at least one student to allot class");
		$('.empbasic').addClass('green-border');
		$('#baseclassname').removeClass('green-border');
		return;
	}

	$.ajax({
		url: "AllotStudentintoClass",
		type: "post",
		async: true,
		data: {
			setclaid: baseclassname,
			acadid: acadid,
			"selectedIds": selectedIds
		},
		traditional: true, // important so arrays are sent as repeated params
		beforeSend: function() {
			$('#loader').show();
			$("button").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}


$(document).ready(function() {
	$("#setemisnoforstudent").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addemisnointoclassstudents" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openclassbasedstudents() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	var newSelectedName = select.options[select.selectedIndex].text;
	let acadid = selectedOption.getAttribute("data-acadid");
	let status = "current";
	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	}

	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "addemisnointoclassstudents",
			baseclassname: baseclassname,
			acadid: acadid,
			status: status,
			newSelectedName: newSelectedName
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}

//bulk emis no added
// Real-time validation (checked rows only)
window.validateEmisInputs = function() {
	let valid = true;
	let emisLengthRef = -1;

	document.querySelectorAll(".stucheckboxid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let input = row.querySelector("input[name='studentemisno']");

		input.classList.remove("red-border12", "green-border12");
		let val = input.value.trim();

		if (val === "") {
			valid = false;
		} else {
			if (emisLengthRef === -1) emisLengthRef = val.length;
			else if (val.length !== emisLengthRef) valid = false;
		}
	});

	// Apply red/green border
	document.querySelectorAll(".stucheckboxid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let input = row.querySelector("input[name='studentemisno']");
		let val = input.value.trim();

		if (val === "" || (emisLengthRef !== -1 && val.length !== emisLengthRef)) {
			input.classList.add("red-border12");
		} else {
			input.classList.add("green-border12");
		}
	});

	return valid;
};

// Attach real-time validation on typing
document.addEventListener("input", function(e) {
	if (e.target && e.target.name === "studentemisno") {
		let row = e.target.closest("tr");
		if (row && row.querySelector(".stucheckboxid:checked")) {
			validateEmisInputs();
		}
	}
});

// Submit handler
window.addemisno = function() {
	let mappedData = [];

	// Collect selected rows
	document.querySelectorAll(".stucheckboxid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let emisInput = row.querySelector("input[name='studentemisno']");
		let emisVal = emisInput ? emisInput.value.trim() : "";
		if (emisVal !== "") {
			mappedData.push({ studentId: cb.value, emisNo: emisVal });
		}
	});

	if (mappedData.length === 0) {
		alert("Please select at least one student with EMIS No.");
		return false;
	}

	if (!validateEmisInputs()) {
		alert("Please ensure all selected students have EMIS No filled and of the same length.");
		let firstInvalid = document.querySelector("input[name='studentemisno'].red-border12");
		if (firstInvalid) firstInvalid.focus();
		return false;
	}

	//  Build appropriate payload for servlet
	let payload = {};
	mappedData.forEach((item, idx) => {
		payload[`mapped[${idx}][studentId]`] = item.studentId;
		payload[`mapped[${idx}][emisNo]`] = item.emisNo;
	});

	console.log("Final payload:", payload); // Debug

	$.ajax({
		url: "AddStudentEMISNo",
		type: "post",
		data: payload,
		traditional: true, // ensures appropriate array serialization
		beforeSend: function() {
			$('#loader').show();
			$("button").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
};

$(document).ready(function() {
	$("#updatestudentemisno").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentemisnoupdation" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openclassbasedstudentsforemisno() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	var newSelectedName = select.options[select.selectedIndex].text;
	let acadid = selectedOption.getAttribute("data-acadid");
	let status = "current";
	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	}
	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "studentemisnoupdation",
			baseclassname: baseclassname,
			acadid: acadid,
			status: status,
			newSelectedName: newSelectedName
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}

window.updateemisnodetails = function() {
	let mappedData = [];

	// Collect selected rows
	document.querySelectorAll(".stucheckboxid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let emisInput = row.querySelector("input[name='studentemisno']");
		let emisVal = emisInput ? emisInput.value.trim() : "";
		if (emisVal !== "") {
			mappedData.push({ studentId: cb.value, emisNo: emisVal });
		}
	});

	if (mappedData.length === 0) {
		alert("Please select at least one student with EMIS No.");
		return false;
	}

	if (!validateEmisInputs()) {
		alert("Please ensure all selected students have EMIS No filled and of the same length.");
		let firstInvalid = document.querySelector("input[name='studentemisno'].red-border12");
		if (firstInvalid) firstInvalid.focus();
		return false;
	}

	//  Build appropriate payload for servlet
	let payload = {};
	mappedData.forEach((item, idx) => {
		payload[`mapped[${idx}][studentId]`] = item.studentId;
		payload[`mapped[${idx}][emisNo]`] = item.emisNo;
	});

	console.log("Final payload:", payload); // Debug

	$.ajax({
		url: "UpdateStudentEMISNo",
		type: "post",
		data: payload,
		traditional: true, // ensures appropriate array serialization
		beforeSend: function() {
			$('#loader').show();
			$("button").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
};

function removeemisno(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;
		console.log("Clicked update village button. ID:", depid);
		$.ajax({
			url: "UpdateEmisNoDeleteStudent", // This targets your servlet
			type: "POST",
			data: {
				page: "studentemisnoupdation", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}


$(document).ready(function() {
	$("#studentphotoupdation").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentphotoupdationoradding" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading student basic details page:", status, error, xhr.responseText);
				alert("Error loading student basic details page content.");
			}
		});
	});
});

function addorupdatestudentphoto() {
	var fd = new FormData();

	let fileInput = $('#parentimageadd')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}

	let selectedText = $('#stunamevalue').find("option:selected").text();
	let stuidvalue = $('#stunamevalue').val();

	let partsfileget = encodeURIComponent(selectedText);

	// === Validations ===
	if (stuidvalue === 'null' || stuidvalue === '' || stuidvalue === null || stuidvalue === 0) {
		alert("Select appropriate Student");
		$('#stunamevalue').addClass('green-border');
		return false;
	}

	else if (partsfileget === 'null' || partsfileget === '' || partsfileget === null || partsfileget === 0) {
		alert("Select appropriate student reset");
		$('#stunamevalue').addClass('green-border');
		return false;
	}
	else if ($('#parentimageadd').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#parentimageadd').addClass('green-border');

		return false;
	}
	// === If validations pass ===
	$('#admissiondate, #stunamevalue, #parentimageadd').removeClass('green-border');

	$.ajax({
		url: "UpdateStudentPhoto?stuidvalue=" + stuidvalue + "&rollno=" + partsfileget,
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

$(document).ready(function() {
	$("#classwiseexcelreport").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "classwisestudentreport" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openclassbasedstudentsexcel() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	var newSelectedName = select.options[select.selectedIndex].text;
	let acadid = selectedOption.getAttribute("data-acadid");
	let status = "current";
	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	}

	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "classwisestudentreport",
			baseclassname: baseclassname,
			acadid: acadid,
			status: status,
			newSelectedName: newSelectedName
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}


$(document).ready(function() {
	$("#addstaffattendance").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addstaffattendance" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});


function setdateandtimeforstaffattendance() {
	$('#hiddendate').val("");
	$('#hiddensession').val("");
	let attendancesession = $('#statsession').val();
	let datevalue = $('#statdate').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Enter appropriate date");
		$('#statdate').addClass('green-border');
		return false;
	}
	else if (attendancesession === 'null' || attendancesession === '' || attendancesession === null || attendancesession === 0) {
		alert("Select appropriate session morning or afternoon");
		$('#statdate').removeClass('green-border');
		$('#statsession').addClass('green-border');
		return false;
	}

	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "addstaffattendance",
			attendancesession: attendancesession,
			datevalue: datevalue
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}

$(document).ready(function() {
	// Real-time row coloring based on dropdown selection
	$('#tbodyid').on('change', 'select.stafat', function() {
		let row = $(this).closest('tr');
		let value = $(this).val().toLowerCase();
		if (value === 'absent') {
			row.css('background-color', '#f8d7da'); // red
		} else if (value === 'ot') {
			row.css('background-color', '#d4edda'); // green
		} else { // present
			row.css('background-color', ''); // default
		}
	});
});

function openaddstaffattendance() {
	$('#hiddendate').val();
	$('#hiddensession').val();

	let datevalue = $('#statdate').val();
	var statsession = $('#statsession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}
	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "addstaffattendance",

				datevalue: datevalue,
				attendancesession: statsession,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}


window.addstaffattendancedetails = function() {

	let datevalue = $('#hiddendate').val();
	let statsession = $('#hiddensession').val();

	let mappedData = [];

	// Collect selected staff checkboxes
	$(".stucheckboxid:checked").each(function() {
		let row = $(this).closest("tr");

		// Get staffId from checkbox
		let staffId = $(this).val();

		// Get attendance value from dropdown in the same row
		let attendanceVal = row.find(".stafat").val();

		if (attendanceVal !== "") {
			mappedData.push({
				staffId: staffId,
				attendance: attendanceVal
			});
		}
	});

	if (mappedData.length === 0) {
		alert("Please select at least one staff and choose attendance.");
		return false;
	}

	// Build payload in servlet-friendly format
	let payload = {
		hiddendate: datevalue,
		hiddensession: statsession
	};

	$.each(mappedData, function(idx, item) {
		payload[`mapped[${idx}][staffId]`] = item.staffId;
		payload[`mapped[${idx}][attendance]`] = item.attendance;
	});

	console.log("Final payload:", payload); // 

	$.ajax({
		url: "AddStaffAttendance",   // matches your @WebServlet
		type: "post",
		data: payload,
		traditional: true,
		beforeSend: function() {
			$('#loader').show();
			$("#saveAttendanceBtn").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("#saveAttendanceBtn").prop("disabled", false);

			// Replace content with servlet response
			$(".content-wrapper").html(data);

			// Scroll to top after reload
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("#saveAttendanceBtn").prop("disabled", false);
			console.error("AJAX Error:", xhr.responseText || error);
			alert("Error: " + (xhr.responseText || error));
		}
	});
};

$(document).ready(function() {
	$("#updatestaffattendance").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "updatestaffattendance" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

//edit staff attendance
function updatestaffattendancepage() {
	$('#hiddendate').val();
	$('#hiddensession').val();

	let datevalue = $('#statdate').val();
	var statsession = $('#statsession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}
	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "updatestaffattendance",

				datevalue: datevalue,
				attendancesession: statsession,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}


//UpdateEmisNoDeleteStudent
/*function updatesinglestaffattendance(button){
	if (confirm("Are you sure?, Do you want to update this attendance?")) {
		let staffattid = $(button).data("id");   // get data-id
		let $row = $(button).closest("tr");      // row
		let selectedValue = $row.find(".stafat").val();
	
		console.log("Staff Attendance ID:", staffattid);
		console.log("Selected Attendance:", selectedValue);
		alert(staffattid);
	$.ajax({
		url: "UpdateStaffAttendance", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestaffattendance", // This tells the servlet which content you need
			staffattid: staffattid,        // This passes the ID of the academic year to update
			attendancevalue:selectedValue
		},
		success: function(data){
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$(".content-wrapper").html(data);
		   },
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
	}
}*/
function updatesinglestaffattendance(button) {
	if (!confirm("Are you sure? Do you want to update this attendance?")) return;

	let staffattid = $(button).data("id");       // get data-id
	let $row = $(button).closest("tr");         // current staff row
	let selectedValue = $row.find(".stafat").val(); // selected dropdown value

	if (!selectedValue) {
		alert("Please select attendance.");
		return;
	}

	$.ajax({
		url: "UpdateStaffAttendance",
		type: "POST",
		dataType: "json", // expect JSON from servlet
		data: {
			staffattid: staffattid,
			attendancevalue: selectedValue
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				// Show success message
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();

				// Update PREVIOUS column
				$row.find("td:eq(4)").text(selectedValue);

				// Briefly highlight the row
				$row.addClass("highlight-update");
				setTimeout(function() {
					$row.removeClass("highlight-update");
				}, 1500); // 1.5 seconds

				// Optional: add/update history row
				let historyList = response.data.history || [];
				if (historyList.length > 0) {
					let historyHtml = "<ul>";
					historyList.forEach(function(h) {
						historyHtml += "<li>" + h.atdatetime + ": " + h.oldstatus + " → " + h.newstatus + "</li>";
					});
					historyHtml += "</ul>";

					let $historyRow = $row.next(".history-row");
					if ($historyRow.length === 0) {
						$historyRow = $('<tr class="history-row"><td colspan="7">' + historyHtml + '</td></tr>');
						$row.after($historyRow);
					} else {
						$historyRow.find("td").html(historyHtml);
					}
				}

			} else {
				// Show error message
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while updating attendance!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
		}
	});
}


$(document).ready(function() {
	$("#staffattendancereason").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addstaffattendancereason" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading student basic details page:", status, error, xhr.responseText);
				alert("Error loading student basic details page content.");
			}
		});
	});
});


function getdatebasedstaffattendance(idvalue) {

	$('#photogetvalue').html('<img src="" alt="image">');
	$('#hiddenstaffattid').val("");
	let sessionValue = String(idvalue).trim();
	let dateValue = $('#udatevalue').val();
	let attendanceValue = "absent";
	if (!sessionValue || sessionValue === 'null' || sessionValue === '0') {
		alert("Please select a appropriate session");
		$("#session").addClass("green-border");
		return false;
	}
	else if (!dateValue || dateValue === 'null' || dateValue === '0') {
		alert("Please select a appropriate date");
		$("#session").removeClass("green-border");
		$("#udatevalue").addClass("green-border");
		return false;
	}
	else {
		$("#session").removeClass("green-border");
		$("#udatevalue").removeClass("green-border");
		$.ajax({
			method: "GET",
			url: "DateSessionBasedStaffAttendanceDetails",
			data: {
				sessionValue: sessionValue,
				dateValue: dateValue,
				attendanceValue: attendanceValue
			},
			dataType: 'json',
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(json) {
				$('#loader').hide();
				console.log("3. AJAX Success. Response:", json);

				const info1 = json.data;
				if (!info1 || info1.length === 0) {
					$('#staffvalues').html('<p><h3 style="color:red">No details available or No attendance</h3></p>');
					return;
				}
				// Build dropdown
				let dropdownHtml = '<label for="atstaffname">Staff Name  <span style="color:red">(Absentee only)</span></label>&nbsp;';
				dropdownHtml += '<select class="form-control" id="atstaffname" name="atstaffname">';
				dropdownHtml += '<option value="">Select Any One</option>';

				info1.forEach(staff => {
					dropdownHtml += `<option value="${staff.atbasedstaffid}">${staff.atbasedstaffcode} --> ${staff.atbasedstaffname}</option>`;
				});

				dropdownHtml += '</select>';

				// Add dropdown and image container
				$('#staffvalues').html(dropdownHtml);

				/*// Show first staff photo by default
				 const firstStaff = info1[0];
				 if (firstStaff.atbasedstaffphoto) {
					 $('#photogetvalue').html(
						 `<img src="/samridhi/ImageDelivery?file=${encodeURIComponent(firstStaff.atbasedstaffphoto)}" width="150" height="200" onerror="this.src='/samridhi/assets/img/noimage.png'" />`
					 );
				 }
				 */

				// Update image when dropdown changes
				$('#atstaffname').on('change', function() {
					const selectedId = $(this).val();
					const selectedStaff = info1.find(staff => staff.atbasedstaffid == selectedId);

					if (selectedStaff && selectedStaff.atbasedstaffphoto) {
						$('#photogetvalue').html(
							`<img src="/samridhi/ImageDelivery?file=${encodeURIComponent(selectedStaff.atbasedstaffphoto)}" width="150" height="200" onerror="this.src='/samridhi/assets/img/noimage.png'" />`

						);
						$('#hiddenstaffattid').val(selectedStaff.atbasedstaffattid);
					} else {
						$('#photogetvalue').html('<img src="/samridhi/assets/img/noimage.png" width="150" height="200" />');
						$('#hiddenstaffattid').val("");
					}
				});
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error retrieving photo info:", error);
				$('#photogetvalue').html('<p class="text-red-500">Error loading photo.</p>');
				$('#hiddenstaffattid').val("");
			}
		});

	}
}

function addstaffabsentreason() {
	if (!confirm("Are you sure? Do you want to submit absent reason?")) return;

	let staffid = $('#atstaffname').val();
	let staffattid = $('#hiddenstaffattid').val();
	let atstafftype = $('#atstafftype').val();
	let permission = $('#permission').val();
	let reason = $('#reason').val();

	// === Validation ===
	if (staffid === 'null' || staffid === '' || staffid === null || staffid === '0') {
		alert("Select appropriate Staff Name");
		$('#atstaffname').addClass('green-border');
		return false;
	} else if (staffattid === 'null' || staffattid === '' || staffattid === null || staffattid === '0') {
		alert("Staff Attendance Id is missing");
		$('#hiddenstaffattid').addClass('green-border');
		$('#atstaffname').removeClass('green-border');
		return false;
	} else if (atstafftype === 'null' || atstafftype === '' || atstafftype === null || atstafftype === '0') {
		alert("Select appropriate Attendance Type");
		$('#atstafftype').addClass('green-border');
		$('#hiddenstaffattid').removeClass('green-border');
		return false;
	} else if (permission === 'null' || permission === '' || permission === null || permission === '0') {
		alert("Select appropriate Permission");
		$('#permission').addClass('green-border');
		$('#atstafftype').removeClass('green-border');
		return false;
	} else if (reason === 'null' || reason === '' || reason === null || reason === '0') {
		alert("Enter appropriate Reason");
		$('#reason').addClass('green-border');
		$('#permission').removeClass('green-border');
		return false;
	}

	// === If validations pass ===
	$('#atstaffname, #hiddenstaffattid, #atstafftype, #permission, #reason').removeClass('green-border');

	$.ajax({
		url: "InsertStaffAbsentReason",
		type: "POST",
		dataType: "json", // expect JSON from servlet
		data: {
			staffid: staffid,
			staffattid: staffattid,
			atstafftype: atstafftype,
			permission: permission,
			reason: reason
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();

				// Clear form fields
				$('#atstaffname').val("");        // reset select to "Select Any One"
				$('#hiddenstaffattid').val("");    // clear hidden id
				$('#atstafftype').val("");             // reset select
				$('#permission').val("");         // reset select
				$('#reason').val("");
			} else {
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while inserting absent reason!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#updatestaffabsentregister").on("click", "#updatestaffabsentregister", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "updatestaffattendanceregister" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function updatestattregisdateses() {
	$('#hiddendate').val();
	$('#hiddensession').val();

	let datevalue = $('#statdate').val();
	var statsession = $('#statsession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}
	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "updatestaffattendanceregister",

				datevalue: datevalue,
				attendancesession: statsession,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

function shmodviupstafattreason(btn) {

	let staffAttId = $(btn).data("id");
	let datevalue = $('#hiddendate').val();
	let statsession = $('#hiddensession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}

	else if (staffAttId === 'null' || staffAttId === '' || staffAttId === null || staffAttId === 0) {
		alert("Refresh the page and try again");
		$('#statsession').addClass('green-border');
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}

	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$("#editAttModal").modal("show");

		$.ajax({
			url: "ViewStaffattidBasedStaffAttendanceDetails",
			type: "GET",
			data: { staffAttId: staffAttId },
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(response) {
				$('#loader').hide();
				if (response.data && response.data.length > 0) {
					let data = response.data[0];
					// Populate readonly fields
					$("#attdate").val(data.viewattedetastaffatdate); // date
					$("#attsession").val(data.viewattedetastaffatsession); // session

					// Populate selects with old values
					if ($("#attType option[value='" + data.viewattedetastaffattype + "']").length) {
						$("#attType").val(data.viewattedetastaffattype);
					} else {
						$("#attType").val(""); // default blank if no match
					}
					$("#attType").data("old", data.viewattedetastaffattype);

					if ($("#attPermission option[value='" + data.viewattedetastaffpermission + "']").length) {
						$("#attPermission").val(data.viewattedetastaffpermission);
					} else {
						$("#attPermission").val("");
					}
					$("#attPermission").data("old", data.viewattedetastaffpermission);

					// Populate reason textarea
					$("#attReason").val(data.viewattedetastaffreason).data("old", data.viewattedetastaffreason);

					// Hidden IDs
					$("#staffAttId").val(data.viewattedetastaffattid);
					$("#staffId").val(data.viewattedetastaffid);

					// Staff photo and info
					let photoUrl = data.viewattedetastaffphoto
						? contextPath + "/ImageDelivery?file=" + data.viewattedetastaffphoto
						: contextPath + "/ImageDelivery?file=default-user.png";

					$("#staffPhoto").attr("src", photoUrl);
					$("#staffNameDisplay").text(data.viewattedetastaffname);
					$("#staffCodeDisplay").text(data.viewattedetastaffcode);

					// Show modal
					$("#editAttModal").modal("show");
				} else {
					$("#attDetails").html("No data found for this attendance record.");
				}
			},
			error: function() {
				$('#loader').hide();
				$("#attDetails").html("<p class='text-danger'>Failed to load details.</p>");
			}
		});
	}
}

// Revert mechanism for editable fields
$("#attType, #attPermission, #attReason").on("focus", function() {
	$(this).data("prev", $(this).val());
}).on("blur", function() {
	if (!$(this).val()) { // revert if blank
		$(this).val($(this).data("prev"));
	}
}).on("keydown", function(e) {
	if (e.key === "Escape") { // ESC key
		$(this).val($(this).data("prev"));
		$(this).blur();
	}
});

// Function to get changed values for history
function getEditedValues() {
	let edited = {};

	["attType", "attPermission", "attReason"].forEach(id => {
		let oldVal = $("#" + id).data("old");
		let newVal = $("#" + id).val();
		if (oldVal !== newVal) {
			edited[id] = { old: oldVal, new: newVal };
		}
	});

	return edited; // send this object to servlet for history tracking
}

//get update to db
function saveEditedAttendance() {
	if (!confirm("Are you sure? Do you want to save the changes?")) return;

	let staffid = $('#staffId').val();
	let staffattid = $('#staffAttId').val();
	let attendancetype = $('#attType').val();
	let permission = $('#attPermission').val();
	let reason = $('#attReason').val();

	// === Validation ===
	if (!staffid || staffid === '0') {
		alert("Staff ID is missing.");
		$('#staffId').addClass('green-border');
		return false;
	} else if (!staffattid || staffattid === '0') {
		alert("Staff Attendance ID is missing.");
		$('#staffAttId').addClass('green-border');
		$('#staffId').removeClass('green-border');
		return false;
	} else if (!attendancetype) {
		alert("Select appropriate Attendance Type.");
		$('#attType').addClass('green-border');
		$('#staffAttId').removeClass('green-border');
		return false;
	} else if (!permission) {
		alert("Select appropriate Permission.");
		$('#attPermission').addClass('green-border');
		$('#attType').removeClass('green-border');
		return false;
	} else if (!reason) {
		alert("Enter appropriate Reason.");
		$('#attReason').addClass('green-border');
		$('#attPermission').removeClass('green-border');
		return false;
	}

	// Remove validation borders if all pass
	$('#staffId, #staffAttId, #attType, #attPermission, #attReason').removeClass('green-border');

	// === AJAX Call ===
	$.ajax({
		url: "UpdateStaffAttendanceAbsenteeReason",
		type: "POST",
		dataType: "json",
		data: {
			staffId: staffid,
			staffAttId: staffattid,
			attendancetype: attendancetype,
			permission: permission,
			reason: reason
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();

				// Close modal
				$('#editAttModal').modal('hide');

				// === Update the specific table row ===
				let $row = $('#dataTable').find(`button[data-id='${staffattid}']`).closest('tr');
				if ($row.length > 0) {
					$row.find('td:eq(4)').text(permission); // Update permission
					$row.find('td:eq(5)').text(reason);     // Update reason

					// Highlight updated row
					$row.addClass('highlight-update');
					setTimeout(() => $row.removeClass('highlight-update'), 1500);

					// === Display history below this row ===
					let historyList = response.data.history || [];
					if (historyList.length > 0) {
						let historyHtml = "<ul>";
						historyList.forEach(function(h) {
							historyHtml += `<li>${h.atdatetime}: Type ${h.oldAttendanceType} → ${h.newAttendanceType}, Permission ${h.oldPermission} → ${h.newPermission}, Reason "${h.oldReason}" → "${h.newReason}"</li>`;
						});
						historyHtml += "</ul>";
						console.log(response);
						let $historyRow = $row.next(".history-row");
						if ($historyRow.length === 0) {
							// Create new history row
							$historyRow = $(`<tr class="history-row"><td colspan="7">${historyHtml}</td></tr>`);
							$row.after($historyRow);
						} else {
							// Update existing history row
							$historyRow.find("td").html(historyHtml);
						}
					}
				}

			} else {
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while updating attendance!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
		}
	});
}



$(document).ready(function() {
	$(document).off("click", "#reportstaffattendance").on("click", "#reportstaffattendance", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "staffattendancereportmonthwise" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function staffattendancereportmonthwise() {
	$('#hiddendate').val();
	$('#hiddensession').val();

	let datevalue = $('#statdate').val();
	var datevalue2 = $('#endatdate').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (datevalue2 === 'null' || datevalue2 === '' || datevalue2 === null || datevalue2 === 0) {
		alert("Select appropriate date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#endatdate').offset().top
		}, 800);
		return false;
	}
	else {
		$('#endatdate').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "staffattendancereportmonthwise",

				datevalue1: datevalue,
				datevalue2: datevalue2,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

$(document).ready(function() {
	$("#addstudentattendance").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addstudentattendance" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openaddstudentattendance() {
	$('#hiddendate').val();
	$('#hiddensession').val();
	$('#baseclasslistvalue').val();
	$('#getsetclaid').val();
	$('#getclaid').val();
	$('#hbaseclassname').val();

	let datevalue = $('#statdate').val();
	let statsession = $('#statsession').val();
	let baseclassvaluename = $("#baseclasslist>option:selected").text();
	let baseclassvalue = $('#baseclasslist').val();
	let baseclassdataid = $("#baseclasslist > option:selected").attr('data-id');

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate session");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}
	else if (baseclassvalue === 'null' || baseclassvalue === '' || baseclassvalue === null || baseclassvalue === 0) {
		alert("Select appropriate class ");
		$('#baseclasslist').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('#statsession').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#baseclasslist').offset().top
		}, 800);
		return false;
	}

	else {
		$('#baseclasslist').removeClass('green-border');
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "addstudentattendance",

				datevalue: datevalue,
				attendancesession: statsession,
				getbaseclassvalue: baseclassvaluename,
				getsetclaid: baseclassvalue,
				getclaid: baseclassdataid,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

window.addstudentattendancedetails = function() {

	let datevalue = $('#hiddendate').val();
	let statsession = $('#hiddensession').val();
	let setclaid = $('#getsetclaid').val();
	let claid = $('#getclaid').val();
	let baseclassname = $('#hbaseclassname').val();
	let mappedData = [];

	// Collect selected student checkboxes
	$(".stucheckboxid:checked").each(function() {
		let row = $(this).closest("tr");

		// Get staffId from checkbox
		let studId = $(this).val();

		// Get attendance value from dropdown in the same row
		let attendanceVal = row.find(".stafat").val();

		if (attendanceVal !== "") {
			mappedData.push({
				studId: studId,
				attendance: attendanceVal
			});
		}
	});

	if (mappedData.length === 0) {
		alert("! Please select at least one student and choose attendance.");
		return false;
	}

	// Build payload in servlet-friendly format
	let payload = {
		hiddendate: datevalue,
		hiddensession: statsession,
		setclaid: setclaid,
		claid: claid,
		baseclassname: baseclassname
	};

	$.each(mappedData, function(idx, item) {
		payload[`mapped[${idx}][studId]`] = item.studId;
		payload[`mapped[${idx}][attendance]`] = item.attendance;
	});

	console.log("Final payload:", payload); // 

	$.ajax({
		url: "AddStudentAttendance",   // matches your @WebServlet
		type: "post",
		data: payload,
		traditional: true,
		beforeSend: function() {
			$('#loader').show();
			$("#saveAttendanceBtn").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("#saveAttendanceBtn").prop("disabled", false);

			// Replace content with servlet response
			$(".content-wrapper").html(data);

			// Scroll to top after reload
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("#saveAttendanceBtn").prop("disabled", false);
			console.error("AJAX Error:", xhr.responseText || error);
			alert("Error: " + (xhr.responseText || error));
		}
	});
};

$(document).ready(function() {
	$("#updatestudentattendance").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "updatestudentattendance" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

//edit student attendance
function updatestudentattendancepage() {
	$('#hiddendate').val();
	$('#hiddensession').val();
	$('#baseclasslistvalue').val();
	$('#getsetclaid').val();
	$('#hbaseclassname').val();

	let baseclassvaluename = $("#baseclasslist>option:selected").text();
	let baseclassvalue = $('#baseclasslist').val();
	let baseclassdataid = $("#baseclasslist > option:selected").attr('data-id');

	let datevalue = $('#statdate').val();
	var statsession = $('#statsession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}
	else if (baseclassvalue === 'null' || baseclassvalue === '' || baseclassvalue === null || baseclassvalue === 0) {
		alert("Select appropriate class ");
		$('#baseclasslist').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('#statsession').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#baseclasslist').offset().top
		}, 800);
		return false;
	}
	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$('#baseclasslist').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "updatestudentattendance",

				datevalue: datevalue,
				attendancesession: statsession,
				getbaseclassvalue: baseclassvaluename,
				getsetclaid: baseclassvalue,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

function updatesinglestudentattendance(button) {
	if (!confirm("Are you sure? Do you want to update this attendance?")) return;

	let stuattid = $(button).data("id");       // get data-id
	let $row = $(button).closest("tr");         // current student row
	let selectedValue = $row.find(".stafat").val(); // selected dropdown value

	if (!selectedValue) {
		alert("Please select attendance.");
		return;
	}

	$.ajax({
		url: "UpdateStudentAttendance",
		type: "POST",
		dataType: "json", // expect JSON from servlet
		data: {
			stuattid: stuattid,
			attendancevalue: selectedValue
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				// Show success message
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);

				// Update PREVIOUS column
				$row.find("td:eq(4)").text(selectedValue);

				// Briefly highlight the row
				$row.addClass("highlight-update");
				setTimeout(function() {
					$row.removeClass("highlight-update");
				}, 1500); // 1.5 seconds

				// Optional: add/update history row
				let historyList = response.data.history || [];
				if (historyList.length > 0) {
					let historyHtml = "<ul>";
					historyList.forEach(function(h) {
						historyHtml += "<li>" + h.atdatetime + ": " + h.oldstatus + " → " + h.newstatus + "</li>";
					});
					historyHtml += "</ul>";

					let $historyRow = $row.next(".history-row");
					if ($historyRow.length === 0) {
						$historyRow = $('<tr class="history-row"><td colspan="7">' + historyHtml + '</td></tr>');
						$row.after($historyRow);
					} else {
						$historyRow.find("td").html(historyHtml);
					}
				}

			} else {
				// Show error message
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while updating attendance!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
			$('html, body').animate({
				scrollTop: $('.alert-danger').offset().top
			}, 800);
		}
	});
}

$(document).ready(function() {
	$("#studentattendancereason").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addstudentattendancereason" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});

function getdatebasedstudentattendance(idvalue) {

	$('#photogetvalue').html('<img src="" alt="image">');
	$('#hiddenstuattid').val("");
	//let sessionValue = String(idvalue).trim();
	let sessionValue = $('#session').val();
	let dateValue = $('#udatevalue').val();
	let attendanceValue = "absent";
	let valueofsetclaid = $('#baseclasslist').val();
	if (!sessionValue || sessionValue === 'null' || sessionValue === '0') {
		alert("Please select a appropriate session");
		$("#session").addClass("green-border");
		return false;
	}
	else if (!dateValue || dateValue === 'null' || dateValue === '0') {
		alert("Please select a appropriate date");
		$("#session").removeClass("green-border");
		$("#udatevalue").addClass("green-border");
		return false;
	}

	else {
		$("#session").removeClass("green-border");
		$("#udatevalue").removeClass("green-border");

		$.ajax({
			method: "GET",
			url: "DateSessionBasedStudentAttendanceDetails",
			data: {
				sessionValue: sessionValue,
				dateValue: dateValue,
				attendanceValue: attendanceValue,
				getsetclaid: valueofsetclaid
			},
			dataType: 'json',
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(json) {
				$('#loader').hide();
				console.log("3. AJAX Success. Response:", json);

				const info1 = json.data;
				if (!info1 || info1.length === 0) {
					$('#studentvalues').html('<p><h3 style="color:red">No details available or No attendance</h3></p>');
					return;
				}
				// Build dropdown
				let dropdownHtml = '<label for="atstuname">Student Name  <span style="color:red">(Absentee only)</span></label>&nbsp;';
				dropdownHtml += '<select class="form-control" id="atstuname" name="atstuname">';
				dropdownHtml += '<option value="">Select Any One</option>';

				info1.forEach(student => {
					dropdownHtml += `<option value="${student.atbasedstuid}">${student.atbasedsturollno} --> ${student.atbasedstuname}</option>`;
				});

				dropdownHtml += '</select>';

				// Add dropdown and image container
				$('#studentvalues').html(dropdownHtml);

				/*// Show first staff photo by default
				 const firstStaff = info1[0];
				 if (firstStaff.atbasedstaffphoto) {
					 $('#photogetvalue').html(
						 `<img src="/samridhi/ImageDelivery?file=${encodeURIComponent(firstStaff.atbasedstaffphoto)}" width="150" height="200" onerror="this.src='/samridhi/assets/img/noimage.png'" />`
					 );
				 }
				 */

				// Update image when dropdown changes
				$('#atstuname').on('change', function() {
					const selectedId = $(this).val();
					const selectedStudent = info1.find(student => student.atbasedstuid == selectedId);
					if (selectedStudent) {
						// Always set attendance ID, regardless of photo availability
						$('#hiddenstuattid').val(selectedStudent.atbasedstuattid);

						// Show image if available, else show placeholder
						if (selectedStudent.atbasedstuphoto) {
							$('#photogetvalue').html(
								`<img src="/samridhi/StudentImageDelivery?rollno=${encodeURIComponent(selectedStudent.atbasedsturollno)}&file=${encodeURIComponent(selectedStudent.atbasedstuphoto)}" width="150" height="200" onerror="this.src='/samridhi/assets/img/noimage.png'" />`
							);
						} else {
							$('#photogetvalue').html('<img src="/samridhi/assets/img/noimage.png" width="150" height="200" />');
						}
					} else {
						// No student selected or invalid
						$('#photogetvalue').html('<img src="/samridhi/assets/img/noimage.png" width="150" height="200" />');
						$('#hiddenstuattid').val("");
					}
				});

			},

			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error retrieving photo info:", error);
				$('#photogetvalue').html('<p class="text-red-500">Error loading photo.</p>');
				$('#hiddenstuattid').val("");
			}
		});

	}
}

function addstudentabsentreason() {
	if (!confirm("Are you sure? Do you want to submit absent reason?")) return;

	let studid = $('#atstuname').val();
	let stuattid = $('#hiddenstuattid').val();
	let atstafftype = $('#atstafftype').val();
	let permission = $('#permission').val();
	let reason = $('#reason').val();

	// === Validation ===
	if (studid === 'null' || studid === '' || studid === null || studid === '0') {
		alert("Select appropriate Student Name");
		$('#atstuname').addClass('green-border');
		return false;
	} else if (stuattid === 'null' || stuattid === '' || stuattid === null || stuattid === '0') {
		alert("student Attendance Id is missing");
		$('#hiddenstuattid').addClass('green-border');
		$('#atstuname').removeClass('green-border');
		return false;
	} else if (atstafftype === 'null' || atstafftype === '' || atstafftype === null || atstafftype === '0') {
		alert("Select appropriate Attendance Type");
		$('#atstafftype').addClass('green-border');
		$('#hiddenstuattid').removeClass('green-border');
		$('#atstuname').removeClass('green-border');
		return false;
	} else if (permission === 'null' || permission === '' || permission === null || permission === '0') {
		alert("Select appropriate Permission");
		$('#permission').addClass('green-border');
		$('#atstafftype').removeClass('green-border');
		$('#atstuname').removeClass('green-border');
		return false;
	} else if (reason === 'null' || reason === '' || reason === null || reason === '0') {
		alert("Enter appropriate Reason");
		$('#reason').addClass('green-border');
		$('#permission').removeClass('green-border');
		$('#atstuname').removeClass('green-border');
		return false;
	}

	// === If validations pass ===
	$('#atstuname, #hiddenstuattid, #atstafftype, #permission, #reason').removeClass('green-border');

	$.ajax({
		url: "InsertStudentAbsentReason",
		type: "POST",
		dataType: "json", // expect JSON from servlet
		data: {
			studid: studid,
			stuattid: stuattid,
			atstafftype: atstafftype,
			permission: permission,
			reason: reason
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);
				// Clear form fields
				$('#atstuname').val("");        // reset select to "Select Any One"
				$('#hiddenstuattid').val("");    // clear hidden id
				$('#atstafftype').val("");             // reset select
				$('#permission').val("");         // reset select
				$('#reason').val("");
			} else {
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
				$('html, body').animate({
					scrollTop: $('.alert-danger').offset().top
				}, 800);
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while inserting absent reason!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
			$('html, body').animate({
				scrollTop: $('.alert-danger').offset().top
			}, 800);
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#updatestudentabsentregister").on("click", "#updatestudentabsentregister", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "updatestudentattendanceregister" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function updatestudentattregisdateses() {
	$('#hiddendate').val();
	$('#hiddensession').val();
	$('#baseclasslistvalue').val();
	$('#getsetclaid').val();
	$('#hbaseclassname').val();

	let baseclassvaluename = $("#baseclasslist>option:selected").text();
	let baseclassvalue = $('#baseclasslist').val();
	let baseclassdataid = $("#baseclasslist > option:selected").attr('data-id');

	let datevalue = $('#statdate').val();
	var statsession = $('#statsession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}
	else if (baseclassvalue === 'null' || baseclassvalue === '' || baseclassvalue === null || baseclassvalue === 0) {
		alert("Select appropriate class ");
		$('#baseclasslist').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('#statsession').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#baseclasslist').offset().top
		}, 800);
		return false;
	}
	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$('#baseclasslist').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "updatestudentattendanceregister",
				datevalue: datevalue,
				attendancesession: statsession,
				getbaseclassvalue: baseclassvaluename,
				getsetclaid: baseclassvalue,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

function shmodviupstudentattreason(btn) {

	let stuAttId = $(btn).data("id");
	let datevalue = $('#hiddendate').val();
	let statsession = $('#hiddensession').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (statsession === 'null' || statsession === '' || statsession === null || statsession === 0) {
		alert("Select appropriate date");
		$('#statsession').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}

	else if (staffAttId === 'null' || staffAttId === '' || staffAttId === null || staffAttId === 0) {
		alert("Refresh the page and try again");
		$('#statsession').addClass('green-border');
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statsession').offset().top
		}, 800);
		return false;
	}

	else {
		$('#statsession').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$("#editAttModal").modal("show");

		$.ajax({
			url: "ViewStudidBasedStudentAttendanceDetails",
			type: "GET",
			data: { stuAttId: stuAttId },
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(response) {
				$('#loader').hide();
				if (response.data && response.data.length > 0) {
					let data = response.data[0];
					// Populate readonly fields
					$("#attdate").val(data.viewattedetastuatdate); // date
					$("#attsession").val(data.viewattedetastuatsession); // session

					// Populate selects with old values
					if ($("#attType option[value='" + data.viewattedetastuattype + "']").length) {
						$("#attType").val(data.viewattedetastuattype);
					} else {
						$("#attType").val(""); // default blank if no match
					}
					$("#attType").data("old", data.viewattedetastuattype);

					if ($("#attPermission option[value='" + data.viewattedetastupermission + "']").length) {
						$("#attPermission").val(data.viewattedetastupermission);
					} else {
						$("#attPermission").val("");
					}
					$("#attPermission").data("old", data.viewattedetastupermission);

					// Populate reason textarea
					$("#attReason").val(data.viewattedetastureason).data("old", data.viewattedetastureason);

					// Hidden IDs
					$("#staffAttId").val(data.viewattedetastuattid);
					$("#staffId").val(data.viewattedetastuid);



					// Staff photo and info
					let photoUrl = data.viewattedetastuphoto
						? contextPath + "/StudentImageDelivery?rollno=" + data.viewattedetarollno + "&file=" + data.viewattedetastuphoto
						: contextPath + "/StudentImageDelivery?file=default-user.png";

					$("#staffPhoto").attr("src", photoUrl);
					$("#staffNameDisplay").text(data.viewattedetastuname);
					$("#staffCodeDisplay").text(data.viewattedetarollno);

					// Show modal
					$("#editAttModal").modal("show");
				} else {
					$("#attDetails").html("No data found for this attendance record.");
				}
			},
			error: function() {
				$('#loader').hide();
				$("#attDetails").html("<p class='text-danger'>Failed to load details.</p>");
			}
		});
	}
}


function saveStudentEditedAttendance() {
	if (!confirm("Are you sure? Do you want to save the changes?")) return;

	let staffid = $('#staffId').val();
	let staffattid = $('#staffAttId').val();
	let attendancetype = $('#attType').val();
	let permission = $('#attPermission').val();
	let reason = $('#attReason').val();

	// === Validation ===
	if (!staffid || staffid === '0') {
		alert("Student ID is missing.");
		$('#staffId').addClass('green-border');
		return false;
	} else if (!staffattid || staffattid === '0') {
		alert("Student Attendance ID is missing.");
		$('#staffAttId').addClass('green-border');
		$('#staffId').removeClass('green-border');
		return false;
	} else if (!attendancetype) {
		alert("Select appropriate Attendance Type.");
		$('#attType').addClass('green-border');
		$('#staffAttId').removeClass('green-border');
		return false;
	} else if (!permission) {
		alert("Select appropriate Permission.");
		$('#attPermission').addClass('green-border');
		$('#attType').removeClass('green-border');
		return false;
	} else if (!reason) {
		alert("Enter appropriate Reason.");
		$('#attReason').addClass('green-border');
		$('#attPermission').removeClass('green-border');
		return false;
	}

	// Remove validation borders if all pass
	$('#staffId, #staffAttId, #attType, #attPermission, #attReason').removeClass('green-border');

	// === AJAX Call ===
	$.ajax({
		url: "UpdateStudentAttendanceAbsenteeReason",
		type: "POST",
		dataType: "json",
		data: {
			staffId: staffid,
			staffAttId: staffattid,
			attendancetype: attendancetype,
			permission: permission,
			reason: reason
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();

				// Close modal
				$('#editAttModal').modal('hide');

				// === Update the specific table row ===
				let $row = $('#dataTable').find(`button[data-id='${staffattid}']`).closest('tr');
				if ($row.length > 0) {
					$row.find('td:eq(4)').text(permission); // Update permission
					$row.find('td:eq(5)').text(reason);     // Update reason

					// Highlight updated row
					$row.addClass('highlight-update');
					setTimeout(() => $row.removeClass('highlight-update'), 1500);

					// === Display history below this row ===
					let historyList = response.data.history || [];
					if (historyList.length > 0) {
						let historyHtml = "<ul>";
						historyList.forEach(function(h) {
							historyHtml += `<li>${h.atdatetime}: Type ${h.oldAttendanceType} → ${h.newAttendanceType}, Permission ${h.oldPermission} → ${h.newPermission}, Reason "${h.oldReason}" → "${h.newReason}"</li>`;
						});
						historyHtml += "</ul>";
						console.log(response);
						let $historyRow = $row.next(".history-row");
						if ($historyRow.length === 0) {
							// Create new history row
							$historyRow = $(`<tr class="history-row"><td colspan="7">${historyHtml}</td></tr>`);
							$row.after($historyRow);
						} else {
							// Update existing history row
							$historyRow.find("td").html(historyHtml);
						}
					}
				}

			} else {
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while updating attendance!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#reportstudattenreport").on("click", "#reportstudattenreport", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "studentattendancereportmonthwise" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function studentattendancereportmonthwise() {
	$('#hiddendate').val();
	$('#hiddensession').val();
	$('#baseclasslistvalue').val();
	$('#getsetclaid').val();
	$('#hbaseclassname').val();

	let baseclassvaluename = $("#baseclasslist>option:selected").text();
	let baseclassvalue = $('#baseclasslist').val();
	let baseclassdataid = $("#baseclasslist > option:selected").attr('data-id');


	let datevalue = $('#statdate').val();
	var datevalue2 = $('#endatdate').val();

	if (datevalue === 'null' || datevalue === '' || datevalue === null || datevalue === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (datevalue2 === 'null' || datevalue2 === '' || datevalue2 === null || datevalue2 === 0) {
		alert("Select appropriate date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#endatdate').offset().top
		}, 800);
		return false;
	}
	else if (baseclassvalue === 'null' || baseclassvalue === '' || baseclassvalue === null || baseclassvalue === 0) {
		alert("Select appropriate class ");
		$('#baseclasslist').addClass('green-border');
		$('#endatdate').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#baseclasslist').offset().top
		}, 800);
		return false;
	}
	else {
		$('#endatdate').removeClass('green-border');
		$('#statdate').removeClass('green-border');
		$('#baseclasslist').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "studentattendancereportmonthwise",

				datevalue1: datevalue,
				datevalue2: datevalue2,
				getbaseclassvalue: baseclassvaluename,
				getsetclaid: baseclassvalue
			},

			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

$(document).ready(function() {
	$(document).off("click", "#transportarea").on("click", "#transportarea", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "transportarea" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});

function addtransportareaname() {
	if (!confirm("Are you sure? Do you want to submit transport area?")) return;
	let areaname = $('#villagenamevalue').val();

	if (areaname === 'null' || areaname === '' || areaname === null || areaname === 0) {
		alert("Enter appropriate transport area name");
		$('#villagenamevalue').addClass('green-border');
		return false;
	}
	else {
		$('#villagenamevalue').removeClass('green-border');

		var dataString = "areaname=" + areaname;
		$.ajax({
			type: "POST",
			url: "AddTransportAreaName",
			async: false,
			data: dataString,
			success: function(data) {
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);
			}
		});

	}
}

function updatetransportareanamevalue(value) {

	var taid = value;
	console.log("Clicked update transport area name details button. ID:", taid);

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatetransportareaname", // This tells the servlet which content you need
			upacaid: taid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});

}

function updatetransportareaname() {
	let baclaid = $("#hiddenid").val();
	let baseclassname = $("#getvillagenamevalue").val();

	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		$('#getvillagenamevalue').addClass('green-border');
		alert("Enter appropriate transport area name");
	}


	else if (baclaid === 'null' || baclaid === '' || baclaid === null) {

		$('#getvillagenamevalue').removeClass('green-border');

		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "taid=" + baclaid + "&areaname=" + baseclassname;
		$.ajax({
			type: "POST",
			url: "UpdateTransportAreaName",
			async: false,
			data: dataString1,

			success: function(data) {

				isFormValid1 = data;
				$("#updateyearbtn").attr("disabled", true);
				$('.content-wrapper').html(data);
			}
		});
	}
}

function deletetransportareaname(id) {

	if (confirm("Are you sure, Do you want to delete?")) {
		var value = id;

		$.ajax({
			url: "DeleteTransportAreaName",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
			}

		});
	}
	return false;
}


$(document).ready(function() {
	$(document).off("click", "#transportareafeesetup").on("click", "#transportareafeesetup", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "addareatransportfeesetup" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});

function addtransportareafeesetup() {
	if (!confirm("Are you sure? Do you want to submit transport area?")) return;

	let setclaids = [];
	let acadids = [];

	$("input[name='setclaid']:checked").each(function() {
		setclaids.push($(this).val());
		acadids.push($(this).data("acadid"));
	});


	let taid = $("input[name='transportareataid']:checked").val();
	let feesvalue = $("#feesvalue").val();


	if (setclaids.length === 0) {
		alert("Please select at least one class");
		return;
	}

	if (!taid) {
		alert("Select appropriate AREA");
		return;
	}



	if (!feesvalue || feesvalue <= 0) {
		alert("Enter valid fee amount");
		$('#feesvalue').addClass('green-border');
		return;
	} else {
		$('#feesvalue').removeClass('green-border');
	}


	$.ajax({
		type: "POST",
		url: "AddTransportFeeSetup",
		async: false,
		data: {
			setclaid: setclaids.join(","),
			acadid: acadids.join(","),
			taid: taid,
			feesvalue: feesvalue
		},
		success: function(data) {
			$('.content-wrapper').html(data);
			$('html, body').animate({
				scrollTop: $('.alert-success').offset().top
			}, 800);
		},
		error: function() {
			alert("Error while setting fee");
		}

	});

}


//Transport Fees Updation

(function($) {
	// -----------------------
	// Utility helpers
	// -----------------------
	function parseNumericFromString(s) {
		if (s == null) return NaN;
		var str = s.toString().trim().replace(/,/g, '');
		var m = str.match(/-?(?:\d+(\.\d+)?|\.\d+)/);
		return m ? parseFloat(m[0]) : NaN;
	}

	function extractSuffix(s) {
		if (s == null) return '';
		var str = s.toString().trim();
		var m = str.match(/-?(?:\d+(\.\d+)?|\.\d+)/);
		if (!m) return str;
		var idx = str.indexOf(m[0]);
		if (idx === -1) return '';
		return str.slice(idx + m[0].length).trim();
	}



	function normalizeUnitSuffix(suffix) {
		if (!suffix) return '';
		var s = suffix.toString().toLowerCase();
		if (s.indexOf('kg') !== -1) return 'Kg';
		if (s.indexOf('gm') !== -1 || /\bg\b/.test(s)) return 'Gm';
		if (s.indexOf('nos') !== -1 || s.indexOf('no') !== -1 || s.indexOf('pcs') !== -1) return 'Nos';
		return suffix.trim().charAt(0).toUpperCase() + suffix.trim().slice(1);
	}

	function quantityCanonicalGrams(parsedVal, suffix) {
		if (isNaN(parsedVal)) return null;
		var u = (suffix || '').toString().toLowerCase();
		if (u.indexOf('kg') !== -1) {
			return Math.round(parsedVal * 1000);
		}
		if (u.indexOf('gm') !== -1 || u === 'g' || /\bg\b/.test(u)) {
			return Math.round(parsedVal);
		}
		return parsedVal;
	}


	// -----------------------
	// Public functions bound to global scope for buttons used in JSP
	// -----------------------
	window.updatetransportfees = function(btnElem) {
		var $btn = $(btnElem);
		var $row = $btn.closest('tr');

		// read record id & source from data attributes (unified for both tables)
		var recordId = $btn.data('id');
		var source = $btn.data('source');

		if (!$row.length) return;

		// not editing -> enter edit mode
		if (!$row.data('editing')) {
			enterEditMode($row, $btn, recordId, source);
			return;
		}

		// editing -> save
		saveRow($row, $btn, recordId, source);
	};

	window.cancelRow = function(btnElem) {
		var $btn = $(btnElem);
		var $row = $btn.closest('tr');
		if (!$row.length) return;
		performCancel($row);
	};

	// -----------------------
	// Enter edit mode
	// -----------------------
	function enterEditMode($row, $btn, recordId, source) {
		// cancel other editing rows (single edit at a time)
		$('#dataTable').find('tr').each(function() {
			var $r = $(this);
			if ($r.data('editing') && !$r.is($row)) {
				performCancel($r);
			}
		});

		var $qtyTd = $row.find('td.fees');


		var origQtyFull = $qtyTd.text();

		// store originals on row
		$row.data('origQtyFull', origQtyFull);

		$row.data('editing', true);

		// store original button html on button & row (fallback)
		var origBtnHtml = $btn.html();
		$btn.data('origHtml', origBtnHtml);
		$row.data('origBtnHtml', origBtnHtml);

		// compute suffix (for fallback/compat)
		var qtySuffix = extractSuffix(origQtyFull);
		$row.data('qtySuffix', qtySuffix);


		var qtyInputId = 'editQty_' + recordId;


		// create inputs
		var $qtyInput = $('<input>', {
			type: 'text',
			id: qtyInputId,
			class: 'form-control edit-input fees-input',
			value: origQtyFull.trim(),
			style: 'width:140px; display:inline-block;'
		});



		// replace cell content with inputs
		$qtyTd.empty().append($qtyInput);


		// change Update -> Save
		$btn.html('<i class="fas fa-save"></i> Save');

		// ensure update button has class .btn-update (for restore)
		$btn.addClass('btn-update');

		// add Cancel button if not present
		if ($row.find('.btn-cancel').length === 0) {
			var $cancel = $('<button>', {
				type: 'button',
				class: 'btn btn-danger btn-cancel',
				text: 'Cancel',
				onclick: 'cancelRow(this)'
			});
			$btn.after($cancel);
		}

		// highlight row
		$row.addClass('table-warning');

		// prevent row click from bubbling for interactive elements
		$row.on('click.inlineEdit', '.edit-input, .btn-update, .btn-cancel', function(e) {
			e.stopPropagation();
		});

		// keyboard shortcuts
		$row.on('keydown.inlineEdit', '.edit-input', function(e) {
			if (e.key === 'Enter') {
				e.preventDefault();
				$btn.trigger('click'); // Save
			} else if (e.key === 'Escape') {
				e.preventDefault();
				$row.find('.btn-cancel').trigger('click');
			}
		});


	}

	// -----------------------
	// Save edited row (AJAX)
	// -----------------------
	function saveRow($row, $btn, recordId, source) {
		var $qtyInput = $row.find('.fees-input');

		if ($qtyInput.length === 0) {
			cleanupAfterCancel($row);
			return;
		}

		var newQtyFull = $qtyInput.val().toString().trim();

		// basic validation
		if (newQtyFull === '') {
			alert('Amount(Fees)details cannot be empty.');
			return;
		}

		var numericQty = parseNumericFromString(newQtyFull);
		if (isNaN(numericQty)) {
			alert('Please include a numeric 200 or 1000 .');
			return;
		}

		// compute canonical values
		var rawSuffix = extractSuffix(newQtyFull);
		var unitSuffixNormalized = normalizeUnitSuffix(rawSuffix);
		var canonicalGrams = quantityCanonicalGrams(numericQty, unitSuffixNormalized);


		// keep quantityDisplay exactly as user typed (per your request)
		var quantityDisplayToSend = newQtyFull;

		// disable buttons while request in-flight
		$btn.prop('disabled', true);
		$row.find('.btn-cancel').prop('disabled', true);

		// AJAX call (now sends recordId and source)
		$.ajax({
			url: "UpdateTransportFees",
			type: 'POST',
			dataType: 'json',
			data: {
				id: recordId,

				quantityDisplay: quantityDisplayToSend

			},
			beforeSend: function(jqXHR, settings) {
				console.log('DEBUG: Sending update transport fee area wise request', settings.data);
			},
			success: function(resp, textStatus, jqXHR) {
				console.log("Response (success):", resp);
				if (resp && resp.success) {
					alert("Updated successfully!");
					// prefer server-returned display if provided, else fallback to user input
					var displayQty = (typeof resp.quantityDisplay !== 'undefined' && resp.quantityDisplay !== null)
						? resp.quantityDisplay
						: quantityDisplayToSend;


					$row.find('td.fees').text(displayQty);
					/* $row.find('td.amt').text(displayAmt);
					 $row.find('td.urate').text(displayRate);*/
					cleanupAfterSave($row);
				} else {
					console.error('Update failed, server returned success=false:', resp);
					alert('Update failed: ' + (resp && resp.error ? resp.error : 'unknown error'));
				}
			},
			error: function(jqXHR, textStatus, errorThrown) {
				console.error('AJAX error. status:', jqXHR.status, 'textStatus:', textStatus, 'errorThrown:', errorThrown);
				try { console.error('ResponseText:', jqXHR.responseText); } catch (e) { }
				try {
					var parsed = jqXHR.responseJSON || (jqXHR.responseText ? JSON.parse(jqXHR.responseText) : null);
					console.error('Parsed JSON (if any):', parsed);
				} catch (ee) { console.warn('Response not valid JSON'); }
				alert('Server error while updating. See console (F12) for details.');
			},
			complete: function() {
				$btn.prop('disabled', false);
				$row.find('.btn-cancel').prop('disabled', false);
			}
		});
	}

	// -----------------------
	// Cancel action (revert)
	// -----------------------
	function performCancel($row) {
		var origQtyFull = $row.data('origQtyFull');
		/* var origAmt = $row.data('origAmt');
		 var origRate = $row.data('origRate');*/

		if (typeof origQtyFull === 'undefined') origQtyFull = '';
		/*    if (typeof origAmt === 'undefined') origAmt = '';
			if (typeof origRate === 'undefined') origRate = '';*/

		$row.find('td.fees').text(origQtyFull);
		/*$row.find('td.amt').text(origAmt);
		$row.find('td.urate').text(origRate);*/
		cleanupAfterCancel($row);
	}

	// -----------------------
	// Cleanup helpers
	// -----------------------
	function cleanupAfterSave($row) {
		restoreUpdateButton($row);
		$row.find('.btn-cancel').remove();
		$row.removeClass('table-warning');
		$row.off('.inlineEdit');
		$row.removeData('editing origQty origBtnHtml qtySuffix origQtyFull');
		$row.find('.btn-update').removeData('origHtml');
	}

	function cleanupAfterCancel($row) {
		restoreUpdateButton($row);
		$row.find('.btn-cancel').remove();
		$row.removeClass('table-warning');
		$row.off('.inlineEdit');
		$row.removeData('editing origQty origBtnHtml qtySuffix origQtyFull');
		$row.find('.btn-update').removeData('origHtml');
	}

	function restoreUpdateButton($row) {
		// prefer the button with class .btn-update inside the row
		var $btn = $row.find('.btn-update').first();
		if (!$btn.length) return;

		var orig = $btn.data('origHtml');
		if (typeof orig === 'undefined') {
			orig = $row.data('origBtnHtml');
		}
		if (typeof orig !== 'undefined') {
			$btn.html(orig);
			$btn.removeData('origHtml');
			$row.removeData('origBtnHtml');
		} else {
			$btn.html('<i class="fas fa-edit"></i> Update');
		}
	}

	// click outside table cancels edits
	$(document).on('click', function(e) {
		var $target = $(e.target);
		if ($target.closest('#dataTable').length > 0) {
			return;
		}
		$('#dataTable').find('tr').each(function() {
			var $r = $(this);
			if ($r.data('editing')) {
				performCancel($r);
			}
		});
	});

})(jQuery);

function deleteareafeesetup(btn) {

	if (confirm("Are you sure, Do you want to delete?")) {

		var id = $(btn).data("id");

		if (!id) {
			alert("Missing id ");
			return false;
		}

		$.ajax({
			url: "DeleteTransportFees",
			type: "post",
			data: {
				id: id

			},
			success: function(data) {
				$(".content-wrapper").html(data);  // expect HTML
			},
			error: function() {
				alert("Delete failed due to server error.");
			}
		});
	}

	return false;
}

$(document).ready(function() {
	$(document).off("click", "#feecategory").on("click", "#feecategory", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "feecategory" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});

//update fee category

(function($) {
	// -----------------------
	// Utility helpers
	// -----------------------
	function parseNumericFromString(s) {
		if (s == null) return NaN;
		var str = s.toString().trim().replace(/,/g, '');
		var m = str.match(/-?(?:\d+(\.\d+)?|\.\d+)/);
		return m ? parseFloat(m[0]) : NaN;
	}

	function extractSuffix(s) {
		if (s == null) return '';
		var str = s.toString().trim();
		var m = str.match(/-?(?:\d+(\.\d+)?|\.\d+)/);
		if (!m) return str;
		var idx = str.indexOf(m[0]);
		if (idx === -1) return '';
		return str.slice(idx + m[0].length).trim();
	}
	function normalizeUnitSuffix(suffix) {
		if (!suffix) return '';
		var s = suffix.toString().toLowerCase();
		if (s.indexOf('kg') !== -1) return 'Kg';
		if (s.indexOf('gm') !== -1 || /\bg\b/.test(s)) return 'Gm';
		if (s.indexOf('nos') !== -1 || s.indexOf('no') !== -1 || s.indexOf('pcs') !== -1) return 'Nos';
		return suffix.trim().charAt(0).toUpperCase() + suffix.trim().slice(1);
	}

	function quantityCanonicalGrams(parsedVal, suffix) {
		if (isNaN(parsedVal)) return null;
		var u = (suffix || '').toString().toLowerCase();
		if (u.indexOf('kg') !== -1) {
			return Math.round(parsedVal * 1000);
		}
		if (u.indexOf('gm') !== -1 || u === 'g' || /\bg\b/.test(u)) {
			return Math.round(parsedVal);
		}
		return parsedVal;
	}

	// -----------------------
	// Public functions bound to global scope for buttons used in JSP
	// -----------------------
	window.updatefeecat = function(btnElem) {
		var $btn = $(btnElem);
		var $row = $btn.closest('tr');

		// read record id & source from data attributes (unified for both tables)
		var recordId = $btn.data('id');
		var source = $btn.data('source');

		if (!$row.length) return;

		// not editing -> enter edit mode
		if (!$row.data('editing')) {
			enterEditMode($row, $btn, recordId, source);
			return;
		}

		// editing -> save
		saveRow($row, $btn, recordId, source);
	};

	window.cancelRow = function(btnElem) {
		var $btn = $(btnElem);
		var $row = $btn.closest('tr');
		if (!$row.length) return;
		performCancel($row);
	};

	// -----------------------
	// Enter edit mode
	// -----------------------
	function enterEditMode($row, $btn, recordId, source) {
		// cancel other editing rows (single edit at a time)
		$('#dataTable').find('tr').each(function() {
			var $r = $(this);
			if ($r.data('editing') && !$r.is($row)) {
				performCancel($r);
			}
		});

		var $qtyTd = $row.find('td.feecategoryword');
		var origQtyFull = $qtyTd.text();

		// store originals on row
		$row.data('origQtyFull', origQtyFull);

		$row.data('editing', true);

		// store original button html on button & row (fallback)
		var origBtnHtml = $btn.html();
		$btn.data('origHtml', origBtnHtml);
		$row.data('origBtnHtml', origBtnHtml);

		// compute suffix (for fallback/compat)
		var qtySuffix = extractSuffix(origQtyFull);
		$row.data('qtySuffix', qtySuffix);

		var qtyInputId = 'editQty_' + recordId;

		// create inputs
		var $qtyInput = $('<input>', {
			type: 'text',
			id: qtyInputId,
			class: 'form-control edit-input feecategoryword-input',
			value: origQtyFull.trim(),
			style: 'width:140px; display:inline-block;'
		});

		// replace cell content with inputs
		$qtyTd.empty().append($qtyInput);


		// change Update -> Save
		$btn.html('<i class="fas fa-save"></i> Save');

		// ensure update button has class .btn-update (for restore)
		$btn.addClass('btn-update');

		// add Cancel button if not present
		if ($row.find('.btn-cancel').length === 0) {
			var $cancel = $('<button>', {
				type: 'button',
				class: 'btn btn-danger btn-cancel',
				text: 'Cancel',
				onclick: 'cancelRow(this)'
			});
			$btn.after($cancel);
		}

		// highlight row
		$row.addClass('table-warning');

		// prevent row click from bubbling for interactive elements
		$row.on('click.inlineEdit', '.edit-input, .btn-update, .btn-cancel', function(e) {
			e.stopPropagation();
		});

		// keyboard shortcuts
		$row.on('keydown.inlineEdit', '.edit-input', function(e) {
			if (e.key === 'Enter') {
				e.preventDefault();
				$btn.trigger('click'); // Save
			} else if (e.key === 'Escape') {
				e.preventDefault();
				$row.find('.btn-cancel').trigger('click');
			}
		});


	}

	// -----------------------
	// Save edited row (AJAX)
	// -----------------------
	function saveRow($row, $btn, recordId, source) {
		var $qtyInput = $row.find('.feecategoryword-input');

		if ($qtyInput.length === 0) {
			cleanupAfterCancel($row);
			return;
		}

		var newQtyFull = $qtyInput.val().toString().trim();

		// basic validation
		if (newQtyFull === '') {
			alert('Fee category details cannot be empty.');
			return;
		}

		/*var numericQty = parseNumericFromString(newQtyFull);
		if (isNaN(numericQty)) {
		  alert('Please include a numeric 200 or 1000 .');
		  return;
		}*/

		// compute canonical values
		var rawSuffix = extractSuffix(newQtyFull);
		var unitSuffixNormalized = normalizeUnitSuffix(rawSuffix);
		//var canonicalGrams = quantityCanonicalGrams(numericQty, unitSuffixNormalized);


		// keep quantityDisplay exactly as user typed (per your request)
		var quantityDisplayToSend = newQtyFull;

		// disable buttons while request in-flight
		$btn.prop('disabled', true);
		$row.find('.btn-cancel').prop('disabled', true);

		// AJAX call (now sends recordId and source)
		$.ajax({
			url: "UpdateFeeCategory",
			type: 'POST',
			dataType: 'json',
			data: {
				id: recordId,

				quantityDisplay: quantityDisplayToSend

			},
			beforeSend: function(jqXHR, settings) {
				console.log('DEBUG: Sending update fee category wise request', settings.data);
			},
			success: function(resp, textStatus, jqXHR) {
				console.log("Response (success):", resp);
				if (resp && resp.success) {
					alert("Updated successfully!");
					// prefer server-returned display if provided, else fallback to user input
					var displayQty = (typeof resp.quantityDisplay !== 'undefined' && resp.quantityDisplay !== null)
						? resp.quantityDisplay
						: quantityDisplayToSend;


					$row.find('td.feecategoryword').text(displayQty);
					/* $row.find('td.amt').text(displayAmt);
					 $row.find('td.urate').text(displayRate);*/
					cleanupAfterSave($row);
				} else {
					console.error('Update failed, server returned success=false:', resp);
					alert('Update failed: ' + (resp && resp.error ? resp.error : 'unknown error'));
				}
			},
			error: function(jqXHR, textStatus, errorThrown) {
				console.error('AJAX error. status:', jqXHR.status, 'textStatus:', textStatus, 'errorThrown:', errorThrown);
				try { console.error('ResponseText:', jqXHR.responseText); } catch (e) { }
				try {
					var parsed = jqXHR.responseJSON || (jqXHR.responseText ? JSON.parse(jqXHR.responseText) : null);
					console.error('Parsed JSON (if any):', parsed);
				} catch (ee) { console.warn('Response not valid JSON'); }
				alert('Server error while updating. See console (F12) for details.');
			},
			complete: function() {
				$btn.prop('disabled', false);
				$row.find('.btn-cancel').prop('disabled', false);
			}
		});
	}

	// -----------------------
	// Cancel action (revert)
	// -----------------------
	function performCancel($row) {
		var origQtyFull = $row.data('origQtyFull');
		/* var origAmt = $row.data('origAmt');
		 var origRate = $row.data('origRate');*/

		if (typeof origQtyFull === 'undefined') origQtyFull = '';
		/*    if (typeof origAmt === 'undefined') origAmt = '';
			if (typeof origRate === 'undefined') origRate = '';*/

		$row.find('td.feecategoryword').text(origQtyFull);
		/*$row.find('td.amt').text(origAmt);
		$row.find('td.urate').text(origRate);*/
		cleanupAfterCancel($row);
	}

	// -----------------------
	// Cleanup helpers
	// -----------------------
	function cleanupAfterSave($row) {
		restoreUpdateButton($row);
		$row.find('.btn-cancel').remove();
		$row.removeClass('table-warning');
		$row.off('.inlineEdit');
		$row.removeData('editing origQty origBtnHtml qtySuffix origQtyFull');
		$row.find('.btn-update').removeData('origHtml');
	}

	function cleanupAfterCancel($row) {
		restoreUpdateButton($row);
		$row.find('.btn-cancel').remove();
		$row.removeClass('table-warning');
		$row.off('.inlineEdit');
		$row.removeData('editing origQty origBtnHtml qtySuffix origQtyFull');
		$row.find('.btn-update').removeData('origHtml');
	}

	function restoreUpdateButton($row) {
		// prefer the button with class .btn-update inside the row
		var $btn = $row.find('.btn-update').first();
		if (!$btn.length) return;

		var orig = $btn.data('origHtml');
		if (typeof orig === 'undefined') {
			orig = $row.data('origBtnHtml');
		}
		if (typeof orig !== 'undefined') {
			$btn.html(orig);
			$btn.removeData('origHtml');
			$row.removeData('origBtnHtml');
		} else {
			$btn.html('<i class="fas fa-edit"></i> Update');
		}
	}

	// click outside table cancels edits
	$(document).on('click', function(e) {
		var $target = $(e.target);
		if ($target.closest('#dataTable').length > 0) {
			return;
		}
		$('#dataTable').find('tr').each(function() {
			var $r = $(this);
			if ($r.data('editing')) {
				performCancel($r);
			}
		});
	});

})(jQuery);

function addfeecategory() {
	if (!confirm("Are you sure? Do you want to submit fee head?")) return;
	let feehead = $('#feehead').val();

	if (feehead === 'null' || feehead === '' || feehead === null || feehead === 0) {
		alert("Enter appropriate Fee Head");
		$('#feehead').addClass('green-border');
		return false;
	}
	else {
		$('#feehead').removeClass('green-border');

		var dataString = "feehead=" + feehead;
		$.ajax({
			type: "POST",
			url: "AddFeeCategory",
			async: false,
			data: dataString,
			success: function(data) {
				$('.content-wrapper').html(data);
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);
			}
		});

	}
}

function deletefeecategory(btn) {

	if (confirm("Are you sure, Do you want to delete?")) {

		var id = $(btn).data("id");

		if (!id) {
			alert("Missing id ");
			return false;
		}

		$.ajax({
			url: "DeleteFeeCategory",
			type: "post",
			data: {
				id: id

			},
			success: function(data) {
				$(".content-wrapper").html(data);  // expect HTML
			},
			error: function() {
				alert("Delete failed due to server error.");
			}
		});
	}

	return false;
}


$(document).ready(function() {
	$(document).off("click", "#tuitionfeesetup").on("click", "#tuitionfeesetup", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "addtuitionfeesetup" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});

function addtuifeesetclas() {

	let setclaids = [];
	let acadids = [];

	$("input[name='setclaid']:checked").each(function() {
		setclaids.push($(this).val());
		acadids.push($(this).data("acadid"));
	});

	let feecatid = $("input[name='feecatid']:checked").val();
	let feesvalue = $("#feesvalue").val();
	let stucatid = $("input[name='stucatid']:checked").val();
	if (setclaids.length === 0) {
		alert("Please select at least one class");
		return;
	}

	if (!feecatid) {
		alert("Please select fee category");
		return;
	}

	if (!stucatid) {
		alert("Please select Student category");
		return;
	}

	if (!feesvalue || feesvalue <= 0) {
		alert("Enter valid fee amount");
		$('#feesvalue').addClass('green-border');
		return;
	} else {
		$('#feesvalue').removeClass('green-border');
	}



	$.ajax({
		url: "AddTuitionFeetoClasses",
		type: "POST",
		data: {
			setclaid: setclaids.join(","),
			acadid: acadids.join(","),
			feecatid: feecatid,
			feesvalue: feesvalue,
			stucatid: stucatid
		},
		success: function(response) {

			$('.content-wrapper').html(response);
		},
		error: function() {
			alert("Error while setting fee");
		}
	});
}

function getClassFeeDetails() {

	let setclaid = $("#setclassname").val();

	if (!setclaid) {
		alert("Please select a class");
		return;
	}

	$.ajax({
		url: "GetTuitionFeeDetailsBasedonParameter",
		type: "GET",
		data: { setclaid: setclaid },
		success: function(html) {
			// Replace ALL existing rows
			$("#tbodyid").html(html);
		},
		error: function() {
			alert("Error loading details");
		}
	});
}

function loadAllFees() {
	$.ajax({
		url: "GetTuitionFeeDetailsBasedonParameter",
		type: "GET",
		success: function(html) {
			$("#tbodyid").html(html);
		}
	});
}

function addgendertuifeesetclas() {

	let setclaids = [];
	let acadids = [];

	$("input[name='setclaid']:checked").each(function() {
		setclaids.push($(this).val());
		acadids.push($(this).data("acadid"));
	});

	let feecatid = $("input[name='feecatid']:checked").val();
	let feesvalue = $("#genderfeesvalue").val();
	let setgender = $('#setgender').val();
	let stucatid = $("input[name='stucatid']:checked").val();
	if (setclaids.length === 0) {
		alert("Please select at least one class");
		return;
	}

	if (!feecatid) {
		alert("Please select fee category");
		return;
	}
	if (!stucatid) {
		alert("Please select Student category");
		return;
	}

	if (!setgender || setgender <= 0) {
		alert("Select the appropriate gender");
		$('#setgender').addClass('green-border');
		return;
	}

	if (!feesvalue || feesvalue <= 0) {
		alert("Enter valid fee amount");
		$('#genderfeesvalue').addClass('green-border');
		return;
	}


	else {
		$('#genderfeesvalue').removeClass('green-border');
		$('#setgender').removeClass('green-border');
	}



	$.ajax({
		url: "AddGenderTuitionFeetoClasses",
		type: "POST",
		data: {
			setclaid: setclaids.join(","),
			acadid: acadids.join(","),
			feecatid: feecatid,
			genderfeesvalue: feesvalue,
			setgender: setgender,
			stucatid: stucatid
		},
		success: function(response) {

			$('.content-wrapper').html(response);
		},
		error: function() {
			alert("Error while setting fee");
		}
	});
}

$(document).ready(function() {

	const $normalFooter = $("#normalFeeFooter");
	const $genderFooter = $("#genderFeeFooter");

	const $normalBtn = $("#normalSetBtn");
	const $genderBtn = $("#genderSetBtn");

	const $normalFeeGroup = $("#normalFeeGroup");
	const $genderFeeGroup = $("#genderFeeGroup");

	function toggleFeeMode(mode) {

		if (mode === "yes") {

			// hide normal fee
			$normalFeeGroup.hide();
			$normalFooter.hide();
			$normalBtn.prop("disabled", true);

			// show gender fee
			$genderFeeGroup.show();
			$genderFooter.show();
			$genderBtn.prop("disabled", false);

		} else {

			// show normal fee
			$normalFeeGroup.show();
			$normalFooter.show();
			$normalBtn.prop("disabled", false);

			// hide gender fee
			$genderFeeGroup.hide();
			$genderFooter.hide();
			$genderBtn.prop("disabled", true);
		}
	}

	// default
	toggleFeeMode("no");

	// radio change
	$("input[name='isGenderBased']").on("change", function() {
		toggleFeeMode($(this).val());
	});

});

//updateTuitionFee
//update action on tuitionfee category
function updateTuitionFee(btn) {

	let $btn = $(btn);
	let $row = $btn.closest("tr");
	let $feeTd = $row.find(".fees");

	//  STORE VALUES ON ROW (IMPORTANT)
	$row.data("tfscid", $btn.data("id"));
	$row.data("feesType", $btn.data("type"));

	let oldValue = $feeTd.text().trim();
	$feeTd.data("old", oldValue);

	$feeTd.html(
		"<input type='text' class='form-control form-control-sm feeInput' value='" +
		oldValue + "'>"
	);

	let $actionTd = $btn.closest("td");
	$actionTd.data("original", $actionTd.html());

	$actionTd.html(
		"<button class='btn btn-success btn-sm' onclick='saveTuitionFee(this)'>Save</button> " +
		"<button class='btn btn-secondary btn-sm btn-cancel' onclick='cancelTuitionFee(this)'>Cancel</button>"
	);
}


// CANCEL
function cancelTuitionFee(btn) {

	let $row = $(btn).closest("tr");
	let $feeTd = $row.find(".fees");

	let oldValue = $feeTd.data("old");

	// Restore old text
	$feeTd.text(oldValue);

	// Restore original buttons
	let $actionTd = $(btn).closest("td");
	$actionTd.html($actionTd.data("original"));
}


function saveTuitionFee(btn) {

	let $btn = $(btn);
	let $row = $btn.closest("tr");
	let $feeTd = $row.find(".fees");

	let tfscid = $row.data("tfscid");
	let feesType = $row.data("feesType");

	let newValue = $feeTd.find("input").val().trim();
	let oldValue = $feeTd.data("old");

	if (!tfscid || !feesType) {
		alert("Internal error: missing id or fee type");
		return;
	}

	if (newValue === "" || isNaN(newValue)) {
		alert("Enter valid fee amount");
		return;
	}

	$.ajax({
		url: "UpdateTuitionFeeClasssetup",
		type: "POST",
		dataType: "json",
		data: {
			tfscid: tfscid,
			feesType: feesType,
			feeamount: newValue
		},

		success: function(resp, textStatus, jqXHR) {

			console.log("RAW RESPONSE:", resp);
			console.log("TYPE:", typeof resp);



			if (resp && resp.success === true) {
				alert("Updated successfully!");

				var displayFee = resp.feeamount || newValue;
				$row.find('td.fees').text(displayFee);
				cleanupAfterSave($row);

			} else {
				alert("Update failed: " + (resp ? resp.error : "unknown"));
			}
		},

		error: function() {
			alert("Server error");
			$feeTd.text(oldValue);
			cleanupAfterSave($row);
		}
	});
}
function cleanupAfterSave($row) {
	let $actionTd = $row.find("td:last");
	let originalHtml = $actionTd.data("original");

	if (originalHtml) {
		$actionTd.html(originalHtml);
	} else {
		// fallback reload page (rare case)
		location.reload();
	}
}

function deletetuifeesetup(btn) {

	if (!confirm("Are you sure you want to delete this tuition fee?")) {
		return false;
	}

	let $btn = $(btn);
	let $row = $btn.closest("tr");

	//  Read stored values (same pattern as update)
	let tfscid = $row.data("tfscid") || $btn.data("id");
	let feesType = $row.data("feesType") || $btn.data("type");

	if (!tfscid || !feesType) {
		alert("Missing fee record information");
		return false;
	}

	$.ajax({
		url: "DeleteTuiFeeClasSet",
		type: "POST",
		dataType: "json",
		data: {
			tfscid: tfscid,
			feesType: feesType
		},
		success: function(resp) {
			if (resp && (resp.success === true || resp.success === "true")) {
				alert("Deleted successfully!");
				$row.remove();
			} else {
				alert("Delete failed: " + (resp.error || "Unknown error"));
			}
		},
		error: function(jqXHR) {
			console.error("DELETE ERROR:", jqXHR.responseText);
			alert("Server error while deleting");
		}
	});


	return false;
}

$(document).ready(function() {
	$("#addstudenttransport").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addstudenttransportfee" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openaddstudenttransport() {

	$('#baseclasslistvalue').val();
	$('#getsetclaid').val();
	$('#getclaid').val();
	$('#hbaseclassname').val();

	let baseclassvaluename = $("#baseclasslist>option:selected").text();
	let baseclassvalue = $('#baseclasslist').val();
	let baseclassdataid = $("#baseclasslist > option:selected").attr('data-id');

	if (baseclassvalue === 'null' || baseclassvalue === '' || baseclassvalue === null || baseclassvalue === 0) {
		alert("Select appropriate class ");
		$('#baseclasslist').addClass('green-border');

		$('html, body').animate({
			scrollTop: $('#baseclasslist').offset().top
		}, 800);
		return false;
	}

	else {
		$('#baseclasslist').removeClass('green-border');

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "addstudenttransportfee",


				getbaseclassvalue: baseclassvaluename,
				getsetclaid: baseclassvalue,
				getclaid: baseclassdataid,
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}

window.addstudenttransfeesetupdetails = function() {


	let setclaid = $('#getsetclaid').val();
	let claid = $('#getclaid').val();
	let baseclassname = $('#hbaseclassname').val();
	let mappedData = [];

	// Collect selected student checkboxes
	$(".stucheckboxid:checked").each(function() {
		let row = $(this).closest("tr");

		// Get staffId from checkbox
		let studId = $(this).val();

		// Get attendance value from dropdown in the same row
		let attendanceVal = row.find(".stutranarea").val();

		if (attendanceVal !== "") {
			mappedData.push({
				studId: studId,
				attendance: attendanceVal
			});
		}
	});

	if (mappedData.length === 0) {
		alert("! Please select at least one student(appropriate student) and choose area name.");
		return false;
	}

	// Build payload in servlet-friendly format
	let payload = {
		setclaid: setclaid,
		claid: claid,
		baseclassname: baseclassname
	};

	$.each(mappedData, function(idx, item) {
		payload[`mapped[${idx}][studId]`] = item.studId;
		payload[`mapped[${idx}][attendance]`] = item.attendance;
	});

	console.log("Final payload:", payload); // 

	$.ajax({
		url: "AddStudentTransportFee",   // matches your @WebServlet
		type: "post",
		data: payload,
		traditional: true,
		beforeSend: function() {
			$('#loader').show();
			$("#saveAttendanceBtn").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("#saveAttendanceBtn").prop("disabled", false);

			// Replace content with servlet response
			$(".content-wrapper").html(data);

			// Scroll to top after reload
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("#saveAttendanceBtn").prop("disabled", false);
			console.error("AJAX Error:", xhr.responseText || error);
			alert(" Error: " + (xhr.responseText || error));
		}
	});
};

$(document).ready(function() {
	$(document).off("click", "#updatestudenttransportfee").on("click", "#updatestudenttransportfee", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "updatestudenttransportfee" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function updatestudenttransportfee() {
	$('#baseclasslistvalue').val();
	$('#getsetclaid').val();
	$('#hbaseclassname').val();

	let baseclassvaluename = $("#baseclasslist>option:selected").text();
	let baseclassvalue = $('#baseclasslist').val();
	let baseclassdataid = $("#baseclasslist > option:selected").attr('data-id');

	if (baseclassvalue === 'null' || baseclassvalue === '' || baseclassvalue === null || baseclassvalue === 0) {
		alert("Select appropriate class ");
		$('#baseclasslist').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#baseclasslist').offset().top
		}, 800);
		return false;
	}
	else {

		$('#baseclasslist').removeClass('green-border');
		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: {
				page: "updatestudenttransportfee",


				getbaseclassvalue: baseclassvaluename,
				getsetclaid: baseclassvalue
			},
			beforeSend: function() {
				$('#loader').show(); // show loader div

			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	}
}


function updatesinglestudenttransportfee(button) {
	if (!confirm("Are you sure? Do you want to update this attendance?")) return;

	let stuattid = $(button).data("id");       // get data-id
	let $row = $(button).closest("tr");         // current student row
	let selectedValue = $row.find(".stutranarea").val(); // selected dropdown value

	if (!selectedValue) {
		alert("Please select appropriate area name.");
		return;
	}

	$.ajax({
		url: "UpdateStudentTransportFee",
		type: "POST",
		dataType: "json", // expect JSON from servlet
		data: {
			stuattid: stuattid,
			attendancevalue: selectedValue
		},
		success: function(response) {
			let $alertBox = $("#alertBox");
			if (response.success) {
				// Show success message
				$alertBox
					.removeClass("alert-danger")
					.addClass("alert-success")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);

				// Update PREVIOUS column
				$row.find("td:eq(4)").text(selectedValue);

				// Briefly highlight the row
				$row.addClass("highlight-update");
				setTimeout(function() {
					$row.removeClass("highlight-update");
				}, 1500); // 1.5 seconds

				// Optional: add/update history row
				let historyList = response.data.history || [];
				if (historyList.length > 0) {
					let historyHtml = "<ul>";
					historyList.forEach(function(h) {
						historyHtml += "<li>" + h.atdatetime + ": (area shifting) -->" + h.oldareaname + " → " + h.newareaname + "</li>";
					});
					historyHtml += "</ul>";

					let $historyRow = $row.next(".history-row");
					if ($historyRow.length === 0) {
						$historyRow = $('<tr class="history-row"><td colspan="7">' + historyHtml + '</td></tr>');
						$row.after($historyRow);
					} else {
						$historyRow.find("td").html(historyHtml);
					}
				}

			} else {
				// Show error message
				$alertBox
					.removeClass("alert-success")
					.addClass("alert-danger")
					.text(response.message)
					.fadeIn()
					.delay(2000)
					.fadeOut();
				$('html, body').animate({
					scrollTop: $('.alert-success').offset().top
				}, 800);
			}
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			$("#alertBox")
				.removeClass("alert-success")
				.addClass("alert-danger")
				.text("AJAX error while updating attendance!")
				.fadeIn()
				.delay(2000)
				.fadeOut();
			$('html, body').animate({
				scrollTop: $('.alert-danger').offset().top
			}, 800);
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#studentfeeconcession").on("click", "#studentfeeconcession", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "addfeeconcession" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});


$(document).on("change", "#getclassnamelist", function() {

	var setclaid = $(this).val();
	var acadid = $(this).find(":selected").data("acadid");

	$("#setstuname").html('<option value="">Select Student</option>');

	if (!setclaid || !acadid) return;

	$.ajax({
		url: "GetClassStudentDetails",
		type: "GET",
		data: {
			setclaid: setclaid,
			acadid: acadid
		},
		success: function(response) {
			$("#setstuname").html(response);
		}
	});
});

$(document).on("change", "#setstuname", function() {

	var studid = $(this).val();

	if (!studid) {
		$("#studentPhotoBox").hide();
		$("#studentPhoto").attr("src", "");
		return;
	}

	// This servlet returns: { photo: "photo.jpg", rollno: "1023" }
	$.getJSON("GetStudentInfo", { studid: studid }, function(res) {

		if (res.photo && res.rollno) {

			// Build URL for image servlet
			var imgUrl = "StudentImageDelivery"
				+ "?rollno=" + encodeURIComponent(res.rollno)   // folder name
				+ "&file=" + encodeURIComponent(res.photo);    // filename
			// cache buster

			$("#studentPhoto").attr("src", imgUrl);
			$("#studentPhotoBox").show();

		} else {
			$("#studentPhotoBox").hide();
			$("#studentPhoto").attr("src", "");
		}
	})
		.fail(function() {
			console.error("Failed to load student photo info");
			$("#studentPhotoBox").hide();
		});
});

function getstufeeconcession() {
	var fileInput = document.getElementById("stufeeconcession");

	if (!fileInput.files || fileInput.files.length === 0) {
		alert("Please select a file");
		return false;
	}

	var file = fileInput.files[0];

	// 3 MB = 3 * 1024 * 1024 bytes
	var maxSize = 3 * 1024 * 1024;

	if (file.size > maxSize) {
		alert("File size must not exceed 3 MB");
		fileInput.value = ""; // clear file
		return false;
	}

	// Optional: validate PDF type
	if (file.type !== "application/pdf") {
		alert("Only PDF files are allowed");
		fileInput.value = "";
		return false;
	}

	return true; // validation passed
}

function addstuconcessionfee() {
	var fd = new FormData();

	let fileInput = $('#stufeeconcession')[0];
	if (fileInput.files.length > 0) {
		fd.append('file', fileInput.files[0]);
	}
	// do here
	//let selectedText = $('#stunamevalue').find("option:selected").text();
	var acadid = $('#conceclassnamelist option:selected').data('acadid');
	let setclaid = $('#conceclassnamelist').val();
	let stuidvalue = $('#confsetstuname').val();
	let datevalue = $('#datevalue').val();
	let grantedby = $('#grantedby').val();
	let concessionfor = $('#concessionfor').val();
	let fecondes = $('#fecondes').val();
	let concessfee = $('#concessfee').val();

	let totalfee = $('#totalfee').val();
	let paidamt = $('#paidfee').val();
	let concesamt = $('#appliedstatus').val();

	if (paidamt === 'null' || paidamt === '' || paidamt === null) {
		$('#paidfee').addClass('green-border');
		alert("Refresh the page and try again");
		return false;
	}
	if (concesamt === 'null' || concesamt === '' || concesamt === null) {
		$('#appliedstatus').addClass('green-border');
		$('#paidfee').removeClass('green-border');
		alert("Refresh the page and try again");
		return false;
	}

	if ($('#stufeeconcession').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#stufeeconcession').addClass('green-border');

		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null' || Number(v) === 0;
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#conceclassnamelist', msg: 'Select appropriate Class' },
		{ val: setclaid, id: '#conceclassnamelist', msg: 'Select appropriate Class' },
		{ val: stuidvalue, id: '#confsetstuname', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: grantedby, id: '#grantedby', msg: 'Tell me his possision' },
		{ val: concessionfor, id: '#concessionfor', msg: 'is this transport or tuition fee' },
		{ val: fecondes, id: '#fecondes', msg: 'Enter detailed description or else leave it' },
		{ val: concessfee, id: '#concessfee', msg: 'Enter fee amount' },
		{ val: totalfee, id: '#totalfee', msg: 'Refresh the page and try again' },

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

			return false; // stop validation here
		}
	}



	// === If validations pass ===
	$('#stufeeconcession, #conceclassnamelist, #conceclassnamelist,#confsetstuname, #datevalue, #grantedby,#concessionfor, #fecondes, #concessfee').removeClass('green-border');

	$.ajax({
		url: "AddConcessionFile?acadid=" + acadid + "&setclaid=" + setclaid + "&stuidvalue=" + stuidvalue + "&datevalue=" + datevalue + "&grantedby=" + grantedby + "&concessionfor=" + concessionfor + "&fecondes=" + fecondes + "&concessfee=" + concessfee + "&totalfee=" + totalfee + "&paidamt=" + paidamt + "&concesamt=" + concesamt,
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

function getclabaconcesfee() {

	let setclaid = $("#setclassname").val();

	if (!setclaid) {
		alert("Please select a class");
		return;
	}

	$.ajax({
		url: "GetConcessionFeeDetailsBasedonParameter",
		type: "GET",
		data: { setclaid: setclaid },
		success: function(html) {
			// 🔥 Replace ALL existing rows
			$("#tbodyid").html(html);
		},
		error: function() {
			alert("Error loading details");
		}
	});
}

function loadallclassconcessfees() {
	$.ajax({
		url: "GetConcessionFeeDetailsBasedonParameter",
		type: "GET",
		success: function(html) {
			$("#tbodyid").html(html);
		}
	});
}

$(document).ready(function() {
	$(document).off("click", "#studentfeepayment").on("click", "#studentfeepayment", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "addstudentfeepayment" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeAcademicFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});



$(function() {

	let academicYearCache = null;

	// CLICK → TEXT → DROPDOWN
	$(document).on('click', '.year-display', function() {

		const $box = $(this).closest('.academic-year');
		const $dropdown = $box.find('.year-dropdown');
		const currentId = $box.find('.year-id').val();

		$(this).hide();

		// Already loaded
		if ($dropdown.children().length > 1) {
			$dropdown.val(currentId).show().focus();
			return;
		}

		// Fetch from DB (AJAX)
		if (academicYearCache) {
			fill($dropdown, academicYearCache, currentId);
			return;
		}

		$.getJSON('GetAcademicYearAjax', function(data) {
			academicYearCache = data;
			fill($dropdown, data, currentId);
		});
	});

	// CHANGE → DROPDOWN → TEXT
	$(document).on('change', '.year-dropdown', function() {

		const $box = $(this).closest('.academic-year');
		const id = $(this).val();
		const text = $(this).find(':selected').text();

		if (id) {
			$box.find('.year-id').val(id);
			$box.find('.year-display').val(text);
		}

		$(this).hide();
		$box.find('.year-display').show();
	});

	function fill($dropdown, data, selectedId) {

		$dropdown.empty()
			.append('<option value="">Select Any One</option>');

		$.each(data, function(_, year) {
			$dropdown.append(
				`<option value="${year.acadid}">
	                    ${year.academicyear}
	                 </option>`
			);
		});

		$dropdown.val(selectedId).show().focus();
	}
});

$(function() {

	// When Academic Year is changed
	$(document).on('change', '.academicyearselection', function() {
		let statusvalue = "active";

		const acadId = $(acadid).val();




		// Reset dependent dropdown
		$('#classDropdown')
			.empty()
			.append('<option value="">Loading...</option>');

		if (!acadId) return;

		// AJAX → fetch dependent data
		$.ajax({
			url: 'GetAcademicClassesAjax',
			type: 'GET',
			dataType: 'json',
			data: {
				acadid: acadId,
				statusvalue: statusvalue
			},
			success: function(data) {

				const $class = $('#classDropdown');
				$class.empty()
					.append('<option value="">Select Class</option>');

				$.each(data, function(_, cls) {
					$class.append(
						`<option value="${cls.setclaid}"
	                        data-claid="${cls.claid}" 
	                        data-acadid="${cls.acadid}"  >
	                            ${cls.academicyear}  --  ${cls.baseclassname}
	                         </option>`
					);
				});

				/*$class.prop('disabled', false);*/
			},
			error: function() {
				alert("Failed to load classes");
			}
		});
	});

});

$(document).on("change", "#classDropdown", function() {

	var setclaid = $(this).val();
	var acadid = $(this).find(":selected").data("acadid");

	$("#setstunamedetails").html('<option value="">Select Student</option>');

	if (!setclaid || !acadid) return;

	$.ajax({
		url: "GetClassStudentDetails",
		type: "GET",
		data: {
			setclaid: setclaid,
			acadid: acadid
		},
		success: function(response) {
			$("#setstunamedetails").html(response);
		}
	});
});

/*$(document).on("change", "#setstunamedetails", function () {
	
	var studid = $(this).val();
	
	if (!studid) {
		$("#studentPhotoBox").hide();
		$("#get_details").hide();
		$("#studentPhoto").attr("src", "");
		$('#villagename').val();
		$('#pcontactno').val();
		$('#scontactno').val();
		return;
	}
	
	// This servlet returns: { photo: "photo.jpg", rollno: "1023" }
	$.getJSON("GetStudentInfo", { studid: studid }, function (res) {
	
		if (res.photo && res.rollno) {
	
			// Build URL for image servlet
			var imgUrl = "StudentImageDelivery"
				+ "?rollno=" + encodeURIComponent(res.rollno)   // folder name
				+ "&file="   + encodeURIComponent(res.photo);    // filename
						 // cache buster
			var villagename=res.villagename;
			var pcontactno=res.pcontactno;
			var scontactno=res.scontactno;
		    
			$("#studentPhotoBox").show();
			$("#get_details").show();
			$("#studentPhoto").attr("src", imgUrl);
			$('#villagename').val(villagename);
			$('#pcontactno').val(pcontactno);
			$('#scontactno').val(scontactno);
	
		} else {
			$("#studentPhotoBox").hide();
			$("#studentPhoto").attr("src", "");
			$("#get_details").hide();
			$('#villagename').val();
			$('#pcontactno').val();
			$('#scontactno').val();
		}
	})
    
	.fail(function () {
		console.error("Failed to load student photo info");
		$("#studentPhotoBox").hide();
		$("#get_details").hide();
		$('#villagename').val();
		$('#pcontactno').val();
		$('#scontactno').val();
	});
});*/

function applyOldStatusStyle() {
	let $status = $("#oldstatusvalue");
	let $oldstatus = $("#oldstatus");
	// reset styles
	$status.css({
		"color": "",
		"font-weight": ""
	});

	const value = $status.val();

	if (value === "pending") {
		$status.css({
			"color": "red",
			"font-weight": "bold"
		});
	} else if (value === "paid") {
		$status.css({
			"color": "green",
			"font-weight": "bold"
		});
	} else {
		$status.val("");
	}
}




function highlightIfInvalid() {
	$('#trpayableamt').each(function() {
		var val = ($(this).val() || '').trim();

		if (val.toLowerCase() === 'invalid') {
			$(this).addClass('highlight');
			$('#trpayableamt,#trfees,#concesamt').addClass('highlight');
		} else {
			//$(this).removeClass('highlight');
			$('#trpayableamt,#trfees,#concesamt').removeClass('highlight');
		}
	});
}


$(document).on("input", "#receivedamt", function() {
	validateReceivedAmount();
});

function validateReceivedAmount() {

	let payable = parseFloat($("#trpayableamt").val()) || 0;
	let received = parseFloat($("#receivedamt").val()) || 0;

	let $status = $("#presentstatus");

	// reset styles
	$status.css({
		"color": "",
		"font-weight": ""
	});

	if (received === payable && received > 0) {
		$status.val("Complete").css({
			"color": "green",
			"font-weight": "bold"
		});

	} else if (received > payable) {
		alert("Received amount cannot exceed Payable amount");
		$("#receivedamt").val("");
		$status.val("Invalid").css({
			"color": "red",
			"font-weight": "bold"
		});

	} else if (received < payable) {
		$status.val("Pending").css({
			"color": "red",
			"font-weight": "bold"
		});

	} else {
		$status.val("");
	}
}

function addstutransportfee() {

	let hiddencstutrafeeid = $('#hiddencstutrafeeid').val();
	let selectedText = $('#setstunamedetails').find("option:selected").text();
	let acadid = $('#acadid').val();
	var studid = $('#setstunamedetails').val();
	var claid = $('#classDropdown option:selected').data('claid');
	let setclaid = $('#classDropdown').val();
	let datevalue = $('#datevalue').val();
	let trfees = $('#trfees').val();
	let trpayamt = $('#trpayamt').val();
	let concesamt = $('#concesamt').val();
	let receivedamt = $('#receivedamt').val();

	if (parseFloat(receivedamt) === 0) {
		$('#receivedamt').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#classDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#classDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#setstunamedetails', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: trfees, id: '#trfees', msg: 'Reload the page and try again' },
		{ val: trpayamt, id: '#trpayamt', msg: 'Reload the page and try again' },
		{ val: concesamt, id: '#concesamt', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#receivedamt', msg: 'Enter Received amount' },
		{ val: hiddencstutrafeeid, id: '#hiddencstutrafeeid', msg: 'Reload the page and try again' },
		{ val: selectedText, id: '#setstunamedetails', msg: 'Select appropriate Student' }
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

			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#acadid, #classDropdown, #setstunamedetails,#datevalue, #trfees, #trpayamt,#concesamt, #receivedamt').removeClass('green-border');

	$.ajax({
		url: "AddTransportFee?acadid=" + acadid + "&selectedText=" + selectedText + "&setclaid=" + setclaid + "&claid=" + claid + "&studid=" + studid + "&datevalue=" + datevalue + "&trfees=" + trfees + "&trpayamt=" + trpayamt + "&concesamt=" + concesamt + "&receivedamt=" + receivedamt + "&hiddencstutrafeeid=" + hiddencstutrafeeid,
		// data: fd,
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

$(document).on("input", "#tureceived", function() {
	validateTuReceivedAmount();
});

function validateTuReceivedAmount() {

	let payable = parseFloat($("#tupayableamt").val()) || 0;
	let received = parseFloat($("#tureceived").val()) || 0;

	let balance = payable - received;

	let $status = $("#tustatus");
	let $balance = $("#tufeebalance");

	// reset styles
	$status.css({ "color": "", "font-weight": "" });

	// prevent negative balance
	if (received > payable) {
		alert("Received amount cannot exceed Payable amount");
		$("#tureceived").val("");
		$balance.val(payable.toFixed(2));
		$status.val("Invalid").css({
			"color": "red",
			"font-weight": "bold"
		});
		return;
	}

	// set balance
	$balance.val(balance.toFixed(2));

	if (received === 0) {
		$status.val("Pending").css({
			"color": "red",
			"font-weight": "bold"
		});

	} else if (received < payable) {
		$status.val("Pending").css({
			"color": "red",
			"font-weight": "bold"
		});

	} else if (received === payable) {
		$status.val("Complete").css({
			"color": "green",
			"font-weight": "bold"
		});

	} else {
		$status.val("");
	}
}


$(document)
	.off("click", "#btnGetTuitionFeeDetails")
	.on("click", "#btnGetTuitionFeeDetails", function() {

		const studid = $("#setstunamedetails").val();
		const acadid = $("#classDropdown").find(":selected").data("acadid");
		const setclaid = $("#classDropdown").val();

		$("#tuitionFeeModal").modal("show");

		loadTuitionFeeCategoryDetails(studid, acadid, setclaid);
	});

function loadTuitionFeeCategoryDetails(studid, acadid, setclaid) {

	$.ajax({
		url: "GetStudentTuitionFeeCategoryWiseDetails",
		type: "GET",
		dataType: "json",
		data: { studid, acadid, setclaid },

		success: function(response) {

			// CLEAR HERE (every response)
			$("#tuitionCategoryTable").empty();

			console.log("Tuition response:", response);

			if (!response || response.length === 0) {
				$("#tuitionCategoryTable").append(
					"<tr><td colspan='2'>No data</td></tr>"
				);
				return;
			}

			$("#tuitionGender").text(response[0].gender || "-");

			$.each(response, function(i, item) {
				$("#tuitionCategoryTable").append(
					"<tr>" +
					"<td>" + item.feecategory + "</td>" +
					"<td class='text-end'>" + item.tufeecategoryamount + "</td>" +
					"</tr>"
				);
			});
		}
	});
}

function addstutuitionfee() {

	let selectedText = $('#setstunamedetails').find("option:selected").text();
	let acadid = $('#acadid').val();
	var studid = $('#setstunamedetails').val();
	var claid = $('#classDropdown option:selected').data('claid');
	let setclaid = $('#classDropdown').val();
	let datevalue = $('#datevalue').val();
	let trfees = $('#tutotalfee').val();
	let trpayamt = $('#tupaidamount').val();
	let concesamt = $('#tufeeconcess').val();
	let receivedamt = $('#tureceived').val();

	if (parseFloat(receivedamt) === 0) {
		$('#tureceived').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#classDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#classDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#setstunamedetails', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: trfees, id: '#tutotalfee', msg: 'Reload the page and try again' },
		{ val: trpayamt, id: '#tupaidamount', msg: 'Reload the page and try again' },
		{ val: concesamt, id: '#tufeeconcess', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#tureceived', msg: 'Enter Received amount' },
		{ val: selectedText, id: '#setstunamedetails', msg: 'Select appropriate Student' }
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

			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#acadid, #classDropdown, #setstunamedetails,#datevalue, #tutotalfee, #tupaidamount,#tufeeconcess, #tureceived').removeClass('green-border');

	$.ajax({
		url: "AddTuitionFee?acadid=" + acadid + "&selectedText=" + selectedText + "&setclaid=" + setclaid + "&claid=" + claid + "&studid=" + studid + "&datevalue=" + datevalue + "&trfees=" + trfees + "&trpayamt=" + trpayamt + "&concesamt=" + concesamt + "&receivedamt=" + receivedamt,
		// data: fd,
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


$(document).ready(function() {
	$(document).off("click", "#typestudentfeepayment").on("click", "#typestudentfeepayment", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "addtypestudentfeepayment" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeAcademicFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});


$(function() {

	// When Academic Year is changed
	$(document).on('change', '.tacademicyearselection', function() {
		let statusvalue = "active";

		const acadId = $(acadid).val();




		// Reset dependent dropdown
		$('#classDropdown')
			.empty()
			.append('<option value="">Loading...</option>');

		if (!acadId) return;

		// AJAX → fetch dependent data
		$.ajax({
			url: 'GetAcademicClassesAjax',
			type: 'GET',
			dataType: 'json',
			data: {
				acadid: acadId,
				statusvalue: statusvalue
			},
			success: function(data) {

				const $class = $('#tclassDropdown');
				$class.empty()
					.append('<option value="">Select Class</option>');

				$.each(data, function(_, cls) {
					$class.append(
						`<option value="${cls.setclaid}"
                        data-claid="${cls.claid}" 
                        data-acadid="${cls.acadid}"  >
                            ${cls.academicyear}  --  ${cls.baseclassname}
                         </option>`
					);
				});

				/*$class.prop('disabled', false);*/
			},
			error: function() {
				alert("Failed to load classes");
			}
		});
	});

});

$(document).on("change", "#tclassDropdown", function() {

	var setclaid = $(this).val();
	var acadid = $(this).find(":selected").data("acadid");
	var claid = $(this).find(":selected").data("claid");
	$("#settypestunamedetails").html('<option value="">Select Student</option>');

	if (!setclaid || !acadid || !claid) return;
	$('#loader').show();

	$.ajax({
		url: "GetClassStudentDetails",
		type: "GET",
		data: {
			setclaid: setclaid,
			acadid: acadid
		},
		success: function(response) {
			$("#settypestunamedetails").html(response);

			// second ajax call (fee details)
			$.ajax({
				method: 'POST',
				url: "GetClaidbaseFeeDetails",
				data: {
					claid: claid,
					acadid: acadid
				},
				dataType: 'json',

				success: function(json) {

					$('#adfid').empty();
					$('#adfid').append('<option value="">Select Any One</option>');

					var info1 = json.data;

					$.each(info1, function(index, element) {

						$('#adfid').append(
							'<option value="' + element.adfid + '" data-comfeeid="' + element.comfeeid + '" data-code="' + element.commonfeecode + '">'
							+ element.commonfee +
							'</option>'
						);

					});
				},
				error: function() {
					alert("Error loading fee details");
				},

				complete: function() {
					$('#loader').hide();
				}

			});

		},

		error: function() {
			$('#loader').hide();
			alert("Error loading students");
		}

	});

});

$(document).on("change", "#settypestunamedetails", function() {

	let studid = $(this).val();
	let acadid = $('#tclassDropdown').find(":selected").data("acadid");
	let claid = $('#tclassDropdown').find(":selected").data("claid");
	let setclaid = $('#tclassDropdown').val();

	$('#totfee').val('');
	$('#cftotalpaid').val("");
	$('#cfbalance').val("");
	$('#cfoldstatus').val("");
	$('#stutypetotalfee').val("");
	$('#stutypetotalfeepaid').val("");
	$('#stutypeconcessionfee').val("");
	$('#stutypefeebalance').val("");
	$('#getnewstustatus').val("");
	$('#tureceived').val("");
	applyStatusColor();
	let transportpending = 'pending';
	let tuitionpending = 'pending';
	let amountstatus = 'pending';
	let amounttype = "transport_fee";
	let tuiamounttype = "tuition_fee";
	$("#ctxStudId").val(studid);
	$("#ctxAcadId").val(acadid);
	$("#ctxSetClaid").val(setclaid);
	$("#ctxClaid").val(claid);

	Promise.all([

		$.getJSON("GetStudentInfo", { studid })
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentInfo failed:", textStatus, errorThrown);//0
				console.error(jqXHR.responseText);
			}),
		$.getJSON("GetStudentTransportFeeDetails", { studid, acadid, setclaid })
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentTransportFeeDetails failed:", textStatus, errorThrown);//1
				console.error(jqXHR.responseText);
			}),
		$.getJSON("GetStudentPendingTransportFeeDetails", { studid, transportpending })
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentPendingTransportFeeDetails failed:", textStatus, errorThrown);//2
				console.error(jqXHR.responseText);
			}),
		$.getJSON("GetStudentTransactionHistoryDetails", { studid, acadid, amounttype })
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentPendingTransportFeeDetails failed:", textStatus, errorThrown);//3
				console.error(jqXHR.responseText);
			}),
		$.getJSON("GetStudentCurrentTuitionFeeDetails", { studid, acadid, setclaid })
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentCurrentTuitionFeeDetails failed:", textStatus, errorThrown);//4
				console.error(jqXHR.responseText);
			}),

		$.getJSON("GetStudentAllocationAmountDetails", { studid, acadid, tuiamounttype, setclaid, amountstatus })
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentAllocationAmountDetails failed:", textStatus, errorThrown);//5
				console.error(jqXHR.responseText);
			}),
		$.getJSON("GetStudentTuitionTransactionHistoryDetails", { studid, acadid, setclaid, tuiamounttype })//6
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentTuitionTransactionHistoryDetails failed:", textStatus, errorThrown);
				console.error(jqXHR.responseText);
			}),
		$.getJSON("GetStudentPastYearPendingTuitionFeeDetails", { studid, tuitionpending })//seven
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentPendingTuitionFeeDetails failed:", textStatus, errorThrown);//7
				console.error(jqXHR.responseText);
			}),

		$.getJSON("GetStudentCommonFeeHistoryDetails", { studid, acadid }) //eight
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentCommonFeeHistoryDetails failed:", textStatus, errorThrown);//8
				console.error(jqXHR.responseText);
			}),

		$.getJSON("GetStudentFeeDetailsInfo", { studid, acadid, setclaid }) //nine
			.fail(function(jqXHR, textStatus, errorThrown) {
				console.error("GetStudentFeeDetailsInfo failed:", textStatus, errorThrown);//9 for total fee and total paid info
				console.error(jqXHR.responseText);
			}),
	])
		.then(function(results) {
			var info = results[0];
			var currentvanfees = results[1];
			var vanpastpending = results[2];
			var pendingtransports = (Array.isArray(vanpastpending) && vanpastpending.length > 0)
				? vanpastpending[0]
				: null;
			var transporthistory = results[3];
			let $tbody = $("#transactionTable tbody");
			let $status = $("#transactionStatus");
			let statusValue = "";
			let totalAmount = 0;
			$tbody.empty();
			$status.text("");
			//check here
			var tuitioncategoryfees = results[4];

			let totalFee = parseFloat(tuitioncategoryfees.totalpayableamount || 0);
			let totalPaid = parseFloat(tuitioncategoryfees.totalpaidamount || 0);
			let concessionamount = parseFloat(tuitioncategoryfees.concessamt || 0);
			let balance = parseFloat(tuitioncategoryfees.totalfeebalance || 0);

			var tuitionCategoryRows = tuitioncategoryfees.categorySummary || [];

			let $tuitionCategoryBody = $("#tuitionCategoryTable tbody");
			$tuitionCategoryBody.empty();

			var adjustamountdetails = results[5];

			let $tbodyAdjustTuition = $("#allocationpending tbody");
			$tbodyAdjustTuition.empty();

			var tuitionfeehistory = results[6];

			var tuitionpendingfeehistory = results[7];//seven

			var commonfeehistory = results[8];//seven
			let $cftbody = $("#commonfeeTable tbody");
			let $cfstatus = $("#commonfeeTableStatus");
			let cfstatusValue = "";
			let cftotalAmount = 0;
			$cftbody.empty();
			$cfstatus.text("");

			var totalstufee = results[9];//nine

			// -------- SAFE STUDENT INFO --------
			$('#villagename').val(info && info.villagename ? info.villagename : "");
			$('#pcontactno').val(info && info.pcontactno ? info.pcontactno : "");
			$('#scontactno').val(info && info.scontactno ? info.scontactno : "");
			$('#dateofadmission').val(info && info.admissiondate ? info.admissiondate : "");

			// -------- SAFE PHOTO HANDLING --------
			var rollno = info.rollno || "";
			var photo = info.photo || "";

			highlightIfInvalid();
			validateReceivedAmount();
			applyOldStatusStyle();
			if (rollno !== "" && rollno !== "null") {
				$("#studentPhotoBox").show();
				$("#studentPhoto").attr(
					"src",
					"StudentImageDelivery?rollno=" +
					encodeURIComponent(rollno) +
					"&file=" +
					encodeURIComponent(photo)
				);
			} else {

				$("#studentPhotoBox").hide();
				$("#studentPhoto").attr("src", "img/antlogo.png");
				$("#get_details").hide();
				$('#villagename').val("");
				$('#pcontactno').val("");
				$('#scontactno').val("");
				$('#dateofadmission').val("");
			}

			// -------- SAFE current van fees INFO --------
			$('#trareaname').val(currentvanfees && currentvanfees.areaname ? currentvanfees.areaname : "");
			$('#trfees').val(currentvanfees && currentvanfees.transportfees ? currentvanfees.transportfees : "0.0");
			$('#trpayamt').val(currentvanfees && currentvanfees.paidamount ? currentvanfees.paidamount : "0.0");
			$('#concessstatus').val(currentvanfees && currentvanfees.concesstatus ? currentvanfees.concesstatus : "");
			$('#concesamt').val(currentvanfees && currentvanfees.concessionamount ? currentvanfees.concessionamount : "0.0");
			$('#trpayableamt').val(currentvanfees && currentvanfees.payableamount ? currentvanfees.payableamount : "0.0");
			$('#oldstatus').val(currentvanfees && currentvanfees.transportstatus ? currentvanfees.transportstatus : "");
			$('#hiddencstutrafeeid').val(currentvanfees && currentvanfees.cstutrafeeid ? currentvanfees.cstutrafeeid : "");

			//--------- past academy old van fees pending list------------
			$('#oldclass').val(pendingtransports && pendingtransports.baseclassname ? pendingtransports.baseclassname : "");
			$('#oldareaname').val(pendingtransports && pendingtransports.areaname ? pendingtransports.areaname : "");
			$('#oldtotalfee').val(pendingtransports && pendingtransports.fees ? pendingtransports.fees : "0.0");
			$('#oldconcess').val(pendingtransports && pendingtransports.concessamt ? pendingtransports.concessamt : "0.0");
			$('#oldpaidamount').val(pendingtransports && pendingtransports.paidamount ? pendingtransports.paidamount : "0.0");
			$('#oldstatusvalue').val(pendingtransports && pendingtransports.status ? pendingtransports.status : "");

			//--------- van payment history-----------

			if (!Array.isArray(transporthistory) || transporthistory.length === 0) {
				$tbody.append(
					"<tr><td colspan='3' class='text-center'>No records found</td></tr>"
				);
			} else {

				$.each(transporthistory, function(index, item) {

					let amount = parseFloat(item.receivedamount || 0);
					totalAmount += amount;

					statusValue = (item.status || "").toLowerCase();

					let bgColor = "";
					if (statusValue === "pending") {
						bgColor = "background-color:#f8d7da;";
					} else if (statusValue === "complete") {
						bgColor = "background-color:#d4edda;";
					}

					$tbody.append(
						"<tr style='" + bgColor + "'>" +
						"<td>" + (item.billdate || "-") + "</td>" +
						"<td style='text-align:right;'>Rs." + amount.toFixed(2) + "</td>" +
						"</tr>"
					);
				});

				let statusColor = "black";
				let statusText = (statusValue || "").toLowerCase();

				if (statusText === "pending") statusColor = "red";
				else if (statusText === "complete") statusColor = "green";

				$status.html(
					"Total Amount = <b>" + totalAmount.toFixed(2) + "</b>" +
					" &nbsp;&nbsp; | &nbsp;&nbsp; " +
					"<span style='color:" + statusColor + "; font-weight:bold;'>" +
					"Status = " + statusText +
					"</span>"
				);
			}

			//---------------current tuition fees details-----------

			$('#tutotalfee').val(totalFee.toFixed(2));
			$('#tupaidamount').val(totalPaid.toFixed(2));
			$('#tuconcessamount').val(concessionamount.toFixed(2));
			$('#tupayableamt').val(balance.toFixed(2));
			$('#tufeebalance').val(balance.toFixed(2));

			$('#tustatus').val(balance > 0 ? 'PENDING' : 'COMPLETE');
			if (!Array.isArray(tuitionCategoryRows) || tuitionCategoryRows.length === 0) {

				$tuitionCategoryBody.append(
					"<tr><td colspan='3' class='text-center'>No category data</td></tr>"
				);

			} else {

				$.each(tuitionCategoryRows, function(idx, feeRow) {

					let payableAmt = parseFloat(feeRow.payablefeeamount || 0);
					let paidAmt = parseFloat(feeRow.paidamount || 0);

					$tuitionCategoryBody.append(
						"<tr>" +
						"<td>" + (feeRow.feecategory || "-") + "</td>" +
						"<td style='text-align:right;'>Rs. " + payableAmt.toFixed(2) + "</td>" +
						"<td style='text-align:right;'>Rs. " + paidAmt.toFixed(2) + "</td>" +
						"</tr>"
					);
				});
			}

			//adjustment amount history    

			if (!Array.isArray(adjustamountdetails) || adjustamountdetails.length === 0) {
				$tbodyAdjustTuition.append(
					"<tr><td colspan='3' class='text-center'>No records found</td></tr>"
				);
			} else {

				$.each(adjustamountdetails, function(index, item) {


					$tbodyAdjustTuition.append(
						"<tr>" +
						"<td>" + (item.billdate || "-") + "</td>" +
						"<td style='text-align:right;'>Rs." + item.adjustamount + "</td>" +
						"</tr>"
					);
				});

			}

			// do lock on recived amount value
			toggleReceivedAmountLock();

			//tuition fee transaction history
			let $tbodyTuition = $("#transactiontuitionTable tbody");
			let $statusTuition = $("#gettransactionStatus");
			let statusValueTuition = "";
			let totalAmountTuition = 0;
			$tbodyTuition.empty();
			$statusTuition.text("");

			if (!Array.isArray(tuitionfeehistory) || tuitionfeehistory.length === 0) {
				$tbodyTuition.append(
					"<tr><td colspan='3' class='text-center'>No records found</td></tr>"
				);
			} else {

				$.each(tuitionfeehistory, function(index, item) {

					let amount = parseFloat(item.receivedamount || 0);
					totalAmountTuition += amount;

					statusValueTuition = (item.status || "").toLowerCase();

					let bgColor = "";
					if (statusValueTuition === "pending") {
						bgColor = "background-color:#f8d7da;";
					} else if (statusValueTuition === "complete") {
						bgColor = "background-color:#d4edda;";
					}

					$tbodyTuition.append(
						"<tr style='" + bgColor + "'>" +
						"<td>" + (item.billdate || "-") + "</td>" +
						"<td style='text-align:right;'>Rs." + amount.toFixed(2) + "</td>" +
						"</tr>"
					);
				});

				let statusColor = "black";
				let statusTextt = (statusValueTuition || "").toLowerCase();

				if (statusTextt === "pending") statusColor = "red";
				else if (statusTextt === "complete") statusColor = "green";

				$statusTuition.html(
					"Total Amount = <b>" + totalAmountTuition.toFixed(2) + "</b>" +
					" &nbsp;&nbsp; | &nbsp;&nbsp; " +
					"<span style='color:" + statusColor + "; font-weight:bold;'>" +
					"Status = " + statusTextt +
					"</span>"
				);
			}

			//tuition fee history pending old academic 
			var tuitionpendingtransports = (Array.isArray(tuitionpendingfeehistory) && tuitionpendingfeehistory.length > 0)
				? tuitionpendingfeehistory[0]
				: null; //seven

			$('#tuoldclass').val(tuitionpendingtransports && tuitionpendingtransports.displayname ? tuitionpendingtransports.displayname : "");
			$('#tuoldtotalfee').val(tuitionpendingtransports && tuitionpendingtransports.fees ? tuitionpendingtransports.fees : "0.0");
			// $('#tuoldconcess').val(tuitionpendingtransports && tuitionpendingtransports.concessamt ? tuitionpendingtransports.concessamt : "0.0");
			$('#tuoldpaidamount').val(tuitionpendingtransports && tuitionpendingtransports.paidamount ? tuitionpendingtransports.paidamount : "0.0");
			$('#tuoldstatusvalue').val(tuitionpendingtransports && tuitionpendingtransports.status ? tuitionpendingtransports.status : "");


			//common fee history
			if (!Array.isArray(commonfeehistory) || commonfeehistory.length === 0) {
				$cftbody.append(
					"<tr><td colspan='3' class='text-center'>No records found</td></tr>"
				);
			} else {

				$.each(commonfeehistory, function(index, item) {

					let cfamountvalue = parseFloat(item.paidamount || 0);
					cftotalAmount += cfamountvalue;

					cfstatusValue = (item.status || "").toLowerCase();

					let bgColor = "";
					if (cfstatusValue === "pending") {
						bgColor = "background-color:#f8d7da;";
					} else if (cfstatusValue === "complete") {
						bgColor = "background-color:#d4edda;";
					}

					$cftbody.append(
						"<tr style='" + bgColor + "'>" +
						"<td>" + (item.billdate || "-") + "</td>" +
						"<td>" + item.commonfee + "</td>" +
						"<td style='text-align:right;'>Rs." + cfamountvalue.toFixed(2) + "</td>" +
						"</tr>"
					);
				});

				let statusColor = "black";
				let statusText = (cfstatusValue || "").toLowerCase();

				if (statusText === "pending") statusColor = "red";
				else if (statusText === "complete") statusColor = "green";

				$cfstatus.html(
					"Total Amount = <b>" + cftotalAmount.toFixed(2) + "</b>" +
					" &nbsp;&nbsp; | &nbsp;&nbsp; " +
					"<span style='color:" + statusColor + "; font-weight:bold;'>" +
					"Status = " + statusText +
					"</span>"
				);
			}

			//total fees and concession fee history
			$('#stutypetotalfee').val(totalstufee && totalstufee.tottranstotal ? "Rs." + totalstufee.tottranstotal : "--");
			$('#stutypetotalfeepaid').val(totalstufee && totalstufee.tottranspaid ? "Rs." + totalstufee.tottranspaid : "--");
			$('#stutypeconcessionfee').val(totalstufee && totalstufee.totalconces ? "Rs." + totalstufee.totalconces : "--");
			$('#stutypefeebalance').val(totalstufee && totalstufee.transtotbalance ? "Rs." + totalstufee.transtotbalance : "--");
			$('#getnewstustatus').val(totalstufee && totalstufee.newstudenstatus ? totalstufee.newstudenstatus : "--");
			applyStudentStyle();
		})
		.catch(function(err) {
			console.error("One or more requests failed");

			console.error("REAL ERROR →", err);
			throw err;   // rethrow so browser shows exact line

			$("#studentPhotoBox").hide();
			$("#get_details").hide();
			$('#villagename').val("");
			$('#pcontactno').val("");
			$('#scontactno').val("");
			$('#trfees').val("");
			$('#concesamt').val("");
			$('#concessstatus').val("");
			$('#trpayamt').val("");
			$('#trpayableamt').val("");
			$('#stutypetotalfee').val("");
			$('#stutypetotalfeepaid').val("");
			$('#stutypeconcessionfee').val("");
			$('#stutypefeebalance').val("");
			$('#getnewstustatus').val("");

		});

});
function applyStudentStyle() {
	var status = $("#getnewstustatus").val();

	console.log("Status from UI:", status);

	if (status && status.trim().toUpperCase() === "NEW STUDENT") {
		//$('#commonfeecard').addClass('green-border');
		$("#commonfeecard").addClass("glow-card");
		$("#getnewstustatus").addClass("blink").css({
			"color": "red",
			"font-weight": "bold",
			"font-size": "25px"
		});
	} else {
		$('#commonfeecard').removeClass('green-border');
		$("#commonfeecard").removeClass("glow-card");
		$("#getnewstustatus").removeClass("blink")
			.css({
				"color": "blue",
				"font-weight": "bold",
				"font-size": "15px"
			});
	}
}
function addcurrentstutuitionfee() {
	applyStatusColor();
	let selectedText = $('#settypestunamedetails').find("option:selected").text();
	let acadid = $('#acadid').val();
	var studid = $('#settypestunamedetails').val();
	var claid = $('#tclassDropdown option:selected').data('claid');
	let setclaid = $('#tclassDropdown').val();
	let datevalue = $('#datevalue').val();
	let trfees = $('#tutotalfee').val();
	let trpayamt = $('#tupaidamount').val();
	let concesamt = $('#tuconcessamount').val();
	let receivedamt = $('#tureceived').val();

	if (parseFloat(receivedamt) === 0) {
		$('#tureceived').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#settypestunamedetails', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: trfees, id: '#tutotalfee', msg: 'Reload the page and try again' },
		{ val: trpayamt, id: '#tupaidamount', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#tureceived', msg: 'Enter Received amount' },
		{ val: selectedText, id: '#settypestunamedetails', msg: 'Select appropriate Student' }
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

			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#acadid, #tclassDropdown, #settypestunamedetails,#datevalue, #tutotalfee, #tupaidamount, #tureceived').removeClass('green-border');

	$.ajax({
		url: "AddTuitionFeeHistory?acadid=" + acadid + "&selectedText=" + selectedText + "&setclaid=" + setclaid + "&claid=" + claid + "&studid=" + studid + "&datevalue=" + datevalue + "&trfees=" + trfees + "&trpayamt=" + trpayamt + "&receivedamt=" + receivedamt,
		// data: fd,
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

$(document)
	.off("click", "#btnpaymentallocation")
	.on("click", "#btnpaymentallocation", function() {

		const studid = $("#settypestunamedetails").val();
		const acadid = $("#tclassDropdown").find(":selected").data("acadid");
		let claid = $('#tclassDropdown').find(":selected").data("claid");
		const setclaid = $("#tclassDropdown").val();

		$("#ctxStudId").val(studid);
		$("#ctxAcadId").val(acadid);
		$("#ctxSetClaid").val(setclaid);
		$("#ctxClaid").val(claid);

		const allocationstatus = "pending";
		$("#tuitionFeeModal").modal("show");

		loadTuitionFeeCategoryDetailsallocation(studid, acadid, setclaid, claid, allocationstatus);
	});

function loadTuitionFeeCategoryDetailsallocation(studid, acadid, setclaid, claid, allocationstatus) {

	$.ajax({
		url: "GetStudentCurrentTuitionCategoryWiseforAllocation",
		type: "GET",
		dataType: "json",
		data: { studid, acadid, setclaid, claid, allocationstatus },

		success: function(response) {

			$("#gettuitionCategoryTable").empty();
			$("#newfeecategory").empty().append("<option value=''>Select Any One</option>");
			$("#newtotalamount, #newpaidamount, #newadjustamut, #newstatus").val("");

			if (!response || response.length === 0) {
				$("#gettuitionCategoryTable").append(
					"<tr><td colspan='3'>No data</td></tr>"
				);
				$("#tuitionGender").text("-");
				$("#allocationamount").text("0.0");
				$("#stucategory").text("--");
				return;
			}

			$("#tuitionGender").text(response[0].gender || "-");
			$("#allocationamount").text(response[0].adjustamount || "0.0");
			$("#stucategory").text(response[0].studentcategory || "-");
			$.each(response, function(i, item) {

				$("#gettuitionCategoryTable").append(
					"<tr>" +
					"<td>" + item.feecategory + "</td>" +
					"<td class='text-end'>" + item.tufeecategoryamount + "</td>" +
					"<td class='text-end'>" + (item.paidamount || "0.0") + "</td>" +
					"</tr>"
				);

				$("#newfeecategory").append(
					"<option value='" + $('<div>').text(item.feecategory).html() + "' " +
					"data-total='" + item.tufeecategoryamount + "' " +
					"data-paid='" + item.paidamount + "'>" +
					item.feecategory +
					"</option>"
				);
			});
		}
	});
}


$(document).on("change", "#newfeecategory", function() {

	const selected = $(this).find(":selected");

	if (!selected.val()) {
		$("#newtotalamount, #newpaidamount, #newadjustamut, #newstatus").val("");
		$("#newadjustamut").prop("disabled", true);
		return;
	}

	const total = parseFloat(selected.data("total")) || 0;
	const paid = parseFloat(selected.data("paid")) || 0;

	$("#newtotalamount").val(total.toFixed(2));
	$("#newpaidamount").val(paid.toFixed(2));

	let status = (paid >= total && total > 0) ? "complete" : "pending";
	$("#newstatus").val(status);

	if (status === "complete") {
		$("#newadjustamut").prop("disabled", true).val("0.00");
	} else {
		$("#newadjustamut").prop("disabled", false);
	}
});


$(document).on("input", "#newadjustamut", function() {

	const allocation = parseFloat($("#allocationamount").text()) || 0;
	const total = parseFloat($("#newtotalamount").val()) || 0;
	const paid = parseFloat($("#newpaidamount").val()) || 0;

	const $status = $("#newstatus");
	let entered = parseFloat($(this).val()) || 0;

	// Remaining payable
	const remaining = Math.max(total - paid, 0);

	// Final allowed adjustment
	const maxAllowed = Math.min(allocation, remaining);

	/* ================= HARD STOP ================= */
	if (maxAllowed <= 0) {
		alert("No amount available to adjust.");
		$(this).val("0.00").prop("disabled", true);
		setStatus($status, "Pending", "red");
		return;
	}

	/* ================= ALLOCATION / REMAINING CHECK ================= */
	if (entered > maxAllowed) {
		alert("Adjust amount cannot exceed " + maxAllowed.toFixed(2));
		entered = maxAllowed;
		$(this).val(maxAllowed.toFixed(2));
	}

	/* ================= STATUS LOGIC ================= */
	const finalPaid = paid + entered;

	if (finalPaid === total && total > 0) {
		setStatus($status, "Complete", "green");
	}
	else if (finalPaid < total) {
		setStatus($status, "Pending", "red");
	}
	else {
		setStatus($status, "Invalid", "red");
	}
});

function setStatus($el, text, color) {
	$el.val(text).css({
		"color": color,
		"font-weight": "bold"
	});
}



function addreceivedamountadjustment() {

	let selectedText = $('#settypestunamedetails').find("option:selected").text();
	let acadid = $('#acadid').val();
	var studid = $('#settypestunamedetails').val();
	var claid = $('#tclassDropdown option:selected').data('claid');
	let setclaid = $('#tclassDropdown').val();
	//let datevalue=$('#datevalue').val();
	let feecategory = $('#newfeecategory').val();
	let adjustamt = $('#newadjustamut').val();
	let allocationamt = parseFloat($("#allocationamount").text()) || 0;
	applyStatusColor();
	let receivedamt = $('#adjustamt').val();

	if ((parseFloat(receivedamt) === 0) || (parseFloat(allocationamt) === 0)) {
		$('#newadjustamut').addClass('green-border');
		$('#allocationamount').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#settypestunamedetails', msg: 'Select appropriate Student' },
		//{ val: datevalue,         id: '#datevalue',  msg: 'Enter date' },
		{ val: feecategory, id: '#newfeecategory', msg: 'Select appropriate fee category' },
		{ val: adjustamt, id: '#newadjustamut', msg: 'Enter new Adjustment amount' },
		{ val: allocationamt, id: '#allocationamount', msg: 'Reload the page and try again' },
		{ val: selectedText, id: '#settypestunamedetails', msg: 'Select appropriate Student' }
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

			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#acadid, #tclassDropdown, #settypestunamedetails,#datevalue, #newfeecategory, #newadjustamut, #allocationamount').removeClass('green-border');

	$.ajax({
		url: "AddTuitionFeeAdjustment?acadid=" + acadid + "&selectedText=" + selectedText + "&setclaid=" + setclaid + "&claid=" + claid + "&studid=" + studid + "&feecategory=" + feecategory + "&adjustamt=" + adjustamt + "&allocationamt=" + allocationamt,
		// data: fd,
		type: "post",
		processData: false,
		contentType: false,
		beforeSend: function() {
			$('#loader').show();
		},
		success: function(data) {
			$('#loader').hide();

			$(".content-wrapper").html(data);
			$('#tuitionFeeModal').modal('hide');
			$('body').removeClass('modal-open');
			$('.modal-backdrop').remove();
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
}

function toggleReceivedAmountLock() {

	var hasData = false;

	$("#allocationpending tbody tr").each(function() {
		var rowText = $(this).text().toLowerCase().trim();

		// Detect real data row (not "no records found")
		if (rowText !== "" && !rowText.includes("no records")) {
			hasData = true;
			return false; // break loop
		}
	});

	if (hasData) {
		//  LOCK
		$("#tureceived")
			.prop("readonly", true)
			.css({
				"background-color": "#eee",
				"cursor": "not-allowed"
			});

		$("#receivedLockMsg").remove();
		$("#tureceived").after(
			"<small id='receivedLockMsg' class='text-danger'>" +
			"Values are present. Do adjust first, then accept." +
			"</small>"
		);

	} else {
		//  UNLOCK
		$("#tureceived")
			.prop("readonly", false)
			.css({
				"background-color": "",
				"cursor": ""
			});

		$("#receivedLockMsg").remove();
	}
}

function newaddstutransportfee() {

	let hiddencstutrafeeid = $('#hiddencstutrafeeid').val();
	let selectedText = $('#settypestunamedetails').find("option:selected").text();
	let acadid = $('#acadid').val();
	var studid = $('#settypestunamedetails').val();
	var claid = $('#tclassDropdown option:selected').data('claid');
	let setclaid = $('#tclassDropdown').val();
	let datevalue = $('#datevalue').val();
	let trfees = $('#trfees').val();
	let trpayamt = $('#trpayamt').val();
	let concesamt = $('#concesamt').val();
	let receivedamt = $('#receivedamt').val();

	if (parseFloat(receivedamt) === 0) {
		$('#receivedamt').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#settypestunamedetails', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: trfees, id: '#trfees', msg: 'Reload the page and try again' },
		{ val: trpayamt, id: '#trpayamt', msg: 'Reload the page and try again' },
		{ val: concesamt, id: '#concesamt', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#receivedamt', msg: 'Enter Received amount' },
		{ val: hiddencstutrafeeid, id: '#hiddencstutrafeeid', msg: 'Reload the page and try again' },
		{ val: selectedText, id: '#settypestunamedetails', msg: 'Select appropriate Student' }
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

			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#acadid, #tclassDropdown, #settypestunamedetails,#datevalue, #trfees, #trpayamt,#concesamt, #receivedamt').removeClass('green-border');

	$.ajax({
		url: "AddTransportFee?acadid=" + acadid + "&selectedText=" + selectedText + "&setclaid=" + setclaid + "&claid=" + claid + "&studid=" + studid + "&datevalue=" + datevalue + "&trfees=" + trfees + "&trpayamt=" + trpayamt + "&concesamt=" + concesamt + "&receivedamt=" + receivedamt + "&hiddencstutrafeeid=" + hiddencstutrafeeid,
		// data: fd,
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

function applyStatusColor() {

	$(".status-field").each(function() {

		let status = $(this).val();

		if (!status) return;

		status = status.toLowerCase().trim();

		if (status === "pending") {
			$(this).css({
				"background-color": "#f8d7da",
				"color": "red",
				"font-weight": "bold",
				"opacity": "1"
			});
		}
		else if (status === "complete") {
			$(this).css({
				"background-color": "#d4edda",
				"color": "green",
				"font-weight": "bold",
				"opacity": "1"
			});
		}

	});
}

$(document).ready(function() {
	$("#personaldetailsupdate").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentpersonaldetailsupdate" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openclassbasestudetails() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	var newSelectedName = select.options[select.selectedIndex].text;
	let acadid = selectedOption.getAttribute("data-acadid");
	let status = "current";
	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	}

	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "studentpersonaldetailsupdate",
			baseclassname: baseclassname,
			acadid: acadid,
			status: status,
			newSelectedName: newSelectedName
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}

function openupdatestudentpersonalacademic(value) {

	var depid = value;
	console.log("Clicked update village button. ID:", depid);
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestudentacademicdetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			//initializeStatusFieldBehavior();
			initializeVillageFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

$(document).ready(function() {
	let uempid = $("#ustaffidval").val();

	$("#academicstudentpersonalupdateform").validate({
		ignore: [],
		rules: {
			uaddate: {
				required: true,
			},
			uempname: {
				required: true,
				maxlength: 49
			},
			udob: {
				required: true,

			},
			ugendervalue: {
				required: true,
			},

			ufathername: {
				required: true,
				maxlength: 49
			},

			umothername: {
				required: true,
			},
			ufathernameedu: {
				required: true,
				maxlength: 49
			},

			ufatherocc: {
				required: true,
				maxlength: 49
			},
			umothernameedu: {
				required: true,
				maxlength: 49
			},
			umotherocc: {
				required: true,
				maxlength: 49
			},


			ureligion: { required: true, },
			ucommunity: { required: true, },
			ucaste: { required: true, maxlength: 49 },

			ublood:
			{
				required: true,
			},
			umobno: {
				required: true,
				maxlength: 10,
				digits: true
			},

			ualmobno: {
				required: true,
				maxlength: 10,
				digits: true
			},
			ucommadd: {
				required: true,
				maxlength: 199
			},
			upermaadd:
			{
				required: true,
				maxlength: 199
			},
			villid:
			{
				required: true
			},


			uaathar: {
				required: true,
				digits: true,
				maxlength: 12
			}



		},
		messages: {
			uaddate: {
				required: "select appropriate admission date",
			},
			uempname: {
				required: "Enter appropriate Student Name followed by initial",
				maxlength: "You crossed Maximum length"
			},

			ugendervalue: {
				required: "Select appropriate gender",
			},

			ufathername: {
				required: "Enter appropriate Student's Father name",
				maxlength: "You crossed maximum length"
			},

			umothername: {
				required: "Enter appropriate Student's Mother name",
			},

			ufathernameedu: {
				required: "Enter appropriate Student's Father education",
				maxlength: "You crossed maximum length"
			},

			ufatherocc: {
				required: "Enter appropriate Student's Father occupation",
				maxlength: "You crossed maximum length"
			},
			umothernameedu: {
				required: "Enter appropriate Student's Mother education",
				maxlength: "You crossed maximum length"
			},
			umotherocc: {
				required: "Enter appropriate Student's Mother occupation",
				maxlength: "You crossed maximum length"
			},

			ureligion: { required: "Enter appropriate religion", },
			ucommunity: { required: "Enter appropriate community", },
			ucaste: {
				required: "Enter appropriate caste or subcaste",
				maxlength: "You crossed maximum length(49)",
			},


			ublood:
			{
				required: "Select appropriate Student's blood group",
			},
			umobno: {
				required: "Enter mobile no",
				maxlength: "You crossed maximum length",
				digits: "Enter numbers only"
			},

			ualmobno: {
				required: "Enter alternate mobile no",
				maxlength: "you crossed maximum length",
				digits: "Enter numbers only"
			},
			ucommadd: {
				required: "Enter appropriate Communication address",
				maxlength: "You crossed maximum length"
			},
			upermaadd:
			{
				required: "Enter appropriate permanent address",
				maxlength: "You crossed maximum length"
			},

			uaathar: {
				required: "enter appropriate aadhaar no",
				digits: "Number only allowed",
				maxlength: "You crossed maximum length"
			}


		},
		submitHandler: function(form) {
			values = $(form).serialize();
			$.ajax({
				url: "UpdateStudentAcademicBasicDetails?uempidvalue=" + uempid,
				type: "post",
				data: values,
				success: function(data) {
					$(".content-wrapper").html(data);

					$(window).scrollTop(0);
				}
			});
		}
	});
});

$(document).ready(function() {
	$("#updatereceivedamt").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "updatereceivedamount" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function updatestudentreceivedfee(value) {

	var depid = value;


	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatesturecefeedetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);

			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});

}


function updatereceamtdetails() {
	let hiempidval = $(':hidden#hiddenstufeepayid').val();
	let amtrecdate = $('#amtrecdate').val();
	let stuamtrece = $('#stuamtrece').val();

	if (amtrecdate === 'null' || amtrecdate === '' || amtrecdate === null) {
		$('#amtrecdate').addClass('green-border');
		alert("Enter appropriate date");
	}
	else if (stuamtrece === 'null' || stuamtrece === '' || stuamtrece === null) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').addClass('green-border');
		alert("Enter Full bank name");
	}


	else if (hiempidval === 'null' || hiempidval === '' || hiempidval === null || hiempidval === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}
	else {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');

		dataString1 = "amtrecdate=" + amtrecdate + "&stuamtrece=" + stuamtrece + "&hiempidval=" + hiempidval;
		$.ajax({
			type: "POST",
			url: "UpdateStudentFeePaymentReceived",
			async: false,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updatevalue").attr("disabled", true);

				$('#contentupdate-modal').modal('hide');
				$('body').removeClass('modal-open');
				$('.modal-backdrop').remove();
				$(window).scrollTop(0);
				$('.content-wrapper').html(data);

			}
		});
	}
}

function removereceivedamount(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;

		$.ajax({
			url: "DeleteReceivedStuFeeAmt", // This targets your servlet
			type: "POST",
			data: {
				page: "updatereceivedamount", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}

$(document).ready(function() {
	$("#updateallocationamount").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "updateallotedamount" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function delallotedamount(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;

		$.ajax({
			url: "DeleteAdjustedStuFeeAmt", // This targets your servlet
			type: "POST",
			data: {
				page: "updateallotedamount", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}

$(document).ready(function() {
	$(document).off("click", "#accounttype").on("click", "#accounttype", function(e) {

		e.preventDefault();
		e.stopPropagation();
		$.ajax({
			url: "JSPFileHandler", type: "GET", async: false, data: { page: "accounttype" }, beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result)
			},

			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading student category page:", status, error, xhr.responseText);
				alert("Error loading student category content.");
			}
		});
	});
});

function addaccounttype() {
	let code = $('#acccode').val();
	let accounttype = $('#accounttypevalue').val();
	let description = $('#description').val();

	if (code === 'null' || code === '' || code === null || code === 0) {
		alert("Enter appropriate code details");
		$('#acccode').addClass('green-border');

		return false;
	}

	else if (accounttype === 'null' || accounttype === '' || accounttype === null || studentcategory === 0) {
		alert("Enter appropriate account type details");
		$('#accounttypevalue').addClass('green-border');
		$('#acccode').removeClass('green-border');

		return false;
	}
	else if (description === 'null' || description === '' || description === null) {
		alert("Enter appropriate description");
		$('#accounttypevalue').removeClass('green-border');
		$('#acccode').removeClass('green-border');
		$('#description').addClass('green-border');
		return false;
	}
	else {
		$('#accounttypevalue').removeClass('green-border');
		$('#acccode').removeClass('green-border');
		$('#description').removeClass('green-border');
		var dataString = "accountcode=" + code + "&accounttype=" + accounttype + "&description=" + description;
		$.ajax({
			type: "POST",
			url: "AddAccountsType",
			async: false,
			data: dataString,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});

	}
}


function openaccounttypeforedit(value) {

	var depid = value;

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updateaccounttypemodalcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div
		},
		success: function(data) {

			$('#loader').hide();
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			initializeStatusFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {

			$('#loader').hide();
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function updatestudentcategory() {
	let actyid = $("#hiddenid").val();
	let code = $('#uaccountcode').val();
	let accounttype = $("#uaccounttype").val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (code === 'null' || code === '' || code === null || code === 0) {
		$('#uaccountcode').addClass('green-border');
		alert("Enter appropriate Code");
	}

	else if (accounttype === 'null' || accounttype === '' || accounttype === null || accounttype === 0) {
		$('#uaccountcode').removeClass('green-border');
		$('#uaccounttype').addClass('green-border');
		alert("Enter appropriate type");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {
		$('#uaccountcode').removeClass('green-border');
		$('#uaccounttype').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {
		$('#uaccountcode').removeClass('green-border');
		$('#uaccounttype').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (actyid === 'null' || actyid === '' || actyid === null) {
		$('#uaccountcode').removeClass('green-border');
		$('#uaccounttype').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "code=" + code + "&actyid=" + actyid + "&accounttype=" + accounttype + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "UpdateAccountType",
			async: false,
			data: dataString1,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {

				$('#loader').hide();
				isFormValid1 = data;
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});
	}
}

function accounttypedelete(id) {

	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var value = id;

		$.ajax({
			url: "DeleteAccountType",
			type: "post",
			data: "values=" + value,
			async: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}

		});
	}
	return false;
}

function assignfeecategory() {

	$.ajax({
		url: "JSPFileHandler", // Target the new dispatcher servlet
		type: "GET", // Use GET for simply loading the page
		data: { page: "addfeecategoryintoaccounttype" }, // Tell the servlet which page to load
		success: function(result) {
			//initializeStatusFieldBehavior();
			$("#feecategorysetup").html(result);

		},
		error: function(xhr, status, error) {
			console.error("AJAX Error loading classes page:", status, error, xhr.responseText);
			alert("Error loading classes page content.");
		}
	});

}

function addsetfeecatetoacctype() {

	let feecatids = $("input[name='atvalue']:checked")
		.map(function() {
			return $(this).val();
		}).get();

	let acctypeid = $("input[name='acctypeid']:checked").val();

	if (feecatids.length === 0) {
		alert("Please select at least one fee category");
		return;
	}

	if (!acctypeid) {
		alert("Please select account type");
		return;
	}



	$.ajax({
		url: "AddAccTypeFeeCat",
		type: "POST",
		data: {
			feecatid: feecatids.join(","),  // multiple values
			actyid: acctypeid               // single value
		},
		success: function(response) {

			$('.content-wrapper').html(response);
		},
		error: function() {
			alert("Error while setting fee");
		}
	});
}

function deletetuitionfeesetup(id) {

	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var value = id;

		$.ajax({
			url: "DeleteAccountTypeSetup",
			type: "post",
			data: "values=" + value,
			async: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}

		});
	}
	return false;
}


$(document).ready(function() {
	$("#tuitionfeebill").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentreceivedamount" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function downloadReceipt(stufeepayid) {

	var xhr = new XMLHttpRequest();
	xhr.open("GET", "GenerateStudentReceipt?stufeepayid=" + stufeepayid, true);

	xhr.onreadystatechange = function() {

		if (xhr.readyState === 4 && xhr.status === 200) {

			var urls = JSON.parse(xhr.responseText);

			for (var i = 0; i < urls.length; i++) {
				window.open(urls[i], "_blank");
			}
		}
	};

	xhr.send();
}

$(document).ready(function() {
	$(document).off("click", "#admissionfee").on("click", "#admissionfee", function(e) {

		e.preventDefault();
		e.stopPropagation();
		$.ajax({
			url: "JSPFileHandler", type: "GET", async: false,
			data: { page: "admissionfee" }, beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result)
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading student category page:", status, error, xhr.responseText);
				alert("Error loading student category content.");
			}
		});
	});
});

function addadmissionfee() {

	let commonfee = $('#commonfee').val();
	let description = $('#description').val();

	if (commonfee === 'null' || commonfee === '' || commonfee === null || commonfee === 0) {
		alert("Enter appropriate common fee details");
		$('#commonfee').addClass('green-border');


		return false;
	}
	else if (description === 'null' || description === '' || description === null) {
		alert("Enter appropriate description");
		$('#commonfee').removeClass('green-border');

		$('#description').addClass('green-border');
		return false;
	}
	else {
		$('#commonfee').removeClass('green-border');

		$('#description').removeClass('green-border');
		var dataString = "commonfee=" + commonfee + "&description=" + description;
		$.ajax({
			type: "POST",
			url: "AddCommonFee",
			async: false,
			data: dataString,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});

	}
}


function opencommonfeeforedit(value) {

	var depid = value;

	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatecommonfeemodalcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div
		},
		success: function(data) {

			$('#loader').hide();
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);
			initializeStatusFieldBehavior();
			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {

			$('#loader').hide();
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});
}

function updatecommonfeecategory() {
	let adfid = $("#hiddenid").val();

	let commonfee = $("#ucommonfee").val();
	let sta1 = $("#statusField").val();
	let description1 = $("#udescription").val();

	if (accounttype === 'null' || accounttype === '' || accounttype === null || accounttype === 0) {

		$('#ucommonfee').addClass('green-border');
		alert("Enter appropriate type");
	}

	else if (description1 === 'null' || description1 === '' || description1 === null || description1 === 0) {

		$('#ucommonfee').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').addClass('green-border');
		alert("Enter valid description");
	}

	else if (sta1 === 'null' || sta1 === '' || sta1 === null || sta1 === 0) {

		$('#ucommonfee').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		$('#statusField').addClass('green-border');

		alert("Select appropriate Status");
	}

	else if (adfid === 'null' || adfid === '' || adfid === null) {

		$('#ucommonfee').removeClass('green-border');
		$('#statusField').removeClass('green-border');
		$('#udescription').removeClass('green-border');
		alert("Refresh the page and try again");
	}
	else {

		dataString1 = "adfid=" + adfid + "&commonfee=" + commonfee + "&description=" + description1 + "&depstatus=" + sta1;
		$.ajax({
			type: "POST",
			url: "UpdateCommonFee",
			async: false,
			data: dataString1,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {

				$('#loader').hide();
				isFormValid1 = data;
				$('.content-wrapper').html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}
		});
	}
}

function commonfeedelete(id) {

	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var value = id;

		$.ajax({
			url: "DeleteCommonFee",
			type: "post",
			data: "values=" + value,
			async: false,
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(data) {
				$('#loader').hide();
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();

				console.error("AJAX Error loading file:");
				alert("Error loading file.");
			}

		});
	}
	return false;
}


$(document).ready(function() {
	$(document).off("click", "#addcommonfeesetup").on("click", "#addcommonfeesetup", function(e) {

		e.preventDefault();
		e.stopPropagation();
		$.ajax({
			url: "JSPFileHandler", type: "GET", async: false,
			data: { page: "addcommonfeesetup" }, beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result)
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("AJAX Error loading student category page:", status, error, xhr.responseText);
				alert("Error loading student category content.");
			}
		});
	});
});

function addcommfeesetup() {

	let setclaids = [];
	let acadids = [];

	$("input[name='setclaid']:checked").each(function() {
		setclaids.push($(this).val());
		acadids.push($(this).data("acadid"));
	});

	let commfeeid = $("input[name='commfeeid']:checked").val();
	let feesvalue = $("#feesvalue").val();
	let actyid = $("input[name='actyid']:checked").val();

	if (setclaids.length === 0) {
		alert("Please select at least one class");
		return;
	}

	if (!commfeeid) {
		alert("Select appropriate fee type");
		return;
	}

	if (!actyid) {
		alert("Select appropriate account type");
		return;
	}

	if (!feesvalue || feesvalue <= 0) {
		alert("Enter valid fee amount");
		$('#feesvalue').addClass('green-border');
		return;
	} else {
		$('#feesvalue').removeClass('green-border');
	}



	$.ajax({
		url: "AddCommonFeeSetupintoClass",
		type: "POST",
		data: {
			setclaid: setclaids.join(","),
			acadid: acadids.join(","),
			commfeeid: commfeeid,
			feesvalue: feesvalue,
			actyid: actyid
		},
		success: function(response) {

			$('.content-wrapper').html(response);
		},
		error: function() {
			alert("Error while setting fee");
		}
	});
}

function deletecommonfeesetup(btn) {

	if (!confirm("Are you sure you want to delete this fee?")) {
		return false;
	}

	let $btn = $(btn);
	let $row = $btn.closest("tr");

	let comfeeid = $row.data("comfeeid") || $btn.data("id");

	if (!comfeeid) {
		alert("Missing fee record information");
		return false;
	}

	$.ajax({
		url: "DeleteCommonFeeSetup",
		type: "post",
		data: "comfeeid=" + comfeeid,
		async: false,
		beforeSend: function() {
			$('#loader').show(); // show loader div
		},
		success: function(data) {
			$('#loader').hide();
			$(".content-wrapper").html(data);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();

			console.error("AJAX Error loading file:");
			alert("Error loading file.");
		}
	});
	return false;
}

$(document).ready(function() {
	$(document).off("click", "#admissionfeecollect").on("click", "#admissionfeecollect", function(e) {

		//$("#villageortown").click(function(e){
		e.preventDefault(); // Prevent default link behavior
		//e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "admissionfeecollect" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeAcademicFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error loading page:", status, error, xhr.responseText);
				alert("Error loading content.");
			}
		});
	});
});

function addcommonfeecollection() {
	$('#totfee').val("");
	$('#cfreceivamt').val("");
	$('#balamt').val("");
	$('#status').val("");
	let acadid = $('#acadid').val();
	let claid = $('#baseclasname').val();
	let adfid = $('#adfid').val();

	if (!acadid || !claid || !adfid) {
		alert("Missing fee record information");
		return false;
	}

	$.ajax({
		method: 'GET',
		url: "GetStudentCommonFeeDetails",

		data: { acadid: acadid, claid: claid, adfid: adfid },
		success: function(json) {
			var info1 = json.data;
			console.log(info1);
			$.each(info1, function(index, element) {
				$('#totfee').val(element.totalamount);
			});
		},
		async: false,
		global: false,
		error: function() {
			$('#totfee').val('Error');
			$('#cfreceivamt').val("");
			$('#balamt').val("");
			$('#status').val("");
		}
	});
	return false;
}

$(document).ready(function() {

	$("#cfreceivamt").on("input", function() {

		let total = parseFloat($("#totfee").val()) || 0;
		let received = parseFloat($(this).val()) || 0;

		if (received > total) {
			alert("Received amount cannot exceed Total Fee");
			$(this).val(total);
			received = total;
		}

		let balance = total - received;
		$("#balamt").val(balance);

		/* STATUS LOGIC */

		if (received == 0) {
			$("#status").val("Pending");
			$("#status").css({
				"background-color": "red",
				"color": "white",
				"font-weight": "bold"
			});

		} else if (received < total) {

			$("#status").val("Pending");
			$("#status").css({
				"background-color": "red",
				"color": "white",
				"font-weight": "bold"
			});

		} else if (received == total) {

			$("#status").val("Complete");
			$("#status").css({
				"background-color": "green",
				"color": "white",
				"font-weight": "bold"
			});

		} else {

			$("#status").val("Invalid");
			$("#status").css({
				"background-color": "orange",
				"color": "black",
				"font-weight": "bold"
			});
		}

	});

});

function getcffeecollectiondetails() {
	let doaofadmission = $('#doaofadmission').val();
	let comfeeid = $('#adfid option:selected').data('comfeeid');
	let code = $('#adfid option:selected').data('code');
	let codetext = $('#adfid').find("option:selected").text();
	let acadid = $('#acadid').val();
	let getclaidvalue = $('#baseclasname').val();

	let edate = $('#edate').val();
	let stucate = $('#stucate').val();
	let gstucode = $('#gstucode').val();
	let stuname = $('#stuname').val();
	let fathername = $('#fathername').val();
	let getvillage = $('#getvillage').val();
	let empmob = $('#empmob').val();
	let adfid = $('#adfid').val();
	let totfee = $('#totfee').val();
	let cfreceivamt = $('#cfreceivamt').val();
	let stugender = $('#stugender').val();
	if (parseFloat(cfreceivamt) === 0) {
		$('#cfreceivamt').addClass('green-border');
		return false;
	}

	function isEmpty(v) {
		return v === undefined || v === null || v === '' || v === 'null';
	}

	// clear previous highlights
	$('.green-border').removeClass('green-border');

	// validation rules (easy to maintain)
	const checks = [
		{ val: doaofadmission, id: '#doaofadmission', msg: 'Select appropriate admission date' },
		{ val: acadid, id: '#acadid', msg: 'Select academic year' },
		{ val: getclaidvalue, id: '#baseclasname', msg: 'Select appropriate Class' },
		{ val: edate, id: '#edate', msg: 'Select appropriate Student date of birth' },
		{ val: stucate, id: '#stucate', msg: 'choose appropriate studen category' },
		{ val: gstucode, id: '#gstucode', msg: 'Reload the page and try again' },
		{ val: stuname, id: '#stuname', msg: 'Enter student name as aadhaar' },
		{ val: fathername, id: '#fathername', msg: 'Enter father name' },
		{ val: getvillage, id: '#getvillage', msg: 'Choose village name' },
		{ val: empmob, id: '#empmob', msg: 'Enter students contact no' },
		{ val: adfid, id: '#adfid', msg: 'Select appropriate fee type' },
		{ val: totfee, id: '#totfee', msg: 'Reload the page and try again or try again' },
		{ val: cfreceivamt, id: '#cfreceivamt', msg: 'Enter Received amount' },
		{ val: comfeeid, id: '#adfid', msg: 'Refresh the page and try again' },
		{ val: code, id: '#adfid', msg: 'Refresh the page and try again' },
		{ val: stugender, id: '#stugender', msg: 'Select appropriate gender' }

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

			return false; // stop validation here
		}
	}

	// === If validations pass ===
	$('#doaofadmission, #acadid , #claid ,#edate, #stucate, #gstucode,#stuname, #fathername,#getvillage,#empmob,#adfid,#totfee,#cfreceivamt').removeClass('green-border');

	$.ajax({
		url: "AddComFeeeCollDetails?doaofadmission=" + doaofadmission + "&acadid=" + acadid + "&getclaidvalue=" + getclaidvalue + "&edate=" + edate + "&stucate=" + stucate + "&gstucode=" + gstucode + "&stuname=" + stuname + "&fathername=" + fathername + "&getvillage=" + getvillage + "&empmob=" + empmob + "&adfid=" + adfid + "&totfee=" + totfee + "&cfreceivamt=" + cfreceivamt + "&comfeeid=" + comfeeid + "&code=" + code + "&codetext=" + codetext + "&stugender=" + stugender,
		// data: fd,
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

function getclassbasedcommfeedetails() {
	let claid = $('#baseclasname').val();
	let acadid = $('#acadid').val();
	$.ajax({
		method: 'POST',
		url: "GetClaidbaseFeeDetails",
		data: { claid: claid, acadid: acadid },
		dataType: 'json',

		beforeSend: function() {
			$('#loader').show();
		},

		success: function(json) {

			$('#loader').hide();

			var info1 = json.data;

			$('#adfid').empty();
			$('#adfid').append('<option value="">Select Any One</option>');

			$.each(info1, function(index, element) {

				$('#adfid').append(
					'<option value="' + element.adfid + '" data-comfeeid="' + element.comfeeid + '" data-code="' + element.commonfeecode + '">'
					+ element.commonfee +
					'</option>'
				);

			});
		},

		error: function() {
			$('#loader').hide();
			alert("Error loading data");
		}
	});
}



function addstucomfeecolldetails() {

	$('#totfee').val('');
	$('#cftotalpaid').val("");
	$('#cfbalance').val("");
	$('#cfoldstatus').val("");


	let acadid = $('#acadid').val();
	let claid = $('#tclassDropdown option:selected').data('claid');
	let adfid = $('#adfid').val();
	let comfeeid = $('#adfid option:selected').data('comfeeid');
	let studid = $('#settypestunamedetails').val();
	let getadmissionstatus = "pending";
	if (!studid || !acadid || !claid || !adfid || !comfeeid) {
		alert("Missing fee record information");
		return false;
	}

	$.ajax({
		method: 'GET',
		url: "GetStuComFeeDePaidInfo",
		data: {
			studid: studid,
			acadid: acadid,
			claid: claid,
			adfid: adfid,
			comfeeid: comfeeid,
			getadmissionstatus: getadmissionstatus
		},

		success: function(json) {

			$('#totfee').val(json.cftotalamt);
			$('#cftotalpaid').val(json.cftotalpaid);

		},

		error: function() {
			$('#totfee').val('Error');
			$('#cftotalpaid').val("");

		}
	});

	return false;
}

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
		{ val: acadid, id: '#acadid', msg: 'Select appropriate ACADEMIC YEAR' },
		{ val: setclaid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: claid, id: '#tclassDropdown', msg: 'Select appropriate Class' },
		{ val: studid, id: '#settypestunamedetails', msg: 'Select appropriate Student' },
		{ val: datevalue, id: '#datevalue', msg: 'Enter date' },
		{ val: totfee, id: '#totfee', msg: 'Enter Total fee' },
		{ val: adfid, id: '#adfid', msg: 'Select the appropriate fee category' },
		{ val: comfeeid, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: code, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: codetext, id: '#adfid', msg: 'Reload the page and try again' },
		{ val: receivedamt, id: '#pcfreceivamt', msg: 'Enter Received amount' },

		{ val: selectedText, id: '#settypestunamedetails', msg: 'Select appropriate Student' }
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

$(document).ready(function() {

	$("#pcfreceivamt").on("input", function() {

		let total = parseFloat($("#totfee").val()) || 0;
		let alreadyPaid = parseFloat($("#cftotalpaid").val()) || 0;
		let received = parseFloat($(this).val()) || 0;

		let newPaid = alreadyPaid + received;

		if (newPaid > total) {

			let allowed = total - alreadyPaid;

			alert("Received amount cannot exceed remaining balance");

			$(this).val(allowed > 0 ? allowed : 0);
			received = allowed;
			newPaid = alreadyPaid + received;
		}

		let balance = total - newPaid;

		$("#cfbalance").val(balance);

		/* STATUS LOGIC */

		if (newPaid === 0) {

			$("#cfoldstatus").val("Pending").css({
				"background-color": "red",
				"color": "white",
				"font-weight": "bold"
			});

		}
		else if (newPaid < total) {

			$("#cfoldstatus").val("Partial").css({
				"background-color": "orange",
				"color": "white",
				"font-weight": "bold"
			});

		}
		else if (newPaid >= total) {
			$("#cfoldstatus").val("Complete").css({
				"background-color": "green",
				"color": "white",
				"font-weight": "bold"
			});
		}
	});
});

$(document).ready(function() {
	$("#updatecfreceivedamt").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "updatecfreceivedamount" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function updatestucomfee(value) {

	var depid = value;


	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestucommfeerecedetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);

			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});

}

function updatecomfeeamountdetails() {
	let hiempidval = $(':hidden#hiddencbgid').val();
	let amtrecdate = $('#amtrecdate').val();
	let stuamtrece = $('#stuamtrece').val();
	let comfeeid = $(':hidden#hiddencomfeeid').val();
	let stufeepayid = $(':hidden#hiddenstufeepayid').val();
	let totalamount = $('#totamount').val();

	if (amtrecdate === 'null' || amtrecdate === '' || amtrecdate === null) {
		$('#amtrecdate').addClass('green-border');
		alert("Enter appropriate date");
	}
	else if (stuamtrece === 'null' || stuamtrece === '' || stuamtrece === null) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').addClass('green-border');
		alert("Enter Full amount received");
	}


	else if (hiempidval === 'null' || hiempidval === '' || hiempidval === null || hiempidval === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}
	else if (comfeeid === 'null' || comfeeid === '' || comfeeid === null || comfeeid === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}

	else if (stufeepayid === 'null' || stufeepayid === '' || stufeepayid === null || stufeepayid === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}
	else if (totalamount === 'null' || totalamount === '' || totalamount === null || totalamount === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}
	else {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');

		dataString1 = "amtrecdate=" + amtrecdate + "&stuamtrece=" + stuamtrece + "&hiempidval=" + hiempidval + "&totalamount=" + totalamount + "&stufeepayid=" + stufeepayid + "&comfeeid=" + comfeeid;
		$.ajax({
			type: "POST",
			url: "UpdateStudentCommonFeePaymentReceived",
			async: false,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updatevalue").attr("disabled", true);

				$('#contentupdate-modal').modal('hide');
				$('body').removeClass('modal-open');
				$('.modal-backdrop').remove();
				$(window).scrollTop(0);
				$('.content-wrapper').html(data);

			}
		});
	}
}


function removecomfeestuamount(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;

		$.ajax({
			url: "DeleteCommonStuFeeAmt", // This targets your servlet
			type: "POST",
			data: {
				page: "updatecfreceivedamount", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}

$(document).ready(function() {
	$("#comfeebillprint").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentcomfeerecedetails" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function downloadcommonfeereceipt(stufeepayid) {

	var xhr = new XMLHttpRequest();
	xhr.open("GET", "GenerateStudentComFeeReceipt?stufeepayid=" + stufeepayid, true);

	xhr.onreadystatechange = function() {

		if (xhr.readyState === 4 && xhr.status === 200) {

			var urls = JSON.parse(xhr.responseText);

			for (var i = 0; i < urls.length; i++) {
				window.open(urls[i], "_blank");
			}
		}
	};

	xhr.send();
}


$(document).on("change", "#conceclassnamelist", function() {
	var setclaid = $(this).val();
	var acadid = $(this).find(":selected").data("acadid");
	$("#totalfee").val("");
	$("#paidfee").val("");
	$("#appliedstatus").val("");
	$("#confsetstuname").html('<option value="">Select Student</option>');

	if (!setclaid || !acadid) return;
	$('#loader').show();

	$.ajax({
		url: "GetClassStudentDetails",
		type: "GET",
		data: {
			setclaid: setclaid,
			acadid: acadid
		},
		success: function(response) {
			$('#loader').hide();
			$("#confsetstuname").html(response);
		},

		error: function() {
			$('#loader').hide();
			alert("Error loading students");
		}
	});
});


$(document).on("change", "#confsetstuname", function() {

	var studid = $('#confsetstuname').val();

	if (!studid) return;

	$('#loader').show();

	$.ajax({
		url: "GetStudentInfo",
		type: "GET",
		dataType: "json", //  important
		data: {
			studid: studid
		},
		success: function(response) {

			$('#loader').hide();

			// assign response appropriately
			var rollno = response.rollno || "";
			var photo = response.photo || "";

			if (rollno !== "" && rollno !== "null") {

				$("#studentPhotoBox").show();

				$("#studentPhoto").attr(
					"src",
					"StudentImageDelivery?rollno=" +
					encodeURIComponent(rollno) +
					"&file=" +
					encodeURIComponent(photo)
				);

			} else {
				$("#studentPhotoBox").hide();
			}
		},
		error: function() {
			$('#loader').hide();
			alert("Error loading students");
		}
	});

});

$(document).on("change", "#concessionfor", function() {

	let setclaid = $('#conceclassnamelist').val();
	let acadid = $('#conceclassnamelist option:selected').data('acadid');
	let studid = $('#confsetstuname').val();
	let typecheck = $('#concessionfor').val();
	$("#totalfee").val("");
	$("#paidfee").val("");
	$("#appliedstatus").val("");
	if (!typecheck) return;

	$('#loader').show();

	if (typecheck === "tuition_fee") {
		$.ajax({
			url: "GetStudentFeeDetailsInfo",
			type: "GET",
			dataType: "json", //  important
			data: {
				studid: studid,
				acadid: acadid,
				setclaid: setclaid
			},
			success: function(response) {

				$('#loader').hide();

				// assign response appropriately
				var totalfeeamount = response.totalfeeamt || "0.0";
				var totalpaidamount = response.totalpaidamt || "0.0";
				var totalconcessionamt = response.totalconces || "0.0";

				if (totalfeeamount !== "" && totalfeeamount !== "null") {

					$("#totalfee").val(totalfeeamount);
					$("#paidfee").val(totalpaidamount);
					$("#appliedstatus").val(totalconcessionamt);



				} else {
					$("#totalfee").val("0.0");
					$("#paidfee").val("0.0");
					$("#appliedstatus").val("0.0");
				}
			},
			error: function() {
				$('#loader').hide();
				alert("Error loading students");
			}
		});
	}
	else {
		alert("check the appropriate fee type");
		return false;
	}

});


function deleteconcessfeesetup(id) {

	if (confirm("Are you sure?, Do you want to delete this fee?")) {
		var value = id;

		$.ajax({
			url: "DeleteConcessionFee",
			type: "post",
			data: "values=" + value,
			async: false,
			success: function(data) {
				$(".content-wrapper").html(data);
			}

		});
	}
	return false;
}


$(document).ready(function() {

	$("#concessfee").on("input", function() {

		let total = parseFloat($("#totalfee").val()) || 0;
		let paid = parseFloat($("#paidfee").val()) || 0;
		let oldConcess = parseFloat($("#appliedstatus").val()) || 0;
		let entered = parseFloat($(this).val()) || 0;

		let allowed = total - (paid + oldConcess);

		if (entered > allowed) {

			// show message
			$("#errorMsg").text("Max allowed concession: ₹ " + allowed);

			// reset value
			$(this).val(allowed > 0 ? allowed : 0);

		} else {
			$("#errorMsg").text("");
		}
	});

});

$(document).ready(function() {
	$("#updatevanfeeamt").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "updatevanreceivedamount" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function updatestudentvanreceivedfee(value) {

	var depid = value;

	alert(depid);
	$.ajax({
		url: "UpdateAcademicFileHandler", // This targets your servlet
		type: "POST",
		data: {
			page: "updatestuvanfeedetailsmodelcontent", // This tells the servlet which content you need
			upacaid: depid        // This passes the ID of the academic year to update
		},
		success: function(data) {
			// This injects the HTML fragment returned by JSPFileHandler into your modal's body
			$("#contentupdatebody").html(data);

			$('#contentupdate-modal').modal('show'); // Then shows the modal
		},
		error: function(xhr, status, error) {
			console.error("AJAX Error:", error);
			alert("Could not load form.");
		}
	});

}

function updatevanreceamtdetails() {
	let hiddenid = $(':hidden#hiddenid').val();
	let hiempidval = $(':hidden#hiddenstufeepayid').val();
	let amtrecdate = $('#amtrecdate').val();
	let stuamtrece = $('#stuamtrece').val();

	if (amtrecdate === 'null' || amtrecdate === '' || amtrecdate === null) {
		$('#amtrecdate').addClass('green-border');
		alert("Enter appropriate date");
	}
	else if (stuamtrece === 'null' || stuamtrece === '' || stuamtrece === null) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').addClass('green-border');
		alert("Enter Full bank name");
	}


	else if (hiempidval === 'null' || hiempidval === '' || hiempidval === null || hiempidval === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}
	else if (hiddenid === 'null' || hiddenid === '' || hiddenid === null || hiddenid === 0) {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');


		alert("Refresh the whole page and try again");
	}
	else {
		$('#amtrecdate').removeClass('green-border');
		$('#stuamtrece').removeClass('green-border');

		dataString1 = "amtrecdate=" + amtrecdate + "&stuamtrece=" + stuamtrece + "&hiempidval=" + hiempidval + "&hiddenid=" + hiddenid;
		$.ajax({
			type: "POST",
			url: "UpdateReceivedTransportFee",
			async: false,
			data: dataString1,
			success: function(data) {
				isFormValid1 = data;
				$("#updatevalue").attr("disabled", true);

				$('#contentupdate-modal').modal('hide');
				$('body').removeClass('modal-open');
				$('.modal-backdrop').remove();
				$(window).scrollTop(0);
				$('.content-wrapper').html(data);

			}
		});
	}
}


function removevanreceivedamount(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;

		$.ajax({
			url: "DeleteVanReceivedStuFeeAmt", // This targets your servlet
			type: "POST",
			data: {
				page: "updatereceivedamount", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}

$(document).ready(function() {
	$("#vanbillprint").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentvanfeereceiptdetails" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function downloadvanfeereceipt(stufeepayid) {

	var xhr = new XMLHttpRequest();
	xhr.open("GET", "GenerateStudentVanFeeReceipt?stufeepayid=" + stufeepayid, true);

	xhr.onreadystatechange = function() {

		if (xhr.readyState === 4 && xhr.status === 200) {

			var urls = JSON.parse(xhr.responseText);

			for (var i = 0; i < urls.length; i++) {
				window.open(urls[i], "_blank");
			}
		}
	};

	xhr.send();
}

$(document).ready(function() {
	$("#setpennoforstudent").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "addpennointoclassstudents" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function openclassbasedstuonpen() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	var newSelectedName = select.options[select.selectedIndex].text;
	let acadid = selectedOption.getAttribute("data-acadid");
	let status = "current";
	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	}

	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "addpennointoclassstudents",
			baseclassname: baseclassname,
			acadid: acadid,
			status: status,
			newSelectedName: newSelectedName
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}

//bulk pen no added
//Real-time validation (checked rows only)
window.validatepenInputs = function() {
	let valid = true;
	let emisLengthRef = -1;

	document.querySelectorAll(".stucheckboxpenid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let input = row.querySelector("input[name='studentpenno']");

		input.classList.remove("red-border12", "green-border12");
		let val = input.value.trim();

		if (val === "") {
			valid = false;
		} else {
			if (emisLengthRef === -1) emisLengthRef = val.length;
			else if (val.length !== emisLengthRef) valid = false;
		}
	});

	// Apply red/green border
	document.querySelectorAll(".stucheckboxpenid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let input = row.querySelector("input[name='studentpenno']");
		let val = input.value.trim();

		if (val === "" || (emisLengthRef !== -1 && val.length !== emisLengthRef)) {
			input.classList.add("red-border12");
		} else {
			input.classList.add("green-border12");
		}
	});

	return valid;
};

//Attach real-time validation on typing
document.addEventListener("input", function(e) {
	if (e.target && e.target.name === "studentpenno") {
		let row = e.target.closest("tr");
		if (row && row.querySelector(".stucheckboxpenid:checked")) {
			validatepenInputs();
		}
	}
});

//Submit handler
window.addpenno = function() {
	let mappedData = [];

	// Collect selected rows
	document.querySelectorAll(".stucheckboxpenid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let emisInput = row.querySelector("input[name='studentpenno']");
		let emisVal = emisInput ? emisInput.value.trim() : "";
		if (emisVal !== "") {
			mappedData.push({ studentId: cb.value, emisNo: emisVal });
		}
	});

	if (mappedData.length === 0) {
		alert("Please select at least one student with PEN No.");
		return false;
	}

	if (!validatepenInputs()) {
		alert("Please ensure all selected students have PEN No filled and of the same length.");
		let firstInvalid = document.querySelector("input[name='studentpenno'].red-border12");
		if (firstInvalid) firstInvalid.focus();
		return false;
	}

	//  Build appropriate payload for servlet
	let payload = {};
	mappedData.forEach((item, idx) => {
		payload[`mapped[${idx}][studentId]`] = item.studentId;
		payload[`mapped[${idx}][penNo]`] = item.emisNo;
	});



	$.ajax({
		url: "AddStudentPENNo",
		type: "post",
		data: payload,
		traditional: true, // ensures appropriate array serialization
		beforeSend: function() {
			$('#loader').show();
			$("button").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
};

$(document).ready(function() {
	$("#updatestudentpenno").unbind("click").click(function(e) {
		e.preventDefault();
		e.stopPropagation();

		$.ajax({
			url: "JSPFileHandler",
			type: "GET",
			data: { page: "studentpennoupdation" },
			beforeSend: function() {
				$('#loader').show(); // show loader div
			},
			success: function(result) {
				$('#loader').hide();
				$(".content-wrapper").html(result);
			},
			error: function(xhr, status, error) {
				$('#loader').hide();
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});


function openclassbasedstupenno() {
	let baseclassname = $('#baseclassname').val();
	var select = document.getElementById("baseclassname");
	var selectedOption = select.options[select.selectedIndex];
	var newSelectedName = select.options[select.selectedIndex].text;
	let acadid = selectedOption.getAttribute("data-acadid");
	let status = "current";

	if (baseclassname === 'null' || baseclassname === '' || baseclassname === null || baseclassname === 0) {
		alert("Select appropriate class name");
		$('#baseclassname').addClass('green-border');
		return false;
	}

	$.ajax({
		url: "JSPFileHandler",
		type: "GET",
		data: {
			page: "studentpennoupdation",
			baseclassname: baseclassname,
			acadid: acadid,
			status: status,
			newSelectedName: newSelectedName
		},
		beforeSend: function() {
			$('#loader').show(); // show loader div

		},
		success: function(result) {
			$('#loader').hide();
			$(".content-wrapper").html(result);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			console.error("Error loading page:", status, error, xhr.responseText);
			alert("Error loading page.");
		}
	});
}

window.updatepennodetails = function() {
	let mappedData = [];

	// Collect selected rows
	document.querySelectorAll(".stucheckboxid:checked").forEach(cb => {
		let row = cb.closest("tr");
		let emisInput = row.querySelector("input[name='studentemisno']");
		let emisVal = emisInput ? emisInput.value.trim() : "";
		if (emisVal !== "") {
			mappedData.push({ studentId: cb.value, emisNo: emisVal });
		}
	});

	if (mappedData.length === 0) {
		alert("Please select at least one student with PEN No.");
		return false;
	}

	if (!validateEmisInputs()) {
		alert("Please ensure all selected students have PEN No filled and of the same length.");
		let firstInvalid = document.querySelector("input[name='studentemisno'].red-border12");
		if (firstInvalid) firstInvalid.focus();
		return false;
	}

	//  Build appropriate payload for servlet
	let payload = {};
	mappedData.forEach((item, idx) => {
		payload[`mapped[${idx}][studentId]`] = item.studentId;
		payload[`mapped[${idx}][emisNo]`] = item.emisNo;
	});

	console.log("Final payload:", payload); // Debug

	$.ajax({
		url: "UpdateStudentPENNo",
		type: "post",
		data: payload,
		traditional: true, // ensures appropriate array serialization
		beforeSend: function() {
			$('#loader').show();
			$("button").prop("disabled", true);
		},
		success: function(data) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			$(".content-wrapper").html(data);
			$(window).scrollTop(0);
		},
		error: function(xhr, status, error) {
			$('#loader').hide();
			$("button").prop("disabled", false);
			console.error("AJAX Error loading file:", error);
			alert("Error loading file.");
		}
	});
};

function removepenno(value) {
	if (confirm("Are you sure?, Do you want to delete this item?")) {
		var depid = value;
		console.log("Clicked update village button. ID:", depid);
		$.ajax({
			url: "UpdatePenNoDeleteStudent", // This targets your servlet
			type: "POST",
			data: {
				page: "studentpennoupdation", // This tells the servlet which content you need
				upacaid: depid        // This passes the ID of the academic year to update
			},
			success: function(data) {
				// This injects the HTML fragment returned by JSPFileHandler into your modal's body
				$(".content-wrapper").html(data);
			},
			error: function(xhr, status, error) {
				console.error("AJAX Error:", error);
				alert("Could not load form.");
			}
		});
	}
}

$(document).ready(function() {
	$(document).off("click", "#stutuitionfeereport").on("click", "#stutuitionfeereport", function(e) {

		e.preventDefault(); // Prevent default link behavior

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "studentfeereport" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function downtuidatewre() {
	let startdate = $('#statdate').val();
	let enddate = $('#endatdate').val();
	if (startdate === 'null' || startdate === '' || startdate === null || startdate === 0) {
		alert("Select appropriate date");
		$('#statdate').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#statdate').offset().top
		}, 800);
		return false;
	}
	else if (enddate === 'null' || enddate === '' || enddate === null || enddate === 0) {
		alert("Select appropriate date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		$('html, body').animate({
			scrollTop: $('#endatdate').offset().top
		}, 800);
		return false;
	}
	else {
		$('#endatdate').removeClass('green-border');
		$('#statdate').removeClass('green-border');

		var xhr = new XMLHttpRequest();
		xhr.open("GET", "GenerateStuTuiFeRepo?startdate=" + startdate + "&enddate=" + enddate);

		xhr.onreadystatechange = function() {

			if (xhr.readyState === 4 && xhr.status === 200) {

				var urls = JSON.parse(xhr.responseText);

				for (var i = 0; i < urls.length; i++) {
					window.open(urls[i], "_blank");
				}
			}
		};

		xhr.send();
	}
}

function admitstudetails() {

	let acadid = $('#acadid').val();

	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate academic year");
		$('#acadid').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#acadid').offset().top
		}, 800);
		return false;
	}
	else {



		$('#acadid').removeClass('green-border');

		$.ajax({
			url: "GenerateNewStuDetailRepo?acadid=" + acadid, // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			async: true,
			success: function(result) {

				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("AJAX Error page:", status, error, xhr.responseText);
				alert("Error loading file.");
			}
		});

	}

}

$(document).ready(function() {
	$(document).off("click", "#newadmitstud").on("click", "#newadmitstud", function(e) {

		e.preventDefault(); // Prevent default link behavior

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "admitsturep" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function alladmitstudetails() {

	let acadid = $('#acadid').val();
	let status = 'allotted';
	if (acadid === 'null' || acadid === '' || acadid === null || acadid === 0) {
		alert("Select appropriate academic year");
		$('#acadid').addClass('green-border');
		$('html, body').animate({
			scrollTop: $('#acadid').offset().top
		}, 800);
		return false;
	}
	else {

		$('#acadid').removeClass('green-border');

		$.ajax({
			url: "AllNewlyAdmitedStuDets?acadid=" + acadid + "&stustatus=" + status,
			method: "GET",
			xhrFields: {
				responseType: 'blob'
			},
			success: function(data) {
				const url = window.URL.createObjectURL(data);
				const a = document.createElement('a');
				a.href = url;
				a.download = "students.xlsx";
				a.click();
				window.URL.revokeObjectURL(url);
			}
		});

	}

}

function downclawtuidatewre() {

	let startdate = $('#statdate').val();
	let enddate = $('#endatdate').val();
	let setclaid = $('#baseclasslist').val();
	let claid = $('#baseclasslist option:selected').data('id');

	if (!startdate || startdate === 'null') {
		alert("Select appropriate start date");
		$('#statdate').addClass('green-border');
		$('#endatdate').removeClass('green-border');
		return false;
	}

	if (!enddate || enddate === 'null') {
		alert("Select appropriate end date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		return false;
	}

	$('#statdate, #endatdate').removeClass('green-border');

	$.ajax({
		url: "GenerateClassWiseStuTuiFeRepo",
		type: "GET",
		dataType: "json",
		data: {
			startdate: startdate,
			enddate: enddate,
			setclaid: setclaid,
			claid: claid
		},

		success: function(response) {

			if (response && response.length > 0) {

				// same tab download / open
				window.location.href = response[0];

			} else {
				alert("No PDF generated.");
			}
		},

		error: function() {
			alert("Failed to generate report.");
		}
	});
}

function downclawvanfeedatewre() {

	let startdate = $('#statdate').val();
	let enddate = $('#endatdate').val();
	let setclaid = $('#baseclasslist').val();
	let claid = $('#baseclasslist option:selected').data('id');

	if (!startdate || startdate === 'null') {
		alert("Select appropriate start date");
		$('#statdate').addClass('green-border');
		$('#endatdate').removeClass('green-border');
		return false;
	}

	if (!enddate || enddate === 'null') {
		alert("Select appropriate end date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		return false;
	}

	$('#statdate, #endatdate').removeClass('green-border');

	$.ajax({
		url: "GenerateClassWiseStuVanFeRepo",
		type: "GET",
		dataType: "json",
		data: {
			startdate: startdate,
			enddate: enddate,
			setclaid: setclaid,
			claid: claid
		},

		success: function(response) {

			if (response && response.length > 0) {

				// same tab download / open
				window.location.href = response[0];

			} else {
				alert("No PDF generated.");
			}
		},

		error: function() {
			alert("Failed to generate report.");
		}
	});
}

function downclawtuifeedatewre() {

	let startdate = $('#statdate').val();
	let enddate = $('#endatdate').val();
	let setclaid = $('#baseclasslist').val();
	let claid = $('#baseclasslist option:selected').data('id');

	if (!startdate || startdate === 'null') {
		alert("Select appropriate start date");
		$('#statdate').addClass('green-border');
		$('#endatdate').removeClass('green-border');
		return false;
	}

	if (!enddate || enddate === 'null') {
		alert("Select appropriate end date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		return false;
	}

	$('#statdate, #endatdate').removeClass('green-border');

	$.ajax({
		url: "GenClassWiseStuTuiFeRepo",
		type: "GET",
		dataType: "json",
		data: {
			startdate: startdate,
			enddate: enddate,
			setclaid: setclaid,
			claid: claid
		},

		success: function(response) {

			if (response && response.length > 0) {

				// same tab download / open
				window.location.href = response[0];

			} else {
				alert("No PDF generated.");
			}
		},

		error: function() {
			alert("Failed to generate report.");
		}
	});
}


function downclawappadfeedatewre() {

	let startdate = $('#statdate').val();
	let enddate = $('#endatdate').val();
	let setclaid = $('#baseclasslist').val();
	let claid = $('#baseclasslist option:selected').data('id');

	if (!startdate || startdate === 'null') {
		alert("Select appropriate start date");
		$('#statdate').addClass('green-border');
		$('#endatdate').removeClass('green-border');
		return false;
	}

	if (!enddate || enddate === 'null') {
		alert("Select appropriate end date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		return false;
	}

	$('#statdate, #endatdate').removeClass('green-border');

	$.ajax({
		url: "GenClassWiseStuAppAdmFeRepo",
		type: "GET",
		dataType: "json",
		data: {
			startdate: startdate,
			enddate: enddate,
			setclaid: setclaid,
			claid: claid
		},

		success: function(response) {

			if (response && response.length > 0) {

				// same tab download / open
				window.location.href = response[0];

			} else {
				alert("No PDF generated.");
			}
		},

		error: function() {
			alert("Failed to generate report.");
		}
	});
}


function downclavanfeebilldatewre() {

	let startdate = $('#statdate').val();
	let enddate = $('#endatdate').val();
	let setclaid = $('#baseclasslist').val();
	let claid = $('#baseclasslist option:selected').data('id');

	if (!startdate || startdate === 'null') {
		alert("Select appropriate start date");
		$('#statdate').addClass('green-border');
		$('#endatdate').removeClass('green-border');
		return false;
	}

	if (!enddate || enddate === 'null') {
		alert("Select appropriate end date");
		$('#endatdate').addClass('green-border');
		$('#statdate').removeClass('green-border');
		return false;
	}

	$('#statdate, #endatdate').removeClass('green-border');

	$.ajax({
		url: "GenClassWiseStuVanFeBillRepo",
		type: "GET",
		dataType: "json",
		data: {
			startdate: startdate,
			enddate: enddate,
			setclaid: setclaid,
			claid: claid
		},

		success: function(response) {

			if (response && response.length > 0) {

				// same tab download / open
				window.location.href = response[0];

			} else {
				alert("No PDF generated.");
			}
		},

		error: function() {
			alert("Failed to generate report.");
		}
	});
}


$(document).ready(function() {
	$(document).off("click", "#classfeereport").on("click", "#classfeereport", function(e) {

		e.preventDefault(); // Prevent default link behavior

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "classfeereport" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function stufeedetaclawiinexcel() {

	let acadid = $('#acadid').val();
	let setclaid = $('#baseclasslist').val();

	if (!acadid || acadid === 'null') {
		alert("Select appropriate academic year");
		return false;
	}

	if (!setclaid || setclaid === 'null') {
		alert("Select appropriate class name");
		return false;
	}

	window.location.href =
		"ClassWiStuFeeDetails?acadid=" +
		encodeURIComponent(acadid) +
		"&setclaid=" +
		encodeURIComponent(setclaid);
}



$(document).ready(function() {
	$(document).off("click", "#catefeereport").on("click", "#catefeereport", function(e) {

		e.preventDefault(); // Prevent default link behavior

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "catefeereport" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

function stutuitionfeecateexcel() {

	let acadid = $('#acadid').val();
	let feecatid = $('#tuifee').val();

	if (!acadid || acadid === 'null') {
		alert("Select appropriate academic year");
		return false;
	}

	if (!feecatid || feecatid === 'null') {
		alert("Select appropriate fee type");
		return false;
	}

	window.location.href =
		"AllStuCateWiTuitionFeeDetails?acadid=" +
		encodeURIComponent(acadid) +
		"&feecatid=" +
		encodeURIComponent(feecatid);
}


function stuappfeecateexcel() {

	let acadid = $('#acadid').val();
	let adfid = $('#comfee').val();

	if (!acadid || acadid === 'null') {
		alert("Select appropriate academic year");
		return false;
	}

	if (!adfid || adfid === 'null') {
		alert("Select appropriate application type");
		return false;
	}

	window.location.href =
		"AllStuCateWiCommonFeeDetails?acadid=" +
		encodeURIComponent(acadid) +
		"&adfid=" +
		encodeURIComponent(adfid);
}


function stuvanfeecateexcel() {

	let acadid = $('#acadid').val();
	let area = $('#areaname').val();

	if (!acadid || acadid === 'null') {
		alert("Select appropriate academic year");
		return false;
	}

	if (!area || area === 'null') {
		alert("Select appropriate area");
		return false;
	}

	window.location.href =
		"AllStuCateWiVanFeeDetails?acadid=" +
		encodeURIComponent(acadid) +
		"&area=" +
		encodeURIComponent(area);
}


function stufeeconcessionexcel() {

	let acadid = $('#acadid').val();


	if (!acadid || acadid === 'null') {
		alert("Select appropriate academic year");
		return false;
	}


	window.location.href =
		"AllStuFeeConcessionDetails?acadid=" +
		encodeURIComponent(acadid);
}

$(document).ready(function() {
	$(document).off("click", "#generaldashboard").on("click", "#generaldashboard", function(e) {

		e.preventDefault(); // Prevent default link behavior

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "dashboardpage" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});


$(document).ready(function() {
	$(document).off("click", "#academicdashboard").on("click", "#academicdashboard", function(e) {

		e.preventDefault(); // Prevent default link behavior

		$.ajax({
			url: "JSPFileHandler", // Target the new dispatcher servlet
			type: "GET", // Use GET for simply loading the page
			data: { page: "academicdashboardpage" }, // Tell the servlet which page to load
			success: function(result) {
				//initializeStatusFieldBehavior();
				$(".content-wrapper").html(result);

			},
			error: function(xhr, status, error) {
				console.error("Error loading page:", status, error, xhr.responseText);
				alert("Error loading page.");
			}
		});
	});
});

