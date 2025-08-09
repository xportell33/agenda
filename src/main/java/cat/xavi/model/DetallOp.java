package cat.xavi.model;

import java.io.Serializable;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="DETALLOP9")
@Getter
@Setter
public class DetallOp implements Serializable {

	private static final long serialVersionUID = 2169220459616542187L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codidetallop;

    @ManyToOne
	@JoinColumn(name="CODIOP")
    private Operacio operacio;
    
    private Integer codidetall;

    private String tipusdetall;

    @Transient
    private String descrip;
    
    private String texte;
    
    private Double numero;

    @Transient
    private String color;

    public DetallOp () {
    	this.setTipusdetall("0");
    	this.setCodidetall(1);
    }

    public String getColor() {
    	return "#" + Integer.toHexString(this.numero.intValue());
    }
}
