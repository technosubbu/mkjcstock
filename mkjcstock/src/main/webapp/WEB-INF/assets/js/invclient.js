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
		$('#eventval').addClass('green-borderes');
		return false;
		}
	   else if(estartdate === 'null' || estartdate === '' || estartdate === null)
		   {
		   $('#eventval').removeClass('green-borderes');
		   alert("Check these values");
		   $('#estartdate').addClass('green-borderes');
			
			return false;
		   }
	   else if(eenddate === 'null' || eenddate === '' || eenddate === null)
		   {
		   $('#eventval').removeClass('green-borderes');
		   $('#estartdate').removeClass('green-borderes');
		   
		   
		   alert("Check these values");
			$('#eenddate').addClass('green-borderes');
			
			return false;
		   }
	   else if(description === 'null' || description === '' || description === null)
	   {
		   $('#eventval').removeClass('green-borderes');
		   $('#estartdate').removeClass('green-borderes');
		   $('#eenddate').removeClass('green-borderes');
		  
	    alert("Check these values");
		$('#description').addClass('green-borderes');
		$("#description").fadeIn("slow");
		return false;
	   }
	   else if(selectstatus === 'null' || selectstatus === '' || selectstatus === null)
		   {
		   $('#eventval').removeClass('green-borderes');
		   $('#estartdate').removeClass('green-borderes');
		   $('#eenddate').removeClass('green-borderes');
		   $('#description').removeClass('green-borderes');
		   
		    alert("Check these values");
			$('#selectstatus').addClass('green-borderes');
			$("#selectstatus").fadeIn("slow");
			return false;
		   }

	   else
		   {
		  
		   $('#eventval').removeClass('green-borderes');
		   $('#estartdate').removeClass('green-borderes');
		   $('#eenddate').removeClass('green-borderes');
		   $('#description').removeClass('green-borderes');
		   $('#selectstatus').removeClass('green-borderes');
		   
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
		$('#utitle').addClass('green-borderes');
		return false;
		}
	   else if(estartdate === 'null' || estartdate === '' || estartdate === null)
		   {
		   $('#utitle').removeClass('green-borderes');
		   alert("Check these values");
		   $('#ustartdate').addClass('green-borderes');
			
			return false;
		   }
	   else if(eenddate === 'null' || eenddate === '' || eenddate === null)
		   {
		   $('#utitle').removeClass('green-borderes');
		   $('#ustartdate').removeClass('green-borderes');
		   
		   
		   alert("Check these values");
			$('#uenddate').addClass('green-borderes');
			
			return false;
		   }
	   else if(description === 'null' || description === '' || description === null)
	   {
		   $('#utitle').removeClass('green-borderes');
		   $('#ustartdate').removeClass('green-borderes');
		   $('#uenddate').removeClass('green-borderes');
		  
	    alert("Check these values");
		$('#udescription').addClass('green-borderes');
		$("#udescription").fadeIn("slow");
		return false;
	   }
	   else if(selectstatus === 'null' || selectstatus === '' || selectstatus === null)
		   {
		   $('#utitle').removeClass('green-borderes');
		   $('#ustartdate').removeClass('green-borderes');
		   $('#uenddate').removeClass('green-borderes');
		   $('#udescription').removeClass('green-borderes');
		   
		    alert("Check these values");
			$('#uselectstatus').addClass('green-borderes');
			$("#uselectstatus").fadeIn("slow");
			return false;
		   }

	   else
		   {
		  
		   $('#utitle').removeClass('green-borderes');
		   $('#ustartdate').removeClass('green-borderes');
		   $('#uenddate').removeClass('green-borderes');
		   $('#udescription').removeClass('green-borderes');
		   $('#uselectstatus').removeClass('green-borderes');
		   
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
	  $("#invcategory").unbind("click").click(function(e){
	  e.preventDefault();
	  e.stopPropagation();
$.ajax({url: "invcategory.jsp", async: false, success: function(result){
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
		var sta="active";
	   
	var dataString="category="+cate+"&catstatus="+sta;
	
	$.ajax({
       type:"POST",
        url:"AddInvCategory",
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
	url:"invcategory.jsp",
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
	
	    if(sta1==""){
			 alert("Select any one status");
			 $("#uselectstatus").focus();
			return false;
		}
	   dataString1="gdepid="+depid1+"&abbrevation="+abbre1+"&depstatus="+sta1;
	  $.ajax({
       type:"POST",
        url:"UpdateInvCategoryDetails",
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
    		url:"DeleteInvCategory",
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



//sub category page
$(document).ready(function(){
	  $("#invsubcategory").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"invsubcategory.jsp", async: false, success: function(result){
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
		$('#catgoryid').addClass('green-borderes');
		return false;
		}
  
  else if(subcate === 'null' || subcate === '' || subcate === null)
	{
	alert("Enter Sub Category Details");
	$('#subcate').addClass('green-borderes');
	$('#catgoryid').removeClass('green-borderes');
	return false;
	}
  else if(description === 'null' || description === '' || description===null || description == 0)
  {
  	$('#subcate').removeClass('green-borderes');
  	$('#catgoryid').removeClass('green-borderes');
  alert("Enter description");
	$('#description').addClass('green-borderes');
  return false;
  }
  
  else if(selectstatus==='null' || selectstatus===''||selectstatus===null)
  {
  alert("Select proper status");

  $('#selectstatus').addClass('green-borderes');
  $('#subcate').removeClass('green-borderes');
	$('#catgoryid').removeClass('green-borderes');
	$('#description').removeClass('green-borderes');
}

  else{
	  $('#selectstatus').removeClass('green-borderes');
	  $('#subcate').removeClass('green-borderes');
		$('#catgoryid').removeClass('green-borderes');
		$('#description').removeClass('green-borderes');
 
	   var dataString="catgoryid="+catgoryid+"&subcate="+subcate+"&description="+description+"&selectstatus="+selectstatus;
	  $.ajax({
     type:"POST",
      url:"AddItemList",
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
	url:"invsubcategory.jsp?scatid="+scatid,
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
				
		$('#usubcate').addClass('green-borderes');
		  alert("Enter new Sub category details");
	}
		else if(scatid === 'null' || scatid === '' || scatid === null)
		{
		$('#usubcate').removeClass('green-borderes');
		  alert("Refresh the page");
		}
			
		
		else{
			$('#usubcate').removeClass('green-borderes');
			
			  dataString1="scatid="+scatid+"&newsubcate="+newsubcate;
			  $.ajax({
		       type:"POST",
		        url:"UpdateItemListDetails",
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
    		url:"DeleteItemList",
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
	  $("#invcommonentry").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"invcommonentry.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function getsubcategory(catid)
{
let status="active";
	
		$('#subcate').find('option').remove();
			$.ajax({
									method: "POST",
			                        url: "CateBasedItemList?getcatid="+catid+"&statusvalue="+status,
			                        dataType: 'json',
			                        success : function(json) {
			 	                    var info1=json.data;
			 	                    var sessionlistval;
			 	                    sessionlistval = '<option value="">Select Any value</option>';
			 	                    $.each(info1, function(index, element) {
				                        var info = element.jsonString;
				                        $.each(info1, function(index, element) {
				                        	 });  	                  
				                        sessionlistval += '<option value="'+element.invitemid+'">'+element.invitemname+'</option>';
			 	                  });
			 	                  $('#subcate').append(sessionlistval);
			                        },	                                          
			                        async: false,
			                        global: false,
			                        error: function () {
			                        	$('#subcate').append('<option value="">No Values</option>');
			                        	               }
			                    });
}

function getpurpose(value)
{
	$('#purpose').find('option').remove();
	var sessionlistval;
     sessionlistval = '<option value="">Select Any value</option>';
     
	 if($('#type').val()=='check-out')
	 {
		 sessionlistval += '<option value="production">Production</option>'+
			 '<option value="sales">Sales</option>';
		 
	 }
	 else
		 {
		 sessionlistval += '<option value="purchase">Purchase</option>'+
		 '<option value="returnstock">Return</option>'+'<option value="bathi-production">Bathi-Production</option>';
		 }
	 
	 $('#purpose').append(sessionlistval);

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
 
 function getitembalance(catid)
 {
	 $('#oldstock').val('');
	 let status="active";
	 $.ajax({
			method: "POST",
         url: "ItemBalance?getcatid="+catid+"&statusvalue="+status,
         dataType: 'json',
         success : function(json) {
          var info1=json.data;
         var getvalue;
            $.each(info1, function(index, element) {
             var info = element.jsonString;
             $.each(info1, function(index, element) {
             	 });  	                  
             getvalue=element.invbalance;
             });
            $('#oldstock').val(getvalue);
         },	                                          
         async: false,
         global: false,
         error: function () {
         	$('#oldstock').append('Error');
         	               }
     });
 }
 
 function addopeningbalance()
 {
	/* $(document).ready(function() { */
		   let itemlist=$('#itemlist').val();
		 let itemlistname=$("#itemlist>option:selected").text();
		 let obamount=$('#obamount').val();
		 
	      if(itemlist === 'null' || itemlist === '' || itemlist === null || itemlist===0)
	 	{
	 	alert("Select Proper Item in the list");
	 	$('#itemlist').addClass('green-borderes');
	 		return false;
	 	}
	      else if(obamount === 'null' || obamount === '' || obamount === null || obamount===0)
		 	{
		 	alert("Enter Proper total stock value");
		 	$('#obamount').addClass('green-borderes');
		 	$('#itemlist').removeClass('green-borderes');
		 		return false;
		 	}
	     
	      else{
	    	  $('#itemlist').removeClass('green-borderes');
	    	$('#obamount').removeClass('green-borderes');
					$.ajax({
						        type:"POST",
						        url:"UpdateItemStockValue",
						        async: false,
						        data: "itemlist="+itemlist+"&itemlistname="+itemlistname+"&amount="+obamount,
						        success: function(data){
						        $('.content-wrapper').html(data);
						   }
						 });
	      }
						return true;
		         /* }); */
 }
 
function addcommonentry()
 {
	 let datevalue=$('#udatevalue').val();
	 let entrytype=$("#type").val();
	 let category=$('#catgoryid').val();
	 let itemlist=$("#subcate").val();
	 let oldstockvalue=$('#oldstock').val();
	 let purpose=$("#purpose").val();
	 let currentstockvalue=$('#kgvalue').val();
	 let description=$("#description").val();
	 
	if (datevalue==='null' || datevalue===''|| datevalue===null || datevalue===0 || datevalue===undefined)
	{
	$('#datevalue').addClass('green-borderes');
	alert("select date value");
	return false;
	}
	
	else if (entrytype==='null' || entrytype===''|| entrytype===null || entrytype===0 || entrytype===undefined)
	{
	$('#entrytype').addClass('green-borderes');
	$('#datevalue').removeClass('green-borderes');
	alert("select entry type");
	return false;
	}
	
	
	else if (category==='null' || category===''|| category===null || category===0 || category===undefined)
	{
	$('#category').addClass('green-borderes');
	$('#entrytype').removeClass('green-borderes');
	$('#datevalue').removeClass('green-borderes');
	alert("select category type");
	return false;
	}
	
	else if (itemlist==='null' || itemlist===''|| itemlist===null || itemlist===0 || itemlist===undefined)
	{
	$('#subcate').addClass('green-borderes');
	$('#category').removeClass('green-borderes');
	$('#datevalue').removeClass('green-borderes');
	$('#entrytype').removeClass('green-borderes');
	alert("select proper item list");
	
	return false;
	}
		
	else if (oldstockvalue==='null' || oldstockvalue===''|| oldstockvalue===null || oldstockvalue===0 || oldstockvalue===undefined)
	{
	$('#oldstock').addClass('green-borderes');
	$('#subcate').removeClass('green-borderes');
	$('#category').removeClass('green-borderes');
	$('#datevalue').removeClass('green-borderes');
	$('#entrytype').removeClass('green-borderes');
	alert("Refresh the page and try again");
	return false;
	}
	
	else if (purpose==='null' || purpose===''|| purpose===null || purpose===0 || purpose===undefined)
	{
	$('#purpose').addClass('green-borderes');
	$('#oldstock').removeClass('green-borderes');
	$('#subcate').removeClass('green-borderes');
	$('#category').removeClass('green-borderes');
	$('#datevalue').removeClass('green-borderes');
	$('#entrytype').removeClass('green-borderes');
	alert("select Proper purpose");
	return false;
	}
		
	else if (currentstockvalue==='null' || currentstockvalue===''|| currentstockvalue===null || currentstockvalue===0 || currentstockvalue===undefined)
	{
		$('#kgvalue').addClass('green-borderes');
		$('#purpose').removeClass('green-borderes');
		$('#oldstock').removeClass('green-borderes');
		$('#subcate').removeClass('green-borderes');
		$('#category').removeClass('green-borderes');
		$('#datevalue').removeClass('green-borderes');
		$('#entrytype').removeClass('green-borderes');
	alert("select current stock value");
	return false;
	}
	

	else if (description==='null' || description===''|| description===null || description===0 || description===undefined)
	{
	$('#description').addClass('green-borderes');
	$('#kgvalue').removeClass('green-borderes');
	$('#purpose').removeClass('green-borderes');
	$('#oldstock').removeClass('green-borderes');
	$('#subcate').removeClass('green-borderes');
	$('#category').removeClass('green-borderes');
	$('#datevalue').removeClass('green-borderes');
	$('#entrytype').removeClass('green-borderes');
	alert("Enter proper description");
	return false;
	}
	
	else
		{
		$('#description').removeClass('green-borderes');
		$('#kgvalue').removeClass('green-borderes');
		$('#purpose').removeClass('green-borderes');
		$('#oldstock').removeClass('green-borderes');
		$('#subcate').removeClass('green-borderes');
		$('#category').removeClass('green-borderes');
		$('#datevalue').removeClass('green-borderes');
		$('#entrytype').removeClass('green-borderes');
		
	$.ajax({
	url: 'AddInvCommonEntry?datevalue='+datevalue+"&entrytype="+entrytype+"&category="+category+"&itemlist="+itemlist+
	"&oldstockvalue="+oldstockvalue+"&purpose="+purpose+"&currentstockvalue="+currentstockvalue+"&description="+description,
	//data: fd,
	type: 'POST',
	processData: false,
	contentType: false,
	success: function(data){
		$(".content-wrapper").html(data);
	  }
	});
	
}
	 
 }

function checkthevalue(getvalue)
{
let currentstockvalue=parseFloat(getvalue);
let oldvalue=$('#oldstock').val();
let oldstockvalue=parseFloat(oldvalue);
let purpose=$('#type').val();
if(purpose =="check-out")
	{
	if(currentstockvalue<=oldstockvalue)
		{
		$('#oldstock').removeClass('green-borderes');
		}
	else
		{
		$('#oldstock').addClass('green-borderes');
		alert("Limit Exceed");
		$('#kgvalue').val('');
		}
	}
else 
	{
	$('#oldstock').removeClass('green-borderes');
	}
}

function deleteentry(id)
{
    if (confirm("Are you sure?, Do you want to delete this entry?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeleteCommonEntryDetails",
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
	  $("#daterangeentry").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"invcommonentrydatereport.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function datewisecommonreport()
{
$(document).ready(function() {
		  
	       let dategetone=$('#atdateone').val();
	       let dategettwo=$('#atdatetwo').val();
					$.ajax({
						        type:"POST",
						        url:"invcommonentrydatereport.jsp",
						        async: false,
						        data: "dategetone="+dategetone+"&dategettwo="+dategettwo,
						        success: function(data){
						        $('.content-wrapper').html(data);
						   }
						 });
						return true;
		         });
}

function deletedaterangecommonentry(id)
{
    if (confirm("Are you sure?, Do you want to delete this entry?")) {
    	var value=id;
    	
    		$.ajax({
    		url:"DeleteDateRangeEntryDetails",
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
	  $("#entryoverallreport").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"invoverallreport.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function passthedatevalue()
{
	let fromdate=$('#fromdate').val();
	let todate=$('#todate').val();
	let actyid=$('#itemlist').val();	
	let bankaccountname=$("#itemlist>option:selected").text();
	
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
  			
  			dataString="fromdate="+fromdate+"&todate="+todate+"&itemid="+actyid+"&itemname="+bankaccountname;
  					$.ajax({
  						        type:"POST",
  						        url:"invoverallreport.jsp",
  						        async: false,
  						        data: dataString,
  						        success: function(data){
  						        $('.content-wrapper').html(data);
  						   }
  						 });
  					}     
}

$(document).ready(function(){
	  $("#purposewise").unbind("click").click(function(e){
	  e.preventDefault();
	    e.stopPropagation();
$.ajax({url:"invpurposereport.jsp", async: false, success: function(result){
$(".content-wrapper").html(result);
}});
});
});

function purposepassthedatevalue()
{
	let fromdate=$('#fromdate').val();
	let todate=$('#todate').val();
	let purpose=$('#purpose').val();	
		if(purpose === 'null' || purpose === '' || purpose === null)
			{
			$('#purpose').addClass('green-border');
	  		  alert("Select what type of purpose do you need");
	  		}
		else if(fromdate === 'null' || fromdate === '' || fromdate === null)
  		{
  		$('#fromdate').addClass('green-border');
  		$('#purpose').removeClass('green-border');
  		  alert("Select from-date");
  				}
  		else if(todate === 'null' || todate === '' || todate === null)
  			{
  			$('#fromdate').removeClass('green-border');
  			$('#purpose').removeClass('green-border');
  			$('#todate').addClass('green-border');
	  		 alert("Select to-date");
  			}
  		else
  			{
  			$('#fromdate').removeClass('green-border');
  			$('#todate').removeClass('green-border');
  			$('#purpose').removeClass('green-border');
  			dataString="fromdate="+fromdate+"&todate="+todate+"&purpose="+purpose;
  					$.ajax({
  						        type:"POST",
  						        url:"invpurposereport.jsp",
  						        async: false,
  						        data: dataString,
  						        success: function(data){
  						        $('.content-wrapper').html(data);
  						   }
  						 });
  					}     
}