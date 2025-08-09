package cat.xavi.model.PK;

import java.io.Serializable;
import javax.persistence.*;

import cat.xavi.model.Operacio;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode(of={"operacio", "codidetall"})
public class DetallOpPKOLD implements Serializable {
	//default serial version id, required for serializable classes.
	private static final long serialVersionUID = 1L;

    @ManyToOne
	@JoinColumn(name="CODIOP")
    private Operacio operacio;
    
    private Long codidetall;
}