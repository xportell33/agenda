$(document).ready(function(){   
	
    google.load('visualization', '1.0', {
        'packages' : [ 'corechart' ]
    });
    // Set a callback to run when the Google Visualization API is loaded.
    google.setOnLoadCallback(drawChart);
    // Callback that creates and populates a data table,
    // instantiates the pie chart, passes in the data and
    // draws it.
    function drawChart() {
        // Create the data table.
        
//	    var theList = [[${estadisticaForm.pieDataList}]]
	    var theList = $("#pieDataList");
        var elementHead = ["Country", "Area(square km)"];
        var dataGraf = [];
        dataGraf.push(elementHead);
	    for (i = 0; i < theList.length; i++) {
	    	var elementPie = [theList[i].key, parseFloat(theList[i].value)];
	    	dataGraf.push(elementPie);
	    };
        
        var data = google.visualization.arrayToDataTable(dataGraf);
        // Set chart options
        var options = {
            'title' : 'Area-wise Top Seven Countries in the World',
            is3D : true,
            pieSliceText: 'label',
            tooltip :  {showColorCode: true},
            'width' : 900,
            'height' : 500
        };
        // Instantiate and draw our chart, passing in some options.
        var chart = new google.visualization.PieChart(document.getElementById('chart_div'));
        chart.draw(data, options);
    }
	
});

