package cat.xavi.form;

import java.util.List;

import cat.xavi.model.Operacio;
import cat.xavi.model.Persona;
import cat.xavi.model.Prestec;
import lombok.Data;

@Data
public class PrestecsForm {

	private String 			accio;
	private Long 			codiSelected;
	
	private List<Prestec> 	lstMains;

	private Prestec 		main;
	private Boolean 		teOperacions;

	private List<Persona> 	lstPersones;

	private Long			codiOpSelected;
	private List<Operacio> 	lstOperacions;
	private Double			totalOperacionsVist;
	private Double			totalOperacionsCobrat;

}
