package cat.xavi.form.pojo;

import java.util.List;

import lombok.*;

@Getter
@Setter
public class EstadTaula {
	
	private String			titol;
	private List<ItemList> 	lstCapcaleres;
	
	private List<EstadItem> lstItems;

	private EstadItem 		totals;

}
