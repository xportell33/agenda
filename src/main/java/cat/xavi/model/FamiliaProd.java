package cat.xavi.model;

import java.util.Set;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="FAMILIAPROD")
@Getter
@Setter
public class FamiliaProd {
    @ManyToOne
	@JoinColumn(name="codisubtipus")
    private SubTipusProd subTipusProd;
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long codifamilia;
    
    private String descrip;
    
    private String imatge;
    
    private Integer ordre;
    
	@OneToMany(mappedBy="familiaProd")
	@OrderBy("ordre")
	private Set<VarietatProd> varietatsProd;
}
