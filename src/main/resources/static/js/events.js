$(document).ready(function(){   
	if (typeof window.scriptTractarOperacions == 'undefined') {
		$.getScript('js/tractarOperacions.js', function() {
			f_eventsTaulaOperacions();
		});
	}
	if (typeof window.scriptTractarProductes == 'undefined') {
		$.getScript('js/tractarProductes.js', function() {
			f_events_TriaTipusProductes();
		});
	}	

	  $('#daterange').daterangepicker({
		    "showDropdowns": true,
		    "autoApply": true,
		    ranges: {
		        'Today': [moment(), moment()],
		        'Yesterday': [moment().subtract(1, 'days'), moment().subtract(1, 'days')],
		        'Last 7 Days': [moment().subtract(6, 'days'), moment()],
		        'Last 30 Days': [moment().subtract(29, 'days'), moment()],
		        'This Month': [moment().startOf('month'), moment().endOf('month')],
		        'Last Month': [moment().subtract(1, 'month').startOf('month'), moment().subtract(1, 'month').endOf('month')]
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
		    "expanded": true,
		    "startDate":  moment().subtract(30, 'days'),
		    "endDate":  moment()
		}, function(start, end, label) {
			  $('#eventsForm #dataIni').val(start.format('DD/MM/YYYY'));
			  $('#eventsForm #dataFi').val(end.format('DD/MM/YYYY'));
			  $('#eventsForm #dataIniTxt').text(start.format('DD MMM YYYY'));
			  $('#eventsForm #dataFiTxt').text(end.format('DD MMM YYYY'));

			  $('#filtreForm #dataIni').val(start.format('DD/MM/YYYY'));
			  $('#filtreForm #dataFi').val(end.format('DD/MM/YYYY'));
			  $('#filtreForm #dataIniTxt').text(start.format('DD MMM YYYY'));
			  $('#filtreForm #dataFiTxt').text(end.format('DD MMM YYYY'));

//		    var title = start.format('DD MMM YYYY') + ' – ' + end.format('DD MMM YYYY');
//		    $('#daterangeTxt').html(title);
			  f_cercaEvents();
		});
	
	f_events_Events();
	
    $("#modalEditarEvent").draggable({
        handle: ".modal-header"
    }); 
    
    $("#btnAfegirEvent").off("click").on("click", 
		function() {
			var codiEvent = $(this).parent().data("codievent");
			$('#codiEventSelected').val(codiEvent);
			var dataForm = $('#eventsForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			$.ajax({
				url: contextBaseUrl + "/afegeixEvent",
				data: dataForm,
				dataType: 'html',
				cache: false ,
				success: f_refrescaModalEditarEvent
			});	
	});	
});

function f_events_Events() {
	f_botons_Events();
	
	$("#btnCercarMenysEvents").off("click").on("click", 
		function() {
			$("#accio").val("cercaMenysEvents");
			
			var dataForm = $('#eventsForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			$.ajax({
				 url: contextBaseUrl + "/cercaEvents",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: f_refrescaEvents
			});
		});
	
	$("#btnCercarMesEvents").off("click").on("click", 
		function() {
			$("#accio").val("cercaMesEvents");
			
			var dataForm = $('#eventsForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			$.ajax({
				 url: contextBaseUrl + "/cercaEvents",
				 data: dataForm,
				 dataType: 'html',
				 cache: false ,
				 success: f_refrescaEvents
			});
		});

	$(".event .js-header").off("click").on("click", 
			function() {
				$(this).parent().toggleClass('js-event-obert');
				if ($(this).parent().hasClass('js-event-obert')) {
					$('#codiEventSelected').val($(this).parent().data("codievent"));
					
					 var dataForm = $('#eventsForm').serialize();
					 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
					
					 $.ajax({
						 url: contextBaseUrl + "/cercaOperacions",
						 data: dataForm,
						 dataType: 'html',
						 cache: false ,
						 success: f_refrescaOperacionsEvent
					 });	
				}
			});

	$(".event").off("mouseenter").on("mouseenter",
		function() {
		$(this).addClass("selected");

		$(this).find('.js-replaceBotonsEvent').addClass('d-none').removeClass('d-flex');
		$(this).find('.btnsEvent').removeClass('d-none');

//			$(this).css('color', $(this).data("lletra"));
//			$(this).css('background', $(this).data("fons"));
		
//			if (!$(this).hasClass('card')) {
//				$(this).toggleClass('js-event-obert');
//				
//				if ($(this).hasClass('js-mes')) 		$("#accio").val("cercaMesEvents");
//				else if ($(this).hasClass('js-menys'))	$("#accio").val("cercaMenysEvents");
//				
//				var dataForm = $('#eventsForm').serialize();
//				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
//				
//				$.ajax({
//					 url: contextBaseUrl + "/cercaEvents",
//					 data: dataForm,
//					 dataType: 'html',
//					 cache: false ,
//					 success: f_refrescaEvents
//				});
//			}
		});
	$(".event").off("mouseleave").on("mouseleave",
		function() {
			$(this).removeClass("selected");
			$(this).find('.btnsEvent').addClass('d-none');
			$(this).find('.js-replaceBotonsEvent').addClass('d-flex').removeClass('d-none');

//			if (!$(this).hasClass('js-event-obert')) {
//				var backgroundLight = $(this).data("fonssel");
//				$(this).css('background ', backgroundLight);
//			}
		});
	
	$('.fila-operacio').mouseover(function() {
		$(this).find('.js-replaceBotons').addClass('d-none').removeClass('d-flex');
		$(this).find('.btnsOperacio').removeClass('d-none');
		$(this).find('.js-btnCobrarOperacio').removeClass('d-none');
		$(this).addClass('fila-actual');
	});
	
	$('.fila-operacio').mouseout(function() {
		$(this).find('.js-btnCobrarOperacio').addClass('d-none');
		$(this).find('.btnsOperacio').addClass('d-none');
		$(this).find('.js-replaceBotons').addClass('d-flex').removeClass('d-none');
		$(this).removeClass('fila-actual');
	});
	
}

function f_botons_Events() {
	$(".js-btnEditarEvent").off("click").on("click", 
			function() {
				$("#accio").val("editaEvent");
				$('#codiEventSelected').val($(this).parent().data("codievent"));

				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/editaEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_refrescaModalEditarEvent
				});	
	});	

	$(".js-btnCopiarEvent").off("click").on("click", 
			function() {
				$("#accio").val("copiaEvent");
				$('#codiEventSelected').val($(this).parent().data("codievent"));

				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/copiaEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_refrescaModalEditarEvent
				});	
	});	

	$(".js-btnCopiarTotEvent").off("click").on("click", 
			function() {
				$("#accio").val("copiaEventAmbOperacions");
				$('#codiEventSelected').val($(this).parent().data("codievent"));

				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/copiaEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_refrescaModalEditarEvent
				});	
	});	

	$(".js-btnEliminarEvent").off("click").on("click", 
			function() {
				var codiEvent = $(this).parent().data("codievent");
				$('#codiEventSelected').val(codiEvent);
				if ($('#divOperacionsEvent' + codiEvent).find('.js-operacionsEvent').data("teoperacions")) {
					$("#accio").val("eliminaEvent");

					var dataForm = $('#eventsForm').serialize();
					var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
					
					$.ajax({
						url: contextBaseUrl + "/editaEvent",
						data: dataForm,
						dataType: 'html',
						cache: false ,
						success: f_mostraModalEliminar
					});						
				} else {
					// Si no té Operacions eliminem l'Event directament
					$("#accio").val("eliminaEvent");

					var dataForm = $('#eventsForm').serialize();
					var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
					
					$.ajax({
						url: contextBaseUrl + "/eliminaEvent",
						data: dataForm,
						dataType: 'html',
						cache: false ,
						success: f_cercaEvents
					});	
				}

	});	

	$(".js-btnAfegirOperacioEvent").off("click").on("click", 
			function() {
				$('#accioOperacions').val("afegir");
				$('#codiEventOperacions').val($(this).parent().data("codievent"));
//				$('#idCompteActual').val($(this).data("idcompte"));
//				$('#idCompte').val($(this).data("idcompte"));
				
				 var dataForm = $('#operacionsForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";

				 $.ajax({
					 url: contextBaseUrl + "/afegir",
					 data: dataForm,
					 dataType: 'html',
					 cache: false ,
					 success: f_mostraModalEditarOperacio
				 });
	});	

	$(".js-btnLinkOperacions").off("click").on("click", 
			function(event) {
				event.stopPropagation();
				if ($(this).closest('.event').hasClass('js-event-obert')) 
					$(this).closest('.event').toggleClass('js-event-obert');
                       				$("#accio").val("cercaLinkOperacions");
				$('#codiEventSelected').val($(this).parent().data("codievent"));
				$('#dataIniLink').val($(this).parent().data("dataini"));
				$('#dataFiLink').val($(this).parent().data("datafi"));

				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/cercaLinkOperacionsPerEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_refrescaOperacionsPerLink
				});	
	});	

	$(".js-btnMenysLinkOperacions").off("click").on("click", 
			function() {
				$(this).addClass('js-botoClicked');
				$("#accio").val("cercaMenysLinkOperacions");
				$('#codiEventSelected').val($(this).parent().data("codievent"));
				$('#dataIniLink').val($(this).data("dataini"));

				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/cercaLinkOperacionsPerEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_refrescaOperacionsPerLink
				});	
	});	
	
	$(".js-btnMesLinkOperacions").off("click").on("click", 
			function() {
				$(this).addClass('js-botoClicked');
				$("#accio").val("cercaMesLinkOperacions");
				$('#codiEventSelected').val($(this).parent().data("codievent"));
				$('#dataFiLink').val($(this).data("datafi"));

				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/cercaLinkOperacionsPerEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_refrescaOperacionsPerLink
				});	
	});	
	
	$(".js-btnTancarLinkOperacions").off("click").on("click", 
			function() {
				var codiEvent = $(this).data("codievent");
				$('#divLinkOperacionsEvent' + codiEvent).slideUp("slow");
	});	

}

function f_events_OperacionsLink() {
	$('.filaOperacioEvent').mouseover(function() {
		$(this).addClass('fila-actual');
	});
	
	$('.filaOperacioEvent').mouseout(function() {
		$(this).removeClass('fila-actual');
	});
	
	$(".divOperacionsPerLink .js-filaOperacio").off("click").on("click", 
			function() {
				$('#codiEventSelected').val($(this).closest('.event').data("codievent"));
				$('#codiOpEventSelected').val($(this).data("codiop"));
				
				 var dataForm = $('#eventsForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				 $.ajax({
					 url: contextBaseUrl + "/linkOperacio",
					 data: dataForm,
					 dataType: 'html',
					 cache: false ,
					 success: f_refrescaPostLink
				 });	
			});
}

function f_events_Operacions() {
	
    f_eventsTaulaOperacions();
	
	$('.filaOperacioEvent').mouseover(function() {
		$(this).find('.divDia').addClass('d-none').removeClass('d-flex');
		$(this).find('.btnsOperacio').addClass('d-flex').removeClass('d-none');		
		$(this).addClass('fila-actual');
	});
	
	
	$('.filaOperacioEvent').mouseout(function() {
		$(this).find('.divDia').removeClass('d-none').addClass('d-flex');
		$(this).find('.btnsOperacio').addClass('d-none').removeClass('d-flex');
		$(this).removeClass('fila-actual');
	});
	
	$(".js-btnLinkOperacioEvent").off("click").on("click", 
			function() {
				$('#codiEventSelected').val($(this).closest('.event').data("codievent"));
				$('#codiOpEventSelected').val($(this).parent().data("codiop"));
				
				 var dataForm = $('#eventsForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				 $.ajax({
					 url: contextBaseUrl + "/linkOperacio",
					 data: dataForm,
					 dataType: 'html',
					 cache: false ,
					 success: f_refrescaPostLink
				 });	
			});

	$(".js-btnUnlinkOperacioEvent").off("click").on("click", 
			function() {
				$('#codiEventSelected').val($(this).closest('.event').data("codievent"));
				$('#codiOpEventSelected').val($(this).parent().data("codiop"));
				
				 var dataForm = $('#eventsForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				 $.ajax({
					 url: contextBaseUrl + "/unlinkOperacio",
					 data: dataForm,
					 dataType: 'html',
					 cache: false ,
					 success: f_refrescaOperacionsEvent
				 });	
			});
	
	$(".js-btnCopiarOperacioLinkEvent").off("click").on("click", 
			function() {
		$('#codiEventSelected').val($(this).closest('.event').data("codievent"));
		$('#codiOpEventSelected').val($(this).parent().data("codiop"));
		$('#accio').val("copiarOperacioLinkEvent");
		
		 var dataForm = $('#eventsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/copiarOperacioLinkEvent",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaPostLink
		 });	
	});

	$(".js-btnCopiarTotOperacioLinkEvent").off("click").on("click", 
			function() {
		$('#codiEventSelected').val($(this).closest('.event').data("codievent"));
		$('#codiOpEventSelected').val($(this).parent().data("codiop"));
		$('#accio').val("copiarTotOperacioLinkEvent");
		
		 var dataForm = $('#eventsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/copiarOperacioLinkEvent",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaPostLink
		 });	
	});

}

function f_events_modalEditarEvent() {
	$('#eventdatetimepicker1').datetimepicker({
//		  format: "ddd DD/MM/YY HH:mm",
		format: "DD/MM/YYYY    HH:mm",
		locale: 'ca',
		sideBySide: true,
		icons: {
			time: "far fa-clock"
        }
	});
	  
	$('#eventdatetimepicker2').datetimepicker({
//		  format: "HH:mm",
		format: 'DD/MM/YYYY    HH:mm',
		locale: 'ca',
		sideBySide: true,
		icons: {
			time: "far fa-clock"
      }
	});
	  
	$('.custom-select').selectpicker();
	
	f_events_llocs();
	
	$("#btnDesarEvent").off("click").on("click", 
			function() {
				$('#modalEditarEvent').modal('hide'); 
				
				 var dataForm = $('#eventForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				 $.ajax({
					 url: contextBaseUrl + "/desaEvent",
					 data: dataForm,
					 dataType: 'html',
					 cache: false ,
					 success: f_cercaEvents
				 });	
	});
	
	$("#btnEliminarTot").off("click").on("click", 
			function() {
				$("#accio").val("eliminaTotEvent");
				$('#codiEventSelected').val($(this).parent().data("codievent"));
		
				$('#modalEditarEvent').modal('hide');
				
				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/eliminaEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_cercaEvents
				});	
	});
	
	$("#btnEliminarEvent").off("click").on("click", 
			function() {
				$("#accio").val("eliminaNomesEvent");
				$('#codiEventSelected').val($(this).parent().data("codievent"));
				
				$('#modalEditarEvent').modal('hide');
		
				var dataForm = $('#eventsForm').serialize();
				var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				$.ajax({
					url: contextBaseUrl + "/eliminaEvent",
					data: dataForm,
					dataType: 'html',
					cache: false ,
					success: f_cercaEvents
				});	
	});	
	
	f_events_Contactes();
	
}

function f_events_llocs() {
	$('#tipusLloc').on('changed.bs.select', function (e, clickedIndex, isSelected, previousValue) {
		 var dataForm = $('#eventForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/canviTipusLloc",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaLlocsEvents
		 });
	});
	
	$("#btnLloc2Location").off("click").on("click", 
			function() {
			$('#location').val($('#llocNom').val() + ". " + $('#llocDireccio').val() + ". " + $('#llocCodipostal').val() + ". " + $('#llocNomCiutat').val() + ". " + $('#llocNomPais').val() + ". ");
	});
	
	$("#btnLocation2Lloc").off("click").on("click", 
			function() {
				 var dataForm = $('#eventForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				
				 $.ajax({
					 url: contextBaseUrl + "/location2Lloc",
					 data: dataForm,
					 dataType: 'html',
					 success: f_refrescaLocation
				 });
	});
}

function f_events_Contactes() {
	$('#btnAfegirContacte').click(function() {
		$('#filaAfegirContacte').removeClass("d-none").addClass("d-flex");
	});
	$('#btnDesarContacte').click(function() {

		var dataForm = $('#eventForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegirContacte",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaContactes
		 });	
		
	});
	
	$('.contacte').mouseover(function() {
		$(this).find('.btnEliminarContacte').removeClass('d-none');
		$(this).addClass('contacte-act');
	});
	
	$('.contacte').mouseout(function() {
		$(this).find('.btnEliminarContacte').addClass('d-none');
		$(this).removeClass('contacte-act');
	});
	
	
	$('#btnCancelContacte').click(function() {
		$('#filaAfegirContacte').removeClass("d-flex").addClass("d-none");
		$('#contacteSel').val("0");
	});

	$('.btnEliminarContacte').click(function() {
		$('#personaSel').val($(this).data("codipersoevent"));
		
		 var dataForm = $('#eventForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminarContacte",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaContactes
		 });	
		
	});
}

function f_cercaEvents(data, status) {
	$("#accio").val("cercaEvents");
	
	var dataForm = $('#eventsForm').serialize();
	var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	$.ajax({
		 url: contextBaseUrl + "/cercaEvents",
		 data: dataForm,
		 dataType: 'html',
		 cache: false ,
		 success: f_refrescaEvents
	});
}

function f_refrescaEvents(data, status) {
    if (status == 'success'){
    	var nousEvents = $(data).find('#divEvents');
    	if ($("#accio").val() == "cercaMenysEvents") {
        	$("#dataIni").val($(data).find('#dataIni').val());
        	$("#divMenysEvents").replaceWith(nousEvents.html());
    	} else if ($("#accio").val() == "cercaMesEvents") {
        	$("#dataFi").val($(data).find('#dataFi').val());
        	$("#divMesEvents").replaceWith(nousEvents.html());
    	} else if ($("#accio").val() == "cercaEvents") {
        	$("#divEvents").html(nousEvents.html());
    	} 
    	f_events_Events();
//    	$("#dataIni").val($(data).find('#dataIni').val());
//    	var nou = $(data).find('#divEvents').html();
//    	var actual = $("#divMesEvents");
//    	actual.html(nou);  
    	
//    	f_events_Operacions();
    }
}

function f_refrescaLlocsEvents(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#codiLloc').html();
    	var actual = $("#codiLloc");
    	actual.html(nou);       	
    	$('#codiLloc').selectpicker('refresh');
    	
//    	f_events_llocs();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaLocation(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#llocGroup').html();
    	$("#llocGroup").html(nou);
    	$("#locationGroup").html($(data).find('#locationGroup').html());
    	$('#codiLloc').selectpicker('refresh');
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaContactes(data, status) {
    if (status == 'success'){
    	if ($("#codiEventActual").val() == "")
    		$("#codiEventActual").val($(data).find('#codiEventActual').val());
    	var nou = $(data).find('#divContactes').html();
    	var actual = $("#divContactes");
    	actual.html(nou);
    	
    	f_events_Contactes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaOperacionsPerLink(data, status) {
    if (status == 'success'){
		if ($("#accio").val() == "cercaLinkOperacions") {
	    	var nou = $(data).find('#divTaulaOperacions').html();
	    	$('#operacionsPerLinkEvent'+$('#codiEventSelected').val()).html(nou);
			$('#divLinkOperacionsEvent' + $('#codiEventSelected').val()).slideDown("slow");
    	} else {
        	var nou = $(data).find('.bodyTaulaOperacions').html();
        	var boto = $('.js-botoClicked');
    		if ($("#accio").val() == "cercaMenysLinkOperacions") {
	    		boto.data("dataini",$(data).find('#dataIni').val());
	        	$(".divMenysOperacionsEvent" + $('#codiEventSelected').val()).replaceWith(nou);
	    	} else if ($("#accio").val() == "cercaMesLinkOperacions") {
	    		boto.data("datafi",$(data).find('#dataFi').val());
	        	$(".divMesOperacionsEvent" + $('#codiEventSelected').val()).replaceWith(nou);
	    	} 
    		boto.removeClass('js-botoClicked');
    	}
		f_events_OperacionsLink();
    }
}

function f_refrescaPostLink(data, status) {
	f_refrescaOperacionsEvent(data, status);
	$('.fila-events [data-codiop='+$('#codiOpEventSelected').val()+']').addClass("d-none");
	
	$("#accio").val("cercaLinkOperacions");

	var dataForm = $('#eventsForm').serialize();
	var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	$.ajax({
		url: contextBaseUrl + "/cercaLinkOperacionsPerEvent",
		data: dataForm,
		dataType: 'html',
		cache: false ,
		success: f_refrescaOperacionsPerLink
	});	
}

function f_refrescaOperacionsEvent(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divTaulaOperacions').html();
    	var actual = $("#divOperacionsEvent" + $('#codiEventSelected').val());
    	actual.html(nou);  
    	
		 var dataForm = $('#eventsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/refrescaEvent",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaDadesEvent
		 });	
		 
    	f_events_Operacions();
    }
}

function f_refrescaDadesEvent(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#txtImportEvent').text();
    	var actual = $("#txtImportEvent"+$('#codiEventSelected').val()).text(nou);
    }
}

function f_mostraModalEliminar (data, status) {	
	f_refrescaModalEditarEvent (data, status);

	$('#divBotonsDesar').addClass('d-none');
	$('#divBotonsEliminar').removeClass('d-none').addClass('d-flex');	
}

function f_refrescaModalEditarEvent (data, status) {
	if (status == 'success') {
		$('#modalEditarEvent').empty();
		$('#modalEditarEvent').append(data);
		$('#modalEditarEvent').modal('show'); 

		f_events_modalEditarEvent();
	} else {
		alert("Error en modalEditarEvent");
	}
}

function f_retornDesarOperacio (data, status) {
	if (status == 'success') {
//		$('#codiEventSelected').val($(this).parent().data("codievent"));
		f_desbloquejar_pantalla();
		
		 var dataForm = $('#eventsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/cercaOperacions",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaOperacionsEvent
		 });	
	} else {
		alert("Error en f_retornDesarOperacio");
	}
}