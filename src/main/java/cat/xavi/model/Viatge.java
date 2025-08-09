package cat.xavi.model;

import java.io.Serializable;
import javax.persistence.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import lombok.Data;

@Entity
@Table(name="VIATGES")
@Data
public class Viatge implements Serializable {

	private static final long serialVersionUID = -7967210296050513238L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codiviatge;
    
    private String descrip;

	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
	private Date diaini;
    
	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
	private Date diafi;
        
    private Double total;
    
}