function maskServletUrl() {
    window.history.replaceState({}, document.title, window.location.pathname);
}



(function() {
    try {
        const urlParams = new URLSearchParams(window.location.search);
        const errorValue = urlParams.get('error');
        
        //console.log("Error Parameter Value detected: " + errorValue);

        if (errorValue === '1') {
            
            const banner = document.getElementById('errorBanner');
            if (banner) {
                banner.style.display = 'block';
            }
            
            
            const usernameInput = document.getElementById('uname');
            const passwordInput = document.getElementById('pass');
			const typeInput = document.getElementById('type');
            if (usernameInput) usernameInput.classList.add('error-border');
            if (passwordInput) passwordInput.classList.add('error-border');
			if (typeInput) typeInput.classList.add('error-border');
            
            window.history.replaceState({}, document.title, window.location.pathname);
        }
    } catch (err) {
        console.error("Execution failure  ", err);
    }
})();



document.addEventListener("DOMContentLoaded", function() {
    const inputs = document.querySelectorAll('#uname, #pass');
    inputs.forEach(input => {
        input.addEventListener('input', function() {
            this.classList.remove('error-border');
        });
    });
});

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


function signuppage() {
    window.location.href = "SignUpPage";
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

$(document).ready(function() {
    $('#mkjcuseruser').on('input blur', function() {

        var inputVal = $(this).val();

        // only lowercase alphabets allowed
        var regex = /^[a-z]+$/;

        if (regex.test(inputVal)) {
            $(this).removeClass('is-invalid').addClass('is-valid');
        } else {
            $(this).removeClass('is-valid').addClass('is-invalid');
        }
    });
});

