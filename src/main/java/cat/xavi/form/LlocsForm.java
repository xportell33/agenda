package cat.xavi.form;

import java.util.List;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.Ciutat;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.ProducteOp;
import lombok.Data;

@Data
public class LlocsForm {

	private String accio;
	private Long codiSelected;
	private String tipusSelected;
	private String errorMsg;
	
	private Lloc lloc;
	private Boolean teOperacions;

//	private List<Lloc> llocs;
//	private List<SubTipusOp> subTipusOps;
//	private List<Tipus> tipuss;
	
	private List<String> lstTipusLloc;
	private List<ItemList> lstItemsTipusLloc;
	private List<Ciutat> lstCiutats;
	private List<ItemList> lstItemsCiutats;
	private List<Lloc> lstItems;
	private List<Lloc> lstLlocsPerCiutat;

	private List<Operacio> lstOperacionsLloc;
	private List<ProducteOp> lstProductesOpCarta;

}
