package cat.xavi.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.*;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Entity
@Table(name="PRESTECS")
@Data
public class Prestec implements Serializable {

	private static final long serialVersionUID = -7967210296050513238L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codiprestec;

    private String descrip;

	@DateTimeFormat (pattern="dd/MM/yyyy") 
	private Date diaini;

	@DateTimeFormat (pattern="dd/MM/yyyy") 
	private Date diafi;

	@ManyToOne
	@JoinColumn(name="persona", referencedColumnName="codiperso")
	private Persona persona;
	
    private String estat;
    
    @Transient
    private Double total;
    
}