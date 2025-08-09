package cat.xavi.model;

import java.io.Serializable;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="PRODUCTESOP9")
@Getter
@Setter
public class ProducteOp implements Serializable {

	private static final long serialVersionUID = 1333344454495244356L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codiprodop;

    @ManyToOne
	@JoinColumn(name="CODIOP")
    private Operacio operacio;
    
    @ManyToOne
    @JoinColumn(name="codiprod", referencedColumnName="codi")
    private Producte producte;
    
    private Double quant;

    private Double preu;

    private Double preuunitat;

    private Integer ordre;

    private Double valoracio;
    
    
	public ProducteOp() {
		this.setProducte(new Producte());
		this.codiprodop = 0L;
		this.getProducte().setCodi(0L);
		this.quant = 1.0;
		this.preu = 0.0;
	}

}
