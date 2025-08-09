$(document).ready(function(){   
	f_events_filtre();
	f_events_Taula();
	f_events_Compara();

	$('#btnYnivell1').val("macro");
	$('#btnYnivell2').val("tipus");
	$('#btnYnivell3').val("subtipus");
	$('.selectpicker').selectpicker('refresh');
	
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
	
	// Spinner
	$(document).on({
	    ajaxStart: function() {$("body").addClass("loading");},
	    ajaxStop: function() {$("body").removeClass("loading"); }    
	});
	var alcada = $(".divPreEspera").height() / 300
	$('#divEspera2').css('transform', 'scale(' + alcada + ')');
	
	$.getScript('https://www.gstatic.com/charts/loader.js', function() {
	    // script is now loaded and executed. Put your dependent JS here.
	    // Load the Visualization API and the controls package.
	    google.charts.load('current', {'packages':['corechart', 'controls']});

	    // Set a callback to run when the Google Visualization API is loaded.
//	    google.charts.setOnLoadCallback(f_creaDashboard);
	    google.charts.setOnLoadCallback(f_dibuixaDashboardTots);
	});
	
//	  var count = 0;
//	  function rotate() {
//	    var elem5 = document.getElementById('spinner');
//	    elem5.style.MozTransform = 'scale(0.5) rotate('+count+'deg)';
//	    elem5.style.WebkitTransform = 'scale(0.5) rotate('+count+'deg)';
//	    if (count==360) { count = 0 }
//	    count+=45;
//	    window.setTimeout(rotate, 100);
//	  }
//	  window.setTimeout(rotate, 100);	
});

function f_events_filtre () {
	$('.js-botoVista').click(function() {
		$('.js-botoVista').removeClass('filtre-boto-selected');
		$(this).addClass('filtre-boto-selected');
		
		var vista = $(this).data("vista");
		$('#vista').val(vista);
		
		if (vista == 'Grafic') {
			$('#divCuadreDiv').addClass("d-none");
			$('#divBotonsX').addClass("d-none");
			$('#divFiltresYCuadre').addClass("d-none");
			$('#graficDiv').removeClass("d-none");
			$('#divFiltresYGrafic').removeClass("d-none");
			$('#divCompara').addClass("d-none");
		} else if (vista == 'Cuadre') {
			$('#graficDiv').addClass("d-none");
			$('#divFiltresYGrafic').addClass("d-none");
			$('#divCuadreDiv').removeClass("d-none");
			$('#divBotonsX').removeClass("d-none");
			$('.js-botoXCuadre').removeClass("d-none");
			$('.js-botoXCompara').addClass("d-none");
			$('#divFiltresYCuadre').removeClass("d-none");
			$('#divCompara').addClass("d-none");
		} else if (vista == 'Compara') {
			$('#graficDiv').addClass("d-none");
			$('#divFiltresYGrafic').addClass("d-none");
			$('#divCuadreDiv').addClass("d-none");
			$('#divBotonsX').removeClass("d-none");
			$('.js-botoXCuadre').addClass("d-none");
			$('.js-botoXCompara').removeClass("d-none");
			$('#divFiltresYCuadre').removeClass("d-none");
			$('#divCompara').removeClass("d-none");
		}

		f_cercaOperacions();
	});

	$('.js-botoXCuadre').click(function() {
		$('.js-botoXCuadre').removeClass('filtre-boto-selected');
		$(this).addClass('filtre-boto-selected');
		
		f_cercaOperacions();
	});

	$('#anyFiltreMes').change(function() {
		$('.js-botoXCuadre').removeClass('filtre-boto-selected');
		$('#btnSencerMes').addClass('filtre-boto-selected');
		$('#anyEscollitFiltre').val($(this).val());

		f_cercaOperacions();
	});

	$('#btnFixY').click(function() {
		event.stopPropagation();
		f_cercaOperacions();
	});

	$('.js-botoMacro').click(function() {
		if ($(this).hasClass("selected")) {
			$(this).removeClass("selected");
			if ($(this).data("macro") == "Tots") {
				$('#divMacroTots').hide();	
			}
			$('.js-botoMacro').each(function(){
				$(this).css("color","");
				$(this).css("background","");
	        });
			$('.grafMacro').show();
		} else {
			$('.js-botoMacro').removeClass("selected");
			$(this).addClass("selected");
			$('.grafMacro').hide();

			if ($(this).data("macro") == "Tots") {
				$('#divMacroTots').show();
				$('.js-botoMacro').each(function(){
					$(this).css("color","white");
					$(this).css("background",$(this).data("color"));
		        });
			} else {
				$('#divMacroTots').hide();	
				$('.js-botoMacro').each(function(){
					$(this).css("color","");
					$(this).css("background","");
		        });
				$('#divMacro' + $(this).data("macro")).show();
				
				$('#jsonItems').val("");
				$('#macroOpSelected').val($(this).data("macro"));
				
				 var dataForm = $('#graficsForm').serialize();
				 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
				 
				 $.ajax({
					 url: contextBaseUrl + "/graficsTipus",
					 data: dataForm,
					 dataType: 'html',
					 cache: false ,
					 success: f_pintarGraficsTipus
				 });	
			}
			$(this).css("color","white");
			$(this).css("background",$(this).data("color"));
		}

//		if ($(this).hasClass("selected")) {
//			$(this).removeClass("selected");
//			if ($(this).data("macro") == "Tots") {
//				$('#divMacroTots').hide();				
//				$('.grafMacro').show();
//			} else {
//				$(this).css("color","");
//				$(this).css("background","");
//				$('#divMacro' + $(this).data("macro")).hide();
//			}
//		} else {
//			$(this).addClass("selected");
//			if ($(this).data("macro") == "Tots") {
//				$('.grafMacro').hide();
//				$('#divMacroTots').show();				
//			} else {
//				$(this).css("color","white");
//				$(this).css("background",$(this).data("color"));
//				$('#divMacro' + $(this).data("macro")).show();
//			}
//		}
	});
	
	$('.js-botoY').click(function() {
		if ($(this).attr('id') == 'btnAnyY') {
			$('#btnAnyX').removeClass('filtre-boto-selected');
			$('#btnSencerMes').addClass('filtre-boto-selected');
			
			$('.js-botoY').removeClass('filtre-boto-selected');
			$('.js-iconDesplega').removeClass('fa-angle-up');
			$('.js-iconDesplega').removeClass('fa-angle-down');
			$(this).addClass('filtre-boto-selected');
	
//			$('#opcio').val("cuadreAnysPerMes");
		} else {
			$('#btnAnyY').removeClass('filtre-boto-selected');
			$(this).toggleClass('filtre-boto-selected');
			
			var fletxa = $(this).find('.js-iconDesplega');
			if ($(this).hasClass('filtre-boto-selected')) {
							
			} else {
				fletxa.removeClass('fa-angle-up');
				fletxa.removeClass('fa-angle-down');			
			}
			
			$('.filtre-boto-selected').find('.js-iconDesplega').addClass('fa-angle-up');
		}
		f_cercaOperacions();
//		
//		var opcio = f_generar_opcio();
//
//		$('#opcio').val(opcio);
//		var dataForm = $('#estadForm').serialize();
//		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
//		
////    	$("#cuadreDiv").empty();  
//		
//		$.ajax({
//			url: contextBaseUrl + "/cercaOpcio",
//			data: dataForm,
//			dataType: 'html',
//			cache: false ,
//			success: f_refrescaCuadre
//		});	
	});

	$('.js-iconDesplega').click(function(event) {
		var grup = $(this).data('grup');
		
		if ($(this).hasClass('fa-angle-down')) {
			$(this).removeClass('fa-angle-down');
			$(this).addClass('fa-angle-up');
			$("[data-grup='" + grup + "']").find('i').removeClass('fa-angle-down');
			$("[data-grup='" + grup + "']").find('i').addClass('fa-angle-up');
			$('.collapse-grup' + grup).show(1000);
			event.stopPropagation();
		} else if ($(this).hasClass('fa-angle-up')) {
			$(this).removeClass('fa-angle-up');
			$(this).addClass('fa-angle-down');
			$("[data-grup='" + grup + "']").find('i').removeClass('fa-angle-up');
			$("[data-grup='" + grup + "']").find('i').addClass('fa-angle-down');
			$('.collapse-grup' + grup).hide(1000);
			event.stopPropagation();
		}
		
	});

//	$('#btnAnyY').click(function() {
//		$('#btnAnyX').removeClass('filtre-boto-selected');
//		$('#btnSencerMes').addClass('filtre-boto-selected');
//		
//		$('.js-botoY').removeClass('filtre-boto-selected');
//		$('.js-iconDesplega').removeClass('fa-angle-up');
//		$('.js-iconDesplega').removeClass('fa-angle-down');
//		$(this).addClass('filtre-boto-selected');
//
//		$('#opcio').val("cuadreAnysPerMes");
//		var dataForm = $('#estadForm').serialize();
//		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
//		
//		$.ajax({
//			url: contextBaseUrl + "/cercaOpcio",
//			data: dataForm,
//			dataType: 'html',
//			cache: false ,
//			success: f_refrescaCuadre
//		});	
//	});

}

function f_generar_opcio () {
	var opcio = "";

	if ($('#btnAnyY').hasClass('filtre-boto-selected')) opcio = "Anys";
	if ($('#btnSubtipusY').hasClass('filtre-boto-selected')) opcio = "Subtipus";
	if ($('#btnTipusY').hasClass('filtre-boto-selected')) {
		if (opcio == "") $('#btnTipusY').find('.js-iconDesplega').removeClass('fa-angle-up');
		opcio = "Tipus" + opcio;
	}
	if ($('#btnMacroY').hasClass('filtre-boto-selected')) {
		if (opcio == "") $('#btnMacroY').find('.js-iconDesplega').removeClass('fa-angle-up');
		opcio = "Macro" + opcio;
	}

	if ($('#btnCategoriaY').hasClass('filtre-boto-selected')) {
		if (opcio == "") $('#btnCategoriaY').find('.js-iconDesplega').removeClass('fa-angle-up');
		opcio = "Categoria" + opcio;
		if ($('#btnFixY').is(':checked')) {
			opcio = "Fix" + opcio;
		}
	}
	if ($('#btnIngDespY').hasClass('filtre-boto-selected')) {
		if (opcio == "") $('#btnIngDespY').find('.js-iconDesplega').removeClass('fa-angle-up');
		opcio = "IngDes" + opcio;
	}

	if ($('#btnSencerMes').hasClass('filtre-boto-selected')) {
		opcio += "PerMes";
	} else if ($('#btnAnyX').hasClass('filtre-boto-selected')) {
		opcio += "PerAny";
	} 
	opcio = "cuadre" + opcio;	

	return opcio;
}

function f_events_Taula() {
	$('#btnPrev').click(function() {
		var anyActual = parseInt($('#anyEscollitFiltre').val());
		$('#anyEscollitFiltre').val(anyActual - 1);
		$('#anyFiltreMes').val(anyActual - 1);

		f_cercaOperacions();
	});

	$('#btnNext').click(function() {
		var anyActual = parseInt($('#anyEscollitFiltre').val());
		$('#anyEscollitFiltre').val(anyActual + 1);
		$('#anyFiltreMes').val(anyActual + 1);

		f_cercaOperacions();
	});

	$('.js-card').click(function() {
		var codi = $(this).data('codi');
		
		if ($(this).hasClass('obert')) {
			$(this).removeClass('obert');
//			$('.collapse' + codi).addClass('d-none');
			$(this).find('i').removeClass('fa-angle-up');
			$('.collapse' + codi).hide(1000);
			$(this).find('i').addClass('fa-angle-down');
		} else {
			$(this).addClass('obert');
//			$('.collapse' + codi).removeClass('d-none');
			$(this).find('i').removeClass('fa-angle-down');
			$('.collapse' + codi).show(1000);
			$(this).find('i').addClass('fa-angle-up');
		}
	});
	
	$('.estad-subItem-titol').click(function() {
		if ($('#divOperacions').is(":visible")) {
			var codiY = $(this).data('codiy');
			$('#codiY').val(codiY);
			$('.estad-subItem-titol').removeClass('filtre-boto-selected');
			$(this).addClass('filtre-boto-selected');
	
			var dataForm = $('#estadForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			$.ajax({
				url: contextBaseUrl + "/cercaOperacions",
				data: dataForm,
				dataType: 'html',
				cache: false ,
				success: f_refrescaOperacions
			});	
		}
	});
	
	$('.estad-head-valor').click(function() {
		if ($('#divOperacions').is(":visible")) {
			var codiX = $(this).data('codix');
			$('#codiX').val(codiX);
			$('.estad-head-valor').removeClass('filtre-boto-selected');
			$(this).addClass('filtre-boto-selected');
	
			var dataForm = $('#estadForm').serialize();
			var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
			
			$.ajax({
				url: contextBaseUrl + "/cercaOperacions",
				data: dataForm,
				dataType: 'html',
				cache: false ,
				success: f_refrescaOperacions
			});	
		}
	});
	
	$('.valor').click(function() {
		var nivellY = $(this).data('nivelly');
		var codiX = $(this).data('codix');
		var codiY = $(this).data('codiy');
		$('#nivellY').val(nivellY);
		$('#codiX').val(codiX);
		$('#codiY').val(codiY);
		
		$('#divValors').hide();

		var itemX = $('#itemX' + codiX);
		itemX.addClass('filtre-boto-selected');
		var itemY = $('#subTipusOp' + codiY);
		itemY.addClass('filtre-boto-selected');

		var dataForm = $('#estadForm').serialize();
		var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		$.ajax({
			url: contextBaseUrl + "/cercaOperacions",
			data: dataForm,
			dataType: 'html',
			cache: false ,
			success: f_refrescaOperacions
		});	
	});

}

function f_events_Compara() {
	$('.triaItem').click(function() {
	});
}

function f_events_Operacions() {
	$('#btnTancarOperacions').click(function() {
		$('#divOperacions').hide();
		$('.estad-head-valor').removeClass('filtre-boto-selected');
		$('.estad-subItem-titol').removeClass('filtre-boto-selected');
		
		$('#divValors').show();
	});
	
	$('.js-btnEditarOperacioEstad').click(function() {
		$('#codiOpSelected').val($(this).closest('.row').data("codiop"));
		
		 var dataForm = $('#estadForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + "/xavi/operacions";
		
		 $.ajax({
			 url: contextBaseUrl + "/editarOperacioEstad",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_mostraModalEditarOperacio
		 });	
		
	});

	f_eventsTaulaOperacions();
}

function f_cercaOperacions() {
	
//	$('#cuadreDiv').addClass("d-none");
	
//	google.load('visualization', '1', {'packages':['annotatedtimeline']});
//	if($("#vista").val() == "Grafic") {
//		if (typeof google === 'object' && typeof google.visualization === 'object') 
//			f_cridaCerca();
//		else
//			setTimeout(function(){google.load('visualization', '1', {'callback':'f_cridaCerca', 'packages':['corechart']})}, 100);
//	} else {
		f_cridaCerca();
//	}
}

function f_cridaCerca() {
	var opcio = f_generar_opcio();
	
	$('#opcio').val(opcio);
	var filtreForm = $('#filtreForm').serialize();
	var dataForm = filtreForm + '&' + $('#estadForm').serialize();
	var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');

	$.ajax({
		url: contextBaseUrl + "/cercaOpcio",
		data: dataForm,
		dataType: 'html',
		cache: false ,
		success: f_refrescaCuadre
	});	
}

function f_pintarGraficsTipus(data, status) {
	var nou = $(data).find('#divTipus');
	$("#divTipus").replaceWith(nou);  

	var nou = $(data).find('#divSubTipus');
	$("#divSubTipus").replaceWith(nou);  

	f_eventsGraficsTipus();
	
	var jsonItems = $(data).find("#jsonItems").val();
	google.charts.setOnLoadCallback(f_dibuixaDashboard('Tipus', jsonItems));
}

function f_eventsGraficsTipus() {
	$('.grafTipus').click(function() {
		$('#tipusOpSelected').val($(this).data("tipusop"));
		
		 var dataForm = $('#graficsForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "/graficsSubTipus",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_pintarGraficsSubTipus
		 });	
	});
}

function f_pintarGraficsSubTipus(data, status) {
	var nou = $(data).find('#divSubTipus');
	$("#divSubTipus").replaceWith(nou);  
	
	var jsonItems = $(data).find("#jsonItems").val();
	google.charts.setOnLoadCallback(f_dibuixaDashboard('SubTipus', jsonItems));
}

function f_refrescaCuadre(data, status) {    
	if (status == 'success'){
    	var nouCuadre = $(data).find('#cuadreDiv').html();
    	var cuadreActual = $("#cuadreDiv");
    	
		var vista = $('#vista').val();		
		if (vista == 'Compara') {
			nouCuadre = $(data).find('#comparaDiv').html();
    		cuadreActual = $("#comparaDiv");
		}
    	cuadreActual.html(nouCuadre);  

    	// Mirem si qualsevol de les tipologies mostrades estava "plegada"
    	$('.js-botoY').each(function(i) {
        	if ($(this).hasClass('filtre-boto-selected')) {
        		if ($(this).find('.js-iconDesplega').hasClass('fa-angle-down')) {
        			var grup = $(this).find('.js-iconDesplega').data('grup');
        			$("[data-grup='" + grup + "']").find('i').removeClass('fa-angle-down');
        			$("[data-grup='" + grup + "']").find('i').addClass('fa-angle-up');
        			$('.collapse-grup' + grup).css('display', 'none');
        		}
        	}
    	});
////    	$('#cuadreDiv').removeClass("d-none");
//    	if($("#vista").val() != "Grafic") {
    		f_scroll_rightTaulaValors();
	    	f_events_Taula();
//    	} else {
//    		f_dibuixaGrafic();
//    	}
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_refrescaOperacions(data, status) {
    if (status == 'success'){
//		var novaTaula = $(data).find('#divOperacions').html();
//    	var taulaActual = $("#divOperacions");
//    	taulaActual.html(novaTaula);  

		var novaTaula = $(data).find('#divOperacions');
    	$("#divOperacions").replaceWith(novaTaula);  

//    	$('#divOperacions').height($('#divValors').height());
//    	$('#divTaulaOperacions').height($('#divOperacions').height() - $('#divHeaderOperacions').height());

    	$('#divOperacions').show();

    	f_events_Operacions();
	 } else {
		 alert("Error a la Prova!");
	 }
}

function f_scroll_rightTaulaValors() {
	  var objDiv = document.getElementById("divTaulaValors");
	  $('#divTaulaValors').scrollLeft(objDiv.scrollWidth);
}

function f_scroll_leftTaulaValors() {
	  $('#divTaulaValors').scrollLeft(0);
}

function f_retornDesarOperacio(data, status) {
	f_desbloquejar_pantalla();
	
	var dataForm = $('#estadForm').serialize();
	var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
	
	$.ajax({
		url: contextBaseUrl + "/cercaOperacions",
		data: dataForm,
		dataType: 'html',
		cache: false ,
		success: f_refrescaOperacions
	});	
}

function f_dibuixaGrafic2 () {
	// Draw the pie chart when Charts is loaded.
	google.charts.setOnLoadCallback(draw_my_chart);
	// Callback that draws the pie chart
	function draw_my_chart() {
	  // Create the data table .
	  var data = new google.visualization.DataTable();
	  data.addColumn("string", "language");
	  data.addColumn("number", "Nos");
	  for(i = 0; i < my_2d.length; i++)
	    data.addRow([my_2d[i][0], parseInt(my_2d[i][1])]);
	  // above row adds the JavaScript two dimensional array data into required chart format
	  var options = { pieHole: 0.4,
	    backgroundColor: "transparent",
	    width: 150,
	    height: 150,
	    colors: ["#008000", "#ff0000", "#fcdc8d", "#add8e6", "#a9a9a9", "#000000"],
	    legend: {position: "none"},
	    chartArea:{width:"100%",height:"100%"} };
	
	  // Instantiate and draw the chart
	  var chart = new google.visualization.PieChart(document.getElementById("chart_div"));
	  chart.draw(data, options);
	}
}

function f_dibuixaGrafic3() {   
	

}

function f_dibuixaGrafic() {   
	
	    var paramHeader = $("#jsonHeader").val();
	    var theList = $("#jsonData").val();
	    var jsonHeader = $.parseJSON(paramHeader);
	    var jsonList = $.parseJSON(theList);
        var dataGraf = [];
        dataGraf.push(jsonHeader);

        $.each(jsonList, function(key,val){
        	var element = [];
        	 $.each(val, function(key2,val2){
        		 element.push(parseFloat(val2));
        	 });
	    	dataGraf.push(element);
        });

        var data = google.visualization.arrayToDataTable(dataGraf);
        // Set chart options
        var optionsPieChart = {
                'title' : '',
                is3D : true,
                pieSliceText: 'label',
                tooltip :  {showColorCode: true},
                'width' : 900,
                'height' : 500
            };
            
        var optionsColumns = {
                width: 1800,
                height: 1000,
                legend: { position: 'top', maxLines: 3 },
                bar: { groupWidth: '75%' },
                isStacked: true,
                'explorer': {
                    axis: 'horizontal'
                  },
                  'animation': {
                    duration: 500,
                    easing: 'in',
                    startup:true
                  },
                  hAxis: {
                	  viewWindow: {
                	    min: 2000,
                	    max: 2020
                	  }
                	}
            };
            
        // Instantiate and draw our chart, passing in some options..
//        var chart = new google.visualization.PieChart(document.getElementById('chart_div'));
        var chart = new google.visualization.ColumnChart(document.getElementById('chart_div'));
        chart.draw(data, optionsColumns);
//    }
	
}

function f_dibuixaDashboard(elementId, jsonItems) {
    var items = $.parseJSON(jsonItems);
    
    var dataMacros = [];
    var dadesMacros = [];
    var maxValorY = 0;

    $.each(items, function(key, jsonVal){
        var dataUn = [];
    	var clau = key;
    	var codi = jsonVal.codi;
    	var descrip = jsonVal.descrip;
    	var estil = "color: "+jsonVal.color;
    	var elementMacro = [codi, descrip, estil];
    	dadesMacros.push(elementMacro);
    	var element = ["Any", "Import", { role: 'style' }];
    	dataUn.push(element);
    	
    	var i=1;
    	var lstValors = jsonVal.lstValors;
        $.each(lstValors, function(key, valors) {
        	var element = [parseInt(valors.valorX), parseFloat(valors.valorY), estil];
        	dataUn.push(element);
        })
        dataMacros.push(dataUn);
    });
    
    for (i = 1; i < dataMacros[0].length; i++) {
    	for (u = 0; u < dataMacros.length; u++) {
    		dataMacros[u][i][1] = Math.abs(dataMacros[u][i][1]);
        	if (dataMacros[u][i][1] > maxValorY)	maxValorY = dataMacros[u][i][1];
    	}
    }
    
    $.each(dadesMacros, function(key, valors) {
	    var dataLaboral = dataMacros[key];
	    var data = google.visualization.arrayToDataTable(dataLaboral);
	    
	    var optionsColumns = {
	    	        title: valors[1],
	    	        height: 220,
	    	        legend: { position: 'none' },
	    	        vAxis: { maxValue: maxValorY },
	    	        bar: {
	    	            groupWidth: "90%"
	    	          },
	    	      };
	
	    var chart = new google.visualization.ColumnChart(document.getElementById('div' + elementId + valors[0]));
	    chart.draw(data, optionsColumns);
    })

}

function f_dibuixaDashboardTots() {   
    var jsonItems = $("#jsonItems").val();
    
    var items = $.parseJSON(jsonItems);
    
    var dataTots = [];
    var dataHeaderTots = [];
    dataHeaderTots.push("Anys");
    var dataMacros = [];
    var dadesMacros = [];

    $.each(items, function(key, jsonVal){
        var dataUn = [];
    	var clau = key;
    	var codi = jsonVal.codi;
    	var descrip = jsonVal.descrip;
    	var estil = "color: "+jsonVal.color;
    	dataHeaderTots.push(descrip);
    	var elementMacro = [codi, descrip, estil];
    	dadesMacros.push(elementMacro);
    	var element = ["Any", "Import", { role: 'style' }];
    	dataUn.push(element);
    	
    	var i=1;
    	var lstValors = jsonVal.lstValors;
        $.each(lstValors, function(key, valors) {
        	var element = [parseInt(valors.valorX), parseFloat(valors.valorY), estil];
        	dataUn.push(element);
        })
        dataMacros.push(dataUn);
    });
    dataTots.push(dataHeaderTots);
    
    for (i = 1; i < dataMacros[0].length; i++) {
    	var elementTots = [dataMacros[0][i][0]];
    	for (u = 0; u < dataMacros.length; u++) {
    		elementTots.push(dataMacros[u][i][1]);
    		dataMacros[u][i][1] = Math.abs(dataMacros[u][i][1]);
    	}
    	dataTots.push(elementTots);
    }
    
//    var seriesColors = [];
//	  $.each(dadesMacros, function(key, valors) {
//		  var element = '{'+valors[2]+'}';
//		  seriesColors.push(element);
//	  });
    var optionsColumnsTots = {
	        height: 800,
	        legend: { position: 'none' },
	        isStacked: true,
	        bar: {
	            groupWidth: "90%"
	          },
          series: $.each(items, function(key, jsonVal){
        	  jsonVal.color
          		})
          };

    var dataGraficTots = google.visualization.arrayToDataTable(dataTots);
	var chart = new google.visualization.ColumnChart(document.getElementById('divMacroTots'));
	chart.draw(dataGraficTots, optionsColumnsTots);    
    
    $.each(dadesMacros, function(key, valors) {
	    var dataLaboral = dataMacros[key];
	    var data = google.visualization.arrayToDataTable(dataLaboral);
	    
	    var optionsColumns = {
	    	        title: valors[1],
	    	        height: 220,
	    	        legend: { position: 'none' },
	    	        bar: {
	    	            groupWidth: "90%"
	    	          },
	    	      };
	
	    var chart = new google.visualization.ColumnChart(document.getElementById('divMacro' + valors[0]));
	    chart.draw(data, optionsColumns);
    })

	$('#graficDiv').addClass("d-none");
	$('#divMacroTots').hide();
	$('#divFiltresYGrafic').addClass("d-none");
	$('#cuadreDiv').removeClass("d-none");
	$('#divBotonsX').removeClass("d-none");
	$('#divFiltresYCuadre').removeClass("d-none");

}

function f_creaDashboard() {   
    var paramHeader = $("#jsonHeader").val();
    var theList = $("#jsonData").val();
    var dataList2 = $("#jsonData2").val();
//    var lstItemsGrafic = $("#lstItemsGrafic").val();
    var jsonHeader = $.parseJSON(paramHeader);
//    var jsonList = $.parseJSON(theList);

//    $.each(lstItemsGrafic, function(key,val){
//    	var element = key;
//    	var valor = val;
//    });
    
    
//  var itemsList = $.parseJSON(lstItemsGrafic);
    var itemsList = $.parseJSON(theList);
    var itemsList2 = $.parseJSON(dataList2);
    var dataGraf = [];
    var dataGraf2 = [];
    var capcalera =['Any','Macro','Import'];
    dataGraf.push(capcalera);

//    $.each(itemsList, function(key,val){
//    	var element = [];
//    	element.push(parseFloat(val[0]));
//    	element.push(val[1]);
//    	element.push(parseFloat(val[2]));
//
//    	dataGraf.push(element);
//    });
    dataGraf2.push(jsonHeader);
    
    $.each(itemsList2, function(key,val){
    	var element = [];
    	 $.each(val, function(key2,val2){
    		 element.push(parseFloat(val2));
    	 });
    	dataGraf2.push(element);
    });

//    var data = google.visualization.arrayToDataTable(dataGraf);
    var data = google.visualization.arrayToDataTable(dataGraf2);
    
    // Create a dashboard.
    var dashboard = new google.visualization.Dashboard(
        document.getElementById('dashboard_div'));

    // Create a range slider, passing some options
    var donutRangeSlider = new google.visualization.ControlWrapper({
      'controlType': 'NumberRangeFilter',
      'containerId': 'filter_div',
      'options': {
        'filterColumnLabel': 'Any'
      }
    });

    // Create a pie chart, passing some options
    var pieChart = new google.visualization.ChartWrapper({
      'chartType': 'PieChart',
      'containerId': 'chart_div',
      'options': {
        'width': 300,
        'height': 300,
        'pieSliceText': 'value',
        'legend': 'right'
      }
    });
    
    var filtresSlider = new google.visualization.ControlWrapper({
        'controlType': 'CategoryFilter',
        'containerId': 'filter_div',
        'options': {
            filterColumnIndex: 0,
            ui: {
              labelStacking: 'vertical',
              label: 'Escull Macro:',
              allowTyping: false,
              allowMultiple: false,
            },
        }
      });

    // Create a pie chart, passing some options
    var columnChart = new google.visualization.ChartWrapper({
      'chartType': 'ColumnChart',
      'containerId': 'chart_div',
      'options': {
          width: 1800,
          height: 1000,
          legend: { position: 'top', maxLines: 3 },
          bar: { groupWidth: '75%' },
          isStacked: true,
          'explorer': {
              axis: 'horizontal'
            },
            'animation': {
              duration: 500,
              easing: 'in',
              startup:true
            },
            hAxis: {
          	  viewWindow: {
          	    min: 2000,
          	    max: 2020
          	  }
          	}
      }
    });

    // Establish dependencies, declaring that 'filter' drives 'columnChart',
    // so that the pie chart will only display entries that are let through
    // given the chosen slider range.
    dashboard.bind(filtresSlider, columnChart);

    // Draw the dashboard.
    dashboard.draw(data);
}