package cat.xavi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.CartaForm;
import cat.xavi.form.LlocsForm;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.Ciutat;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import cat.xavi.service.CiutatService;
import cat.xavi.service.LlocService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.ProducteOpService;
import cat.xavi.service.ProducteService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/llocs")
@Slf4j
public class LlocController {
	private static final String CARTA_FORM = 	"cartaForm";
	private static final String LLOCS_FORM = 	"llocsForm";
	
	private static final String MAIN_VIEW = 	"llocs/llocsMain";
	private static final String FITXA_VIEW = 	"llocs/fitxaLloc";
	private static final String COLLAPSE_TIPUS_VIEW = 	"llocs/collapseTipusLloc";
	private static final String OPERACIONS_VIEW = "llocs/operacionsLloc";
	private static final String CARTA_VIEW = "operacions/detallProductesOpCarta";

	@Autowired
	private LlocService llocService;	

	@Autowired
	private CiutatService ciutatService;	
	
	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private ProducteService producteService;	

	@Autowired
	private ProducteOpService producteOpService;	

	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) {
		log.info("inici - Llocs");
		
		LlocsForm llocsForm = new LlocsForm();

    	List<Lloc> lstItems = llocService.cercaTotsOrderByTipus();
    	List<String> lstTipusLloc = llocService.cercaTipusLlocs();
    	List<ItemList> lstItemsTipusLloc = llocService.cercaItemsTipusLlocs();

    	List<Lloc> lstLlocsPerCiutat = llocService.cercaTotsOrderByCiutat();
		List<ItemList> lstItemsCiutats = llocService.cercaItemsCiutatsPerTipusLloc("0");

    	llocsForm.setAccio("inici");
    	llocsForm.setLstItems(lstItems);
    	llocsForm.setLstTipusLloc(lstTipusLloc);
    	llocsForm.setLstItemsTipusLloc(lstItemsTipusLloc);
    	llocsForm.setLstLlocsPerCiutat(lstLlocsPerCiutat);
		llocsForm.setLstItemsCiutats(lstItemsCiutats);
    	Lloc lloc = new Lloc();
    	llocsForm.setLloc(lloc);
		List<Operacio> lstOperacions =  new ArrayList<Operacio>();
		llocsForm.setLstOperacionsLloc(lstOperacions);

    	model.addAttribute(LLOCS_FORM, llocsForm);

		CartaForm cartaForm = new CartaForm();
		List<ProducteOp> lstProductesOpCarta =  new ArrayList<ProducteOp>();
		cartaForm.setLstProductesOpCarta(lstProductesOpCarta);
		
    	model.addAttribute(CARTA_FORM, cartaForm);

		return new ModelAndView(MAIN_VIEW);
	}

	@RequestMapping(value = "afegir", method = RequestMethod.GET) 
	public final ModelAndView afegir(LlocsForm llocsForm, Model model) throws Exception {
		log.info("afegir - Inici");
		
		llocsForm.setCodiSelected(0L);
		llocsForm = ompleDadesFitxa(llocsForm);

		llocsForm.setAccio("afegir");
		llocsForm.getLloc().setCodilloc(null);
    	model.addAttribute(LLOCS_FORM, llocsForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "editar", method = RequestMethod.GET) 
	public final ModelAndView editar(LlocsForm llocsForm, Model model) throws Exception {
		log.info("editar - Inici");
		
		llocsForm = ompleDadesFitxa(llocsForm);

    	llocsForm.setAccio("editar");
    	model.addAttribute(LLOCS_FORM, llocsForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "desar", method = RequestMethod.GET) 
	public final ModelAndView desar(LlocsForm llocsForm, Model model) throws Exception {
		log.info("desar - Inici");
		
		Lloc lloc = llocsForm.getLloc();
		
		llocService.desar(lloc);
    	llocsForm.setAccio("desar");

    	model.addAttribute(LLOCS_FORM, llocsForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "eliminar", method = RequestMethod.GET) 
	public final ModelAndView eliminar(LlocsForm llocsForm, Model model) throws Exception {
		log.info("eliminar - Inici");
		
		Long codilloc = llocsForm.getLloc().getCodilloc();
		
		llocService.eliminar(codilloc);

    	llocsForm.setAccio("inici");
		llocsForm.setLloc(null);
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "refrescarOperacions", method = RequestMethod.GET) 
	public final ModelAndView refrescarOperacions(LlocsForm llocsForm, Model model) throws Exception {
		log.info("refrescarOperacions - Inici");
		
		llocsForm = ompleDadesOperacionsPerLloc(llocsForm);

		llocsForm.setAccio("editar");
    	model.addAttribute(LLOCS_FORM, llocsForm);
		
		return new ModelAndView(OPERACIONS_VIEW);
	}

	@RequestMapping(value = "refrescarCarta", method = RequestMethod.GET) 
	public final ModelAndView refrescarCarta(LlocsForm llocsForm, Model model) throws Exception {
		log.info("refrescarCarta - Inici");
		
		CartaForm cartaForm = new CartaForm();
		List<Producte> lstProductesCarta = producteService.cercaPerLloc(llocsForm.getCodiSelected());
		cartaForm.setLstProductesCarta(lstProductesCarta);
		
		List<ProducteOp> lstProductesOpCarta = producteOpService.cercaPerLloc(llocsForm.getCodiSelected());
		cartaForm.setLstProductesOpCarta(lstProductesOpCarta);
		
    	model.addAttribute(CARTA_FORM, cartaForm);

//		
//		llocsForm = ompleDadesOperacionsPerLloc(llocsForm);
//
//		llocsForm.setAccio("editar");
//    	model.addAttribute(LLOCS_FORM, llocsForm);
		
		return new ModelAndView(CARTA_VIEW);
	}
	
	@RequestMapping(value = "ompleCollapseTipusLloc", method = RequestMethod.GET) 
	public final ModelAndView ompleCollapseTipusLloc(LlocsForm llocsForm, Model model) throws Exception {
		String tipusLloc = llocsForm.getTipusSelected();
		log.info("ompleCollapseTipuslloc -" + tipusLloc);
		
		List<Ciutat> lstCiutats = llocService.cercaCiutatsPerTipusLloc(tipusLloc);
		List<ItemList> lstItemsCiutats = llocService.cercaItemsCiutatsPerTipusLloc(tipusLloc);
    	List<Lloc> lstItems = llocService.cercaPerTipusLloc(tipusLloc);

		llocsForm.setLstCiutats(lstCiutats);
		llocsForm.setLstItemsCiutats(lstItemsCiutats);
    	llocsForm.setLstItems(lstItems);
		
    	model.addAttribute(LLOCS_FORM, llocsForm);
		
		return new ModelAndView(COLLAPSE_TIPUS_VIEW);
	}

	private LlocsForm ompleDadesFitxa(LlocsForm llocsForm) {
		Long codi = llocsForm.getCodiSelected();
		
    	Lloc lloc = llocService.cercaPerId(codi);
    	List<String> lstTipusLloc = llocService.cercaTipusLlocs();
		List<Ciutat> lstCiutats = ciutatService.cercaTotes();

		llocsForm.setTeOperacions(llocService.teOperacions(codi));
		llocsForm.setLstCiutats(lstCiutats);
		llocsForm.setLloc(lloc);
    	llocsForm.setLstTipusLloc(lstTipusLloc);
		
		return llocsForm;
	}

	private LlocsForm ompleDadesOperacionsPerLloc(LlocsForm llocsForm) {
		Long codi = llocsForm.getCodiSelected();
		
		if (codi != null) {
			List<Operacio> lstOperacionsFix = operacioService.cercaPerLloc(codi);

			llocsForm.setLstOperacionsLloc(lstOperacionsFix);			
		}		
		
		return llocsForm;
	}
}
