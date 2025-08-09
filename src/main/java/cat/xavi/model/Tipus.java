package cat.xavi.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="TIPUS")
@Data
public class Tipus {
    @Id
    private String tipus;
    
    private Integer ordre;
    
    private String descrip;
    
    private String usuari;
    
    private String ingdes;
    
    private String color;
    private String lletra;

    private Integer actiu;

}
