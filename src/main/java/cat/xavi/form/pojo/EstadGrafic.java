package cat.xavi.form.pojo;

import java.util.List;

import lombok.*;

@Getter
@Setter
public class EstadGrafic {
	
	private String			titol;
	private List<ItemList> 	lstCapcaleres;
	
	private List<EstadItem> lstItems;
	private List<ItemGrafic> lstItemsGrafic;

	private EstadItem 		totals;

}
