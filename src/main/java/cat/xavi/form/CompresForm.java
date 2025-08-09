package cat.xavi.form;

import java.util.List;

import cat.xavi.form.pojo.DadesItemCompra;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreProductes;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.form.pojo.ItemTree;
import cat.xavi.form.pojo.Periode;
import cat.xavi.model.Compra;
import cat.xavi.model.FamiliaProd;
import cat.xavi.model.ItemCompra;
import cat.xavi.model.Lloc;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import lombok.Data;

@Data
public class CompresForm {
	private String 			accio;

	private List<Compra>		lstCompres;

	private Long 				codiSelected;
	private Compra				main;
	private String 				tipusLlocSel;
	private List<String> 		lstTipusLloc;
	private List<Lloc> 			lstLlocs;
	private Boolean 			teItems;

	private ItemCompra			itemCompra;
	private List<ItemTree> 		lstItemsTipus;
	private List<ItemCompra> 	lstItemsCompra;
	private List<DadesItemCompra> 	lstDadesItemsCompra;
	
	
	
	private String 			errorMsg;
	
	private Producte 		lloc;

	private List<Producte> 	lstItems;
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
	
	private List<Integer>	lstAnys;
	private Periode			periode1;	
	private Periode			periode2;	
	private EstadTaula 		taula;

	private List<Object[]> 	lstDespesesPerSubTipusProd;

}
