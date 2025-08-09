package cat.xavi.model;

import java.io.Serializable;

import javax.persistence.*;

import cat.xavi.model.PK.DetallOpPKOLD;
import lombok.*;

@Entity
@Table(name="DETALLOP")
@Getter
@Setter
public class DetallOpOLD implements Serializable {

	private static final long serialVersionUID = 2169220459616542187L;

	@EmbeddedId
	private DetallOpPKOLD id;

    private String tipusdetall;

    @Transient
    private String descrip;
    
    private Long modus;
    
    private String texte;
    
    private Double numero;
    
    private Integer ordre;
    
    public DetallOpOLD () {
    	this.id = new DetallOpPKOLD();
    	this.id.setCodidetall(1L);
    	this.setTipusdetall("0");
    }

}
