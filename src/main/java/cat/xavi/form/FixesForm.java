package cat.xavi.form;

import java.util.List;

import cat.xavi.model.Ciutat;
import cat.xavi.model.Fixes;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.Tipus;
import cat.xavi.model.TipusOp;
import lombok.Data;

@Data
public class FixesForm {

	private String accio;
	private Long codiSelected;
	
	private Fixes fix;
	private List<String> 		lstPeriodes;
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

	private List<TipusOp> 		lstTipusOp;
	private List<Fixes> 		lstFixes;
	private List<Fixes> 		lstFixesInactius;

	private Long			codiOpSelected;
	private List<Operacio> lstOperacionsFix;

}
