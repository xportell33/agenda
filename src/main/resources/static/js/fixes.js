$(document).ready(function(){   
	if (typeof window.scriptTractarOperacions == 'undefined') {
		$.getScript('js/tractarOperacions.js', function() {
			f_eventsTaulaOperacions();
		});
	}
	
	f_eventsTria();
	
	var alcada = $(".divPreEspera").height() / 350;
	$('#divEspera').css('transform', 'scale(' + alcada + ')');
});

function f_eventsTria () {
	$('.card-header-tipusOp').click(function() {
		if ($(this).find('i').hasClass('fa-angle-up')) {
			$(this).find('i').removeClass('fa-angle-up');
			$(this).find('i').addClass('fa-angle-down');
		} else {
			$(this).find('i').removeClass('fa-angle-down');
			$(this).find('i').addClass('fa-angle-up');
		}
	});

	$('.item-main').unbind('click.tria').bind('click.tria', function() {
		if($('#accio').val() == 'modificar') {
			alert('Desar o Cancel·lar');
		} else {
			$('#codiFixSelected').val($(this).data("codi"));
			
			$(this).find('.js-replaceBotons').addClass('d-none').removeClass('d-flex');
			$(this).find('.btnsOperacio').removeClass('d-none');
			$(this).find('.js-btnCobrarOperacio').removeClass('d-none');			
			$('.item-main').removeClass('fila-actual');
			$(this).addClass('fila-actual');
	
			var dataForm = $('#fixesForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			 $.ajax({
				 url: contextBaseUrl + "/editar",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: refrescaFitxaFix
			 });
		}
	});
}

function f_eventsFitxa () {	
	
	$('.js-camp').unbind('input.fitxa').bind('input.fitxa', function() {
		f_tracta_modificat();
	});
	
	
	$('#iconActiu').click(function() {
		if ($('#actiu').val() == "S") {
			$('#actiu').val("N");
			$(this).find('i').addClass('fa-times');
			$(this).find('i').removeClass('fa-check');
		} else {
			$('#actiu').val("S");
			$(this).find('i').addClass('fa-check');
			$(this).find('i').removeClass('fa-times');
		}
		f_tracta_modificat ();
	});
	
	$('#periode').change(function() {
		$(this).removeClass($(this).data('classe'));
		$(this).addClass('periode'+$(this).val());
		$(this).data('classe','periode'+$(this).val());
	});
	$('#tipus').change(function() {
		$(this).css("background-color",$(this).find(':selected').data('color'));
		$(this).css("color",$(this).find(':selected').data('lletra'));
	});
	  
	f_eventsFixDesti();
	f_eventsFixLloc();
	
	  $('#datetimepicker1').datetimepicker({
//		  format: "ddd DD/MM/YY HH:mm",
		  format: "DD/MM/YYYY HH:mm",
		  locale: 'ca',
		  sideBySide: true,
		  icons: {
              time: "far fa-clock"
          }
	  });

	  $('#preuTxt').change(function() {
		  var preuTxt = $('#preuTxt').val();
		  var number = Number(preuTxt.replace(/[^0-9\.-]+/g,""));
		  var preu = parseFloat(preuTxt.replace(/,/g, '.'));
		  
		  $('#preu').val(preu);
	  });
	  
	$('#btnDesarFix').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/desar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: retornDesar
		 });	
	});
	$('#btnCancelFix').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fixesForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/editar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxaFix
		 });	
	});
	
	$('#btnGenerarFix').unbind('click.fitxa').bind('click.fitxa', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/generarFix",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxaFix
		 });	
	});
	
	$('#btnAfegir').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#mestreForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegir",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxaFix
		 });	
	});
	
	$('.js-filaOperacio').mouseover(function() {
		$(this).find('.js-replaceBotons').addClass('d-none').removeClass('d-flex');
		$(this).find('.btnsOperacio').removeClass('d-none');
		$(this).find('.js-btnCobrarOperacio').removeClass('d-none');
		$(this).addClass('fila-actual');
	});
	
	$('.js-filaOperacio').mouseout(function() {
		$(this).find('.js-btnCobrarOperacio').addClass('d-none');
		$(this).find('.btnsOperacio').addClass('d-none');
		$(this).find('.js-replaceBotons').addClass('d-flex').removeClass('d-none');
		$(this).removeClass('fila-actual');
	});
}

function f_tracta_modificat () {
	if ($('#accio').val() != "modificar") {
		$('#btnGenerarFix').addClass('d-none');
		$('#btnDesarFix').removeClass('d-none');		
		$('#btnCancelFix').removeClass('d-none');		
		
		$('#accio').val("modificar");
	}	
}

function f_eventsFixDesti() {
	$('.js-camp').unbind('input.fitxa').bind('input.fitxa', function() {
		f_tracta_modificat();
	});
	
	$('#fixTipusDestiSel').change(function() {
		
		 var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarDestins",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaFixDestins
		 });	
		
	});
}

function f_eventsFixLloc() {
	$('.js-camp').unbind('input.fitxa').bind('input.fitxa', function() {
		f_tracta_modificat();
	});
	
	$('#fixTipusLloc').change(function() {
		 var dataForm = $('#fitxaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarLlocs",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaFixLlocs
		 });	
		
	});

	$('#fixCiutatLloc').change(function() {
		 var dataForm = $('#fitxaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarLlocs",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaFixLlocs
		 });	
		
	});

	$('#fixCodiLloc').change(function() {
		 var dataForm = $('#fitxaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/canviLloc",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaFixLlocs
		 });	
	});
}

function retornDesar(data, status) {
	$('#btnDesarFix').addClass('d-none');		
	$('#btnCancelFix').addClass('d-none');		
	$('#btnGenerarFix').removeClass('d-none');
	
	$('#accio').val("editar");

}

//function refrescaFitxaFix(data, status) {
//    if (status == 'success'){
//    	var novaFitxa = $(data).find('#divFitxa').html();
//    	var fitxaActual = $("#divFitxa");
//    	fitxaActual.html(novaFitxa);   
//        f_events_fitxa();
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}

function refrescaFitxaFix(data, status) { 
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divFitxa').html();
    	var fitxaActual = $("#divFitxa");
    	fitxaActual.html(novaFitxa);  
    	// Netejem les operacions anteriors
    	$("#divOperacions .omple-scrollDiv").html("");
    	// Mostrem el gràfic d'Espera
    	$("body").addClass("loading");    	
    	
		var dataForm = $('#fixesForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
		$.ajax({
			url: contextBaseUrl + "/refrescarOperacions",
			data: dataForm,
			dataType: 'html',
			success: refrescaOperacionsFix
		});
	 }
}

function refrescaOperacionsFix(data, status) { 
    if (status == 'success'){
    	var nou = $(data).find('#divOperacions').html();
    	var actual = $("#divOperacions");
    	actual.html(nou);   
        f_eventsTaulaOperacions();

    	$("body").removeClass("loading");
        f_desbloquejar_pantalla();
    	
    	f_eventsFitxa();
	 }
}

function f_refrescaFixDestins(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#destiGroup').html();
    	var actual = $("#fixDestiGroup");
    	actual.html(nou);   
    	
    	f_eventsFixDesti();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaFixLlocs(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#llocGroup').html();
    	var actual = $("#fixLlocGroup");
    	actual.html(nou);   
    	
    	f_eventsFixLloc();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_retornDesarOperacio(data, status) {

	 var dataForm = $('#fixesForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	 $.ajax({
		 url: contextBaseUrl + "/refrescarOperacions",
		 data: dataForm,
		 dataType: 'html',
		 cache: false ,
		 success: refrescaOperacionsFix
	 });	
}
