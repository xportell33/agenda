package cat.xavi.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import com.google.api.services.people.v1.model.ContactGroup;


import lombok.*;

@Entity
@Table(name="CONTACTESGRUPS")
@Data
public class ContacteGrup {
    @Id
    private String 	resourcename;
    
    private String 	nom;

    private String 	grouptype;
    private String 	estat;
    
	@ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                CascadeType.PERSIST,
                CascadeType.MERGE
            },
            mappedBy = "grups")
//    private Set<Usuari> usuaris = new HashSet<>();
    private List<Contacte> contactes = new ArrayList<>();

	public ContacteGrup() {	
	}

	public ContacteGrup(ContactGroup group) {	
		this.resourcename = group.getResourceName();
		
		this.nom = group.getName();
		this.grouptype = group.getGroupType();
		this.estat = "NOU";
	}    

	public void update(ContactGroup group) {	
		this.nom = group.getName();
	}

}
