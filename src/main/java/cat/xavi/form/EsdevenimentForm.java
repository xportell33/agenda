package cat.xavi.form;

import java.util.List;

import cat.xavi.model.Calendari;
import cat.xavi.model.Contacte;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.Lloc;
import cat.xavi.model.Persona;
import lombok.Data;

@Data
public class EsdevenimentForm {

	private String				accio;
	private Integer			 	codiEventOrigen;
	private Esdeveniment	 	event;

	private String 				horaEnd;
	private String 				tipusLlocSel;
	private List<String> 		lstTipusLloc;
	private List<Lloc> 			lstLlocs;
	
	private List<Calendari> 	lstCalendaris;
	private Long 				contacteSel;
	private List<Contacte>	 	lstContactes;
	private Long 				personaSel;
	private List<Persona>	 	lstPersones;

}
