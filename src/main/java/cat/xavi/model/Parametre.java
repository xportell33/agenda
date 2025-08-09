package cat.xavi.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="PARAMETRES")
@Data
public class Parametre {
    @Id
    private String parametre;
    
    private String valor;

}
