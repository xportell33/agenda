package cat.xavi.form.pojo;

import java.util.List;

import cat.xavi.model.TipusOp;
import lombok.*;

@Getter
@Setter
public class EstadTipusOp {
	
	private TipusOp tipusOp;
	
	private List<EstadMes> lstMesos;
	
	private List<EstadTipusOp> lstTipusOp;
}
