package cat.xavi.controller;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.CompresForm;
import cat.xavi.form.ProductesForm;
import cat.xavi.form.pojo.DadesItemCompra;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreProductes;
import cat.xavi.form.pojo.ItemTree;
import cat.xavi.form.pojo.Periode;
import cat.xavi.model.Compra;
import cat.xavi.model.FamiliaProd;
import cat.xavi.model.ItemCompra;
import cat.xavi.model.Lloc;
import cat.xavi.model.Producte;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import cat.xavi.service.CompraService;
import cat.xavi.service.ItemCompraService;
import cat.xavi.service.LlocService;
import cat.xavi.service.SubTipusProdService;
import cat.xavi.service.TipusProdService;
import cat.xavi.service.VarietatProdService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/compres")
@Slf4j
public class CompraController {
	private static final String MAIN_FORM = 		"compresForm";
	private static final String PRODUCTES_FORM = 	"productesForm";
	
	private static final String MAIN_VIEW = 		"compres/compresMain";
	private static final String ITEMS_VIEW = 		"compres/itemsCompra";
	private static final String FITXA_VIEW = 		"compres/fitxaCompra";
	private static final String DETALL_VIEW = 		"compres/dadesCompra";
	private static final String DESPESES_VIEW = 		"compres/despesesAlimentacio";
	private static final String LLISTAITEMS_VIEW = 		"compres/llistaItemsCompra";
	
	@Autowired
	private CompraService compraService;	

	@Autowired
	private ItemCompraService itemCompraService;	

	@Autowired
	private TipusProdService tipusProdService;	

	@Autowired
	private SubTipusProdService subTipusProdService;	

	@Autowired
	private VarietatProdService varietatService;	

	@Autowired
	private LlocService llocService;	

	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) {
		log.info("inici - Inici");
		
		CompresForm compresForm = new CompresForm();

    	List<Compra> lstCompres = compraService.cercaTots();
    	
    	compresForm.setAccio("inici");
    	compresForm.setLstCompres(lstCompres);
    	
		ProductesForm productesForm = ompleProductesForm(compresForm);

    	model.addAttribute(PRODUCTES_FORM, productesForm);
		
    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(MAIN_VIEW);				
	}
	
	@RequestMapping(value = "editar", method = RequestMethod.GET) 
	public final ModelAndView editar(CompresForm compresForm, Model model) throws Exception {
		log.info("editar - Inici");
		
		compresForm = ompleDadesFitxa(compresForm);
		compresForm.setAccio("editar");
		
		ProductesForm productesForm = ompleProductesForm(compresForm);

    	model.addAttribute(PRODUCTES_FORM, productesForm);
    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(DETALL_VIEW);
	}
	
	@RequestMapping(value = "afegir", method = RequestMethod.GET) 
	public final ModelAndView afegir(CompresForm compresForm, Model model) throws Exception {
		log.info("afegir - Inici");
		compresForm.setCodiSelected(0L);
		compresForm = ompleDadesFitxa(compresForm);

		compresForm.setAccio("afegir");
    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "desar", method = RequestMethod.GET) 
	public final ModelAndView desar(CompresForm compresForm, Model model) throws Exception {
		log.info("desar - Inici");
		
		Compra compra = compresForm.getMain();
		
		compraService.desar(compra);
		compresForm.setAccio("desar");

    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "desarItem", method = RequestMethod.GET) 
	public final ModelAndView desarItem(CompresForm compresForm, Model model) throws Exception {
		log.info("desarItem - Inici");
		
		ItemCompra item = compresForm.getItemCompra();
		VarietatProd oVarietat = varietatService.cercaPerId(item.getVarietat().getCodivarietat()); 
		item.setVarietat(oVarietat);
		itemCompraService.desar(item);
		item = itemCompraService.afegirProductesCompra(item);

		compresForm.setCodiSelected(item.getCompra().getCodicompra());
		compresForm = ompleDadesFitxa(compresForm);
		compresForm.setAccio("desarItem");
		
		ProductesForm productesForm = ompleProductesForm(compresForm);

    	model.addAttribute(PRODUCTES_FORM, productesForm);
    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(ITEMS_VIEW);
	}
	
	@RequestMapping(value = "eliminarItem", method = RequestMethod.GET) 
	public final ModelAndView eliminarItem(CompresForm compresForm, Model model) throws Exception {
		log.info("eliminarItem - Inici");
		
		Long codiItem = compresForm.getCodiSelected();
		ItemCompra item = itemCompraService.cercaPerId(codiItem);
		itemCompraService.eliminar(codiItem);
		
		compresForm.setCodiSelected(item.getCompra().getCodicompra());
		compresForm = ompleDadesFitxa(compresForm);
		compresForm.setAccio("desarItem");

		ProductesForm productesForm = ompleProductesForm(compresForm);

    	model.addAttribute(PRODUCTES_FORM, productesForm);
    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(ITEMS_VIEW);
	}
	
	@RequestMapping(value = "refrescarItems", method = RequestMethod.GET) 
	public final ModelAndView refrescarItems(CompresForm compresForm, Model model) throws Exception {
		log.info("refrescarItems - Inici");
		
		compresForm = ompleDadesFitxa(compresForm);
		compresForm.setAccio("refrescarItems");

    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(LLISTAITEMS_VIEW);
	}
	
	@RequestMapping(value = "despesesAlimentacio", method = RequestMethod.GET) 
	public final ModelAndView despesesAlimentacio(CompresForm compresForm, Model model) throws Exception {
		log.info("despesesAlimentacio   - Inici");
		
		Calendar cal = Calendar.getInstance();
		Integer anyActual = cal.get(Calendar.YEAR);
		Integer mesActual = cal.get(Calendar.MONTH) + 1;
		
		List<Integer> lstAnys = new ArrayList<Integer> ();
        for (Integer i=anyActual; i>=1988; i--) {
        	lstAnys.add(i);
        }		
		
		cal.set(Calendar.YEAR, anyActual);
		cal.set(Calendar.MONTH, Calendar.JANUARY);
		cal.set(Calendar.DAY_OF_MONTH, 1);
		Date dataIni = cal.getTime();
		cal.set(Calendar.YEAR, anyActual);
		cal.set(Calendar.MONTH, Calendar.DECEMBER);
		cal.set(Calendar.DAY_OF_MONTH, 31);
		Date dataFi = cal.getTime();
		
        Periode periode1 = new Periode();
        periode1.setModus("Any");
        periode1.setAny(anyActual);
        periode1.setMes(mesActual);
		periode1.setDataIni(dataIni);
		periode1.setDataFi(dataFi);
		
		cal.set(Calendar.YEAR, anyActual - 1);
		cal.set(Calendar.MONTH, Calendar.JANUARY);
		cal.set(Calendar.DAY_OF_MONTH, 1);
		Date dataIni2 = cal.getTime();
		cal.set(Calendar.YEAR, anyActual - 1);
		cal.set(Calendar.MONTH, Calendar.DECEMBER);
		cal.set(Calendar.DAY_OF_MONTH, 31);
		Date dataFi2 = cal.getTime();
        Periode periode2 = new Periode();
        periode2.setModus("Any");
        periode2.setAny(cal.get(Calendar.YEAR));
        periode1.setMes(mesActual);
		periode2.setDataIni(dataIni2);
		periode2.setDataFi(dataFi2);
		
		EstadTaula taula = compraService.getTaulaDespesesAlimentacio(periode1, periode2);
		
		List<SubTipusProd> lstSubTipusProd = subTipusProdService.cercaPerTipusProd(1L);
//		List<Object[]> lstDespesesPerSubtipusProd = compraService.cercaDespesesPerTipusProdPeriode(1L, dataIni, dataFi);
		
		compresForm.setLstAnys(lstAnys);
		compresForm.setPeriode1(periode1);
		compresForm.setPeriode2(periode2);
		compresForm.setTaula(taula);
		compresForm.setLstSubTipusProd(lstSubTipusProd);
		
//		compresForm = ompleDadesFitxa(compresForm);
//		compresForm.setAccio("refrescarItems");
//
    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(DESPESES_VIEW);
	}
	
	@RequestMapping(value = "actualitzarDespeses", method = RequestMethod.GET) 
	public final ModelAndView actualitzarDespeses(CompresForm compresForm, Model model) throws Exception {
		log.info("actualitzarDespeses - Inici");
		
		Calendar cal = Calendar.getInstance();
		
		if (compresForm.getPeriode1().getModus().equals("Any")) {
			cal.set(Calendar.YEAR, compresForm.getPeriode1().getAny());
			cal.set(Calendar.MONTH, Calendar.JANUARY);
			cal.set(Calendar.DAY_OF_MONTH, 1);
			compresForm.getPeriode1().setDataIni(cal.getTime());			
			cal.set(Calendar.MONTH, Calendar.DECEMBER);
			cal.set(Calendar.DAY_OF_MONTH, 31);
			compresForm.getPeriode1().setDataFi(cal.getTime());			
		} else if (compresForm.getPeriode1().getModus().equals("Mes")) {
			cal.set(Calendar.YEAR, compresForm.getPeriode1().getAny());
			cal.set(Calendar.MONTH, compresForm.getPeriode1().getMes());
			cal.set(Calendar.DAY_OF_MONTH, 1);
			compresForm.getPeriode1().setDataIni(cal.getTime());			
			cal.set(Calendar.DAY_OF_MONTH, Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH));
			compresForm.getPeriode1().setDataFi(cal.getTime());			
		}
		log.info("actualitzarDespeses - Periode1: Modus="+compresForm.getPeriode1().getModus()+" Any="+compresForm.getPeriode1().getAny()+" DataIni="+compresForm.getPeriode1().getDataIni()+" Data Fi="+compresForm.getPeriode1().getDataFi());
		if (compresForm.getPeriode2().getModus().equals("Any")) {
			cal.set(Calendar.YEAR, compresForm.getPeriode2().getAny());
			cal.set(Calendar.MONTH, Calendar.JANUARY);
			cal.set(Calendar.DAY_OF_MONTH, 1);
			compresForm.getPeriode2().setDataIni(cal.getTime());			
			cal.set(Calendar.MONTH, Calendar.DECEMBER);
			cal.set(Calendar.DAY_OF_MONTH, 31);
			compresForm.getPeriode2().setDataFi(cal.getTime());			
		} else if (compresForm.getPeriode2().getModus().equals("Mes")) {
			cal.set(Calendar.YEAR, compresForm.getPeriode2().getAny());
			cal.set(Calendar.MONTH, compresForm.getPeriode2().getMes());
			cal.set(Calendar.DAY_OF_MONTH, 1);
			compresForm.getPeriode2().setDataIni(cal.getTime());			
			cal.set(Calendar.DAY_OF_MONTH, Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH));
			compresForm.getPeriode2().setDataFi(cal.getTime());			
		}

		EstadTaula taula = compraService.getTaulaDespesesAlimentacio(compresForm.getPeriode1(), compresForm.getPeriode2());

		compresForm.setTaula(taula);

    	model.addAttribute(MAIN_FORM, compresForm);
		
		return new ModelAndView(DESPESES_VIEW);		
	}
	
	private CompresForm ompleDadesFitxa(CompresForm compresForm) {
		Long codi = compresForm.getCodiSelected();
		log.info("ompleDadesFitxa - codi: " + codi);
		Compra compra = null;
		List<ItemCompra> lstItemsCompra = new ArrayList<ItemCompra>();
		List<DadesItemCompra> lstDadesItemsCompra = new ArrayList<DadesItemCompra>();
		List<ItemTree> lstItemsTipus = new ArrayList<>();
		List<Lloc> lstLlocs = llocService.cercaTots();
		
		if (codi != null) {
			compra = compraService.cercaPerCodiData(codi);			
			lstItemsCompra = compra.getItemsCompra();
//				log.info("COMPRA: (" + compra.getCodicompra() + ") " + compra.getDescripcio());
//				log.info("Trobats " + lstItemsCompra.size() + " Items");
//				for (ItemCompra item : lstItemsCompra) {
//					log.info("Item: (" + item.getCodiitemcompra() + ") " + item.getNomComplet() + " - " + item.getProductes().size() + " prductes");
//					for (ProducteCompra prod : item.getProductes()) {
//						log.info("Prod: (" + prod.getCodiproductecompra() + ") " + prod.getProducte().getNomComplet());
//					}
//				}

//			lstItemsCompra = itemCompraService.cercaPerCompra(codi);
			lstItemsTipus = itemCompraService.ompleLlistaItemsTipus(lstItemsCompra);
			lstItemsCompra = itemCompraService.ompleLlistaLlocsProd(lstItemsCompra);
//			lstDadesItemsCompra = itemCompraService.cercaPerCompraDetalls(codi,compra.getDiescerca());

			if (lstItemsCompra.size() > 0)
				compresForm.setTeItems(true);
		} else {
			compra = new Compra();
//			if (compresForm.getFiltre().getVarietatProdSel() != null) {
//				producte.setVarietatProd(compresForm.getFiltre().getVarietatProdSel());
//			}
		}

		compresForm.setMain(compra);
		compresForm.setLstLlocs(lstLlocs);
		compresForm.setLstItemsCompra(lstItemsCompra);
		compresForm.setLstItemsTipus(lstItemsTipus);
		compresForm.setLstDadesItemsCompra(lstDadesItemsCompra);
		
		return compresForm;
	}
	
	private ProductesForm ompleProductesForm(CompresForm compresForm) {
		String accio = compresForm.getAccio();
		
		ProductesForm productesForm = new ProductesForm();
		FiltreProductes filtre = new FiltreProductes();		

		if (accio.equals("inici")) {
	    	productesForm.setFiltre(filtre);
	    	productesForm.setMostrarBotoEditar(false);
	    	productesForm.setMostrarBotoCopiar(false);
	    	productesForm.setMostrarBotoCopiarTot(false);
	    	productesForm.setMostrarBotoAfegir(false);
		} else {
			List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
			List<SubTipusProd> lstSubTipusProd = new ArrayList<SubTipusProd>();
			TipusProd tipusProdSel = new TipusProd();
			SubTipusProd subTipusProdSel = new SubTipusProd();
			FamiliaProd familiaProdSel = new FamiliaProd();
			VarietatProd varietatProdSel = new VarietatProd();
			List<Producte> lstProductes = new ArrayList<Producte>();

			filtre.setLstTipusProd(lstTipusProd);
			filtre.setLstSubTipusProd(lstSubTipusProd);
			filtre.setTipusProdSel(tipusProdSel);
			filtre.setSubTipusProdSel(subTipusProdSel);
			filtre.setFamiliaProdSel(familiaProdSel);
			filtre.setVarietatProdSel(varietatProdSel);
			
	    	productesForm.setOrigen("compres");
	    	productesForm.setAccio("inici");
	    	productesForm.setLstProductes(lstProductes);
	    	productesForm.setMostrarBotoEditar(false);
	    	productesForm.setMostrarBotoCopiar(false);
	    	productesForm.setMostrarBotoCopiarTot(false);
	    	productesForm.setMostrarBotoAfegir(true);
		}
    	
    	productesForm.setFiltre(filtre);
    	productesForm.setProducte(new Producte());
    	
		return productesForm;
	}
	
}
