package cat.xavi.model;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="PRESTECSOP")
@Data
@EqualsAndHashCode
public class PrestecOp {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codiprestecop;

    private Long codiprestec;
	
//    private Long codiopmaster;
	
	@ManyToOne
	@JoinColumn(name="codiopmaster")
    private Operacio operaciomaster;
	
	@ManyToOne
	@JoinColumn(name="codiopdetall")
    private Operacio operaciodetall;

}
