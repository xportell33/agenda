package cat.xavi.form.pojo;

import java.util.List;

import cat.xavi.model.FamiliaProd;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import lombok.Data;

@Data
public class FiltreProductes {
	private VarietatProd 		varietatProdSel;
	private FamiliaProd 		familiaProdSel;
	private SubTipusProd 		subTipusProdSel;
	private TipusProd 			tipusProdSel;
	private String				envasSel;
	private String				midaSel;
	private String				marcaSel;
	private String				modelSel;
	
	private List<TipusProd> 	lstTipusProd;
	private List<SubTipusProd> 	lstSubTipusProd;
	private List<FamiliaProd> 	lstFamiliesProd;
	private List<VarietatProd> 	lstVarietatsProd;
	
	private List<String>		lstEnvasos;
	private List<String>		lstMides;
	private List<String>		lstMarques;
	private List<String>		lstModels;
	
	private Integer				diesEstadistiques;
}
