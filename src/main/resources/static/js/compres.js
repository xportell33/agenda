
$(document).ready(function(){   
//	f_events_TriarProductes();
	if (typeof window.scriptTractarProductes == 'undefined') {
		$.getScript('js/tractarProductes.js', function() {
			f_events_TriaTipusProductes();
		});
	}
	
	f_eventsTria();
//	f_eventsFitxaCompra();
	
//	if (typeof window.scriptTractarProductes == 'undefined') {
//		$.getScript('js/tractarProductes.js', function() {
//			f_events_TriaCompres();
//			f_eventsFitxa();
//		});
//	}
//
//	var alcada = $(".divPreEspera").height() / 350;
//	$('#divEspera').css('transform', 'scale(' + alcada + ')');


});

function f_eventsTria () {
	$('#btnAfegir').unbind('click.tria').bind('click.tria', function() {
		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegir",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaFitxa
		 });
	});
	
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
				 success: f_refrescaDades
			 });	
		}
	});
	
	$('.js-triaCompres').click(function() {
		var opcio = $(this).data("opcio");
		var dataForm = $('#mainForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + '/' + opcio,
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaDades
		 });		
	});	
	
}

function f_eventsFitxaCompra() {
	$('#divFitxa .form-control').unbind('keypress.fitxa').bind('keypress.fitxa', function() {
		f_tracta_modificatCompra();
	});

	$('.datetimepicker').datetimepicker({
		format: "DD/MM/YYYY",
		locale: 'ca'
	});

	$('.datetimepicker-input').unbind('blur.fitxa').bind('blur.fitxa', function() {
		if ($(this).val() != $(this).data("valor")) {
			$(this).data("valor",$(this).val());
			f_tracta_modificatCompra();
		}
	});

	$('#btnDesarMain').unbind('click.tria').bind('click.tria', function() {
		 var dataForm = $('#fitxaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/desar",
			 data: dataForm,
			 dataType: 'html',
			 success: retornDesar
		 });
	});

	$('#btnTriaMain').unbind('click.tria').bind('click.tria', function() {
		if ($('#divTriaCompra').hasClass("d-none")) {
			$('#divTriaCompra').removeClass("d-none");
			$('#divDadesCompra').removeClass("w-100").addClass("w-75");
			$(this).find('i').removeClass("fa-chevron-right").addClass("fa-chevron-left");
		} else {
			$('#divTriaCompra').addClass("d-none");
			$('#divDadesCompra').removeClass("w-75").addClass("w-100");
			$(this).find('i').removeClass("fa-chevron-left").addClass("fa-chevron-right");
		}
		f_refrescaTootltips();
	});

	$('#btnAfegirItem').unbind('click.tria').bind('click.tria', function() {
		$('accio').val('triarItemCompra');
		$('#divTriarItems').removeClass("d-none");
		$('#divMostrarItems').removeClass("w-100").addClass("w-50");

		$('#btnAfegirItem').removeClass('d-flex').addClass('d-none');
		$('#btnCancelItem').removeClass('d-none').addClass('d-flex');
		
		$('#codicompraItem').val($('#codicompra').val());
		$('#quantitatItem').val(1);
		
		f_refrescaTootltips();
	});

	$('#btnDesarItem').unbind('click.tria').bind('click.tria', function() {
		 var dataForm = $('#fitxaItemForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/desarItem",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaItems
		 });
	});

	$('#btnCancelItem').unbind('click.tria').bind('click.tria', function() {
		$('#divTriarItems').addClass("d-none");
		$('#divMostrarItems').removeClass("w-50").addClass("w-100");
		
		$('#btnDesarItem').removeClass('d-flex').addClass('d-none');
		$('#btnCancelItem').removeClass('d-flex').addClass('d-none');
		$('#btnAfegirItem').removeClass('d-none').addClass('d-flex');
		
		f_refrescaTootltips();
	});

	f_events_TriaTipusProductes();
	f_eventsTriaItem();
	f_eventsItemsCompra();
}

function f_eventsTriaItem() {
//	$('.eti-tipus').mouseenter(function() {
//		$('#txtItemTriat').text($(this).text());
//		
//		$('.eti-subtipus').mouseenter(function() {
//			var txtItem = $('.eti-tipus .eti-activa').text() + ' > ';
//			txtItem += $(this).text();
//			$('#txtItemTriat').text(txtItem);
//		});
//	});

	$('.eti-familia').mouseenter(function() {
		var txtItem = $('.eti-tipus .eti-activa').text() + ' > ';
		txtItem += $('.eti-subtipus .eti-activa').text() + ' > ';
		txtItem += $(this).text();
		$('#txtItemTriat').text(txtItem);
	});

	$('.eti-varietat').mouseenter(function() {
		var txtItem = $('.eti-tipus .eti-activa').text() + ' > ';
		txtItem += $('.eti-subtipus .eti-activa').text() + ' > ';
		txtItem += $('.eti-familia .eti-activa').text() + ' > ';
		txtItem += $(this).text();
		$('#txtItemTriat').text(txtItem);
	});
}

function f_eventsItemsCompra() { 
	$('.itemCompra').mouseover(function() {
		$(this).find('.js-botonsItems').removeClass('d-none');
		$(this).addClass('eti-activa');
	});
	
	$('.itemCompra').mouseout(function() {
		$(this).find('.js-botonsItems').addClass('d-none');
		$(this).removeClass('eti-activa');
	});
	
	$('.btnEliminarItem').unbind('click.tria').bind('click.tria', function() {
		$('#codiSelectedItem').val($(this).closest('.itemCompra').data("codiitem"));

		var dataForm = $('#fitxaItemForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminarItem",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaLlistaItems
		 });
	});
	
	f_refrescaTootltips();

}	
	
function f_refrescaTootltips() { 
	$('[data-toggle="tooltip"]').each(function(i) {
	    var element = $(this)
						    .clone()
						    .css({display: 'inline', width: 'auto', visibility: 'hidden', "font-size": '18px'})
						    .removeClass("text-truncate")
						    .appendTo('body');
	
		if( element.width() > $(this).width() ) {
			element.remove();
			$(this).attr('title', $(this).text());
			$(this).attr('data-original-title', $(this).text());
			$(this).tooltip();
		} else {
			$(this).attr('title', "");
			$(this).attr('data-original-title', "");
			element.remove();			
		}
	});
}	

function f_refrescaDades(data, status) {     
	if (status == 'success'){
    	var novaFitxa = $(data).find('#divDadesCompra').html();
    	var fitxaActual = $("#divDadesCompra");
    	fitxaActual.html(novaFitxa);
    	
    	var opcio = "despesesAlimentacio";
    	if (opcio = "despesesAlimentacio") 
	    	f_eventsDespesesAlimentacio();
    	else
	    	f_eventsFitxaCompra();
	 }
}	

function f_refrescaDadesAlimentacio(data, status) {     
	if (status == 'success'){
    	var novaFitxa = $(data).find('#divDadesDespeses').html();
    	var fitxaActual = $("#divDadesDespeses");
    	fitxaActual.html(novaFitxa);
    	
    	var opcio = "despesesAlimentacio";
    	if (opcio == "despesesAlimentacio") 
	    	f_eventsDespesesAlimentacio();
    	else
	    	f_eventsFitxaCompra();
	 }
}	

function f_eventsDespesesAlimentacio() {     

	$('#btnPeriode1').click(function() {
		var modus = $("#per1Modus").val();
		if (modus == "Dies") {
			$("#per1Modus").val("Mes");
			$("#daterange1").addClass("d-none");
			$("#triaMes1").removeClass("d-none");
			$("#triaAny1").removeClass("d-none");
		} else if (modus == "Mes") {
			$("#per1Modus").val("Any");
			$("#triaMes1").addClass("d-none");
		} else if (modus == "Any") {
			$("#per1Modus").val("Dies");
			$("#triaAny1").addClass("d-none");
			$("#daterange1").removeClass("d-none");
		}
		$("#txtBtnPeriode1").html($("#per1Modus").val());
	});
	$('#btnPeriode2').click(function() {
		var modus = $("#per2Modus").val();
		if (modus == "Dies") {
			$("#per2Modus").val("Mes");
			$("#daterange2").addClass("d-none");
			$("#triaMes2").removeClass("d-none");
			$("#triaAny2").removeClass("d-none");
		} else if (modus == "Mes") {
			$("#per2Modus").val("Any");
			$("#triaMes2").addClass("d-none");
		} else if (modus == "Any") {
			$("#per2Modus").val("Dies");
			$("#triaAny2").addClass("d-none");
			$("#daterange2").removeClass("d-none");
		}
		$("#txtBtnPeriode2").html($("#per1Modus").val());
	});	
	$('.triaPer').click(function() {
		f_cercaDespeses();
	});
	
	  $('#daterange1').daterangepicker({
		    "showDropdowns": true,
		    "autoApply": true,
		    ranges: {
		        'Today': [moment(), moment()],
		        'Yesterday': [moment().subtract(1, 'days'), moment().subtract(1, 'days')],
		        'Last 7 Days': [moment().subtract(6, 'days'), moment()],
		        'Last 30 Days': [moment().subtract(29, 'days'), moment()],
		        'This Month': [moment().startOf('month'), moment().endOf('month')],
		        'Last Month': [moment().subtract(1, 'month').startOf('month'), moment().subtract(1, 'month').endOf('month')],
		        'This Year': [moment().startOf('year'), moment().endOf('year')],
		        'Last Year': [moment().subtract(1, 'year').startOf('year'), moment().subtract(1, 'year').endOf('year')],		        
		    },
		    "locale": {
		        "format": "DD MMM YYYY",
		        "customRangeLabel": "Custom",
		        "weekLabel": "W",
		        "daysOfWeek": [
		            "Dg",
		            "Dll",
		            "Dm",
		            "Dx",
		            "Dj",
		            "Dv",
		            "Ds"
		        ],
		        "monthNames": [
		            "Gener",
		            "Febrer",
		            "Març",
		            "Abril",
		            "Maig",
		            "Juny",
		            "Juliol",
		            "Agost",
		            "Setembre",
		            "Octubre",
		            "Novembre",
		            "Desembre"
		        ],
		        "firstDay": 1
		    },
		    "expanded": true
		}, function(start, end, label) {
			  $('#per1Ini').val(start.format('DD/MM/YYYY'));
			  $('#per1Fi').val(end.format('DD/MM/YYYY'));
			  $('#per1IniTxt').text(start.format('DD MMM YYYY'));
			  $('#per1FiTxt').text(end.format('DD MMM YYYY'));
//		    var title = start.format('DD MMM YYYY') + ' – ' + end.format('DD MMM YYYY');
//		    $('#daterange1Txt').html(title);
//			  f_cercaComptes();
			  f_cercaDespeses();
		});

	  $('#daterange2').daterangepicker({
		    "showDropdowns": true,
		    "autoApply": true,
		    ranges: {
		        'Today': [moment(), moment()],
		        'Yesterday': [moment().subtract(1, 'days'), moment().subtract(1, 'days')],
		        'Last 7 Days': [moment().subtract(6, 'days'), moment()],
		        'Last 30 Days': [moment().subtract(29, 'days'), moment()],
		        'This Month': [moment().startOf('month'), moment().endOf('month')],
		        'Last Month': [moment().subtract(1, 'month').startOf('month'), moment().subtract(1, 'month').endOf('month')],
		        'This Year': [moment().startOf('year'), moment().endOf('year')],
		        'Last Year': [moment().subtract(1, 'year').startOf('year'), moment().subtract(1, 'year').endOf('year')],		        
		    },
		    "locale": {
		        "format": "DD MMM YYYY",
		        "customRangeLabel": "Custom",
		        "weekLabel": "W",
		        "daysOfWeek": [
		            "Dg",
		            "Dll",
		            "Dm",
		            "Dx",
		            "Dj",
		            "Dv",
		            "Ds"
		        ],
		        "monthNames": [
		            "Gener",
		            "Febrer",
		            "Març",
		            "Abril",
		            "Maig",
		            "Juny",
		            "Juliol",
		            "Agost",
		            "Setembre",
		            "Octubre",
		            "Novembre",
		            "Desembre"
		        ],
		        "firstDay": 1
		    },
		    "expanded": true
		}, function(start, end, label) {
			  $('#per2Ini').val(start.format('DD/MM/YYYY'));
			  $('#per2Fi').val(end.format('DD/MM/YYYY'));
			  $('#per2IniTxt').text(start.format('DD MMM YYYY'));
			  $('#per2FiTxt').text(end.format('DD MMM YYYY'));
//		    var title = start.format('DD MMM YYYY') + ' – ' + end.format('DD MMM YYYY');
//		    $('#daterange2Txt').html(title);
//			  f_cercaComptes();
			  f_cercaDespeses();
		});

}



function f_cercaDespeses() { 
		var dataForm = $('#dadesDespesesForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + '/actualitzarDespeses',
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaDadesAlimentacio
		 });	


}	

function f_refrescaLlistaItems(data, status) { 
	var dataForm = $('#fitxaForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	 $.ajax({
		 url: contextBaseUrl + "/refrescarItems",
		 data: dataForm,
		 dataType: 'html',
		 success: f_refrescaItems
	 });	
}	

function f_refrescaItems(data, status) { 
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divDadesItems').html();
    	var fitxaActual = $("#divDadesItems");
    	fitxaActual.html(novaFitxa);

    	f_eventsItemsCompra();
	 }
}	

function f_refrescaTriaSubTipus(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divLlistaSubTipusProd').html();
    	var actual = $("#divLlistaSubTipusProd");
    	actual.html(nou);   
    	nou = $(data).find('#divLlistaFamiliesProd').html();
    	actual = $("#divLlistaFamiliesProd");
    	actual.html(nou);   
    	nou = $(data).find('#divLlistaVarietatsProd').html();
    	actual = $("#divLlistaVarietatsProd");
    	actual.html(nou); 
    	
//		var txtItem = $('.eti-tipus.eti-activa').text() + ' > ';
//		$('#txtItemTriat').text(txtItem);

		$('#btnDesarItem').addClass('d-none');
		
    	f_events_TriaSubTipusProductes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaTriaFamilia(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divLlistaFamiliesProd').html();
    	var actual = $("#divLlistaFamiliesProd");
    	actual.html(nou);   
    	nou = $(data).find('#divLlistaVarietatsProd').html();
    	actual = $("#divLlistaVarietatsProd");
    	actual.html(nou);   

//		var txtItem = $('.eti-tipus.eti-activa').text() + ' > ';
//		txtItem += $('.eti-subtipus.eti-activa').text() + ' > ';
//		$('#txtItemTriat').text(txtItem);
		$('#txtItemTriat').text("");

		$('#btnDesarItem').addClass('d-none');

    	f_events_TriaFamiliaProductes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaTriaVarietat(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divLlistaVarietatsProd').html();
    	var actual = $("#divLlistaVarietatsProd");
    	actual.html(nou);   

//		var txtItem = $('.eti-tipus.eti-activa').text() + ' > ';
//		txtItem += $('.eti-subtipus.eti-activa').text() + ' > ';
		var txtItem = $('.eti-familia.eti-activa').text() + ' > ';
		$('#txtItemTriat').text(txtItem);

		$('#btnDesarItem').addClass('d-none');

    	f_events_TriaVarietatProductes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaTriaItem(data, status) {
//	var txtItem = $('.eti-tipus.eti-activa').text() + ' > ';
//	txtItem += $('.eti-subtipus.eti-activa').text() + ' > ';
	var txtItem = $('.eti-familia.eti-activa').text() + ' > ';
	txtItem += $('.eti-varietat.eti-activa').text() + ' >';
	$('#codivarietatItem').val($('.eti-varietat.eti-activa').data('varietatprod'));
	if ($('.row-producte.fila-editar').length > 0) {
		txtItem += ' '+$('.row-producte.fila-editar').data('nomcomplet');
		$('#codiProdItem').val($('.row-producte.fila-editar').data('codi'));
	} else {
		if ($('.eti-marca.eti-activa').length > 0) {
			txtItem += ' '+$('.eti-marca.eti-activa').text();
			$('#marcaItem').val($('.eti-marca.eti-activa').html());
		}
		if ($('.eti-model.eti-activa').length > 0) {
			txtItem += ' '+$('.eti-model.eti-activa').text();
			$('#modelItem').val($('.eti-model.eti-activa').html());
		}
		if ($('.eti-envas.eti-activa').length > 0) {
			txtItem += ' ('+$('.eti-envas.eti-activa').text();
			if ($('.eti-mida.eti-activa').length > 0) {
				txtItem += $('.eti-mida.eti-activa').text();
				$('#midaItem').val($('.eti-mida.eti-activa').html());
			}
			txtItem += ')';
			$('#envasItem').val($('.eti-envas.eti-activa').html());
		} else {
			if ($('.eti-mida.eti-activa').length > 0) {
				txtItem += ' (' + $('.eti-mida.eti-activa').text() + ')';
				$('#midaItem').val($('.eti-mida.eti-activa').html());
			}		
		}
	}
	
	$('#txtItemTriat').text(txtItem);

	$('#btnDesarItem').removeClass('d-none');
}

function f_refrescaFitxa(data, status) { 
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divFitxa').html();
    	var fitxaActual = $("#divFitxa");
    	fitxaActual.html(novaFitxa);  
    	
    	f_eventsFitxaCompra();
//    	// Netejem les operacions anteriors
//    	$("#divOperacions .omple-scrollDiv").html("");
//    	
//    	if ($('#accio').val() != "afegir") {
//	    	// Mostrem el gràfic d'Espera
//	    	$("body").addClass("loading");    	
//	    	
//			var dataForm = $('#mainForm').serialize();
//			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
//		
//			$.ajax({
//				url: contextBaseUrl + "/refrescarOperacions",
//				data: dataForm,
//				dataType: 'html',
//				success: refrescaOperacions
//			});
//    	} else {
//    		f_eventsFitxa();
//    	}
	 }
}

function retornDesar(data, status) {
	$('#btnDesarMain').addClass('d-none');
	$('#btnCancelMain').addClass('d-none');
	$('#btnAfegirItem').removeClass('d-none');
	if ($('#teItems').val() == 'false')
		$('#btnEliminarrMain').removeClass('d-none');
	
	$('#accio').val("editar");
}

function f_tracta_modificatCompra () {
	if ($('#accio').val() != "modificar") {
		$('#btnAfegirItem').addClass('d-none');
		$('#btnEliminarMain').addClass('d-none');
		$('#btnDesarMain').removeClass('d-none');		
		$('#btnCancelMain').removeClass('d-none');		
		
		$('#accio').val("modificar");
	}	
}