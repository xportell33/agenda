package cat.xavi.model.PK;

import java.io.Serializable;
import javax.persistence.*;

import cat.xavi.model.Operacio;
import cat.xavi.model.Producte;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode(of={"operacio", "producte"})
public class ProducteOpPKOLD implements Serializable {
	//default serial version id, required for serializable classes.
	private static final long serialVersionUID = 1L;

//	private Long operacio;
    @ManyToOne
	@JoinColumn(name="CODIOP")
    private Operacio operacio;
    
//	private Long producte;
    @ManyToOne
    @JoinColumn(name="codiprod", referencedColumnName="codi")
    private Producte producte;
}