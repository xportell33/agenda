package cat.xavi.form.pojo;

import cat.xavi.model.SubTipusOp;
import lombok.*;

@Getter
@Setter
public class Compte {
	
	private SubTipusOp subTipusOp;

	private Double pendent;
	private Double total;
	private Double totalEuros;
	
	public Compte (SubTipusOp subTipusOp) {
		this.subTipusOp = subTipusOp;		
		this.pendent = 0.0;
		this.total = 0.0;
		this.totalEuros = 0.0;
	}
		
}
