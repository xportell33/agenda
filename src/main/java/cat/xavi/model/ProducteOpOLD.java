package cat.xavi.model;

import java.io.Serializable;

import javax.persistence.*;

import cat.xavi.model.PK.ProducteOpPKOLD;
import lombok.*;

@Entity
@Table(name="PRODUCTESOP")
@Getter
@Setter
public class ProducteOpOLD implements Serializable {

	private static final long serialVersionUID = 1333344454495244356L;

//	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
//    private Long codiprodop;

	@EmbeddedId
	private ProducteOpPKOLD id;

//    @ManyToOne
//	@JoinColumn(name="codiop")
//    private Operacio operacio;
//
//	@ManyToOne
//	@JoinColumn(name="codiprod", referencedColumnName="codi")
//    private Producte producte;

    private Double quant;

    private Double preu;

    private Integer ordre;

    private Double valoracio;
    
    
	public ProducteOpOLD() {
		this.id = new ProducteOpPKOLD();
		this.id.setProducte(new Producte());
		this.id.getProducte().setCodi(0L);
//		this.setProducte(new Producte());
//		this.getProducte().setCodi(0L);
		this.quant = 1.0;
		this.preu = 0.0;
	}

}
