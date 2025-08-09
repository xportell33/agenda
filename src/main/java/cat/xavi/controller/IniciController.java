package cat.xavi.controller;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.IniciForm;
import cat.xavi.form.pojo.Compte;
import cat.xavi.form.pojo.DataTablesSource;
import cat.xavi.form.pojo.EstadItem;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.TipusCompte;
import cat.xavi.model.MacroTipusOp;
import cat.xavi.service.EstadisticaService;
import cat.xavi.service.MacroTipusOpService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.SubTipusOpService;
import cat.xavi.service.TipusOpService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/")
@Slf4j
public class IniciController {

	@Autowired
	private MacroTipusOpService macroTipusOpService;	

	@Autowired
	private EstadisticaService estadisticaService;	

	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private TipusOpService tipusOpService;	

	@Autowired
	private SubTipusOpService subTipusOpService;	

	
	@Data
	private class DadesGraphSimple {		
		@Autowired
		private String		label;
		@Autowired
		private String		grup;
		@Autowired
		private String		color;
		@Autowired
		private Double		valor;
		@Autowired
		private Double[]	data;
	}

	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) {
		log.info("inici - Inici");
		
		return new ModelAndView("home");
	}
//
//	@RequestMapping(value = "iniciDashBoard", method = RequestMethod.GET)
//	public final ModelAndView iniciDashBoard(Model model) {
//		log.info("iniciDashBoard - Inici");
//		
//		IniciForm iniciForm = new IniciForm();
//    	Date avui = new Date();
    	
//		log.info("iniciDashBoard - Cridem getTaulaCompara(\"IngDes\", avui, \"faUnAny\", 30");
//		EstadTaula 		taulaComparaMes = estadisticaService.getTaulaCompara("IngDes", avui, "faUnAny", 30);
//		log.info("iniciDashBoard - Cridem getTaulaCompara(\"IngDes\", avui, \"faUnAny\", 365");
//		EstadTaula 		taulaComparaAny = estadisticaService.getTaulaCompara("IngDes", avui, "faUnAny", 365);
//		log.info("iniciDashBoard - Acabem crides");
////		EstadTaula 		taulaComparaMes = estadisticaService.getTaulaCompara("Macro", avui, "faUnAny", 30);
////		EstadTaula 		taulaComparaAny = estadisticaService.getTaulaCompara("Macro", avui, "faUnAny", 365);
//		
//		iniciForm.setTaulaComparaMes(taulaComparaMes);
//		iniciForm.setTaulaComparaAny(taulaComparaAny);

//    	model.addAttribute("iniciForm", iniciForm);
//		
//		return new ModelAndView("iniciDashboard");
//	}
	
	@RequestMapping(value = "iniciDashBoard2", method = RequestMethod.GET)
	public final ModelAndView iniciDashBoard2(Model model) {
		log.info("iniciDashBoard - Inici");
		
		IniciForm iniciForm = new IniciForm();
    	Date dataFi = new Date();
		
		Integer anyActual = Calendar.getInstance().get(Calendar.YEAR);
		
		List<Integer> lstAnys = new ArrayList<Integer> ();
        for (Integer i=1988; i<=anyActual; i++) {
        	lstAnys.add(i);
        }

    	List<TipusCompte> lstTipusComptes = tipusOpService.cercaTipusComptes();
    	List<Compte> lstComptes = subTipusOpService.cercaComptesPerDataFi(dataFi, true);
    	
    	iniciForm.setAnyEscollit(anyActual);
    	iniciForm.setLstAnys(lstAnys);
    	iniciForm.setLstTipusComptes(lstTipusComptes);
	  	iniciForm.setLstComptes(lstComptes);
		
    	model.addAttribute("iniciForm", iniciForm);
		
		return new ModelAndView("iniciDashboard2");
	}

	@RequestMapping(value = "graphMacroPerMes", method = RequestMethod.GET) 
	public @ResponseBody byte[] graphMacroPerMes(IniciForm iniciForm, Model model) throws  UnsupportedEncodingException {
		log.info("graphMacroPerMes - Inici");
		
		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, false, false, false);
		filtreOperacions.setAny(iniciForm.getAnyEscollit());

		EstadTaula taula = estadisticaService.getTaulaOpcio("cuadreMacroTipusOpPerMes", filtreOperacions);
		
		byte[] lstDades = null;
		
		List<DadesGraphSimple> lstDadesGraphSimple = new ArrayList<DadesGraphSimple>();
		DadesGraphSimple dadesGraphSimple;
		
		EstadItem itemIngressos = taula.getLstItems().get(0);
		for (EstadItem itemStat : itemIngressos.getLstSubItems()) {
			dadesGraphSimple = new DadesGraphSimple();
			dadesGraphSimple.setGrup("Ingressos");
			dadesGraphSimple.setColor(itemStat.getColor());
			dadesGraphSimple.setLabel(itemStat.getDescrip());
			Integer i = 0;
			Double[] lstValors = new Double[itemStat.getLstValors().size()];
			for (Double val : itemStat.getLstValors()) {
				int temp = (int)(Math.abs(val)*100.0);
			    double shortDouble = ((double)temp)/100.0;
				lstValors[i++] = shortDouble;
			}

			dadesGraphSimple.setData(lstValors);
			
			lstDadesGraphSimple.add(dadesGraphSimple);
		}
		
		EstadItem itemDespeses = taula.getLstItems().get(1);
		for (EstadItem itemStat : itemDespeses.getLstSubItems()) {
			dadesGraphSimple = new DadesGraphSimple();
			dadesGraphSimple.setGrup("Despeses");
			dadesGraphSimple.setColor(itemStat.getColor());
			dadesGraphSimple.setLabel(itemStat.getDescrip());
			Integer i = 0;
			Double[] lstValors = new Double[itemStat.getLstValors().size()];
			for (Double val : itemStat.getLstValors()) {
				int temp = (int)(Math.abs(val)*100.0);
			    double shortDouble = ((double)temp)/100.0;
				lstValors[i++] = shortDouble;
			}

			dadesGraphSimple.setData(lstValors);
			
			lstDadesGraphSimple.add(dadesGraphSimple);
		}
		
		DataTablesSource lstDataTables = new DataTablesSource();
		lstDataTables.setData((ArrayList<DadesGraphSimple>) lstDadesGraphSimple);

		lstDades =  lstDataTables.toString().getBytes("UTF8");

		return lstDades;
	}

	@RequestMapping(value = "graphDespesesMacroPerAny", method = RequestMethod.GET) 
	public @ResponseBody byte[] graphMacroPerAny(Integer anyActual, Model model) throws  UnsupportedEncodingException {
		log.info("graphMacroPerMes - Inici");
		
		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, false, false, false);
		filtreOperacions.setAny(anyActual);

		EstadTaula taula = estadisticaService.getTaulaOpcio("cuadreMacroTipusOpPerMes", filtreOperacions);
		
		byte[] lstDades = null;
		
		List<DadesGraphSimple> lstDadesGraphSimple = new ArrayList<DadesGraphSimple>();
		DadesGraphSimple dadesGraphSimple;
		
		for (EstadItem itemStat : taula.getLstItems()) {
			dadesGraphSimple = new DadesGraphSimple();
			dadesGraphSimple.setColor(itemStat.getColor());
			dadesGraphSimple.setLabel(itemStat.getDescrip());
			dadesGraphSimple.setValor(itemStat.getValor());
			
			lstDadesGraphSimple.add(dadesGraphSimple);
		}
		
		DataTablesSource lstDataTables = new DataTablesSource();
		lstDataTables.setData((ArrayList<DadesGraphSimple>) lstDadesGraphSimple);

		lstDades =  lstDataTables.toString().getBytes("UTF8");

		return lstDades;
	}

	@RequestMapping(value = "graphDespesesMacroPerTotsAnys", method = RequestMethod.GET) 
	public @ResponseBody byte[] graphDespesesMacroPerTotsAnys(Model model) throws  UnsupportedEncodingException {
		log.info("graphDespesesMacroPerTotsAnys - Inici");
		
		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, false, false, false);
		filtreOperacions.setAny(0);

		EstadTaula taula = estadisticaService.getTaulaOpcio("cuadreIngDesMacroTipusOpPerAny", filtreOperacions);
		
		byte[] lstDades = null;
		
		List<DadesGraphSimple> lstDadesGraphSimple = new ArrayList<DadesGraphSimple>();
		DadesGraphSimple dadesGraphSimple;
		
		for (EstadItem itemStat : taula.getLstItems()) {
			dadesGraphSimple = new DadesGraphSimple();
			dadesGraphSimple.setColor(itemStat.getColor());
			dadesGraphSimple.setLabel(itemStat.getDescrip());
			Integer i = 0;
			Double[] lstValors = new Double[itemStat.getLstValors().size()];
			for (Double val : itemStat.getLstValors()) {
				int temp = (int)(Math.abs(val)*100.0);
			    double shortDouble = ((double)temp)/100.0;
				lstValors[i++] = shortDouble;
			}

			dadesGraphSimple.setData(lstValors);
			
			lstDadesGraphSimple.add(dadesGraphSimple);
		}
		
		DataTablesSource lstDataTables = new DataTablesSource();
		lstDataTables.setData((ArrayList<DadesGraphSimple>) lstDadesGraphSimple);

		lstDades =  lstDataTables.toString().getBytes("UTF8");

		return lstDades;
	}

}
