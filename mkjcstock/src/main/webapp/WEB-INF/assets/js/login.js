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
