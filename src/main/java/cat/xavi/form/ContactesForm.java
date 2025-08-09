package cat.xavi.form;

import java.util.List;

import cat.xavi.model.Contacte;
import cat.xavi.model.ContacteGrup;
import lombok.Data;

@Data
public class ContactesForm {

	private String					accio;

	private List<ContacteGrup> 		lstContactesGrups;
	private List<Contacte> 			lstContactes;

	private Integer 				codiSelected;
}
