package cat.xavi.form;

import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import cat.xavi.model.Calendari;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.OperacioEsdeveniment;
import lombok.Data;

@Data
public class EsdevenimentsForm {

	private String				accio;
	private Esdeveniment	 	event;

	private List<Calendari> 	lstCalendaris;
	private List<Esdeveniment> 	lstEvents;
	private List<OperacioEsdeveniment> 	lstOperacionsEvents;
	
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date				dataIni;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date				dataFi;

	private Integer 			codiEventSelected;
	private Long 				codiOpSelected;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date				dataIniLink;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date				dataFiLink;
}
