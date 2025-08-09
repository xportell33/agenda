package cat.xavi.form.pojo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.*;

@Getter
@Setter
public class DadesItemCompra {
	
	private Long	codiitemcompra;

    private Long	codiprod;
    private String	descprod;

	@DateTimeFormat (pattern="dd/MM/yyyy") 
	private Date 	dia;

    private Long	codilloc;
    private String	desclloc;

    private Double	preu;
	
	public DadesItemCompra(Long	codiitemcompra, Long codiprod, String descprod, Date dia, Long codilloc, String desclloc, Double	preu) {
		this.codiitemcompra = codiitemcompra;
		this.codiprod = codiprod;
		this.descprod = descprod;
		this.dia = dia;
		this.codilloc = codilloc;
		this.desclloc = desclloc;
		this.preu = preu;
	}

}
