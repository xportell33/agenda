package cat.xavi.model;

import java.util.Set;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="SUBTIPUSPROD")
@Getter
@Setter
public class SubTipusProd {
    @ManyToOne
	@JoinColumn(name="coditipus")
    private TipusProd tipusProd;
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long codisubtipus;
    
    private String descrip;
    
    private Integer ordre;
    
    private String icon;
    
	@OneToMany(mappedBy="subTipusProd")
	@OrderBy("ordre")
	private Set<FamiliaProd> familiesProd;
    
}
