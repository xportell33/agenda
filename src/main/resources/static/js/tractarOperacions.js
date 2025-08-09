
var scriptTractarOperacions = true;

function f_eventsTaulaOperacions () {
	
	$('#btnTop').click(function() {
		f_scroll_topTaulaOperacions();
	});
	
	$('#btnBottom').click(function() {
		f_scroll_bottomTaulaOperacions();
	});
	
	$('.js-filaOperacio').dblclick(function() {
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

	$('.js-btnCopiarOperacio').click(function() {
		$('#codiOpSelected').val($(this).closest('.row-fluid').data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/copiar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEditarOperacio
		 });	
		
	});

	$('.js-btnCopiarTotOperacio').click(function() {
		$('#codiOpSelected').val($(this).closest('.row-fluid').data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/copiarTot",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEditarOperacio
		 });	
		
	});
	
	$('.js-btnEliminarOperacio').click(function() {
		$('#codiOpSelected').val($(this).closest('.row-fluid').data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminar",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEliminar
		 });	
		
	});

	$('.js-btnCobrarOperacio').click(function() {
		$('#codiOpSelected').val($(this).closest('.row-fluid').data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/canviarCobrarOperacio",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_retornDesarOperacio
		 });	
		
	});

	$('.js-btnVistOperacio').click(function() {
		$('#codiOpSelected').val($(this).closest('.js-filaOperacio').data("codiop"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/canviarVistOperacio",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_retornDesarOperacio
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

function f_mostraModalEliminar (data, status) {
	f_mostraModalEditarOperacio (data, status);
	
	$('#divBotonsDesar').addClass('d-none');
	$('#divBotonsEliminar').removeClass('d-none');
	$('#divBotonsEliminar').addClass('d-flex');
	
}

function f_mostraModalEditarOperacio (data, status) {
	if (status == 'success') {
		$('#modalEditarOperacio').empty();
		$('#modalEditarOperacio').append(data);
		$('#modalEditarOperacio').modal('show');
		
		f_events_modalOperacions ();
	} else {
		alert("Error en modalEditarOperacio");
	}
}

function f_events_modalOperacions () {
	if (typeof window.scriptTractarProductes == 'undefined') {
		$.getScript('js/tractarProductes.js', function() {
			f_events_TriaTipusProductes();
		});
	}

	  $('#datetimepicker1').datetimepicker({
		  format: "DD/MM/YYYY HH:mm",
		  locale: moment.locale('ca'),
		sideBySide: true,
		  icons: {
              time: "far fa-clock"
          }
	  });
	
	  $('.custom-select').selectpicker();

	  $('.numPad').keyboard({
		  layout : 'custom',
		  customLayout: {
			  'normal' : ['1 2 3 {clear}', '4 5 6 {b}', '7 8 9 {c}', '{sign} 0 {dec} {a}'],
			  'shift'  : ['R O W 1 {shift}', 'R O W 2 {a} {c}']
			},
			   visible: function(e, keyboard, el) {
					      keyboard.$preview[0].select();			
			}
	  });

	  $('.numPad').click(function(event) {
		  var theThing = document.querySelector(".ui-keyboard");
		  var container = document.querySelector("#modalEditarOperacio");
		  
		  var xPosition = event.clientX - container.getBoundingClientRect().left - (theThing.clientWidth / 2);
		  var yPosition = event.clientY - container.getBoundingClientRect().top;
			// in case of a wide border, the boarder-width needs to be considered in the formula above
			theThing.style.left = xPosition + "px";
			theThing.style.top = yPosition + "px";
	  });
	  
	  $('#preuTxt').change(function() {
		  var preuTxt = $('#preuTxt').val();
		  var number = Number(preuTxt.replace(/[^0-9\.-]+/g,""));
		  var preu = parseFloat(preuTxt.replace(/,/g, '.'));
		  
		  $('#preu').val(preu);
	  });

	  $('#iconFactor').click(function() {
		  var nouFactor = $('#factor').val() * (-1);
		  $('#factor').val(nouFactor);
		  
		  if (nouFactor > 0) {
			  $('#iconFactor').html("<i class='icon24 far fa-plus-square'></i>");
		  } else {
			  $('#iconFactor').html("<i class='icon24 far fa-minus-square'></i>");
		  }
	  });

	  $('#iconCobrat').click(function() {
		  if ($('#opCobrat').val() == 'S') {
			  $('#opCobrat').val("N");
			  $('#iconCobrat').html("<i class='icon24 fas fa-times'></i>");
			  $('#iconCobrat').removeClass('boto-ok');
		  } else {
			  $('#opCobrat').val("S");
			  $('#iconCobrat').html("<i class='icon24 fas fa-check'></i>");
			  $('#iconCobrat').addClass('boto-ok');
		  }
	  });

	  $('#iconVist').click(function() {
		  if ($('#opVist').val() == 'S') {
			  $('#opVist').val("N");
			  $('#iconVist').html("<i class='icon24 fas fa-times'></i>");
			  $('#iconVist').removeClass('boto-ok');
			  $('#bodyEditarOp').addClass('fonsVistN');
		  } else {
			  $('#opVist').val("S");
			  $('#iconVist').html("<i class='icon24 fas fa-check'></i>");
			  $('#iconVist').addClass('boto-ok');
			  $('#bodyEditarOp').removeClass('fonsVistN');
		  }
	  });

	  $('#tipus').change(function() {

		  $("#tipus").css("background-color",$(this).find(':selected').data('color'));
		  $("#tipus").css("color",$(this).find(':selected').data('lletra'));

	  });
	  
	  	
	  $('#btnDesarNovaOperacio').click(function() {
		  if ($('#desti').val() == null || $('#desti').val() == 0) {
			  $('#desti').addClass("marcaError");
		  } else {
			  $('#desti').removeClass("marcaError");
		  }
		  if ($('#codiLloc').val() == 0) {
			  $('#codiLloc').addClass("marcaError");
		  } else {
			  $('#codiLloc').removeClass("marcaError");
		  }
		  if ($('#desti').val() > 0 && $('#codiLloc').val() > 0) {
			  var dataForm = $('#operacioForm').serialize();
			  var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
			
			  $.ajax({
				  url: contextBaseUrl + "/desarNOU",
				  data: dataForm,
				  dataType: 'html',
				  cache: false ,
				  success: f_retornDesarNovaOperacio
			  });
		  }
	  });
	  
	  $('#btnDesarOperacio').click(function() {
		  if ($('#desti').val() > 0) {
			  var dataForm = $('#operacioForm').serialize();
			  var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";

			  $('#modalEditarOperacio').modal('hide');

			  f_bloquejar_pantalla();
			  
			  $.ajax({
				  url: contextBaseUrl + "/desar",
				  data: dataForm,
				  dataType: 'html',
				  cache: false ,
				  success: f_retornDesarOperacio
			  });
		  }
	  });

	  $('#btnTancarModal').click(function() {
//		  f_retornCancelOperacio();
	  });

	  $('#btnEliminarOperacio').click(function() {
		  var dataForm = $('#operacioForm').serialize();
		  var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		  $('#modalEditarOperacio').modal('hide');

		  f_bloquejar_pantalla();
		  
		  $.ajax({
			  url: contextBaseUrl + "/desarEliminar",
			  data: dataForm,
			  dataType: 'html',
			  cache: false ,
			  success: f_retornDesarOperacio
		  });
	  });
	  
  	f_events_Lloc();
  	f_events_Desti();
  	f_events_TipusDetall();

}

function f_retornDesarNovaOperacio(data, status) {
	$("#divEditarDetalls").html($(data).find('#divEditarDetalls').html());   
	$("#codiOpActual").val($(data).find('#codiOpEditar').val()); 
	$("#codiOpProductes").val($(data).find('#codiOpEditar').val()); 
	
	f_events_filaTipusDetall();
}

function f_events_Lloc() {
	$('#tipusLloc').change(function() {
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarLlocs",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaLlocs
		 });	
		
	});

	$('#ciutatLloc').change(function() {
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarLlocs",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaLlocs
		 });	
		
	});

	$('#codiLloc').change(function() {
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/canviLloc",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaLlocs
		 });	
	});
}

function f_events_Desti() {
	$('#tipusDestiSel').change(function() {
		
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarDestins",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaDestins
		 });	
		
	});
}

function f_events_TipusDetall() {
	
	f_events_filaTipusDetall();
	
	f_events_Detalls();
  	f_events_Persones();
  	f_events_Productes();
}

function f_events_filaTipusDetall() {
	
	$('#btnEditarDetalls').click(function() {
		$('#divDetallsOp').removeClass("d-none");
		$('#filaTriaTipusDetallOp').removeClass("d-none");
		$('#filaTriaDetallOp').addClass("d-none");
		$('#divAfegirDetalls').removeClass("d-none");
	});
	
	$('#btnAfegirPersones').click(function() {
		$('#divPersonesOp').removeClass("d-none");
		$('#filaAfegirPersona').removeClass("d-none");
	});	
	
	$('#btnEditarPersones').click(function() {
		$('#divPersonesOp').removeClass("d-none");
	});	
	
	$('#btnEditarProductes').click(function() {
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarProductesCarta",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesCarta
		 });					
	});	
	
//	$('#afegirTipusDetall').change(function() {
//		if ($(this).val() == '1') {
//			$('#divAfegirDetalls').removeClass("d-none");
//			$('#divDetallsOp').removeClass("d-none");
//		} else if ($(this).val() == '2') {
//			$('#filaAfegirPersona').removeClass("d-none");
//			$('#divPersonesOp').removeClass("d-none");
//		} else if ($(this).val() == '3') {
//			$('#filaAfegirProducte').removeClass("d-none");
//			$('#divProductesOp').removeClass("d-none");
//		}  
//		
//		if ($('#divDetallsOp').hasClass("d-none") || $('#divPersonesOp').hasClass("d-none") || $('#divProductesOp').hasClass("d-none")) {
//		} else {
//			$('#divAfegirTipusDetall').addClass('d-none');
//		}
//	});
}

function f_events_Detalls() {
	$('#btnTancaDetallsOp').click(function() {
		$('#divDetallsOp').addClass("d-none");
	});	
		
	$('.detallOp').mouseover(function() {
//		$(this).find('.btnEliminarDetall').removeClass('d-none');
		$(this).find('.botonsSaldo').removeClass('d-none');
//		$(this).addClass('detallOp-act');
		
	});
	
	$('.detallOp').mouseout(function() {
//		$(this).find('.btnEliminarDetall').addClass('d-none');
		$(this).find('.botonsSaldo').addClass('d-none');
//		$(this).removeClass('detallOp-act');
	});
	
	$('#btnAfegirDetall').click(function() {
		$('#filaTriaTipusDetallOp').removeClass("d-none");
		$('#filaTriaDetallOp').addClass("d-none");
		$('#divAfegirDetalls').removeClass("d-none");
	});

	$('.tipusDetall').click(function() {
		var tipusDetall = $(this).data("tipusdetall");
		$('#tipusDetall').val(tipusDetall);
		
		$('#filaTriaTipusDetallOp').addClass("d-none");

		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarDetallOp",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaDetallOp
		 });			
	});
	
	$('#btnDesarDetall').click(function() {
		if ($('#tipusDetall').val() == 'Fix' || $('#tipusDetall').val() == 'Prestec' || $('#tipusDetall').val() == 'Viatge') {
			$('#textDetall').val($('#numeroDetall').find(':selected').text());
		}
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/afegirDetall",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaDetalls
		 });	
	});	

	$('.btnCancelDetall').click(function() {
		$('#divAfegirDetalls').addClass("d-none");
		$('#filaTriaTipusDetallOp').addClass("d-none");
		$('#filaTriaDetallOp').addClass("d-none");
		$('#tipusDetall').val("0");
		
		f_refrescaTipusDetall();
	});	
	
	$('.btnEliminarDetall').click(function() {
		$('#codiDetallOp').val($(this).data("codidetallop"));
		
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminarDetall",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaDetalls
		 });	
		
	});	
	
	$('#btnAfegirOperacioPrestec').click(function() {
		$('#btnAfegirOperacioPrestec').addClass("d-none");
		$('#btnLligarOperacioPrestec').removeClass("d-none");
		$('#taulaTriaPrestecOp').removeClass("d-none");
	});
			
	f_events_PrestecOp();
}

function f_events_PrestecOp() {
	$('#taulaTriaPrestecOp .js-filaOperacio').mouseover(function() {
		$(this).addClass('fila-actual');
	});
	
	$('#taulaTriaPrestecOp .js-filaOperacio').mouseout(function() {
		$(this).removeClass('fila-actual');
	});

	$('.checkTria').click(function() {
		var totalLligar = 0;
		var receiptNos2 = $("#taulaTriaPrestecOp input:checkbox:checked").map(function () {
		    totalLligar += Number($(this).data('preu'));
		    return("");
		});
		$('#btnLligarOperacioPrestec').html('Lligar ' + totalLligar.toFixed(2) + '€');	
	});

	$('.btnEliminarPrestecOp').click(function() {
		var arr = [];
		arr.push($(this).data("codiprestecop"));
		$('#lstOpsPrestec').val(arr);
		
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminarPrestecOp",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaPrestecOp
		 });	
	});

	$('#btnLligarOperacioPrestec').click(function() {
		var arr = [];
		var checkboxes = $("#taulaTriaPrestecOp input[type='checkbox']:checked");
		for (let i = 0 ; i < checkboxes.length; i++) {
			arr.push(checkboxes[i].value)
		}
		$('#lstOpsPrestec').val(arr);
		
		var dataForm = $('#operacioForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		$.ajax({
			url: contextBaseUrl + "/afegirPrestecOp",
			data: dataForm,
			dataType: 'html',
			success: f_refrescaPrestecOp
		});	
	});
	
}

function f_events_Persones() {
	$('.custom-select').selectpicker();
	
	$('#btnTancaPersonesOp').click(function() {
		$('#divPersonesOp').addClass("d-none");
	});	
		
	$('.personaOp').mouseover(function() {
		$(this).find('.btnEliminarPersona').removeClass('d-none');
		$(this).addClass('detallOp-act');
	});
	
	$('.personaOp').mouseout(function() {
		$(this).find('.btnEliminarPersona').addClass('d-none');
		$(this).removeClass('detallOp-act');
	});
	
	$('#btnAfegirPersona').click(function() {
		$('#filaAfegirPersona').removeClass("d-none");
	});
	
	$('#btnCancelPersona').click(function() {
		$('#filaAfegirPersona').addClass("d-none");
		$('#personaSel').val("0");
		
		f_refrescaTipusDetall();
	});

	$('.btnEliminarPersona').click(function() {
		
		$('#personaOpSel').val($(this).data("codipersoop"));
		
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminarPersona",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaPersones
		 });	
		
	});

	$('#btnDesarPersona').click(function() {
		 var dataForm = $('#operacioForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/afegirPersona",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaPersones
		 });	
		
	});
}

function f_events_Productes() {
	$('#btnTancaProductesOp').click(function() {
		$('#divProductesOp').addClass("d-none");
	});	
		
	f_events_EditaProductes();
	
	$('.producteOp').mouseover(function() {
		$(this).find('.botonsProducteNeg').addClass('d-none');
		$(this).find('.botonsProducte').removeClass('d-none');
		$(this).addClass('detallOp-act');
		
	});
	
	$('.producteOp').mouseout(function() {
		$(this).find('.botonsProducte').addClass('d-none');
		$(this).find('.botonsProducteNeg').removeClass('d-none');
		$(this).removeClass('detallOp-act');
	});

	$('.btnProducteDesc').click(function() {
		if ($('#descripOp').val() == "") {
			$('#descripOp').val($(this).data("descprod"));			
		} else {
			$('#descripOp').val($('#descripOp').val() + ' / ' + $(this).data("descprod"));
		}
	});

	$('.btnEditarProducteOp').click(function() {
    	$('.producteOp').off('mouseover');
    	$('.producteOp').off('mouseout');

		$('#codiProdOp').val($(this).data("codiprodop"));

		$(this).closest('.producteOp').addClass('js-filaEditar');
		 var dataForm = $('#mostrarProductesForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/editarProducteOp",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaEditarProducteOp
		 });	
	
//		$('#varietatProdAct').val($(this).data("varietatprod"));
//	
//		 var dataForm = $('#triaForm').serialize();
//		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
//		
//		 $.ajax({
//			 url: contextBaseUrl + "/cercarProductes",
//			 data: dataForm,
//			 dataType: 'html',
//			 success: f_refrescaProductesTria
//		 });
	});

	$('.btnEliminarProducte').click(function() {
		$('#codiProdOp').val($(this).data("codiprodop"));
		
		 var dataForm = $('#mostrarProductesForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/eliminarProducte",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesOp
		 });			
	});

	$('#tabCartaProductes').click(function() {
		$('#divTriaProductes').addClass('d-none');
		$('#divNouProducte').addClass('d-none');
		$('#divCartaProductes').removeClass('d-none');
	});
	
	$('#tabTriaProductes').click(function() {
		$('#divCartaProductes').addClass('d-none');
		$('#divNouProducte').addClass('d-none');
		$('#divTriaProductes').removeClass('d-none');
		
		var dataForm = $('#mostrarProductesForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		$.ajax({
			url: contextBaseUrl + "/cridarTriaProductes",
			data: dataForm,
			dataType: 'html',
			success: f_refrescaTriaProductes
		});	

	});

	$('#tabNouProducte').click(function() {
		$('#divCartaProductes').addClass('d-none');
		$('#divTriaProductes').addClass('d-none');
		$('#divNouProducte').removeClass('d-none');
		
		$('#varietatProdNou').val($('#varietatProdAct').val());

		var dataForm = $('#nouProducteForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
//		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegir",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaNouProducte
		 });	
		
	});
}

function f_events_EscollirProductes() {
	f_events_TriaTipusProductes();
	f_events_CartaProductes();
}

function f_events_CartaProductes() { 
	$('.btnSelectProducteCarta').click(function() {
    	if ($(this).hasClass('fa-plus-circle')) {
    		$('#filaAfegirProducte').removeClass('d-none');
    		
        	$('.producteOp').off('mouseover');
        	$('.producteOp').off('mouseout');
        	
        	$(".btnSelectProducteCarta").removeClass('fa-plus-circle');
        	$(".btnSelectProducteCarta").addClass('fa-arrow-alt-circle-left');
        }
    	
		$('#codiProdSel').val($(this).data("codi"));
		$('#nomProdSel').text($(this).data("nomcomplet"));
		 var dataForm = $('#mostrarProductesForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
	
		 $.ajax({
			 url: contextBaseUrl + "/cercarUltimPreuProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaPreuNouProducte
		 });
	});
	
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
		if ($(this).hasClass('fa-angle-down')) {
			$(fila).removeClass('d-none');		
			$(this).removeClass('fa-angle-down');		
			$(this).addClass('fa-angle-up');		
		} else {
			$(fila).addClass('d-none');
			$(this).removeClass('fa-angle-up');		
			$(this).addClass('fa-angle-down');		
		}
	});

	$('.js-triaFamiliaProd').click(function() {
		$('#tipusProdAct').val($(this).closest('.js-filaProducteCarta').data("tipusprod"));
		$('#subTipusProdAct').val($(this).closest('.js-filaProducteCarta').data("subtipusprod"));
		$('#familiaProdAct').val($(this).closest('.js-filaProducteCarta').data("familiaprod"));
		$('#varietatProdAct').val("0");
		
		 var dataForm = $('#triaForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
		
		 $.ajax({
			 url: contextBaseUrl + "/cercarTriaTipusProd",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaTriaProductes
		 });
		
//		$('#tipusProdAct').val($(this).closest('.js-filaProducteCarta').data("tipusprod"));
//		$('#subTipusProdAct').val($(this).closest('.js-filaProducteCarta').data("subtipusprod"));
//		$('#familiaProdAct').val($(this).closest('.js-filaProducteCarta').data("familiaprod"));
//		$('#varietatProdAct').val("0");
//
//   		var dataForm = $('#triaForm').serialize();
//   		var contextBaseUrl = $(location).attr('origin') + "/xavi/productes";
//   		
//   		$.ajax({
//   			url: contextBaseUrl + "/cercarProductes",
//   			data: dataForm,
//   			dataType: 'html',
//   			success: f_refrescaProductesTria
//   		});    		
   	});
}

function f_events_EditaProductes() {
	$('#btnCancelProducte').click(function() {
		 var dataForm = $('#mostrarProductesForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/cancelEditarProducte",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesOp
		 });	
	});

	$('#btnDesarProducte').click(function() {
		 var dataForm = $('#mostrarProductesForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/desarProducte",
			 data: dataForm,
			 dataType: 'html',
			 success: f_refrescaProductesOp
		 });			
	});
	
	  $('.numPad').keyboard({
		  layout : 'custom',
		  customLayout: {
			  'normal' : ['1 2 3 {clear}', '4 5 6 {b}', '7 8 9 {c}', '{sign} 0 {dec} {a}'],
			  'shift'  : ['R O W 1 {shift}', 'R O W 2 {a} {c}']
			},
		   visible: function(e, keyboard, el) {
				      keyboard.$preview[0].select();			
		   }
	  });
	  
	  $('.numPad').click(function(event) {
		  var theThing = document.querySelector(".ui-keyboard");
		  var container = document.querySelector("#modalEditarOperacio");
		  
		  var xPosition = event.clientX - container.getBoundingClientRect().left - (theThing.clientWidth / 2);
		  var yPosition = event.clientY - container.getBoundingClientRect().top;
			// in case of a wide border, the boarder-width needs to be considered in the formula above
			theThing.style.left = xPosition + "px";
			theThing.style.top = yPosition + "px";
	  });

}

function f_refrescaDestins(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#destiGroup').html();
    	var actual = $("#destiGroup");
    	actual.html(nou);   
    	
    	f_events_Desti();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaLlocs(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#llocGroup').html();
    	var actual = $("#llocGroup");
    	actual.html(nou);   
    	
    	if ($('#codiLloc').val() != "0") {
        	nou = $(data).find('#destiGroup').html();
        	actual = $("#destiGroup");
        	actual.html(nou);
        	
        	f_events_Desti();
        }
    	f_events_Lloc();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaTipusDetall() {
//	$("#optDetalls").addClass('d-none');
//	$("#optPersones").addClass('d-none');
//	$("#optProguntes").addClass('d-none');    		
//
//	var visibleSN = false;
//	
//	if ($("#divDetalls").data('size') == "0") {
//		$("#divDetallsOp").addClass('d-none');
//		$("#optDetalls").removeClass('d-none');
//		visibleSN = true;
//	}
//	if ($("#divPersones").data('size') == "0") {
//		$("#divPersonesOp").addClass('d-none');
//		$("#optPersones").removeClass('d-none');
//		visibleSN = true;
//	}
//	if ($("#divProductes").data('size') == "0") {
//		$("#divProductesOp").addClass('d-none');
//		$("#optProductes").removeClass('d-none');
//		visibleSN = true;
//	}
//	
//	if (visibleSN) {
//		$('#afegirTipusDetall').val("0");    		
//		$('#divAfegirTipusDetall').removeClass('d-none');
//	} else {
//		$('#divAfegirTipusDetall').addClass('d-none');		
//	}
}

function f_refrescaTriaDetallOp(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#filaTriaDetallOp').html();
    	var actual = $("#filaTriaDetallOp");
    	actual.html(nou);   
		$('#filaTriaDetallOp').removeClass("d-none");
		
    	f_events_Detalls();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaPrestecOp(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divDadesPrestec').html();
    	var actual = $("#divDadesPrestec");
    	actual.html(nou);   
    	var nou = $(data).find('#totalPrestecOp').html();
    	var actual = $("#totalPrestecOp");
    	actual.html(nou);   
    	
		$('#btnLligarOperacioPrestec').addClass("d-none");
		$('#taulaTriaPrestecOp').addClass("d-none");
		$('#btnAfegirOperacioPrestec').removeClass("d-none");
    	$('#btnLligarOperacioPrestec').html('Lligar');
    	
    	f_events_PrestecOp();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaDetalls(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divDetallsOp').html();
    	var actual = $("#divDetallsOp");
    	actual.html(nou);   
    	nou = $(data).find('#divDescripDetall').html();
    	actual = $("#divDescripDetall");
    	actual.html(nou); 
    	
    	f_refrescaTipusDetall();
    	 
    	f_events_Detalls();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaPersones(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divPersonesOp').html();
    	var actual = $("#divPersonesOp");
    	actual.html(nou);   
    	nou = $(data).find('#divDescripPersones').html();
    	actual = $("#divDescripPersones");
    	actual.html(nou); 
    	
    	f_refrescaTipusDetall();
    	 
    	f_events_Persones();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaEditarProducteOp(data, status) {
    if (status == 'success'){
//    	$(".js-filaEditar").removeClass("producteOp");
    	$(".js-filaEditar").addClass("row-editar");
    	var nou = $(data).find('#filaEditarProducte').html();
    	var actual = $(".js-filaEditar");
    	actual.html(nou);  
//    	$('.producteOp').off('mouseover');
//    	$('.producteOp').off('mouseout');

    	nou = $(data).find('#divTriaUnProducte').html();
    	actual = $("#divTriaUnProducte");
    	actual.html(nou);  

    	nou = $(data).find('#varietatProdAct').val();
    	actual = $("#varietatProdAct");
    	actual.val(nou);  
    	
    	$("#tipusProdAct").val($(data).find('#tipusProdAct').val());
    	$("#subTipusProdAct").val($(data).find('#subTipusProdAct').val());
    	$("#familiaProdAct").val($(data).find('#familiaProdAct').val());
    	$("#varietatProdAct").val($(data).find('#varietatProdAct').val());
    	
    	$(".btnSelectProducteTria").removeClass('fa-plus-circle');
    	$(".btnSelectProducteTria").addClass('fa-arrow-alt-circle-left');
    	$(".btnSelectProducteCarta").removeClass('fa-plus-circle');
    	$(".btnSelectProducteCarta").addClass('fa-arrow-alt-circle-left');
    	
//    	$("#divMostrarProductes").addClass('d-none');
    	$("#divTriaTipusProducte").addClass('d-none');
    	$("#divCartaProductes").addClass('d-none');
    	$("#divTriaUnProducte").removeClass('d-none');
    	$('#divTriaProductes').removeClass("d-none");
    	
//    	f_events_Productes();
    	f_events_TriarUnProducte();
    	f_eventsLlistaProductes();
    	f_events_EditaProductes();    	
	 } else {
		 alert("Error a la Prova!");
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

//function f_refrescaTriaProductes(data, status) {
//    if (status == 'success'){
//    	var nou = $(data).find('#divTriaTipusProducte').html();
//    	var actual = $("#divTriaTipusProducte");
//    	actual.html(nou);   
//    	nou = $(data).find('#filaEditarProducte').html();
//    	actual = $("#filaEditarProducte");
//    	actual.html(nou);   
//
////		$('#codiProdSel').val("0");0
////		$('#nomProdSel').text("-- Escull --");
////		$('#quantProdSel').val("1");
////		$('#preuProdSel').val("0");
//		
//    	$("#divTriaUnProducte").addClass('d-none');
//    	$("#divTriaTipusProducte").removeClass('d-none');
//    	$('#divTriaProductes').removeClass("d-none");
//
//    	f_events_TriaTipusProductes();
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}

function f_refrescaProductesNEW(data, status) {
    if (status == 'success'){
    	$("#divTriaTipusProducte").addClass('d-none');
    	$("#divTriaUnProducte").removeClass('d-none');
    	var nou = $(data).find('#divTriaUnProducte').html();
    	var actual = $("#divTriaUnProducte");
    	actual.html(nou);   
		
    	f_events_TriarUnProducte();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaPreuNouProducte(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#preuProdSel').val();
    	$('#preuProdSel').val(nou);
//    	var actual = $("#divTriaUnProducte");
//    	actual.html(nou);   
//    	$('#preuProdSel').val($(this).data("preu"));
    }
}

function f_refrescaProductesOp(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divMostrarProductes').html();
    	var actual = $("#divMostrarProductes");
    	actual.html(nou);   
    	
    	$(".btnSelectProducteTria").removeClass('fa-arrow-alt-circle-left');
    	$(".btnSelectProducteTria").addClass('fa-plus-circle');
    	$(".btnSelectProducteCarta").removeClass('fa-arrow-alt-circle-left');
    	$(".btnSelectProducteCarta").addClass('fa-plus-circle');
    	
		$('#divTriaProductes').addClass("d-none");
		$('#divCartaProductes').removeClass("d-none");
		
		$('#codiProdOp').val(0);
		
    	f_events_Productes();
	 } else {
		 alert("Error a la Prova!");
	 }
}

//function f_events_EscollirProductes(data, status) {
//    if (status == 'success'){
//    	var nou = $(data).find('#divCartaProductes').html();
//    	var actual = $("#divCartaProductes");
//    	actual.html(nou);   
//    	
//		$('#divProductesOp').removeClass("d-none");    	
//		$('#divTriaProductes').addClass("d-none");
//		$('#divCartaProductes').removeClass("d-none");
//		
//		f_events_EscollirProductes();
//    	
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}

function f_refrescaProductesCarta(data, status) {
    if (status == 'success'){
    	var nou = $(data).find('#divCartaProductes').html();
    	var actual = $("#divCartaProductes");
    	actual.html(nou);   
    	
		$('#divProductesOp').removeClass("d-none");    	
		$('#divTriaProductes').addClass("d-none");
		$('#divCartaProductes').removeClass("d-none");
		
		f_events_EscollirProductes();
    	
	 } else {
		 alert("Error a la Prova!");
	 }
}

//function f_refrescaFamiliaCarta(data, status) {
//    if (status == 'success'){
//    	var nou = $(data).find('#divCartaProductes').html();
//    	var actual = $("#divCartaProductes");
//    	actual.html(nou);   
//    	
//		$('#divProductesOp').removeClass("d-none");    	
//		$('#divTriaProductes').addClass("d-none");
//		$('#divCartaProductes').removeClass("d-none");
//		
//		f_events_EscollirProductes();
//    	
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}

function f_refrescaNouProducte(data, status) {
    if (status == 'success'){
    	var novaFitxa = $(data).find('#divNouProducte2').html();
    	var fitxaActual = $("#divNouProducte");
    	fitxaActual.html(novaFitxa);   
    	
    	$('#btnEliminar').addClass('d-none');
    	$('#btnCancel').removeClass('d-none');
//    	$.getScript('js/tractarProductes.js', function() {
            f_eventsFitxaNouProducteAOperacions();
//		});
    }
}

function f_eventsFitxaNouProducteAOperacions(data, status) {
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
			 success: f_amagarFitxaNouProducte
		 });	
	});
	$('#btnCancel').unbind('click.tria').bind('click.tria', function() {
		f_amagarFitxaNouProducte();
	});	
}

function f_amagarFitxaNouProducte() {
	$('#divTriaProductes').removeClass('d-none');
	$('#divNouProducte').addClass('d-none');
}

//function f_retornDesarProducte(data, status) {
//	$('#divCartaProductes').addClass('d-none');
//	$('#divNouProducte').addClass('d-none');
//	$('#divTriaProductes').removeClass('d-none');
//
//	$('#varietatProdAct').val($('#codivarietat').val());
//
//	 var dataForm = $('#triaForm').serialize();
//	 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
//	
//	 $.ajax({
//		 url: contextBaseUrl + "/cercarProductes",
//		 data: dataForm,
//		 dataType: 'html',
//		 success: f_refrescaProductesNEW
//	 });
//}