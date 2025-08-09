package cat.xavi.model;

import java.io.Serializable;
import javax.persistence.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import lombok.Data;

//@Entity
//@Table(name="OPERACIONS_OLD")
@Data
public class OperacioOLD implements Serializable {

	private static final long serialVersionUID = -7967210296050513238L;

	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long codiop;
    
	@ManyToOne
	@JoinColumn(name="origen", referencedColumnName="subtipusop")
	private SubTipusOp origen;
	@Transient
	private String compteIcona;

	@ManyToOne
	@JoinColumn(name="desti", referencedColumnName="subtipusop")
    private SubTipusOp desti;
	@Transient
	private String destiDescrip;

	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
	private Date dia;
    
	@ManyToOne
	@JoinColumn(name="codilloc")
    private Lloc lloc;
	@Transient
	private String llocDescrip;
    
    private String descrip;

    private Double preu;
    
    private Double factor;

//	@OneToMany(mappedBy="operacio")
//	private Set<DetallOp> detallsOp;
//    
//	@OneToMany(mappedBy="operacio")
//	private Set<PersonaOp> personesOp;
//    
//	@OneToMany(mappedBy="operacio")
//	private Set<ProducteOp> productesOp;
    
	@Transient
	private String ingDes;

//    private String ingdes;
    
    private String cobrat;

	@ManyToOne
	@JoinColumn(name="tipus")
    private Tipus tipus;
	@Transient
	private String tipusDescrip;
	@Transient
	private String tipusColor;

    private String vist;
    
	public OperacioOLD() {
		this.preu = 0D;
		this.factor = 1D;
		this.cobrat = "N";
		this.vist = "N";
	}

	public String getCompteIcona() {
		if (origen == null || desti == null) {
			return "";
		} else {
			if (origen.getTipusop().getPrincipal().equals("S")) {			
				return origen.getIcona();
			}
			if (desti.getTipusop().getPrincipal().equals("S")) {			
				return desti.getIcona();
			}
			return "";
		}
	}

	public String getDestiDescrip() {
		if (desti == null) {
			return "-";
		} else {
			return desti.getDescrip();
		}
	}

	public String getLlocDescrip() {
		if (lloc == null) {
			return "-";
		} else {
			return lloc.getNom();
		}
	}

	public String getIngDes() {
		int res = Double.compare(factor,0);
		if (res > 0) {
			return "Ingres";
		} else {
			return "Despesa";
		}
	}

	public String getTipusDescrip() {
		if (tipus == null) {
			return "-";
		} else {
			return tipus.getDescrip();
		}
	}

	public String getTipusColor() {
		if (tipus == null) {
			return "FFFFFF";
		} else {
			return tipus.getColor();
		}
	}

}