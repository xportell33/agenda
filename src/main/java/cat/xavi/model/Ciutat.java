package cat.xavi.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="CIUTATS")
@Data
public class Ciutat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long codiciutat;
    
    private String ciutat;
    
    private String provincia;
    
    private String pais;

}
