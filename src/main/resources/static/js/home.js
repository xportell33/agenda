$(document).ready(function(){   
    $("#sidebar-menu").find("li.active-sm ul").show();
    $("#sidebar-menu").find("li.active-sm").addClass("active").removeClass("active-sm");
    $("body").toggleClass("nav-md nav-sm");
    
    setInterval(function() {
		  $('.dia').text(moment().format('DD MMMM'));
		  $('.hora').text(moment().format('hh:mm:ss'));
    }, 1000);
});

