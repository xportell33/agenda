package cat.xavi.model;

import java.util.Date;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="PERSONES")
@Data
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long codiperso;
    
    private String nick;
    private String nom;
    private String cognom1;
    private String cognom2;
    
    private String direccio;
    private String cp;
    
    @Transient
    private String inicials;
    
	@ManyToOne
	@JoinColumn(name="cciutat", referencedColumnName="codiciutat")
    private Ciutat ciutat;

    private String foto;

    private Date datanaixement;

    private Integer actiu;

	public String getInicials() {
		if (this.cognom1 == null || this.cognom1.equals("")) {
			return this.nom.substring(0,1);
		} else {
			return this.nom.substring(0,1)+this.cognom1.substring(0,1);
		}
	}

	public String getNomCognom() {
		String nomCognom = this.nom;
		if (this.cognom1 == null || this.cognom1.equals("")) {
		} else {
			nomCognom += ' ' + this.cognom1;
		}
		return nomCognom;
	}
}
