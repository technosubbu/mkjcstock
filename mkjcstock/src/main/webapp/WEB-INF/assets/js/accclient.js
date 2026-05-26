/*$(document).ready(function(){*/
	$.ajax({
beforeSend: function () { 
         $('#loader').removeClass('hidden')
     }
});
/* }); */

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
	
	
/* $(document).ready(function(){ */
	$.ajax({
complete: function () { 
         $('#loader').addClass('hidden')
     } 
});
/* }); */
var res={
		loader: $('<div />',{ class:'loadingimage' }),
		container:$('.loadingimage')
}


/* $(document).ready(function(){ */
   setInterval('updateClock()', 1000);
/*
 * });
 */
function updateClock (){
 	var currentTime = new Date ( );
  	var currentHours = currentTime.getHours ( );
  	var currentMinutes = currentTime.getMinutes ( );
  	var currentSeconds = currentTime.getSeconds ( );

  	// Pad the minutes and seconds with leading zeros, if required
  	currentMinutes = ( currentMinutes < 10 ? "0" : "" ) + currentMinutes;
  	currentSeconds = ( currentSeconds < 10 ? "0" : "" ) + currentSeconds;

  	// Choose either "AM" or "PM" as appropriate
  	var timeOfDay = ( currentHours < 12 ) ? "AM" : "PM";

  	// Convert the hours component to 12-hour format if needed
  	currentHours = ( currentHours > 12 ) ? currentHours - 12 : currentHours;

  	// Convert an hours component of "0" to "12"
  	currentHours = ( currentHours == 0 ) ? 12 : currentHours;

  	// Compose the string for display
  	var currentTimeString = currentHours + ":" + currentMinutes + ":" + currentSeconds + " " + timeOfDay;
  	
  	
   	$("#clock").html(currentTimeString);	  	
 }

/*
 * bootstrap style
 * 
 * https://bootsnipp.com/snippets/7KyQ8
 */

// Calendar Event page edited
/* $(document).ready(function(){ */
	  $("#caleventpage").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url: "calendareventpage.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
}});
});
/* }); */

$(document).ready(function(){
	  $("#calbutton").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({
	type:"GET",
	url: "calendar.jsp", 
	async: false, 
	success: function(result){
$(".calendarvaluepresent").html(result);
}});
});
});

/*
 * //calendar event page display $(document).ready(function(){ $.ajax({
 * type:"GET", url: "calendar.jsp", async: false, success: function(result){
 * 
 * $('#calendarvaluepresent').html(result); } }); });
 */
// add calendar event
function addcalendarevent()
{
	let eventname=$('#eventval').val();
	
	let estartdate=$('#estartdate').val();
	let eenddate=$('#eenddate').val(); // new
	let description=$('#description').val();
	let selectstatus=$('#selectstatus').val();
	
	   if(eventname === 'null' || eventname === '' || eventname === null)
		{
		alert("Check these values");
		$('#eventval').addClass('green-border');
		return false;
		}
	   else if(estartdate === 'null' || estartdate === '' || estartdate === null)
		   {
		   $('#eventval').removeClass('green-border');
		   alert("Check these values");
		   $('#estartdate').addClass('green-border');
			
			return false;
		   }
	   else if(eenddate === 'null' || eenddate === '' || eenddate === null)
		   {
		   $('#eventval').removeClass('green-border');
		   $('#estartdate').removeClass('green-border');
		   
		   
		   alert("Check these values");
			$('#eenddate').addClass('green-border');
			
			return false;
		   }
	   else if(description === 'null' || description === '' || description === null)
	   {
		   $('#eventval').removeClass('green-border');
		   $('#estartdate').removeClass('green-border');
		   $('#eenddate').removeClass('green-border');
		  
	    alert("Check these values");
		$('#description').addClass('green-border');
		$("#description").fadeIn("slow");
		return false;
	   }
	   else if(selectstatus === 'null' || selectstatus === '' || selectstatus === null)
		   {
		   $('#eventval').removeClass('green-border');
		   $('#estartdate').removeClass('green-border');
		   $('#eenddate').removeClass('green-border');
		   $('#description').removeClass('green-border');
		   
		    alert("Check these values");
			$('#selectstatus').addClass('green-border');
			$("#selectstatus").fadeIn("slow");
			return false;
		   }

	   else
		   {
		  
		   $('#eventval').removeClass('green-border');
		   $('#estartdate').removeClass('green-border');
		   $('#eenddate').removeClass('green-border');
		   $('#description').removeClass('green-border');
		   $('#selectstatus').removeClass('green-border');
		   
		   $.ajax({
			    type:"POST",
			     url:"AddCalendarEvents",
			     async: false,
			     data: "eventname="+eventname+"&estartdate="+estartdate+"&eenddate="+eenddate+"&description="+description+"&selectstatus="+selectstatus,
			     success: function(data){
			      $('.content-wrapper').html(data);
			}
			
			 });
		   }
	}

// update modal show calendarevent
$(document).ready(function(){
		$('.editcalevent').click(function(){
		
		 var uceid=$(this).attr('id'); 
	$.ajax({
	url:"calendareventpage.jsp",
	type:"post",
	data:"uceid="+uceid,
	async: false,
	success:function(data){
	$(".content-wrapper").html(data);
	}
	});
	});
});

function updatecalendarevent()
{
	let eventname=$('#utitle').val();
	let ceid=$('#uceid').val();
	let estartdate=$('#ustartdate').val();
	let eenddate=$('#uenddate').val(); // new
	let description=$('#udescription').val();
	let selectstatus=$('#uselectstatus').val();
	
	   if(eventname === 'null' || eventname === '' || eventname === null)
		{
		alert("Check these values");
		$('#utitle').addClass('green-border');
		return false;
		}
	   else if(estartdate === 'null' || estartdate === '' || estartdate === null)
		   {
		   $('#utitle').removeClass('green-border');
		   alert("Check these values");
		   $('#ustartdate').addClass('green-border');
			
			return false;
		   }
	   else if(eenddate === 'null' || eenddate === '' || eenddate === null)
		   {
		   $('#utitle').removeClass('green-border');
		   $('#ustartdate').removeClass('green-border');
		   
		   
		   alert("Check these values");
			$('#uenddate').addClass('green-border');
			
			return false;
		   }
	   else if(description === 'null' || description === '' || description === null)
	   {
		   $('#utitle').removeClass('green-border');
		   $('#ustartdate').removeClass('green-border');
		   $('#uenddate').removeClass('green-border');
		  
	    alert("Check these values");
		$('#udescription').addClass('green-border');
		$("#udescription").fadeIn("slow");
		return false;
	   }
	   else if(selectstatus === 'null' || selectstatus === '' || selectstatus === null)
		   {
		   $('#utitle').removeClass('green-border');
		   $('#ustartdate').removeClass('green-border');
		   $('#uenddate').removeClass('green-border');
		   $('#udescription').removeClass('green-border');
		   
		    alert("Check these values");
			$('#uselectstatus').addClass('green-border');
			$("#uselectstatus").fadeIn("slow");
			return false;
		   }

	   else
		   {
		  
		   $('#utitle').removeClass('green-border');
		   $('#ustartdate').removeClass('green-border');
		   $('#uenddate').removeClass('green-border');
		   $('#udescription').removeClass('green-border');
		   $('#uselectstatus').removeClass('green-border');
		   
		   $.ajax({
			    type:"POST",
			     url:"UpdateCalendarEventDetails",
			     async: false,
			     data: "uceid="+ceid+"&utitle="+eventname+"&ustartdate="+estartdate+"&uenddate="+eenddate+"&udescription="+description+"&ustatus="+selectstatus,
			     success: function(data){
			      $('.content-wrapper').html(data);
			}
			
			 });
		   }
	}

// single Calendar Event delete
function deletecalevent(id) {

    if (confirm("Are you sure?, Do you want to delete this item?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeleteCalendarEvent",
    		type:"post",
    		data:"values="+value,
    		async: false,
    		success:function(data){
    		$(".content-wrapper").html(data);
    		}
    		
    		});
    }
    return false;
}

// multiple delete Calendar event
$(document).ready(function() {
	let datastring;
    $(".mulcaleventdel").click(function(){
       let test = new Array();
        $("input[name='calevecheck']:checked").each(function() {
            test.push($(this).val());
        });

        if(test=="")
        	{
        	alert("select proper checkboxes");
        	return false;
        	}
        else
        	{
 $.ajax({
    type:"POST",
     url:"DeleteCalendarEvent",
     async: false,
     data: "values="+test,
     success: function(data){
      $('.content-wrapper').html(data);
}
 });
 }
    });
});


/* common search button */
$(document).ready(function(){
	  $("#inputvalue").on("keyup", function() {
	    var value = $(this).val().toLowerCase();
	    $("#tbodyid tr").filter(function() {
	      $(this).toggle($(this).text().toLowerCase().indexOf(value) > -1)
	    });
	  });
	});



// Check all Checkboxes
$("#checkall").click(function(){
    $('input:checkbox').not(this).prop('checked', this.checked);
});

// department status colour change

$("td span:contains('active')").each(function () {
    $(this).html($(this).html().replace("active", "<span class='badge bg-success badge-pill'>active</span>"));
	});

$("td span:contains('present')").each(function () {
    $(this).html($(this).html().replace("present", "<span class='badge bg-success badge-pill'>present</span>"));
	});

$("td span:contains('debit')").each(function () {
    $(this).html($(this).html().replace("debit", "<span class='badge bg-danger badge-pill'>debit</span>"));
	});

$("td span:contains('credit')").each(function () {
    $(this).html($(this).html().replace("credit", "<span class='badge bg-success badge-pill'>credit</span>"));
	});

$("td span:contains('created')").each(function () {
    $(this).html($(this).html().replace("created", "<span class='badge bg-secondary badge-pill'>created</span>"));
	});

$("td span:contains('generated')").each(function () {
    $(this).html($(this).html().replace("generated", "<span class='badge bg-info badge-pill'>generated</span>"));
	});

$("td span:contains('inactive')").each(function () {
    $(this).html($(this).html().replace("inactive", "<span class='badge bg-danger badge-pill'>inactive</span>"));
	});

$("td span:contains('absent')").each(function () {
    $(this).html($(this).html().replace("absent", "<span class='badge bg-danger badge-pill'>absent</span>"));
	});

$("td span:contains('ot')").each(function () {
    $(this).html($(this).html().replace("ot", "<span class='badge badge-warning badge-pill'>ot</span>"));
	});

/*
 * $("td span:not(:contains('hold'))").each(function () {
 * $(this).html($(this).html().replace("hold", "<span class='badge badge-danger
 * badge-pill'>hold</span>")); });
 */

$("td span:contains('current')").each(function () {
    $(this).html($(this).html().replace("current", "<span class='badge badge-success badge-pill'>current</span>"));
	});

$("td span:contains('hold')").each(function () {
    $(this).html($(this).html().replace("hold", "<span class='badge badge-danger badge-pill'>hold</span>"));
	});

$("td span:contains('released')").each(function () {
    $(this).html($(this).html().replace("released", "<span class='badge badge-warning badge-pill'>released</span>"));
	});

$("td span:contains('previous')").each(function () {
    $(this).html($(this).html().replace("previous", "<span class='badge badge-info badge-pill'>previous</span>"));
	});

$("td span:contains('break')").each(function () {
    $(this).html($(this).html().replace("break", "<span class='badge badge-info badge-pill'>break</span>"));
	});



/*
 * $("td span:not(:contains('PENDING'))").each(function () {
 * $(this).html($(this).html().replace("COMPLETE", "<span class='badge
 * badge-success badge-pill'>COMPLETE</span>")); });
 */

$("td span:contains('COMPLETE')").each(function () {
    $(this).html($(this).html().replace("COMPLETE", "<span class='badge badge-success badge-pill'>COMPLETE</span>"));
	});

$("td span:contains('UNPAID')").each(function () {
    $(this).html($(this).html().replace("UNPAID", "<span class='badge badge-danger badge-pill'>UNPAID</span>"));
	});

$("td span:contains('PENDING')").each(function () {
    $(this).html($(this).html().replace("PENDING", "<span class='badge badge-warning badge-pill'>PENDING</span>"));
	});

// for alert box for departments page
$(document).ready(function() {
	  // $("#success-alert").hide();
	  // $("#myWish").click(function showAlert() {
	    $("#success-alert").fadeTo(2000, 500).slideUp(500, function() {
	      $("#success-alert").slideUp(7000);
	   // });
	  });
	});

$(document).ready(function() {
	  // $("#success-alert").hide();
	  // $("#myWish").click(function showAlert() {
	    $("#warning-alert").fadeTo(2000, 500).slideUp(500, function() {
	      $("#warning-alert").slideUp(7000);
	   // });
	  });
	});

$(document).ready(function() {
	  // $("#success-alert").hide();
	  // $("#myWish").click(function showAlert() {
	    $("#info-alert").fadeTo(2000, 500).slideUp(500, function() {
	      $("#info-alert").slideUp(7000);
	   // });
	  });
	});

$(document).ready(function() {
	  // $("#success-alert").hide();
	  // $("#myWish").click(function showAlert() {
	    $("#danger-alert").fadeTo(2000, 500).slideUp(500, function() {
	      $("#danger-alert").slideUp(7000);
	   // });
	  });
	});


// category page
/* $(document).ready(function(){ */
	  $("#category").unbind("click").click(function(e){
	  e.preventDefault();
	  e.stopPropagation();
$.ajax({url: "category.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
}});
});
/*
 * });
 */
$(document).ready(function(){
	var table=$('#dataTable').DataTable();
	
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

// add category
function addcate()
{
var isFormValid = true;
$(document).ready(function() {
	
$(".modal-body input,select").each(function(){
    if (($(this).val()).length == 0){
        $(this).addClass("highlight");
        isFormValid = false;
        $(this).focus();
    }
    else{
        $(this).removeClass("highlight");
        }
    });
if (!isFormValid) { 
    alert("Please fill in all the required fields (indicated by *)");
}
else{
		var cate = $("#cate").val();
		var description=$("#description").val();
		var sta=$("#selectstatus").val();
	   
	var dataString="category="+cate+"&description="+description+"&catstatus="+sta;
	
	$.ajax({
       type:"POST",
        url:"AddCategoryValues",
        async: false,
        data: dataString,
        
        success: function(data){
   
        $('.content-wrapper').html(data);
   }
 });

}
});
 /* return isFormValid; */
return true;
 } 
// category update
$(document).ready(function(){
	
	$(".editcate").click(function(){
			  
	/* $("#updatedept-modal").modal("show") */
		 var catid=$(this).attr('id'); 
	$.ajax({
	url:"category.jsp",
	type:"post",
	data:"gcatid="+catid,
	async: false,
	success:function(data){
	$(".content-wrapper").html(data);
	}
	});
	});
});
// category update details
function updatecategory()
{
	var dataString1;
var isFormValid1;
$(document).ready(function() {
	
$(".modal-body #updatedeptmodal input,select").each(function(e){
	
	
	
	var depid1=$("#udepid").val(); 
	var abbre1 = $("#ucate").val();
	var sta1=$("#uselectstatus").val();
	var description1=$("#udescription").val();
	
	if(abbre1==""){
		
		alert("Enter Category name");
		 $("#ucate").focus();
		return false;
		}
	
	   
	   if(description1==""){
			 alert("Enter Description");
			 $("#udescription").focus();
			return false;
		}
	   
	   
	   if(sta1==""){
			 alert("Select any one status");
			 $("#uselectstatus").focus();
			return false;
		}
	   dataString1="gdepid="+depid1+"&abbrevation="+abbre1+"&description="+description1+"&depstatus="+sta1;
	  $.ajax({
       type:"POST",
        url:"UpdateCategoryDetails",
        async: false,
        data: dataString1,
        
        success: function(data){
        	
        	isFormValid1=data;
        	 $("#updateyearbtn").attr("disabled", true);
        	       $('.content-wrapper').html(data);
   }
 });
e.preventDefault();
return true;
});

});
return isFormValid1;
 } 


// single category delete
function deleteitemcate(id) {

    if (confirm("Are you sure?, Do you want to delete this item?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeleteCategory",
    		type:"post",
    		data:"values="+value,
    		async: false,
    		success:function(data){
    		$(".content-wrapper").html(data);
    		}
    		
    		});
    }
    return false;
}

// sub category page
$(document).ready(function(){
	  $("#subcategory").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"subcategory.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

// Add Sub category into db
function addsubcategory()
{
	let catgoryid=$('#catgoryid').val();
    let subcate=$('#subcate').val();
    let description=$('#description').val();
    let selectstatus=$('#selectstatus').val();
    
  if(catgoryid === 'null' || catgoryid === '' || catgoryid === null || catgoryid===0)
		{
		alert("Check these values Select these fields");
		$('#catgoryid').addClass('green-border');
		return false;
		}
  
  else if(subcate === 'null' || subcate === '' || subcate === null)
	{
	alert("Enter Sub Category Details");
	$('#subcate').addClass('green-border');
	$('#catgoryid').removeClass('green-border');
	return false;
	}
  else if(description === 'null' || description === '' || description===null || description == 0)
  {
  	$('#subcate').removeClass('green-border');
  	$('#catgoryid').removeClass('green-border');
  alert("Enter description");
	$('#description').addClass('green-border');
  return false;
  }
  
  else if(selectstatus==='null' || selectstatus===''||selectstatus===null)
  {
  alert("Select proper status");

  $('#selectstatus').addClass('green-border');
  $('#subcate').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#description').removeClass('green-border');
}

  else{
	  $('#selectstatus').removeClass('green-border');
	  $('#subcate').removeClass('green-border');
		$('#catgoryid').removeClass('green-border');
		$('#description').removeClass('green-border');
 
	   var dataString="catgoryid="+catgoryid+"&subcate="+subcate+"&description="+description+"&selectstatus="+selectstatus;
	  $.ajax({
     type:"POST",
      url:"AddSubCategory",
      async: false,
      data: dataString,
      success: function(data){
      $('.content-wrapper').html(data);
 }
});
  }
}

// update sub category details fetch
$(document).ready(function(){
	$(".editsubcat").click(function(){
	var scatid=$(this).attr('id'); 
	$.ajax({
	url:"subcategory.jsp?scatid="+scatid,
	type:"post",
	data:"scatid="+scatid,
	async: false,
	success:function(data){
	$(".content-wrapper").html(data);
	}
	});
	});
});

// update Sub category details
function updatesubcat()
{
	let scatid=$(':hidden#scatid').val();
	
	let newsubcate=$('#usubcate').val();
		
		if(newsubcate === 'null' || newsubcate === '' || newsubcate === null)
		{
				
		$('#usubcate').addClass('green-border');
		  alert("Enter new Sub category details");
	}
		else if(scatid === 'null' || scatid === '' || scatid === null)
		{
		$('#usubcate').removeClass('green-border');
		  alert("Refresh the page");
		}
			
		
		else{
			$('#usubcate').removeClass('green-border');
			
			  dataString1="scatid="+scatid+"&newsubcate="+newsubcate;
			  $.ajax({
		       type:"POST",
		        url:"UpdateSubCategoryDetails",
		        async: false,
		        data: dataString1,
		            success: function(data){
		        	       $('.content-wrapper').html(data);
		   }
		 });
		}
}

// single sub category delete
function deleteitemsubcate(id) {

    if (confirm("Are you sure?, Do you want to delete this item?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeleteSubCategory",
    		type:"post",
    		data:"values="+value,
    		async: false,
    		success:function(data){
    		$(".content-wrapper").html(data);
    		}
    		
    		});
    }
    return false;
}

// Party's profile page
$(document).ready(function(){
	  $("#partyprofile").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"partyprofile.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

// add Party' profile form

function addpartyprofileform()
{
	let lename=$('#lename').val();
    let gstno=$('#gstno').val();
    let otherno=$('#otherno').val();
    let contactperson=$('#contactperson').val();
    let contactno1=$('#contactno1').val();
    let contactno2=$('#contactno2').val();
    let emailid=$('#emailid').val();
    let website=$('#website').val();
    let address=$('#address').val();
    
  if(lename === 'null' || lename === '' || lename === null || lename ===0)
		{
		alert("Check these values");
		$('#lename').addClass('green-border');
		return false;
		}
  
  else if(gstno === 'null' || gstno === '' || gstno === null)
	{
	alert("Enter Sub Category Details");
	$('#gstno').addClass('green-border');
	$('#lename').removeClass('green-border');
	return false;
	}
  else if(otherno === 'null' || otherno === '' || otherno===null || otherno == 0)
  {
  	$('#gstno').removeClass('green-border');
  	$('#lename').removeClass('green-border');
  alert("Enter is there anyother license no other wise enter NILL");
	$('#otherno').addClass('green-border');
  return false;
  }
  
  else if(contactperson==='null' || contactperson===''||contactperson===null)
  {
  alert("Enter Contact person name");

  $('#contactperson').addClass('green-border');
  $('#gstno').removeClass('green-border');
	$('#lename').removeClass('green-border');
	$('#otherno').removeClass('green-border');
}
  else if(contactno1==='null' || contactno1===''||contactno1===null)
{
	  alert("Enter Primary Contact No.");

	  $('#contactno1').addClass('green-border');
	  $('#gstno').removeClass('green-border');
		$('#lename').removeClass('green-border');
		$('#otherno').removeClass('green-border');
		$('#contactperson').removeClass('green-border');
	}
  else if(contactno2==='null' || contactno2===''||contactno2===null)
  {
  	  alert("Enter Secondary contact no.");

  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').addClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  
  else if(emailid==='null' || emailid===''|| emailid===null)
  {
  	  alert("Enter proper email id");
  	  	$('#emailid').addClass('green-border');
  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').removeClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  
  else if(website==='null' || website===''|| website===null)
  {
  	  alert("Enter proper website");
  	  	$('#website').addClass('green-border');
  	  	$('#emailid').removeClass('green-border');
  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').removeClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  
  else if(address==='null' || address===''|| address===null)
  {
  	  alert("Enter proper address");
  	  	$('#address').addClass('green-border');
  	  	$('#website').removeClass('green-border');
  	  	$('#emailid').removeClass('green-border');
  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').removeClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  else{
	  	$('#address').removeClass('green-border');
	  	$('#website').removeClass('green-border');
	  	$('#emailid').removeClass('green-border');
	  	$('#contactno1').removeClass('green-border');
	  	$('#contactno2').removeClass('green-border');
	  	$('#gstno').removeClass('green-border');
		$('#lename').removeClass('green-border');
		$('#otherno').removeClass('green-border');
		$('#contactperson').removeClass('green-border');
 
	   var dataString="address="+address+"&website="+website+"&emailid="+emailid
	   +"&contactno1="+contactno1+"&contactno2="+contactno2+"&gstno="+gstno+"&lename="+lename+
	   "&otherno="+otherno+"&contactperson="+contactperson;
	  $.ajax({
     type:"POST",
      url:"AddPartyProfileDetails",
      async: false,
      data: dataString,
      success: function(data){
      $('.content-wrapper').html(data);
 }
});
  }
}



// update party profile form
$(document).ready(function(){
	
	$(".editpartyprofile").click(function(){
		 var parid=$(this).attr('id'); 
		
		$.ajax({
	url:"partyprofile.jsp",
	data:"upparid="+parid,
	type:"post",	
	async: false,
	success:function(data){
	$(".content-wrapper").html(data);
	}

	});
	});
});

// update party profile details form
function updatepartyprofileform()
{
	let uparid=$("#hparid").val();
	
	let lename=$('#ulename').val();
    let gstno=$('#ugstno').val();
    let otherno=$('#uotherno').val();
    let contactperson=$('#ucontactperson').val();
    let contactno1=$('#ucontactno1').val();
    let contactno2=$('#ucontactno2').val();
    let emailid=$('#uemailid').val();
    let website=$('#uwebsite').val();
    let address=$('#uaddress').val();
    
  if(lename === 'null' || lename === '' || lename === null || lename ===0)
		{
		alert("Check these values");
		$('#lename').addClass('green-border');
		return false;
		}
  
  else if(gstno === 'null' || gstno === '' || gstno === null)
	{
	alert("Enter Sub Category Details");
	$('#gstno').addClass('green-border');
	$('#lename').removeClass('green-border');
	return false;
	}
  else if(otherno === 'null' || otherno === '' || otherno===null || otherno == 0)
  {
  	$('#gstno').removeClass('green-border');
  	$('#lename').removeClass('green-border');
  alert("Enter is there anyother license no other wise enter NILL");
	$('#otherno').addClass('green-border');
  return false;
  }
  
  else if(contactperson==='null' || contactperson===''||contactperson===null)
  {
  alert("Enter Contact person name");

  $('#contactperson').addClass('green-border');
  $('#gstno').removeClass('green-border');
	$('#lename').removeClass('green-border');
	$('#otherno').removeClass('green-border');
}
  else if(contactno1==='null' || contactno1===''||contactno1===null)
{
	  alert("Enter Primary Contact No.");

	  $('#contactno1').addClass('green-border');
	  $('#gstno').removeClass('green-border');
		$('#lename').removeClass('green-border');
		$('#otherno').removeClass('green-border');
		$('#contactperson').removeClass('green-border');
	}
  else if(contactno2==='null' || contactno2===''||contactno2===null)
  {
  	  alert("Enter Secondary contact no.");

  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').addClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  
  else if(emailid==='null' || emailid===''|| emailid===null)
  {
  	  alert("Enter proper email id");
  	  	$('#emailid').addClass('green-border');
  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').removeClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  
  else if(website==='null' || website===''|| website===null)
  {
  	  alert("Enter proper website");
  	  	$('#website').addClass('green-border');
  	  	$('#emailid').removeClass('green-border');
  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').removeClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  
  else if(address==='null' || address===''|| address===null)
  {
  	  alert("Enter proper address");
  	  	$('#address').addClass('green-border');
  	  	$('#website').removeClass('green-border');
  	  	$('#emailid').removeClass('green-border');
  	  	$('#contactno1').removeClass('green-border');
  	  	$('#contactno2').removeClass('green-border');
  	  	$('#gstno').removeClass('green-border');
  		$('#lename').removeClass('green-border');
  		$('#otherno').removeClass('green-border');
  		$('#contactperson').removeClass('green-border');
  	}
  else{
	  	$('#address').removeClass('green-border');
	  	$('#website').removeClass('green-border');
	  	$('#emailid').removeClass('green-border');
	  	$('#contactno1').removeClass('green-border');
	  	$('#contactno2').removeClass('green-border');
	  	$('#gstno').removeClass('green-border');
		$('#lename').removeClass('green-border');
		$('#otherno').removeClass('green-border');
		$('#contactperson').removeClass('green-border');
 
	   var dataString="uaddress="+address+"&uwebsite="+website+"&uemailid="+emailid
	   +"&ucontactno1="+contactno1+"&ucontactno2="+contactno2+"&ugstno="+gstno+"&ulename="+lename+
	   "&uotherno="+otherno+"&ucontactperson="+contactperson+"&uparid="+uparid;
	  $.ajax({
     type:"POST",
      url:"UpdatePartyProfileDetails",
      async: false,
      data: dataString,
      success: function(data){
      $('.content-wrapper').html(data);
 }
});
  }
}

// Party Profile delete page
function deletepartydetails(id) {

    if (confirm("Are you sure?, Do you want to delete this employee?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeletePartyDetails",
    		type:"post",
    		data:"values="+value,
    		async: false,
    		success:function(data){
    		$(".content-wrapper").html(data);
    		}
    		
    		});
    }
    return false;
}
// Expense Common entry's page
$(document).ready(function(){
	  $("#commonentry").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"commonentry.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function getsubcategory(catid)
{
let status="active";
	/* $(document).ready(function() { */
		$('#subcate').find('option').remove();
		
		$('#ceclassification').find('option').remove();
		
						$.ajax({
									method: "POST",
			                        url: "CateBasedSubCate?getcatid="+catid+"&statusvalue="+status,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                    var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        sessionlistval += '<option value="'+element.catscatid+'">'+element.catsubcate+'</option>';
			 	                  });
			 	                  $('#subcate').append(sessionlistval);
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#subcate').append('<option value="">No Values</option>');
			                        	               }
			                    });
			/* }); */
						
						$.ajax({
							method: "POST",
	                        url: "CategoryBasedClassification?getcatid="+catid,
	                        dataType: 'json',
	                        success : function(json) {
	 	                    var info1=json.data;
	 	                    var sessionlistval;
	 	                    sessionlistval = '<option value="">Select Any value</option>';
	 	                    $.each(info1, function(index, element) {
		                        var info = element.jsonString;
		                        $.each(info1, function(index, element) {
		                        	 });  	                  
		                        sessionlistval += '<option value="'+element.catcatetypeid+'">'+element.catclassification+'</option>';
	 	                  });
	 	                  $('#ceclassification').append(sessionlistval);
	                        },	                                          
	                        async: false,
	                        global: false,
	                        error: function () {
	                        	$('#ceclassification').append('<option value="">No Values</option>');
	                        	               }
	                    });
	}

function gettypeofbill()
{
	
let value=$("input:radio[name='categoryofno']:checked").val();
if (value==='null' || value===''|| value===null || value===0 || value===undefined)
	{
	$('#typegroup').addClass('green-border');
	alert("select concern type");
	$('#invocieno').val("");
	return false;
	}
else
	{
	
	$('#typegroup').removeClass('green-border');
	
	}

}

// employee expense attachment
function addexpenseattchment()
{
	 let catid=$('#catgoryid').val();
	 let categoryname=$("#catgoryid>option:selected").text();
	 let classification=$('#ceclassification').val();
	 let classificationname=$("#ceclassification>option:selected").text();
	 let subcate=$('#subcate').val();
	 let subcategoryname=$("#subcate>option:selected").text();
	 let debitbalance=$('#debitbalance').val();
	 let radiovalue=$("input:radio[name='categoryofno']:checked").val();
	 let invocieno=$('#invocieno').val();
	 let datevalue=$('#datevalue').val();
	 let transactiondate=$('#transactiondate').val();
	 let finalamount=$('#finalamount').val();
	 let description=$('#description').val();
	 let actyid=$('#drfrom').val();
	 let finalinvoice= radiovalue+invocieno;
	 let combinedescription=categoryname+" "+classificationname+" "+subcategoryname;
		
			 var fd = new FormData();  
	 
	/*
	 * var form = $("#sampleUploadFrm")[0]; var data = new FormData(form);
	 */
     
	// let filesize=($("#attachmentfile")[0].files[0].size / 1024);
	
	// let filesize=$("#attachmentfile")[0].files[0].size;
	 // alert(filesize);
	let dateInMillisecs = Date.now();
	let newname=subcategoryname+dateInMillisecs;
	/* alert("new name "+newname) */
	
	
	fd.append('file', $('#attachmentfile')[0].files[0] );
// fd.append('newname', $('[name="attachmentfile"]').val() );
	if (catid==='null' || catid===''|| catid===null || catid===0 || catid===undefined)
	{
	$('#catgoryid').addClass('green-border');
	alert("select category type");
	return false;
	}
	
	else if (subcate==='null' || subcate===''|| subcate===null || subcate===0 || subcate===undefined)
	{
	$('#subcate').addClass('green-border');
	$('#catgoryid').removeClass('green-border');
	alert("select sub category type");
	return false;
	}
	
	
	else if (classification==='null' || classification===''|| classification===null || classification===0 || classification===undefined)
	{
	$('#ceclassification').addClass('green-border');
	$('#subcate').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	alert("select sub category type");
	return false;
	}
	
	else if (radiovalue==='null' || radiovalue===''|| radiovalue===null || radiovalue===0 || radiovalue===undefined)
	{
	$('#typegroup').addClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("select concern type");
	$('#invocieno').val("")
	return false;
	}
		
	else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
	{
	$('#invocieno').addClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("Enter proper bill no");
	return false;
	}
	
	else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
	{
	$('#datevalue').addClass('green-border');
	$('#invocieno').removeClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("select Proper date");
	return false;
	}
	
	
	else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
	{
	$('#transactiondate').addClass('green-border');
	$('#datevalue').removeClass('green-border');
	$('#invocieno').removeClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("select Proper date");
	return false;
	}
	
	else if ($('#attachmentfile').get(0).files.length === 0) {
		alert("Attach concern file");
		$('#transactiondate').removeClass('green-border');
		$('#attachmentfile').addClass('green-border');
		$('#ceclassification').removeClass('green-border');
		$('#datevalue').removeClass('green-border');
		$('#invocieno').removeClass('green-border');
		$('#typegroup').removeClass('green-border');
		$('#catgoryid').removeClass('green-border');
		$('#subcate').removeClass('green-border');
		return false;
	}
	else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
	{
	$('#datevalue').removeClass('green-border');
	$('#transactiondate').removeClass('green-border');
	$('#drfrom').addClass('green-border');
	$('#attachmentfile').removeClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#invocieno').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("select Proper account type");
	return false;
	}
	
	else if (debitbalance==='null' || debitbalance===''|| debitbalance===null || debitbalance===0 || debitbalance===undefined)
	{
	$('#datevalue').removeClass('green-border');
	$('#drfrom').addClass('green-border');
	$('#transactiondate').removeClass('green-border');
	$('#attachmentfile').removeClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#invocieno').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("select account type");
	return false;
	}
/*
 * else if(filesize>5000) { $('#datevalue').removeClass('green-border');
 * $('#invocieno').removeClass('green-border');
 * $('#typegroup').removeClass('green-border');
 * $('#catgoryid').removeClass('green-border');
 * $('#subcate').removeClass('green-border'); alert("Maximum file size must be 5
 * MB or attach concern file"); $('#attachmentfile').addClass('green-border');
 * return false; }
 */
	 
	
	
	else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
	{
		$('#finalamount').addClass('green-border');	
		$('#attachmentfile').removeClass('green-border');
		$('#transactiondate').removeClass('green-border');
	$('#datevalue').removeClass('green-border');
	$('#ceclassification').removeClass('green-border');
	$('#invocieno').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	alert("select Proper Amount");
	return false;
	}
	
	else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
	{
		$('#finalamount').removeClass('green-border');	
		$('#attachmentfile').removeClass('green-border');
		$('#ceclassification').removeClass('green-border');
		$('#transactiondate').removeClass('green-border');
	$('#datevalue').removeClass('green-border');
	$('#invocieno').removeClass('green-border');
	$('#typegroup').removeClass('green-border');
	$('#catgoryid').removeClass('green-border');
	$('#subcate').removeClass('green-border');
	$('#description').addClass('green-border');	
	alert("select Proper Description");
	return false;
	}
	else
		{
		
		$('#datevalue').removeClass('green-border');
		$('#invocieno').removeClass('green-border');
		$('#typegroup').removeClass('green-border');
		$('#ceclassification').removeClass('green-border');
		$('#catgoryid').removeClass('green-border');
		$('#subcate').removeClass('green-border');
		$('#transactiondate').removeClass('green-border');
		$('#description').removeClass('green-border');	
		$('#finalamount').removeClass('green-border');
		$('#attachmentfile').removeClass('green-border');
	$.ajax({
	url: 'AddEmpExpenseEntry?catid='+catid+"&subcate="+subcate+"&finalinvoice="+finalinvoice+"&transactiondate="+transactiondate+
	"&datevalue="+datevalue+"&finalamount="+finalamount+"&debitbalance="+debitbalance+"&classification="+classification+
	"&description="+description+"&categoryname="+categoryname+"&classificationname="+classificationname+
	"&subcategoryname="+subcategoryname+"&actyid="+actyid+"&combinedescription="+combinedescription,
	data: fd,
	type: 'POST',
	processData: false,
	contentType: false,
	success: function(data){
		$(".content-wrapper").html(data);
	  }
	});
	
}
}

$('#attachmentfile').on('change', function() {
    if ((this.files[0].size/1024) > 5000 ) {
        alert("Try to upload file less than 5MB!");
        $(this).val('');
    }
    else
    	{}
});

$('#attachmentfile1').on('change', function() {
    if ((this.files[0].size/1024) > 5000 ) {
        alert("Try to upload file less than 5MB!");
        $(this).val('');
    }
    else
    	{}
});

// PDF file view form
/* $(document).ready(function(){ */
	
	$(".fileviewinmodal").click(function(){
		 var filepath=$(this).attr('id'); 
		/* alert(filepath); */
		$.ajax({
			data:"filepathtoview="+filepath,
	url:"commonentry.jsp?filepathtoview="+filepath,
	
	type:"post",	
	async: false,
	success:function(data){
		
		 
	     /* $("#view-pdf-btn").click(function() { */
	       	$("#pdf-iframe").attr("src", "GetPDFFileInfo?getfilepath="+filepath);
	            $("#pdfviewer-modal").modal("show");
	       /* }); */
	// $(".content-wrapper").html(data);
	}

	});
	});
/* }); */


// img file view form
/* $(document).ready(function(){ */
	
	$(".imgviewinmodal").click(function(){
		 var filepath=$(this).attr('id'); 
		 var billno = $(this).closest("tr").find(".billno").text();
		/* alert(billno); */
		  var datevalue = $(this).closest("tr").find(".datevalue").text();
		  /* alert(datevalue); */
		$.ajax({
			data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
	url:"commonentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
	
	type:"post",	
	async: false,
	success:function(data){
		
		
	     /* $("#view-pdf-btn").click(function() { */
	       	$("#img-iframe").attr("src", "GetJPGFileInfo?getfilepath="+filepath);
	       	
	       	
	            $("#imgviewer-modal").modal("show");
	       /* }); */
	// $(".content-wrapper").html(data);
	}

	});
	});
/* }); */

// printable contents
$.fn.extend({
	print: function() {
		var frameName = 'printIframe';
		var doc = window.frames[frameName];
		if (!doc) {
			$('<iframe>').hide().attr('name', frameName).appendTo(document.body);
			doc = window.frames[frameName];
		}
		doc.document.body.innerHTML = this.html();
		doc.window.print();
		return this;
	}
});

// img zoom in and zoom out

$(document).ready(function() {
	$('#zoom-in').click(function() {
		$('#img-iframe').width($('#img-iframe').width() * 1.2)
		$('#img-iframe').height($('#img-iframe').height() * 1.2)

	})
	$('#zoom-out').click(function() {
		$('#img-iframe').width($('#img-iframe').width() / 1.2)
		$('#img-iframe').height($('#img-iframe').height() / 1.2)

	})
});



// Party Profile delete page
function deleteentrydetails(id) {

    if (confirm("Are you sure?, Do you want to delete this entry?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeleteEntryDetails",
    		type:"post",
    		data:"values="+value,
    		async: false,
    		success:function(data){
    		$(".content-wrapper").html(data);
    		}
    		
    		});
    }
    return false;
}

// date range employee expense report
$(document).ready(function(){
	  $("#daterangeempexpense").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"empdaterangeexpensereport.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

// table view of get range based info page
function subcateviewreports()
{
$(document).ready(function() {
		   let subcatid=$('#subcate').val();
		   let subcategoryname=$("#subcate>option:selected").text();
	       let dategetone=$('#atdateone').val();
	       let dategettwo=$('#atdatetwo').val();
					$.ajax({
						        type:"POST",
						        url:"empdaterangeexpensereport.jsp",
						        async: false,
						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&subcateid="+subcatid+"&subcategoryname="+subcategoryname,
						        success: function(data){
						        $('.content-wrapper').html(data);
						   }
						 });
						return true;
		         });
}

// PDF file view form
function reportviewinmodal(filepath)
{
$(document).ready(function(){
	$.ajax({
			data:"filepathtoview="+filepath,
	url:"empdaterangeexpensereport.jsp?filepathtoview="+filepath,
	
	type:"get",	
	async: false,
	success:function(data){
		
	       	$("#pdf-iframe").attr("src", "GetPartyPDFFileInfo?getfilepath="+filepath);
	            $("#pdfviewer-modal").modal("show");
	     }

	});
	});
/* }); */
}

// img file view form
function  imgreportviewinmodal(filepath)
{
/*
 * $(document).ready(function(){
 * 
 * $(".imgreportviewinmodal").click(function(){
 */
		// var filepath=$(this).attr('id');
		 var billno = $(this).closest("tr").find(".billno").text();
		/* alert(billno); */
		  var datevalue = $(this).closest("tr").find(".datevalue").text();
		  /* alert(datevalue); */
		$.ajax({
			data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
	url:"empdaterangeexpensereport.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
	
	type:"get",	
	async: false,
	success:function(data){
		
		
	     /* $("#view-pdf-btn").click(function() { */
	       	$("#img-iframe").attr("src", "GetPartyJPGFileInfo?getfilepath="+filepath);
	       	
	       	
	            $("#imgviewer-modal").modal("show");
	       /* }); */
	// $(".content-wrapper").html(data);
	}

		});
// });
// });
}
// img zoom in and zoom out

$(document).ready(function() {
	$('#zoom-in1').click(function() {
		$('#img-iframe').width($('#img-iframe').width() * 1.2)
		$('#img-iframe').height($('#img-iframe').height() * 1.2)

	})
	$('#zoom-out1').click(function() {
		$('#img-iframe').width($('#img-iframe').width() / 1.2)
		$('#img-iframe').height($('#img-iframe').height() / 1.2)

	})
});


// date range employee expense month wise sum report
$(document).ready(function(){
	  $("#mthwiseentrysum").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"empdaterangemothsumcheckup.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function empsumofmonthlyentry()
{
$(document).ready(function() {
		  // let subcatid=$('#subcate').val();
		  // let subcategoryname=$("#subcate>option:selected").text();
	       let dategetone=$('#atdateone').val();
	       let dategettwo=$('#atdatetwo').val();
					$.ajax({
						        type:"POST",
						        url:"empdaterangemothsumcheckup.jsp",
						        async: false,
						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
						        success: function(data){
						        $('.content-wrapper').html(data);
						   }
						 });
						return true;
		         });
}

// date range employee expense month wise sub category wise sum report
$(document).ready(function(){
	  $("#monthwisesubcatesum").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"empdaterangesubcatewiseexpensereport.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function getsumofsubcatemonthentry()
{
	$(document).ready(function() {
		   let subcatid=$('#subcate').val();
		   let subcategoryname=$("#subcate>option:selected").text();
	       let dategetone=$('#atdateone').val();
	       let dategettwo=$('#atdatetwo').val();
					$.ajax({
						        type:"POST",
						        url:"empdaterangesubcatewiseexpensereport.jsp",
						        async: false,
						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&subcateid="+subcatid+"&subcategoryname="+subcategoryname,
						        success: function(data){
						        $('.content-wrapper').html(data);
						   }
						 });
						return true;
		         });
}


// category page
 $(document).ready(function(){ 
	  $("#accounttype").unbind("click").click(function(e){
	  e.preventDefault();
	  e.stopPropagation();
$.ajax({url: "accounttype.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
}});
});
 });
 
// add Accounttype
 function addaccounttype()
 {
		var accounttype = $("#typeaccounttype").val();
 		var description=$("#description").val();
 		var sta=$("#selectstatus").val();
 		
	      if(accounttype === 'null' || accounttype === '' || accounttype === null || accounttype===0)
	 	{
	 	alert("Enter Proper account type");
	 	$('#typeaccounttype').addClass('green-border');
	 		return false;
	 	}
	      else if(description === 'null' || description === '' || description === null || description===0)
	    	  {
	    	 alert("Enter proper description");
	 	 	$('#description').addClass('green-border');
	 	 	$('#typeaccounttype').removeClass('green-border');
	 	 		return false;
	    	  
	    	  }
	      else if(sta === 'null' || sta === '' || sta === null || sta===0)
    	  {
    	 alert("Select proper status");
 	 	$('#typeaccounttype').removeClass('green-border');
 	 	$('#description').removeClass('green-border');
 	 	$('#selectstatus').addClass('green-border');
 	 		return false;
    	  
    	  }
	      
	      else{
	    	  var dataString="accounttype="+accounttype+"&description="+description+"&catstatus="+sta;
	    		$('#typeaccounttype').removeClass('green-border');
	     	 	$('#description').removeClass('green-border');
	     	 	$('#selectstatus').removeClass('green-border'); 
 	$.ajax({
        type:"POST",
         url:"AddAccounttype",
         async: false,
         data: dataString,
         
         success: function(data){
    
         $('.content-wrapper').html(data);
         }
 	  });

 		      }
 	  
 	 }
 
 // add opening balance
 function addopeningbalance()
 {
	/* $(document).ready(function() { */
		   let actype=$('#actype').val();
		 let actypename=$("#actype>option:selected").text();
		 let obamount=$('#obamount').val();
		 
	      if(actype === 'null' || actype === '' || actype === null || actype===0)
	 	{
	 	alert("Select Proper Account type");
	 	$('#actype').addClass('green-border');
	 		return false;
	 	}
	      else if(obamount === 'null' || obamount === '' || obamount === null || obamount===0)
		 	{
		 	alert("Select Proper opening balance amount");
		 	$('#obamount').addClass('green-border');
		 	$('#actype').removeClass('green-border');
		 		return false;
		 	}
	     
	      else{
	    	  $('#actype').removeClass('green-border');
	    	$('#obamount').removeClass('green-border');
					$.ajax({
						        type:"POST",
						        url:"AddAccountLedger",
						        async: false,
						        data: "actyid="+actype+"&actypename="+actypename+"&amount="+obamount,
						        success: function(data){
						        $('.content-wrapper').html(data);
						   }
						 });
	      }
						return true;
		         /* }); */
 }
 
 
 // category update
 $(document).ready(function(){
 	
 	$(".editaccounttype").click(function(){
 			  
 	/* $("#updatedept-modal").modal("show") */
 		 var actyid=$(this).attr('id'); 
 	$.ajax({
 	url:"accounttype.jsp",
 	type:"post",
 	data:"actyid="+actyid,
 	async: false,
 	success:function(data){
 	$(".content-wrapper").html(data);
 	}
 	});
 	});
 });
 // category update details
 function updateaccounttype()
 {
 	var dataString1;
 var isFormValid1;
 $(document).ready(function() {
 	
 $(".modal-body #updatedeptmodal input,select").each(function(e){
 	
 	
 	
 	var actyid=$("#uactyid").val(); 
 	var accounttype = $("#uaccounttype").val();
 	var sta1=$("#uselectstatus").val();
 	var description1=$("#udescription").val();
 	
 	if(accounttype==""){
 		
 		alert("Enter Account type");
 		 $("#ucate").focus();
 		return false;
 		}
 	
 	   
 	   if(description1==""){
 			 alert("Enter Description");
 			 $("#udescription").focus();
 			return false;
 		}
 	   
 	   
 	   if(sta1==""){
 			 alert("Select any one status");
 			 $("#uselectstatus").focus();
 			return false;
 		}
 	   dataString1="actyid="+actyid+"&accounttype="+accounttype+"&description="+description1+"&depstatus="+sta1;
 	  $.ajax({
        type:"POST",
         url:"UpdateAccounttypeDetails",
         async: false,
         data: dataString1,
         
         success: function(data){
         	
         	isFormValid1=data;
         	 $("#updateyearbtn").attr("disabled", true);
         	       $('.content-wrapper').html(data);
    }
  });
 e.preventDefault();
 return true;
 });

 });
 return isFormValid1;
  } 

 // single category delete
 function deleteitemacounttype(id) {

     if (confirm("Are you sure?, Do you want to delete this item?")) {
     	var value=id;
     	
     		$.ajax({
     		url:"DeleteAccounttype",
     		type:"post",
     		data:"values="+value,
     		async: false,
     		success:function(data){
     		$(".content-wrapper").html(data);
     		}
     		
     		});
     }
     return false;
 }
 
 
 
 function blinkme(selector)
 {
	 $(selector).fadeOut('slow',function(){
		 $(this).fadeIn('slow',function(){
			 blinkme(this);
			 
		 })
		 
	 })
 }
  blinkme('.blinkme');
  
// Self Transfer amount
  $(document).ready(function(){ 
 	  $("#selftransfer").unbind("click").click(function(e){
 	  e.preventDefault();
 	  e.stopPropagation();
 $.ajax({url: "selftransfer.jsp", async: false, success: function(result){
   $(".content-wrapper").html(result);
 }});
 });
  });
  
// get debited from account balance
  function getdebitbalance(actyid)
  {
	  let crto=$('#crto').val();
		 if(crto===actyid)
			 {
			 alert("same account not allowed");
			 $('#debitbalance').val('error');
			 return false;
			 }
		 else
			 {
  			$.ajax({
  				method:"GET",
  			data:"actyid="+actyid,
  	url:"GetDrFromBal?actyid="+actyid,
    dataType: 'json',
  		
  	async: false,
  	success:function(json){
  		var info1=json.data;
        if(info1 == 0)
        	{
        	 $('#debitbalance').val('No Records');
        	}
        else
        	{
        	$.each(info1, function(index, element) {
                var info = element.jsonString;
                $.each(info1, function(index, element) {
                });
                $('#debitbalance').val(element.actydefrbalance);
        	 });
        	}
  		 
  	},
  	async: false,
    global: false,
    
    error: function () {
    	$('#debitbalance').val('error');
    	               }
  	});
			 }				
  }
  
  
  function getaddebitbalance(actyid)
  {
	  let crto=$('#crto').val();
		 if(crto===actyid)
			 {
			 alert("same account not allowed");
			 $('#debitbalance1').val('error');
			 return false;
			 }
		 else
			 {
  			$.ajax({
  				method:"GET",
  			data:"actyid="+actyid,
  	url:"GetDrFromBal?actyid="+actyid,
    dataType: 'json',
  		
  	async: false,
  	success:function(json){
  		var info1=json.data;
        if(info1 == 0)
        	{
        	 $('#debitbalance1').val('No Records');
        	}
        else
        	{
        	$.each(info1, function(index, element) {
                var info = element.jsonString;
                $.each(info1, function(index, element) {
                });
                $('#debitbalance1').val(element.actydefrbalance);
        	 });
        	}
  		 
  	},
  	async: false,
    global: false,
    
    error: function () {
    	$('#debitbalance1').val('error');
    	               }
  	});
			 }				
  }
  
  function getsaladdebitbalance(actyid)
  {
	  let crto=$('#crto').val();
		 if(crto===actyid)
			 {
			 alert("same account not allowed");
			 $('#debitbalance').val('error');
			 return false;
			 }
		 else
			 {
  			$.ajax({
  				method:"GET",
  			data:"actyid="+actyid,
  	url:"GetDrFromBal?actyid="+actyid,
    dataType: 'json',
  		
  	async: false,
  	success:function(json){
  		var info1=json.data;
        if(info1 == 0)
        	{
        	 $('#saladdebitbalance').val('No Records');
        	}
        else
        	{
        	$.each(info1, function(index, element) {
                var info = element.jsonString;
                $.each(info1, function(index, element) {
                });
                $('#saladdebitbalance').val(element.actydefrbalance);
        	 });
        	}
  		 
  	},
  	async: false,
    global: false,
    
    error: function () {
    	$('#saladdebitbalance').val('error');
    	               }
  	});
			 }				
  }
  
// get credited account balance
  function getcrebalance(actyid)
  {
	 let drvalue=$('#drfrom').val();
	 if(drvalue===actyid)
		 {
		 alert("same account not allowed");
		 $('#crbalance').val('error');
		 return false;
		 }
	 else if(drvalue===null || drvalue===""||drvalue==="null")
		 {
		 alert("Select Which account you need to debit");
		 $('#drfrom').addClass('green-border');
		 return false;
		 }
	 else
		 {
		 $('#drfrom').removeClass('green-border');
  			$.ajax({
  				method:"GET",
  			data:"actyid="+actyid,
  	url:"GetDrFromBal?actyid="+actyid,
    dataType: 'json',
  		
  	async: false,
  	success:function(json){
  		var info1=json.data;
        if(info1 == 0)
        	{
        	 $('#crbalance').val('No Records');
        	}
        else
        	{
        	$.each(info1, function(index, element) {
                var info = element.jsonString;
                $.each(info1, function(index, element) {
                });
                $('#crbalance').val(element.actydefrbalance);
        	 });
        	}
  		 
  	},
  	async: false,
    global: false,
    
    error: function () {
    	$('#crbalance').val('error');
    	               }
  	});
		 }	
  }
  
  function transfercheckthevalue(amount)
  {
	  $('#debitbalance').removeClass('green-border');
	  $('#drfrom').removeClass('green-border');
	  $('#crto').removeClass('green-border');
	  
	  $('#amtbal').remove();
		$('.amtbal').remove();
		$('#amtbal').find('input').remove();
		
		$('#amtbal, .amtbal').find('label').remove();
		$("input[name='amtbal']").remove();
			
		$('#paymentstatus').remove();
		$('.paymentstatus').remove();
		$('#paymentstatus').find('input').remove();
		
		$('#paymentstatus, .paymentstatus').find('label').remove();
		$("input[name='paymentstatus']").remove();
		
	  let drvalue=$('#drfrom').val();
	  
	  let drfrombankname=$("#drfrom>option:selected").text();
	  let bankname=drfrombankname.includes('OD');
	  
	  let crvalue=$('#crto').val();
	  let debitaccamt=$('#debitbalance').val();
	  
	  let totalamount=$('#totalamount').val();
	  
	  let debitamt=parseFloat(debitaccamt);
	  let amountval=parseFloat(amount);
	  let totamt=parseFloat(totalamount);
	  
	  let difference=debitamt-amountval;
	  let balance=totamt-amountval;
	  let balamt=parseFloat(balance);
	  
	   if(bankname==true)
		   {
		   if((difference<-5000000) && (amountval>debitamt))
			  {
			    	alert("Limit exceed");
			    	$('#debitbalance').addClass('green-border');
			    	$('#transferamt').val('');
			    	$('#finalamount').val('');
			  }
			    else if(drvalue===null || drvalue===""||drvalue==="null")
				 {
				 alert("Select Which account you need to debit");
				 $('#drfrom').addClass('green-border');
				 return false;
				 }
			    else if(crvalue===null || crvalue===""||crvalue==="null")
				 {
				 alert("Select Which account you need to credit");
				 $('#crto').addClass('green-border');
				 $('#drfrom').removeClass('green-border');
				 return false;
				 }
			    else if(balamt>0)
			    	{
			    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
			    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-danger" id="paymentstatus" name="paymentstatus" disabled="disabled" value="PENDING"/></div>');
			    	}
			    else if(balamt<0)
		  	{
		  	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		  	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-success" id="paymentstatus" name="paymentstatus" disabled="disabled" value="ADVANCE"/></div>');
		  	}
			    else if(balamt==0)
		  	{
		  	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		  	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-primary" id="paymentstatus" name="paymentstatus" disabled="disabled" value="NILL BALANCE"/></div>');
		  	}
		   }
	   else
		   {
		   if(amountval>debitamt)
			  {
			    	alert("Limit exceed");
			    	$('#debitbalance').addClass('green-border');
			    	$('#transferamt').val('');
			    	$('#finalamount').val('');
			  }
			    else if(drvalue===null || drvalue===""||drvalue==="null")
				 {
				 alert("Select Which account you need to debit");
				 $('#drfrom').addClass('green-border');
				 return false;
				 }
			    else if(crvalue===null || crvalue===""||crvalue==="null")
				 {
				 alert("Select Which account you need to credit");
				 $('#crto').addClass('green-border');
				 $('#drfrom').removeClass('green-border');
				 return false;
				 }
			    else if(balamt>0)
			    	{
			    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
			    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-danger" id="paymentstatus" name="paymentstatus" disabled="disabled" value="PENDING"/></div>');
			    	}
			    else if(balamt<0)
		  	{
		  	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		  	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-success" id="paymentstatus" name="paymentstatus" disabled="disabled" value="ADVANCE"/></div>');
		  	}
			    else if(balamt==0)
		  	{
		  	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		  	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-primary" id="paymentstatus" name="paymentstatus" disabled="disabled" value="NILL BALANCE"/></div>');
		  	}
		   
		   }
	    // if(amountval>debitamt)
	  
	    
}
  
  function checkthevalue(amount)
    {
	  $('#debitbalance').removeClass('green-border');
	  $('#drfrom').removeClass('green-border');
	  $('#crto').removeClass('green-border');
	  
	  $('#amtbal').remove();
		$('.amtbal').remove();
		$('#amtbal').find('input').remove();
		
		$('#amtbal, .amtbal').find('label').remove();
		$("input[name='amtbal']").remove();
		
	
		$('#paymentstatus').remove();
		$('.paymentstatus').remove();
		$('#paymentstatus').find('input').remove();
		
		$('#paymentstatus, .paymentstatus').find('label').remove();
		$("input[name='paymentstatus']").remove();
		
	  let drvalue=$('#drfrom').val();
	  let crvalue=$('#crto').val();
	  let debitaccamt=$('#debitbalance').val();
	  
	  let getbankname=$("#drfrom>option:selected").text();
	  let bankname=getbankname.includes('OD');
	  
	  let totalamount=$('#totalamount').val();
	  
	  let debitamt=parseFloat(debitaccamt);
	  let amountval=parseFloat(amount);
	  let totamt=parseFloat(totalamount);
	  
	  let difference=debitamt-amountval;
	  let balance=totamt-amountval;
	  let balamt=parseFloat(balance);
	  
	  if(bankname==true)
	  {
	  if((difference<-5000000) && (amountval>debitamt))
	  {
	    	alert("Limit exceed");
	    	$('#debitbalance').addClass('green-border');
	    	$('#transferamt').val('');
	    	$('#finalamount').val('');
	  }
	    else if(drvalue===null || drvalue===""||drvalue==="null")
		 {
		 alert("Select Which account you need to debit");
		 $('#drfrom').addClass('green-border');
		 return false;
		 }
	    else if(crvalue===null || crvalue===""||crvalue==="null")
		 {
		 alert("Select Which account you need to credit");
		 $('#crto').addClass('green-border');
		 $('#drfrom').removeClass('green-border');
		 return false;
		 }
	    else if(balamt>0)
	    	{
	    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
	    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-danger" id="paymentstatus" name="paymentstatus" disabled="disabled" value="PENDING"/></div>');
	    	}
	    else if(balamt<0)
    	{
    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-success" id="paymentstatus" name="paymentstatus" disabled="disabled" value="ADVANCE"/></div>');
    	}
	    else if(balamt==0)
    	{
    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-primary" id="paymentstatus" name="paymentstatus" disabled="disabled" value="NILL BALANCE"/></div>');
    	}
	  }
	  else
		  {
		  if((amountval>debitamt))
		  {
		    	alert("Limit exceed");
		    	$('#debitbalance').addClass('green-border');
		    	$('#transferamt').val('');
		    	$('#finalamount').val('');
		  }
		    else if(drvalue===null || drvalue===""||drvalue==="null")
			 {
			 alert("Select Which account you need to debit");
			 $('#drfrom').addClass('green-border');
			 return false;
			 }
		    else if(crvalue===null || crvalue===""||crvalue==="null")
			 {
			 alert("Select Which account you need to credit");
			 $('#crto').addClass('green-border');
			 $('#drfrom').removeClass('green-border');
			 return false;
			 }
		    else if(balamt>0)
		    	{
		    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-danger" id="paymentstatus" name="paymentstatus" disabled="disabled" value="PENDING"/></div>');
		    	}
		    else if(balamt<0)
	    	{
	    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
	    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-success" id="paymentstatus" name="paymentstatus" disabled="disabled" value="ADVANCE"/></div>');
	    	}
		    else if(balamt==0)
	    	{
	    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
	    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-primary" id="paymentstatus" name="paymentstatus" disabled="disabled" value="NILL BALANCE"/></div>');
	    	}
		  
		  }
  }
  
  
  
  function checkadamountonserviceparty(amount)
  {
	  $('#debitbalance1').removeClass('green-border');
	  $('#drfrom1').removeClass('green-border');
	  $('#crto').removeClass('green-border');
	  
	  $('#amtbal').remove();
		$('.amtbal').remove();
		$('#amtbal').find('input').remove();
		
		$('#amtbal, .amtbal').find('label').remove();
		$("input[name='amtbal']").remove();
		
	
		$('#paymentstatus').remove();
		$('.paymentstatus').remove();
		$('#paymentstatus').find('input').remove();
		
		$('#paymentstatus, .paymentstatus').find('label').remove();
		$("input[name='paymentstatus']").remove();
		
	  let drvalue=$('#drfrom1').val();
	  let crvalue=$('#crto').val();
	  let debitaccamt=$('#debitbalance1').val();
	  
	  let totalamount=$('#totalamount1').val();
	  
	  let debitamt=parseFloat(debitaccamt);
	  let amountval=parseFloat(amount);
	  let totamt=parseFloat(totalamount);
	  
	  let difference=debitamt-amountval;
	  let balance=totamt-amountval;
	  let balamt=parseFloat(balance);
	  
	    if(amountval>debitamt)
	  {
	    	alert("Limit exceed");
	    	$('#debitbalance1').addClass('green-border');
	    	$('#transferamt').val('0');
	    	$('#finalamount1').val('0');
	  }
	    else if(drvalue===null || drvalue===""||drvalue==="null")
		 {
		 alert("Select Which account you need to debit");
		 $('#drfrom1').addClass('green-border');
		 return false;
		 }
	    else if(crvalue===null || crvalue===""||crvalue==="null")
		 {
		 alert("Select Which account you need to credit");
		 $('#crto').addClass('green-border');
		 $('#drfrom1').removeClass('green-border');
		 return false;
		 }
	    else if(balamt>0)
	    	{
	    	$('#finalamount1').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
	    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-danger" id="paymentstatus" name="paymentstatus" disabled="disabled" value="PENDING"/></div>');
	    	}
	    else if(balamt<0)
  	{
  	$('#finalamount1').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
  	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-success" id="paymentstatus" name="paymentstatus" disabled="disabled" value="ADVANCE"/></div>');
  	}
	    else if(balamt==0)
  	{
  	$('#finalamount1').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
  	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-primary" id="paymentstatus" name="paymentstatus" disabled="disabled" value="NILL BALANCE"/></div>');
  	}
  }
  
  function addtransferamount()
  {
	 let datevalue=$('#datevalue').val();
	 let drvalue=$('#drfrom').val();
	 let crvalue=$('#crto').val();
	  
	 let debitbankname=$("#drfrom>option:selected").text();
	 let creditbankname=$('#crto>option:selected').text();
	 
	 let debitaccamt=$('#debitbalance').val();
	 let creditamount=$('#crbalance').val();
	 let transferamont=$('#transferamt').val();
	 let description=$('#description').val();
	 
	 let debitamt=parseFloat(debitaccamt);
	 let postive=Math.abs(debitamt);
	 let creditamt=parseFloat(creditamount);
	 let amountval=parseFloat(transferamont);
	
	 let finaldebitamt=debitamt-amountval;
	 let finalcreditamt=creditamt+amountval;
	/*
	 * alert("Final debit account "+finaldebitamt); alert("final credit account
	 * is "+finalcreditamt); alert("transfered amount is "+amountval);
	 */
	
	 if(drvalue===null || drvalue===""||drvalue==="null")
	 {
	 alert("Select Which account you need to debit");
	 $('#drfrom').addClass('green-border');
	 return false;
	 }
    else if(crvalue===null || crvalue===""||crvalue==="null")
	 {
	 alert("Select Which account you need to credit");
	 $('#crto').addClass('green-border');
	 $('#drfrom').removeClass('green-border');
	 return false;
	 }
	 
    else if(description===null || description===""||description==="null")
	 {
	 alert("Select Which account you need to credit");
	 $('#description').addClass('green-border');
	 $('#drfrom').removeClass('green-border');
	 $('#crto').removeClass('green-border');
	 return false;
	 }
    else 
    	{
    	$.ajax({
		    type:"POST",
		     url:"AddSelfTransfer",
		     async: false,
		     data: "datevalue="+datevalue+"&drvalue="+drvalue+
		     "&crvalue="+crvalue+"&odebitaccamt="+debitaccamt+
		     "&ocreditamount="+creditamount+"&transferamont="+transferamont+
		     "&description="+description+"&debitbankname="+debitbankname+
		     "&creditbankname="+creditbankname,
		      success: function(data){
		      $('.content-wrapper').html(data);
		}
		});
    	
    	}
  }
  
// date range accounts ledger report
  $(document).ready(function(){
  	  $("#daterangeaccledger").unbind("click").click(function(e){
  	  e.preventDefault();
  	    e.stopPropagation();
  $.ajax({url:"daterangeaccountledgerreport.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
  }});
  });
  });

  // table view of get range based info page
  function accounttypeview()
  {
  $(document).ready(function() {
  		   let actyid=$('#drfrom').val();
  		   let accounttype=$("#drfrom>option:selected").text();
  	       let dategetone=$('#atdateone').val();
  	       let dategettwo=$('#atdatetwo').val();
  					$.ajax({
  						        type:"POST",
  						        url:"daterangeaccountledgerreport.jsp",
  						        async: false,
  						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&actyid="+actyid+"&accounttype="+accounttype,
  						        success: function(data){
  						        $('.content-wrapper').html(data);
  						   }
  						 });
  						return true;
  		         });
  }
  
// date range accounts ledger report
  $(document).ready(function(){
  	  $("#amounttypeledger").unbind("click").click(function(e){
  	  e.preventDefault();
  	    e.stopPropagation();
  $.ajax({url:"amounttypesumreports.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
  }});
  });
  });
  
  
  function totalsumofaccountreview()
  {
  $(document).ready(function() {
  		   let actyid=$('#drfrom').val();
  		   let accounttype=$("#drfrom>option:selected").text();
  	       let dategetone=$('#atdateone').val();
  	       let dategettwo=$('#atdatetwo').val();
  					$.ajax({
  						        type:"POST",
  						        url:"amounttypesumreports.jsp",
  						        async: false,
  						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&actyid="+actyid+"&accounttype="+accounttype,
  						        success: function(data){
  						        $('.content-wrapper').html(data);
  						   }
  						 });
  						return true;
  });
  }
  
  
  
// date range accounts ledger report
  $(document).ready(function(){
  	  $("#finalsumofledger").unbind("click").click(function(e){
  	  e.preventDefault();
  	    e.stopPropagation();
  $.ajax({url:"finalsumledger.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
  }});
  });
  });

  function finalsumofaccountreview()
  {
  $(document).ready(function() {
  		   // let actyid=$('#drfrom').val();
  		  // let accounttype=$("#drfrom>option:selected").text();
  	       let dategetone=$('#atdateone').val();
  	       let dategettwo=$('#atdatetwo').val();
  					$.ajax({
  						        type:"POST",
  						        url:"finalsumledger.jsp",
  						        async: false,
  						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
  						        success: function(data){
  						        $('.content-wrapper').html(data);
  						   }
  						 });
  						return true;
  });
  }
  
// Common Entry setup
  $(document).ready(function(){
  	  $("#commonentrysetup").unbind("click").click(function(e){
  	  e.preventDefault();
  	    e.stopPropagation();
  $.ajax({url:"commonentrysetup.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
  }});
  });
  });
  
  // add common entry for category list
  function addcategoryintocommonentry()
  {
  $(document).ready(function() {
  		   let catid=$('#catgoryid').val();
  		 let categoryname=$("#catgoryid>option:selected").text();
  		 let catetypeid=$('#aclassfication').val();
  		 let description=$('#description').val();
  		 
  	      if(catid === 'null' || catid === '' || catid === null || catid===0)
  	 	{
  	 	alert("Select Proper category name");
  	 	$('#catgoryid').addClass('green-border');
  	 		return false;
  	 	}
  	     
  	      else if(catetypeid=== 'null' || catetypeid === '' || catetypeid === null || catetypeid===0)
  	      {
  	    	alert("Select Proper classification");
  	  	 	$('#aclassfication').addClass('green-border');
  	  	$('#catgoryid').addClass('green-border');
  	  	 		return false;
  	    	  
  	      }
  	      
  	    else if(description=== 'null' || description === '' || description === null || description===0)
	      {
	    	alert("Enter proper description");
	  	 	$('#description').addClass('green-border');
	  	 	$('#aclassfication').removeClass('green-border');
	  	 	$('#catgoryid').removeClass('green-border');
	  	 		return false;
	    	  
	      }
  	      
  	      else{
  	    	$('#catgoryid').removeClass('green-border');
  	    	$('#aclassfication').removeClass('green-border');
	  	 	$('#catgoryid').removeClass('green-border');
  					$.ajax({
  						        type:"POST",
  						        url:"AddCommonEntrySetup",
  						        async: false,
  						        data: "catid="+catid+"&categoryname="+categoryname+"&catetypeid="+catetypeid+"&description="+description,
  						        success: function(data){
  						        $('.content-wrapper').html(data);
  						   }
  						 });
  	      }
  						return true;
  		         });
  }
  
  // delete common entried category item
  function deletecommonentry(id) {

	    if (confirm("Are you sure?, Do you want to remove this item?")) {
	    	var value=id;
	    	
	    		$.ajax({
	    		url:"DeleteCommonEntry",
	    		type:"post",
	    		data:"values="+value,
	    		async: false,
	    		success:function(data){
	    		$(".content-wrapper").html(data);
	    		}
	    		
	    		});
	    }
	    return false;
	}
  
  // account adjustment
   $(document).ready(function(){
  	  $("#accountadjustment").unbind("click").click(function(e){
  	  e.preventDefault();
  	    e.stopPropagation();
  $.ajax({url:"accountadjustment.jsp", async: false, success: function(result){
  $(".content-wrapper").html(result);
  }});
  });
  });
   
// account adjustment
   $(document).ready(function(){
   	
   	$(".addaccountadjustment").click(function(){
   	   	 var actyid=$(this).attr('id'); 
   	$.ajax({
   	url:"accountadjustment.jsp",
   	type:"post",
   	data:"actyid="+actyid,
   	async: false,
   	success:function(data){
   	$(".content-wrapper").html(data);
   	}
   	});
   	});
   });
   
   // add adjustments amount into accounts
   function checktheadjustment(amount)
   {
	  $('#ubalance').removeClass('green-border');
	  let balance=$('#ubalance').val();
	  let amounttype=$('#amttype').val();
	  let debitamt=parseFloat(balance);
	  let amountval=parseFloat(amount);
	  let difference=0.0;
	  switch(amounttype)
	  {
	  case 'credit':
		  difference=debitamt+amountval;
		  break;
	  case 'debit':
		  difference=debitamt-amountval;
		  break;
		  default:
			  alert('Properly select account type');
		  $('#amttype').addClass('green-border');
		  $('#adjustamount').val('0');
	  }
	  
	   if(debitamt===null || debitamt===""||debitamt==="null")
	  {
	    	alert("Select Which account type you need to adjust the amount");
	    	$('#ubalance').addClass('green-border');
	    	return false;
	    	// $('#transferamt').val('0');
	    	// $('#finalamount').val('0');
	  }
	   /*
		 * else if(debitamt===0) { alert("Try to add opening balance under
		 * general --> types module"); $('#ubalance').addClass('green-border');
		 * return false; }
		 */
	   
	   
	    else
		 {
	    	$('#ubalance').removeClass('green-border');
	    	$('#amttype').removeClass('green-border');
	    	$('#ufinbalance').val(difference);
		 }
 }
   
   // add amount adjustment for accounts
   function addadjustmentamount()
   {
 	
	 let actyid=$(':hidden#uactyid').val();
 	 let balance=$('#ubalance').val();
 	 let amounttype=$('#amttype').val();
 	 let adjustamount=$('#adjustamount').val();
 	  	
 	 if(actyid ===null || actyid===""|| actyid==="null" || actyid===0)
 	  {
 	    	alert("Refresh the page and try again");
 	    	$('#uaccounttype').addClass('green-border');
 	  }
 	 else if(balance===null || balance===""||balance==="null" ||balance===0)
 	 {
 	 alert("Try to add opening balance under general --> types module");
 	 $('#ubalance').addClass('green-border');
 	 return false;
 	 }
     else if(amounttype===null || amounttype===""||amounttype==="null")
 	 {
 	 alert("Select proper amount type");
 	 $('#amttype').addClass('green-border');
 	 $('#ubalance').removeClass('green-border');
 	 $('#uaccounttype').removeClass('green-border');
 	 return false;
 	 }
 	 
     else if(adjustamount===null || adjustamount===""||adjustamount==="null" ||adjustamount===0)
 	 {
 	 alert("Enter proper adjustment amount");
 	 $('#adjustamount').addClass('green-border');
 	 $('#amttype').removeClass('green-border');
 	 $('#ubalance').removeClass('green-border');
 	 $('#uaccounttype').removeClass('green-border');
 	 return false;
 	 }
     else 
     	{
     	$.ajax({
 		    type:"POST",
 		     url:"AddAccountAdjustmentLedger",
 		     async: false,
 		     data: "actyid="+actyid+"&balance="+balance+"&amounttype="+amounttype+"&adjustamount="+adjustamount,
 		      success: function(data){
 		      $('.content-wrapper').html(data);
 		}
 		});
     	
     	}
   }
   
// category type page

   	  $("#categorytype").unbind("click").click(function(e){
   	  e.preventDefault();
   	  e.stopPropagation();
   $.ajax({url: "categorytype.jsp", async: false, success: function(result){
     $(".content-wrapper").html(result);
   }});
   });
   	  
   	// add category classification
      function addclassification()
      {
    	
    	 
    	 let classfication=$('#classfication').val();
    	 let description=$('#description').val();
    	     	  	
    	 if(classfication ===null || classfication===""|| classfication==="null" || classfication===0)
    	  {
    	    	alert("Ente the category classification");
    	    	$('#classfication').addClass('green-border');
    	  }
    	 else if(description===null || description===""||description==="null" ||description===0)
    	 {
    	 alert("Try to add opening balance under general --> types module");
    	 $('#description').addClass('green-border');
    	 $('#classfication').removeClass('green-border');
    	 return false;
    	 }
        
        else 
        	{
        	 $('#description').removeClass('green-border');
        	 $('#classfication').removeClass('green-border');
        	$.ajax({
    		    type:"POST",
    		     url:"AddCategoryType",
    		     async: false,
    		     data: "classfication="+classfication+"&description="+description,
    		      success: function(data){
    		      $('.content-wrapper').html(data);
    		}
    		});
        	
        	}
      }
      
   // classification update
      $(document).ready(function(){
      	
      	$(".editclassification").click(function(){
      			  
      	/* $("#updatedept-modal").modal("show") */
      		 var catetypeid=$(this).attr('id'); 
      	$.ajax({
      	url:"categorytype.jsp",
      	type:"post",
      	data:"catetypeid="+catetypeid,
      	async: false,
      	success:function(data){
      	$(".content-wrapper").html(data);
      	}
      	});
      	});
      });
      // Classification update details
      function updatecategorytype()
      {
      	
      	var catetypeid=$("#udepid").val(); 
      	var uclassification = $("#uclassification").val();
     /*
		 * var sta1=$("#uselectstatus").val(); var
		 * description1=$("#udescription").val();
		 */
      	
      	if(uclassification===""){
      		
      		alert("Enter Classification");
      		 $("#uclassification").focus();
      		return false;
      		}
      	
      	   
      	  /*
			 * if(description1==""){ alert("Enter Description");
			 * $("#udescription").focus(); return false; }
			 * 
			 * 
			 * if(sta1==""){ alert("Select any one status");
			 * $("#uselectstatus").focus(); return false; }
			 */
      	   // dataString1="catetypeid="+catetypeid+"&uclassification="+uclassification+"&description="+description1+"&depstatus="+sta1;
      	dataString1="catetypeid="+catetypeid+"&uclassification="+uclassification;
      	  $.ajax({
             type:"POST",
              url:"UpdateCategoryTypeDetails",
              async: false,
              data: dataString1,
              
              success: function(data){
              	
              	
              	       $('.content-wrapper').html(data);
         }
       });
      // e.preventDefault();
   
       } 
   // single category delete
      function deleteclassification(id) {

          if (confirm("Are you sure?, Do you want to delete this item?")) {
          	var value=id;
          	
          		$.ajax({
          		url:"DeleteCategoryType",
          		type:"post",
          		data:"values="+value,
          		async: false,
          		success:function(data){
          		$(".content-wrapper").html(data);
          		}
          		
          		});
          }
          return false;
      }
      
      
      
   // bank charges entry
   	  $("#bankchargesentry").unbind("click").click(function(e){
   	  e.preventDefault();
   	  e.stopPropagation();
   	  $.ajax({url: "bankchargesentry.jsp", 
   		  async: false, 
   		  success: function(result){
   	  $(".content-wrapper").html(result);
   }});
   });
   	  
   // employee expense attachment
   	function addbankexpenseattchment()
   	{
   		 let catid=$('#catgoryid').val();
   		 let categoryname=$("#catgoryid>option:selected").text();
   		 let classification=$('#ceclassification').val();
   		 let classificationname=$("#ceclassification>option:selected").text();
   		 let subcate=$('#subcate').val();
   		 let subcategoryname=$("#subcate>option:selected").text();
   		 let debitbalance=$('#debitbalance').val();
   		 let radiovalue=$("input:radio[name='categoryofno']:checked").val();
   		 let invocieno=$('#invocieno').val();
   		 let transactiondate=$('#transactiondate').val();
   		 let datevalue=$('#datevalue').val();
   		 let finalamount=$('#finalamount').val();
   		 let description=$('#description').val();
   		 let actyid=$('#drfrom').val();
   		 let finalinvoice= radiovalue+invocieno;
   		 let combinedescription=categoryname+" "+classificationname+" "+subcategoryname;
   			
   				 var fd = new FormData();  
   		 
   		/*
		 * var form = $("#sampleUploadFrm")[0]; var data = new FormData(form);
		 */
   	     
   		// let filesize=($("#attachmentfile")[0].files[0].size / 1024);
   		
   		// let filesize=$("#attachmentfile")[0].files[0].size;
   		 // alert(filesize);
   		let dateInMillisecs = Date.now();
   		let newname=subcategoryname+dateInMillisecs;
   		/* alert("new name "+newname) */
   		
   		
   		fd.append('file', $('#attachmentfile')[0].files[0] );
   	// fd.append('newname', $('[name="attachmentfile"]').val() );
   		if (catid==='null' || catid===''|| catid===null || catid===0 || catid===undefined)
   		{
   		$('#catgoryid').addClass('green-border');
   		alert("select category type");
   		return false;
   		}
   		
   		else if (subcate==='null' || subcate===''|| subcate===null || subcate===0 || subcate===undefined)
   		{
   		$('#subcate').addClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		alert("select sub category type");
   		return false;
   		}
   		
   		
   		else if (classification==='null' || classification===''|| classification===null || classification===0 || classification===undefined)
   		{
   		$('#ceclassification').addClass('green-border');
   		$('#subcate').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		alert("select sub category type");
   		return false;
   		}
   		
   		else if (radiovalue==='null' || radiovalue===''|| radiovalue===null || radiovalue===0 || radiovalue===undefined)
   		{
   		$('#typegroup').addClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("select concern type");
   		$('#invocieno').val("")
   		return false;
   		}
   			
   		else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
   		{
   		$('#invocieno').addClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("Enter proper bill no");
   		return false;
   		}
   		
   		else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
   		{
   		$('#datevalue').addClass('green-border');
   		$('#invocieno').removeClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("select Proper date");
   		return false;
   		}
   		
   		
   		else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
   		{
   		$('#datevalue').removeClass('green-border');
   		$('#transactiondate').addClass('green-border');
   		$('#invocieno').removeClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("select Proper date");
   		return false;
   		}
   		
   		else if ($('#attachmentfile').get(0).files.length === 0) {
   			alert("Attach concern file");
   			$('#attachmentfile').addClass('green-border');
   			$('#transactiondate').removeClass('green-border');
   			$('#ceclassification').removeClass('green-border');
   			$('#datevalue').removeClass('green-border');
   			$('#invocieno').removeClass('green-border');
   			$('#typegroup').removeClass('green-border');
   			$('#catgoryid').removeClass('green-border');
   			$('#subcate').removeClass('green-border');
   			return false;
   		}
   		else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
   		{
   		$('#datevalue').removeClass('green-border');
   		$('#drfrom').addClass('green-border');
   		$('#attachmentfile').removeClass('green-border');
   		$('#transactiondate').removeClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#invocieno').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("select Proper account type");
   		return false;
   		}
   		
   		else if (debitbalance==='null' || debitbalance===''|| debitbalance===null || debitbalance===0 || debitbalance===undefined)
   		{
   		$('#datevalue').removeClass('green-border');
   		$('#drfrom').addClass('green-border');
   		$('#attachmentfile').removeClass('green-border');
   		$('#transactiondate').removeClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#invocieno').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("select account type");
   		return false;
   		}
   	/*
	 * else if(filesize>5000) { $('#datevalue').removeClass('green-border');
	 * $('#invocieno').removeClass('green-border');
	 * $('#typegroup').removeClass('green-border');
	 * $('#catgoryid').removeClass('green-border');
	 * $('#subcate').removeClass('green-border'); alert("Maximum file size must
	 * be 5 MB or attach concern file");
	 * $('#attachmentfile').addClass('green-border'); return false; }
	 */
   		 
   		
   		
   		else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
   		{
   			$('#finalamount').addClass('green-border');	
   			$('#attachmentfile').removeClass('green-border');
   		$('#datevalue').removeClass('green-border');
   		$('#ceclassification').removeClass('green-border');
   		$('#transactiondate').removeClass('green-border');
   		$('#invocieno').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		alert("select Proper Amount");
   		return false;
   		}
   		
   		else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
   		{
   			$('#finalamount').removeClass('green-border');	
   			$('#attachmentfile').removeClass('green-border');
   			$('#ceclassification').removeClass('green-border');
   		$('#datevalue').removeClass('green-border');
   		$('#invocieno').removeClass('green-border');
   		$('#transactiondate').removeClass('green-border');
   		$('#typegroup').removeClass('green-border');
   		$('#catgoryid').removeClass('green-border');
   		$('#subcate').removeClass('green-border');
   		$('#description').addClass('green-border');	
   		alert("select Proper Description");
   		return false;
   		}
   		else
   			{
   			
   			$('#datevalue').removeClass('green-border');
   			$('#invocieno').removeClass('green-border');
   			$('#typegroup').removeClass('green-border');
   			$('#ceclassification').removeClass('green-border');
   			$('#transactiondate').removeClass('green-border');
   			$('#catgoryid').removeClass('green-border');
   			$('#subcate').removeClass('green-border');
   			$('#description').removeClass('green-border');	
   			$('#finalamount').removeClass('green-border');
   			$('#attachmentfile').removeClass('green-border');
   		$.ajax({
   		url: 'AddBankExpenseEntry?catid='+catid+"&subcate="+subcate+"&finalinvoice="+finalinvoice+
   		"&datevalue="+datevalue+"&finalamount="+finalamount+"&debitbalance="+debitbalance+"&classification="+classification+
   		"&description="+description+"&categoryname="+categoryname+"&classificationname="+classificationname+"&transactiondate="+transactiondate+
   		"&subcategoryname="+subcategoryname+"&actyid="+actyid+"&combinedescription="+combinedescription,
   		data: fd,
   		type: 'POST',
   		processData: false,
   		contentType: false,
   		success: function(data){
   			$(".content-wrapper").html(data);
   		  }
   		});
   		
   	
   		
   		
   	}
   	}
   	
 // delete bank expenses delete page
   	function deletebankentrydetails(id) {

   	    if (confirm("Are you sure?, Do you want to delete this entry?")) {
   	    	var value=id;
   	    	
   	    		$.ajax({
   	    		url:"DeleteBankEntryDetails",
   	    		type:"post",
   	    		data:"values="+value,
   	    		async: false,
   	    		success:function(data){
   	    		$(".content-wrapper").html(data);
   	    		}
   	    		
   	    		});
   	    }
   	    return false;
   	}
   	
   	
	function deletedatereportentrydetails(id) {

   	    if (confirm("Are you sure?, Do you want to delete this entry?")) {
   	    	var value=id;
   	    	
   	    		$.ajax({
   	    		url:"DeleteDateBasedReportEntryDetails",
   	    		type:"post",
   	    		data:"values="+value,
   	    		async: false,
   	    		success:function(data){
   	    		$(".content-wrapper").html(data);
   	    		}
   	    		
   	    		});
   	    }
   	    return false;
   	}
	
	// Expense Common entry's page
	$(document).ready(function(){
		  $("#mobileentry").unbind("click").click(function(e){
		  e.preventDefault();
		    e.stopPropagation();
	$.ajax({url:"mobileentry.jsp", async: false, success: function(result){
	$(".content-wrapper").html(result);
	}});
	});
	});
	
	// Expense Common entry's page
	$(document).ready(function(){
		  $("#purchaseentry").unbind("click").click(function(e){
		  e.preventDefault();
		    e.stopPropagation();
	$.ajax({url:"purchaseentry.jsp", async: false, success: function(result){
	$(".content-wrapper").html(result);
	}});
	});
	});
	
	function addpurchaseentry()
	{
		 let parid=$('#legalname').val();
		 let legalname=$("#legalname>option:selected").text();
		 let partbalamt=$('#partbalamt').val();
		 let invocieno=$('#invocieno').val();
		 let datevalue=$('#datevalue').val();
		 let billamount=$('#billamount').val();
		 let finalamount=0.0;
		 let description=$('#description').val();
		 let finalinvoice= invocieno;
		 let combinedescription="Purchase Party "+"_"+legalname;
			
				 var fd = new FormData();  
		 
		let dateInMillisecs = Date.now();
		let newname=legalname+dateInMillisecs;
		
		
		fd.append('file', $('#attachmentfile')[0].files[0] );
		if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
		{
		$('#parid').addClass('green-border');
		alert("select Proper party name");
		return false;
		}
		
		else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
		{
		$('#invocieno').addClass('green-border');
		// $('#ceclassification').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#parid').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		alert("Enter proper bill no");
		return false;
		}
		
		else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
		{
		$('#datevalue').addClass('green-border');
		$('#invocieno').removeClass('green-border');
		// $('#ceclassification').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#parid').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		alert("select Proper date");
		return false;
		}
		
		
		else if ($('#attachmentfile').get(0).files.length === 0) {
			alert("Attach concern file");
			$('#attachmentfile').addClass('green-border');
			
			$('#datevalue').removeClass('green-border');
			$('#invocieno').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#parid').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			return false;
		}
			
		else if (billamount==='null' || billamount===''|| billamount===null || billamount==0 || billamount===undefined)
		{
			$('#finalamount').removeClass('green-border');	
			$('#attachmentfile').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
		$('#datevalue').removeClass('green-border');
		$('#invocieno').removeClass('green-border');
		
		$('#parid').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		$('#billamount').addClass('green-border');	
		alert("Enter Bill amount");
		return false;
		}
		
		else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
		{
			$('#finalamount').removeClass('green-border');	
			$('#attachmentfile').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
		$('#datevalue').removeClass('green-border');
		$('#invocieno').removeClass('green-border');
		$('#billamount').removeClass('green-border');	
		$('#parid').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		$('#description').addClass('green-border');	
		alert("Enter Proper Description");
		return false;
		}
		else
			{
			
			$('#datevalue').removeClass('green-border');
			$('#invocieno').removeClass('green-border');
			$('#parid').removeClass('green-border');
			$('#description').removeClass('green-border');	
			$('#finalamount').removeClass('green-border');
			$('#billamount').removeClass('green-border');	
			$('#attachmentfile').removeClass('green-border');
		$.ajax({
		url: 'AddPurchaseEntry?parid='+parid+"&legalname="+legalname+"&finalinvoice="+finalinvoice+
		"&datevalue="+datevalue+"&finalamount="+finalamount+"&partbalamt="+partbalamt+
		"&description="+description+"&billamount="+billamount,
		data: fd,
		type: 'POST',
		processData: false,
		contentType: false,
		success: function(data){
			$(".content-wrapper").html(data);
		  }
		});
		
	}
	}
	
	
	
	function addpurchasepartypaidamountentry()
	{
		 let parid=$('#legalname1').val();
		 let legalname=$("#legalname1>option:selected").text();
		 let totalpaidamount=$('#partpaidamt').val();
		 let invocieno=$('#invocieno1').val();
		 let transactiondate=$('#transactiondate1').val();
		 let actyid=$('#drfrom').val();
		 let debitbalance=$('#debitbalance').val();
		 let paidnowamount=$('#paidamountnow').val();
		
		 let description=$('#description1').val();
		 let combinedescription="Purchase Party's "+"_"+legalname+" Paid amount is Rs."+paidnowamount+ " voucher no "+invocieno;
			var fd = new FormData();  
		 let dateInMillisecs = Date.now();
		let newname=legalname+dateInMillisecs;
		
		fd.append('file', $('#attachmentfile1')[0].files[0] );
	
		if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
		{
		$('#legalname1').addClass('green-border');
		alert("select Proper Purchase party name");
		return false;
		}
					
		else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
		{
		$('#invocieno1').addClass('green-border');
		$('#legalname1').removeClass('green-border');
		alert("Enter proper bill no");
		return false;
		}
		
		else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
		{
		$('#transactiondate1').addClass('green-border');
		$('#invocieno1').removeClass('green-border');
		$('#legalname1').removeClass('green-border');
		alert("select Proper Transaction date");
		return false;
		}
		else if ($('#attachmentfile1').get(0).files.length === 0) {
			alert("Attach concern file");
			$('#attachmentfile1').addClass('green-border');
			$('#transactiondate1').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			return false;
		}
		else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
		{
		$('#transactiondate1').removeClass('green-border');
		$('#drfrom').addClass('green-border');
		$('#attachmentfile1').removeClass('green-border');
		// $('#ceclassification').removeClass('green-border');
		$('#invocieno1').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#legalname1').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		alert("select Proper Bank Account");
		return false;
		}
		
		
		else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
		{
		$('#datevalue1').removeClass('green-border');
		$('#transactiondate1').addClass('green-border');
		$('#attachmentfile1').removeClass('green-border');
		// $('#ceclassification').removeClass('green-border');
		$('#invocieno1').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#legalname1').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		alert("select Proper account type");
		return false;
		}
		
		else if (debitbalance==='null' || debitbalance===''|| debitbalance===null || debitbalance===0 || debitbalance===undefined)
		{
		
		$('#transactiondate1').removeClass('green-border');
		$('#drfrom').addClass('green-border');
		$('#attachmentfile1').removeClass('green-border');
		// $('#ceclassification').removeClass('green-border');
		$('#invocieno1').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#legalname1').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		alert("select Proper Bank Account");
		return false;
		}
		
		else if (paidnowamount==='null' || paidnowamount===''|| paidnowamount===null || paidnowamount==0 || paidnowamount===undefined)
		{
			$('#paidamountnow').addClass('green-border');	
			$('#attachmentfile1').removeClass('green-border');
			$('#transactiondate1').removeClass('green-border');
		
		$('#invocieno1').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#legalname1').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		alert("select Proper Amount");
		return false;
		}
		
		else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
		{
			$('#paidamountnow').removeClass('green-border');	
			$('#attachmentfile1').removeClass('green-border');
			$('#transactiondate1').removeClass('green-border');
			
		$('#transactiondate1').removeClass('green-border');
		$('#invocieno1').removeClass('green-border');
		// $('#typegroup').removeClass('green-border');
		$('#legalname1').removeClass('green-border');
		// $('#subcate').removeClass('green-border');
		$('#description1').addClass('green-border');	
		alert("select Proper Description");
		return false;
		}
		else
			{
			
			$('#transactiondate1').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#transactiondate1').removeClass('green-border');
			$('#parid1').removeClass('green-border');
			$('#description1').removeClass('green-border');	
			$('#paidamountnow').removeClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
		$.ajax({
		url: 'AddPurchasePartyPaidAmountEntry?parid='+parid+"&legalname="+legalname+"&finalinvoice="+invocieno+
		"&transactiondate="+transactiondate+"&paidnowamount="+paidnowamount+"&debitbalance="+debitbalance+
		"&description="+description+"&actyid="+actyid+"&combinedescription="+combinedescription+
		"&totalpaidamount="+totalpaidamount,
		data: fd,
		type: 'POST',
		processData: false,
		contentType: false,
		success: function(data){
			$(".content-wrapper").html(data);
		  }
		});
		
	}
	}
	
	
	// PDF file view form
/* $(document).ready(function(){ */
		
		$(".purchasefileviewinmodal").click(function(){
			 var filepath=$(this).attr('id'); 
			 // alert(filepath);
			$.ajax({
				data:"filepathtoview="+filepath,
		url:"purchaseentry.jsp?filepathtoview="+filepath,
		
		type:"post",	
		async: false,
		success:function(data){
			
			 
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#pdf-iframe").attr("src", "GetPartyPDFFileInfo?getfilepath="+filepath);
		            $("#pdfviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
	/* }); */


	// img file view form
	/* $(document).ready(function(){ */
		
		$(".purchaseimgviewinmodal").click(function(){
			 var filepath=$(this).attr('id'); 
			 var billno = $(this).closest("tr").find(".billno").text();
			/* alert(billno); */
			  var datevalue = $(this).closest("tr").find(".datevalue").text();
			  /* alert(datevalue); */
			$.ajax({
				data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		url:"purchaseentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		
		type:"post",	
		async: false,
		success:function(data){
			
			
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#img-iframe").attr("src", "GetPartyJPGFileInfo?getfilepath="+filepath);
		       	
		       	
		            $("#imgviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
	/* }); */
		
		// Party Profile delete page
		function deletepurchaseentrydetails(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchaseEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
	
		// date range purchase entry report
		$(document).ready(function(){
			  $("#daterangepurchaseentry").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"purchaseentrydaterangereport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		// table view of get date range based purchase report
		function partywisereportdaterange()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"purchaseentrydaterangereport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		// Party Profile delete page
		function deletepurchaseentrydaterangedetails(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchaseDateRangeEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// month based purchase entry report
		$(document).ready(function(){
			  $("#monthpurchaseentry").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"purchaseentrymonthreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function partywisereportmonthbased()
		{
			$(document).ready(function() {
				let parid=$('#parid').val();
				let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"purchaseentrymonthreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		// Sales Party's profile page
		$(document).ready(function(){
			  $("#salespartyprofile").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"salespartyprofile.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});

		// add Sales Party profile form

		function addsalespartyprofileform()
		{
			let lename=$('#lename').val();
		    let gstno=$('#gstno').val();
		    let otherno=$('#otherno').val();
		    let contactperson=$('#contactperson').val();
		    let contactno1=$('#contactno1').val();
		    let contactno2=$('#contactno2').val();
		    let emailid=$('#emailid').val();
		    let website=$('#website').val();
		    let address=$('#address').val();
		    
		  if(lename === 'null' || lename === '' || lename === null || lename ===0)
				{
				alert("Check these values");
				$('#lename').addClass('green-border');
				return false;
				}
		  
		  else if(gstno === 'null' || gstno === '' || gstno === null)
			{
			alert("Enter Sub Category Details");
			$('#gstno').addClass('green-border');
			$('#lename').removeClass('green-border');
			return false;
			}
		  else if(otherno === 'null' || otherno === '' || otherno===null || otherno == 0)
		  {
		  	$('#gstno').removeClass('green-border');
		  	$('#lename').removeClass('green-border');
		  alert("Enter is there anyother license no other wise enter NILL");
			$('#otherno').addClass('green-border');
		  return false;
		  }
		  
		  else if(contactperson==='null' || contactperson===''||contactperson===null)
		  {
		  alert("Enter Contact person name");

		  $('#contactperson').addClass('green-border');
		  $('#gstno').removeClass('green-border');
			$('#lename').removeClass('green-border');
			$('#otherno').removeClass('green-border');
		}
		  else if(contactno1==='null' || contactno1===''||contactno1===null)
		{
			  alert("Enter Primary Contact No.");

			  $('#contactno1').addClass('green-border');
			  $('#gstno').removeClass('green-border');
				$('#lename').removeClass('green-border');
				$('#otherno').removeClass('green-border');
				$('#contactperson').removeClass('green-border');
			}
		  else if(contactno2==='null' || contactno2===''||contactno2===null)
		  {
		  	  alert("Enter Secondary contact no.");

		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').addClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  
		  else if(emailid==='null' || emailid===''|| emailid===null)
		  {
		  	  alert("Enter proper email id");
		  	  	$('#emailid').addClass('green-border');
		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').removeClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  
		  else if(website==='null' || website===''|| website===null)
		  {
		  	  alert("Enter proper website");
		  	  	$('#website').addClass('green-border');
		  	  	$('#emailid').removeClass('green-border');
		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').removeClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  
		  else if(address==='null' || address===''|| address===null)
		  {
		  	  alert("Enter proper address");
		  	  	$('#address').addClass('green-border');
		  	  	$('#website').removeClass('green-border');
		  	  	$('#emailid').removeClass('green-border');
		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').removeClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  else{
			  	$('#address').removeClass('green-border');
			  	$('#website').removeClass('green-border');
			  	$('#emailid').removeClass('green-border');
			  	$('#contactno1').removeClass('green-border');
			  	$('#contactno2').removeClass('green-border');
			  	$('#gstno').removeClass('green-border');
				$('#lename').removeClass('green-border');
				$('#otherno').removeClass('green-border');
				$('#contactperson').removeClass('green-border');
		 
			   var dataString="address="+address+"&website="+website+"&emailid="+emailid
			   +"&contactno1="+contactno1+"&contactno2="+contactno2+"&gstno="+gstno+"&lename="+lename+
			   "&otherno="+otherno+"&contactperson="+contactperson;
			  $.ajax({
		     type:"POST",
		      url:"AddSalesPartyProfileDetails",
		      async: false,
		      data: dataString,
		      success: function(data){
		      $('.content-wrapper').html(data);
		 }
		});
		  }
		}



		// update sales party profile form
		$(document).ready(function(){
			
			$(".editsalespartyprofile").click(function(){
				 var parid=$(this).attr('id'); 
				// alert(parid);
				$.ajax({
			url:"salespartyprofile.jsp",
			data:"upparid="+parid,
			type:"post",	
			async: false,
			success:function(data){
			$(".content-wrapper").html(data);
			}

			});
			});
		});

		// update sales party profile details form
		function updatesalespartydetailprofileform()
		{
			let uparid=$("#hparid").val();
			
			let lename=$('#ulename').val();
		    let gstno=$('#ugstno').val();
		    let otherno=$('#uotherno').val();
		    let contactperson=$('#ucontactperson').val();
		    let contactno1=$('#ucontactno1').val();
		    let contactno2=$('#ucontactno2').val();
		    let emailid=$('#uemailid').val();
		    let website=$('#uwebsite').val();
		    let address=$('#uaddress').val();
		    
		  if(lename === 'null' || lename === '' || lename === null || lename ===0)
				{
				alert("Check these values");
				$('#lename').addClass('green-border');
				return false;
				}
		  
		  else if(gstno === 'null' || gstno === '' || gstno === null)
			{
			alert("Enter Sub Category Details");
			$('#gstno').addClass('green-border');
			$('#lename').removeClass('green-border');
			return false;
			}
		  else if(otherno === 'null' || otherno === '' || otherno===null || otherno == 0)
		  {
		  	$('#gstno').removeClass('green-border');
		  	$('#lename').removeClass('green-border');
		  alert("Enter is there anyother license no other wise enter NILL");
			$('#otherno').addClass('green-border');
		  return false;
		  }
		  
		  else if(contactperson==='null' || contactperson===''||contactperson===null)
		  {
		  alert("Enter Contact person name");

		  $('#contactperson').addClass('green-border');
		  $('#gstno').removeClass('green-border');
			$('#lename').removeClass('green-border');
			$('#otherno').removeClass('green-border');
		}
		  else if(contactno1==='null' || contactno1===''||contactno1===null)
		{
			  alert("Enter Primary Contact No.");

			  $('#contactno1').addClass('green-border');
			  $('#gstno').removeClass('green-border');
				$('#lename').removeClass('green-border');
				$('#otherno').removeClass('green-border');
				$('#contactperson').removeClass('green-border');
			}
		  else if(contactno2==='null' || contactno2===''||contactno2===null)
		  {
		  	  alert("Enter Secondary contact no.");

		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').addClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  
		  else if(emailid==='null' || emailid===''|| emailid===null)
		  {
		  	  alert("Enter proper email id");
		  	  	$('#emailid').addClass('green-border');
		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').removeClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  
		  else if(website==='null' || website===''|| website===null)
		  {
		  	  alert("Enter proper website");
		  	  	$('#website').addClass('green-border');
		  	  	$('#emailid').removeClass('green-border');
		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').removeClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  
		  else if(address==='null' || address===''|| address===null)
		  {
		  	  alert("Enter proper address");
		  	  	$('#address').addClass('green-border');
		  	  	$('#website').removeClass('green-border');
		  	  	$('#emailid').removeClass('green-border');
		  	  	$('#contactno1').removeClass('green-border');
		  	  	$('#contactno2').removeClass('green-border');
		  	  	$('#gstno').removeClass('green-border');
		  		$('#lename').removeClass('green-border');
		  		$('#otherno').removeClass('green-border');
		  		$('#contactperson').removeClass('green-border');
		  	}
		  else{
			  	$('#address').removeClass('green-border');
			  	$('#website').removeClass('green-border');
			  	$('#emailid').removeClass('green-border');
			  	$('#contactno1').removeClass('green-border');
			  	$('#contactno2').removeClass('green-border');
			  	$('#gstno').removeClass('green-border');
				$('#lename').removeClass('green-border');
				$('#otherno').removeClass('green-border');
				$('#contactperson').removeClass('green-border');
		 
			   var dataString="uaddress="+address+"&uwebsite="+website+"&uemailid="+emailid
			   +"&ucontactno1="+contactno1+"&ucontactno2="+contactno2+"&ugstno="+gstno+"&ulename="+lename+
			   "&uotherno="+otherno+"&ucontactperson="+contactperson+"&uparid="+uparid;
			  $.ajax({
		     type:"POST",
		      url:"UpdateSalesPartyProfileDetails",
		      async: false,
		      data: dataString,
		      success: function(data){
		      $('.content-wrapper').html(data);
		 }
		});
		  }
		}

		// Sales Party Profile delete page
		function deletesalespartydetails(id) {

		    if (confirm("Are you sure?, Do you want to delete this employee?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteSalesPartyDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Sales Entry starts
		
		// Sales entry's page
		$(document).ready(function(){
			  $("#salesentry").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"salesentry.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function addsalesentry()
		{
			 let parid=$('#legalname').val();
			 let legalname=$("#legalname>option:selected").text();
			 // let excessamount=$('#excessamt').val();
			 let balanceamount=$('#pendingamt').val();
			 // let grandtotalamount=$('#totalamount').val();
			 // let tdsamount=$('#tdsamt').val();
			// let remainingamt=$('#remamt').val();
			// let transactiondate=$('#transactiondate').val();
			/*
			 * let classification=$('#ceclassification').val(); let
			 * classificationname=$("#ceclassification>option:selected").text();
			 * let subcate=$('#subcate').val(); let
			 * subcategoryname=$("#subcate>option:selected").text();
			 */
			// let debitbalance=$('#debitbalance').val();
			// let
			// radiovalue=$("input:radio[name='categoryofno']:checked").val();
			 let invocieno=$('#invocieno').val();
			 let datevalue=$('#datevalue').val();
			 let billamount=$('#billamount').val();
			 let finalamount=0.0;
			 let description=$('#description').val();
			 // let actyid=$('#drfrom').val();
			// let finalinvoice= invocieno;
			 let combinedescription="Sales"+"_"+legalname;
			// let totalamount=$('#totalamount').val();
				
					 var fd = new FormData();  
			 
			/*
			 * var form = $("#sampleUploadFrm")[0]; var data = new
			 * FormData(form);
			 */
		     
			// let filesize=($("#attachmentfile")[0].files[0].size / 1024);
			
			// let filesize=$("#attachmentfile")[0].files[0].size;
			 // alert(filesize);
			let dateInMillisecs = Date.now();
			let newname=legalname+dateInMillisecs;
			/* alert("new name "+newname) */
			
			
			fd.append('file', $('#attachmentfile')[0].files[0] );
		// fd.append('newname', $('[name="attachmentfile"]').val() );
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#parid').addClass('green-border');
			alert("select Proper party name");
			return false;
			}
							
			else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
			{
			$('#invocieno').addClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#parid').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("Enter proper bill no");
			return false;
			}
			
			else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
			{
			$('#datevalue').addClass('green-border');
			$('#invocieno').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#parid').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
			
			
		/*
		 * else if (transactiondate==='null' || transactiondate===''||
		 * transactiondate===null || transactiondate===0 ||
		 * transactiondate===undefined) {
		 * $('#transactiondate').addClass('green-border');
		 * $('#invocieno').removeClass('green-border'); //
		 * $('#ceclassification').removeClass('green-border'); //
		 * $('#typegroup').removeClass('green-border');
		 * $('#parid').removeClass('green-border'); //
		 * $('#subcate').removeClass('green-border'); alert("select Proper
		 * date"); return false; }
		 */
			else if ($('#attachmentfile').get(0).files.length === 0) {
				alert("Attach concern file");
				$('#attachmentfile').addClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#transactiondate').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#parid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				return false;
			}
			/*
			 * else if (actyid==='null' || actyid===''|| actyid===null ||
			 * actyid===0 || actyid===undefined) {
			 * $('#datevalue').removeClass('green-border');
			 * $('#drfrom').addClass('green-border');
			 * $('#attachmentfile').removeClass('green-border'); //
			 * $('#ceclassification').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border');
			 * $('#transactiondate').removeClass('green-border'); //
			 * $('#typegroup').removeClass('green-border');
			 * $('#parid').removeClass('green-border'); //
			 * $('#subcate').removeClass('green-border'); alert("select Proper
			 * account type"); return false; }
			 * 
			 * else if (debitbalance==='null' || debitbalance===''||
			 * debitbalance===null || debitbalance===0 ||
			 * debitbalance===undefined) {
			 * $('#datevalue').removeClass('green-border');
			 * $('#drfrom').addClass('green-border');
			 * $('#attachmentfile').removeClass('green-border');
			 * $('#transactiondate').removeClass('green-border'); //
			 * $('#ceclassification').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border'); //
			 * $('#typegroup').removeClass('green-border');
			 * $('#parid').removeClass('green-border'); //
			 * $('#subcate').removeClass('green-border'); alert("select account
			 * type"); return false; }
			 */
			
		/*
		 * else if (totalamount==='null' || totalamount===''||
		 * totalamount===null || totalamount===0 || totalamount===undefined) {
		 * $('#billamount').addClass('green-border');
		 * $('#attachmentfile').removeClass('green-border');
		 * $('#datevalue').removeClass('green-border');
		 * $('#transactiondate').removeClass('green-border'); //
		 * $('#ceclassification').removeClass('green-border');
		 * $('#invocieno').removeClass('green-border'); //
		 * $('#typegroup').removeClass('green-border');
		 * $('#parid').removeClass('green-border'); //
		 * $('#subcate').removeClass('green-border'); alert("Enter proper bill
		 * maount"); return false; }
		 */
			
		/*
		 * else if (finalamount==='null' || finalamount===''||
		 * finalamount===null || finalamount===0 || finalamount===undefined) {
		 * $('#finalamount').addClass('green-border');
		 * $('#attachmentfile').removeClass('green-border');
		 * //$('#transactiondate').removeClass('green-border');
		 * $('#datevalue').removeClass('green-border'); //
		 * $('#ceclassification').removeClass('green-border');
		 * $('#invocieno').removeClass('green-border'); //
		 * $('#typegroup').removeClass('green-border');
		 * $('#parid').removeClass('green-border'); //
		 * $('#subcate').removeClass('green-border'); alert("select Proper
		 * Amount"); return false; }
		 */
			/*
			 * else if (tdsamt==='null' || tdsamt===''|| tdsamt===null ||
			 * tdsamt===undefined) { $('#typegroup1').addClass('green-border');
			 * $('#attachmentfile').removeClass('green-border');
			 * $('#transactiondate').removeClass('green-border');
			 * $('#datevalue').removeClass('green-border'); //
			 * $('#ceclassification').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border'); //
			 * $('#typegroup').removeClass('green-border');
			 * $('#parid').removeClass('green-border'); //
			 * $('#subcate').removeClass('green-border'); alert("Select TDS is
			 * applicable or not"); return false; }
			 */
			
			
			/*
			 * else if (remainingamt==='null' || remainingamt===''||
			 * remainingamt===null || remainingamt===undefined ) {
			 * $('#remamt').addClass('green-border');
			 * $('#billamount').addClass('green-border');
			 * $('#typegroup1').removeClass('green-border');
			 * $('#transactiondate').removeClass('green-border');
			 * $('#attachmentfile').removeClass('green-border');
			 * $('#datevalue').removeClass('green-border'); //
			 * $('#ceclassification').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border'); //
			 * $('#typegroup').removeClass('green-border');
			 * $('#parid').removeClass('green-border'); //
			 * $('#subcate').removeClass('green-border'); alert("Enter proper
			 * bill amount"); return false; }
			 * 
			 * else if (tdsamt==='null' || tdsamt===''|| tdsamt===null ||
			 * tdsamt===undefined) { $('#typegroup1').addClass('green-border');
			 * $('#attachmentfile').removeClass('green-border');
			 * $('#transactiondate').removeClass('green-border');
			 * $('#datevalue').removeClass('green-border'); //
			 * $('#ceclassification').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border'); //
			 * $('#typegroup').removeClass('green-border');
			 * $('#parid').removeClass('green-border'); //
			 * $('#subcate').removeClass('green-border'); alert("Select TDS is
			 * applicable or not"); return false; }
			 */
			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				// $('#finalamount').removeClass('green-border');
				$('#attachmentfile').removeClass('green-border');
				// $('#transactiondate').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
			$('#datevalue').removeClass('green-border');
			$('#invocieno').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#parid').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			$('#description').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			else
				{
				
				$('#datevalue').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				// $('#transactiondate').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				$('#parid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				$('#description').removeClass('green-border');	
				// $('#finalamount').removeClass('green-border');
				$('#attachmentfile').removeClass('green-border');
			$.ajax({
			url: 'AddSalesEntry?parid='+parid+"&legalname="+legalname+"&invocieno="+invocieno+
			"&datevalue="+datevalue+"&finalamount="+finalamount+
			"&description="+description+"&combinedescription="+
			combinedescription+"&billamount="+billamount+"&balanceamount="+balanceamount,
			data: fd,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		function addsalesadventry()
		{
			 let parid=$('#saladlegalname').val();
			 let legalname=$("#saladlegalname>option:selected").text();
			 let excessamount=$('#saladexcessamt').val();
			 let pendingamount=$('#saladpendingamt').val();
			 let transactiondate=$('#saladtransactiondate').val();
			 let debitbalance=$('#saladdebitbalance').val();
			 let invocieno=$('#saladinvocieno').val();
			 let datevalue=$('#saladdatevalue').val();
			 let advanceamt=$('#saladadvanceamount').val();
			 let receivedamt=$('#saladtotalamount').val();
			 let description=$('#saladdescription').val();
			 let actyid=$('#saladdrfrom').val();
			 let finalinvoice= invocieno;
			 let combinedescription="Sales"+"_"+"Advance Amount_"+legalname;
				
					 var fd = new FormData();  
						
			let dateInMillisecs = Date.now();
			let newname=legalname+dateInMillisecs;
			
			
			fd.append('file', $('#saladattachmentfile')[0].files[0] );
		
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#saladlegalname').addClass('green-border');
			alert("select Proper party name");
			return false;
			}
							
			else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
			{
			$('#saladinvocieno').addClass('green-border');
			
			$('#saladlegalname').removeClass('green-border');
			
			alert("Enter proper bill no");
			return false;
			}
			
			else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
			{
			$('#datevalue').addClass('green-border');
			$('#saladinvocieno').removeClass('green-border');
			$('#saladlegalname').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
						
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#saladtransactiondate').addClass('green-border');
			$('#saladinvocieno').removeClass('green-border');
			$('#saladlegalname').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
			else if ($('#saladattachmentfile').get(0).files.length === 0) {
				alert("Attach concern file");
				$('#saladattachmentfile').addClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#saladtransactiondate').removeClass('green-border');
				$('#saladinvocieno').removeClass('green-border');
				$('#saladlegalname').removeClass('green-border');
				return false;
			}
			else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
			{
			$('#datevalue').removeClass('green-border');
			$('#saladdrfrom').addClass('green-border');
			$('#saladattachmentfile').removeClass('green-border');
			$('#saladinvocieno').removeClass('green-border');
			$('#saladtransactiondate').removeClass('green-border');
			$('#saladlegalname').removeClass('green-border');
			alert("select Proper account type");
			return false;
			}
			
			else if (debitbalance==='null' || debitbalance===''|| debitbalance===null || debitbalance===0 || debitbalance===undefined)
			{
			$('#datevalue').removeClass('green-border');
			$('#saladdrfrom').addClass('green-border');
			$('#saladattachmentfile').removeClass('green-border');
			$('#saladtransactiondate').removeClass('green-border');
			$('#saladinvocieno').removeClass('green-border');
			$('#saladlegalname').removeClass('green-border');
			alert("select account type");
			return false;
			}
			
			else if (advanceamt==='null' || advanceamt===''|| advanceamt===null || advanceamt===0 || advanceamt===undefined)
			{
				$('#saladadvanceamount').addClass('green-border');	
				$('#saladattachmentfile').removeClass('green-border');
			$('#datevalue').removeClass('green-border');
			$('#saladtransactiondate').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#saladinvocieno').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#saladlegalname').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("Enter proper bill maount");
			return false;
			}
				
			
			else if (receivedamt==='null' || receivedamt===''|| receivedamt===null || receivedamt===0 || receivedamt===undefined)
			{
				$('#saladtotalamount').addClass('green-border');	
				$('#saladattachmentfile').removeClass('green-border');
				$('#saladadvanceamount').removeClass('green-border');	
			$('#datevalue').removeClass('green-border');
			$('#saladtransactiondate').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#saladinvocieno').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#saladlegalname').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("Enter proper bill maount");
			return false;
			}
			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#finalamount').removeClass('green-border');	
				$('#saladtotalamount').removeClass('green-border');
				$('#attachmentfile').removeClass('green-border');
				$('#saladtransactiondate').removeClass('green-border');
				$('#saladadvanceamount').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#saladinvocieno').removeClass('green-border');
			
			$('#saladlegalname').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			$('#description').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			else
				{
				
				$('#datevalue').removeClass('green-border');
				$('#saladinvocieno').removeClass('green-border');
				$('#saladadvanceamount').removeClass('green-border');
				$('#saladtotalamount').removeClass('green-border');
				$('#saladtransactiondate').removeClass('green-border');
				$('#saladlegalname').removeClass('green-border');
				$('#description').removeClass('green-border');	
				$('#finalamount').removeClass('green-border');
				$('#attachmentfile').removeClass('green-border');
			$.ajax({
			url: 'AddAdvanceSalesEntry?parid='+parid+"&legalname="+legalname+"&finalinvoice="+finalinvoice+"&advanceamt="+advanceamt+
			"&datevalue="+datevalue+"&receivedamt="+receivedamt+"&debitbalance="+debitbalance+
			"&description="+description+"&actyid="+actyid+"&combinedescription="+
			combinedescription+"&transactiondate="+transactiondate+
			"&excessamount="+excessamount+"&pendingamount="+pendingamount,
			data: fd,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		// PDF file view form
	/* $(document).ready(function(){ */
			
			$(".salesfileviewinmodal").click(function(){
				 var filepath=$(this).attr('id'); 
				/* alert(filepath); */
				$.ajax({
					data:"filepathtoview="+filepath,
			url:"salesentry.jsp?filepathtoview="+filepath,
			
			type:"post",	
			async: false,
			success:function(data){
				
				 
			     /* $("#view-pdf-btn").click(function() { */
			       	$("#pdf-iframe").attr("src", "GetSalesPartyPDFFileInfo?getfilepath="+filepath);
			            $("#pdfviewer-modal").modal("show");
			       /* }); */
			// $(".content-wrapper").html(data);
			}

			});
			});
		/* }); */


		// img file view form
		/* $(document).ready(function(){ */
			
			$(".salesimgviewinmodal").click(function(){
				 var filepath=$(this).attr('id'); 
				 var billno = $(this).closest("tr").find(".billno").text();
				/* alert(billno); */
				  var datevalue = $(this).closest("tr").find(".datevalue").text();
				  /* alert(datevalue); */
				$.ajax({
					data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			url:"salesentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			
			type:"post",	
			async: false,
			success:function(data){
				
				
			     /* $("#view-pdf-btn").click(function() { */
			       	$("#img-iframe").attr("src", "GetSalesPartyJPGFileInfo?getfilepath="+filepath);
			       	
			       	
			            $("#imgviewer-modal").modal("show");
			       /* }); */
			// $(".content-wrapper").html(data);
			}

			});
			});
		/* }); */
			
			// Sales Party Profile delete page
			function deletesalesentrydetails(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteSalesEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
		
			// date range Sales entry report
			$(document).ready(function(){
				  $("#daterangesalesentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"salesentrydaterangereport.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			// table view of get date range based purchase report
			function salespartywisereportdaterange()
			{
			$(document).ready(function() {
					   let parid=$('#parid').val();
					   let legalname=$("#parid>option:selected").text();
				       let dategetone=$('#atdateone').val();
				       let dategettwo=$('#atdatetwo').val();
								$.ajax({
									        type:"POST",
									        url:"salesentrydaterangereport.jsp",
									        async: false,
									        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
									        success: function(data){
									        $('.content-wrapper').html(data);
									   }
									 });
									return true;
					         });
			}
			
			// Party Profile delete page
			function deletesalesentrydaterangedetails(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteSalesDateRangeEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			// month based purchase entry report
			$(document).ready(function(){
				  $("#monthsalesentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"salesentrymonthreport.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			function salespartywisereportmonthbased()
			{
				$(document).ready(function() {
					let parid=$('#parid').val();
					let legalname=$("#parid>option:selected").text();
				       let dategetone=$('#atdateone').val();
				       let dategettwo=$('#atdatetwo').val();
								$.ajax({
									        type:"POST",
									        url:"salesentrymonthreport.jsp",
									        async: false,
									        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
									        success: function(data){
									        $('.content-wrapper').html(data);
									   }
									 });
									return true;
					         });
			}
		
			// PDF file view form
			function salesreportviewinmodal(filepath)
			{
			$(document).ready(function(){
				
				// $(".reportviewinmodal").click(function(){
					// var filepath=$(this).attr('id');
					// alert(filepath);
					$.ajax({
						data:"filepathtoview="+filepath,
				url:"salesentrymonthreport.jsp?filepathtoview="+filepath,
				
				type:"get",	
				async: false,
				success:function(data){
					
					 
				     /* $("#view-pdf-btn").click(function() { */
				       	$("#pdf-iframe").attr("src", "GetSalesPartyPDFFileInfo?getfilepath="+filepath);
				            $("#pdfviewer-modal").modal("show");
				       /* }); */
				// $(".content-wrapper").html(data);
				}

				});
				});
			/* }); */
			}
			
			function  salesimgreportviewinmodal(filepath)
			{
			/*
			 * $(document).ready(function(){
			 * 
			 * $(".imgreportviewinmodal").click(function(){
			 */
					// var filepath=$(this).attr('id');
					 var billno = $(this).closest("tr").find(".billno").text();
					/* alert(billno); */
					  var datevalue = $(this).closest("tr").find(".datevalue").text();
					  /* alert(datevalue); */
					$.ajax({
						data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
				url:"salesentrymonthreport.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
				
				type:"get",	
				async: false,
				success:function(data){
					
					
				     /* $("#view-pdf-btn").click(function() { */
				       	$("#img-iframe").attr("src", "GetSalesPartyJPGFileInfo?getfilepath="+filepath);
				       	
				       	
				            $("#imgviewer-modal").modal("show");
				       /* }); */
				// $(".content-wrapper").html(data);
				}

					});
			// });
			// });
			}
			
			
			// Voucher generation entry
			$(document).ready(function(){
				  $("#vouchergenentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"vouchergenentry.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			
			// add voucher generation entry
			function addvouchergeneration()
			{
				 let catid=$('#catgoryid').val();
				 let categoryname=$("#catgoryid>option:selected").text();
				 let classification=$('#ceclassification').val();
				 let classificationname=$("#ceclassification>option:selected").text();
				 let subcate=$('#subcate').val();
				 let subcategoryname=$("#subcate>option:selected").text();
				 let amounttype=$('#amounttype').val();
				 // let debitbalance=$('#debitbalance').val();
				// let
				// radiovalue=$("input:radio[name='categoryofno']:checked").val();
				 // let invocieno=$('#invocieno').val();
				 let datevalue=$('#datevalue').val();
				 let finalamount=$('#finalamount').val();
				 let description=$('#description').val();
				 let actyid=$('#drfrom').val();
				 let accounttypename=$("#drfrom>option:selected").text();
				 // let finalinvoice= radiovalue+invocieno;
				 let combinedescription=categoryname+" "+classificationname+" "+subcategoryname;
					
						 // var fd = new FormData();
				 
				/*
				 * var form = $("#sampleUploadFrm")[0]; var data = new
				 * FormData(form);
				 */
			     
				// let filesize=($("#attachmentfile")[0].files[0].size / 1024);
				
				// let filesize=$("#attachmentfile")[0].files[0].size;
				 // alert(filesize);
				// let dateInMillisecs = Date.now();
				// let newname=subcategoryname+dateInMillisecs;
				/* alert("new name "+newname) */
				
				
				// fd.append('file', $('#attachmentfile')[0].files[0] );
			// fd.append('newname', $('[name="attachmentfile"]').val() );
				if (catid==='null' || catid===''|| catid===null || catid===0 || catid===undefined)
				{
				$('#catgoryid').addClass('green-border');
				alert("select category type");
				return false;
				}
				
				else if (subcate==='null' || subcate===''|| subcate===null || subcate===0 || subcate===undefined)
				{
				$('#subcate').addClass('green-border');
				$('#catgoryid').removeClass('green-border');
				alert("select sub category type");
				return false;
				}
				
				
				else if (classification==='null' || classification===''|| classification===null || classification===0 || classification===undefined)
				{
				$('#ceclassification').addClass('green-border');
				$('#subcate').removeClass('green-border');
				$('#catgoryid').removeClass('green-border');
				alert("select sub category type");
				return false;
				}
				
				else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
				{
				$('#amounttype').addClass('green-border');
				$('#ceclassification').removeClass('green-border');
				$('#catgoryid').removeClass('green-border');
				$('#subcate').removeClass('green-border');
				alert("select concern type");
				$('#invocieno').val("")
				return false;
				}
				
				/*
				 * else if (radiovalue==='null' || radiovalue===''||
				 * radiovalue===null || radiovalue===0 ||
				 * radiovalue===undefined) {
				 * $('#typegroup').addClass('green-border');
				 * $('#ceclassification').removeClass('green-border');
				 * $('#catgoryid').removeClass('green-border');
				 * $('#subcate').removeClass('green-border'); alert("select
				 * concern type"); $('#invocieno').val("") return false; }
				 */
					
				/*
				 * else if (invocieno==='null' || invocieno===''||
				 * invocieno===null || invocieno===0 || invocieno===undefined) {
				 * $('#invocieno').addClass('green-border');
				 * $('#ceclassification').removeClass('green-border');
				 * //$('#typegroup').removeClass('green-border');
				 * $('#catgoryid').removeClass('green-border');
				 * $('#subcate').removeClass('green-border'); alert("Enter
				 * proper bill no"); return false; }
				 */
				
				else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
				{
				$('#datevalue').addClass('green-border');
				$('#amounttype').removeClass('green-border');
				// $('#invocieno').removeClass('green-border');
				$('#ceclassification').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#catgoryid').removeClass('green-border');
				$('#subcate').removeClass('green-border');
				alert("select Proper date");
				return false;
				}
				/*
				 * else if ($('#attachmentfile').get(0).files.length === 0) {
				 * alert("Attach concern file");
				 * $('#attachmentfile').addClass('green-border');
				 * $('#ceclassification').removeClass('green-border');
				 * $('#datevalue').removeClass('green-border');
				 * //$('#invocieno').removeClass('green-border');
				 * //$('#typegroup').removeClass('green-border');
				 * $('#catgoryid').removeClass('green-border');
				 * $('#subcate').removeClass('green-border'); return false; }
				 */
				else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
				{
				$('#datevalue').removeClass('green-border');
				$('#drfrom').addClass('green-border');
				$('#amounttype').removeClass('green-border');
				// $('#attachmentfile').removeClass('green-border');
				$('#ceclassification').removeClass('green-border');
				// $('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#catgoryid').removeClass('green-border');
				$('#subcate').removeClass('green-border');
				alert("select Proper account type");
				return false;
				}
				
				/*
				 * else if (debitbalance==='null' || debitbalance===''||
				 * debitbalance===null || debitbalance===0 ||
				 * debitbalance===undefined) {
				 * $('#datevalue').removeClass('green-border');
				 * $('#drfrom').addClass('green-border');
				 * $('#attachmentfile').removeClass('green-border');
				 * $('#ceclassification').removeClass('green-border');
				 * $('#invocieno').removeClass('green-border');
				 * //$('#typegroup').removeClass('green-border');
				 * $('#catgoryid').removeClass('green-border');
				 * $('#subcate').removeClass('green-border'); alert("select
				 * account type"); return false; }
				 */
			/*
			 * else if(filesize>5000) {
			 * $('#datevalue').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border');
			 * $('#typegroup').removeClass('green-border');
			 * $('#catgoryid').removeClass('green-border');
			 * $('#subcate').removeClass('green-border'); alert("Maximum file
			 * size must be 5 MB or attach concern file");
			 * $('#attachmentfile').addClass('green-border'); return false; }
			 */
				 
				
				
				else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
				{
					$('#finalamount').addClass('green-border');	
					// $('#attachmentfile').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#ceclassification').removeClass('green-border');
				// $('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#catgoryid').removeClass('green-border');
				$('#subcate').removeClass('green-border');
				alert("select Proper Amount");
				return false;
				}
				
				else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
				{
					$('#finalamount').removeClass('green-border');	
				// $('#attachmentfile').removeClass('green-border');
					$('#ceclassification').removeClass('green-border');
					$('#amounttype').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				// $('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#catgoryid').removeClass('green-border');
				$('#subcate').removeClass('green-border');
				$('#description').addClass('green-border');	
				alert("select Proper Description");
				return false;
				}
				else
					{
					
					$('#datevalue').removeClass('green-border');
					// $('#invocieno').removeClass('green-border');
					// $('#typegroup').removeClass('green-border');
					$('#ceclassification').removeClass('green-border');
					$('#amounttype').removeClass('green-border');
					$('#catgoryid').removeClass('green-border');
					$('#subcate').removeClass('green-border');
					$('#description').removeClass('green-border');	
					$('#finalamount').removeClass('green-border');
					// $('#attachmentfile').removeClass('green-border');
				$.ajax({
				url: 'AddVoucherGenEntry?catid='+catid+"&subcate="+subcate+"&amounttype="+amounttype+
				"&datevalue="+datevalue+"&finalamount="+finalamount+"&classification="+classification+
				"&description="+description+"&categoryname="+categoryname+"&classificationname="+classificationname+
				"&subcategoryname="+subcategoryname+"&actyid="+actyid+
				"&combinedescription="+combinedescription+"&accounttypename="+accounttypename,
// data: fd,
				type: 'POST',
				processData: false,
				contentType: false,
				success: function(data){
					$(".content-wrapper").html(data);
				  }
				});
				
			}
			}
			
			// Party Profile delete page
			function deletevoucherentrydetails(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteVoucherEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			
	// date range voucher entry
	$(document).ready(function(){
	  $("#daterangevoucherentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"voucherentrydaterangereport.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			// table view of get date range based purchase report
			function daterangeexpensereportgen()
			{
			$(document).ready(function() {
					   // let parid=$('#parid').val();
					   // let legalname=$("#parid>option:selected").text();
				       let dategetone=$('#atdateone').val();
				       let dategettwo=$('#atdatetwo').val();
								$.ajax({
									        type:"POST",
									        url:"voucherentrydaterangereport.jsp",
									        async: false,
									        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
									        success: function(data){
									        $('.content-wrapper').html(data);
									   }
									 });
									return true;
					         });
			}
			function getpartyamtdetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					// $('#excessamt').find('option').remove();
				$('#partbalamt').val('No Records');
				// $('#pendingamt').val('No Records');
											
									$.ajax({
												method: "POST",
						                        url: "GetExcessandPendingAmt?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                    // var sessionlistval;
						 	                   // sessionlistval = '<option
												// value="">Select Any
												// value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        /*
													 * sessionlistval += '<option
													 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
													 * 
													 * $('#subcate').append(sessionlistval);
													 */
							                        $('#partbalamt').val(element.partbalanceamt);
							                       // $('#pendingamt').val(element.parpendamt);
						 	                   });  
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#partbalamt').val('ERROR');
							                        // $('#pendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getadpartyamtdetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					// $('#excessamt').find('option').remove();
				$('#partinvno').find('option').remove();
				 $('#partbalamt').val('No Records');
				$('#partpaidamt').val('No Records');
				
											
									$.ajax({
												method: "POST",
						                        url: "GetExcessandPendingAmt?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                    // var sessionlistval;
						 	                   // sessionlistval = '<option
												// value="">Select Any
												// value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        /*
													 * sessionlistval += '<option
													 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
													 * 
													 * $('#subcate').append(sessionlistval);
													 */
							                      $('#partbalamt').val(element.partbalanceamt);
							                        $('#partpaidamt').val(element.parttotpaidamt);
						 	                   });  
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	 $('#partbalamt').val('ERROR');
							                        $('#partpaidamt').val('ERROR');
						                        	               }
						                    });
									
									$.ajax({
										method: "POST",
				                        url: "GetInvoiceNoDetails?partyid="+partyid,
				                        dataType: 'json',
				                        success : function(json) {
				 	                    var info1=json.data;
				 	                     var sessionlistval;
				 	                    sessionlistval = '<option value="">Select Any value</option>';
				 	                    $.each(info1, function(index, element) {
					                        var info = element.jsonString;
					                        $.each(info1, function(index, element) {
					                        	 });  	                  
					                        
											 sessionlistval += '<option value="'+element.parpurentid+'">'+element.parpurinvoiceno+'</option>';
				 	                   }); 
											 $('#partinvno').append(sessionlistval);
											 
					                        /*
											 * $('#excessamt').val(element.parexcessamt);
											 * $('#pendingamt').val(element.parpendamt);
											 */
				 	                    
				                        },	                                          
				                        async: false,
				                        global: false,
				                        error: function () {
				                        	$('#partinvno').val('ERROR');
					                       // $('#pendingamt').val('ERROR');
				                        	               }
				                    });
									
									
			}
			
			// total amount calculation
			function totalamountcalc(amount)
		    {
				
			
				$('#totalamount').val('0.0');
			  let excessamount=$('#excessamt').val();
			  let pendingamount=$('#pendingamt').val();
			  			  
			  if (excessamount==='null' || excessamount===''|| excessamount===null || excessamount===0 || excessamount===undefined)
				{
					$('#legalname').addClass('green-border');
					
					alert("select Proper Party");
				return false;
				}
			  else if(pendingamount==='null' || pendingamount===''|| pendingamount===null || pendingamount===0 || pendingamount===undefined)
				  {
				  $('#legalname').addClass('green-border');	
					alert("select Proper Party");
				return false;
				  
				  }
			  else {
				  $('#legalname').removeClass('green-border');
			  
			  let exceamt=parseFloat(excessamount);
			  let pendamt=parseFloat(pendingamount);
			  let billamount=parseFloat(amount);
			  
			  let totalamount=(billamount+pendamt)-exceamt;
			  
			  $('#totalamount').val(totalamount);
			  }
		  }
			
			// total amount calculation
			function totaladamountcalc(amount)
		    {
				
			
				$('#totalamount1').val('0.0');
			  let excessamount=$('#excessamt1').val();
			  let pendingamount=$('#pendingamt1').val();
			  			  
			  if (excessamount==='null' || excessamount===''|| excessamount===null || excessamount===0 || excessamount===undefined)
				{
					$('#legalname1').addClass('green-border');
					
					alert("select Proper Party");
				return false;
				}
			  else if(pendingamount==='null' || pendingamount===''|| pendingamount===null || pendingamount===0 || pendingamount===undefined)
				  {
				  $('#legalname1').addClass('green-border');	
					alert("select Proper Party");
				return false;
				  
				  }
			  else {
				  $('#legalname1').removeClass('green-border');
			  
			  let exceamt=parseFloat(excessamount);
			  let pendamt=parseFloat(pendingamount);
			  let billamount=parseFloat(amount);
			  
			  let totalamount=(billamount+pendamt)-exceamt;
			  
			  $('#totalamount1').val(totalamount);
			  }
		  }
			
			function getsalespartyamtdetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					// $('#excessamt').find('option').remove();
				$('#excessamt').val('No Records');
				$('#pendingamt').val('No Records');
											
									$.ajax({
												method: "POST",
						                        url: "GetSalesPartyExcessandPendingAmt?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                    // var sessionlistval;
						 	                   // sessionlistval = '<option
												// value="">Select Any
												// value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        /*
													 * sessionlistval += '<option
													 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
													 * 
													 * $('#subcate').append(sessionlistval);
													 */
							                        $('#excessamt').val(element.salparexcessamt);
							                        $('#pendingamt').val(element.salparpendamt);
						 	                   });  
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#excessamt').val('ERROR');
							                        $('#pendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getsalespartyadamtdetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					// $('#excessamt').find('option').remove();
				$('#saladexcessamt').val('No Records');
				$('#saladpendingamt').val('No Records');
											
									$.ajax({
												method: "POST",
						                        url: "GetSalesPartyExcessandPendingAmt?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                    // var sessionlistval;
						 	                   // sessionlistval = '<option
												// value="">Select Any
												// value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        /*
													 * sessionlistval += '<option
													 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
													 * 
													 * $('#subcate').append(sessionlistval);
													 */
							                        $('#saladexcessamt').val(element.salparexcessamt);
							                        $('#saladpendingamt').val(element.salparpendamt);
						 	                   });  
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#saladexcessamt').val('ERROR');
							                        $('#saladpendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function salescheckthevalue(amount)
		    {
			  $('#debitbalance').removeClass('green-border');
			  $('#drfrom').removeClass('green-border');
			  $('#crto').removeClass('green-border');
			  
			  $('#amtbal').remove();
				$('.amtbal').remove();
				$('#amtbal').find('input').remove();
				
				$('#amtbal, .amtbal').find('label').remove();
				$("input[name='amtbal']").remove();
				
			
				$('#paymentstatus').remove();
				$('.paymentstatus').remove();
				$('#paymentstatus').find('input').remove();
				
				$('#paymentstatus, .paymentstatus').find('label').remove();
				$("input[name='paymentstatus']").remove();
				
			  let drvalue=$('#drfrom').val();
			  let crvalue=$('#crto').val();
			  // let debitaccamt=$('#debitbalance').val();
			  
			  let totalamount=$('#remamt').val();
			  
			  // let debitamt=parseFloat(debitaccamt);
			  let amountval=parseFloat(amount);
			  let totamt=parseFloat(totalamount);
			  
			  // let difference=debitamt-amountval;
			  let balance=totamt-amountval;
			  let balamt=parseFloat(balance);
			  
			   /*
				 * if(amountval>debitamt) { alert("Limit exceed");
				 * $('#debitbalance').addClass('green-border');
				 * $('#transferamt').val('0'); $('#finalamount').val('0'); }
				 */
			    if(drvalue===null || drvalue===""||drvalue==="null")
				 {
				 alert("Select Which account you need to credit");
				 $('#drfrom').addClass('green-border');
				 return false;
				 }
			    else if(crvalue===null || crvalue===""||crvalue==="null")
				 {
				 alert("Select Which account you need to credit");
				 $('#crto').addClass('green-border');
				 $('#drfrom').removeClass('green-border');
				 return false;
				 }
			    else if(balamt>0)
			    {
			    $('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
			    $('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-danger" id="paymentstatus" name="paymentstatus" disabled="disabled" value="PENDING"/></div>');
			    }
			    else if(balamt<0)
		    	{
		    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-success" id="paymentstatus" name="paymentstatus" disabled="disabled" value="ADVANCE"/></div>');
		    	}
			    else if(balamt==0)
		    	{
		    	$('#finalamount').after('<div class="form-group p-0 amtbal"><label for="amtbal">Balance Amount</label><input type="text" class="form-control" style="color:red;font-size:30px;font-weight:bold;" id="amtbal" name="amtbal" disabled="disabled" value="'+balamt+'"/></div>');
		    	$('#amtbal').after('<div class="form-group p-0 paymentstatus"><label for="paymentstatus">Status</label><input type="text" class="form-control bg-primary" id="paymentstatus" name="paymentstatus" disabled="disabled" value="NILL BALANCE"/></div>');
		    	}
	}
			
			// Service Party's profile page
			$(document).ready(function(){
				  $("#servicepartyprofile").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"servicepartyprofile.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});

			// add Service Party profile form

			function addservicepartyprofileform()
			{
				let lename=$('#lename').val();
			    let gstno=$('#gstno').val();
			    let otherno=$('#otherno').val();
			    let contactperson=$('#contactperson').val();
			    let contactno1=$('#contactno1').val();
			    let contactno2=$('#contactno2').val();
			    let emailid=$('#emailid').val();
			    let website=$('#website').val();
			    let address=$('#address').val();
			    
			  if(lename === 'null' || lename === '' || lename === null || lename ===0)
					{
					alert("Check these values");
					$('#lename').addClass('green-border');
					return false;
					}
			  
			  else if(gstno === 'null' || gstno === '' || gstno === null)
				{
				alert("Enter Sub Category Details");
				$('#gstno').addClass('green-border');
				$('#lename').removeClass('green-border');
				return false;
				}
			  else if(otherno === 'null' || otherno === '' || otherno===null || otherno == 0)
			  {
			  	$('#gstno').removeClass('green-border');
			  	$('#lename').removeClass('green-border');
			  alert("Enter is there anyother license no other wise enter NILL");
				$('#otherno').addClass('green-border');
			  return false;
			  }
			  
			  else if(contactperson==='null' || contactperson===''||contactperson===null)
			  {
			  alert("Enter Contact person name");

			  $('#contactperson').addClass('green-border');
			  $('#gstno').removeClass('green-border');
				$('#lename').removeClass('green-border');
				$('#otherno').removeClass('green-border');
			}
			  else if(contactno1==='null' || contactno1===''||contactno1===null)
			{
				  alert("Enter Primary Contact No.");

				  $('#contactno1').addClass('green-border');
				  $('#gstno').removeClass('green-border');
					$('#lename').removeClass('green-border');
					$('#otherno').removeClass('green-border');
					$('#contactperson').removeClass('green-border');
				}
			  else if(contactno2==='null' || contactno2===''||contactno2===null)
			  {
			  	  alert("Enter Secondary contact no.");

			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').addClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  
			  else if(emailid==='null' || emailid===''|| emailid===null)
			  {
			  	  alert("Enter proper email id");
			  	  	$('#emailid').addClass('green-border');
			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').removeClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  
			  else if(website==='null' || website===''|| website===null)
			  {
			  	  alert("Enter proper website");
			  	  	$('#website').addClass('green-border');
			  	  	$('#emailid').removeClass('green-border');
			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').removeClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  
			  else if(address==='null' || address===''|| address===null)
			  {
			  	  alert("Enter proper address");
			  	  	$('#address').addClass('green-border');
			  	  	$('#website').removeClass('green-border');
			  	  	$('#emailid').removeClass('green-border');
			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').removeClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  else{
				  	$('#address').removeClass('green-border');
				  	$('#website').removeClass('green-border');
				  	$('#emailid').removeClass('green-border');
				  	$('#contactno1').removeClass('green-border');
				  	$('#contactno2').removeClass('green-border');
				  	$('#gstno').removeClass('green-border');
					$('#lename').removeClass('green-border');
					$('#otherno').removeClass('green-border');
					$('#contactperson').removeClass('green-border');
			 
				   var dataString="address="+address+"&website="+website+"&emailid="+emailid
				   +"&contactno1="+contactno1+"&contactno2="+contactno2+"&gstno="+gstno+"&lename="+lename+
				   "&otherno="+otherno+"&contactperson="+contactperson;
				  $.ajax({
			     type:"POST",
			      url:"AddServicePartyProfileDetails",
			      async: false,
			      data: dataString,
			      success: function(data){
			      $('.content-wrapper').html(data);
			 }
			});
			  }
			}
			

			// update party profile form
			$(document).ready(function(){
				
				$(".editpserviceartyprofile").click(function(){
					 var parid=$(this).attr('id'); 
					
					$.ajax({
				url:"servicepartyprofile.jsp",
				data:"upparid="+parid,
				type:"post",	
				async: false,
				success:function(data){
				$(".content-wrapper").html(data);
				}

				});
				});
			});

			// update party profile details form
			function updateservicepartyprofileform()
			{
				let uparid=$("#hparid").val();
				
				let lename=$('#ulename').val();
			    let gstno=$('#ugstno').val();
			    let otherno=$('#uotherno').val();
			    let contactperson=$('#ucontactperson').val();
			    let contactno1=$('#ucontactno1').val();
			    let contactno2=$('#ucontactno2').val();
			    let emailid=$('#uemailid').val();
			    let website=$('#uwebsite').val();
			    let address=$('#uaddress').val();
			    
			  if(lename === 'null' || lename === '' || lename === null || lename ===0)
					{
					alert("Check these values");
					$('#lename').addClass('green-border');
					return false;
					}
			  
			  else if(gstno === 'null' || gstno === '' || gstno === null)
				{
				alert("Enter Sub Category Details");
				$('#gstno').addClass('green-border');
				$('#lename').removeClass('green-border');
				return false;
				}
			  else if(otherno === 'null' || otherno === '' || otherno===null || otherno == 0)
			  {
			  	$('#gstno').removeClass('green-border');
			  	$('#lename').removeClass('green-border');
			  alert("Enter is there anyother license no other wise enter NILL");
				$('#otherno').addClass('green-border');
			  return false;
			  }
			  
			  else if(contactperson==='null' || contactperson===''||contactperson===null)
			  {
			  alert("Enter Contact person name");

			  $('#contactperson').addClass('green-border');
			  $('#gstno').removeClass('green-border');
				$('#lename').removeClass('green-border');
				$('#otherno').removeClass('green-border');
			}
			  else if(contactno1==='null' || contactno1===''||contactno1===null)
			{
				  alert("Enter Primary Contact No.");

				  $('#contactno1').addClass('green-border');
				  $('#gstno').removeClass('green-border');
					$('#lename').removeClass('green-border');
					$('#otherno').removeClass('green-border');
					$('#contactperson').removeClass('green-border');
				}
			  else if(contactno2==='null' || contactno2===''||contactno2===null)
			  {
			  	  alert("Enter Secondary contact no.");

			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').addClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  
			  else if(emailid==='null' || emailid===''|| emailid===null)
			  {
			  	  alert("Enter proper email id");
			  	  	$('#emailid').addClass('green-border');
			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').removeClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  
			  else if(website==='null' || website===''|| website===null)
			  {
			  	  alert("Enter proper website");
			  	  	$('#website').addClass('green-border');
			  	  	$('#emailid').removeClass('green-border');
			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').removeClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  
			  else if(address==='null' || address===''|| address===null)
			  {
			  	  alert("Enter proper address");
			  	  	$('#address').addClass('green-border');
			  	  	$('#website').removeClass('green-border');
			  	  	$('#emailid').removeClass('green-border');
			  	  	$('#contactno1').removeClass('green-border');
			  	  	$('#contactno2').removeClass('green-border');
			  	  	$('#gstno').removeClass('green-border');
			  		$('#lename').removeClass('green-border');
			  		$('#otherno').removeClass('green-border');
			  		$('#contactperson').removeClass('green-border');
			  	}
			  else{
				  	$('#address').removeClass('green-border');
				  	$('#website').removeClass('green-border');
				  	$('#emailid').removeClass('green-border');
				  	$('#contactno1').removeClass('green-border');
				  	$('#contactno2').removeClass('green-border');
				  	$('#gstno').removeClass('green-border');
					$('#lename').removeClass('green-border');
					$('#otherno').removeClass('green-border');
					$('#contactperson').removeClass('green-border');
			 
				   var dataString="uaddress="+address+"&uwebsite="+website+"&uemailid="+emailid
				   +"&ucontactno1="+contactno1+"&ucontactno2="+contactno2+"&ugstno="+gstno+"&ulename="+lename+
				   "&uotherno="+otherno+"&ucontactperson="+contactperson+"&uparid="+uparid;
				  $.ajax({
			     type:"POST",
			      url:"UpdateServicePartyProfileDetails",
			      async: false,
			      data: dataString,
			      success: function(data){
			      $('.content-wrapper').html(data);
			 }
			});
			  }
			}

			// Party Profile delete page
			function deleteservicepartydetails(id) {

			    if (confirm("Are you sure?, Do you want to delete this employee?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteServicePartyDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			// Service Expense entry's page
			$(document).ready(function(){
				  $("#serviceentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"serviceentry.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			function getinvoicenodetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					 $('#purentid').find('option').remove();
				$('#purentid').val('No Records');
				
											
									$.ajax({
												method: "POST",
						                        url: "GetCompleteInvoiceNoDetails?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                     var sessionlistval;
						 	                    sessionlistval = '<option value="">Select Any value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        
													 sessionlistval += '<option value="'+element.parpurentid+'">'+element.parpurinvoiceno+'--->'+element.parpurdate+'</option>';
						 	                   }); 
													 $('#purentid').append(sessionlistval);
													 
							                        /*
													 * $('#excessamt').val(element.parexcessamt);
													 * $('#pendingamt').val(element.parpendamt);
													 */
						 	                    
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#purentid').val('ERROR');
							                       // $('#pendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getinvoicenodetailonserviceentry(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					 $('#wopartypurentid').find('option').remove();
				$('#wopartypurentid').val('No Records');
				
											
									$.ajax({
												method: "POST",
												url: "GetAllInvoiceNoDetails?partyid="+partyid,//old is GetInvoiceNoDetails
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                     var sessionlistval;
						 	                    sessionlistval = '<option value="">Select Any value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        
													 sessionlistval += '<option value="'+element.parpurentid+'">'+element.parpurinvoiceno+'</option>';
						 	                   }); 
													 $('#wopartypurentid').append(sessionlistval);
													 
							                        /*
													 * $('#excessamt').val(element.parexcessamt);
													 * $('#pendingamt').val(element.parpendamt);
													 */
						 	                    
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#wopartypurentid').val('ERROR');
							                       // $('#pendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getcompleteinvodetserviceentry(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					 $('#purentid').find('option').remove();
				$('#purentid').val('No Records');
				
											
									$.ajax({
												method: "POST",
						                        url: "GetNotInCompleteInvoiceNoDetails?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                     var sessionlistval;
						 	                    sessionlistval = '<option value="">Select Any value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        
													 sessionlistval += '<option value="'+element.parpurentid+'">'+element.parpurinvoiceno+'--->'+element.parpurdate+'</option>';
						 	                   }); 
													 $('#purentid').append(sessionlistval);
													 
							                        /*
													 * $('#excessamt').val(element.parexcessamt);
													 * $('#pendingamt').val(element.parpendamt);
													 */
						 	                    
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#purentid').val('ERROR');
							                       // $('#pendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getcompleteinvoiceheader(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					 $('#purentidget').find('option').remove();
				$('#purentidget').val('No Records');
				
											
									$.ajax({
												method: "POST",
						                        url: "GetNotInCompleteInvoiceNoDetails?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                     var sessionlistval;
						 	                    sessionlistval = '<option value="">Select Any value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        
													 sessionlistval += '<option value="'+element.parpurentid+'">'+element.parpurinvoiceno+'--->'+element.parpurdate+'</option>';
						 	                   }); 
													 $('#purentidget').append(sessionlistval);
													 
							                        /*
													 * $('#excessamt').val(element.parexcessamt);
													 * $('#pendingamt').val(element.parpendamt);
													 */
						 	                    
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#purentidget').val('ERROR');
							                       // $('#pendingamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getservicepartyamtdetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					// $('#excessamt').find('option').remove();
				$('#serparttotpaidamt').val('No Records');
				$('#serpartbalamt').val('No Records');
											
									$.ajax({
												method: "POST",
						                        url: "GetServiceExcessandPendingAmt?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                    // var sessionlistval;
						 	                   // sessionlistval = '<option
												// value="">Select Any
												// value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        /*
													 * sessionlistval += '<option
													 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
													 * 
													 * $('#subcate').append(sessionlistval);
													 */
							                        $('#serpartbalamt').val(element.serparbalance);
							                        $('#serparttotpaidamt').val(element.serpartotalpaidamt);
						 	                   });  
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#serpartbalamt').val('ERROR');
							                        $('#serparttotpaidamt').val('ERROR');
						                        	               }
						                    });
			}
			
			function getserparadvanceamtdetail(partyid)
			{
			// let status="active";
				/* $(document).ready(function() { */
					// $('#excessamt').find('option').remove();
				// $('#excessamt1').val('No Records');
				$('#serpartbalamt1').val('No Records');
											
									$.ajax({
												method: "POST",
						                        url: "GetServiceExcessandPendingAmt?partyid="+partyid,
						                        dataType: 'json',
						                        success : function(json) {
						 	                    var info1=json.data;
						 	                    // var sessionlistval;
						 	                   // sessionlistval = '<option
												// value="">Select Any
												// value</option>';
						 	                    $.each(info1, function(index, element) {
							                        var info = element.jsonString;
							                        $.each(info1, function(index, element) {
							                        	 });  	                  
							                        /*
													 * sessionlistval += '<option
													 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
													 * 
													 * $('#subcate').append(sessionlistval);
													 */
							                        $('#serpartbalamt1').val(element.serparbalance);
							                       // $('#pendingamt1').val(element.parpendamt);
						 	                   });  
						                        },	                                          
						                        async: false,
						                        global: false,
						                        error: function () {
						                        	$('#serpartbalamt1').val('ERROR');
							                       // $('#pendingamt1').val('ERROR');
						                        	               }
						                    });
			}
			
			function addserviceentrydetails()
			{
				 let serparid=$('#serpartid').val();
				 let serlegalname=$("#serpartid>option:selected").text();
				 
				 let purentid=$('#purentid').val();
				 let serpartbalamt=$('#serpartbalamt').val();
				 let servicetype=$('#servicetype').val();
					
				 let invocieno=$('#invocieno').val();
				 let datevalue=$('#datevalue').val();
				 let billamount=$('#billamount').val();
				 let finalamount=0.0;
				 let description=$('#description').val();
				 
				 let combinedescription="Purchase "+"_"+"Service Party_"+serlegalname;
					
						 var fd = new FormData();  
				
				let dateInMillisecs = Date.now();
				let newname=legalname+dateInMillisecs;
				/* alert("new name "+newname) */
				
				
				fd.append('file', $('#attachmentfile')[0].files[0] );
			// fd.append('newname', $('[name="attachmentfile"]').val() );
				if (serparid==='null' || serparid===''|| serparid===null || serparid===0 || serparid===undefined)
				{
				$('#serpartid').addClass('green-border');
				alert("select Proper Service party name");
				return false;
				}
				
				
				else if (purentid==='null' || purentid===''|| purentid===null || purentid===0 || purentid===undefined)
				{
				$('#purentid').addClass('green-border');
				$('#legalname').addClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Select proper purchase party or purchase invoice");
				return false;
				}	
				
				
				else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
				{
				$('#invocieno').addClass('green-border');
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				$('#serpartid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Enter proper bill no");
				return false;
				}
								
				else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
				{
				$('#datevalue').addClass('green-border');
				$('#invocieno').removeClass('green-border');
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("select Proper date");
				return false;
				}
				else if ($('#attachmentfile').get(0).files.length === 0) {
					alert("Attach concern file");
					$('#attachmentfile').addClass('green-border');
					$('#purentid').removeClass('green-border');
					$('#legalname').removeClass('green-border');
					// $('#ceclassification').removeClass('green-border');
					$('#datevalue').removeClass('green-border');
					$('#invocieno').removeClass('green-border');
					// $('#typegroup').removeClass('green-border');
					$('#serpartid').removeClass('green-border');
					// $('#subcate').removeClass('green-border');
					return false;
				}
				
				else if (servicetype==='null' || servicetype===''|| servicetype===null || servicetype===0 || servicetype===undefined)
				{
				$('#datevalue').removeClass('green-border');
				$('#servicetype').addClass('green-border');
				$('#attachmentfile').removeClass('green-border');
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Enter Proper service type");
				return false;
				}
				
				else if (billamount==='null' || billamount===''|| billamount===null || billamount===0 || billamount===undefined)
				{
					$('#billamount').addClass('green-border');	
					$('#attachmentfile').removeClass('green-border');
					$('#datevalue').removeClass('green-border');
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				$('#servicetype').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Enter Proper Amount");
				return false;
				}
							
				else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
				{
					$('#finalamount').removeClass('green-border');	
					$('#billamount').removeClass('green-border');
					$('#attachmentfile').removeClass('green-border');
					$('#transactiondate').removeClass('green-border');
					$('#servicetype').removeClass('green-border');
					// $('#ceclassification').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				$('#description').addClass('green-border');	
				alert("select Proper Description");
				return false;
				}
				else
					{
					$('#servicetype').removeClass('green-border');
					$('#billamount').removeClass('green-border');
					$('#datevalue').removeClass('green-border');
					$('#invocieno').removeClass('green-border');
					$('#serpartid').removeClass('green-border');
					$('#purentid').removeClass('green-border');
					$('#legalname').removeClass('green-border');
					$('#description').removeClass('green-border');	
					$('#attachmentfile').removeClass('green-border');
				$.ajax({
				url: 'AddServiceChargeEntry?serparid='+serparid+"&serlegalname="+serlegalname+"&invocieno="+invocieno+
				"&datevalue="+datevalue+"&finalamount="+finalamount+
				"&description="+description+"&combinedescription="+combinedescription+
				"&billamount="+billamount+"&serpartbalamt="+serpartbalamt+"&servicetype="+servicetype+"&purentid="+purentid,
				data: fd,
				type: 'POST',
				processData: false,
				contentType: false,
				success: function(data){
					$(".content-wrapper").html(data);
				  }
				});
				
			}
			}
			
		/*
		 * // Service Expense entry's page $(document).ready(function(){
		 * $("#nopurchasepartyserviceentry").unbind("click").click(function(e){
		 * e.preventDefault(); e.stopPropagation();
		 * $.ajax({url:"servicenopurchaseparty.jsp", async: false, success:
		 * function(result){ $(".content-wrapper").html(result); }}); }); });
		 */
			
		function addserviceentrydetails1()
			{
				 let serparid=$('#serpartid1').val();
				 let serlegalname=$("#serpartid1>option:selected").text();
				 let serpartbalamt1=$('#serpartbalamt1').val();
				 let servicetype=$('#servicetype1').val();
				 let invocieno=$('#invocieno1').val();
				 let datevalue=$('#datevalue1').val();
				 let billamount=$('#billamount1').val();
				 let finalamount=0.0;
				 let description=$('#description1').val();
				
				 let combinedescription="Purchase Party"+"_"+"Service "+serlegalname;
					
						 var fd = new FormData();  
				 
				
				let dateInMillisecs = Date.now();
				let newname=serlegalname+dateInMillisecs;
			// alert("new name "+newname)
				
				
				fd.append('file', $('#attachmentfile1')[0].files[0] );
			// fd.append('newname', $('[name="attachmentfile"]').val() );
				if (serparid==='null' || serparid===''|| serparid===null || serparid===0 || serparid===undefined)
				{
				$('#serpartid1').addClass('green-border');
				alert("select Proper Service party name");
				return false;
				}
				
				
			/*
			 * else if (purentid==='null' || purentid===''|| purentid===null ||
			 * purentid===0 || purentid===undefined) {
			 * $('#purentid').addClass('green-border');
			 * $('#legalname').addClass('green-border'); //
			 * $('#ceclassification').removeClass('green-border'); //
			 * $('#typegroup').removeClass('green-border');
			 * $('#serpartid').removeClass('green-border'); //
			 * $('#subcate').removeClass('green-border'); alert("Select proper
			 * purchase party or purchase invoice"); return false; }
			 */
				
				
				else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
				{
				$('#invocieno1').addClass('green-border');
				// $('#purentid').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#serpartid1').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Enter proper bill no");
				return false;
				}
				
				else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
				{
				$('#datevalue1').addClass('green-border');
				$('#invocieno1').removeClass('green-border');
				// $('#purentid').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid1').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("select Proper date");
				return false;
				}
				else if ($('#attachmentfile1').get(0).files.length === 0) {
					alert("Attach concern file");
					$('#attachmentfile1').addClass('green-border');
					// $('#purentid1').removeClass('green-border');
					$('#legalname1').removeClass('green-border');
					// $('#ceclassification').removeClass('green-border');
					$('#datevalue1').removeClass('green-border');
					$('#invocieno1').removeClass('green-border');
					// $('#typegroup').removeClass('green-border');
					$('#serpartid1').removeClass('green-border');
					// $('#subcate').removeClass('green-border');
					return false;
				}
				
				else if (servicetype==='null' || servicetype===''|| servicetype===null || servicetype===0 || servicetype===undefined)
				{
				$('#datevalue1').removeClass('green-border');
				$('#servicetype1').addClass('green-border');
				$('#attachmentfile1').removeClass('green-border');
				// $('#purentid').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid1').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Enter Proper service type");
				return false;
				}
								
							
				else if (billamount==='null' || billamount===''|| billamount===null || billamount===0 || billamount===undefined)
				{
					$('#billamount1').addClass('green-border');	
					$('#attachmentfile1').removeClass('green-border');
					$('#datevalue1').removeClass('green-border');
				// $('#purentid').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				// $('#ceclassification').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#servicetype1').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid1').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				alert("Enter Proper Bill Amount");
				return false;
				}
				
						
				else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
				{
					$('#finalamount1').removeClass('green-border');	
					$('#billamount1').removeClass('green-border');
					$('#attachmentfile1').removeClass('green-border');
					$('#servicetype1').removeClass('green-border');
					// $('#ceclassification').removeClass('green-border');
				$('#datevalue1').removeClass('green-border');
				// $('#purentid').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				// $('#typegroup').removeClass('green-border');
				$('#serpartid1').removeClass('green-border');
				// $('#subcate').removeClass('green-border');
				$('#description1').addClass('green-border');	
				alert("select Proper Description");
				return false;
				}
				else
					{
					$('#servicetype1').removeClass('green-border');
					$('#billamount1').removeClass('green-border');
					$('#datevalue1').removeClass('green-border');
					$('#invocieno1').removeClass('green-border');
					$('#serpartid1').removeClass('green-border');
					// $('#purentid').removeClass('green-border');
					$('#legalname1').removeClass('green-border');
					$('#description1').removeClass('green-border');	
					$('#finalamount1').removeClass('green-border');
					$('#attachmentfile1').removeClass('green-border');
				$.ajax({
				url:'AddServiceChargeEntryWOParty?serparid='+serparid+"&serlegalname="+serlegalname+"&invocieno="+invocieno+
				"&datevalue="+datevalue+"&finalamount="+finalamount+
				"&description="+description+"&combinedescription="+combinedescription+
				"&billamount="+billamount+"&servicetype="+servicetype+"&serpartbalamt1="+serpartbalamt1,
				data: fd,
				type: 'POST',
				processData: false,
				contentType: false,
				success: function(data){
					$(".content-wrapper").html(data);
				  }
				});
				
			}
			}
			
			// service entry pdf file
			$(".servicefileviewinmodal").click(function(){
				 var filepath=$(this).attr('id'); 
				/* alert(filepath); */
				$.ajax({
					data:"filepathtoview="+filepath,
			url:"serviceentry.jsp?filepathtoview="+filepath,
			
			type:"post",	
			async: false,
			success:function(data){
				
				 
			     /* $("#view-pdf-btn").click(function() { */
			       	$("#pdf-iframe").attr("src", "GetServicePartyPDFFileInfo?getfilepath="+filepath);
			            $("#pdfviewer-modal").modal("show");
			       /* }); */
			// $(".content-wrapper").html(data);
			}

			});
			});
			
			$(".serviceimgviewinmodal").click(function(){
				 var filepath=$(this).attr('id'); 
				 var billno = $(this).closest("tr").find(".billno").text();
				/* alert(billno); */
				  var datevalue = $(this).closest("tr").find(".datevalue").text();
				  /* alert(datevalue); */
				$.ajax({
					data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			url:"serviceentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			
			type:"post",	
			async: false,
			success:function(data){
				
				
			     /* $("#view-pdf-btn").click(function() { */
			       	$("#img-iframe").attr("src", "GetServicePartyJPGFileInfo?getfilepath="+filepath);
			       	
			       	
			            $("#imgviewer-modal").modal("show");
			       /* }); */
			// $(".content-wrapper").html(data);
			}

			});
			});
			
		
			// Service Party Entry delete page
			function deleteserviceentrydetails(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteServiceChargeEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			// date range purchase entry report
			$(document).ready(function(){
				  $("#daterangeserviceentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"serviceentrydaterangereport.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			// table view of get date range based purchase report
			function servicepartywisereportdaterange()
			{
			$(document).ready(function() {
					   let parid=$('#parid').val();
					   let legalname=$("#parid>option:selected").text();
				       let dategetone=$('#atdateone').val();
				       let dategettwo=$('#atdatetwo').val();
								$.ajax({
									        type:"POST",
									        url:"serviceentrydaterangereport.jsp",
									        async: false,
									        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
									        success: function(data){
									        $('.content-wrapper').html(data);
									   }
									 });
									return true;
					         });
			}
			
			// service entry pdf file
			$(".getservicedaterangeentry").click(function(){
				 var filepath=$(this).attr('id'); 
				// alert(filepath);
				$.ajax({
					data:"filepathtoview="+filepath,
			url:"serviceentrydaterangereport.jsp?filepathtoview="+filepath,
			
			type:"post",	
			async: false,
			success:function(data){
				
				 
			     /* $("#view-pdf-btn").click(function() { */
			       	$("#pdf-iframe").attr("src", "GetServicePartyPDFFileInfo?getfilepath="+filepath);
			            $("#pdfviewer-modal").modal("show");
			       /* }); */
			// $(".content-wrapper").html(data);
			}

			});
			});
			
			$(".serimgreportviewinmodal").click(function(){
				 var filepath=$(this).attr('id'); 
				 var billno = $(this).closest("tr").find(".billno").text();
				// alert(billno+filepath);
				  var datevalue = $(this).closest("tr").find(".datevalue").text();
				  /* alert(datevalue); */
				$.ajax({
					data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			url:"serviceentrydaterangereport.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			
			type:"post",	
			async: false,
			success:function(data){
				   	$("#img-iframe").attr("src", "GetServicePartyJPGFileInfo?getfilepath="+filepath);
			       	$("#imgviewer-modal").modal("show");
			   }
			});
			});
			
			// service entry delete page date range
			function deletepurchaseentrydaterangedetails1(id) {
// TODO this is delete service date range
			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteServiceDateRangeEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			$(document).ready(function() {
				$("#tdsamt").attr('disabled', true);
				
				$("#typegroup1 input:radio").change(function() {
					let getbillamount=$('#totalamount').val();
				    if ($(this).val() == "no") {
				    	$("#yesradio").prop('checked', false);
				    	// $(".second").attr('checked', false);
				        $("#tdsamt").attr('disabled', true);
				        $('#tdsamt').val('0.0');
				        $('#remamt').val(getbillamount);
				    	// alert(getbillamount);
				    }
				    else
				    	{
				    	$("#noradio").prop('checked', false);
				    	$('#tdsamt').val('');
				    	$('#remamt').val('0.0');
				    	$("#tdsamt").attr('disabled', false);
				    	}
				    	
				});
			});
			
			function istdsapplicable(value)
			{
				let getbillamount=$('#totalamount').val();
				if(value=="no")
					{
					$("#tdsamt").attr('disabled', true);
			        $('#tdsamt').val('0.0');
			        $('#remamt').val(getbillamount);
					}
				else if(value=="yes")
					{
					$('#tdsamt').val('');
			    	$('#remamt').val('0.0');
			    	$("#tdsamt").attr('disabled', false);
					}
				else (value=="")
				{
					('#tdsamt').addClass('green-border');
					alert('Select TDS is applicable or not');
				}
			}
			
			// remaining amount calculate from tds amount on sales module
			function tdsremamount(amount)
				{
			
				$('#remamt').val('0.0');
			  let billamount=$('#totalamount').val();
			 // let gettdsamt=$('#tdsamt').val();
			  let tdsamount=parseFloat(amount);
			  let remamout=parseFloat(billamount)-tdsamount;
			  $('#remamt').val(remamout);
			  
			  if(billamount==='null' || billamount===''|| billamount===null || billamount===0 || billamount===undefined)
				  {
					  $('#billamount').addClass('green-border');
					  alert("Enter proper bill amount")
				  }
			  	}
			
			// Purchase Advance Voucher generation entry
			$(document).ready(function(){
				  $("#puradvvougenentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"puradvvougenentry.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			// add Purchase advance voucher generation entry
			function addpurchaseadvougen()
			{
				 let parid=$('#legalname').val();
				 let partyname=$("#legalname>option:selected").text();
				 let amounttype=$('#amounttype').val();
				 let datevalue=$('#datevalue').val();
				 let finalamount=$('#finalamount').val();
				 let description=$('#description').val();
				 let actyid=$('#drfrom').val();
				 let accounttypename=$("#drfrom>option:selected").text();
				 let combinedescription=partyname+" ";
				
				if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
				{
				$('#legalname').addClass('green-border');
				alert("select Party name");
				return false;
				}
				
				else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
				{
				$('#amounttype').addClass('green-border');
				$('#legalname').removeClass('green-border');
				alert("select which bank");
				$('#invocieno').val("")
				return false;
				}
										
				else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
				{
				$('#datevalue').addClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				alert("select Proper date");
				return false;
				}
				
				else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
				{
				$('#datevalue').removeClass('green-border');
				$('#drfrom').addClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				alert("select Proper account type");
				return false;
				}
				
					
				else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
				{
				$('#finalamount').addClass('green-border');	
				$('#datevalue').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				alert("How much did you paid?");
				return false;
				}
				
				else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
				{
					$('#finalamount').removeClass('green-border');	
					$('#legalname').removeClass('green-border');
					$('#amounttype').removeClass('green-border');
					$('#datevalue').removeClass('green-border');
					$('#description').addClass('green-border');	
				alert("select Proper Description");
				return false;
				}
				
				else
					{
					
					$('#datevalue').removeClass('green-border');
					$('#legalname').removeClass('green-border');
					$('#amounttype').removeClass('green-border');
					$('#description').removeClass('green-border');	
					$('#finalamount').removeClass('green-border');
					$('#drfrom').removeClass('green-border');
					
					$.ajax({
				url: 'AddPurchaseVoucherGenEntry?parid='+parid+"&partyname="+partyname+"&amounttype="+amounttype+
				"&datevalue="+datevalue+"&finalamount="+finalamount+"&description="+description+
				"&actyid="+actyid+"&combinedescription="+combinedescription+"&accounttypename="+accounttypename,
				type: 'POST',
				processData: false,
				contentType: false,
				success: function(data){
					$(".content-wrapper").html(data);
				  }
				});
				
			}
			}
			
			// Voucher Advance Party Profile delete page
			function deletepuradvvouentry(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeletePurchaseVoucherEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			// date range voucher entry
			$(document).ready(function(){
			  $("#purchaseadvreport").unbind("click").click(function(e){
						  e.preventDefault();
						    e.stopPropagation();
					$.ajax({url:"puradvoucherentrydaterangereport.jsp", async: false, success: function(result){
					$(".content-wrapper").html(result);
					}});
					});
					});
					
					// table view of get date range based purchase report
					function daterangepurexpensereportgen()
					{
					$(document).ready(function() {
							   // let parid=$('#parid').val();
							   // let
								// legalname=$("#parid>option:selected").text();
						       let dategetone=$('#atdateone').val();
						       let dategettwo=$('#atdatetwo').val();
										$.ajax({
											        type:"POST",
											        url:"puradvoucherentrydaterangereport.jsp",
											        async: false,
											        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
											        success: function(data){
											        $('.content-wrapper').html(data);
											   }
											 });
											return true;
							         });
					}
					
					function puradvanceamtcalc(amount)
				    {
						
					let paidamount=parseFloat(amount);
					let accountbalance=$('#debitbalance').val();
					let balanceamt=parseFloat(accountbalance);
					let difference=balanceamt-paidamount;
					let gbankname=$("#drfrom>option:selected").text();
					let bankname=gbankname.includes('OD');
					
					if(bankname==true)
						{
					// console.log(difference);
					if((difference<-5000000) && (paidamount>balanceamt))
						{
						
						$('#debitbalance').addClass('green-border');
						alert("Check Bank balance");
						$('#paidamountnow').val("");
						}
					else
					{
					$('#debitbalance').removeClass('green-border');
					}
						}
					else
						{
						if(paidamount>balanceamt)
						{
						
						$('#debitbalance').addClass('green-border');
						alert("Check Bank balance");
						$('#paidamountnow').val("");
						}
					else
					{
					$('#debitbalance').removeClass('green-border');
					}
						}
					}
					
					
					function saladvanceamtcalc(amount)
				    {
					$('#saladtotalamount').val('0.0');
					  let excessamount=$('#saladexcessamt').val();
					  let pendingamount=$('#saladpendingamt').val();
					  			  
					  if (excessamount==='null' || excessamount===''|| excessamount===null || excessamount===0 || excessamount===undefined)
						{
							$('#saladlegalname').addClass('green-border');
							
							alert("select Proper Party");
						return false;
						}
					  else if(pendingamount==='null' || pendingamount===''|| pendingamount===null || pendingamount===0 || pendingamount===undefined)
						  {
						  $('#saladlegalname').addClass('green-border');	
							alert("select Proper Party");
						return false;
						  
						  }
					  else {
						  $('#saladlegalname').removeClass('green-border');
					  
					  let exceamt=parseFloat(excessamount);
					  let pendamt=parseFloat(pendingamount);
					  let billamount=parseFloat(amount);
					  
					  let totalamount=(billamount-pendamt)+exceamt;
					  
					  $('#saladtotalamount').val(totalamount);
					  }
				  }
	
					// update sales party profile form
					$(document).ready(function(){
						
						$(".editsalespartyamountdetails").click(function(){
							 
							 var parid=$(this).attr('id'); 
							$.ajax({
						url:"salespartyprofile.jsp",
						data:"upparid1="+parid,
						type:"post",	
						async: false,
						success:function(data){
						$(".content-wrapper").html(data);
						}

						});
						});
					});
					
					// update sales party pending and advance amount details
					function updatesalespartyprofileform()
					{
						let uparid=$("#hparid1").val();
						
						let excessamount=$('#fexcess').val();
					    let pendingamount=$('#fpending').val();
					    
					    
					  if(excessamount === 'null' || excessamount === '' || excessamount === null)
							{
							alert("Check these values");
							$('#fexcess').addClass('green-border');
							return false;
							}
					  
					  else if(pendingamount === 'null' || pendingamount === '' || pendingamount === null)
						{
						  alert("Check these values");
						$('#fpending').addClass('green-border');
						$('#fexcess').removeClass('green-border');
						return false;
						}
					  
					  else{
						  $('#fpending').removeClass('green-border');
							$('#fexcess').removeClass('green-border');
					 
						   var dataString="excessamount="+excessamount+"&pendingamount="+pendingamount+"&uparid="+uparid;
						  $.ajax({
					     type:"POST",
					      url:"UpdateSalesPartyAmtProfileDetails",
					      async: false,
					      data: dataString,
					      success: function(data){
					      $('.content-wrapper').html(data);
					 }
					});
					  }
					}
					
					
					
					
					function getserviceentrynullvalue()
					{
					$(document).ready(function() {
							   // let parid=$('#parid').val();
							   // let
								// legalname=$("#parid>option:selected").text();
						       let dategetone=$('#atdateone').val();
						       let dategettwo=$('#atdatetwo').val();
										$.ajax({
											        type:"POST",
											        url:"servicebillnullparty.jsp",
											        async: false,
											        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
											        success: function(data){
											        $('#purentrynullvalue').html(data);
											   }
											 });
											return true;
							         });
					}
					
					
					function servicebilladdtopurchaseparty()
					{
					   var empid = [];
						    $.each($("input[name='checkbox']:checked"), function(){
						    	empid.push($(this).val());
						    });
						  // alert(empid);
						    let purentid=$('#wopartypurentid').val();
						    
					  let length=empid.length;
					  
					  if(empid === 'null' || empid === '' || empid === null || empid===0)
							{
							alert("Check these values Select these fields");
							$('#studenttable').addClass('green-border');
							 
							$("#selcardbody").fadeIn("slow");
							return false;
							}
					  else if(length === 'null' || length === '' || length===null || length == 0)
					  {
					  	$('#selcardbody').removeClass('green-border');
					  alert("select proper Service bill");
						$('#studenttable').addClass('green-border');
					  return false;
					  }
					  
					  else if(purentid==='null' || purentid===''||purentid===null)
					  {
					  alert("Select proper Purchase Party");
					  $('#studenttable').removeClass('green-border');
					  $('#wopartypurentid').addClass('green-border');
					  $('#legalname').addClass('green-border');
						$("#wopartypurentid").fadeIn("slow");
					  }

					  else{
					  	$('#studenttable').removeClass('green-border');
					  	$('#wopartypurentid').removeClass('green-border');
					  	
					  	$('#legalname').removeClass('green-border');
					  /*
						 * var
						 * dataString="excessamount="+excessamount+"&pendingamount="+pendingamount+"&uparid="+uparid;
						 */
						   var dataString="scentidvalue="+empid+"&purentidvalue="+purentid;
						  $.ajax({
					     type:"POST",
					      url:"UpdatePurchaseEntryIDinServiceBill",
					      async: false,
					      data: dataString,
					      success: function(data){
					      $('.content-wrapper').html(data);
					 }
					});
					  }
					}
					
					// Purchase Advance Voucher generation entry
					$(document).ready(function(){
						  $("#salesadvvougenentry").unbind("click").click(function(e){
						  e.preventDefault();
						    e.stopPropagation();
					$.ajax({url:"saleadvvougenentry.jsp", async: false, success: function(result){
					$(".content-wrapper").html(result);
					}});
					});
					});
					
					// add Purchase advance voucher generation entry
					function addsalesadvougen()
					{
						 let parid=$('#legalname').val();
						 let partyname=$("#legalname>option:selected").text();
						 let amounttype=$('#amounttype').val();
						 let datevalue=$('#datevalue').val();
						 let finalamount=$('#finalamount').val();
						 let description=$('#description').val();
						 let actyid=$('#drfrom').val();
						 let accounttypename=$("#drfrom>option:selected").text();
						 let combinedescription=partyname+" ";
						
						if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
						{
						$('#legalname').addClass('green-border');
						alert("select Party name");
						return false;
						}
						
						else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
						{
						$('#amounttype').addClass('green-border');
						$('#legalname').removeClass('green-border');
						alert("select which bank");
						$('#invocieno').val("")
						return false;
						}
												
						else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
						{
						$('#datevalue').addClass('green-border');
						$('#amounttype').removeClass('green-border');
						$('#legalname').removeClass('green-border');
						alert("select Proper date");
						return false;
						}
						
						else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
						{
						$('#datevalue').removeClass('green-border');
						$('#drfrom').addClass('green-border');
						$('#amounttype').removeClass('green-border');
						$('#legalname').removeClass('green-border');
						alert("select Proper account type");
						return false;
						}
						
							
						else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
						{
						$('#finalamount').addClass('green-border');	
						$('#datevalue').removeClass('green-border');
						$('#amounttype').removeClass('green-border');
						$('#legalname').removeClass('green-border');
						alert("How much did you received?");
						return false;
						}
						
						else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
						{
							$('#finalamount').removeClass('green-border');	
							$('#legalname').removeClass('green-border');
							$('#amounttype').removeClass('green-border');
							$('#datevalue').removeClass('green-border');
							$('#description').addClass('green-border');	
						alert("select Proper Description");
						return false;
						}
						
						else
							{
							
							$('#datevalue').removeClass('green-border');
							$('#legalname').removeClass('green-border');
							$('#amounttype').removeClass('green-border');
							$('#description').removeClass('green-border');	
							$('#finalamount').removeClass('green-border');
							$('#drfrom').removeClass('green-border');
							
							$.ajax({
						url: 'AddSalesVoucherGenEntry?parid='+parid+"&partyname="+partyname+"&amounttype="+amounttype+
						"&datevalue="+datevalue+"&finalamount="+finalamount+"&description="+description+
						"&actyid="+actyid+"&combinedescription="+combinedescription+"&accounttypename="+accounttypename,
						type: 'POST',
						processData: false,
						contentType: false,
						success: function(data){
							$(".content-wrapper").html(data);
						  }
						});
						
					}
					}
					
					function deletesaladvvouentry(id) {

					    if (confirm("Are you sure?, Do you want to delete this entry?")) {
					    	var value=id;
					    	
					    		$.ajax({
					    		url:"DeleteSalesVoucherEntryDetails",
					    		type:"post",
					    		data:"values="+value,
					    		async: false,
					    		success:function(data){
					    		$(".content-wrapper").html(data);
					    		}
					    		
					    		});
					    }
					    return false;
					}
					
					$(document).ready(function(){
						  $("#salesadvreport").unbind("click").click(function(e){
									  e.preventDefault();
									    e.stopPropagation();
								$.ajax({url:"saladvoucherentrydaterangereport.jsp", async: false, success: function(result){
								$(".content-wrapper").html(result);
								}});
								});
								});
								
								// table view of get date range based purchase
								// report
								function daterangesalexpensereportgen()
								{
								$(document).ready(function() {
										   // let parid=$('#parid').val();
										   // let
											// legalname=$("#parid>option:selected").text();
									       let dategetone=$('#atdateone').val();
									       let dategettwo=$('#atdatetwo').val();
													$.ajax({
														        type:"POST",
														        url:"saladvoucherentrydaterangereport.jsp",
														        async: false,
														        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
														        success: function(data){
														        $('.content-wrapper').html(data);
														   }
														 });
														return true;
										         });
								}
								
		// Purchase party paid amount entry
		$(document).ready(function(){
		$("#purchasepartypaidamount").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"purchasepartypaidamountentry.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		// Purchase Party's payment proofs entry page
		$(".purchasepartypaymentproof").click(function(){
			 var filepath=$(this).attr('id'); 
			/* alert(filepath); */
			$.ajax({
				data:"filepathtoview="+filepath,
		url:"purchasepartypaidamountentry.jsp?filepathtoview="+filepath,
		
		type:"post",	
		async: false,
		success:function(data){
			
			 
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#pdf-iframe").attr("src", "GetPurPartyPaymentReceiptPDFFile?getfilepath="+filepath);
		            $("#pdfviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
	/* }); */


	// img file view form
	/* $(document).ready(function(){ */
		
		$(".purchasepartypaymentproofimg").click(function(){
			 var filepath=$(this).attr('id'); 
			 var billno = $(this).closest("tr").find(".billno").text();
			/* alert(billno); */
			  var datevalue = $(this).closest("tr").find(".datevalue").text();
			  /* alert(datevalue); */
			$.ajax({
				data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		url:"purchasepartypaidamountentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		
		type:"post",	
		async: false,
		success:function(data){
			
			
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#img-iframe").attr("src", "GetPurPartyPaymentReceiptIMGFile?getfilepath="+filepath);
		       	
		       	
		            $("#imgviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
		
		// Party Profile delete page
		function deletepurchasepaymentproofs(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchasePartyPaymentEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		
		// Purchase party paid amount adjustment
		$(document).ready(function(){
		$("#purchasepartyinvadjust").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"purchaepartypaidamountadjustment.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function getpurpartyinvdetails(purentid)
		{
			 	$('#billamt').val('No Records');
				$('#finalamount').val('No Records');
			
					$.ajax({
							method: "POST",
					                    url: "GetBillAmountDetails?purentid="+purentid,
					                    dataType: 'json',
					                   success : function(json) {
					 	               var info1=json.data;
					 	                  
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                          $('#billamt').val(element.purparbillamount);
												  $('#finalamount').val(element.purparfinalamount);
					 	                   });  
					 	                    
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#billamt').val('ERROR');
							                        $('#finalamount').val('ERROR');
					                        	               }
					                    });
		}
		
		function purpartypaymentadjustment(amount)
	    {
		let paynow=parseFloat(amount);
		let totalpaidamount=$('#partpaidamt').val();
		let billamount=$('#billamt').val();
		let paidamount=$('#finalamount').val();
		
		let totpaidamt=parseFloat(totalpaidamount);
		let bilamt=parseFloat(billamount);
		let paidamt=parseFloat(paidamount);
		
		let billbalance=bilamt-paidamt;
			
		if (paynow<=totpaidamt)
			{
			$('#partpaidamt').removeClass('green-border');
			$('#finalamount').removeClass('green-border');
			$('#billamt').removeClass('green-border');
			}
		else
			{
			alert("Check Total paid amount & Paid amount");
			$('#partpaidamt').addClass('green-border');
			$('#finalamount').addClass('green-border');
			$('#billamt').addClass('green-border');
			$('#topay').val('');
			}
		}
		
		function calculatesalespartyremainingbalance(amount)
	    {
		let paynow=parseFloat(amount);
		let totalpaidamount=$('#partpaidamt').val();
		let billamount=$('#billamt').val();
		let paidamount=$('#finalamount').val();
		let purchasefromsales=$('#purfrsalesparty').val();
		let gettds=$('#tdsamount').val();
		
		let totpaidamt=parseFloat(totalpaidamount);
		let bilamt=parseFloat(billamount);
		let paidamt=parseFloat(paidamount);
		let tdsamount=parseFloat(gettds);
		let purfromsl=parseFloat(purchasefromsales);
		
		let billbalance=(tdsamount+purfromsl+paidamt);
		let billbalance1=bilamt-billbalance;
		
		let bilbal=parseFloat(billbalance1);
		
		console.log(billbalance);
		console.log(billbalance1);
		
		if ((paynow<=totpaidamt)&&(paynow<=bilbal))
			{
			$('#partpaidamt').removeClass('green-border');
			$('#finalamount').removeClass('green-border');
			$('#billamt').removeClass('green-border');
			}
		
		else
			{
			alert("Check Total paid amount & Paid amount");
			$('#partpaidamt').addClass('green-border');
			$('#finalamount').addClass('green-border');
			$('#billamt').addClass('green-border');
			$('#topay').val('');
			}
		}
		
		function addpurchasepartypayadjustment()
		{
			 let parid=$('#legalname1').val();
			 let legalname=$("#legalname1>option:selected").text();
			 let totalpaidamount=$('#partpaidamt').val();
			 let totalbalance=$('#partbalamt').val();
			 let purentid=$('#partinvno').val();
			 let billamount=$('#billamt').val();
			 let finalamount=$('#finalamount').val();
			 let paynow=$('#topay').val();
			
			 let transactiondate=$('#transactiondate').val();
			 let description=$('#description1').val();
			 
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Purchase party name");
			return false;
			}
						
			else if (partpaidamt==='null' || partpaidamt===''|| partpaidamt===null || partpaidamt===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (totalbalance==='null' || totalbalance===''|| totalbalance===null || totalbalance===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (purentid==='null' || purentid===''|| purentid===null || purentid===undefined)
			{
				$('#partinvno').addClass('green-border');
				alert("Select Proper invoice no.");
				$('#legalname1').removeClass('green-border');
			}
			else if (billamount==='null' || billamount===''|| billamount===null || billamount===undefined)
			{
				$('#billamt').addClass('green-border');
				$('#partinvno').removeClass('green-border');
				alert("Enter proper bill amount");
				$('#legalname1').removeClass('green-border');
			}
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#transactiondate').addClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#billamt').removeClass('green-border');
			alert("select Proper Transaction date");
			return false;
			}			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').addClass('green-border');	
			alert("Enter Proper Description");
			return false;
			}
			else
				{
				$('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				let dataString="parid="+parid+"&legalname="+legalname+"&totalpaidamount="+totalpaidamount+
				"&totalbalance="+totalbalance+"&purentid="+purentid+"&billamount="+billamount+
				"&finalamount="+finalamount+"&paynow="+paynow+"&transactiondate="+transactiondate+
				"&description="+description;
			$.ajax({
				type: "POST",
			url: "AddPurchasePartyAdjustmentAmount",
			async: false,
			data: dataString,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		// Party Profile delete page
		function deletepurchasepartypaymentadjustment(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchasePartyPaymentAdjustmentEntry",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		
		
		// Purchase party paid amount report
		$(document).ready(function(){
		$("#purchasepartypaymentpaidreport").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"purchasepartypaymentpaidreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function partywisepaymentpaidreceipt()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"purchasepartypaymentpaidreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function paymentpaiddaterangereport(filepath)
		{
		$(document).ready(function(){
			$.ajax({
					data:"filepathtoview="+filepath,
			url:"purchasepartypaymentpaidreport.jsp?filepathtoview="+filepath,
			
			type:"get",	
			async: false,
			success:function(data){
				
			       	$("#pdf-iframe").attr("src", "GetPurPartyPaymentReceiptPDFFile?getfilepath="+filepath);
			            $("#pdfviewer-modal").modal("show");
			     }

			});
			});
		/* }); */
		}

		// img file view form
		function  paymentpaidproofimg(filepath)
		{
	
				// var filepath=$(this).attr('id');
				 var billno = $(this).closest("tr").find(".billno").text();
				/* alert(billno); */
				  var datevalue = $(this).closest("tr").find(".datevalue").text();
				  /* alert(datevalue); */
				$.ajax({
					data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			url:"purchasepartypaymentpaidreport.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			
			type:"get",	
			async: false,
			success:function(data){
				
			       	$("#img-iframe").attr("src", "GetPurPartyPaymentReceiptIMGFile?getfilepath="+filepath);
		 	
			       	
			            $("#imgviewer-modal").modal("show");
			     
			}

				});
		
		}
		
		function deletepurchasepartypaymentpaidreport(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchasePartyPaymentReportDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		
		
		// Purchase party paid amount report
		$(document).ready(function(){
		$("#purchasepartyadjustedamtreport").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"purchasepartypaymentadjustedreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function partywisepaymentadjustmentreport()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"purchasepartypaymentadjustedreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		// Party Profile delete page
		function deletepurchasepartypayadjustreport(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchasePartyPaymentAdjustReport",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Purchase party paid amount entry
		$(document).ready(function(){
		$("#servicepartypaidamount").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"servicepartypaidamountentry.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		
		function addservicepartypaidamountentry()
		{
			 let parid=$('#legalname1').val();
			 let legalname=$("#legalname1>option:selected").text();
			 let totalpaidamount=$('#serparttotpaidamt').val();
			 let invocieno=$('#invocieno1').val();
			 let transactiondate=$('#transactiondate1').val();
			 let actyid=$('#drfrom').val();
			 let debitbalance=$('#debitbalance').val();
			 let paidnowamount=$('#paidamountnow').val();
			
			 let description=$('#description1').val();
			 let combinedescription="Service Party's "+"_"+legalname+" Paid amount is Rs."+paidnowamount+ " voucher no "+invocieno;
				var fd = new FormData();  
			 let dateInMillisecs = Date.now();
			let newname=legalname+dateInMillisecs;
			
			fd.append('file', $('#attachmentfile1')[0].files[0] );
		
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Purchase party name");
			return false;
			}
						
			else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
			{
			$('#invocieno1').addClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("Enter proper bill no");
			return false;
			}
			
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#transactiondate1').addClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select Proper Transaction date");
			return false;
			}
			else if ($('#attachmentfile1').get(0).files.length === 0) {
				alert("Attach concern file");
				$('#attachmentfile1').addClass('green-border');
				$('#transactiondate1').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				return false;
			}
			else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
			{
			$('#transactiondate1').removeClass('green-border');
			$('#drfrom').addClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper Bank Account");
			return false;
			}
			
			
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#datevalue1').removeClass('green-border');
			$('#transactiondate1').addClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper account type");
			return false;
			}
			
			else if (debitbalance==='null' || debitbalance===''|| debitbalance===null || debitbalance===0 || debitbalance===undefined)
			{
			
			$('#transactiondate1').removeClass('green-border');
			$('#drfrom').addClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper Bank Account");
			return false;
			}
			
			else if (paidnowamount==='null' || paidnowamount===''|| paidnowamount===null || paidnowamount==0 || paidnowamount===undefined)
			{
				$('#paidamountnow').addClass('green-border');	
				$('#attachmentfile1').removeClass('green-border');
				$('#transactiondate1').removeClass('green-border');
			
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper Amount");
			return false;
			}
			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#paidamountnow').removeClass('green-border');	
				$('#attachmentfile1').removeClass('green-border');
				$('#transactiondate1').removeClass('green-border');
				
			$('#transactiondate1').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			$('#description1').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			else
				{
				
				$('#transactiondate1').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#transactiondate1').removeClass('green-border');
				$('#parid1').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				$('#paidamountnow').removeClass('green-border');
				$('#attachmentfile1').removeClass('green-border');
			$.ajax({
			url: 'AddServicePartyPaidAmountEntry?parid='+parid+"&legalname="+legalname+"&finalinvoice="+invocieno+
			"&transactiondate="+transactiondate+"&paidnowamount="+paidnowamount+"&debitbalance="+debitbalance+
			"&description="+description+"&actyid="+actyid+"&combinedescription="+combinedescription+
			"&totalpaidamount="+totalpaidamount,
			data: fd,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		$(".servicepartypaymentproof").click(function(){
			 var filepath=$(this).attr('id'); 
			/* alert(filepath); */
			$.ajax({
				data:"filepathtoview="+filepath,
		url:"servicepartypaidamountentry.jsp?filepathtoview="+filepath,
		
		type:"post",	
		async: false,
		success:function(data){
			
			 
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#pdf-iframe").attr("src", "GetSerPartyPaymentReceiptPDFFile?getfilepath="+filepath);
		            $("#pdfviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
	/* }); */


	// img file view form
	/* $(document).ready(function(){ */
		
		$(".servicepartypaymentproofimg").click(function(){
			 var filepath=$(this).attr('id'); 
			 var billno = $(this).closest("tr").find(".billno").text();
			/* alert(billno); */
			  var datevalue = $(this).closest("tr").find(".datevalue").text();
			  /* alert(datevalue); */
			$.ajax({
				data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		url:"servicepartypaidamountentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		
		type:"post",	
		async: false,
		success:function(data){
			
			
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#img-iframe").attr("src", "GetSerPartyPaymentReceiptIMGFile?getfilepath="+filepath);
		       	
		       	
		            $("#imgviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
		
		// Service Party payment entry delete page
		function deleteservicepaymentproofs(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServicePartyPaymentEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		$(document).ready(function(){
			$("#servicepartyinvadjust").unbind("click").click(function(e){
				e.preventDefault();
				e.stopPropagation();
				$.ajax({url:"servicepartypaidamountadjustment.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
		
		function getadservicepartyamtdetail(partyid)
		{
		// let status="active";
			/* $(document).ready(function() { */
				// $('#excessamt').find('option').remove();
			$('#partinvno').find('option').remove();
			 $('#partbalamt').val('No Records');
			$('#partpaidamt').val('No Records');
			
										
								$.ajax({
											method: "POST",
					                        url: "GetServiceExcessandPendingAmt?partyid="+partyid,
					                        dataType: 'json',
					                        success : function(json) {
					 	                    var info1=json.data;
					 	                    // var sessionlistval;
					 	                   // sessionlistval = '<option
											// value="">Select Any
											// value</option>';
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                        /*
												 * sessionlistval += '<option
												 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
												 * 
												 * $('#subcate').append(sessionlistval);
												 */
						                      $('#partbalamt').val(element.serparbalance);
						                        $('#partpaidamt').val(element.serpartotalpaidamt);
					 	                   });  
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#partbalamt').val('ERROR');
						                        $('#partpaidamt').val('ERROR');
					                        	               }
					                    });
								
								$.ajax({
									method: "POST",
			                        url: "GetServiceInvoiceNoDetails?partyid="+partyid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 sessionlistval += '<option value="'+element.serchargeentid+'">'+element.serchargeinvoiceno+'</option>';
			 	                   }); 
										 $('#partinvno').append(sessionlistval);
										 
				                        /*
										 * $('#excessamt').val(element.parexcessamt);
										 * $('#pendingamt').val(element.parpendamt);
										 */
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partinvno').val('ERROR');
				                       // $('#pendingamt').val('ERROR');
			                        	               }
			                    });
								
								
		}
		
		function getservicepartyinvdetails(purentid)
		{
			 	$('#billamt').val('No Records');
				$('#finalamount').val('No Records');
			
					$.ajax({
							method: "POST",
					                    url: "GetServiceBillAmountDetails?purentid="+purentid,
					                    dataType: 'json',
					                   success : function(json) {
					 	               var info1=json.data;
					 	                  
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                          $('#billamt').val(element.serparbillamount);
												  $('#finalamount').val(element.serparfinalamount);
					 	                   });  
					 	                    
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#billamt').val('ERROR');
							                        $('#finalamount').val('ERROR');
					                        	               }
					                    });
		}
		
		function addservicepartypayadjustment()
		{
			 let parid=$('#legalname1').val();
			 let legalname=$("#legalname1>option:selected").text();
			 let totalpaidamount=$('#partpaidamt').val();
			 let totalbalance=$('#partbalamt').val();
			 let purentid=$('#partinvno').val();
			 let billamount=$('#billamt').val();
			 let finalamount=$('#finalamount').val();
			 let paynow=$('#topay').val();
			
			 let transactiondate=$('#transactiondate').val();
			 let description=$('#description1').val();
			 
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Purchase party name");
			return false;
			}
						
			else if (partpaidamt==='null' || partpaidamt===''|| partpaidamt===null || partpaidamt===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (totalbalance==='null' || totalbalance===''|| totalbalance===null || totalbalance===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (purentid==='null' || purentid===''|| purentid===null || purentid===undefined)
			{
				$('#partinvno').addClass('green-border');
				alert("Select Proper invoice no.");
				$('#legalname1').removeClass('green-border');
			}
			else if (billamount==='null' || billamount===''|| billamount===null || billamount===undefined)
			{
				$('#billamt').addClass('green-border');
				$('#partinvno').removeClass('green-border');
				alert("Enter proper bill amount");
				$('#legalname1').removeClass('green-border');
			}
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#transactiondate').addClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#billamt').removeClass('green-border');
			alert("select Proper Transaction date");
			return false;
			}			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').addClass('green-border');	
			alert("Enter Proper Description");
			return false;
			}
			else
				{
				$('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				let dataString="parid="+parid+"&legalname="+legalname+"&totalpaidamount="+totalpaidamount+
				"&totalbalance="+totalbalance+"&purentid="+purentid+"&billamount="+billamount+
				"&finalamount="+finalamount+"&paynow="+paynow+"&transactiondate="+transactiondate+
				"&description="+description;
			$.ajax({
				type: "POST",
			url: "AddServicePartyAdjustmentAmount",
			async: false,
			data: dataString,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		// Party Profile delete page
		function deleteservicepartypaymentadjustment(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServicePartyPaymentAdjustmentEntry",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Purchase party paid amount report
		$(document).ready(function(){
		$("#servicepartypaymentpaidreport").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"servicepartypaymentpaidreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function partywisepaymentpaidreceipt()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"servicepartypaymentpaidreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function paymentpaiddaterangereport(filepath)
		{
		$(document).ready(function(){
			$.ajax({
					data:"filepathtoview="+filepath,
			url:"servicepartypaymentpaidreport.jsp?filepathtoview="+filepath,
			
			type:"get",	
			async: false,
			success:function(data){
				
			       	$("#pdf-iframe").attr("src", "GetSerPartyPaymentReceiptPDFFile?getfilepath="+filepath);
			            $("#pdfviewer-modal").modal("show");
			     }

			});
			});
		/* }); */
		}

		// img file view form
		function  paymentpaidproofimg(filepath)
		{
	
				// var filepath=$(this).attr('id');
				 var billno = $(this).closest("tr").find(".billno").text();
				/* alert(billno); */
				  var datevalue = $(this).closest("tr").find(".datevalue").text();
				  /* alert(datevalue); */
				$.ajax({
					data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			url:"servicepartypaymentpaidreport.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			
			type:"get",	
			async: false,
			success:function(data){
				
			       	$("#img-iframe").attr("src", "GetSerPartyPaymentReceiptIMGFile?getfilepath="+filepath);
		 	
			       	
			            $("#imgviewer-modal").modal("show");
			     
			}

				});
		
		}
		
		
		function deleteservicepartypaymentpaidreport(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServicePartyPaymentReportDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Purchase party paid amount report
		$(document).ready(function(){
		$("#servicepartyadjustedamtreport").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"servicepartypaymentadjustedreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		
		function servicepartypayadjreport()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"servicepartypaymentadjustedreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function deleteservicepartypayadjustreport(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServicePartyPaymentAdjustReport",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Party Profile delete page
		function deleteserviceentrydaterangedetails(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServiceDateRangeEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Sales party paid amount entry
		$(document).ready(function(){
		$("#salespartypaidamount").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"salespartypaidamountentry.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
				
		function addsalespartyreceivedamtentry()
		{
			 let parid=$('#legalname1').val();
			 let legalname=$("#legalname1>option:selected").text();
			 let totalpaidamount=$('#saladexcessamt').val();
			 let invocieno=$('#invocieno1').val();
			 let transactiondate=$('#transactiondate1').val();
			 let actyid=$('#drfrom').val();
			 let debitbalance=$('#debitbalance').val();
			 let paidnowamount=$('#paidamountnow').val();
			
			 let description=$('#description1').val();
			 let combinedescription="Sales Party's "+"_"+legalname+" Received amount is Rs."+paidnowamount+ " voucher no "+invocieno;
				var fd = new FormData();  
			 let dateInMillisecs = Date.now();
			let newname=legalname+dateInMillisecs;
			
			fd.append('file', $('#attachmentfile1')[0].files[0] );
		
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Sale party name");
			return false;
			}
						
			else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
			{
			$('#invocieno1').addClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("Enter proper bill no");
			return false;
			}
			
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#transactiondate1').addClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select Proper Transaction date");
			return false;
			}
			else if ($('#attachmentfile1').get(0).files.length === 0) {
				alert("Attach concern file");
				$('#attachmentfile1').addClass('green-border');
				$('#transactiondate1').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				return false;
			}
			else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
			{
			$('#transactiondate1').removeClass('green-border');
			$('#drfrom').addClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper Bank Account");
			return false;
			}
			
			
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#datevalue1').removeClass('green-border');
			$('#transactiondate1').addClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper account type");
			return false;
			}
			
			else if (debitbalance==='null' || debitbalance===''|| debitbalance===null || debitbalance===0 || debitbalance===undefined)
			{
			
			$('#transactiondate1').removeClass('green-border');
			$('#drfrom').addClass('green-border');
			$('#attachmentfile1').removeClass('green-border');
			// $('#ceclassification').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper Bank Account");
			return false;
			}
			
			else if (paidnowamount==='null' || paidnowamount===''|| paidnowamount===null || paidnowamount==0 || paidnowamount===undefined)
			{
				$('#paidamountnow').addClass('green-border');	
				$('#attachmentfile1').removeClass('green-border');
				$('#transactiondate1').removeClass('green-border');
			
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			alert("select Proper Amount");
			return false;
			}
			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#paidamountnow').removeClass('green-border');	
				$('#attachmentfile1').removeClass('green-border');
				$('#transactiondate1').removeClass('green-border');
				
			$('#transactiondate1').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			// $('#typegroup').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			// $('#subcate').removeClass('green-border');
			$('#description1').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			else
				{
				
				$('#transactiondate1').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#transactiondate1').removeClass('green-border');
				$('#parid1').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				$('#paidamountnow').removeClass('green-border');
				$('#attachmentfile1').removeClass('green-border');
			$.ajax({
			url: 'AddSalesPartyReceivedAmountEntry?parid='+parid+"&legalname="+legalname+"&finalinvoice="+invocieno+
			"&transactiondate="+transactiondate+"&paidnowamount="+paidnowamount+"&debitbalance="+debitbalance+
			"&description="+description+"&actyid="+actyid+"&combinedescription="+combinedescription+
			"&totalpaidamount="+totalpaidamount,
			data: fd,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
				
		// Purchase Party's payment proofs entry page
		$(".servicepartypaymentproofreceipt").click(function(){
			 var filepath=$(this).attr('id'); 
			$.ajax({
				data:"filepathtoview="+filepath,
		url:"salespartypaidamountentry.jsp?filepathtoview="+filepath,
		
		type:"post",	
		async: false,
		success:function(data){
			       	$("#pdf-iframe").attr("src", "GetSalePartyPaymentReceiptPDFFile?getfilepath="+filepath);
		            $("#pdfviewer-modal").modal("show");
		       	}
		});
		});
	
		
		$(".servicepartypaymentproofreceiptimg").click(function(){
			 var filepath=$(this).attr('id'); 
			 var billno = $(this).closest("tr").find(".billno").text();
			/* alert(billno); */
			  var datevalue = $(this).closest("tr").find(".datevalue").text();
			  /* alert(datevalue); */
			$.ajax({
				data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		url:"salespartypaidamountentry.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		
		type:"post",	
		async: false,
		success:function(data){
			   	$("#img-iframe").attr("src", "GetSalePartyPaymentReceiptIMGFile?getfilepath="+filepath);
		       	$("#imgviewer-modal").modal("show");
		      }

		});
		});
		
		function deletesalepaymentproofs(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteSalesPartyPaymentEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Sales party paid amount adjustment
		$(document).ready(function(){
		$("#salespartyinvadjust").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"salespartypaidamountadjustment.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function getsalesadpartyamtdetail(partyid)
		{
		// let status="active";
			/* $(document).ready(function() { */
				// $('#excessamt').find('option').remove();
			$('#partinvno').find('option').remove();
			 $('#partbalamt').val('No Records');
			$('#partpaidamt').val('No Records');
			$('#billamt').val('');
			$('#finalamount').val('');
										
								$.ajax({
											method: "POST",
					                        url: "GetSalesPartyExcessandPendingAmt?partyid="+partyid,
					                        dataType: 'json',
					                        success : function(json) {
					 	                    var info1=json.data;
					 	                    
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                        
						                      $('#partbalamt').val(element.salparpendamt);
						                        $('#partpaidamt').val(element.salparexcessamt);
					 	                   });  
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#partbalamt').val('ERROR');
						                        $('#partpaidamt').val('ERROR');
					                        	               }
					                    });
								
								$.ajax({
									method: "POST",
			                        url: "GetSalesInvoiceNoDetails?partyid="+partyid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 sessionlistval += '<option value="'+element.parsalentid+'">'+element.parsalinvoiceno+'</option>';
			 	                   }); 
										 $('#partinvno').append(sessionlistval);
										 
				                        /*
										 * $('#excessamt').val(element.parexcessamt);
										 * $('#pendingamt').val(element.parpendamt);
										 */
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partinvno').val('ERROR');
				                       // $('#pendingamt').val('ERROR');
			                        	               }
			                    });
								
								
		}
		
		function getsalepartyinvdetails(purentid)
		{
			 	$('#billamt').val('No Records');
				$('#finalamount').val('No Records');
				$('#tdsamount').val('No Records');
				$('#purfrsalesparty').val('No Records');
					$.ajax({
							method: "POST",
					                    url: "GetSaleBillAmountDetails?purentid="+purentid,
					                    dataType: 'json',
					                   success : function(json) {
					 	               var info1=json.data;
					 	                  
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                          $('#billamt').val(element.purparbillamount);
												  $('#finalamount').val(element.purparfinalamount);
												  $('#tdsamount').val(element.purpartdsamount);
												  $('#purfrsalesparty').val(element.purpartosalesbillamount)
					 	                   });  
					 	                    
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#billamt').val('ERROR');
							                        $('#finalamount').val('ERROR');
							                        $('#tdsamount').val('ERROR');
							                        $('#purfrsalesparty').val('ERROR');
					                        	               }
					                    });
		}
		
		function getsalbillinvnoandbankaccount(purentid)
		{
			 	$('#billamt').val('No Records');
				$('#finalamount').val('No Records');
				$('#oldtdsamt').val('No Records');
				$('#purfromsales').val('No Records');
					$.ajax({
							method: "POST",
					                    url: "GetSaleBillInvoiceAmtBankAccDetails?purentid="+purentid,
					                    dataType: 'json',
					                   success : function(json) {
					 	               var info1=json.data;
					 	                          $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                          $('#billamt').val(element.purparbillamount);
												  $('#finalamount').val(element.purparfinalamount);
												  $('#bankacc').val(element.salparbankaccname);
												  $('#accbalance').val(element.salparbankaccbalance);
												  $('#hiddenactyid').val(element.salparactyid);
												  $('#oldtdsamt').val(element.salpartdsamount);
												  $('#purfromsales').val(element.purpartosalesbillamount);
					 	                    		});  
					 	                    },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#billamt').val('ERROR');
							                        $('#finalamount').val('ERROR');
							                        $('#oldtdsamt').val('ERROR');
							                        $('#purfromsales').val('ERROR');
					                        	               }
					                    });
		}
		
		function addsalespartypayadjustment()
		{
			 let parid=$('#legalname1').val();
			 let legalname=$("#legalname1>option:selected").text();
			 let totalpaidamount=$('#partpaidamt').val();
			 let totalbalance=$('#partbalamt').val();
			 let purentid=$('#partinvno').val();
			 let billamount=$('#billamt').val();
			 let finalamount=$('#finalamount').val();
			 let paynow=$('#topay').val();
			
			 let transactiondate=$('#transactiondate').val();
			 let description=$('#description1').val();
			 
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Purchase party name");
			return false;
			}
						
			else if (partpaidamt==='null' || partpaidamt===''|| partpaidamt===null || partpaidamt===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (totalbalance==='null' || totalbalance===''|| totalbalance===null || totalbalance===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (purentid==='null' || purentid===''|| purentid===null || purentid===undefined)
			{
				$('#partinvno').addClass('green-border');
				alert("Select Proper invoice no.");
				$('#legalname1').removeClass('green-border');
			}
			else if (billamount==='null' || billamount===''|| billamount===null || billamount===undefined)
			{
				$('#billamt').addClass('green-border');
				$('#partinvno').removeClass('green-border');
				alert("Enter proper bill amount");
				$('#legalname1').removeClass('green-border');
			}
			else if (transactiondate==='null' || transactiondate===''|| transactiondate===null || transactiondate===0 || transactiondate===undefined)
			{
			$('#transactiondate').addClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#billamt').removeClass('green-border');
			alert("select Proper Transaction date");
			return false;
			}			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').addClass('green-border');	
			alert("Enter Proper Description");
			return false;
			}
			else
				{
				$('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				let dataString="parid="+parid+"&legalname="+legalname+"&totalpaidamount="+totalpaidamount+
				"&totalbalance="+totalbalance+"&purentid="+purentid+"&billamount="+billamount+
				"&finalamount="+finalamount+"&paynow="+paynow+"&transactiondate="+transactiondate+
				"&description="+description;
			$.ajax({
				type: "POST",
			url: "AddSalesPartyAdjustmentAmount",
			async: false,
			data: dataString,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		function deletesalespartypaymentadjustment(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteSalesPartyPaymentAdjustmentEntry",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		
		
		$(document).ready(function(){
			$("#salespartytdsadjustment").unbind("click").click(function(e){
				e.preventDefault();
				e.stopPropagation();
				$.ajax({url:"salespartytdsamountadjustment.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
		function salespartytdsamountadjustment(amount)
	    {
		let tdsamount=parseFloat(amount);
		// let totalpaidamount=$('#partpaidamt').val();
		let billamount=$('#billamt').val();
		let paidamount=$('#finalamount').val();
		let saletopurchase=$('#purfromsales').val();
		
		// let totpaidamt=parseFloat(totalpaidamount);
		let bilamt=parseFloat(billamount);
		let paidamt=parseFloat(paidamount);
		let saletopur=parseFloat(saletopurchase);
		let billbalance=bilamt-(paidamt+saletopur);
			
		if (tdsamount<=billbalance)
			{
			$('#paidamountnow').removeClass('green-border');
			$('#finalamount').removeClass('green-border');
			$('#billamt').removeClass('green-border');
			}
		else
			{
			alert("Check TDS Amount or try to remove adjustment amount and retry TDS amount");
			// $('#partpaidamt').addClass('green-border');
			$('#finalamount').addClass('green-border');
			$('#billamt').addClass('green-border');
			$('#purfromsales').addClass('green-border');
			$('#topay').val('');
			}
		}
		
		function addsalespartytdsamtadjustment()
		{
			 let parid=$('#legalname1').val();
			 let legalname=$("#legalname1>option:selected").text();
			 let totalpaidamount=$('#partpaidamt').val();
			 let totalbalance=$('#partbalamt').val();
			 let purentid=$('#partinvno').val();
			 let invoiceno=$("#partinvno>option:selected").text();
			 
			 let billamount=$('#billamt').val();
			 let finalamount=$('#finalamount').val();
			 let paynow=$('#topay').val();
			 let oldtdsamt=$('#oldtdsamt').val();
			 // let actyid=$('#drfrom').val();
			// let accountbalance=$('#debitbalance').val();
			
			 let tdsamt=parseFloat(oldtdsamt);
			 
				
			 
			 
			// let transactiondate=$('#transactiondate').val();
			 let description=$('#description1').val();
			 
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Purchase party name");
			return false;
			}
						
			else if (partpaidamt==='null' || partpaidamt===''|| partpaidamt===null || partpaidamt===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (totalbalance==='null' || totalbalance===''|| totalbalance===null || totalbalance===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("Refresh the page and continue");
			return false;
			}
			
			else if (purentid==='null' || purentid===''|| purentid===null || purentid===undefined)
			{
				$('#partinvno').addClass('green-border');
				alert("Select Proper invoice no.");
				$('#legalname1').removeClass('green-border');
			}
			else if (billamount==='null' || billamount===''|| billamount===null || billamount===undefined)
			{
				$('#billamt').addClass('green-border');
				$('#partinvno').removeClass('green-border');
				alert("Enter proper bill amount");
				$('#legalname1').removeClass('green-border');
			}
			/*
			 * else if (transactiondate==='null' || transactiondate===''||
			 * transactiondate===null || transactiondate===0 ||
			 * transactiondate===undefined) {
			 * $('#transactiondate').addClass('green-border');
			 * $('#partinvno').removeClass('green-border');
			 * $('#legalname1').removeClass('green-border');
			 * $('#billamt').removeClass('green-border'); alert("select Proper
			 * Transaction date"); return false; }
			 */		
			 
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
			// $('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').addClass('green-border');	
			alert("Enter Proper Description");
			return false;
			}
			 /*
				 * else if (actyid==='null' || actyid===''|| actyid===null ||
				 * actyid===undefined) { $('#drfrom').addClass('green-border');
				 * $('#partinvno').removeClass('green-border');
				 * $('#legalname1').removeClass('green-border');
				 * $('#billamt').removeClass('green-border');
				 * $('#description1').removeClass('green-border'); alert("Select
				 * proper bank account"); return false; }
				 */
			 else if(tdsamt!=0)
				{
				$('#topay').val('');
				$('#oldtdsamt').addClass('green-border');
				// $('#drfrom').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').removeClass('green-border');
				alert("already TDS amount adjusted for this invoice");
				}
			
			 else if (paynow==='null' || paynow===''|| paynow===null || paynow===undefined)
				{
					$('#topay').addClass('green-border');
					$('#partinvno').removeClass('green-border');
					$('#legalname1').removeClass('green-border');
					$('#billamt').removeClass('green-border');
					$('#description1').removeClass('green-border');
					alert("Enter proper TDS amount");
				return false;
				}
			
			else
				{
				// $('#transactiondate').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#billamt').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				// $('#drfrom').removeClass('green-border');
				let dataString="parid="+parid+"&legalname="+legalname+"&totalpaidamount="+totalpaidamount+
				"&totalbalance="+totalbalance+"&purentid="+purentid+"&billamount="+billamount+"&invoiceno="+invoiceno+
				"&finalamount="+finalamount+"&paynow="+paynow+"&description="+description;
			$.ajax({
				type: "POST",
			url: "AddSalesPartyTDSAmtAdjustmentAmount",
			async: false,
			data: dataString,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		function deletesalespartytdsamount(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteSalesPartyTDSAmtAdjustmentEntry",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		// Purchase party paid amount report
		$(document).ready(function(){
		$("#salespartypaymentpaidreport").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"salespartypaymentpaidreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function salespartypaymentpaidreceipt()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"salespartypaymentpaidreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function salepartyreceiveddaterangereport(filepath)
		{
		$(document).ready(function(){
			$.ajax({
					data:"filepathtoview="+filepath,
			url:"salespartypaymentpaidreport.jsp?filepathtoview="+filepath,
			
			type:"get",	
			async: false,
			success:function(data){
				
			       	$("#pdf-iframe").attr("src", "GetSalePartyPaymentReceiptPDFFile?getfilepath="+filepath);
			            $("#pdfviewer-modal").modal("show");
			     }

			});
			});
		/* }); */
		}

		// img file view form
		function  paymentpaidproofimg(filepath)
		{
	
				// var filepath=$(this).attr('id');
				 var billno = $(this).closest("tr").find(".billno").text();
				/* alert(billno); */
				  var datevalue = $(this).closest("tr").find(".datevalue").text();
				  /* alert(datevalue); */
				$.ajax({
					data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			url:"salespartypaymentpaidreport.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
			
			type:"get",	
			async: false,
			success:function(data){
				
			       	$("#img-iframe").attr("src", "GetSalePartyPaymentReceiptIMGFile?getfilepath="+filepath);
		 	
			       	
			            $("#imgviewer-modal").modal("show");
			     
			}

				});
		
		}
		
		function deletesalepaymentproofsreport(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) 
		    {
		    	var value=id;
		    	$.ajax({
		    		url:"DeleteSalesPartyPaymentEntryDetailsReport",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		});
		    }
		    return false;
		}
		
		
		// Purchase party paid amount report
		$(document).ready(function(){
		$("#salespartyadjustedamtreport").unbind("click").click(function(e){
			e.preventDefault();
			e.stopPropagation();
			$.ajax({url:"salespartypaymentadjustedreport.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function salespartywisepaymentadjustmentreport()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"salespartypaymentadjustedreport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function delsalpartypamtadjustreport(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DelSalPartyPaymentAdjustEntryReport",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		$(document).ready(function(){
			$("#salespartytdsadjustedamtreport").unbind("click").click(function(e){
				e.preventDefault();
				e.stopPropagation();
				$.ajax({url:"salespartytdspaymentadjustedreport.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			function salepartytdspayadjustreport()
			{
			$(document).ready(function() {
					   let parid=$('#parid').val();
					   let legalname=$("#parid>option:selected").text();
				       let dategetone=$('#atdateone').val();
				       let dategettwo=$('#atdatetwo').val();
								$.ajax({
									        type:"POST",
									        url:"salespartytdspaymentadjustedreport.jsp",
									        async: false,
									        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
									        success: function(data){
									        $('.content-wrapper').html(data);
									   }
									 });
									return true;
					         });
			}
			
			function deletesalespartytdsamountreport(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeleteSalesPartyTDSAmtAdjustmentEntryReport",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			// Purchase Advance Voucher generation entry
			$(document).ready(function(){
				  $("#purinvpartvougenentry").unbind("click").click(function(e){
				  e.preventDefault();
				    e.stopPropagation();
			$.ajax({url:"purinvpartpaymentvougenentry.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
			
			function addpartpaymentpurchaseadvougen()
			{
				 let parid=$('#legalname1').val();
				 let partyname=$("#legalname1>option:selected").text();
				 let invoiceno=$('#partinvno>option:selected').text();
				 let amounttype=$('#amounttype').val();
				 let datevalue=$('#datevalue').val();
				 let finalamount=$('#finalamount').val();
				 let description=$('#description').val();
				 let paytype=$('#paytype').val();
				 let actyid=$('#drfrom').val();
				 let accounttypename=$("#drfrom>option:selected").text();
				 let combinedescription=partyname+" ";
				
				if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
				{
				$('#legalname1').addClass('green-border');
				alert("select Party name");
				return false;
				}
				
				
				if (invoiceno==='null' || invoiceno===''|| invoiceno===null || invoiceno===0 || invoiceno===undefined)
				{
				$('#partinvno').addClass('green-border');
				$('#legalname1').removeClass('green-border');
				alert("select proper invoice no");
				return false;
				}
				
				
				if (paytype==='null' || paytype===''|| paytype===null || paytype===0 || paytype===undefined)
				{
				$('#paytype').addClass('green-border');
				$('#legalname1').removeClass('green-border');
				alert("select proper Payment type");
				return false;
				}
				
				else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
				{
				$('#amounttype').addClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#paytype').removeClass('green-border');
				alert("select which bank");
				$('#invocieno').val("")
				return false;
				}
										
				else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
				{
				$('#datevalue').addClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#paytype').removeClass('green-border');
				alert("select Proper date");
				return false;
				}
				
				else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
				{
				$('#datevalue').removeClass('green-border');
				$('#drfrom').addClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#paytype').removeClass('green-border');
				alert("select Proper account type");
				return false;
				}
				
					
				else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
				{
				$('#finalamount').addClass('green-border');	
				$('#datevalue').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#paytype').removeClass('green-border');
				alert("How much did you paid?");
				return false;
				}
				
				else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
				{
					$('#finalamount').removeClass('green-border');	
					$('#legalname1').removeClass('green-border');
					$('#partinvno').removeClass('green-border');
					$('#amounttype').removeClass('green-border');
					$('#datevalue').removeClass('green-border');
					$('#paytype').removeClass('green-border');
					$('#description').addClass('green-border');	
				alert("select Proper Description");
				return false;
				}
				
				else
					{
					
					$('#datevalue').removeClass('green-border');
					$('#legalname1').removeClass('green-border');
					$('#partinvno').removeClass('green-border');
					$('#paytype').removeClass('green-border');
					$('#amounttype').removeClass('green-border');
					$('#description').removeClass('green-border');	
					$('#finalamount').removeClass('green-border');
					$('#drfrom').removeClass('green-border');
					
					$.ajax({
				url: 'AddPurchasepartpaymentVoucherGenEntry?parid='+parid+"&partyname="+partyname+"&amounttype="+amounttype+
				"&datevalue="+datevalue+"&finalamount="+finalamount+"&description="+description+"&invoiceno="+invoiceno+
				"&actyid="+actyid+"&combinedescription="+combinedescription+"&accounttypename="+accounttypename+"&paytype="+paytype,
				type: 'POST',
				processData: false,
				contentType: false,
				success: function(data){
					$(".content-wrapper").html(data);
				  }
				});
				
			}
			}
			
			function deletepurpartpaymentvouentry(id) {

			    if (confirm("Are you sure?, Do you want to delete this entry?")) {
			    	var value=id;
			    	
			    		$.ajax({
			    		url:"DeletePurchasePartPaymentVoucherEntryDetails",
			    		type:"post",
			    		data:"values="+value,
			    		async: false,
			    		success:function(data){
			    		$(".content-wrapper").html(data);
			    		}
			    		
			    		});
			    }
			    return false;
			}
			
			// date range purchase party part payment entry
			$(document).ready(function(){
			  $("#purchasepartpaymentreport").unbind("click").click(function(e){
						  e.preventDefault();
						    e.stopPropagation();
					$.ajax({url:"purpartpaymententrydaterangereport.jsp", async: false, success: function(result){
					$(".content-wrapper").html(result);
					}});
					});
					});
					
					// table view of get date range based purchase report
					function daterangepartpaymentgenreport()
					{
					$(document).ready(function() {
							   // let parid=$('#parid').val();
							   // let
								// legalname=$("#parid>option:selected").text();
						       let dategetone=$('#atdateone').val();
						       let dategettwo=$('#atdatetwo').val();
										$.ajax({
											        type:"POST",
											        url:"purpartpaymententrydaterangereport.jsp",
											        async: false,
											        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
											        success: function(data){
											        $('.content-wrapper').html(data);
											   }
											 });
											return true;
							         });
					}
					
					function deletepurpartpaymentvouentry(id) {

					    if (confirm("Are you sure?, Do you want to delete this entry?")) {
					    	var value=id;
					    	
					    		$.ajax({
					    		url:"DeletePurchasePartPaymentVoucherEntryDetails",
					    		type:"post",
					    		data:"values="+value,
					    		async: false,
					    		success:function(data){
					    		$(".content-wrapper").html(data);
					    		}
					    		
					    		});
					    }
					    return false;
					}
					
					
					// Sales Advance Voucher generation entry
					$(document).ready(function(){
						  $("#salesinvpartvougenentry").unbind("click").click(function(e){
						  e.preventDefault();
						    e.stopPropagation();
					$.ajax({url:"salesinvpartpayvougenentry.jsp", async: false, success: function(result){
					$(".content-wrapper").html(result);
					}});
					});
					});
					
					function addpartpaysalespartpaymentvougen()
					{
						 let parid=$('#legalname1').val();
						 let partyname=$("#legalname1>option:selected").text();
						 let invoiceno=$('#partinvno>option:selected').text();
						 let amounttype=$('#amounttype').val();
						 let datevalue=$('#datevalue').val();
						 let paytype=$('#paytype').val();
						 let finalamount=$('#finalamount').val();
						 let description=$('#description').val();
						 let actyid=$('#drfrom').val();
						 let accounttypename=$("#drfrom>option:selected").text();
						 let combinedescription=partyname+" ";
						
						if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
						{
						$('#legalname1').addClass('green-border');
						alert("select Party name");
						return false;
						}
						
						
						if (invoiceno==='null' || invoiceno===''|| invoiceno===null || invoiceno===0 || invoiceno===undefined)
						{
						$('#partinvno').addClass('green-border');
						$('#legalname1').removeClass('green-border');
						alert("select proper invoice no");
						return false;
						}
						
						
						if (paytype==='null' || paytype===''|| paytype===null || paytype===0 || paytype===undefined)
						{
						$('#paytype').addClass('green-border');
						$('#legalname1').removeClass('green-border');
						alert("select proper invoice no");
						return false;
						}
						
						else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
						{
						$('#amounttype').addClass('green-border');
						$('#partinvno').removeClass('green-border');
						$('#paytype').removeClass('green-border');
						$('#legalname1').removeClass('green-border');
						alert("select which bank");
						$('#invocieno').val("")
						return false;
						}
												
						else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
						{
						$('#datevalue').addClass('green-border');
						$('#amounttype').removeClass('green-border');
						$('#paytype').removeClass('green-border');
						$('#partinvno').removeClass('green-border');
						$('#legalname1').removeClass('green-border');
						alert("select Proper date");
						return false;
						}
						
						else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
						{
						$('#datevalue').removeClass('green-border');
						$('#drfrom').addClass('green-border');
						$('#paytype').removeClass('green-border');
						$('#amounttype').removeClass('green-border');
						$('#partinvno').removeClass('green-border');
						$('#legalname1').removeClass('green-border');
						alert("select Proper account type");
						return false;
						}
						
							
						else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
						{
						$('#finalamount').addClass('green-border');	
						$('#datevalue').removeClass('green-border');
						$('#amounttype').removeClass('green-border');
						$('#paytype').removeClass('green-border');
						$('#partinvno').removeClass('green-border');
						$('#legalname1').removeClass('green-border');
						alert("How much did you paid?");
						return false;
						}
						
						else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
						{
							$('#finalamount').removeClass('green-border');	
							$('#legalname1').removeClass('green-border');
							$('#partinvno').removeClass('green-border');
							$('#amounttype').removeClass('green-border');
							$('#paytype').removeClass('green-border');
							$('#datevalue').removeClass('green-border');
							$('#description').addClass('green-border');	
						alert("select Proper Description");
						return false;
						}
						
						else
							{
							
							$('#datevalue').removeClass('green-border');
							$('#legalname1').removeClass('green-border');
							$('#partinvno').removeClass('green-border');
							$('#amounttype').removeClass('green-border');
							$('#paytype').removeClass('green-border');
							$('#description').removeClass('green-border');	
							$('#finalamount').removeClass('green-border');
							$('#drfrom').removeClass('green-border');
							
							$.ajax({
						url: 'AddSalesPartPayVouGenEntry?parid='+parid+"&partyname="+partyname+"&amounttype="+amounttype+
						"&datevalue="+datevalue+"&finalamount="+finalamount+"&description="+description+"&invoiceno="+invoiceno+
						"&actyid="+actyid+"&combinedescription="+combinedescription+
						"&accounttypename="+accounttypename+"&paytype="+paytype,
						type: 'POST',
						processData: false,
						contentType: false,
						success: function(data){
							$(".content-wrapper").html(data);
						  }
						});
						
					}
					}
					
					function deletesalespartpaymentvouentry(id) {

					    if (confirm("Are you sure?, Do you want to delete this entry?")) {
					    	var value=id;
					    	
					    		$.ajax({
					    		url:"DelSalesPartPayVouEntryDetails",
					    		type:"post",
					    		data:"values="+value,
					    		async: false,
					    		success:function(data){
					    		$(".content-wrapper").html(data);
					    		}
					    		
					    		});
					    }
					    return false;
					}
					
	$(document).ready(function(){
		  $("#salespartpaymentreport").unbind("click").click(function(e){
		  e.preventDefault();
	    e.stopPropagation();
	$.ajax({url:"salespartpaymententrydaterangereport.jsp", async: false, success: function(result){
	$(".content-wrapper").html(result);
	}});
	});
	});
	
	function daterangesalespartpaymentgenreport()
	{
	$(document).ready(function() {
			   // let parid=$('#parid').val();
			   // let
				// legalname=$("#parid>option:selected").text();
		       let dategetone=$('#atdateone').val();
		       let dategettwo=$('#atdatetwo').val();
						$.ajax({
							        type:"POST",
							        url:"salespartpaymententrydaterangereport.jsp",
							        async: false,
							        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
							        success: function(data){
							        $('.content-wrapper').html(data);
							   }
							 });
							return true;
			         });
	}
	
	// over all bank report
	
	// get Salary Details
	$(document).ready(function(){
		  $("#overallbankreport").unbind("click").click(function(e){
		  e.preventDefault();
		    e.stopPropagation();
	$.ajax({url: "bankoverallreport.jsp", async: false, success: function(result){
	$(".content-wrapper").html(result);
	}
	});
	});
	});
	
	function passthedatevalue()
	{
		let fromdate=$('#fromdate').val();
		let todate=$('#todate').val();
		let actyid=$('#bankacc').val();	
		let bankaccountname=$("#bankacc>option:selected").text();
		
			if(actyid === 'null' || actyid === '' || actyid === null)
			{
				$('#bankacc').addClass('green-border');
		  		  alert("Select Which bank");
		  				
				
			}
			else if(fromdate === 'null' || fromdate === '' || fromdate === null)
	  		{
	  		$('#fromdate').addClass('green-border');
	  		$('#bankacc').removeClass('green-border');
	  		  alert("Select from date");
	  				}
	  		
	  		else if(todate === 'null' || todate === '' || todate === null)
	  			{
	  			$('#fromdate').removeClass('green-border');
	  			$('#bankacc').removeClass('green-border');
	  			$('#todate').addClass('green-border');
		  		 alert("Select to date");
	  			}
	  		
	  		else
	  			{
	  			$('#fromdate').removeClass('green-border');
	  			$('#todate').removeClass('green-border');
	  			$('#bankacc').removeClass('green-border');
	  			
	  			dataString="fromdate="+fromdate+"&todate="+todate+"&actyid="+actyid+"&bankaccountname="+bankaccountname;
	  					$.ajax({
	  						        type:"POST",
	  						        url:"bankoverallreport.jsp",
	  						        async: false,
	  						        data: dataString,
	  						        success: function(data){
	  						        $('.content-wrapper').html(data);
	  						   }
	  						 });
	  					}     
	}
	
	
	function getexpensefiles()
	{
		
		let fromdate=$(':hidden#hiddenfromdatevalue').val();
		let todate=$(':hidden#hiddentodatedatevalue').val();
		let actyid=$(':hidden#hiddenactyidvalue').val();
		
	$(document).ready(function() {
		$('#expensedownload').find('option').remove();
		let linkarray=new Array();
					$.ajax({
									method: "POST",
			                        url: "GetExpenseEntryReceipts?actyid="+actyid+"&fromdate="+fromdate+"&todate="+todate,
			                        dataType: 'json',
			                        
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                   // console.log(info1);
			 	                    var sessionlistval;
			 	                    // sessionlistval = '<option value="">Select
									// Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        sessionlistval = element.exentryreceipt;
				                        linkarray.push("file://"+sessionlistval);
				                        download(linkarray);
				                        // linkarray.push(sessionlistval);
				                        // console.log('final value
										// is'+sessionlistval);
				                        // console.log('link array in
										// '+linkarray)
			 	                  });
			 	                    
			 	                    
			 	                   // console.log('final value
									// is'+sessionlistval);
			 	                   console.log('link array out '+linkarray)
			 	                   download(linkarray);
			 	                   
			 	               /*
								 * var link = document.createElement('a');
								 * 
								 * link.setAttribute('download', null);
								 * link.style.display = 'none';
								 * 
								 * document.body.appendChild(link);
								 * 
								 * for (var i = 0; i < linkarray.length; i++) {
								 * link.setAttribute('href', linkarray[i]);
								 * link.click(); }
								 * 
								 * document.body.removeChild(link);
								 */
			 	                   
			 	                   // alert(linkarray[0]);
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#expensedownload').append('<option value="">No Values</option>');
			                        	               }
			                    });
			});
	}
	
	   var download = function() {
	       for(var i=0; i<arguments.length; i++) {
	         var iframe = $('<iframe style="visibility: collapse;"></iframe>');
	         $('body').append(iframe);
	         var content = iframe[0].contentDocument;
	         var form = '<form action="' + arguments[i] + '" method="GET"></form>';
	         content.write(form);
	         $('form', content).submit();
	         setTimeout((function(iframe) {
	           return function() { 
	             iframe.remove(); 
	           }
	         })(iframe), 12000);
	       }
	     }
	   
	   $(".updatebillamount").click(function(){
			 var getpurentid=$(this).attr('id'); 
			 if (confirm("Are you sure?, Do you want to update the invoice amount?")) {
		    	// var getpurentid=getpurentid;
		    	dataString="getpurentid="+getpurentid;
		    		$.ajax({
		    		url:"purchaseentry.jsp",
		    		type:"post",
		    		data:dataString,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		$("#updatebillamt-modal").modal("show");
		    		}
		    		});
		    }
		    return false;
	   });
	   
	   function updatepurchasepartybillamount()
	   {
	   		let hpurentid=$("#hpurentid").val();
	   		let hparid=$("#hparid").val();
	   		let oldbillamount=$('#oldbillamount').val();
	       let newbillamount=$('#newbillamount').val();
	       let hbalance=$('#hbalance').val();
	       
	       
	       
	     if(hpurentid === 'null' || hpurentid === '' || hpurentid === null || hpurentid ===0)
	   		{
	   		alert("Refresh the whole page and try again");
	   		
	   		return false;
	   		}
	     
	     else if(hparid === 'null' || hparid === '' || hparid === null)
	   	{
	    	 alert("Refresh the whole page and try again");
	   	return false;
	   	}
	     else if(oldbillamount === 'null' || oldbillamount === '' || oldbillamount===null)
	     {
	     	
	     alert("Old bill amount is empty");
	   	$('#oldbillamount').addClass('green-border');
	     return false;
	     }
	     
	     else if(newbillamount==='null' || newbillamount===''||newbillamount===null)
	     {
	     alert("Enter new bill amount");
	     $('#newbillamount').addClass('green-border');
	     }
	     
	     else if(hbalance==='null' || hbalance===''||hbalance===null)
	     {
	   	  alert("Refresh the whole page and try again");

	   	 
	   	}
	     
	     else{
	   	  	$('#newbillamount').removeClass('green-border');
	   	  		    
	   	   var dataString="hpurentid="+hpurentid+"&hparid="+hparid+"&oldbillamount="+oldbillamount
	   	   +"&newbillamount="+newbillamount+"&hbalance="+hbalance;
	   	  $.ajax({
	        type:"POST",
	         url:"UpdatePurchaseEntryBillAmount",
	         async: false,
	         data: dataString,
	         success: function(data){
	         $('.content-wrapper').html(data);
	    }
	   });
	     }
	   }
	   
	   $(".rupdatebillamount").click(function(){
			 var getpurentid=$(this).attr('id'); 
			 if (confirm("Are you sure?, Do you want to update the invoice amount?")) {
		    	// var getpurentid=getpurentid;
		    	dataString="getpurentid="+getpurentid;
		    		$.ajax({
		    		url:"purchaseentrydaterangereport.jsp",
		    		type:"post",
		    		data:dataString,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		$("#updatebillamt-modal").modal("show");
		    		}
		    		
		    		});
		    }
		    return false;
	   });
	   
	   function rupdatepurchasepartybillamount()
	   {
	   		let hpurentid=$("#hpurentid").val();
	   		let hparid=$("#hparid").val();
	   		let oldbillamount=$('#oldbillamount').val();
	       let newbillamount=$('#newbillamount').val();
	       let hbalance=$('#hbalance').val();
	       
	       
	       
	     if(hpurentid === 'null' || hpurentid === '' || hpurentid === null || hpurentid ===0)
	   		{
	   		alert("Refresh the whole page and try again");
	   		
	   		return false;
	   		}
	     
	     else if(hparid === 'null' || hparid === '' || hparid === null)
	   	{
	    	 alert("Refresh the whole page and try again");
	   	return false;
	   	}
	     else if(oldbillamount === 'null' || oldbillamount === '' || oldbillamount===null)
	     {
	     	
	     alert("Old bill amount is empty");
	   	$('#oldbillamount').addClass('green-border');
	     return false;
	     }
	     
	     else if(newbillamount==='null' || newbillamount===''||newbillamount===null)
	     {
	     alert("Enter new bill amount");
	     $('#newbillamount').addClass('green-border');
	     }
	     
	     else if(hbalance==='null' || hbalance===''||hbalance===null)
	     {
	   	  alert("Refresh the whole page and try again");
	   	}
	     
	     else{
	   	  	$('#newbillamount').removeClass('green-border');
	   	  		    
	   	   var dataString="hpurentid="+hpurentid+"&hparid="+hparid+"&oldbillamount="+oldbillamount
	   	   +"&newbillamount="+newbillamount+"&hbalance="+hbalance;
	   	  $.ajax({
	        type:"POST",
	         url:"UpdatePurchaseEntryBillAmount",
	         async: false,
	         data: dataString,
	         success: function(data){
	         $('.content-wrapper').html(data);
	    }
	   });
	     }
	   }
	   
	    $(document).ready(function(){ 
		  $("#remindersetup").unbind("click").click(function(e){
		  e.preventDefault();
		  e.stopPropagation();
	$.ajax({url: "remindersetup.jsp", async: false, success: function(result){
	  $(".content-wrapper").html(result);
	}});
	});
	    });
	    
	    function addremindersetup()
	    {
	    	let datevalue=$('#datevalue').val();
	        let description=$('#description').val();
	        let selectstatus="active";
	        
	      if(datevalue === 'null' || datevalue === '' || datevalue === null || datevalue===0)
	    		{
	    		alert("Select the proper date");
	    		$('#datevalue').addClass('green-border');
	    		return false;
	    		}
	      
	      else if(description === 'null' || description === '' || description === null)
	    	{
	    	alert("Enter the proper description");
	    	$('#description').addClass('green-border');
	    	$('#datevalue').removeClass('green-border');
	    	return false;
	    	}
	  
	      else{
	    	 
	    		$('#datevalue').removeClass('green-border');
	    		$('#description').removeClass('green-border');
	     
	    	   var dataString="datevalue="+datevalue+"&description="+description+"&selectstatus="+selectstatus;
	    	  $.ajax({
	         type:"POST",
	          url:"AddReminder",
	          async: false,
	          data: dataString,
	          success: function(data){
	          $('.content-wrapper').html(data);
	     }
	    });
	      }
	    }
	    
	    
	    $(document).ready(function(){
	    	
	    	$(".editremindersetup").click(function(){
	    			  
	    	/* $("#updatedept-modal").modal("show") */
	    		 var rmid=$(this).attr('id'); 
	    	$.ajax({
	    	url:"remindersetup.jsp",
	    	type:"post",
	    	data:"gcatid="+rmid,
	    	async: false,
	    	success:function(data){
	    	$(".content-wrapper").html(data);
	    	}
	    	});
	    	});
	    });
	    // category update details
	    function updatereminder()
	    {
	  
	    	// var udatevalue=$("#udatevalue").val();
	    	var udescription = $("#udescription").val();
	    	var urmid=$('#urmid').val();
	    	
	    	if(urmid==""){
	    		
	    		alert("Refresh the whole page and try again");
	    		 $("#urmid").focus();
	    		 
	    		return false;
	    		}
	    	
	    /*
		 * else if(udatevalue==""){
		 * 
		 * alert("Enter Date"); $("#udatevalue").focus(); return false; }
		 */
	    	
	    	   
	    	else if(udescription==""){
	    			 alert("Enter Description");
	    			 $("#udescription").focus();
	    			return false;
	    		}
	    	else
	    		{
	    	   
	    		 dataString1="udescription="+udescription+"&urmid="+urmid;
	    	  $.ajax({
	           type:"POST",
	            url:"UpdateReminderDetails",
	            async: false,
	            data: dataString1,
	            
	            success: function(data){
	            	
	            
	            	       $('.content-wrapper').html(data);
	       }
	     });
	 
	    		}
	  
	     } 
	    
	    function deletereminder(id) {
	        if (confirm("Are you sure?, Do you want to delete this item?")) {
	        	var value=id;
	        	$.ajax({
	        		url:"DeleteReminder",
	        		type:"post",
	        		data:"values="+value,
	        		async: false,
	        		success:function(data){
	        		$(".content-wrapper").html(data);
	        		}
	        		});
	        }
	        return false;
	    }
	    
	    $(document).ready(function(){ 
			  $("#dashboard").unbind("click").click(function(e){
			  e.preventDefault();
			  e.stopPropagation();
		$.ajax({url: "dashboard.jsp", async: false, success: function(result){
		  $(".content-wrapper").html(result);
		}});
		});
		    });
	    
	    $(document).ready(function(){ 
			  $("#charts").unbind("click").click(function(e){
			  e.preventDefault();
			  e.stopPropagation();
		$.ajax({url: "charts.jsp", async: false, success: function(result){
		  $(".content-wrapper").html(result);
		}});
		});
		    });
	    
	    
	    
	    
	    $(document).ready(function(){ 
			  $("#opentdsfile").unbind("click").click(function(e){
			  e.preventDefault();
			  e.stopPropagation();
		$.ajax({url: "salespartytdsamountadjustment.jsp", async: false, success: function(result){
		  $(".content-wrapper").html(result);
		}});
		});
		    });
	    
	  function addpurchasebillintodiscontinue()
		{
		    let purentid=$('#purentidget').val();
			if(purentid==='null' || purentid===''||purentid===null)
		  {
		  alert("Select proper Purchase Party and select proper Invoice no.");
		  $('#purentidget').addClass('green-border');
		  }
		else{
		   	$('#purentidget').removeClass('green-border');
		   var dataString="purentid="+purentid;
			  $.ajax({
			  type:"POST",
		      url:"AddPartyBilltoDiscontinue",
		      async: true,
		      data: dataString,
		      success: function(data){
		      $('.content-wrapper').html(data);
		 }
		});
		  }
		}
	  
	  function getdiscontinuebilldetails()
		{
		$(document).ready(function() {
				   // let parid=$('#parid').val();
				   // let
					// legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"purpartydiscontinuebills.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
								        success: function(data){
								        $('#purentrynullvalue').html(data);
								   }
								 });
								return true;
				         });
		}
	  
	  function deletediscontinuebilldetails(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeletePurchaseDiscontinueDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
	  
	  $(document).ready(function(){
		  $("#seradvvougenentry").unbind("click").click(function(e){
		  e.preventDefault();
		    e.stopPropagation();
	$.ajax({url:"seradvvougenentry.jsp", async: false, success: function(result){
	$(".content-wrapper").html(result);
	}});
	});
	});
	  
	  function addserviceadvougen()
		{
			 let parid=$('#legalname1').val();
			 let partyname=$("#legalname1>option:selected").text();
			 let purparid=$('#legalname').val();
			 let purentid=$('#purentid').val();
			 let amounttype=$('#amounttype').val();
			 let datevalue=$('#datevalue').val();
			 let finalamount=$('#finalamount').val();
			 let description=$('#description').val();
			 let actyid=$('#drfrom').val();
			 let accounttypename=$("#drfrom>option:selected").text();
			 let combinedescription=partyname+" ";
			
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Service Party name");
			return false;
			}
			
			else if (purparid==='null' || purparid===''|| purparid===null || purparid===0 || purparid===undefined)
			{
			$('#legalname').addClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select Purchase Party name");
			return false;
			}
			
			else if (purentid==='null' || purentid===''|| purentid===null || purentid===0 || purentid===undefined)
			{
			$('#purentid').addClass('green-border');
			$('#legalname').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select Purchase Party name");
			return false;
			}
			
			else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
			{
			$('#amounttype').addClass('green-border');
			$('#purentid').removeClass('green-border');
			$('#legalname').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select which bank");
			$('#invocieno').val("")
			return false;
			}
									
			else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
			{
			$('#datevalue').addClass('green-border');
			$('#amounttype').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#purentid').removeClass('green-border');
			$('#legalname').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
			
			else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
			{
			$('#datevalue').removeClass('green-border');
			$('#drfrom').addClass('green-border');
			$('#amounttype').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#purentid').removeClass('green-border');
			$('#legalname').removeClass('green-border');
			alert("select Proper account type");
			return false;
			}
			
				
			else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
			{
			$('#finalamount').addClass('green-border');	
			$('#datevalue').removeClass('green-border');
			$('#amounttype').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#purentid').removeClass('green-border');
			$('#legalname').removeClass('green-border');
			alert("How much did you paid?");
			return false;
			}
			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#finalamount').removeClass('green-border');	
				$('#legalname1').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#description').addClass('green-border');	
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
			alert("select Proper Description");
			return false;
			}
			
			else
				{
				
				$('#datevalue').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#description').removeClass('green-border');	
				$('#finalamount').removeClass('green-border');
				$('#purentid').removeClass('green-border');
				$('#legalname').removeClass('green-border');
				$('#drfrom').removeClass('green-border');
				
				$.ajax({
			url: 'AddServiceVoucherGenEntry?parid='+parid+"&partyname="+partyname+"&amounttype="+amounttype+
			"&datevalue="+datevalue+"&finalamount="+finalamount+"&description="+description+"&purparid="+purparid+"&purentid="+purentid+
			"&actyid="+actyid+"&combinedescription="+combinedescription+"&accounttypename="+accounttypename,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
	  
	  function deleteseradvvouentry(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServiceVoucherEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
	  
		$(document).ready(function(){
			  $("#serinvpartvougenentry").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"serinvpartpaymentvougenentry.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function getserviceadpartyamtdetail(partyid)
		{
			$('#partinvno').find('option').remove();
			$('#partbalamt').val('No Records');
			$('#partpaidamt').val('No Records');
		
			/*
			 * $('#purpartyname').remove(); $('.purpartyname').remove();
			 * $('#purpartyname').find('input').remove();
			 */
			
			
			
								$.ajax({
									method: "POST",
			                        url: "GetServicePurchaseInvoiceNoDetails?partyid="+partyid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var sessionlistval;
			 	                     let partyname;
			 	                     let partyinvoiceno;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 sessionlistval += '<option value="'+element.serchargeentid+'">'+element.serchargeinvoiceno+'</option>';
										 partyname=element.serchargepartyname;
										 partyinvoiceno=element.serchargepurinvoiceno;
										 
			 	                   }); 
										 $('#partinvno').append(sessionlistval);
										 $('#purpartyname').val(partyname);
										 $('#purchaseparentid').val(partyinvoiceno);
										 
				                       
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partinvno').val('ERROR');
				                        $('#purpartyname').val('ERROR');
				                        $('#purchaseparentid').val('ERROR');
			                        	               }
			                    });
								
								
		}
		
		function addservicepartpaymentadvougen()
		{
			 let parid=$('#legalname1').val();
			 let partyname=$("#legalname1>option:selected").text();
			 let invoiceno=$('#partinvno').val();
			 let amounttype=$('#amounttype').val();
			 let datevalue=$('#datevalue').val();
			 let finalamount=$('#finalamount').val();
			 let description=$('#description').val();
			 let paytype=$('#paytype').val();
			 let actyid=$('#drfrom').val();
			 let accounttypename=$("#drfrom>option:selected").text();
			 let combinedescription=partyname+" ";
			
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Party name");
			return false;
			}
			
			
			if (invoiceno==='null' || invoiceno===''|| invoiceno===null || invoiceno===0 || invoiceno===undefined)
			{
			$('#partinvno').addClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select proper invoice no");
			return false;
			}
			
			
			if (paytype==='null' || paytype===''|| paytype===null || paytype===0 || paytype===undefined)
			{
			$('#paytype').addClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("select proper Payment type");
			return false;
			}
			
			else if (amounttype==='null' || amounttype===''|| amounttype===null || amounttype===0 || amounttype===undefined)
			{
			$('#amounttype').addClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#paytype').removeClass('green-border');
			alert("select which bank");
			$('#invocieno').val("")
			return false;
			}
									
			else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
			{
			$('#datevalue').addClass('green-border');
			$('#amounttype').removeClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#paytype').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
			
			else if (actyid==='null' || actyid===''|| actyid===null || actyid===0 || actyid===undefined)
			{
			$('#datevalue').removeClass('green-border');
			$('#drfrom').addClass('green-border');
			$('#amounttype').removeClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#paytype').removeClass('green-border');
			alert("select Proper account type");
			return false;
			}
			
				
			else if (finalamount==='null' || finalamount===''|| finalamount===null || finalamount===0 || finalamount===undefined)
			{
			$('#finalamount').addClass('green-border');	
			$('#datevalue').removeClass('green-border');
			$('#amounttype').removeClass('green-border');
			$('#partinvno').removeClass('green-border');
			$('#legalname1').removeClass('green-border');
			$('#paytype').removeClass('green-border');
			alert("How much did you paid?");
			return false;
			}
			
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#finalamount').removeClass('green-border');	
				$('#legalname1').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#paytype').removeClass('green-border');
				$('#description').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			
			else
				{
				
				$('#datevalue').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
				$('#partinvno').removeClass('green-border');
				$('#paytype').removeClass('green-border');
				$('#amounttype').removeClass('green-border');
				$('#description').removeClass('green-border');	
				$('#finalamount').removeClass('green-border');
				$('#drfrom').removeClass('green-border');
				
				$.ajax({
			url: 'AddServicepartpayVouGenEntry?parid='+parid+"&partyname="+partyname+"&amounttype="+amounttype+
			"&datevalue="+datevalue+"&finalamount="+finalamount+"&description="+description+"&invoiceno="+invoiceno+
			"&actyid="+actyid+"&combinedescription="+combinedescription+"&accounttypename="+accounttypename+"&paytype="+paytype,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		// date range voucher entry
		$(document).ready(function(){
		  $("#serviceadvreport").unbind("click").click(function(e){
					  e.preventDefault();
					    e.stopPropagation();
				$.ajax({url:"seradvoucherentrydaterangereport.jsp", async: false, success: function(result){
				$(".content-wrapper").html(result);
				}});
				});
				});
				
		
		function deleteserpartpaymentvouentry(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServicePartPaymentVoucherEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		function daterangesergetsexpensereportgen()
		{
		$(document).ready(function() {
				   // let parid=$('#parid').val();
				   // let
					// legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"seradvoucherentrydaterangereport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		$(document).ready(function(){
			  $("#servicepartpaymentreport").unbind("click").click(function(e){
						  e.preventDefault();
						    e.stopPropagation();
					$.ajax({url:"serpartpaymententrydaterangereport.jsp", async: false, success: function(result){
					$(".content-wrapper").html(result);
					}});
					});
					});
		
		
		function servicedaterangepartpaymentgenreport()
		{
		$(document).ready(function() {
				   // let parid=$('#parid').val();
				   // let
					// legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"serpartpaymententrydaterangereport.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function deleteservicepartpaymentvouentry(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServicePartPaymentVoucherEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		function deleteseradvvouentry(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteServiceVoucherEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		$(document).ready(function(){
			  $("#salestopurchase").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"salestopurchase.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function getsalepartyinvoiceandbalance(partyid)
		{
		// let status="active";
			/* $(document).ready(function() { */
				// $('#excessamt').find('option').remove();
			$('#partinvno').find('option').remove();
			 $('#partbalamt').val('No Records');
			$('#partpaidamt').val('No Records');
			$('#excessamt').val('No Records');
			$('#pendingamt').val('No Records');
			$('#billamt').val('');
			$('#finalamount').val('');
										
								$.ajax({
											method: "POST",
					                        url: "GetSalesPartyExcessandPendingAmt?partyid="+partyid,
					                        dataType: 'json',
					                        success : function(json) {
					 	                    var info1=json.data;
					 	                    
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                        
						                      $('#pendingamt').val(element.salparpendamt);
						                        // $('#partpaidamt').val(element.salparexcessamt);
					 	                   });  
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#pendingamt').val('ERROR');
						                        // $('#partpaidamt').val('ERROR');
					                        	               }
					                    });
								
								$.ajax({
									method: "POST",
			                        url: "GetSalesInvoiceNoDetails?partyid="+partyid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 sessionlistval += '<option value="'+element.parsalentid+'">'+element.parsalinvoiceno+'</option>';
			 	                   }); 
										 $('#partinvno').append(sessionlistval);
										 
				                        /*
										 * $('#excessamt').val(element.parexcessamt);
										 * $('#pendingamt').val(element.parpendamt);
										 */
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partinvno').val('ERROR');
				                       // $('#pendingamt').val('ERROR');
			                        	               }
			                    });
								
								
		}
		
		function getsalesinvdateamtdetails(purentid)
		{
			
			
			$('#partdatevalue').val('No Records');
			$('#billamount').val('No Records');
			$('#paidamount').val('No Records');
			$('#tdsamount').val('No Records');
					$('#purtosal').val('No Records');
			/*
			 * $('#purpartyname').remove(); $('.purpartyname').remove();
			 * $('#purpartyname').find('input').remove();
			 */
			
			
			
								$.ajax({
									method: "POST",
			                        url: "GetSaleBillAmountDetails?purentid="+purentid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var datevalueget="";
			 	                     let paidamount="";
			 	                     let billamount="";
			 	                   
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 datevalueget =element.purpardatevalue;
											 billamount=element.purparbillamount;
										 paidamount=element.purparfinalamount;
										 tdsamount=element.purpartdsamount;
											 purtosal= element.purpartosalesbillamount;
			 	                   }); 
										 $('#partdatevalue').val(datevalueget);
										 $('#billamount').val(billamount);
										 $('#paidamount').val(paidamount);
										 $('#tdsamount').val(tdsamount);
										 $('#purtosal').val(purtosal);
										 
				                       
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partdatevalue').val('ERROR');
				                        $('#billamount').val('ERROR');
				                        $('#paidamount').val('ERROR');
				                        $('#tdsamount').val('ERROR');
				    					$('#purtosal').val('ERROR');
			                        	               }
			                    });	
		}
		
		function addsalestopurchaseentry()
		{
			 let parid=$('#legalname').val();
			 let legalname=$("#legalname>option:selected").text();
			 let balanceamount=$('#pendingamt').val();
			 let purentid=$('#partinvno').val();
			 			
			 let oldbillamount=$('#billamount').val();
			 let oldbillpaidamount=$('#paidamount').val();
			 let oldtdsamount=$('#tdsamount').val();
			 let oldpurtosalamt=$('#purtosal').val();
			 
			 let invocieno=$('#invocieno').val();
			 let datevalue=$('#datevalue').val();
			 
			 let newbillamount=$('#partbillamount').val();
						
			 let description=$('#description').val();
			 let combinedescription="SalesAndPurchase"+"_"+legalname;
			
					 var fd = new FormData();  
			let dateInMillisecs = Date.now();
			let newname=legalname+dateInMillisecs;
		
			fd.append('file', $('#attachmentfile')[0].files[0] );
		
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#parid').addClass('green-border');
			alert("select Proper party name");
			return false;
			}
							
			else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
			{
			$('#invocieno').addClass('green-border');
			$('#parid').removeClass('green-border');
			
			alert("Enter proper bill no");
			return false;
			}
			
			else if (purentid==='null' || purentid===''|| purentid===null || purentid===0 || purentid===undefined)
			{
			$('#purentid').addClass('green-border');
			$('#parid').removeClass('green-border');
			$('#invocieno').removeClass('green-border');
			alert("Enter proper bill no");
			return false;
			}
			
			
			else if (oldbillamount==='null' || oldbillamount===''|| oldbillamount===null || oldbillamount===0 || oldbillamount===undefined)
			{
			$('#billamount').addClass('green-border');
			$('#purentid').addClass('green-border');
			$('#parid').removeClass('green-border');
			$('#invocieno').removeClass('green-border');
			alert("Enter proper bill no");
			return false;
			}
			
			else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
			{
			$('#datevalue').addClass('green-border');
			$('#invocieno').removeClass('green-border');
			$('#parid').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
					
			else if (newbillamount==='null' || newbillamount===''|| newbillamount===null || newbillamount===0 || newbillamount===undefined)
			{
			$('#partbillamount').addClass('green-border');
			$('#invocieno').removeClass('green-border');
			$('#parid').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
			
			else if ($('#attachmentfile').get(0).files.length === 0) {
				alert("Attach concern file");
				$('#partbillamount').removeClass('green-border');
				$('#attachmentfile').addClass('green-border');
				$('#datevalue').removeClass('green-border');
				$('#transactiondate').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				$('#parid').removeClass('green-border');
				return false;
			}
						
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#partbillamount').removeClass('green-border');
				$('#attachmentfile').removeClass('green-border');
				$('#datevalue').removeClass('green-border');
			$('#invocieno').removeClass('green-border');
			$('#parid').removeClass('green-border');
			$('#description').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			else
				{
				
				$('#datevalue').removeClass('green-border');
				$('#invocieno').removeClass('green-border');
				$('#parid').removeClass('green-border');
				$('#description').removeClass('green-border');	
				$('#attachmentfile').removeClass('green-border');
			$.ajax({
				url: 'AddSalestoPurchaseEntry?parid='+parid+"&legalname="+legalname+"&invocieno="+invocieno+
				"&datevalue="+datevalue+"&balanceamount="+balanceamount+"&purentid="+purentid+
				"&description="+description+"&combinedescription="+"&newbillamount="+newbillamount+
				"&oldbillpaidamount="+oldbillpaidamount+
				"&combinedescription="+combinedescription+"&oldbillamount="+oldbillamount+"&oldtdsamount="+oldtdsamount+
				"&oldpurtosalamt="+oldpurtosalamt,
			data: fd,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		function calculatebillamount(amount)
	    {
			
			$('#billamount').removeClass('green-border');
			$('#paidamount').removeClass('green-border');
			
		  let billamount=$('#billamount').val();
		  let pendingamount=$('#paidamount').val();
		  let getamount=parseFloat(amount);	  
		  let difference=parseFloat(billamount)-parseFloat(pendingamount);
		 
		  if (getamount > difference)
			{
				$('#billamount').addClass('green-border');
				$('#paidamount').addClass('green-border');
				alert("Check the difference and alter the amount");
				$('#partbillamount').val('');
				return false;
			}
				  
		  else {
			  $('#billamount').removeClass('green-border');
				$('#paidamount').removeClass('green-border');
		  }
	  }
		
		function deletesalestopurchaseentry(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	alert(value);
		    		$.ajax({
		    		url:"DeleteSalestoPurchaseEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		$(".purchasesalesfileviewinmodal").click(function(){
			 var filepath=$(this).attr('id'); 
		
			$.ajax({
				data:"filepathtoview="+filepath,
		url:"salestopurchase.jsp?filepathtoview="+filepath,
		
		type:"post",	
		async: false,
		success:function(data){
			
			 
		     
		       	$("#pdf-iframe").attr("src", "GetSalestoPurchasePartyPDFFileInfo?getfilepath="+filepath);
		            $("#pdfviewer-modal").modal("show");
		       
		}

		});
		});
		
		$(".purchasesalesimgviewinmodal").click(function(){
			 var filepath=$(this).attr('id'); 
			 var billno = $(this).closest("tr").find(".billno").text();
			/* alert(billno); */
			  var datevalue = $(this).closest("tr").find(".datevalue").text();
			  /* alert(datevalue); */
			$.ajax({
				data:"filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		url:"salestopurchase.jsp?filepathtoview="+filepath+"&billno="+billno+"&datevalue="+datevalue,
		
		type:"post",	
		async: false,
		success:function(data){
			
			
		     /* $("#view-pdf-btn").click(function() { */
		       	$("#img-iframe").attr("src", "GetSalestoPurchasePartyJPGFileInfo?getfilepath="+filepath);
		       	
		       	
		            $("#imgviewer-modal").modal("show");
		       /* }); */
		// $(".content-wrapper").html(data);
		}

		});
		});
		
		$(document).ready(function(){
			$("#salestopurchasepartypaidamount").unbind("click").click(function(e){
				e.preventDefault();
				e.stopPropagation();
				$.ajax({url:"purtosalespartypaidamtentry.jsp", async: false, success: function(result){
			$(".content-wrapper").html(result);
			}});
			});
			});
		
		function getpurtosaledetails(partyid)
		{
			$('#saltopurid').val('No Records');
			$('#partyname').val('No Records');
			$('#billno').val('No Records');
			$('#datevalue').val('No Records');
			$('#invocieno1').val('No Records');
			$('#billamount').val('No Records');
			$('#stockreceived').val('No Records');
										
								$.ajax({
											method: "POST",
					                        url: "GetPurFromSalePartyDetails?partyid="+partyid,
					                        dataType: 'json',
					                        success : function(json) {
					 	                    var info1=json.data;
					 	                    // var sessionlistval;
					 	                   // sessionlistval = '<option
											// value="">Select Any
											// value</option>';
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                        /*
												 * sessionlistval += '<option
												 * value="'+element.catscatid+'">'+element.catsubcate+'</option>';
												 * 
												 * $('#subcate').append(sessionlistval);
												 */
						                        $('#saltopurid').val(element.salparsaltppurid);
						                        $('#partyname').val(element.salparpartyname);
						            			$('#billno').val(element.salparpartyinvoiceno);
						            			$('#datevalue').val(element.salpardatevalue);
						            			$('#invocieno1').val(element.salparinvoiceno);
						            			$('#billamount').val(element.salparbillamount);
						            			$('#stockreceived').val(element.salparfinalamount);
					 	                   });  
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	$('#saltopurid').val('ERROR');
					                			$('#partyname').val('ERROR');
					                			$('#billno').val('ERROR');
					                			$('#datevalue').val('ERROR');
					                			$('#invocieno1').val('ERROR');
					                			$('#billamount').val('ERROR');
					                			$('#stockreceived').val('ERROR');
					                        	               }
					                    });
		}
		
		function addpurfromsalereceivedamtentry()
		{
			 let saltopurid=$('#saltopurid').val();
			 let billamount=$('#billamount').val();
			 let stockreceived=$('#stockreceived').val();
			let paidamountnow=$('#paidamountnow').val();
		
			if (saltopurid==='null' || saltopurid===''|| saltopurid===null || saltopurid===0 || saltopurid===undefined)
			{
			$('#legalname1').addClass('green-border');
			alert("select Proper Sale party name");
			return false;
			}
						
			else if (billamount==='null' || billamount===''|| billamount===null || billamount===0 || billamount===undefined)
			{
				$('#legalname1').addClass('green-border');
				alert("select Proper Sale party name");
			return false;
			}
			
			else if (paidamountnow==='null' || paidamountnow===''|| paidamountnow===null || paidamountnow===0 || paidamountnow===undefined)
			{
			$('#paidamountnow').addClass('green-border');
			$('#legalname1').removeClass('green-border');
			alert("Enter proper received amount");
			return false;
			}
			
			else
				{
				
				$('#paidamountnow').removeClass('green-border');
				$('#legalname1').removeClass('green-border');
			$.ajax({
			url: 'UpdatePurchasefromSalesParty?saltopurid='+saltopurid+"&billamount="+billamount+"&stockreceived="+stockreceived+
			"&paidamountnow="+paidamountnow,
			// data: url,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		function calculatebillamountfinal(amount)
	    {
			
			$('#billamount').removeClass('green-border');
			$('#stockreceived').removeClass('green-border');
			
		  let billamount=$('#billamount').val();
		  let pendingamount=$('#stockreceived').val();
		  let getamount=parseFloat(amount);	  
		  let difference=parseFloat(billamount)-parseFloat(pendingamount);
		 
		  if (getamount > difference)
			{
				$('#billamount').addClass('green-border');
				$('#stockreceived').addClass('green-border');
				alert("Check the difference and alter the amount");
				$('#paidamountnow').val('');
				return false;
			}
				  
		  else {
			  $('#billamount').removeClass('green-border');
				$('#stockreceived').removeClass('green-border');
		  }
	  }
		
		function deletesalestopurchasereceivedstock(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	alert(value);
		    		$.ajax({
		    		url:"DeleteSalestoPurchaseReceivedEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		$(document).ready(function(){
			  $("#daterangepurchasefromsales").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"daterangereportpurfromsales.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function reportofpurchasefromsalesparty()
		{
		$(document).ready(function() {
				   let parid=$('#parid').val();
				   let legalname=$("#parid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"daterangereportpurfromsales.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&parid="+parid+"&partyname="+legalname,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		$(document).ready(function(){
			  $("#bulkprint").unbind("click").click(function(e){
			  e.preventDefault();
			    e.stopPropagation();
		$.ajax({url:"bulkprintvoucher.jsp", async: false, success: function(result){
		$(".content-wrapper").html(result);
		}});
		});
		});
		
		function viewbulkreportdetails()
		{
		$(document).ready(function() {
				   let subcatid=$('#catgoryid').val();
				   let drfrom=$('#drfrom').val();
				   let subcategoryname=$("#catgoryid>option:selected").text();
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"bulkprintvoucher.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo+"&subcateid="+subcatid+"&subcategoryname="+subcategoryname+"&drfrom="+drfrom,
								        success: function(data){
								        $('.content-wrapper').html(data);
								   }
								 });
								return true;
				         });
		}
		
		
		function getsaleparbaldetafornoinvoice(partyid)
		{
		// let status="active";
			/* $(document).ready(function() { */
				// $('#excessamt').find('option').remove();
			$('#partinvno').find('option').remove();
			 $('#partbalamt').val('No Records');
			$('#partpaidamt').val('No Records');
			$('#excessamt').val('No Records');
			$('#gpendingamt').val('No Records');
			$('#billamt').val('');
			$('#finalamount').val('');
										
								$.ajax({
											method: "POST",
					                        url: "GetSalesPartyExcessandPendingAmt?partyid="+partyid,
					                        dataType: 'json',
					                        success : function(json) {
					 	                    var info1=json.data;
					 	                    
					 	                    $.each(info1, function(index, element) {
						                        var info = element.jsonString;
						                        $.each(info1, function(index, element) {
						                        	 });  	                  
						                        
						                      $('#gpendingamt').val(element.salparpendamt);
						                        // $('#partpaidamt').val(element.salparexcessamt);
					 	                   });  
					                        },	                                          
					                        async: false,
					                        global: false,
					                        error: function () {
					                        	 $('#gpendingamt').val('ERROR');
						                        // $('#partpaidamt').val('ERROR');
					                        	               }
					                    });
								
								$.ajax({
									method: "POST",
			                        url: "GetSalesInvoiceNoDetails?partyid="+partyid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 sessionlistval += '<option value="'+element.parsalentid+'">'+element.parsalinvoiceno+'</option>';
			 	                   }); 
										 $('#partinvno').append(sessionlistval);
										 
				                        /*
										 * $('#excessamt').val(element.parexcessamt);
										 * $('#pendingamt').val(element.parpendamt);
										 */
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partinvno').val('ERROR');
				                       // $('#pendingamt').val('ERROR');
			                        	               }
			                    });
								
								
		}
		
		function addsalestopurchaseentrynoinvoice()
		{
			 let parid=$('#getlegalname').val();
			 let legalname=$("#getlegalname>option:selected").text();
			 let balanceamount=$('#gpendingamt').val();
			/*
			 * let purentid=$('#partinvno').val();
			 * 
			 * let oldbillamount=$('#billamount').val(); let
			 * oldbillpaidamount=$('#paidamount').val();
			 */
			 let invocieno=$('#invocieno1').val();
			 let datevalue=$('#datevalue1').val();
			 
			 let newbillamount=$('#billamount1').val();
						
			 let description=$('#description').val();
			 let combinedescription="SalesAndPurchase"+"_"+legalname;
			
					 var fd = new FormData();  
			let dateInMillisecs = Date.now();
			let newname=legalname+dateInMillisecs;
		
			fd.append('file', $('#attachmentfile1')[0].files[0] );
		
			if (parid==='null' || parid===''|| parid===null || parid===0 || parid===undefined)
			{
			$('#getlegalname').addClass('green-border');
			alert("select Proper party name");
			return false;
			}
							
			else if (invocieno==='null' || invocieno===''|| invocieno===null || invocieno===0 || invocieno===undefined)
			{
			$('#invocieno1').addClass('green-border');
			$('#getlegalname').removeClass('green-border');
			
			alert("Enter proper bill no");
			return false;
			}
			
			/*
			 * else if (purentid==='null' || purentid===''|| purentid===null ||
			 * purentid===0 || purentid===undefined) {
			 * $('#purentid').addClass('green-border');
			 * $('#parid').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border'); alert("Enter proper
			 * bill no"); return false; }
			 * 
			 * 
			 * else if (oldbillamount==='null' || oldbillamount===''||
			 * oldbillamount===null || oldbillamount===0 ||
			 * oldbillamount===undefined) {
			 * $('#billamount').addClass('green-border');
			 * $('#purentid').addClass('green-border');
			 * $('#parid').removeClass('green-border');
			 * $('#invocieno').removeClass('green-border'); alert("Enter proper
			 * bill no"); return false; }
			 */
			
			else if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
			{
			$('#datevalue1').addClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#getlegalname').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
					
			else if (newbillamount==='null' || newbillamount===''|| newbillamount===null || newbillamount===0 || newbillamount===undefined)
			{
			$('#billamount1').addClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#getlegalname').removeClass('green-border');
			alert("select Proper date");
			return false;
			}
			
			else if ($('#attachmentfile1').get(0).files.length === 0) {
				alert("Attach concern file");
				$('#billamount1').removeClass('green-border');
				$('#attachmentfile1').addClass('green-border');
				$('#datevalue1').removeClass('green-border');
				// $('#transactiondate').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#getlegalname').removeClass('green-border');
				return false;
			}
						
			else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
			{
				$('#billamount1').removeClass('green-border');
				$('#attachmentfile1').removeClass('green-border');
				$('#datevalue1').removeClass('green-border');
			$('#invocieno1').removeClass('green-border');
			$('#getlegalname').removeClass('green-border');
			$('#description1').addClass('green-border');	
			alert("select Proper Description");
			return false;
			}
			else
				{
				
				$('#datevalue1').removeClass('green-border');
				$('#invocieno1').removeClass('green-border');
				$('#getlegalname').removeClass('green-border');
				$('#description1').removeClass('green-border');	
				$('#attachmentfile').removeClass('green-border');
			$.ajax({
				url: 'AddSalestoPurchaseEntryNoInvoice?parid='+parid+"&legalname="+legalname+"&invocieno="+invocieno+
				"&datevalue="+datevalue+"&balanceamount="+balanceamount+
				"&description="+description+"&combinedescription="+"&newbillamount="+newbillamount+
				"&combinedescription="+combinedescription,
			data: fd,
			type: 'POST',
			processData: false,
			contentType: false,
			success: function(data){
				$(".content-wrapper").html(data);
			  }
			});
			
		}
		}
		
		function getsalesentrynullvalue()
		{
		$(document).ready(function() {
				  
			       let dategetone=$('#atdateone').val();
			       let dategettwo=$('#atdatetwo').val();
							$.ajax({
								        type:"POST",
								        url:"salesbillnullparty.jsp",
								        async: false,
								        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
								        success: function(data){
								        $('#salenullvalue').html(data);
								   }
								 });
								return true;
				         });
		}
		
		function getnullpartsaleinvoice(partyid)
		{
		
			$('#partinvno12').find('option').remove();
		
										
								
								
								$.ajax({
									method: "POST",
			                        url: "GetSalesInvoiceNoDetails?partyid="+partyid,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                     var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        
										 sessionlistval += '<option value="'+element.parsalentid+'">'+element.parsalinvoiceno+'</option>';
			 	                   }); 
										 $('#partinvno12').append(sessionlistval);
										 console.log(sessionlistval);
				                        /*
										 * $('#excessamt').val(element.parexcessamt);
										 * $('#pendingamt').val(element.parpendamt);
										 */
			 	                    
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#partinvno12').val('ERROR');
				                       // $('#pendingamt').val('ERROR');
			                        	               }
			                    });
								
								
		}
		
		function purfrsalinvoibilladdtoemptypur()
		{
		   var empid = [];
			    $.each($("input[name='checkbox']:checked"), function(){
			    	empid.push($(this).val());
			    });
			  // alert(empid);
			    let purentid=$('#partinvno12').val();
			    
		  let length=empid.length;
		  
		  if(empid === 'null' || empid === '' || empid === null || empid===0)
				{
				alert("Check these values Select these fields");
				$('#studenttable').addClass('green-border');
				 
				$("#selcardbody").fadeIn("slow");
				return false;
				}
		  else if(length === 'null' || length === '' || length===null || length == 0)
		  {
		  	$('#selcardbody').removeClass('green-border');
		  alert("select proper Service bill");
			$('#studenttable').addClass('green-border');
		  return false;
		  }
		  
		  else if(purentid==='null' || purentid===''||purentid===null)
		  {
		  alert("Select proper sales Party");
		  $('#studenttable').removeClass('green-border');
		  $('#wopartypurentid').addClass('green-border');
		  $('#legalname').addClass('green-border');
			$("#wopartypurentid").fadeIn("slow");
		  }

		  else{
		  	$('#studenttable').removeClass('green-border');
		  	$('#wopartypurentid').removeClass('green-border');
		  	
		  	$('#legalname').removeClass('green-border');
		  /*
			 * var
			 * dataString="excessamount="+excessamount+"&pendingamount="+pendingamount+"&uparid="+uparid;
			 */
			   var dataString="saltopurid="+empid+"&purentid="+purentid;
			  $.ajax({
		     type:"POST",
		      url:"UpdateInvoiceBilltoPurchasefrSales",
		      async: false,
		      data: dataString,
		      success: function(data){
		      $('.content-wrapper').html(data);
		 }
		});
		  }
		}
		
		
		function deletenullpurentsaltopurentid(id) {

		    if (confirm("Are you sure?, Do you want to delete this entry?")) {
		    	var value=id;
		    	
		    		$.ajax({
		    		url:"DeleteSalestoPurchaseNullBillEntryDetails",
		    		type:"post",
		    		data:"values="+value,
		    		async: false,
		    		success:function(data){
		    		$(".content-wrapper").html(data);
		    		}
		    		
		    		});
		    }
		    return false;
		}
		
		