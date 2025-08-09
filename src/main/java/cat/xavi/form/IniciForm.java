package cat.xavi.form;

import java.util.ArrayList;
import java.util.List;

import cat.xavi.form.pojo.Compte;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.TipusCompte;
import cat.xavi.model.MacroTipusOp;
import lombok.Data;

@Data
public class IniciForm {

	private EstadTaula 		taulaComparaMes;
	private EstadTaula 		taulaComparaAny;

	private List<TipusCompte> lstTipusComptes;

	private List<Compte> lstComptes;
	private Long idCompteActual;

	private Integer anyEscollit;
	List<Integer> lstAnys = new ArrayList<Integer> ();	

}
