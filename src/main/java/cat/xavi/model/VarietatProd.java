package cat.xavi.model;

import java.util.Set;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="VARIETATPROD")
@Getter
@Setter
public class VarietatProd {
    @ManyToOne
	@JoinColumn(name="codifamilia")
    private FamiliaProd familiaProd;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codivarietat;
    
    private String descrip;
    
    private String imatge;
    
    private Integer ordre;

    private String unitat;

	@OneToMany(mappedBy="varietatProd")
	@OrderBy("nom")
	private Set<Producte> productes;
	
}
