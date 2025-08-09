(jQuery,
"smartresize");
var CURRENT_URL=window.location.href.split("#")[0].split("?")[0],
$BODY=$("body"),
$MENU_TOGGLE=$("#menu_toggle"),
$SIDEBAR_MENU=$("#sidebar-menu"),
$SIDEBAR_FOOTER=$(".sidebar-footer"),
$LEFT_COL=$(".left_col"),
$RIGHT_COL=$(".right_col"),
$NAV_MENU=$(".nav_menu"),
$FOOTER=$("footer"),
randNum=function() {
    return Math.floor(21*Math.random())+20
}

$(document).ready(function() {
    init_sidebar();
});

function init_sidebar() {
    var a=function() {
        $RIGHT_COL.css("min-height", $(window).height());
        var a=$BODY.outerHeight(),
        b=$BODY.hasClass("footer_fixed")?-10: $FOOTER.height(), c=$LEFT_COL.eq(1).height()+$SIDEBAR_FOOTER.height(), d=a<c?c: a;
        d-=$NAV_MENU.height()+b,
        $RIGHT_COL.css("min-height", d)
    }
    ;
    $SIDEBAR_MENU.find("a").on("click", function(b) {
        var c=$(this).parent();
        c.is(".active")?(c.removeClass("active active-sm"), $("ul:first", c).slideUp(function() {
            a()
        }
        )):(c.parent().is(".child_menu")?$BODY.is(".nav-sm")&&($SIDEBAR_MENU.find("li").removeClass("active active-sm"), $SIDEBAR_MENU.find("li ul").slideUp()):($SIDEBAR_MENU.find("li").removeClass("active active-sm"), $SIDEBAR_MENU.find("li ul").slideUp()), c.addClass("active"), $("ul:first", c).slideDown(function() {
            a()
        }
        ))
    }
    ),
    $MENU_TOGGLE.on("click", function() {
        $BODY.hasClass("nav-md")?($SIDEBAR_MENU.find("li.active ul").hide(), $SIDEBAR_MENU.find("li.active").addClass("active-sm").removeClass("active")): ($SIDEBAR_MENU.find("li.active-sm ul").show(), $SIDEBAR_MENU.find("li.active-sm").addClass("active").removeClass("active-sm")), $BODY.toggleClass("nav-md nav-sm"), a()
    }
    ),
    $SIDEBAR_MENU.find('a[href="'+CURRENT_URL+'"]').parent("li").addClass("current-page"),
    $SIDEBAR_MENU.find("a").filter(function() {
        return this.href==CURRENT_URL
    }
    ).parent("li").addClass("current-page").parents("ul").slideDown(function() {
        a()
    }
    ).parent().addClass("active"),
    a(),
    $.fn.mCustomScrollbar&&$(".menu_fixed").mCustomScrollbar( {
        autoHideScrollbar:!0, theme:"minimal", mouseWheel: {
            preventDefault: !0
        }
    }
    )

    $(".opc-menu").on("click", function() {
		var url = $(this).data("url");
		var jsFile = $(this).data("js");
		
		f_bloquejar_pantalla();

		 var dataForm = $('#iniciForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + url,
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaMain
		 });	
    });
    
    $(".opc-operacio").on("click", function() {
		$('#idCompteActual').val($(this).data("idcompte"));

		
		 var dataForm = $('#iniciForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "operacions",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaMain
		 });	
    });
}

function f_refrescaMain(data, status) {
	if (status == 'success') {
    	var nou = $(data).find('.content-frame').html();
    	var actual = $("#content-frame");
    	actual.html(nou);   
		
    	f_desbloquejar_pantalla();
	}
}

function f_bloquejar_pantalla() {
    $.blockUI({ css: { 
        border: 'none', 
        padding: '15px', 
        backgroundColor: '#000', 
        '-webkit-border-radius': '10px', 
        '-moz-border-radius': '10px', 
        opacity: .5, 
        color: '#fff' 
    } }); 
}

function f_desbloquejar_pantalla() {
    $.unblockUI();
}