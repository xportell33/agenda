package cat.xavi.form;

import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import cat.xavi.form.pojo.Compte;
import cat.xavi.model.Operacio;
import lombok.Data;

@Data
public class OperacionsForm {

//	FiltreOperacions filtreOperacions;
	
	private Long 			idCompteActual;
	private List<Compte> 	lstComptes;
	private Double 			totalComptes;
	
	private String 			accio;
	private Integer			codiEventSelected;
	private Long 			codiOpSelected;
	private String 			errorMsg;

//	private List<Lloc> llocs;
//	private List<SubTipusOp> subTipusOps;
//	private List<Tipus> tipuss;
	
	private Double 			saldoInicial;
	private List<Operacio> 	lstOperacions;
	
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date				dataIni;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date				dataFi;	

}
