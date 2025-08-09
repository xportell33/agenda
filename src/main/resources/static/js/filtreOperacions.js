
var scriptFiltreOperacions = true;
var amagarFiltre = true;


function f_events_filtreOperacions() {
	$('.js-boto').click(function() {
		if (amagarFiltre) {
			$(this).toggleClass('filtre-boto-selected');
			
			if ($(this).hasClass('filtre-boto-selected')) {
				$(this).find('.js-data').removeClass('d-none');		
				$('#' + $(this).data("filtre")).val(true);
			} else {
				$(this).find('.js-data').addClass('d-none');
				$('#' + $(this).data("filtre")).val(false);
				if ($(this).find('#filtreMacro') != undefined) {
					$('#filtreMacro').selectpicker('selectAll');
					 f_cercaOperacions();	
				} else if ($(this).find('.js-data').val() != '%') {
					$(this).find('.js-data').val('%');
					 f_cercaOperacions();	
				}
			}
		} else {
			amagarFiltre = true;
		}
	});
	
	$('.js-data').click(function() {
		amagarFiltre = false;
//		event.stopPropagation();
	});
	
	$('.js-data').change(function() {
		 f_cercaOperacions();
	});

	$('[name=categoria]').change(function() {
	    var searchIDs = $("[name='categoria']:checked").map(function(){
	        return $(this).val();
	      }).get();
	    $('#lstCategoriesEscollides').val(searchIDs);
	    
	    f_cercaOperacions();
	});
}

