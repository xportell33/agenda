package cat.xavi.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import com.google.api.services.people.v1.model.Name;
import com.google.api.services.people.v1.model.Nickname;
import com.google.api.services.people.v1.model.Person;

import lombok.*;

@Entity
@Table(name="CONTACTES")
@Data
public class Contacte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long 	codicontacte;
    private String 	resourcename;
    
    private String 	nick;
    private String 	nom;
    private String 	cognoms;
    @Transient
    private String	inicials;
    @Transient
    private String	nomSencer;
    
    private String 	estat;
    
	@ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                CascadeType.PERSIST,
                CascadeType.MERGE
            })
    @JoinTable(name = "CONTACTESGRUPSMEMBRES",
            joinColumns = { @JoinColumn(name = "codicontacte") },
            inverseJoinColumns = { @JoinColumn(name = "contactgroupresourcename") })
//    private Set<Rol> rols = new HashSet<>();
	private List<ContacteGrup> grups;
    
	@ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                CascadeType.PERSIST,
                CascadeType.MERGE
            },
            mappedBy = "contactes")
//    private Set<Usuari> usuaris = new HashSet<>();
    private List<Esdeveniment> events = new ArrayList<>();
	
	
	public Contacte() {	
	}

	public Contacte(Person person) {	
		this.resourcename = person.getResourceName();
		
		List<Nickname> lstNicknames = person.getNicknames();
		if (lstNicknames != null) {
			for (Nickname nom : lstNicknames) {
				if (nom.getMetadata().getSource().getType().equals("CONTACT")) {
					System.out.println("Nick type: " + nom.getType());
					System.out.println("Nick value: " + nom.getValue());
					this.nick = nom.getValue();
				}
			}
		}
		List<Name> lstNames = person.getNames();
		if (lstNames != null) {
			for (Name nom : lstNames) {
				if (nom.getMetadata().getSource().getType().equals("CONTACT")) {
					System.out.println("GivenName: " + nom.getGivenName());
					System.out.println("FamilyName: " + nom.getFamilyName());
					this.nom = nom.getGivenName();
					this.cognoms = nom.getFamilyName();
				}
			}
		}
		this.estat = "NOU";
	}    

	public void update(Person person) {	
		List<Nickname> lstNicknames = person.getNicknames();
		if (lstNicknames != null) {
			for (Nickname nom : lstNicknames) {
				if (nom.getMetadata().getSource().getType().equals("CONTACT")) {
					System.out.println("Nick type: " + nom.getType());
					System.out.println("Nick value: " + nom.getValue());
					this.nick = nom.getValue();
				}
			}
		}
		List<Name> lstNames = person.getNames();
		if (lstNames != null) {
			for (Name nom : lstNames) {
				if (nom.getMetadata().getSource().getType().equals("CONTACT")) {
					System.out.println("GivenName: " + nom.getGivenName());
					System.out.println("FamilyName: " + nom.getFamilyName());
					this.nom = nom.getGivenName();
					this.cognoms = nom.getFamilyName();
				}
			}
		}
	}
	
	public String getNomSencer() {
		if (this.nick != null && !this.nick.equals("")) return this.nick;
		else {
			if (this.nom != null) {
				if (this.cognoms != null) return this.nom + " " + this.cognoms;
				else return this.nom;
			} else {
				if (this.cognoms != null) return this.cognoms;
				else return "-?-";
			}
		}
	}

	public String getInicials() {
		if (this.nom != null) {
			if (this.cognoms != null) return this.nom.substring(0,1) + this.cognoms.substring(0,1);
			else return this.nom.substring(0,1);
		} else {
			if (this.cognoms != null) return this.cognoms.substring(0,1);
			else return "??";
		}
	}

}
