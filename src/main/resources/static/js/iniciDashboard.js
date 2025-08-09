var configGraphMacroPerMes;

$(document).ready(function(){   

//	$('.select-triaAny').click(function() {
//		refrescaMacroPerMes();
//		
//	});
	
    setInterval(function() {
		  $('.dia').text(moment().format('DD MMMM'));
		  $('.hora').text(moment().format('HH:mm:ss'));
  }, 1000);


	function refrescaMacroPerMes (valorAny) {
	    var urlBase = $(location).attr('href');
//		var dataForm = "anyActual=" + valorAny;
		var dataForm = $('#iniciForm').serialize();

		$.ajax({
			url : urlBase + "graphMacroPerMes",
			data: dataForm,
		    method: "GET",
		    success: function(data) {
    			var labelsTipusOp = [];
    			var etiquetes = [];
    			var valors = [];
    			var stackGroup = [];
    			var dynamicColors = [];
    			var dades = JSON.parse(data);
    			$.each(dades, function(i, item) {
	    			$.each(item, function(u, item2) {
	    				labelsTipusOp.push(item2.label);
	    				stackGroup.push(item2.grup);
	    				valors.push(item2.data);
	    				dynamicColors.push(item2.color);
	    		      });		    				
		        });
    			
    			var datasetBar = [];
    			for (i = 0; i < labelsTipusOp.length; i++) { 
    				datasetBar[i] = {	
    						label: labelsTipusOp[i], 
    						stack: stackGroup[i],
    						borderColor: dynamicColors[i], 
    						backgroundColor: dynamicColors[i], 
    						fill: false, 
    						data: valors[i]
    				}
		        }    			

    			console.log(datasetBar);
    			
    			window.graphMacroPerMes.data.datasets = datasetBar;

    			window.graphMacroPerMes.update();
			}
		});

	}	

	$('.tab-compte').click(function() {
		$('#idCompteActual').val($(this).data("idcompte"));
	    $.blockUI({ css: { 
	        border: 'none', 
	        padding: '15px', 
	        backgroundColor: '#000', 
	        '-webkit-border-radius': '10px', 
	        '-moz-border-radius': '10px', 
	        opacity: .5, 
	        color: '#fff' 
	    } }); 

//	    $('#iniciForm').submit();		
	    
		 var dataForm = $('#iniciForm').serialize();
		 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
		
		 $.ajax({
			 url: contextBaseUrl + "operacions",
			 data: dataForm,
			 dataType: 'html',
			 cache: false ,
			 success: f_refrescaMain
		 });	
	});

//	var anyActual = (new Date()).getFullYear();
//	 var dataForm = $('#iniciForm').serialize();
//	 var contextBaseUrl = $(location).attr('origin') + $(location).attr('pathname');
//	
//	   var i;
//	   var any = 1988;
//	   var labelsAnys = [];
//	   for (i = 0; i < (anyActual - 1988); i++) { 
//		   labelsAnys[i] = any;
//		   any++;
//	   }
	   
//	var ctx = document.getElementById("barsTotsAnys");
//	var myChart = new Chart(ctx, {
//	    type: 'line',
//	    data: {
//	        labels: labelsArray,
//	        datasets: [{
//	            label: 'Habitatge',
//	            data: formattedListArray1,
//	            fill: false,
//	            borderColor: 'rgba(255,99,132,1)',
//	            borderWidth: 1
//	        },{
//	        	label: 'Bars & Restaurants',
//	            data: formattedListArray2,
//	            borderColor: 'rgba(75, 192, 192, 1)',
//	            fill: false,
//	            borderWidth: 1
//	        }]
//	    },
//	    options: {
//	        maintainAspectRatio : false
//	    }
//	});
	
//   Chart.plugins.unregister(ChartDataLabels);
//    var urlBase = $(location).attr('href');
//
//
//    generaMacroPerMes(anyActual - 1)	
//	generaPieChart("#pieAny0", anyActual - 1);
//	generaPieChart("#pieAny1", anyActual - 2);
//	generaPieChart("#pieAny2", anyActual - 3);
//	
//	$.ajax({
//		url : urlBase + "graphDespesesMacroPerTotsAnys",
//	    method: "GET",
//	    success: function(data) {
//	    			console.log(data);
//	    			var labelsTipusOp = [];
//	    			var etiquetes = [];
//	    			var valors = [];
//	    			var stackGroup = [];
//	    			var dynamicColors = [];
//	    			var dades = JSON.parse(data);
//	    			$.each(dades, function(i, item) {
//		    			$.each(item, function(u, item2) {
//		    				labelsTipusOp.push(item2.label);
//		    				valors.push(item2.data);
//		    				dynamicColors.push(item2.color);
//		    		      });		    				
//    		        });
////	    			console.log(labelsTipusOp);
////	    			console.log(valors);
////	    			console.log(stackGroup);
//
//	    			var datasetBar = [];
//	    			var datasetPie = [];
//	    			for (i = 0; i < labelsTipusOp.length; i++) { 
//	    				datasetBar[i] = {	
//	    						label: labelsTipusOp[i], 
//	    						stack: stackGroup[i],
//	    						borderColor: dynamicColors[i], 
//	    						backgroundColor: dynamicColors[i], 
//	    						fill: false, 
//	    						data: valors[i]
//	    				}
//			        }
//
//	  		      var chartBarData = {
//	  			        labels: labelsAnys,
//	  			        datasets : 	datasetBar
//	  			      };
//
//	  		      var ctx2 = $("#barsTotsAnys");
//	  		      var barsTotsAnys = new Chart(ctx2, {
//				        type: 'line',
//				        data: chartBarData,
//		  		        options: {
//				        }
//	  		      });
//	
//	    	},
//		    error: function(data) {console.log(data);}
//	   });	
});

function generaMacroPerMes (valorAny) {
    var urlBase = $(location).attr('href');
//	var dataForm = "anyActual=" + valorAny;
	var dataForm = $('#iniciForm').serialize();

	var labelsMesos =["Gener", "Febrer", "Març", "Abril", "Maig", "Juny", "Juliol", "Agost", "Setembre", "Octubre", "Novembre", "Desembre"];
	
	$.ajax({
		url : urlBase + "graphMacroPerMes",
		data: dataForm,
	    method: "GET",
	    success: function(data) {
//	    			console.log(data);
	    			var labelsTipusOp = [];
	    			var etiquetes = [];
	    			var valors = [];
	    			var stackGroup = [];
	    			var dynamicColors = [];
	    			var dades = JSON.parse(data);
	    			$.each(dades, function(i, item) {
		    			$.each(item, function(u, item2) {
		    				labelsTipusOp.push(item2.label);
		    				stackGroup.push(item2.grup);
		    				valors.push(item2.data);
		    				dynamicColors.push(item2.color);
		    		      });		    				
    		        });
//	    			console.log(labelsTipusOp);
//	    			console.log(valors);
//	    			console.log(stackGroup);

	    			var datasetBar = [];
	    			var datasetPie = [];
	    			for (i = 0; i < labelsTipusOp.length; i++) { 
	    				datasetBar[i] = {	
	    						label: labelsTipusOp[i], 
	    						stack: stackGroup[i],
	    						borderColor: dynamicColors[i], 
	    						backgroundColor: dynamicColors[i], 
	    						fill: false, 
	    						data: valors[i]
	    				}
			        }

	  		      var chartBarData = {
	  			        labels: labelsMesos,
	  			        datasets : 	datasetBar
	  			      };

	  		      var ctx = $("#barsPerMes");
	  		      configGraphMacroPerMes = {
					        type: 'bar',
					        data: chartBarData,
			  		        options: {
			  		            title: {display: false,
			  		            		text: valorAny,
			  		            		fontSize: 22,
			  		            		fontStyle: 'bold'},
					            scales: {
						                xAxes: [{
						                    stacked: true
						                }],
						                yAxes: [{
						                    stacked: true
						                }]
					            }
					        }	  		    		  
	  		      	}
	  		      window.graphMacroPerMes = new Chart(ctx, configGraphMacroPerMes);
	
	    	},
		    error: function(data) {console.log(data);}
	   });
}

function generaPieChart (element, valorAny) {
    var urlBase = $(location).attr('href');
	var dataForm = "anyActual=" + valorAny;
	
	$.ajax({
		url : urlBase + "graphDespesesMacroPerAny",
		data: dataForm,
	    method: "GET",
	    success: function(data) {
	    			var labelsTipusOp = [];
	    			var etiquetes = [];
	    			var valors = [];
	    			var stackGroup = [];
	    			var dynamicColors = [];
	    			var dades = JSON.parse(data);
	    			$.each(dades, function(i, item) {
		    			$.each(item, function(u, item2) {
		    				labelsTipusOp.push(item2.label);
		    				valors.push(item2.valor);
		    				dynamicColors.push(item2.color);
		    		      });		    				
    		        });

	    			var chartPieData = {
	    					labels: labelsTipusOp,
			  		        datasets : [{
					        			data: valors,
			    						borderColor: 		dynamicColors, 
			    						backgroundColor:	dynamicColors
					        	}]
					};

//	    			console.log(chartPieData);
				    var ctx = $(element);
		  		    var barGraph = new Chart(ctx, {
		  		        type: 'pie',
		  		        data: chartPieData, 
		  		        plugins: [ChartDataLabels],
		  		        options: {
		  		            title: {display: true,
		  		            		text: valorAny,
		  		            		fontSize: 22,
		  		            		fontStyle: 'bold'},
			  		        legend: {display: false},
			  		        plugins: {
			  		        	datalabels: {
				  		        	color: 'white',
			  		        		formatter: (value, ctx) => {	
				  		              let sum = 0;
				  		              let dataArr = ctx.chart.data.datasets[0].data;
				  		              dataArr.map(data => {
				  		                  sum += data;
				  		              });
				  		              let percentage = (value*100 / sum).toFixed(0)+"%";
				  		              return percentage;
			  		        		}
			  		        	}
			  		        }
		  		        }
		  		    });

	    		},
		    error: function(data) {console.log(data);}
	  });
	
}

function mostraPantallaOperacions(data, status) {
    if (status == 'success'){
    	var novaPantalla = $(data).find('.main').html();
    	var pantallaActual = $(".main");
    	taulaActual.html(novaTaula);   
	 } else {
		 alert("Error a la Prova!");
	 }
}

//function refrescaTaulaOperacions(data, status) {
//    if (status == 'success'){
//    	var novaTaula = $(data).find('#divTaulaOperacions').html();
//    	var taulaActual = $("#divTaulaOperacions");
//    	taulaActual.html(novaTaula);   
//        f_eventsTaulaOperacions();
//	 } else {
//		 alert("Error a la Prova!");
//	 }
//}
//
//function f_eventsTaulaOperacions () {
//	
//}
