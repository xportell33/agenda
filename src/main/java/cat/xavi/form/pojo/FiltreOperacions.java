package cat.xavi.form.pojo;

import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import cat.xavi.model.MacroTipusOp;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.Tipus;
import lombok.Data;

@Data
public class FiltreOperacions {

	private Boolean				veureFiltreDates;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date dataIni;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date dataFi;
	private String				txtData;
	
	private Integer				any;
	private Integer				mes;
	private Integer				any2;
	private Integer				mes2;
	
	private Boolean				filtreCompte;
	private Long				idCompte;
	private SubTipusOp			subTipusOp;
	
	private Boolean				filtreCategories;
	private List<String>		lstCategoriesEscollides;
	private List<Tipus>			lstCategories;

	private Boolean				filtreMacros;
	private List<Long>			lstMacrosEscollides;
	private List<MacroTipusOp>	lstMacros;
	
	private Boolean				filtreCobrat;
	private String				cobrat;

	private Boolean				veureFiltreVist;
	private Boolean				filtreVist;
	private String				vist;

	private Boolean				veureFiltreLabels;
	private Boolean				filtreLabels;
	private List<String>		lstLabelsEscollides;
	private List<ItemList>		lstLabels;

}
