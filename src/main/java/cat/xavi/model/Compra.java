package cat.xavi.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;
import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Entity
@Table(name="COMPRES")
@Data
public class Compra implements Serializable {

	private static final long serialVersionUID = -7967210296050513238L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codicompra;

    private String descripcio;

	@DateTimeFormat (pattern="dd/MM/yyyy") 
	private Date dia;

	@OneToMany(mappedBy="compra")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<ItemCompra> itemsCompra;
	
    private String estat;
    
    @ManyToOne
    @JoinColumn(name="codilloc")
    private Lloc lloc;

    private String estatlloc;
    
    private Integer diescerca;
}