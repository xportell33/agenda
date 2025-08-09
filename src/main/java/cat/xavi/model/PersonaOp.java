package cat.xavi.model;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="PERSONESOP9")
@Data
@EqualsAndHashCode
public class PersonaOp {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codipersoop;

    @ManyToOne
	@JoinColumn(name="codiop")
    private Operacio operacio;

	@ManyToOne
	@JoinColumn(name="codiperso")
    private Persona persona;

}
