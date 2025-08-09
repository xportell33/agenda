package cat.xavi.model;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="ESDEVENIMENTS_PERSONES")
@Data
@EqualsAndHashCode
public class EsdevenimentPersona {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codipersoevent;

    @ManyToOne
	@JoinColumn(name="codievent")
    private Esdeveniment event;

	@ManyToOne
	@JoinColumn(name="codiperso")
    private Persona persona;

}
