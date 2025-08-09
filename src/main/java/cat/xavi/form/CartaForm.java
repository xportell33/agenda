package cat.xavi.form;

import java.util.List;

import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import lombok.Data;

@Data
public class CartaForm {

	private List<Producte> lstProductesCarta;
	private List<ProducteOp> lstProductesOpCarta;

}
