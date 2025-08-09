package cat.xavi.form;

import java.util.List;

import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.Ciutat;
import cat.xavi.model.DetallOp;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.FamiliaProd;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.Persona;
import cat.xavi.model.PersonaOp;
import cat.xavi.model.PrestecOp;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.Tipus;
import cat.xavi.model.TipusOp;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import cat.xavi.utils.Utils.TipusDetallEnum;
import lombok.Data;

@Data
public class OperacioForm {

	FiltreOperacions filtreOperacions;
	
	private Operacio 			operacio;

	private List<Esdeveniment> 	lstEvents;

	private String 				tipusLlocSel;
	private Long 				ciutatLlocSel;
	private List<String> 		lstTipusLloc;
	private List<Ciutat> 		lstCiutatsLloc;
	private List<Lloc> 			lstLlocs;

	private List<Tipus> 		lstTipus;

	private Long 				tipusOrigenSel;
	private List<TipusOp> 		lstTipusOrigens;
	private List<SubTipusOp> 	lstOrigens;
	private TipusOp 			tipusDestiSel;
	private List<TipusOp> 		lstTipusDestins;
	private List<SubTipusOp> 	lstDestins;
	
	private String 				preuTxt;

	private DetallOp 			detallOp;
	private Long 				codiPrestec;
	private List<String> 			lstOpsPrestec;
	private List<TipusDetallEnum> 		lstTipusDetall;
	private List<DetallOp> 		lstLabelsOp;
	private List<DetallOp> 		lstDetallsOp;
	private List<ItemList> 		lstItemsDetallOp;
	private List<PrestecOp> 	lstPrestecsOp;
	private List<Operacio> 		lstOperacionsPrestec;
	private Double				totalPrestecOp;

	private Long 				personaSel;
	private Long 				personaOpSel;
	private List<PersonaOp> 	lstPersonesOp;
	private List<Persona> 		lstPersones;
	
	private ProducteOp 			producteOp;
	private List<ProducteOp> 	lstProductesOp;
	private Double				totalProducteOp;
	private List<Producte> 		lstProductes;
	private VarietatProd 		varietatProdSel;
	private FamiliaProd 		familiaProdSel;
	private SubTipusProd 		subTipusProdSel;
	private TipusProd 			tipusProdSel;
	private List<TipusProd> 	lstTipusProd;
	private List<SubTipusProd> 	lstSubTipusProd;
	private List<FamiliaProd> 	lstFamiliesProd;
	private List<VarietatProd> 	lstVarietatsProd;
	private List<Producte> 		lstProductesCarta;
	private List<TipusProd> 	lstTipusProductesCarta;
	private List<SubTipusProd> 	lstSubTipusProductesCarta;
	private List<FamiliaProd> 	lstFamiliaProductesCarta;

	private Long 				varietatProdAct;
	private Long 				familiaProdAct;
	private Long 				subTipusProdAct;
	private Long 				tipusProdAct;

}
