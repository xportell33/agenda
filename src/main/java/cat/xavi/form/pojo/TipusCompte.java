package cat.xavi.form.pojo;

import java.util.List;

import cat.xavi.model.TipusOp;
import lombok.*;

@Getter
@Setter
public class TipusCompte {
	
	private TipusOp tipusOp;

	private Double total;
	private Double pendent;
	
	private List<Compte> lstComptes;

	public TipusCompte (TipusOp tipusOp) {
		this.tipusOp = tipusOp;		
		this.total = 0.0;
		this.pendent = 0.0;
	}
		
}
