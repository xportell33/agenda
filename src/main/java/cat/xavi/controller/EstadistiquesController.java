package cat.xavi.controller;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;

import cat.xavi.form.EstadisticaForm;
import cat.xavi.form.FiltreOperacionsForm;
import cat.xavi.form.GraficsForm;
import cat.xavi.form.pojo.EstadGrafic;
import cat.xavi.form.pojo.EstadItem;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.ItemGrafic;
import cat.xavi.form.pojo.PieChartDao.KeyValue;
import cat.xavi.model.Operacio;
import cat.xavi.service.EstadisticaService;
import cat.xavi.service.MacroTipusOpService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.PieChartService;
import cat.xavi.service.SubTipusOpService;
import cat.xavi.service.TipusOpService;
import cat.xavi.service.TipusService;
import cat.xavi.utils.Utils;
import lombok.extern.slf4j.Slf4j;


@Controller
@RequestMapping(value = "/estadistiques")
@Slf4j
public class EstadistiquesController {

	@Autowired
	private EstadisticaService estadisticaService;	

	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private TipusService tipusService;	

	@Autowired
	private MacroTipusOpService macroTipusOpService;	

	@Autowired
	private TipusOpService tipusOpService;	

	@Autowired
	private SubTipusOpService subTipusOpService;	

	@Autowired
	Utils utils;


	@RequestMapping(method = RequestMethod.GET)
	public ModelAndView inici(Model model) {
		log.info("inici - Inici");
		
		Integer anyActual = Calendar.getInstance().get(Calendar.YEAR);
		Integer mesActual = Calendar.getInstance().get(Calendar.MONTH);
		
		FiltreOperacionsForm filtreOperacionsForm = new FiltreOperacionsForm();

		List<Integer> lstAnys = new ArrayList<Integer> ();
        for (Integer i=1988; i<=anyActual; i++) {
        	lstAnys.add(i);
        }

		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, false, false, false);

		filtreOperacionsForm.setFiltreOperacions(filtreOperacions);
		
		GraficsForm graficsForm = new GraficsForm();
		
		graficsForm.setLstMacros( macroTipusOpService.cercaTotsActius());
		
		EstadGrafic dadesGrafic = estadisticaService.getGraficMacroAny(filtreOperacions);
		
		String jsonListItemsGrafic = "[";
		for (ItemGrafic item : dadesGrafic.getLstItemsGrafic()) {
			String jsonLstDades = new Gson().toJson(item.getLstDades());

			String jsonItem = "{\"codi\": " + item.getCodi().toString() + ", \"descrip\": \"" + item.getDescrip() + "\", \"color\": \"" + item.getColor() + "\", \"lstValors\": " + jsonLstDades + "},";
			jsonListItemsGrafic += jsonItem;
		}
		jsonListItemsGrafic = jsonListItemsGrafic.substring(0, jsonListItemsGrafic.length() - 1);
		jsonListItemsGrafic += "]";
		
//		String jsonListItemsGrafic = new Gson().toJson(lstItems);
		graficsForm.setJsonItems(jsonListItemsGrafic);
		
//		String jsonHeader = new Gson().toJson(headerList);
//		String json = new Gson().toJson(dataFormat1);
//		String json2 = new Gson().toJson(dataFormat2);
////
////		graficsForm.setListHeader(headerList);
//		graficsForm.setJsonHeader(jsonHeader);
////		graficsForm.setListData(dataList);
//		graficsForm.setJsonData(json);
//		graficsForm.setJsonData2(json2);
//		graficsForm.setLstItemsGrafic(dadesGrafic.getLstItemsGrafic());
		
		EstadisticaForm estadisticaForm = new EstadisticaForm();
		
		EstadTaula taula = estadisticaService.getTaulaOpcio("cuadreMacroTipusPerMes", filtreOperacions);

		estadisticaForm.setVista("Cuadre");
		estadisticaForm.setOpcio("cuadreMacroTipusPerMes");
		estadisticaForm.setAnyEscollit(anyActual);
		estadisticaForm.setLstAnys(lstAnys);
		estadisticaForm.setTaula(taula);
		estadisticaForm.setComparaMes1(mesActual);
		estadisticaForm.setComparaAny1(anyActual - 1);
		estadisticaForm.setComparaMes2(mesActual);
		estadisticaForm.setComparaAny2(anyActual);

		model.addAttribute("filtreForm", filtreOperacionsForm);
    	model.addAttribute("graficsForm", graficsForm);
    	model.addAttribute("estadisticaForm", estadisticaForm);
		
		return new ModelAndView("estadistiques/estadistiquesMain");

	}

//	@RequestMapping(method = RequestMethod.GET)
	public ModelAndView inici2(Model model) {
		log.info("inici - Inici");
		
		Integer anyActual = Calendar.getInstance().get(Calendar.YEAR);
		Integer mesActual = Calendar.getInstance().get(Calendar.MONTH);
		
		FiltreOperacionsForm filtreOperacionsForm = new FiltreOperacionsForm();

		List<Integer> lstAnys = new ArrayList<Integer> ();
        for (Integer i=1988; i<=anyActual; i++) {
        	lstAnys.add(i);
        }

		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, false, false, false);

		filtreOperacionsForm.setFiltreOperacions(filtreOperacions);
		
		GraficsForm graficsForm = new GraficsForm();
		
		graficsForm.setLstMacros( macroTipusOpService.cercaTotsActius());
		
		EstadGrafic dadesGrafic = estadisticaService.getGraficMacroAny(filtreOperacions);
		
		int dim1 = dadesGrafic.getLstItemsGrafic().size();
		String dataFormat1[][] = new String[dim1][3];
		int i = 0;
		for (ItemGrafic item : dadesGrafic.getLstItemsGrafic()) {
			String[] lstValors = item.getLstValors();
			dataFormat1[i][0] = lstValors[0];
			dataFormat1[i][1] = lstValors[1];
			dataFormat1[i][2] = lstValors[2];
			i++;
		}
		
		dim1 = dadesGrafic.getLstItems().get(0).getLstValors().size() + 1;
		int dim2 = dadesGrafic.getLstItems().size() + 1;
		List<String> headerList = new ArrayList<>();
		List<List<String>> dataList = new ArrayList<>();
		String dataFormat2[][] = new String[dim1][dim2];
		headerList.add("Any");
		
		List<ItemGrafic> lstItemsGrafic = new ArrayList<>();
		for (EstadItem item : dadesGrafic.getLstItems()) {
			String descrip = item.getDescrip();
		}
		

//		for (EstadItem item : dadesGrafic.getLstItems()) {
//			String macro = item.getDescrip();
//			headerList.add(macro);
//		}
//		
//		int i = 0;
//		for (ItemList itemAny : dadesGrafic.getLstCapcaleres()) {
//			String any = itemAny.getValor();
//			i = 0;
//			List<String> valorsList = new ArrayList<>();
//			valorsList.add(any);
//			for (EstadItem item : dadesGrafic.getLstItems()) {
//				String valor = item.getLstValors().get(i).toString();
//				valorsList.add(valor);
//				i++;
//			}
//			dataList.add(valorsList);
//		}
		i = 1;
		for (EstadItem item : dadesGrafic.getLstItems()) {
			String descrip = item.getDescrip();
			headerList.add(descrip);
			int u = 0;
			for (Double valor : item.getLstValors()) {
				dataFormat2[u][0] = dadesGrafic.getLstCapcaleres().get(u).getValor(); 
				dataFormat2[u][i] = valor.toString();
				u++;
			}
			i++;
		}
		
		String jsonHeader = new Gson().toJson(headerList);
		String json = new Gson().toJson(dataFormat1);
		String json2 = new Gson().toJson(dataFormat2);
//
//		graficsForm.setListHeader(headerList);
		graficsForm.setJsonHeader(jsonHeader);
//		graficsForm.setListData(dataList);
		graficsForm.setJsonData(json);
		graficsForm.setJsonData2(json2);
		graficsForm.setLstItemsGrafic(dadesGrafic.getLstItemsGrafic());
		
		EstadisticaForm estadisticaForm = new EstadisticaForm();
		
		EstadTaula taula = estadisticaService.getTaulaOpcio("cuadreCategoriaTipusPerMes", filtreOperacions);

		estadisticaForm.setOpcio("cuadreCategoriaTipusPerMes");
		estadisticaForm.setAnyEscollit(anyActual);
		estadisticaForm.setLstAnys(lstAnys);
		estadisticaForm.setTaula(taula);
		estadisticaForm.setComparaMes1(mesActual);
		estadisticaForm.setComparaAny1(anyActual - 1);
		estadisticaForm.setComparaMes2(mesActual);
		estadisticaForm.setComparaAny2(anyActual);

		model.addAttribute("filtreForm", filtreOperacionsForm);
    	model.addAttribute("graficsForm", graficsForm);
    	model.addAttribute("estadisticaForm", estadisticaForm);
		
		return new ModelAndView("estadistiques/estadistiquesMain");

	}

	@RequestMapping(value = "cercaOpcio", method = RequestMethod.GET) 
	public final ModelAndView cercaOpcio(EstadisticaForm estadisticaForm, Model model) throws Exception {
		String vista = estadisticaForm.getVista();
		String opcio = estadisticaForm.getOpcio();
		FiltreOperacions filtreOperacions = estadisticaForm.getFiltreOperacions();
		String nomVista = "";
		log.info("cercaOpcio - " + opcio + " Vista: " + vista);

		if (vista.equals("Grafic")) {
			
			EstadGrafic dadesGrafic = estadisticaService.getGraficMacroAny(filtreOperacions);
			
			int dim1 = dadesGrafic.getLstItems().get(0).getLstValors().size() + 1;
			int dim2 = dadesGrafic.getLstItems().size() + 1;
			String header[] = new String[dim2];
			String myTwoDimensionalStringArray[][] = new String[dim1][dim2];
			header[0] = "Genre";
			int i = 1;
			for (EstadItem item : dadesGrafic.getLstItems()) {
				String descrip = item.getDescrip();
				header[i] = descrip;
				int u = 0;
				for (Double valor : item.getLstValors()) {
					myTwoDimensionalStringArray[u][0] = dadesGrafic.getLstCapcaleres().get(u).getValor(); 
//					valor = Math.abs(valor);
					myTwoDimensionalStringArray[u][i] = valor.toString();
					u++;
				}
				i++;
			}

//			EstadTaula taula = estadisticaService.getTaulaOpcio(opcio, filtreOperacions);
//			String myTwoDimensionalStringArray[][] = new String[taula.getLstItems().size()][3];
//			int i = 0;
//			for (EstadItem item : taula.getLstItems()) {
//				Double valor = Math.abs(item.getValor());
//				myTwoDimensionalStringArray[i][0] = item.getDescrip();
//				myTwoDimensionalStringArray[i][1] = valor.toString();
//				myTwoDimensionalStringArray[i][2] = item.getColor();
//				i++;
//			}
//			
//			estadisticaForm.setTaula(taula);
			
			String jsonHeader = new Gson().toJson(header);
			String json = new Gson().toJson(myTwoDimensionalStringArray);

//			estadisticaForm.setPieDataList(pieDataList);
			estadisticaForm.setJsonHeader(jsonHeader);
			estadisticaForm.setJsonData(json);
			
			nomVista = "estadistiques/graficEstadistiques";
		} else if (vista.equals("Compara")) {
			filtreOperacions.setAny(estadisticaForm.getComparaAny1());
			filtreOperacions.setMes(estadisticaForm.getComparaMes1());
			filtreOperacions.setAny2(estadisticaForm.getComparaAny2());
			filtreOperacions.setMes2(estadisticaForm.getComparaMes2());
			
			EstadTaula taulaCompara = estadisticaService.getTaulaComparaOpcio("cuadreMacroTipusSubtipusPerMes", filtreOperacions);
			estadisticaForm.setTaula(taulaCompara);
			
			nomVista = "estadistiques/comparaEstadistiques";
		} else {
			filtreOperacions.setAny(estadisticaForm.getAnyEscollit());
			
			EstadTaula taula = estadisticaService.getTaulaOpcio(opcio, filtreOperacions);
			
			estadisticaForm.setTaula(taula);

			nomVista = "estadistiques/cuadreEstadistiques";
		}
		model.addAttribute("estadisticaForm", estadisticaForm);
		
		return new ModelAndView(nomVista);
	}

	@RequestMapping(value = "cercaOperacions", method = RequestMethod.GET) 
	public final ModelAndView cercaOperacions(EstadisticaForm estadisticaForm, Model model) throws Exception {
		String opcio = estadisticaForm.getOpcio();
		log.info("cercaOperacions - Per " + opcio);
		String nivellY = estadisticaForm.getNivellY();
		String codiX = estadisticaForm.getCodiX();
		String codiY = estadisticaForm.getCodiY();
		String descripX = "";
		String descripY = "";
		Double total = 0.0;

		List<Operacio> lstOperacions = new ArrayList<>();

		if (opcio.contains("PerMes")) {
			Integer mes = Integer.parseInt(codiX.substring(0,2));
			Integer any = Integer.parseInt(codiX.substring(2,6));
			descripX = utils.getMesCatalà(mes) + " de " + any.toString();

			log.info("cercaOperacions - nivellY:" + nivellY + " codiY:" + codiY + " any:" + any + " mes:" + mes);

			if (nivellY.equals("Categoria")) {
				lstOperacions = operacioService.cercaPerCategoriaMes(codiY, mes, any);
				descripY = tipusService.cercaPerId(codiY).getDescrip();
			} else if (nivellY.equals("Tipus")) {
				lstOperacions = operacioService.cercaPerTipusopMes(Long.parseLong(codiY), mes, any);
				descripY = tipusOpService.cercaPerId(Long.parseLong(codiY)).getDescrip();
			} else if (nivellY.equals("Subtipus")) {
				lstOperacions = operacioService.cercaPerSubtipusopMes(Long.parseLong(codiY), mes, any);
				descripY = subTipusOpService.cercaPerId(Long.parseLong(codiY)).getDescripCompleta();
			}
			
		} else if (opcio.contains("PerAny")) {
			descripX = codiX;
			Integer any = Integer.parseInt(codiX);
			
			log.info("cercaOperacions - cercaPerSubtipusopAny - codiSubTipusOp:" + codiY + " any:" + any);
			lstOperacions = operacioService.cercaPerSubtipusopAny(Long.parseLong(codiY), any);
			
			descripY = subTipusOpService.cercaPerId(Long.parseLong(codiY)).getDescripCompleta();
		}
		log.info("cercaOperacions - Trobem " + lstOperacions.size() + " operacions");


		for (Operacio operacio : lstOperacions) {
			operacio.setPreuMostrar(operacio.getPreu() / operacio.getFactor());
			total += operacio.getPreu() / operacio.getFactor();
		}
		
		estadisticaForm.setLstOperacions(lstOperacions);
		estadisticaForm.setDescripX(descripX);
		estadisticaForm.setDescripY(descripY);
		estadisticaForm.setTotal(total);
		
		model.addAttribute("estadisticaForm", estadisticaForm);
		
		return new ModelAndView("estadistiques/operacionsEstadistiques");
	}

	@RequestMapping(value = "graficsTipus", method = RequestMethod.GET) 
	public final ModelAndView graficsTipus(GraficsForm graficsForm, Model model) throws Exception {
		log.info("graficsTipus - Inici");

		Long macroTipusOp = graficsForm.getMacroOpSelected();
		graficsForm.setLstTipus( tipusOpService.cercaPerMacroOp(macroTipusOp));

		graficsForm = estadisticaService.ompleGraficTipusAny(graficsForm);
		
		model.addAttribute("graficsForm", graficsForm);
		
		return new ModelAndView("estadistiques/graficDashboard");
	}	
	
	@RequestMapping(value = "graficsSubTipus", method = RequestMethod.GET) 
	public final ModelAndView graficsSubTipus(GraficsForm graficsForm, Model model) throws Exception {
		log.info("graficsSubTipus - Inici");

		Long tipusOp = graficsForm.getTipusOpSelected();
		graficsForm.setLstSubTipus( subTipusOpService.cercaPerTipusOp(tipusOp));

		graficsForm = estadisticaService.ompleGraficSubTipusAny(graficsForm);
		
		model.addAttribute("graficsForm", graficsForm);
		
		return new ModelAndView("estadistiques/graficDashboard");
	}	
	
	@Autowired
	private PieChartService pieChartService;
	@RequestMapping(value = "/piechart", method = RequestMethod.GET)
	public String springMVC(EstadisticaForm estadisticaForm, Model model) {
		ArrayList<KeyValue> pieDataList = pieChartService.getPieChartData();

		estadisticaForm.setPieDataList(pieDataList);
		
		model.addAttribute("estadisticaForm", estadisticaForm);
		return "estadistiques/graficEstadistiquesINI";
	}
//	public String springMVC(ModelMap modelMap) {
//		List<KeyValue> pieDataList = pieChartService.getPieChartData();
//		modelMap.addAttribute("pieDataList", pieDataList);
//		return "estadistiques/graficEstadistiques";
//	}
}
