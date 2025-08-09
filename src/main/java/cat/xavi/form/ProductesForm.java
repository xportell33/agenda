package cat.xavi.form;

import java.util.List;

import cat.xavi.form.pojo.FiltreProductes;
import cat.xavi.form.pojo.ItemEstadProd;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.FamiliaProd;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import lombok.Data;

@Data
public class ProductesForm {

	private String 			accio;
	private String 			origen;
	private Long 			codiSelected;
	private Long 			codiOpSelected;
	private String 			errorMsg;
	
	private Producte 		lloc;
	private Boolean 		teOperacions;

	private List<Producte> 	lstItems;
	private List<Producte> 	lstProductes;
	private Boolean 		mostrarBotons;
	private Boolean 		mostrarBotoEditar;
	private Boolean 		mostrarBotoCopiar;
	private Boolean 		mostrarBotoCopiarTot;
	private Boolean 		mostrarBotoAfegir;
	
	private FiltreProductes	filtre;
	
	private Producte		producte;

	private List<String> 	lstMarques;
	private List<String> 	lstModels;
	private List<String> 	lstEnvasos;
	private List<String> 	lstMides;
	private List<ItemList> 	lstVarietats;
	
	private List<TipusProd> 	lstTipusProd;
	private List<SubTipusProd> 	lstSubTipusProd;
	private List<FamiliaProd> 	lstFamiliesProd;
	private List<VarietatProd> 	lstVarietatsProd;
	
	private ProducteOp			producteOp;
	private List<ProducteOp>	lstOperacionsProd;
	private List<ItemList> 		lstItemsLlocs;
	
	private List<ItemEstadProd> lstEstadMarca;	
}
