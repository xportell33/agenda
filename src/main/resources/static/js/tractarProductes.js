
var scriptTractarProductes = true;

function f_eventsFitxa() {
	$('.js-campProd').unbind('input.fitxa').bind('input.fitxa', function() {
		f_tracta_modificat();
	});

	$('#btnDesar').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/desar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: retornDesar
		 });	
	});
	$('#btnCancel').unbind('click.tria').bind('click.tria', function() {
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
	$('#btnEliminar').unbind('click.tria').bind('click.tria', function() {
		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: retornEliminar
		 });	
	});
	$('#btnAfegir').unbind('click.tria').bind('click.tria', function() {
		$('#varietatProdActFitxa').val($('#varietatProdAct').val());

		var dataForm = $('#fitxaForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegir",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: refrescaFitxa
		 });	
	});
	$('.filtre-boto').unbind('click.tria').bind('click.tria', function() {
		$('.filtre-boto').removeClass("filtre-boto-selected");
		$(this).addClass("filtre-boto-selected");
		var vista = $(this).data("vista");
		$('#vista').val(vista);
		if (vista == "Manteniment") {
	    	$("#divDades").removeClass('d-none');
	    	$("#divTriaEstad").addClass('d-none');		
			$('#divDetall').removeClass("d-none");
			$('#btnAfegir').removeClass("d-none");
			$('.header-titol').html("Manteniment de Productes");
			$('#divEstadistiques').addClass("d-none");
		} else {
	    	$("#divDades").addClass('d-none');
	    	$("#divTriaEstad").removeClass('d-none');
   			$('#divEstadistiques').removeClass("d-none");
			$('.header-titol').html("Estadístiques de Productes");
			$('#divDetall').addClass("d-none");
			$('#btnAfegir').addClass("d-none");
		}
	});
}

function f_events_TriarUnProducte() {

//	$('.eti-tipus').off('mouseenter');
//	$('.eti-subtipus').off('mouseenter');
//	$('.eti-familia').off('mouseenter');
//	$('.eti-varietat').off('mouseenter');
//	$('.eti-varietat').off('click');
	
	$('.eti-tipusUn').click(function() {
		$('#subTipusProdAct').val("0");
		$('#familiaProdAct').val("0");
		$('#varietatProdAct').val("0");

		var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarTriaTipusProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaProductes
		 });
	});
	
	$('.eti-subtipusUn').click(function() {
		$('#familiaProdAct').val("0");
		$('#varietatProdAct').val("0");

		var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarTriaTipusProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaProductes
		 });
	});
	
	$('.eti-familiaUn').click(function() {
		$('#varietatProdAct').val("0");
		
		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarTriaTipusProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaProductes
		 });
	});
	
	$('.eti-varietatUn .eti-triaProd').click(function() {
		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
			 $.ajax({
				 url: contextBaseUrl + "/cercarTriaTipusProd",
				 data: dataForm,
				 dataType: 'html',
				 success: f_refrescaTriaProductes
			 });

	});
	
	$('.eti-varietatUn').mouseenter(function() {
		$(this).find('.btnsVarietat').removeClass('d-none');
	});

	$('.eti-varietatUn').mouseleave(function() {
		$(this).find('.btnsVarietat').addClass('d-none');
	});
	
	$('.js-btnEditVarietat').click(function() {
		$('.js-etiVarietat').addClass('d-none');
		$('#divEditVarietat').removeClass('d-none');
	});
	
	$('#btnCancelEditVarietat').click(function(event ) {
		$('#divEditVarietat').addClass('d-none');
		$('.js-etiVarietat').removeClass('d-none');
	});
	
	$('#btnDesarVarietat').click(function() {
		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/desarVarietat",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaUnProducte
		 });
	});
	
	$('.btnSelectProducteTria').click(function() {
    	if ($(this).hasClass('fa-plus-circle')) {
    		$('#filaAfegirProducte').removeClass('d-none');
    		
        	$('.producteOp').off('mouseover');
        	$('.producteOp').off('mouseout');

        	$(".btnSelectProducteTria").removeClass('fa-plus-circle');
        	$(".btnSelectProducteTria").addClass('fa-arrow-alt-circle-left');
        }
    	
		$('#codiProdSel').val($(this).data("codi"));
		$('#nomProdSel').text($(this).data("nomcomplet"));
	});
		
}

function f_refrescaTriaProductes(data, status) {
    if (status == 'success'){
    	var nouTriaTipusProducte = $(data).find('#divTriaTipusProducte').html();
    	var actual = $("#divTriaTipusProducte");
    	actual.html(nouTriaTipusProducte);   
//    	nou = $(data).find('#filaEditarProducte').html();
//    	actual = $("#filaEditarProducte");
//    	actual.html(nou);   
		
    	$("#divCartaProductes").addClass('d-none');
    	$("#divTriaUnProducte").addClass('d-none');
    	$("#divTriaTipusProducte").removeClass('d-none');
    	$('#divTriaProductes').removeClass("d-none");

		$('.eti-marca').removeClass('eti-activa');
		$('.eti-model').removeClass('eti-activa');
		$('.eti-envas').removeClass('eti-activa');
		$('.eti-mida').removeClass('eti-activa');

		f_events_TriaFamiliaProductes();
		f_events_TriaSubTipusProductes();
		f_events_TriaTipusProductes();
		f_events_TriaVarietatProductes();
		
//		$('.eti-tipus').off('mouseenter');
		if ($('#tipusProdAct').val() > "0") {
        	$('.eti-tipus').off('mouseenter');
    	}
		if ($('#subTipusProdAct').val() > "0") {
        	$('.eti-subtipus').off('mouseenter');
    	}
		if ($('#familiaProdAct').val() > "0") {
        	$('.eti-familia').off('mouseenter');
    	}
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_events_TriaTipusProductes() {
	$('.eti-tipus').mouseenter(function() {
		$('.eti-tipus-act').removeClass('eti-activa');
		$('.eti-tipus-act').removeClass('eti-tipus-act');
		$(this).addClass('eti-activa');
		$(this).addClass('eti-tipus-act');
	
		$('#tipusProdAct').val($(this).data("tipusprod"));
		$('#subTipusProdAct').val("0");
		$('#familiaProdAct').val("0");
		$('#varietatProdAct').val("0");
	
		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarSubTipusProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaSubTipus
		 });
	});
	
	$('.eti-tipus').click(function() {
    	if ($(this).hasClass('js-triaTots')) {
    		$('#tipusProdAct').val("0");
    		$('#subTipusProdAct').val("0");
    		$('#familiaProdAct').val("0");
    		$('#varietatProdAct').val("0");

	   		var dataForm = $('#triaForm').serialize();
	   		var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	   		
	   		$.ajax({
	   			url: contextBaseUrl + "/cercarProductes",
	   			data: dataForm,
	   			dataType: 'html',
	   			success: f_refrescaTriaUnProducte
	   		});    		
    	} else if ($(this).hasClass('eti-activa')) {
	    	if ($(this).hasClass('js-locked')) {
	        	$(this).removeClass('js-locked');
	        	$('.eti-tipus').off('click');
	        	
	    		f_events_TriaTipusProductes();
	    		
	    		$('#subTipusProdAct').val("0");
	    		$('#familiaProdAct').val("0");
	    		$('#varietatProdAct').val("0");
	    	
	    		 var dataForm = $('#triaForm').serialize();
	    		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	    		
	    		 $.ajax({
	    			 url: contextBaseUrl + "/cercarSubTipusProd",
	    			 data: dataForm,
	    			 dataType: 'html',
	    			 success: f_refrescaTriaSubTipus
	    		 });
	    	} else {
	        	$('.eti-tipus').off('mouseenter');
	        	$(this).addClass('js-locked');
	    	}
    	} else {
    		$('.eti-tipus-act').removeClass('eti-activa');
    		$('.eti-tipus-act').removeClass('eti-tipus-act');
    		$(this).addClass('eti-activa');
    		$(this).addClass('eti-tipus-act');
        	$(this).addClass('js-locked');
    	
    		$('#tipusProdAct').val($(this).data("tipusprod"));
    		$('#subTipusProdAct').val("0");
    		$('#familiaProdAct').val("0");
    		$('#varietatProdAct').val("0");
    	
    		 var dataForm = $('#triaForm').serialize();
    		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
    		
    		 $.ajax({
    			 url: contextBaseUrl + "/cercarSubTipusProd",
    			 data: dataForm,
    			 dataType: 'html',
    			 success: f_refrescaTriaSubTipus
    		 });    		
    	}
	});
	
//	f_events_TriaSubTipusProductes();	
}

function f_events_TriaSubTipusProductes() {
	$('.eti-subtipus').mouseenter(function() {
		$('.eti-subtipus-act').removeClass('eti-activa');
		$('.eti-subtipus-act').removeClass('eti-subtipus-act');
		$(this).addClass('eti-activa');
		$(this).addClass('eti-subtipus-act');

		$('#subTipusProdAct').val($(this).data("subtipusprod"));
		$('#familiaProdAct').val("0");
		$('#varietatProdAct').val("0");

		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarFamiliesProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaFamilia
		 });
	});

	$('.eti-subtipus').click(function() {
    	if ($(this).hasClass('js-triaTots')) {
    		$('#subTipusProdAct').val("0");
    		$('#familiaProdAct').val("0");
    		$('#varietatProdAct').val("0");

	   		var dataForm = $('#triaForm').serialize();
	   		var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	   		
	   		$.ajax({
	   			url: contextBaseUrl + "/cercarProductes",
	   			data: dataForm,
	   			dataType: 'html',
	   			success: f_refrescaTriaUnProducte
	   		});    		
    	} else if ($(this).hasClass('eti-activa')) {
	    	if ($(this).hasClass('js-locked')) {
	        	$(this).removeClass('js-locked');
	    		f_events_TriaSubTipusProductes();
	    	} else {
	    		if (!$('.eti-tipus-act').hasClass('.js-locked')) {
	            	$('.eti-tipus').off('mouseenter');
	            	$('.eti-tipus-act').addClass('js-locked');    			
	    		}
	    		$('.eti-subtipus').off('mouseenter');
	        	$(this).addClass('js-locked');
	    	}
    	} else {
    		$('.eti-subtipus-act').removeClass('eti-activa');
    		$('.eti-subtipus-act').removeClass('eti-subtipus-act');
    		$(this).addClass('eti-activa');
    		$(this).addClass('eti-subtipus-act');
        	$(this).addClass('js-locked');

    		$('#subTipusProdAct').val($(this).data("subtipusprod"));
    		$('#familiaProdAct').val("0");
    		$('#varietatProdAct').val("0");

    		 var dataForm = $('#triaForm').serialize();
    		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
    		
    		 $.ajax({
    			 url: contextBaseUrl + "/cercarFamiliesProd",
    			 data: dataForm,
    			 dataType: 'html',
    			 success: f_refrescaTriaFamilia
    		 });    		
    	}
	});
	
//	f_events_TriaFamiliaProductes();
}

function f_events_TriaFamiliaProductes() {
	$('.eti-familia').mouseenter(function() {
		 $('.eti-familia-act').removeClass('eti-activa');
		 $('.eti-familia-act').removeClass('eti-familia-act');
		$(this).addClass('eti-activa');
		$(this).addClass('eti-familia-act');

		$('#familiaProdAct').val($(this).data("familiaprod"));
		$('#varietatProdAct').val("0");

		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarVarietatsProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaVarietat
		 });
	});

	$('.eti-familia').click(function() {
		if ($(this).hasClass("js-nou")) {
			if (!$("#afegirFamilia").hasClass("d-none")) {
		       	$('.eti-tipus').off('mouseenter');
		       	$('.eti-tipus').off('click');
		       	$('.eti-tipus-act').addClass('js-locked');    			
		
		       	$('.eti-subtipus').off('mouseenter');
		       	$('.eti-subtipus').off('click');
		        $('.eti-subtipus-act').addClass('js-locked');    			
		
		    	$('.eti-familia').off('mouseenter');
		    	$('.eti-familia').off('click');
		
				$("#afegirFamilia").addClass("d-none");
				$(this).find("#divNouFamilia").removeClass("d-none");
			} else {
				$("#divNouFamilia").addClass("d-none");
				$("#afegirFamilia").removeClass("d-none");			
			}
		} else if ($(this).hasClass('js-triaTots')) {
    		$('#familiaProdAct').val("0");
    		$('#varietatProdAct').val("0");

	   		var dataForm = $('#triaForm').serialize();
	   		var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	   		
	   		$.ajax({
	   			url: contextBaseUrl + "/cercarProductes",
	   			data: dataForm,
	   			dataType: 'html',
	   			success: f_refrescaTriaUnProducte
	   		});    		
    	} else if ($(this).hasClass('eti-activa')) {
	    	if ($(this).hasClass('js-locked')) {
	        	$(this).removeClass('js-locked');
	        	f_events_TriaFamiliaProductes();
	    	} else {
	    		if (!$('.eti-tipus-act').hasClass('.js-locked')) {
	            	$('.eti-tipus').off('mouseenter');
	            	$('.eti-tipus-act').addClass('js-locked');    			
	    		}
	    		if (!$('.eti-subtipus-act').hasClass('.js-locked')) {
	            	$('.eti-subtipus').off('mouseenter');
	            	$('.eti-subtipus-act').addClass('js-locked');    			
	    		}
	        	$('.eti-familia').off('mouseenter');
	        	$(this).addClass('js-locked');
	    	}
    	} else {
	   		 $('.eti-familia-act').removeClass('eti-activa');
			 $('.eti-familia-act').removeClass('eti-familia-act');
			 $(this).addClass('eti-activa');
			 $(this).addClass('eti-familia-act');
	        	$(this).addClass('js-locked');

			 $('#familiaProdAct').val($(this).data("familiaprod"));
			 $('#varietatProdAct').val("0");
	
			 var dataForm = $('#triaForm').serialize();
			 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
			
			 $.ajax({
				 url: contextBaseUrl + "/cercarVarietatsProd",
				 data: dataForm,
				 dataType: 'html',
				 success: f_refrescaTriaVarietat
			 });    		
    	}
	});
	
	$('#btnDesarFamilia').click(function() {
		if ($('#nouFamilia').val() == "") {
			
		} else {
			$('#familiaProdDesc').val($('#nouFamilia').val());
	
			var dataForm = $('#triaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
			
			$.ajax({
				 url: contextBaseUrl + "/afegirFamilia",
				 data: dataForm,
				 dataType: 'html',
				 success: f_refrescaTriaFamilia
			});
		}
	});

	$('#btnCancelFamilia').click(function(event ) {
		f_events_TriaTipusProductes();
		f_events_TriaSubTipusProductes();
		f_events_TriaFamiliaProductes();
	});
}

function f_events_TriaVarietatProductes() {
	$('.eti-varietat').mouseenter(function() {
		$('.eti-varietat-act').removeClass('eti-activa');
		$('.eti-varietat-act').removeClass('eti-varietat-act');
		$(this).addClass('eti-activa');
		$(this).addClass('eti-varietat-act');
		
		if ($('#origen').val() == "compres") 
			f_refrescaTriaItem();
	});

	$('.eti-varietat').unbind('click.tria').bind('click.tria', function() {
		if ($(this).hasClass("js-nou")) {
			if (!$("#afegirVarietat").hasClass("d-none")) {
		       	$('.eti-tipus').off('mouseenter');
		       	$('.eti-tipus').off('click');
		       	$('.eti-tipus-act').addClass('js-locked');    			
		
		       	$('.eti-subtipus').off('mouseenter');
		       	$('.eti-subtipus').off('click');
		        $('.eti-subtipus-act').addClass('js-locked');    			
		
		    	$('.eti-familia').off('mouseenter');
		    	$('.eti-familia').off('click');
		    	$(this).addClass('js-locked');
		
				$('.eti-varietat').off('mouseenter');
				$('.eti-varietat').off('click');
		
				$("#afegirVarietat").addClass("d-none");
				$(this).find("#divNouVarietat").removeClass("d-none");
			} else {
				$("#divNouVarietat").addClass("d-none");
				$("#afegirVarietat").removeClass("d-none");			
			}
		} else if ($(this).hasClass('js-triaTots')) {
//			$('#subTipusProdAct').val("0");
//			$('#familiaProdAct').val("0");
			$('#varietatProdAct').val("0");

	   		var dataForm = $('#triaForm').serialize();
	   		var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	   		
	   		$.ajax({
	   			url: contextBaseUrl + "/cercarProductes",
	   			data: dataForm,
	   			dataType: 'html',
	   			success: f_refrescaTriaUnProducte
	   		});    		
		} else{
			$('#varietatProdAct').val($(this).data("varietatprod"));

			 var dataForm = $('#triaForm').serialize();
			 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
			
			 $.ajax({
				 url: contextBaseUrl + "/cercarProductes",
				 data: dataForm,
				 dataType: 'html',
				 success: f_refrescaTriaUnProducte
			 });

		}
	});

	$('#btnAfegirVarietat').click(function() {
		if ($('#nouVarietat').val() == "") {
			
		} else {
			$('#descrpVarietat').val($('#nouVarietat').val());
	
			var dataForm = $('#triaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
			
			$.ajax({
				 url: contextBaseUrl + "/afegirVarietat",
				 data: dataForm,
				 dataType: 'html',
				 success: f_refrescaTriaVarietat
			});
		}
	});

	$('#btnCancelVarietat').click(function(event ) {
		f_events_TriaTipusProductes();
		f_events_TriaSubTipusProductes();
		f_events_TriaFamiliaProductes();
		f_events_TriaVarietatProductes();
	});

}

function f_refrescaEstadProductes(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divTriaEstad').html();
    	var actual = $("#divTriaEstad");
    	actual.html(nou);   
    
    	$("#divDades").addClass('d-none');
    	$("#divTriaEstad").removeClass('d-none');
	
		f_events_EstadProductes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_events_EstadProductes() {
	$('#entraDiesEstadistiques').change(function(event ) {
		$('#diesEstadistiques').val($('#entraDiesEstadistiques').val());
		f_cercarEstadProductes();
	});
}

function f_events_TriaEnvasMidaMarcaProductes() {
	
	f_eventsMouseEnvas();

	$('.eti-envas').click(function() {
		if ($('#envasAct').val() == $(this).text()) {
			$('#envasAct').val("");
			$(this).removeClass('eti-activa');
			f_eventsMouseEnvas();
		} else {
			$('.eti-envas').off('mouseenter');
			$('.eti-envas').off('mouseleave');
			$('.eti-envas').removeClass('eti-activa');
			$(this).addClass('eti-activa');
			
			$('#envasAct').val($(this).text());
		}

		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarProductesTot",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesTot
		 });
	});
	
	f_eventsMouseMida();

	$('.eti-mida').click(function() {
		if ($('#midaAct').val() == $(this).text()) {
			$('#midaAct').val("");
			$(this).removeClass('eti-activa');
			f_eventsMouseMida();
		} else {
			$('.eti-mida').off('mouseenter');
			$('.eti-mida').off('mouseleave');
			$('.eti-mida g').removeClass('eti-activa');
			$(this).addClass('eti-activa');
			
			$('#midaAct').val($(this).text());
		}

		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarProductesTot",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesTot
		 });
	});
	
	f_eventsMouseMarca();

	$('.eti-marca').click(function() {
		if ($('#marcaAct').val() == $(this).text()) {
			$('#marcaAct').val("");
			$(this).removeClass('eti-activa');
			f_eventsMouseMarca();
		} else {
			$('.eti-marca').off('mouseenter');
			$('.eti-marca').off('mouseleave');
			$('.eti-marca').removeClass('eti-activa');
			$(this).addClass('eti-activa');
			
			$('#marcaAct').val($(this).text());
		}

		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarProductesTot",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesTot
		 });
	});

	$('.eti-model').click(function() {
		if ($('#modelAct').val() == $(this).text()) {
			$('#modelAct').val("");
			$(this).removeClass('eti-activa');
			f_eventsMouseModel();
		} else {
			$('.eti-model').off('mouseenter');
			$('.eti-model').off('mouseleave');
			$('.eti-model').removeClass('eti-activa');
			$(this).addClass('eti-activa');
			
			$('#modelAct').val($(this).text());
		}

		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarProductesTot",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesTot
		 });
	});
}

function f_eventsLlistaProductes() {
	$('.row-producte').mouseenter(function() {
		$('.row-producte').removeClass('fila-actual');
		$(this).find('.btnsProducte').removeClass('d-none');
		$(this).addClass('fila-actual');
	});

	$('.row-producte').mouseleave(function() {
		$(this).find('.btnsProducte').addClass('d-none');
		$(this).removeClass('fila-actual');
	});

	$('.row-producte').click(function() {
		if (($('#accio').val() != 'modificat') && ($('#mostrarBotoEditar').val() == 'true')) {
			$('#codiSelected').val($(this).data("codi"));
			
			$('.row-producte').removeClass('fila-editar');
			$(this).addClass('fila-editar');
	
			var dataForm = $('#triaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
			
			 $.ajax({
				 url: contextBaseUrl + "/editar",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: refrescaFitxa
			 });
		} else if (($('#accio').val() != 'triarItemCompra')) {
			if ($(this).hasClass('fila-editar')) {
				$('#codiProdItem').val(0);
				
				$('.row-producte').removeClass('fila-editar');
			} else {
				$('#codiProdItem').val($(this).data("codi"));
			
				$('.row-producte').removeClass('fila-editar');
				$(this).addClass('fila-editar');
			}
			if ($('#origen').val() == "compres") 
				f_refrescaTriaItem();
		}
	});

	$('.js-btnEditarProducte').click(function() {
		$(this).closest('.row-producte').click();
	});

	$('.js-btnAfegirProducteTria').click(function() {
		$('#filaAfegirProducte').removeClass('d-none');
		
    	$(".js-btnAfegirProducteTria").addClass('d-none');
    	$(".js-btnSelectProducteTria").removeClass('d-none');
    	
		$('#codiProdSel').val($(this).closest('.row-producte').data("codi"));
		$('#nomProdSel').text($(this).closest('.row-producte').data("nomcomplet"));
		
		 var dataForm = $('#mostrarProductesForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
	
		 $.ajax({
			 url: contextBaseUrl + "/cercarUltimPreuProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaPreuNouProducte
		 });
	});

	$('.js-btnSelectProducteTria').click(function() {
		$('#codiProdSel').val($(this).closest('.row-producte').data("codi"));
		$('#nomProdSel').text($(this).closest('.row-producte').data("nomcomplet"));
		
		var dataForm = $('#mostrarProductesForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
	
		$.ajax({
			url: contextBaseUrl + "/cercarUltimPreuProd",
			data: dataForm,
			dataType: 'html',
			success: f_refrescaPreuNouProducte
		});
	});
	
	$('.js-btnSelectProducteOpTria').click(function() {
		$('#editarProdOpCodiProd').val($(this).closest('.row-producte').data("codi"));
		$('#editarProdOpNomProd').text($(this).closest('.row-producte').data("nomcomplet"));
		
//		var dataForm = $('#mostrarProductesForm').serialize();
//		var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
//	
//		$.ajax({
//			url: contextBaseUrl + "/cercarUltimPreuProd",
//			data: dataForm,
//			dataType: 'html',
//			success: f_refrescaPreuNouProducte
//		});
	});
}

function f_eventsMouseEnvas() {
	$('.eti-envas').mouseenter(function() {
		$('.eti-envas').removeClass('eti-activa');
		$(this).addClass('eti-activa');
	});

	$('.eti-envas').mouseleave(function() {
		$(this).removeClass('eti-activa');
	});
}

function f_eventsMouseMida() {
	$('.eti-mida').mouseenter(function() {
		$('.eti-mida').removeClass('eti-activa');
		$(this).addClass('eti-activa');
	});

	$('.eti-mida').mouseleave(function() {
		$(this).removeClass('eti-activa');
	});
}

function f_eventsMouseMarca() {
	$('.eti-marca').mouseenter(function() {
		$('.eti-marca').removeClass('eti-activa');
		$(this).addClass('eti-activa');
	});

	$('.eti-marca').mouseleave(function() {
		$(this).removeClass('eti-activa');
	});
}

function f_eventsMouseModel() {
	$('.eti-model').mouseenter(function() {
		$('.eti-model').removeClass('eti-activa');
		$(this).addClass('eti-activa');
	});

	$('.eti-model').mouseleave(function() {
		$(this).removeClass('eti-activa');
	});
}

function refrescaFitxa(data, status) { 
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divFitxa').html();
    	var fitxaActual = $("#divFitxa");
    	fitxaActual.html(novaFitxa);  
    	var actual = $("#accordionOperacions");
    	actual.html("");   
    	$("body").addClass("loading");    	
    	
		var dataForm = $('#triaForm').serialize();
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
//    	var nou = $(data).find('#divOperacions').html();
//    	var actual = $("#divOperacions");
    	var nou = $(data).find('#accordionOperacions').html();
    	var actual = $("#accordionOperacions");
    	actual.html(nou);   
    	if ($(data).find('#teOperacions').val() == "false") 	
    		$('#btnEliminar').prop("disabled", false);
    	$("body").removeClass("loading");
    	
    	f_eventsFitxa();
    	// El trec de moment. Mirar origen per poder-lo posar
    	// f_eventsTaulaOperacionsProducte();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function retornEliminar(data, status) { 
    if (status == 'success'){
    	$('#codiSelected').val(0);
        
        retornDesar(data, status);
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_tracta_modificat () {
	if ($('#accio').val() != "modificar") {
		$('#btnAfegir').removeClass('d-flex').addClass('d-none');
		$('#btnDesar').removeClass('d-none').addClass('d-flex');		
		$('#btnCancel').removeClass('d-none').addClass('d-flex');		
		
		$('#accio').val("modificar");
	}	
}

function retornDesar(data, status) {
    if (status == 'success'){	
		var nou = $(data).find('#nomComplet').html();
		var actual = $("#nomComplet");
		actual.html(nou);   
		
		$('#btnDesar').removeClass('d-flex').addClass('d-none');		
		$('#btnCancel').removeClass('d-flex').addClass('d-none');		
		$('#btnAfegir').removeClass('d-none').addClass('d-flex');
		
		$('#accio').val("editar");
    	$('#accioTria').val("refrescarFiltres");
	//	refrescaFitxa(data, status);
		
		f_retornDesarProducte();
    	
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_retornDesarProducte(data, status) {
	 var dataForm = $('#triaForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	
	 $.ajax({
		 url: contextBaseUrl + "/cercarProductesTot",
		 data: dataForm,
		 dataType: 'html',
		 success: f_refrescaProductesTot
	 });
}

function f_retornCancelOperacio(data, status) {
	 var dataForm = $('#fitxaForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
	
	 $.ajax({
		 url: contextBaseUrl + "/cercarProductesTot",
		 data: dataForm,
		 dataType: 'html',
		 success: f_refrescaTriaMain
	 });
}

function f_refrescaTriaMain(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#triaForm').parent().html();
    	var actual = $("#divTriaMain");
    	actual.html(nou); 
    }
}

function f_refrescaProductesTot(data, status) {
    if (status == 'success'){
    	if ($('#accioTria').val() == "refrescarFiltres") {
	    	var nou = $(data).find('#divFiltresProductes').html();
	    	var actual = $("#divFiltresProductes");
	    	actual.html(nou); 
	    	
	    	f_events_TriaEnvasMidaMarcaProductes();	    	
	    	$('#accioTria').val("cercar");
    	}
		if ($('#origen').val() == "compres") 
			f_refrescaTriaItem();

    	var nou2 = $(data).find('#divLlistaProductes').html();
    	var actual2 = $("#divLlistaProductes");
    	actual2.html(nou2);   
		
    	f_events_TriarUnProducte();
    	f_eventsLlistaProductes();
    	
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaTriaUnProducte(data, status) {
    if (status == 'success'){
    	$("#divTriaTipusProducte").addClass('d-none');
    	$("#divTriaUnProducte").removeClass('d-none');
    	var nou = $(data).find('#divTriaUnProducte').html();
    	var actual = $("#divTriaUnProducte");
    	actual.html(nou);   
		
		$('#divCartaProductes').addClass("d-none");
		$('#divTriaProductes').removeClass("d-none");
		
    	f_events_TriaEnvasMidaMarcaProductes();
    	f_events_TriarUnProducte();
    	f_eventsLlistaProductes();

    	var codiSel = $(data).find('#codiSelected').val();
    	$("#codiSelected").val(codiSel);

		if ($('#mostrarBotoEditar').val() == 'true') {
			var dataForm = $('#triaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
			
			 $.ajax({
				 url: contextBaseUrl + "/editar",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: refrescaFitxa
			 });
		} 
			if ($("#vista").val() == "Estadistiques") {
				f_cercarEstadProductes();

			}		
    	
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_cercarEstadProductes() {
			var dataForm = $('#triaForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
				 $.ajax({
					 url: contextBaseUrl + "/cercarEstadProductes",
					 data: dataForm,
					 dataType: 'html',
					 success: f_refrescaEstadProductes
				 });
}
