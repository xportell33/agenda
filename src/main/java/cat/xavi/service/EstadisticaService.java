package cat.xavi.service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;

import cat.xavi.form.GraficsForm;
import cat.xavi.form.pojo.DadesGrafic;
import cat.xavi.form.pojo.EstadGrafic;
import cat.xavi.form.pojo.EstadItem;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.ItemGrafic;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.MacroTipusOp;
import cat.xavi.repository.DetallOpRepository;
import cat.xavi.repository.MacroTipusOpRepository;
import cat.xavi.repository.OperacioRepository;
import cat.xavi.repository.SubTipusOpRepository;
import cat.xavi.repository.TipusOpRepository;
import cat.xavi.repository.TipusRepository;
import cat.xavi.utils.Utils;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EstadisticaService {

	private String 				opcio;
	private FiltreOperacions 	filtre;

	@Autowired
	OperacioRepository operacionsRepository;

	@Autowired
	SubTipusOpRepository subtipusOpRepository;

	@Autowired
	TipusOpRepository tipusOpRepository;

	@Autowired
	TipusRepository categoriaRepository;

	@Autowired
	DetallOpRepository fixRepository;

	@Autowired
	MacroTipusOpRepository macroTipusOpRepository;

	@Autowired
	Utils utils;

	public EstadGrafic getGraficMacroAny(FiltreOperacions filtre) {
		EstadGrafic 	dadesGrafic = new EstadGrafic();
		String 			cobrat = filtre.getCobrat();
		List<String> lstCategoriesEscollides = new ArrayList<>();
		lstCategoriesEscollides.add("-");
		if (filtre.getFiltreCategories()) {
			lstCategoriesEscollides = filtre.getLstCategoriesEscollides();
		}
		
		List<Object[]> lstResultQuery = macroTipusOpRepository.cercaMacroPerAny(filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat);
		List<Object[]> lstResultQuery2 = macroTipusOpRepository.cercaMacroPerAny2(cobrat);

		List<ItemList> 	lstCapcaleres = ompleCapcaleres("Any");
		List<EstadItem>	lstItems = ompleLlistaMacro("Any", lstResultQuery);
		List<ItemGrafic> lstItemsGrafic = ompleLlistaGrafic(lstResultQuery2);

		dadesGrafic.setLstCapcaleres(lstCapcaleres);
		dadesGrafic.setLstItems(lstItems);
		dadesGrafic.setLstItemsGrafic(lstItemsGrafic);
		
		return dadesGrafic;
	}
	
	public GraficsForm ompleGraficTipusAny(GraficsForm graficsForm) {
		Integer macroTipusOp = graficsForm.getMacroOpSelected().intValue();
		List<Object[]> lstResultQuery2 = tipusOpRepository.cercaTipusPerAnyPerMacro2(macroTipusOp, "%");

		List<ItemGrafic> lstItemsGrafic = ompleLlistaGrafic(lstResultQuery2);
		graficsForm.setJsonItems(convertLstItemsToJSON(lstItemsGrafic));
		
		return graficsForm;
	}

	public GraficsForm ompleGraficSubTipusAny(GraficsForm graficsForm) {
		Integer tipusOp = graficsForm.getTipusOpSelected().intValue();
		List<Object[]> lstResultQuery2 = subtipusOpRepository.cercaSubtipusPerAnyPerTipus2(tipusOp, "%");

		List<ItemGrafic> lstItemsGrafic = ompleLlistaGrafic(lstResultQuery2);
		graficsForm.setJsonItems(convertLstItemsToJSON(lstItemsGrafic));
		
		return graficsForm;
	}
	
	public EstadTaula getTaulaCompara(String opcio, Date diaInici, String interval, Integer diesEnrera) {
		EstadTaula 		taula = new EstadTaula();
		List<ItemList>	lstCapcaleres = new ArrayList<>();
		
		taula.setTitol("Últims " + diesEnrera.toString() + " dies");
		
    	Calendar c = Calendar.getInstance(); 
    	c.setTime(diaInici);     	
    	
    	if (interval.equals("faUnMes")) c.add(Calendar.DATE, -30);
    	else if (interval.equals("faUnAny")) {
    		c.add(Calendar.DATE, -365);
    		ItemList capca = new ItemList();
    		capca.setText("Fa 1 any");
    		lstCapcaleres.add(capca);
    	}
		ItemList capca2 = new ItemList();
		capca2.setText("Avui");
		lstCapcaleres.add(capca2);
		ItemList capca3 = new ItemList();
		capca3.setText("Dif.");
		lstCapcaleres.add(capca3);
    	
    	Date diaInici2 = c.getTime();
    	
		if (opcio.equals("IngDes")) {
			List<EstadItem>	lstItems1 = ompleLlistaIngDes("Dies", macroTipusOpRepository.cercaIngDesPerDies(diaInici, diesEnrera));
			List<EstadItem>	lstItems2 = ompleLlistaIngDes("Dies", macroTipusOpRepository.cercaIngDesPerDies(diaInici2, diesEnrera));
			EstadItem totals = new EstadItem();
			Double total1 = 0.0;
			Double total2 = 0.0;

			List<EstadItem>	lstItemsIngDes = new ArrayList<>();
			
			for (int n=0; n <= 1; n++) {
				EstadItem 		itemIngDes = lstItems1.get(n);
				List<Double>	lstValors = new ArrayList<>();
					
				Double valor1 = 0.0;
				Double valor2 = 0.0;
				Double valor3 = 0.0;
				if (lstItems1.size() > n) valor1 = lstItems1.get(n).getValor();
				if (lstItems2.size() > n) valor2 = lstItems2.get(n).getValor();
				
				if (valor1 != 0 || valor2 != 0) {
					total1 += valor1;
					total2 += valor2;
					lstValors.add(valor2);
					lstValors.add(valor1);
					if (itemIngDes.getDescrip().equals("Ingressos")) 	valor3 = valor1 - valor2;
					else 												valor3 = valor2 - valor1;
					lstValors.add(valor3);
					
					itemIngDes.setLstValors(lstValors);
					itemIngDes.setTotal(valor3 / Math.abs(valor2) * 100);
					
					lstItemsIngDes.add(itemIngDes);					
				}
				List<EstadItem> lstSubItems = getMacrosPerIngDes(itemIngDes, diaInici, diaInici2, diesEnrera);
				itemIngDes.setLstSubItems(lstSubItems);
			}

			List<Double>	lstTotals = new ArrayList<>();
			lstTotals.add(total2);
			lstTotals.add(total1);
			lstTotals.add(total1 - total2);
			lstTotals.add((total1 - total2) / Math.abs(total2) * 100);
			totals.setLstValors(lstTotals);
			
			taula.setLstCapcaleres(lstCapcaleres);
			taula.setLstItems(lstItemsIngDes);
			taula.setTotals(totals);
		} else if (opcio.equals("Macro")) {
			List<MacroTipusOp>	lstMacros = macroTipusOpRepository.cercaTotsActius();
			List<EstadItem>	lstItems1 = ompleLlistaMacro("Dies", macroTipusOpRepository.cercaMacroPerDies(diaInici, diesEnrera));
			List<EstadItem>	lstItems2 = ompleLlistaMacro("Dies", macroTipusOpRepository.cercaMacroPerDies(diaInici2, diesEnrera));
			EstadItem totals = new EstadItem();
			Double total1 = 0.0;
			Double total2 = 0.0;

			List<EstadItem>	lstItemsMacro = new ArrayList<>();
			for (MacroTipusOp macro : lstMacros) {
				EstadItem 		itemMacro = new EstadItem();
				List<Double>	lstValors = new ArrayList<>();
				
				itemMacro.setCodi(macro.getMacrotipusop().toString());
				itemMacro.setDescrip(macro.getDescrip());
				itemMacro.setColor(macro.getColor());
				itemMacro.setLletra("#FFFFFF");
				
				Double valor1 = 0.0;
				Double valor2 = 0.0;
				Double valor3 = 0.0;
				if (lstItems1.indexOf(itemMacro) >= 0) valor1 = lstItems1.get(lstItems1.indexOf(itemMacro)).getValor();
				if (lstItems2.indexOf(itemMacro) >= 0) valor2 = lstItems2.get(lstItems2.indexOf(itemMacro)).getValor();
				
				if (valor1 != 0 || valor2 != 0) {
					total1 += valor1;
					total2 += valor2;
					lstValors.add(valor2);
					lstValors.add(valor1);
					if (macro.getIngdes().equals("Ingressos")) 	valor3 = valor1 - valor2;
					else 										valor3 = valor2 - valor1;
					lstValors.add(valor3);
					
					itemMacro.setLstValors(lstValors);
					itemMacro.setTotal(valor3 / Math.abs(valor2) * 100);
					
					lstItemsMacro.add(itemMacro);					
				}
				
			}
			
			List<Double>	lstTotals = new ArrayList<>();
			lstTotals.add(total2);
			lstTotals.add(total1);
			lstTotals.add(total1 - total2);
			lstTotals.add((total1 - total2) / Math.abs(total2) * 100);
			totals.setLstValors(lstTotals);
			
			taula.setLstCapcaleres(lstCapcaleres);
			taula.setLstItems(lstItemsMacro);
			taula.setTotals(totals);
		}
		
		return taula;
	}
	
	private List<EstadItem> getMacrosPerIngDes(EstadItem itemIngDes, Date diaInici, Date diaInici2, Integer diesEnrera) {
		List<MacroTipusOp>	lstMacros = macroTipusOpRepository.cercaTotsActius();
		List<EstadItem>	lstItems1 = ompleLlistaMacro("Dies", macroTipusOpRepository.cercaMacroPerDies(diaInici, diesEnrera));
		List<EstadItem>	lstItems2 = ompleLlistaMacro("Dies", macroTipusOpRepository.cercaMacroPerDies(diaInici2, diesEnrera));
		Double total1 = 0.0;
		Double total2 = 0.0;

		List<EstadItem>	lstItemsMacro = new ArrayList<>();
		for (MacroTipusOp macro : lstMacros) {
			if (itemIngDes.getDescrip().equals(macro.getIngdes())) {
				EstadItem 		itemMacro = new EstadItem();
				List<Double>	lstValors = new ArrayList<>();
				
				itemMacro.setCodi(macro.getMacrotipusop().toString());
				itemMacro.setDescrip(macro.getDescrip());
				itemMacro.setColor(macro.getColor());
				itemMacro.setLletra("#FFFFFF");
				
				Double valor1 = 0.0;
				Double valor2 = 0.0;
				Double valor3 = 0.0;
				if (lstItems1.indexOf(itemMacro) >= 0) valor1 = lstItems1.get(lstItems1.indexOf(itemMacro)).getValor();
				if (lstItems2.indexOf(itemMacro) >= 0) valor2 = lstItems2.get(lstItems2.indexOf(itemMacro)).getValor();
				
				if (valor1 != 0 || valor2 != 0) {
					total1 += valor1;
					total2 += valor2;
					lstValors.add(valor2);
					lstValors.add(valor1);
					if (macro.getIngdes().equals("Ingressos")) 	valor3 = valor1 - valor2;
					else 										valor3 = valor2 - valor1;
					lstValors.add(valor3);
					
					itemMacro.setLstValors(lstValors);
					itemMacro.setTotal(valor3 / Math.abs(valor2) * 100);
					
					lstItemsMacro.add(itemMacro);					
				}
			}			
		}		
		
		return lstItemsMacro;
	}
	
	public EstadTaula getTaulaMacroDies(Date ultimDia, Integer diesEnrera) { 
		EstadTaula 		taula = new EstadTaula();
		
		List<EstadItem>	lstItems = ompleLlistaMacro("Dies", macroTipusOpRepository.cercaMacroPerDies(ultimDia, diesEnrera));
		
		taula.setLstItems(lstItems);
//		taula.setTotals(totals);
		
		return taula;
	}		

	public EstadTaula getTaulaComparaOpcio(String opcio, FiltreOperacions filtre) {
		this.opcio = opcio;
		this.filtre = filtre;
		
		List<Long> lstMacrosEscollides = new ArrayList<>();
		lstMacrosEscollides.add(999L);
		if (filtre.getFiltreMacros() && filtre.getLstMacrosEscollides().size() == 0) {
		} else {
			if (filtre.getFiltreMacros()) {
				lstMacrosEscollides = filtre.getLstMacrosEscollides();
			}
		}
		
		List<String> lstCategoriesEscollides = new ArrayList<>();
		lstCategoriesEscollides.add("-");
		if (filtre.getFiltreCategories() && filtre.getLstCategoriesEscollides().size() == 0) {
		} else {
			if (filtre.getFiltreCategories()) {
				lstCategoriesEscollides = filtre.getLstCategoriesEscollides();
			}
		}

		Integer 		any = filtre.getAny();
		String 			mesAny = filtre.getMes() + "" + filtre.getAny();
		String 			mesAny2 = filtre.getMes2() + "" + filtre.getAny2();
		String 			cobrat = filtre.getCobrat();
		EstadTaula 		taula = new EstadTaula();
		EstadItem 		totals = new EstadItem();
			
//		List<EstadItem>	lstItems1 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroComparaPerMes(mesAny, mesAny2, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
		List<EstadItem>	lstItems1 = ompleLlistaItemsCompara("Macro",macroTipusOpRepository.cercaMacroComparaPerMes(mesAny, mesAny2, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));

		for (EstadItem item3 : lstItems1) {
			log.info("getTaulaOpcio - cercaTipusPerMesPerMacro");
//			List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacro(Integer.valueOf(item3.getCodi()), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));						
			List<EstadItem>	lstItems4 = ompleLlistaItemsCompara("Tipus",tipusOpRepository.cercaTipusComparaPerMesPerMacro(mesAny, mesAny2, Integer.valueOf(item3.getCodi()), filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
			
//			for (EstadItem item : lstItems4) {
//				List<EstadItem>	lstSubItems = new ArrayList<>();
////				lstSubItems = ompleLlistaItemsCompara("Subtipus", subtipusOpRepository.cercaSubtipusComparaPerMesPerTipus(mesAny, mesAny2, Integer.valueOf(item.getCodi()), filtre.getFiltreCategories(), lstCategoriesEscollides, filtre.getCobrat()));			
//				item.setLstSubItems(lstSubItems);
//			}

			item3.setLstSubItems(lstItems4);
		}
		
//		List<EstadItem>	lstItems2 = new ArrayList<>();
		taula.setLstItems(lstItems1);
		
		List<Double>	lstTotals = new ArrayList<>();
		totals.setLstValors(lstTotals);		
		taula.setTotals(totals);

		return taula;
	}		

	public EstadTaula getTaulaOpcio(String opcio, FiltreOperacions filtre) {
		this.opcio = opcio;
		this.filtre = filtre;

		log.info("getTaulaOpcio - opcio: " + opcio);

		List<Long> lstMacrosEscollides = new ArrayList<>();
		lstMacrosEscollides.add(999L);
		if (filtre.getFiltreMacros() && filtre.getLstMacrosEscollides().size() == 0) {
		} else {
			if (filtre.getFiltreMacros()) {
				lstMacrosEscollides = filtre.getLstMacrosEscollides();
			}
		}
		
		List<String> lstCategoriesEscollides = new ArrayList<>();
		lstCategoriesEscollides.add("-");
		if (filtre.getFiltreCategories() && filtre.getLstCategoriesEscollides().size() == 0) {
		} else {
			if (filtre.getFiltreCategories()) {
				lstCategoriesEscollides = filtre.getLstCategoriesEscollides();
			}
		}

		Integer 		any = filtre.getAny();
		String 			cobrat = filtre.getCobrat();
		EstadTaula 		taula = new EstadTaula();
		String			titol = "";
        List<ItemList> 	lstCapcaleres = new ArrayList<>();
		List<EstadItem>	lstItems = new ArrayList<>();
		EstadItem 		totals = new EstadItem();;
		List<Double> lstValorsTotals = new ArrayList<>();
        Double totalTotals = 0.0;

		if (opcio.contains("PerMes")) {
			titol = any.toString();
			
			if (opcio.equals("cuadreAnysPerMes")) {
				titol = "Resum";
				lstItems = getResumPerAny(filtre);
			} else if(opcio.contains("IngDes")) {
				lstItems = ompleLlistaIngDes("Mes", macroTipusOpRepository.cercaIngDesPerMes(any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));

				if (opcio.contains("Categoria")) {
					for (EstadItem item : lstItems) {
						List<EstadItem>	lstItemsCat = ompleLlistaCategoria("Mes", categoriaRepository.cercaCategoriaPerMesPerIngDes(item.getCodi(), any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
						if (opcio.contains("Fix")) {
							lstItemsCat = ompleLlista2Categoria("Mes", lstItemsCat, categoriaRepository.cercaCategoriaFixPerMesPerIngDes(item.getCodi(), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
						}
						item.setLstSubItems(lstItemsCat);
						if (opcio.contains("Macro")) {
							for (EstadItem itemCat : lstItemsCat) {
								List<EstadItem>	lstItems3 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMesPerCategoriaPerIngDes(item.getCodi(), itemCat.getCodi(), any, cobrat));
								itemCat.setLstSubItems(lstItems3);
								if (opcio.contains("Tipus")) {
									for (EstadItem item3 : lstItems3) {
										List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacroPerCategoriaPerIngDes(item.getCodi(), itemCat.getCodi(), Integer.valueOf(item3.getCodi()), any, cobrat));						
										
										item3.setLstSubItems(lstItems4);
										tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems4, "cercaSubtipusPerMesPerIngDesPerTipusPerCategoria");
									}
								} else { /* Tipus */
									tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems3, "cercaSubtipusPerMesPerIngDesPerMacro");
								}
							}
						} else { /* Macro */
							if (opcio.contains("Tipus")) {
								for (EstadItem item2 : lstItemsCat) {
									List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerCategoria(item2.getCodi(), any, cobrat));
									item2.setLstSubItems(lstItems3);
									tractaSubtipus(item.getCodi(), item2.getCodi(), lstItems3, "cercaSubtipusPerMesPerTipusPerCategoria");
								}
							} else { /* Tipus */
								tractaSubtipus(item.getCodi(), "", lstItemsCat, "cercaSubtipusPerMesPerIngDesPerCategoria");
								log.info("getTaulaOpcio - retorn tractaSubtipus");
							}
						}						
					}
				} else { /* Categoria */
					if (opcio.contains("Macro")) {
						for (EstadItem item : lstItems) {
							log.info("getTaulaOpcio - cercaMacroPerMesPerIngDes");
							List<EstadItem>	lstItems3 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMesPerIngDes(item.getCodi(), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
							item.setLstSubItems(lstItems3);
							if (opcio.contains("Tipus")) {
								for (EstadItem item3 : lstItems3) {
									List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacroPerIngDes(item.getCodi(), Integer.valueOf(item3.getCodi()), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));						
									item3.setLstSubItems(lstItems4);
									tractaSubtipus(item.getCodi(), "", lstItems4, "cercaSubtipusPerMesPerTipusPerIngDes");
								}
							} else {
								tractaSubtipus(item.getCodi(), "", lstItems3, "cercaSubtipusPerMesPerIngDesPerMacro");
							}
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							for (EstadItem item : lstItems) {
								List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerIngDes(item.getCodi(), any, cobrat));
								item.setLstSubItems(lstItems3);
								tractaSubtipus(item.getCodi(), "", lstItems3, "cercaSubtipusPerMesPerTipusPerIngDes");
							}
						} else { /* Tipus */
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerIngDes");
						}
					}						
				}
				
			} else { /* IngDes */
				if(opcio.contains("Categoria")) {
					lstItems = ompleLlistaCategoria("Mes", categoriaRepository.cercaCategoriaPerMes(any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
					if (opcio.contains("Fix")) {
						lstItems = ompleLlista2Categoria("Mes", lstItems, categoriaRepository.cercaCategoriaFixPerMes(any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
					}

					if (opcio.contains("Macro")) {
						for (EstadItem itemCat : lstItems) {
							List<EstadItem>	lstItems3 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMesPerCategoria(itemCat.getCodi(), any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
							itemCat.setLstSubItems(lstItems3);
							if (opcio.contains("Tipus")) {
								for (EstadItem item3 : lstItems3) {
									List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacroPerCategoria(itemCat.getCodi(), Integer.valueOf(item3.getCodi()), any, cobrat));
									item3.setLstSubItems(lstItems4);
									tractaSubtipus("", itemCat.getCodi(), lstItems4, "cercaSubtipusPerMesPerTipusPerCategoria");
								}
							} else { /* Tipus */
								tractaSubtipus("", itemCat.getCodi(), lstItems3, "cercaSubtipusPerMesPerMacroPerCategoria");
							}
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							for (EstadItem itemCat : lstItems) {
								List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerCategoria(itemCat.getCodi(), any, cobrat));
								itemCat.setLstSubItems(lstItems3);
								tractaSubtipus("", itemCat.getCodi(), lstItems3, "cercaSubtipusPerMesPerTipusPerCategoria");
							}
						} else { /* Tipus */
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerCategoria");
						}
					}						
				} else { /* Categoria */
					if (opcio.contains("Macro")) {
						lstItems = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMes(any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));

						if (opcio.contains("Tipus")) {
							for (EstadItem item3 : lstItems) {
								log.info("getTaulaOpcio - cercaTipusPerMesPerMacro");
								List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacro(Integer.valueOf(item3.getCodi()), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));						
								item3.setLstSubItems(lstItems4);
								tractaSubtipus("", "", lstItems4, "cercaSubtipusPerMesPerTipus");
							}
						} else {
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerMacro");
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							lstItems = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMes(any, cobrat));

							tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerTipus");
						} else { /* Tipus */
							if (opcio.contains("Subtipus")) {
								lstItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMes(any, cobrat));
							}							
						}
					}						
				}
			}

	        for (Integer i=1; i<=12; i++) {
	        	ItemList itemCap = new ItemList();
	        	itemCap.setValor(String.format("%02d", i) + any.toString());
	        	itemCap.setText(i.toString());
				lstCapcaleres.add(itemCap);

				Double totalMes = 0.0;
				for (EstadItem item : lstItems) {
					totalMes += item.getLstValors().get(i-1);
				}
				lstValorsTotals.add(totalMes);
				totalTotals += totalMes;
	        }
	        
		} else { /* PerMes */
			titol = "Resum";
			
			if(opcio.contains("IngDes")) {
				lstItems = ompleLlistaIngDes("Any", macroTipusOpRepository.cercaIngDesPerAny(cobrat));
				if (opcio.contains("Categoria")) {
					for (EstadItem item : lstItems) {
						List<EstadItem>	lstItemsCat = ompleLlistaCategoria("Any", categoriaRepository.cercaCategoriaPerAnyPerIngDes(item.getCodi(), cobrat));
						item.setLstSubItems(lstItemsCat);
						if (opcio.contains("Macro")) {
							for (EstadItem itemCat : lstItemsCat) {
								List<EstadItem>	lstItems3 = ompleLlistaMacro("Any", macroTipusOpRepository.cercaMacroPerAnyPerCategoria(itemCat.getCodi(), cobrat));
								itemCat.setLstSubItems(lstItems3);
								if (opcio.contains("Tipus")) {
									for (EstadItem item3 : lstItems3) {
										List<EstadItem>	lstItems4 = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAnyPerMacro(Integer.valueOf(item3.getCodi()), cobrat));						
										item3.setLstSubItems(lstItems4);
										tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems4, "cercaSubtipusPerAnyPerTipusPerCategoria");
									}
								} else { /* Tipus */
									tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems3, "cercaSubtipusPerAnyPerMacroPerCategoria");
								}
							}
						} else { /* Macro */
							if (opcio.contains("Tipus")) {
								for (EstadItem itemCat : lstItemsCat) {
									List<EstadItem>	lstItems3 = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAnyPerCategoria(itemCat.getCodi(), cobrat));
									itemCat.setLstSubItems(lstItems3);
									tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems3, "cercaSubtipusPerAnyPerTipusPerCategoria");
								}
							} else { /* Tipus */
								tractaSubtipus(item.getCodi(), "", lstItemsCat, "cercaSubtipusPerAnyPerCategoria");
							}
						}						
					}
				} else { /* Categoria */
					if (opcio.contains("Macro")) {
						for (EstadItem item : lstItems) {
							List<EstadItem>	lstItems3 = ompleLlistaMacro("Any", macroTipusOpRepository.cercaMacroPerAnyPerIngDes(item.getCodi(), cobrat));
							item.setLstSubItems(lstItems3);
							if (opcio.contains("Tipus")) {
								for (EstadItem item3 : lstItems3) {
									List<EstadItem>	lstItems4 = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAnyPerMacro(Integer.valueOf(item3.getCodi()), cobrat));						
									item3.setLstSubItems(lstItems4);
									tractaSubtipus(item.getCodi(), "", lstItems4, "cercaSubtipusPerAnyPerTipus");
								}
							} else {
								tractaSubtipus(item.getCodi(), "", lstItems3, "cercaSubtipusPerAnyPerMacro");
							}
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							for (EstadItem item : lstItems) {
								List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerAnyPerIngDes(item.getCodi(), cobrat));
								item.setLstSubItems(lstItems3);
								tractaSubtipus(item.getCodi(), "", lstItems3, "cercaSubtipusPerAnyPerTipus");
							}
						} else { /* Tipus */
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerAnyPerIngDes");
						}
					}						
				}
				
			} else { /* IngDes */
				if(opcio.contains("Categoria")) {
					lstItems = ompleLlistaCategoria("Any", categoriaRepository.cercaCategoriaPerAny(cobrat));
	
					if (opcio.contains("Macro")) {
						for (EstadItem itemCat : lstItems) {
							List<EstadItem>	lstItems3 = ompleLlistaMacro("Any", macroTipusOpRepository.cercaMacroPerAnyPerCategoria(itemCat.getCodi(), cobrat));
							itemCat.setLstSubItems(lstItems3);
							if (opcio.contains("Tipus")) {
								for (EstadItem item3 : lstItems3) {
									List<EstadItem>	lstItems4 = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAnyPerMacro(Integer.valueOf(item3.getCodi()), cobrat));						
									item3.setLstSubItems(lstItems4);
									tractaSubtipus("", itemCat.getCodi(), lstItems4, "cercaSubtipusPerAnyPerTipusPerCategoria");
								}
							} else { /* Tipus */
								tractaSubtipus("", itemCat.getCodi(), lstItems3, "cercaSubtipusPerAnyPerMacroPerCategoria");
							}
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							for (EstadItem itemCat : lstItems) {
								List<EstadItem>	lstItems3 = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAnyPerCategoria(itemCat.getCodi(), cobrat));
								itemCat.setLstSubItems(lstItems3);
								tractaSubtipus("", itemCat.getCodi(), lstItems3, "cercaSubtipusPerAnyPerTipusPerCategoria");
							}
						} else { /* Tipus */
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerAnyPerCategoria");
						}
					}						
				} else { /* Categoria */
					if (opcio.contains("Macro")) {
						lstItems = ompleLlistaMacro("Any", macroTipusOpRepository.cercaMacroPerAny(filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
	
						if (opcio.contains("Tipus")) {
							for (EstadItem item3 : lstItems) {
								List<EstadItem>	lstItems4 = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAnyPerMacro(Integer.valueOf(item3.getCodi()), cobrat));						
								item3.setLstSubItems(lstItems4);
								tractaSubtipus("", "", lstItems, "cercaSubtipusPerAnyPerTipus");
							}
						} else {
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerAnyPerMacro");
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							lstItems = ompleLlistaTipus("Any", tipusOpRepository.cercaTipusPerAny(cobrat));
	
							tractaSubtipus("", "", lstItems, "cercaSubtipusPerAnyPerTipus");
						} else { /* Tipus */
							if (opcio.contains("Subtipus")) {
								lstItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAny(cobrat));
							}							
						}
					}						
				}
			}
			
			Integer anyInicial = 1988;
//			Integer anyFinal = Calendar.getInstance().get(Calendar.YEAR);
			Integer anyFinal = operacionsRepository.cercaAnyFinal();
	        Double[] arrayTotals = new Double[80];
	        for (Integer i=anyInicial; i<=anyFinal; i++) {
				arrayTotals[i-anyInicial]= 0.0;
	        }

	        for (Integer i=anyInicial; i<=anyFinal; i++) {
	        	ItemList itemCap = new ItemList();
	        	itemCap.setValor(i.toString());
	        	itemCap.setText(i.toString());
				lstCapcaleres.add(itemCap);
				for (EstadItem item : lstItems) {
	            	arrayTotals[i-anyInicial] = arrayTotals[i-anyInicial] + item.getLstValors().get(i-anyInicial);
//	            	log.info("Total Any " + i + ": Acumulat = " + arrayTotals[i-anyInicial] + " + Valor " + item.getDescrip() + " = " + item.getLstValors().get(i-anyInicial));
				}
				
				lstValorsTotals.add(arrayTotals[i-anyInicial]);
				totalTotals += arrayTotals[i-anyInicial];
	        }
			
		}

		log.info("Retorna " + lstItems.size() + " items");

        totals.setLstValors(lstValorsTotals);
        totals.setTotal(totalTotals);

		taula.setTitol(titol);
		taula.setLstCapcaleres(lstCapcaleres);
		taula.setLstItems(lstItems);
		taula.setTotals(totals);

		return taula;
	}

	public List<EstadItem> ompleLlistaItemsPerMes(Integer any, String cobrat, List<Long> lstMacrosEscollides, List<String> lstCategoriesEscollides) {
		List<EstadItem>	lstItems = new ArrayList<>();
		if(opcio.contains("IngDes")) {		
			lstItems = ompleLlistaIngDes("Mes", macroTipusOpRepository.cercaIngDesPerMes(any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
	
			if (opcio.contains("Categoria")) {
				for (EstadItem item : lstItems) {
					List<EstadItem>	lstItemsCat = ompleLlistaCategoria("Mes", categoriaRepository.cercaCategoriaPerMesPerIngDes(item.getCodi(), any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
					if (opcio.contains("Fix")) {
						lstItemsCat = ompleLlista2Categoria("Mes", lstItemsCat, categoriaRepository.cercaCategoriaFixPerMesPerIngDes(item.getCodi(), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
					}
					item.setLstSubItems(lstItemsCat);
					if (opcio.contains("Macro")) {
						for (EstadItem itemCat : lstItemsCat) {
							List<EstadItem>	lstItems3 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMesPerCategoriaPerIngDes(item.getCodi(), itemCat.getCodi(), any, cobrat));
							itemCat.setLstSubItems(lstItems3);
							if (opcio.contains("Tipus")) {
								for (EstadItem item3 : lstItems3) {
									List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacroPerCategoriaPerIngDes(item.getCodi(), itemCat.getCodi(), Integer.valueOf(item3.getCodi()), any, cobrat));						
									
									item3.setLstSubItems(lstItems4);
									tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems4, "cercaSubtipusPerMesPerIngDesPerTipusPerCategoria");
								}
							} else { /* Tipus */
								tractaSubtipus(item.getCodi(), itemCat.getCodi(), lstItems3, "cercaSubtipusPerMesPerIngDesPerMacro");
							}
						}
					} else { /* Macro */
						if (opcio.contains("Tipus")) {
							for (EstadItem item2 : lstItemsCat) {
								List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerCategoria(item2.getCodi(), any, cobrat));
								item2.setLstSubItems(lstItems3);
								tractaSubtipus(item.getCodi(), item2.getCodi(), lstItems3, "cercaSubtipusPerMesPerTipusPerCategoria");
							}
						} else { /* Tipus */
							tractaSubtipus(item.getCodi(), "", lstItemsCat, "cercaSubtipusPerMesPerIngDesPerCategoria");
							log.info("getTaulaOpcio - retorn tractaSubtipus");
						}
					}						
				}
			} else { /* Categoria */
				if (opcio.contains("Macro")) {
					for (EstadItem item : lstItems) {
						log.info("getTaulaOpcio - cercaMacroPerMesPerIngDes");
						List<EstadItem>	lstItems3 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMesPerIngDes(item.getCodi(), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
						item.setLstSubItems(lstItems3);
						if (opcio.contains("Tipus")) {
							for (EstadItem item3 : lstItems3) {
								List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacroPerIngDes(item.getCodi(), Integer.valueOf(item3.getCodi()), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));						
								item3.setLstSubItems(lstItems4);
								tractaSubtipus(item.getCodi(), "", lstItems4, "cercaSubtipusPerMesPerTipusPerIngDes");
							}
						} else {
							tractaSubtipus(item.getCodi(), "", lstItems3, "cercaSubtipusPerMesPerIngDesPerMacro");
						}
					}
				} else { /* Macro */
					if (opcio.contains("Tipus")) {
						for (EstadItem item : lstItems) {
							List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerIngDes(item.getCodi(), any, cobrat));
							item.setLstSubItems(lstItems3);
							tractaSubtipus(item.getCodi(), "", lstItems3, "cercaSubtipusPerMesPerTipusPerIngDes");
						}
					} else { /* Tipus */
						tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerIngDes");
					}
				}						
			}
			
		} else { /* IngDes */
			if(opcio.contains("Categoria")) {
				lstItems = ompleLlistaCategoria("Mes", categoriaRepository.cercaCategoriaPerMes(any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
				if (opcio.contains("Fix")) {
					lstItems = ompleLlista2Categoria("Mes", lstItems, categoriaRepository.cercaCategoriaFixPerMes(any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
				}
	
				if (opcio.contains("Macro")) {
					for (EstadItem itemCat : lstItems) {
						List<EstadItem>	lstItems3 = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMesPerCategoria(itemCat.getCodi(), any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
						itemCat.setLstSubItems(lstItems3);
						if (opcio.contains("Tipus")) {
							for (EstadItem item3 : lstItems3) {
								List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacroPerCategoria(itemCat.getCodi(), Integer.valueOf(item3.getCodi()), any, cobrat));
								item3.setLstSubItems(lstItems4);
								tractaSubtipus("", itemCat.getCodi(), lstItems4, "cercaSubtipusPerMesPerTipusPerCategoria");
							}
						} else { /* Tipus */
							tractaSubtipus("", itemCat.getCodi(), lstItems3, "cercaSubtipusPerMesPerMacroPerCategoria");
						}
					}
				} else { /* Macro */
					if (opcio.contains("Tipus")) {
						for (EstadItem itemCat : lstItems) {
							List<EstadItem>	lstItems3 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerCategoria(itemCat.getCodi(), any, cobrat));
							itemCat.setLstSubItems(lstItems3);
							tractaSubtipus("", itemCat.getCodi(), lstItems3, "cercaSubtipusPerMesPerTipusPerCategoria");
						}
					} else { /* Tipus */
						tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerCategoria");
					}
				}						
			} else { /* Categoria */
				if (opcio.contains("Macro")) {
					lstItems = ompleLlistaMacro("Mes", macroTipusOpRepository.cercaMacroPerMes(any, filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));
	
					if (opcio.contains("Tipus")) {
						for (EstadItem item3 : lstItems) {
							log.info("getTaulaOpcio - cercaTipusPerMesPerMacro");
							List<EstadItem>	lstItems4 = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMesPerMacro(Integer.valueOf(item3.getCodi()), any, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat));						
							item3.setLstSubItems(lstItems4);
							tractaSubtipus("", "", lstItems4, "cercaSubtipusPerMesPerTipus");
						}
					} else {
						tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerMacro");
					}
				} else { /* Macro */
					if (opcio.contains("Tipus")) {
						lstItems = ompleLlistaTipus("Mes", tipusOpRepository.cercaTipusPerMes(any, cobrat));
	
						tractaSubtipus("", "", lstItems, "cercaSubtipusPerMesPerTipus");
					} else { /* Tipus */
						if (opcio.contains("Subtipus")) {
							lstItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMes(any, cobrat));
						}							
					}
				}						
			}
		}
		
		return lstItems;
	}

	public List<EstadItem> ompleLlistaIngDes(String interval, List<Object[]> lstResultQuery) {
		List<EstadItem> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        String ingDesActual = "";		
        EstadItem item = null;
        List<Double> lstValors = new ArrayList<>();
        Double totalItem = 0.0;
		Integer valorInicial = 1;
		Integer valorFinal = 12;
		Integer valorActual = 13;
        if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    		valorActual = valorInicial;
    	} else if (interval.equals("Dies")) {
    		valorFinal = 1;            	
        }
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            String  ingDes = (String) resultat[0];
            Integer valor = 0;
            Double  quantitat = 0.0;
            if (interval.equals("Dies")) {
	            quantitat = (Double) resultat[1];      	
            } else {
	            valor = (Integer) resultat[1];
	            quantitat = (Double) resultat[2];
            }

            if (!ingDes.equals(ingDesActual)) {
                while (!ingDesActual.equals("") && valorActual <= valorFinal) {
                	lstValors.add(0.0);
                	valorActual++;
                }
                item = new EstadItem();
                item.setGrup("IngDesp");
                item.setCodi(ingDes);
                item.setDescrip(ingDes);
                if (ingDes.equals("Ingressos")) {
                	item.setColor("#006600");
                } else {
                	item.setColor("#8B0000");
                }
                item.setLletra("#FFFFFF");
                item.setValor(quantitat);
                lstValors = new ArrayList<>();
                item.setLstValors(lstValors);

                lstItems.add(item);

                ingDesActual = ingDes;
                valorActual = valorInicial;
                totalItem = 0.0;
            }
            while (valorActual <= valor) {
                if (valor.equals(valorActual)) {
                	lstValors.add(quantitat);
                	totalItem += quantitat;
                	item.setTotal(totalItem);
                } else {
                	lstValors.add(0.0);
                }
                valorActual++;
            }
        }
        while (valorActual <= valorFinal) {
        	lstValors.add(0.0);
        	valorActual++;
        }
        
		return lstItems;
	}

	public List<EstadItem> ompleLlistaCategoria(String interval, List<Object[]> lstResultQuery) {

		List<EstadItem> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        String codiActual = "";
        EstadItem item = null;
        List<Double> lstValors = new ArrayList<>();
        Double totalItem = 0.0;
		Integer valorInicial = 1;
		Integer valorFinal = 12;
		Integer valorActual = 13;
        if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    		valorActual = valorInicial;
    	}
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            String  codi = (String) resultat[0];
            String  descrip = (String) resultat[1];
            String  color = (String) resultat[2];
            String  lletra = (String) resultat[3];
            Integer valor = (Integer) resultat[4];
            Double  quantitat = (Double) resultat[5];

            if (!codi.equals(codiActual)) {
                while (!codiActual.equals("") && valorActual <= valorFinal) {
                	lstValors.add(0.0);
                	valorActual++;
                }
                item = new EstadItem();
                item.setGrup("Categoria");
                item.setCodi(codi);
                item.setDescrip(descrip);
                item.setColor(color);
                item.setLletra(lletra);
                item.setValor(quantitat);
                lstValors = new ArrayList<>();
                item.setLstValors(lstValors);

                lstItems.add(item);

                codiActual = codi;
                valorActual = valorInicial;
                totalItem = 0.0;
            }
            while (valorActual <= valor) {
                if (valor.equals(valorActual)) {
                	lstValors.add(quantitat);
                	totalItem += quantitat;
                	item.setTotal(totalItem);
                } else {
                	lstValors.add(0.0);
                }
                valorActual++;
            }
        }
        while (valorActual <= valorFinal) {
        	lstValors.add(0.0);
        	valorActual++;
        }
        
		return lstItems;
	}
	
	public List<EstadItem> ompleLlista2Categoria(String interval, List<EstadItem> lstItemsCat, List<Object[]> lstResultQuery) {
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        String codiActual = "";
        EstadItem item = null;
        List<Double> lstValors2 = new ArrayList<>();
        Double totalItem = 0.0;
		Integer valorInicial = 1;
		Integer valorFinal = 12;
		Integer valorActual = 13;
        if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    		valorActual = valorInicial;
    	}
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            String  codi = (String) resultat[0];
            Integer valor = (Integer) resultat[1];
            Double  quantitat = (Double) resultat[2];

            if (!codi.equals(codiActual)) {
                while (!codiActual.equals("") && valorActual <= valorFinal) {
                	lstValors2.add(0.0);
                	valorActual++;
                }
                
                item = findItemByCodi(lstItemsCat, codi);
//                item.setValor(quantitat);
                lstValors2 = new ArrayList<>();
                item.setLstValors2(lstValors2);

                codiActual = codi;
                valorActual = valorInicial;
                totalItem = 0.0;
            }
            while (valorActual <= valor) {
                if (valor.equals(valorActual)) {
                	lstValors2.add(quantitat);
                	totalItem += quantitat;
                	item.setTotal2(totalItem);
                } else {
                	lstValors2.add(0.0);
                }
                valorActual++;
            }
        }
        while (valorActual <= valorFinal) {
        	lstValors2.add(0.0);
        	valorActual++;
        }
        
		return lstItemsCat;
	}
	
	public List<ItemList> ompleCapcaleres(String interval) {
		List<ItemList> lstCapcaleres = new ArrayList<>();

        Integer valorInicial = 1;
		Integer valorFinal = 12;

		if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    	}
        
		for (Integer i = valorInicial; i <= valorFinal; i++) {
			ItemList item = new ItemList();
			item.setText(i.toString());
			item.setValor(i.toString());
			lstCapcaleres.add(item);
		}
	
        return lstCapcaleres;
	}
	
	public List<EstadItem> ompleLlistaItemsCompara(String grup, List<Object[]> lstResultQuery) {
		List<EstadItem> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();
        EstadItem item = new EstadItem();
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            String codiTxt = "";
            if (grup == "Macro") {
                Integer	codi = (Integer) resultat[0];
                codiTxt = codi.toString();
            } else {
                Double  DBcodiTipus = (Double) resultat[0];
                Integer codiTipus = DBcodiTipus.intValue();
                codiTxt = codiTipus.toString();
            }
            String  descrip = (String) resultat[1];
            String  color = (String) resultat[2];
            Double  valor = (Double) resultat[3];
            Double  valor2 = (Double) resultat[4];
            
            item = new EstadItem();
            item.setGrup(grup);
            item.setCodi(codiTxt);
            item.setDescrip(descrip);
            item.setColor(color);
            item.setLletra("#FFFFFF");
            item.setValor(valor);
            item.setValor2(valor2);

            lstItems.add(item);
        }        
		return lstItems;
	}
	
	public List<EstadItem> ompleLlistaMacro(String interval, List<Object[]> lstResultQuery) {
		List<EstadItem> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        Integer codiActual = 0;
        EstadItem item = new EstadItem();
        List<Double> lstValors = new ArrayList<>();
        Double totalItem = 0.0;
		Integer valorInicial = 1;
		Integer valorFinal = 12;
		Integer valorActual = 13;
        if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    		valorActual = valorInicial;
    	}
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
//            Double  DBcodi = (Double) resultat[0];
            Integer codi = (Integer) resultat[0];
            String  descrip = (String) resultat[1];
            String  color = (String) resultat[2];
            Integer valor = null;
            if (resultat[3] instanceof BigInteger) {
            	BigInteger valorBI = (BigInteger) resultat[3];
            	valor = valorBI.intValue();
            } else {
            	valor = (Integer) resultat[3];
            }
            Double  quantitat = (Double) resultat[4];
            
//            if (!codi.equals(codiActual)) {
            if (!codi.equals(codiActual)) {
                while (!codiActual.equals(0) && valorActual <= valorFinal) {
                	lstValors.add(0.0);
                	valorActual++;
                }
                item = new EstadItem();
                item.setGrup("Macro");
                item.setCodi(codi.toString());
                item.setDescrip(descrip);
                item.setColor(color);
                item.setLletra("#FFFFFF");
                item.setValor(quantitat);
                lstValors = new ArrayList<>();
                item.setLstValors(lstValors);

                lstItems.add(item);

                codiActual = codi;
                valorActual = valorInicial;
                totalItem = 0.0;
            }
	            while (valorActual <= valor) {
	                if (valor.equals(valorActual)) {
	                	lstValors.add(quantitat);
	                	totalItem += quantitat;
	                	item.setTotal(totalItem);
	                } else {
	                	lstValors.add(0.0);
	                }
	                valorActual++;
	            }
        }
        while (valorActual <= valorFinal) {
        	lstValors.add(0.0);
        	valorActual++;
        }
        
		return lstItems;
	}
	
	public List<ItemGrafic> ompleLlistaGrafic(List<Object[]> lstResultQuery) {
		List<ItemGrafic> lstItemsGrafic = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

		Integer codiActual = 0;		
		Integer anyActual = 9999;
		Integer anyFinal = operacionsRepository.cercaAnyFinal();

		ItemGrafic itemMacro = null;
		List<DadesGrafic> lstDades = new ArrayList<>();
				
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Integer  codiMacro = null;
            String codiTxt= resultat[0].toString();
            if (codiTxt.indexOf(".") > 0) {
	            Double  codiMacroDB = (Double) resultat[0];
	            codiMacro = codiMacroDB.intValue(); 
            } else	codiMacro = (Integer) resultat[0];
            
            String  descripMacro = (String) resultat[1];
            String  color = (String) resultat[2];
            Integer any = (Integer) resultat[3];
            Double  quantitat = (Double) resultat[4];
            
            if (!codiMacro.equals(codiActual)) {
                while (anyActual <= anyFinal) {
                    lstDades.add(new DadesGrafic(anyActual.toString(), "0.00"));
                    anyActual++;
                }
            	codiActual = codiMacro;
            	anyActual = 1988;
            	itemMacro = new ItemGrafic();
                itemMacro.setCodi(codiMacro.toString());
                itemMacro.setDescrip(descripMacro);
                itemMacro.setColor(color);
                lstDades = new ArrayList<>();
                itemMacro.setLstDades(lstDades);
                lstItemsGrafic.add(itemMacro);
                
            }

            while (anyActual < any) {
                lstDades.add(new DadesGrafic(anyActual.toString(), "0.00"));
                anyActual++;
            }
            lstDades.add(new DadesGrafic(any.toString(), quantitat.toString()));
            anyActual++;
        }
		
        while (anyActual <= anyFinal) {
            lstDades.add(new DadesGrafic(anyActual.toString(), "0.00"));
            anyActual++;
        }
		return lstItemsGrafic;
	}

	public List<EstadItem> ompleLlistaTipus(String interval, List<Object[]> lstResultQuery) {
		List<EstadItem> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

		Integer codiActual = 0;		
        EstadItem item = new EstadItem();
        List<Double> lstValors = new ArrayList<>();
        Double totalItem = 0.0;
		Integer valorInicial = 1;
		Integer valorFinal = 12;
		Integer valorActual = 13;
        if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    		valorActual = valorInicial;
    	}
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Double  DBcodiTipus = (Double) resultat[0];
            Integer codiTipus = DBcodiTipus.intValue();
            String  descTipus = (String) resultat[1];
            Integer valor = (Integer) resultat[2];
            Double  quantitat = (Double) resultat[3];

            if (!codiTipus.equals(codiActual)) {
                while (codiActual > 0 && valorActual <= valorFinal) {
                	lstValors.add(0.0);
                	valorActual++;
                }
                item = new EstadItem();
                item.setGrup("Tipus");
                item.setCodi(codiTipus.toString());
                item.setDescrip(descTipus);
                lstValors = new ArrayList<>();
                item.setLstValors(lstValors);

                lstItems.add(item);

                codiActual = codiTipus;
                valorActual = valorInicial;
                totalItem = 0.0;
            }

            while (valorActual <= valor) {
                if (valor.equals(valorActual)) {
                	lstValors.add(quantitat);
                	totalItem += quantitat;
                	item.setTotal(totalItem);
                } else {
                	lstValors.add(0.0);
                }
                valorActual++;
            }
        }
        while (valorActual <= valorFinal) {
        	lstValors.add(0.0);
        	valorActual++;
        }
        
        return lstItems;
	}	
	
	public List<EstadItem> ompleLlistaSubtipus(String interval, List<Object[]> lstResultQuery) {
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

		List<EstadItem> lstItemsTipus = new ArrayList<>();
		Integer codiActual = 0;		
        EstadItem item = new EstadItem();
        List<Double> lstValors = new ArrayList<>();
        Double totalItem = 0.0;
		Integer valorInicial = 1;
		Integer valorFinal = 12;
		Integer valorActual = 13;
        if (interval.equals("Any")) {
        	valorInicial = 1988;
//    		valorFinal = Calendar.getInstance().get(Calendar.YEAR);
        	valorFinal = operacionsRepository.cercaAnyFinal();
    		valorActual = valorInicial;
    	}
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Double  DBcodiTipus = (Double) resultat[0];
            Integer codiSubtipus = DBcodiTipus.intValue();
            String  descTipus = (String) resultat[1];
            Integer valor = (Integer) resultat[2];
            Double  quantitat = (Double) resultat[3];

            if (!codiSubtipus.equals(codiActual)) {
                while (codiActual > 0 && valorActual <= valorFinal) {
                	lstValors.add(0.0);
                	valorActual++;
                }
                item = new EstadItem();
                item.setGrup("Subtipus");
                item.setCodi(codiSubtipus.toString());
                item.setDescrip(descTipus);
                lstValors = new ArrayList<>();
                item.setLstValors(lstValors);
                
                lstItemsTipus.add(item);

                codiActual = codiSubtipus;
                valorActual = valorInicial;
                totalItem = 0.0;
            }

            while (valorActual <= valor) {
                if (valor.equals(valorActual)) {
                	lstValors.add(quantitat);
                	totalItem += quantitat;
                	item.setTotal(totalItem);
                } else {
                	lstValors.add(0.0);
                }
                valorActual++;
            }
        }
        while (valorActual <= valorFinal) {
        	lstValors.add(0.0);
        	valorActual++;
        }   

        return lstItemsTipus;
	}	

	
	public List<EstadItem> getResumPerAny(FiltreOperacions filtre) {
		List<Long> lstMacrosEscollides = new ArrayList<>();
		lstMacrosEscollides.add(999L);
		if (filtre.getFiltreMacros() && filtre.getLstMacrosEscollides().size() == 0) {
		} else {
			if (filtre.getFiltreMacros()) {
				lstMacrosEscollides = filtre.getLstMacrosEscollides();
			}
		}
		
		List<String> lstCategoriesEscollides = new ArrayList<>();
		lstCategoriesEscollides.add("-");
		if (filtre.getFiltreCategories() && filtre.getLstCategoriesEscollides().size() == 0) {
		} else {
			if (filtre.getFiltreCategories()) {
				lstCategoriesEscollides = filtre.getLstCategoriesEscollides();
			}
		}

		String 			cobrat = filtre.getCobrat();		
		
		List<Object[]> lstResultQuery = operacionsRepository.cercaResumPerAny(filtre.getFiltreMacros(), lstMacrosEscollides, filtre.getFiltreCategories(), lstCategoriesEscollides, cobrat);
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

		List<EstadItem> lstItems = new ArrayList<>();
		Integer anyActual = 0;		
		Integer mesActual = 13;
        EstadItem item = new EstadItem();
        List<Double> lstValors = new ArrayList<>();
//        Double[] arrayTotals = {0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
        Double totalItem = 0.0;
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Integer any = (Integer) resultat[0];
            Integer mes = (Integer) resultat[1];
            Double  quantitat = (Double) resultat[2];

            if (!any.equals(anyActual)) {
                while (mesActual <= 12) {
                	lstValors.add(0.0);
                	mesActual++;
                }
                item = new EstadItem();
                item.setGrup("Anys");
                item.setCodi(any.toString());
                item.setDescrip(any.toString());
                lstValors = new ArrayList<>();
                item.setLstValors(lstValors);
                lstItems.add(item);
                anyActual = any;
                mesActual = 1;
                totalItem = 0.0;                
            }

            while (mesActual <= mes) {
                if (mes.equals(mesActual)) {
                	lstValors.add(quantitat);
                	totalItem += quantitat;
                	item.setTotal(totalItem);
                } else {
                	lstValors.add(0.0);
                }
                mesActual++;
            }

        }
        
        while (mesActual <= 12) {
        	lstValors.add(0.0);
        	mesActual++;
        }
        
        return lstItems;
	}

	private void tractaSubtipus(String ingDes, String codiCat, List<EstadItem> lstItems, String query) {
		if (opcio.contains("Subtipus")) {
			List<String> lstCategoriesEscollides = new ArrayList<>();
			lstCategoriesEscollides.add("-");
			if (filtre.getFiltreCategories() && filtre.getLstCategoriesEscollides().size() == 0) {
			} else {
				if (filtre.getFiltreCategories()) {
					lstCategoriesEscollides = filtre.getLstCategoriesEscollides();
				}
			}

			for (EstadItem item : lstItems) {
				List<EstadItem>	lstSubItems = new ArrayList<>();
				if 		(query.equals("cercaSubtipusPerMesPerIngDes"))						lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerIngDes(item.getCodi(), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerTipusPerIngDes"))				lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerTipusPerIngDes(ingDes, Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getFiltreCategories(), lstCategoriesEscollides, filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerIngDesPerTipusPerCategoria"))	lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerTipusPerCategoriaPerIngDes(ingDes, codiCat, Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerIngDesPerCategoria"))			lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerCategoriaPerIngDes(ingDes, item.getCodi(), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerIngDesPerMacro"))				lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerMacroPerIngDes(ingDes, Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerMacro"))				lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerMacro(Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerTipus"))				lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerTipus(Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getFiltreCategories(), lstCategoriesEscollides, filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerCategoria"))			lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerCategoria(item.getCodi(), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerTipusPerCategoria"))	lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerTipusPerCategoria(codiCat, Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerMesPerMacroPerCategoria"))	lstSubItems = ompleLlistaSubtipus("Mes", subtipusOpRepository.cercaSubtipusPerMesPerMacroPerCategoria(codiCat, Integer.valueOf(item.getCodi()), filtre.getAny(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerAnyPerIngDes"))				lstSubItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAnyPerIngDes(item.getCodi(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerAnyPerMacro"))				lstSubItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAnyPerMacro(Integer.valueOf(item.getCodi()), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerAnyPerTipus"))				lstSubItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAnyPerTipus(Integer.valueOf(item.getCodi()), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerAnyPerCategoria"))			lstSubItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAnyPerCategoria(item.getCodi(), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerAnyPerTipusPerCategoria"))	lstSubItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAnyPerTipusPerCategoria(codiCat, Integer.valueOf(item.getCodi()), filtre.getCobrat()));
				else if (query.equals("cercaSubtipusPerAnyPerMacroPerCategoria"))	lstSubItems = ompleLlistaSubtipus("Any", subtipusOpRepository.cercaSubtipusPerAnyPerMacroPerCategoria(codiCat, Integer.valueOf(item.getCodi()), filtre.getCobrat()));
					
				log.info("tractaSubtipus(" + ingDes + ", " + codiCat + ", " + item.getCodi() + ") - Retorna " + lstSubItems.size() + " items");
				
				item.setLstSubItems(lstSubItems);
			}
		}							
	}
	
	private EstadItem findItemByCodi(List<EstadItem> lstItems, String codi) {
	    for(EstadItem item : lstItems) {
	        if(item.getCodi().equals(codi)) {
	            return item;
	        }
	    }
	    return null;
	}	

	private String convertLstItemsToJSON(List<ItemGrafic> lstItemsGrafic) {
		String jsonListItemsGrafic = "[";
		for (ItemGrafic item : lstItemsGrafic) {
			String jsonLstDades = new Gson().toJson(item.getLstDades());
	
			String jsonItem = "{\"codi\": " + item.getCodi().toString() + ", \"descrip\": \"" + item.getDescrip() + "\", \"color\": \"" + item.getColor() + "\", \"lstValors\": " + jsonLstDades + "},";
			jsonListItemsGrafic += jsonItem;
		}
		jsonListItemsGrafic = jsonListItemsGrafic.substring(0, jsonListItemsGrafic.length() - 1);
		jsonListItemsGrafic += "]";
		
	//	String jsonListItemsGrafic = new Gson().toJson(lstItems);
		return jsonListItemsGrafic;
	}
}
