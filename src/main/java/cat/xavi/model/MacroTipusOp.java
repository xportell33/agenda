package cat.xavi.model;

import java.util.List;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="MACROTIPUSOP")
@Data
@EqualsAndHashCode
public class MacroTipusOp {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long macrotipusop;
    
    private String descrip;
    
    private Integer ordre;
    
    private String icona;
    
    private String estat;
    
    private String ingdes;

    private String color;

	@OneToMany(mappedBy="macrotipusop")
	private List<TipusOp> tipusOps;

}
