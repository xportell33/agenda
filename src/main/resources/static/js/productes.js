
$(document).ready(function(){   
//	f_events_TriarProductes();
	if (typeof window.scriptTractarOperacions == 'undefined') {
		$.getScript('js/tractarOperacions.js', function() {
			f_eventsTaulaOperacionsProducte();
		});
	}

	if (typeof window.scriptTractarProductes == 'undefined') {
		$.getScript('js/tractarProductes.js', function() {
			f_events_TriaTipusProductes();
			f_eventsFitxa();
		});
	}

	var alcada = $(".divPreEspera").height() / 350;
	$('#divEspera').css('transform', 'scale(' + alcada + ')');

//	$body = $("body"); 
//	$(document).on({
//	    ajaxStart: function() {$body.addClass("loading");},
//	    ajaxStop: function() {$body.removeClass("loading"); }    
//	});
	
//	  var count = 0;
//	  function rotate() {
//	    var elem5 = document.getElementById('spinner');
////	    elem5.style.MozTransform = 'scale(0.5) rotate('+count+'deg)';
////	    elem5.style.WebkitTransform = 'scale(0.5) rotate('+count+'deg)';
//	    elem5.style.Transform = 'rotate('+count+'deg)';
//	    if (count==360) { count = 0 }
//	    count+=45;
//	    window.setTimeout(rotate, 100);
//	  }
//	  window.setTimeout(rotate, 100);	
});

//function f_eventsLlistaProductes() {
//	$('.row-producte').click(function() {
//		if ($('accio').val() != 'modificat') {
//			$('#codiSelected').val($(this).data("codi"));
//			
//			$('.row-producte').removeClass('fila-actual');
//			$(this).addClass('fila-actual');
//	
//			var dataForm = $('#triaForm').serialize();
//			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
//			
//			 $.ajax({
//				 url: contextBaseUrl + "/editar",
//				 data: dataForm,
//				 dataType: 'html',
//				 cache: false ,
//				 success: refrescaFitxa
//			 });
//		}
//	});
//}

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
		
    	f_events_TriaVarietatProductes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

//function f_refrescaProductes(data, status) {
//    if (status == 'success'){
//    	$("#divTriaTipusProducte").addClass('d-none');
//    	$("#divTriaUnProducte").removeClass('d-none');
//    	var nou = $(data).find('#divTriaUnProducte').html();
//    	var actual = $("#divTriaUnProducte");
//    	actual.html(nou);   
//		
//    	f_events_TriaEnvasMidaMarcaProductes();
//    	f_events_TriarProductes();
//    	f_eventsLlistaProductes();
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}


//function f_refrescaTriaProductes(data, status) {
//    if (status == 'success'){
//    	var nouTriaTipusProducte = $(data).find('#divTriaTipusProducte').html();
//    	var actual = $("#divTriaTipusProducte");
//    	actual.html(nouTriaTipusProducte);   
//    	nou = $(data).find('#filaEditarProducte').html();
//    	actual = $("#filaEditarProducte");
//    	actual.html(nou);   
//		
//    	$("#divTriaUnProducte").addClass('d-none');
//    	$("#divTriaTipusProducte").removeClass('d-none');
//    	$('#divTriaProductes').removeClass("d-none");
//
//		f_events_TriaFamiliaProductes();
//		f_events_TriaSubTipusProductes();
//		f_events_TriaTipusProductes();
//		f_events_TriaVarietatProductes();
//		
//		$('.eti-tipus').off('mouseenter');
//		if ($('#subTipusProdAct').val() != "0") {
//        	$('.eti-subtipus').off('mouseenter');
//    	}
//		if ($('#familiaProdAct').val() != "0") {
//        	$('.eti-familia').off('mouseenter');
//    	}
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}

function f_eventsTaulaOperacionsProducte () {
	
	$('.js-filaOperacio').dblclick(function() {
		$('#divTriaMain').html("");
		$('#codiOpSelected').val($(this).data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";

		 $.ajax({
			 url: contextBaseUrl + "/editar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEditarOperacio
		 });	
		
	});
	
	$('.js-btnEditarOperacio').click(function() {
		$('#codiOpSelected').val($(this).closest('.js-filaOperacio').data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";

		 $.ajax({
			 url: contextBaseUrl + "/editar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEditarOperacio
		 });	
		
	});

	$('.js-filaOperacio').mouseover(function() {
		$(this).find('.divDetallsOp').addClass('d-none');
		$(this).find('.divDetallsOp').removeClass('d-flex');
		$(this).find('.btnsOperacio').removeClass('d-none');
		$(this).find('.js-btnCobrarOperacio').removeClass('d-none');
		$(this).addClass('fila-actual');
	});
	
	$('.js-filaOperacio').mouseout(function() {
		$(this).find('.js-btnCobrarOperacio').addClass('d-none');
		$(this).find('.btnsOperacio').addClass('d-none');
		$(this).find('.divDetallsOp').addClass('d-flex');
		$(this).find('.divDetallsOp').removeClass('d-none');
		$(this).removeClass('fila-actual');
	});
	
}

function f_retornDesarOperacio(data, status) {
	var dataForm = $('#triaForm').serialize();
	var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');

	 var dataForm = $('#triaForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	
	 $.ajax({
		 url: contextBaseUrl + "/cercarProductesTot",
		 data: dataForm,
		 dataType: 'html',
		 success: f_refrescaProductesTot
	 });
	 
	$.ajax({
		url: contextBaseUrl + "/refrescarOperacions",
		data: dataForm,
		dataType: 'html',
		success: refrescaOperacions
	});
}


