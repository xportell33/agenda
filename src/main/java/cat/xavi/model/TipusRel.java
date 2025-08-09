package cat.xavi.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="TIPUSREL")
@Data
public class TipusRel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    @ManyToOne
	@JoinColumn(name="tipusop")
	private TipusOp tipusOp;

	private String tipuslloc;

}
