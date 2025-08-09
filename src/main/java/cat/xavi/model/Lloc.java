package cat.xavi.model;

import javax.persistence.*;

import lombok.Data;

@Entity
@Table(name="LLOCS")
@Data
public class Lloc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codilloc;
    
    private String nom;
    
    private String tipuslloc;

    private String direccio;
    
    private String codipostal;
    
    @ManyToOne
	@JoinColumn(name="CODICIUTAT")
    private Ciutat ciutat;

    @Transient
    private String nomCiutat;
    
    @Transient
    private String nomPais;

    private Boolean agenda;
    
    private String estat;
    
    private String telefon;
    
    private String comentari;

//    @ManyToOne
//	@JoinColumn(name="tipuslloc")
//    private TipusRel tipusRel;

    
	public String getNomCiutat() {
		if (ciutat == null) {
			return "-";
		} else {
			return ciutat.getCiutat();
		}
	}

	public String getNomPais() {
		if (ciutat == null) {
			return "-";
		} else {
			return ciutat.getPais();
		}
	}

}
