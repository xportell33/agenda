
var amagarFiltre = true;

$(document).ready(function(){   

	if (typeof window.scriptFiltreOperacions == 'undefined') {
		$.getScript('js/filtreOperacions.js', function() {
			f_events_filtreOperacions();
		});
	}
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


////	  var title = $('#dataIni').format('DD MMM YYYY') + ' – ' + $('#dataFi').format('DD MMM YYYY');
//	  var title = $('#dataIniTxt').val() + ' – ' + $('#dataFiTxt').val();
//	  $('#daterangeTxt').html(title);
	    
	$('.selectpicker').selectpicker();
	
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
			  $('#dataIni').val(start.format('DD/MM/YYYY'));
			  $('#dataFi').val(end.format('DD/MM/YYYY'));
			  $('#dataIniTxt').text(start.format('DD MMM YYYY'));
			  $('#dataFiTxt').text(end.format('DD MMM YYYY'));
//		    var title = start.format('DD MMM YYYY') + ' – ' + end.format('DD MMM YYYY');
//		    $('#daterangeTxt').html(title);
			  f_cercaComptes();
			  f_cercaOperacions();
		});

	  f_events_triaCompte();

//	  f_scroll_bottomTaulaOperacions();

});

function f_scroll_topTaulaOperacions() {
//	  $(".bodyTaulaOperacions").scrollTop = 0;
	  $(".bodyTaulaOperacions").scrollTop(0);
}

function f_scroll_bottomTaulaOperacions() {
	  var objDiv = $(".bodyTaulaOperacions");
//	  objDiv.scrollTop = objDiv.scrollHeight;
	  objDiv.scrollTop(objDiv.prop("scrollHeight"));
}

function f_cercaComptes() {
	 var dataForm = $('#filtreForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	 
	 $.ajax({
		 url: contextBaseUrl + "/cercaComptes",
		 data: dataForm,
		 dataType: 'html',
		 cache: false ,
		 success: f_refrescaTabComptesDataFi
	 });			
}

function f_cercaOperacions() {
	 var dataForm = $('#filtreForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	 
	 f_bloquejar_pantalla();
	 
	 $.ajax({
		 url: contextBaseUrl + "/cerca",
		 data: dataForm,
		 dataType: 'html',
		 cache: false ,
		 success: f_refrescaTaulaOperacions
	 });			
}

function f_refrescaTabComptesDataFi(data, status) {
    if (status == 'success'){    	
    	var nou = $(data).find('.js-divComptes').html();
    	var actual = $("#divComptesDataFi");
    	actual.html(nou);  
    	
    	f_events_triaCompte();
	 }
}

function f_refrescaTaulaOperacions(data, status) {
    if (status == 'success'){    	
    	var novaTaula = $(data).find('#divTaulaOperacions').html();
    	var taulaActual = $("#divTaulaOperacions");
    	taulaActual.html(novaTaula);  
    	$('#accio').val('mostrar');
        f_eventsTaulaOperacions();
        f_scroll_bottomTaulaOperacions();
        f_desbloquejar_pantalla();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_events_triaCompte() {
	$('.tab-compte-mini').click(function() {
		if($('#accio').val() == 'mostrar') {
			$('#idCompteActual').val($(this).data("idcompte"));
			$('#idCompte').val($(this).data("idcompte"));
			$('.tab-compte-mini').removeClass('tab-actiu');
			$(this).addClass('tab-actiu');
			
			 f_cercaOperacions();
	
		}
	});

	$('.js-btnAfegirOperacio').click(function() {
		$('#accio').val("afegir");
		$('#idCompteActual').val($(this).data("idcompte"));
		$('#idCompte').val($(this).data("idcompte"));
		
		 var dataForm = $('#operacionsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/afegir",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEditarOperacio
		 });	
		
	});

}

function f_retornDesarOperacio(data, status) {

	 var dataForm = $('#filtreForm').serialize();
	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	 $.ajax({
		 url: contextBaseUrl + "/cerca",
		 data: dataForm,
		 dataType: 'html',
		 cache: false ,
		 success: f_refrescaTaulaOperacions
	 });	
}

