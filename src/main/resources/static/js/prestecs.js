$(document).ready(function(){   
	if (typeof window.scriptTractarOperacions == 'undefined') {
		$.getScript('js/tractarOperacions.js', function() {
			f_eventsTaulaOperacions();
		});
	}

	var alcada = $(".divPreEspera").height() / 400;
	$('#divEspera').css('transform', 'scale(' + alcada + ')');
	
    $("#btnAfegirPrestec").off("click").on("click", 
		function() {
			var dataForm = $('#mainForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			$.ajax({
				url: contextBaseUrl + "/afegir",
				data: dataForm,
				dataType: 'html',
				cache: false ,
				success: refrescaFitxa
			});	
	});	

    f_eventsTria();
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
			$('#codiSelected').val($(this).data("codi"));
			
			$('.item-main').removeClass('fila-actual');
			$(this).addClass('fila-actual');
	
			var dataForm = $('#mainForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			 $.ajax({
				 url: contextBaseUrl + "/editar",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: refrescaFitxa
			 });	
		}
	});
}

function f_eventsFitxa () {	
	
	$('.form-control').unbind('keypress.fitxa').bind('keypress.fitxa', function() {
		f_tracta_modificat();
	});
	$('select').unbind('change.fitxa').bind('change.fitxa', function() {
		f_tracta_modificat();
	});

	$('.datetimepicker').datetimepicker({
		format: "DD/MM/YYYY",
		locale: 'ca'
	});

	$('.datetimepicker-input').unbind('blur.fitxa').bind('blur.fitxa', function() {
		if ($(this).val() != $(this).data("valor")) {
			$(this).data("valor",$(this).val());
			f_tracta_modificat();
		}
	});

	$('#btnDesarMain').unbind('click.tria').bind('click.tria', function() {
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
	$('#btnCancelMain').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/editar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxa
		 });	
	});
	$('#btnEliminarMain').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaTot
		 });	
	});

	
	f_eventsTaulaOperacions();
}

function f_tracta_modificat () {
	if ($('#accio').val() != "modificar") {
//		$('#btnAfegirPrestec').addClass('d-none');
		$('#btnEliminarMain').addClass('d-none');
		$('#btnDesarMain').removeClass('d-none');		
		$('#btnCancelMain').removeClass('d-none');		
		
		$('#accio').val("modificar");
	}	
}

function retornDesar(data, status) {
	$('#btnDesarMain').addClass('d-none');		
	$('#btnCancelMain').addClass('d-none');		
	$('#btnGenerarMain').removeClass('d-none');
	
	$('#accio').val("editar");
}

//function refrescaFitxa(data, status) {
//    if (status == 'success'){
//    	var novaFitxa = $(data).find('#divFitxa').html();
//    	var fitxaActual = $("#divFitxa");
//    	fitxaActual.html(novaFitxa);   
//        f_events_fitxa();
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}

function refrescaTot(data, status) { 
	refrescaTria();
}

function refrescaTot(data, status) { 
	var dataForm = $('#mainForm').serialize();
	var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');

	$.ajax({
		url: contextBaseUrl + "/refrescarTot",
		data: dataForm,
		dataType: 'html',
		success: retornRefrescaTot
	});

}

function retornRefrescaTria(data, status) { 
    if (status == 'success'){
    	var nova = $(data).find('#divTria').html();
    	var actual = $("#divTria");
    	actual.html(nova);

    	refrescaFitxa(data, status);
    }
}

function refrescaFitxa(data, status) { 
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divFitxa').html();
    	var fitxaActual = $("#divFitxa");
    	fitxaActual.html(novaFitxa);  
    	// Netejem les operacions anteriors
    	$("#divOperacions .omple-scrollDiv").html("");
    	
    	if ($('#accio').val() != "afegir") {
	    	// Mostrem el gràfic d'Espera
	    	$("body").addClass("loading");    	
	    	
			var dataForm = $('#mainForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
			$.ajax({
				url: contextBaseUrl + "/refrescarOperacions",
				data: dataForm,
				dataType: 'html',
				success: refrescaOperacionsPrestec
			});
    	} else {
    		f_eventsFitxa();
    	}
	 }
}

function refrescaOperacionsPrestec(data, status) { 
    if (status == 'success'){
    	var nou = $(data).find('#divOperacions').html();
    	var actual = $("#divOperacions");
    	actual.html(nou);   
    	$("body").removeClass("loading");
    	$('#accio').val('mostrar');
        f_eventsTaulaOperacions();
        f_desbloquejar_pantalla();
        
    	f_eventsFitxa();
	 }
}

function f_retornDesarOperacio(data, status) {

	 var dataForm = $('#mainForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	 $.ajax({
		 url: contextBaseUrl + "/refrescarOperacions",
		 data: dataForm,
		 dataType: 'html',
		 cache: false ,
		 success: refrescaOperacionsPrestec
	 });	
}
