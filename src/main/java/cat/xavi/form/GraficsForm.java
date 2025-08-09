package cat.xavi.form;

import java.util.ArrayList;
import java.util.List;

import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.ItemGrafic;
import cat.xavi.form.pojo.PieChartDao.KeyValue;
import cat.xavi.model.MacroTipusOp;
import cat.xavi.model.Operacio;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.TipusOp;
import lombok.Data;

@Data
public class GraficsForm {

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
	private List<Integer>	lstAnys;
	
	private SubTipusOp		subTipusOp;
	private Double			total;
	private List<Operacio> 	lstOperacions;
	private Long			codiOpSelected;
	private Long			macroOpSelected;
	private Long			tipusOpSelected;
	
	private ArrayList<KeyValue> pieDataList;
	private List<String>		listHeader;
	private String				jsonHeader;
	private List<List<String>>	listData;
	private String				jsonData;
	private String				jsonData2;
	private List<ItemGrafic>	lstItemsGrafic;

	private String				jsonItems;
	
	private List<MacroTipusOp>	lstMacros;
	private List<TipusOp>		lstTipus;
	private List<SubTipusOp>	lstSubTipus;
}
