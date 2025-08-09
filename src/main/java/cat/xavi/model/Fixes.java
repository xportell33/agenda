package cat.xavi.model;

import java.io.Serializable;
import javax.persistence.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import lombok.Data;

@Entity
@Table(name="OP_FIXES")
@Data
public class Fixes implements Serializable {

	private static final long serialVersionUID = -7967210296050513238L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codifix;
    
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

	@ManyToOne
	@JoinColumn(name="codilloc")
    private Lloc lloc;
	@Transient
	private String llocDescrip;
    
	@Column(name="descripcio")
    private String descrip;

	private String periode;
	
    private Double preu;
    
	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
	private Date dia_cobrar;
    
	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
	private Date dia_fet;
        
	@ManyToOne
	@JoinColumn(name="tipus")
    private Tipus tipus;
	@Transient
	private String tipusDescrip;
	@Transient
	private String tipusColor;
	@Transient
	private String tipusLletra;

    private String actiu;
    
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

}