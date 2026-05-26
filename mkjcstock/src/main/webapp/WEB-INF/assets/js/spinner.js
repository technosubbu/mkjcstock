/*// Define our button click listener
    $('#getDataBtn').click(function () {

        // On click, execute the ajax call.
        $.ajax({
            type: "GET",
            url: "https://forbes400.herokuapp.com/api/forbes400?limit=400",
            dataType: 'json',
            beforeSend: function () { // Before we send the request, remove the .hidden class from the spinner and default to inline-block.
                $('#loader').removeClass('hidden')
            },
            success: function (data) {
                // On Success, build our rich list up and append it to the #richList div.
                if (data.length > 0) {
                    let richList = "<ol>";
                    for (let i = 0; i < data.length; i++) {
                        console.log(data[i].uri);
                        richList += "<li>" + data[i].uri + "</li>";
                    }
                    richList += "</ol>"
                    $('#richList').html(richList);
                }
            },
            complete: function () { // Set our complete callback, adding the .hidden class and hiding the spinner.
                $('#loader').addClass('hidden')
            },
        });
    });
    */
  $('#getDataBtn').click(function () {
    $.ajax({
        beforeSend: function (jqXHR, settings) {
            var self = this;
            var xhr = settings.xhr;
            settings.xhr = function () {
                var output = xhr();
                output.onreadystatechange = function () {
                    if (typeof(self.readyStateChanged) == "function") {
                        self.readyStateChanged(this);
                    }
                };
                return output;
            };
        },
        readyStateChanged: function (xhr) {
            if (xhr.readyState == 1) {
              console.log("Connection Open ... Loading");
            }
            else if(xhr.readyState==2)
            	{
            	console.log("Server Call ... Loading")
            	}
            else if(xhr.readyState==3)
        	{
        	console.log("Waiting Process Data ... Loading")
        	}
        },
        url: "http://google.com"
    });
  });
  
/*  https://stackoverflow.com/questions/4107909/jquery-ajax-and-readystates
  	https://stackoverflow.com/questions/3309185/jquery-ajax-overwrite-onreadystatechange-handler*/