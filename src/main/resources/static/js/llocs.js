$(document).ready(function(){   
	f_events_generals();
});

function f_events_generals () {
	$('.card-header-tipuslloc').unbind('click.tria').bind('click.tria', function() {
		var tipusSelected = $(this).data("tipuslloc");
		$('#tipusSelected').val(tipusSelected);
		
		if ($(this).find('i').hasClass('fa-plus-circle')) {
			$(this).find('i').removeClass('fa-plus-circle');		
			$(this).find('i').addClass('fa-minus-circle');		
		} else {
			$(this).find('i').removeClass('fa-minus-circle');		
			$(this).find('i').addClass('fa-plus-circle');		
		}
		
		if ($('#accordionTipus' + tipusSelected).html().trim() == "") {
			var dataForm = $('#mestreForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			 $.ajax({
				 url: contextBaseUrl + "/ompleCollapseTipusLloc",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: refrescaTipusLloc
			 });	
		}
		
	});
	
	f_events_tria();
	f_events_fitxa();
}

function f_events_tria () {	
	$('.js-grupCiutat').unbind('click.tria').bind('click.tria', function() {
		var fila = '.ciutat'+ $(this).data("ciutatlloc");
		if ($(this).hasClass('fa-plus-circle')) {
			$(fila).removeClass('d-none');		
			$(this).removeClass('fa-plus-circle');		
			$(this).addClass('fa-minus-circle');		
		} else {
			$(fila).addClass('d-none');
			$(this).removeClass('fa-minus-circle');		
			$(this).addClass('fa-plus-circle');		
		}
	});
	
	$('.item-lloc').unbind('click.tria').bind('click.tria', function() {
		if($('#accio').val() == 'modificar') {
			alert('Desar o Cancel·lar');
		} else {
			$('#codiSelected').val($(this).data("codi"));
			
			$('.item-lloc').removeClass('fila-actual');
			$(this).addClass('fila-actual');
			$('.js-filaLloc').removeClass('fila-actual');
			$(this).closest('.js-filaLloc').addClass('fila-actual');

	
			var dataForm = $('#mestreForm').serialize();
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

function f_events_fitxa () {
	$('.js-campLloc').unbind('input.fitxa').bind('input.fitxa', function() {
		f_tracta_modificat();
	});

	$('#btnTancar').unbind('click.fitxa').bind('click.fitxa', function() {
		$('#estat').val("T");
		
		$('#btnTancar').addClass('d-none');
		$('#btnActivar').removeClass('d-none');		
		
		f_tracta_modificat();
	});
	
	$('#btnActivar').unbind('click.fitxa').bind('click.fitxa', function() {
		$('#estat').val("A");
		
		$('#btnActivar').addClass('d-none');
		$('#btnTancar').removeClass('d-none');		
		
		f_tracta_modificat();
	});
	
	$('#btnDesarLloc').unbind('click.tria').bind('click.tria', function() {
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
	$('#btnCancelLloc').unbind('click.tria').bind('click.tria', function() {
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
	$('#btnEliminarLloc').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxa
		 });	
	});
	$('#btnAfegirLloc').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#mestreForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegir",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxa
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
		$('#btnAfegirLloc').addClass('d-none');
		$('#btnEliminarLloc').addClass('d-none');
		$('#btnDesarLloc').removeClass('d-none');		
		$('#btnCancelLloc').removeClass('d-none');		
		
		$('#accio').val("modificar");
	}	
}

function retornDesar(data, status) {
	$('#btnDesarLloc').addClass('d-none');		
	$('#btnCancelLloc').addClass('d-none');		
	$('#btnAfegirLloc').removeClass('d-none');
	$('#btnEliminarLloc').removeClass('d-none');
	
	$('#accio').val("editar");

}

function refrescaFitxa(data, status) {
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divFitxa').html();
    	var fitxaActual = $("#divFitxa");
    	fitxaActual.html(novaFitxa);   
    	
    	// Netejem les operacions anteriors
    	$("#divOperacions .omple-scrollDiv").html("");
    	// Mostrem el gràfic d'Espera
    	$("body").addClass("loading");    	
    	
		var dataForm = $('#mestreForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
		$.ajax({
			url: contextBaseUrl + "/refrescarOperacions",
			data: dataForm,
			dataType: 'html',
			success: refrescaOperacions
		});

	 } else {
		 alert("Error a la Prova!");
	 }
}

function refrescaOperacions(data, status) { 
    if (status == 'success'){
    	var nou = $(data).find('#divOperacions').html();
    	var actual = $("#divOperacions");
    	actual.html(nou);   
    	$("body").removeClass("loading");
 
		var dataForm = $('#mestreForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		$.ajax({
			url: contextBaseUrl + "/refrescarCarta",
			data: dataForm,
			dataType: 'html',
			success: refrescaCarta
		});
		
//    	f_events_fitxa();
//        f_events_CartaProductes();
	 }
}

function refrescaCarta(data, status) { 
    if (status == 'success'){
    	var nou = $(data).find('#divCartaProductes').html();
    	var actual = $("#divCartaProductes");
    	actual.html(nou);   
    	$("body").removeClass("loading");
 	
    	f_events_fitxa();
        f_events_CartaProductes();
	 }
}

function refrescaTipusLloc(data, status) {
    if (status == 'success'){
    	var tipuslloc = $(data).find('.card-header-tipuslloc').data("tipuslloc");
    	var nouCollapse = $(data).find('#collapse' + tipuslloc).html();
    	var actual = $('#collapse' + tipuslloc);
    	actual.html(nouCollapse);   
    	f_events_tria ();
	 }
}

function f_events_CartaProductes() { 
	$('.js-grupTipusProd').click(function() {
		var fila = '.tipusProd'+ $(this).data("tipusprod");
		var icon = '.iconTipusProd'+ $(this).data("tipusprod");
		if ($(this).hasClass('fa-plus-circle')) {
			$(fila).removeClass('d-none');
			$(icon).removeClass('fa-plus-circle');		
			$(icon).addClass('fa-minus-circle');	
			$(this).removeClass('fa-plus-circle');		
			$(this).addClass('fa-minus-circle');
		} else {
			$(fila).addClass('d-none');
			$(icon).removeClass('fa-minus-circle');	
			$(icon).addClass('fa-plus-circle');		
			$(this).removeClass('fa-minus-circle');		
			$(this).addClass('fa-plus-circle');
		}
	});
	
	$('.js-grupSubTipusProd').click(function() {
		var fila = '.subTipusProd'+ $(this).data("subtipusprod");
		var icon = '.iconSubTipusProd'+ $(this).data("subtipusprod");
		if ($(this).hasClass('fa-plus-circle')) {
			$(fila).removeClass('d-none');		
			$(icon).removeClass('fa-plus-circle');		
			$(icon).addClass('fa-minus-circle');	
			$(this).removeClass('fa-plus-circle');		
			$(this).addClass('fa-minus-circle');		
		} else {
			$(fila).addClass('d-none');
			$(icon).removeClass('fa-minus-circle');	
			$(icon).addClass('fa-plus-circle');		
			$(this).removeClass('fa-minus-circle');		
			$(this).addClass('fa-plus-circle');		
		}
	});
	
	$('.js-grupFamiliaProd').click(function() {
		var fila = '.familiaProd'+ $(this).data("familiaprod");
		if ($(this).hasClass('fa-plus-circle')) {
			$(fila).removeClass('d-none');		
			$(this).removeClass('fa-plus-circle');		
			$(this).addClass('fa-minus-circle');		
		} else {
			$(fila).addClass('d-none');
			$(this).removeClass('fa-minus-circle');		
			$(this).addClass('fa-plus-circle');		
		}
	});

	$('.js-grupProducte').click(function() {
		var fila = '.codiProd'+ $(this).data("codiprod");
		if ($(this).hasClass('fa-plus-circle')) {
			$(fila).removeClass('d-none');		
			$(this).removeClass('fa-plus-circle');		
			$(this).addClass('fa-minus-circle');		
		} else {
			$(fila).addClass('d-none');
			$(this).removeClass('fa-minus-circle');		
			$(this).addClass('fa-plus-circle');		
		}
	});
}
