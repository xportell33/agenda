package cat.xavi.model;

import java.util.Set;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="TIPUSPROD")
@Getter
@Setter
public class TipusProd {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long coditipus;
    
    private String descrip;
    
    private Integer ordre;
    
    private String grafic;
    
	@OneToMany(mappedBy="tipusProd")
	@OrderBy("ordre")
	private Set<SubTipusProd> subTipusProd;

}
