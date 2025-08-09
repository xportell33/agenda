package cat.xavi.model;

import java.io.Serializable;
import javax.persistence.*;

import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Entity
@Table(name="OPERACIONS")
@Data
public class OperacioEsdeveniment implements Serializable {

	private static final long serialVersionUID = -7967210296050513238L;

	@ManyToOne
	@JoinColumn(name="codievent")
    private Esdeveniment event;	

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
	@Transient
	private String destiIcona;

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

	@Transient
    private Double preuMostrar;

	@Transient
    private Double saldo;

	@OneToMany(mappedBy="operacio")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<DetallOp> detallsOp;
    
	@OneToMany(mappedBy="operaciomaster")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<PrestecOp> prestecsOp;
    
	@OneToMany(mappedBy="operaciodetall")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<PrestecOp> prestecsOpDetall;
    
	@OneToMany(mappedBy="operacio")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<PersonaOp> personesOp;
//	@OneToMany
//	@JoinColumn(name="cod_des", referencedColumnName="cod_des_dges")
//	private Set<DGESLocale> centreLocales;
	
//	@Transient
//	private List<PersonaOp> lstPersonesOp;
	
	@OneToMany(mappedBy="operacio")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<ProducteOp> productesOp;
    
    private String cobrat;

	@ManyToOne
	@JoinColumn(name="tipus")
    private Tipus tipus;
	@Transient
	private String tipusDescrip;
	@Transient
	private String tipusColor;
	@Transient
	private String tipusLletra;
	@Transient
	private String prestecSN;
	@Transient
	private String estatPrestec;

    private String vist;
    
	public OperacioEsdeveniment() {
		this.preu = 0.0;
		this.factor = -1.0;
		this.cobrat = "S";
		this.vist = "S";
	}

	public OperacioEsdeveniment(Esdeveniment event) {
		this.event = event;
		this.dia = event.getStart();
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

	public String getDestiIcona() {
		if (origen == null || desti == null) {
			return "";
		} else {
			return desti.getTipusop().getIcona();
		}
	}

	public String getLlocDescrip() {
		if (lloc == null) {
			return "-";
		} else {
			return lloc.getNom();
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
			return "#FFFFFF";
		} else {
			return tipus.getColor();
		}
	}

	public String getTipusLletra() {
		if (tipus == null) {
			return "#FFFFFF";
		} else {
			return tipus.getLletra();
		}
	}

	public String getPrestecSN() {
		if (this.origen.getCredit().equals("P") || this.desti.getCredit().equals("P") ) {
			return "S";
		}
		return "N";
	}

	public String getEstatPrestec() {
		Double totalPrestecDetall = 0.0;
		Double totalPrestecMaster = 0.0;
		
		for (PrestecOp preOp : this.prestecsOp) {
			totalPrestecDetall += (preOp.getOperaciodetall().getPreu() / Math.abs(preOp.getOperaciodetall().getFactor()));			
		}
		for (PrestecOp preOp : this.prestecsOpDetall) {
			totalPrestecMaster += (preOp.getOperaciomaster().getPreu() / Math.abs(preOp.getOperaciomaster().getFactor()));			
		}
		if (totalPrestecMaster == 0.0 && totalPrestecDetall == 0.0) {
			return "Pendent";
		} else if (totalPrestecMaster >= this.preu * Math.abs(this.factor) || totalPrestecDetall >= this.preu * Math.abs(this.factor)) {
			return "Tornat";
		} else {
			return "Mig";
		}
	}

	public Double getPreuMostrar() {
//		if (idCompteActual == 0 || operacio.getOrigen().getSubtipusop().equals(idCompteActual) || (operacio.getOrigen().getLligat() != null && operacio.getOrigen().getLligat().equals(idCompteActual))) {
			if (this.factor > 0.0) {
				return this.preu;
			} else {
				return this.preu * (-1.0);				
			}
//		} else {
//			if (operacio.getFactor() > 0.0) {
//				preuMostrar = (operacio.getPreu() * (-1.0));				
//			} else {
//				preuMostrar = (operacio.getPreu());
//			}
//		}
	}

//	public List<PersonaOp> getLstPersonesOp() {
//		if (this.personesOp == null) return null;
//		else {
//			List<PersonaOp> oList = new ArrayList<PersonaOp>(personesOp);
//			return oList;
//		}
//	}
}