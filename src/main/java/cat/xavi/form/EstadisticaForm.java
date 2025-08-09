package cat.xavi.form;

import java.util.ArrayList;
import java.util.List;

import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.PieChartDao.KeyValue;
import cat.xavi.model.Operacio;
import cat.xavi.model.SubTipusOp;
import lombok.Data;

@Data
public class EstadisticaForm {

	private String			vista;
	private String			opcio;
	private EstadTaula 		taula;
	
	private FiltreOperacions filtreOperacions;

	private String			nivellY;
	private String			codiX;
	private String			codiY;
	private String			descripX;
	private String			descripY;
	private Integer			anyEscollit;
	private Integer			comparaMes1;
	private Integer			comparaAny1;
	private Integer			comparaMes2;
	private Integer			comparaAny2;
	private List<Integer>	lstAnys;
	
	private SubTipusOp		subTipusOp;
	private Double			total;
	private List<Operacio> 	lstOperacions;
	private Long			codiOpSelected;
	
	private ArrayList<KeyValue> 			pieDataList;
	private String			jsonHeader;
	private String			jsonData;
}
