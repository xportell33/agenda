package cat.xavi.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.CartaForm;
import cat.xavi.form.EstadisticaForm;
import cat.xavi.form.FiltreOperacionsForm;
import cat.xavi.form.IniciForm;
import cat.xavi.form.OperacioForm;
import cat.xavi.form.OperacionsForm;
import cat.xavi.form.ProductesForm;
import cat.xavi.form.pojo.Compte;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.FiltreProductes;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.Ciutat;
import cat.xavi.model.DetallOp;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.EsdevenimentPersona;
import cat.xavi.model.FamiliaProd;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.Persona;
import cat.xavi.model.PersonaOp;
import cat.xavi.model.PrestecOp;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.Tipus;
import cat.xavi.model.TipusOp;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import cat.xavi.service.DetallOpService;
import cat.xavi.service.EsdevenimentService;
import cat.xavi.service.FamiliaProdService;
import cat.xavi.service.FixesService;
import cat.xavi.service.LlocService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.PersonaOpService;
import cat.xavi.service.PersonaService;
import cat.xavi.service.PrestecOpService;
import cat.xavi.service.PrestecService;
import cat.xavi.service.ProducteOpService;
import cat.xavi.service.ProducteService;
import cat.xavi.service.SubTipusOpService;
import cat.xavi.service.SubTipusProdService;
import cat.xavi.service.TipusOpService;
import cat.xavi.service.TipusProdService;
import cat.xavi.service.TipusService;
import cat.xavi.service.VarietatProdService;
import cat.xavi.service.ViatgeService;
import cat.xavi.utils.Utils.TipusDetallEnum;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/operacions")
@Slf4j
public class OperacioController {
	private static final String OPERACIO_FORM = 	"operacioForm";
	private static final String OPERACIONS_FORM = 	"operacionsForm";
	private static final String FILTRE_FORM = 		"filtreForm";
	private static final String PRODUCTES_FORM = 	"productesForm";

	private static final String MAIN_VIEW = 			"operacions/operacionsMain";
	private static final String TAULA_OPERACIONS_VIEW = "operacions/taulaOperacions";
	private static final String DETALL_OPERACIO_VIEW = 	"operacions/detallOperacio";
	private static final String DETALL_DETALLSOP_VIEW = "operacions/detallDetallsOp";
	private static final String DETALL_PRESTECOP_VIEW = "operacions/detallPrestecOp";
	private static final String DETALL_PERSONESOP_VIEW = "operacions/detallPersonesOp";
	private static final String DETALL_PRODUCTESOP_VIEW = "operacions/detallProductesOp";
	private static final String FILA_EDITAR_DETALLS_VIEW = "operacions/filaEditarDetalls";
	private static final String FILA_EDITAR_PRODUCTEOP_VIEW = "operacions/filaEditarProducteOp";
	private static final String DETALL_PRODUCTES_CARTA_VIEW = "operacions/detallProductesCarta";
	private static final String EDITAR_OPERACIO_MODAL =	"operacions/modalEditarOperacio";
	private static final String PRODUCTES_TRIA_VIEW = 	"productes/productesTria";
	private static final String LLISTA_COMPTES = 	"operacions/llistaComptes";
	private static final String RETURN_OK_VIEW = 	"fragments/returnOK";
	
	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private LlocService llocService;	

	@Autowired
	private TipusService tipusService;	

	@Autowired
	private TipusOpService tipusOpService;	

	@Autowired
	private SubTipusOpService subTipusOpService;	

	@Autowired
	private DetallOpService detallOpService;	

	@Autowired
	private FixesService fixesService;	

	@Autowired
	private PrestecService prestecService;	

	@Autowired
	private PrestecOpService prestecOpService;	

	@Autowired
	private ViatgeService viatgeService;	

	@Autowired
	private PersonaService personaService;	

	@Autowired
	private PersonaOpService personaOpService;	

	@Autowired
	private TipusProdService tipusProdService;	

	@Autowired
	private SubTipusProdService subTipusProdService;	

	@Autowired
	private FamiliaProdService familiaProdService;	

	@Autowired
	private VarietatProdService varietatProdService;	

	@Autowired
	private ProducteService producteService;	

	@Autowired
	private ProducteOpService producteOpService;	

	@Autowired
	private EsdevenimentService esdevenimentService;	


	@RequestMapping(method = RequestMethod.GET) 
	public final ModelAndView cercaOperacionsIni(IniciForm iniciForm, Model model) throws Exception {
		log.info("cercaOperacionsIni - Inici");

	  	Long idCompteActual = iniciForm.getIdCompteActual();
	  	
	  	if (idCompteActual == null) idCompteActual = 0L;

		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(idCompteActual, true, true, true);

	  	OperacionsForm operacionsForm = ompleOperacionsFormPerFiltre(filtreOperacions);
		
	  	List<Compte> lstComptes = subTipusOpService.cercaComptesPerDates(filtreOperacions.getDataIni(), filtreOperacions.getDataFi());
		Double totalComptes = 0.0;
		for (Compte compte : lstComptes) {
			totalComptes += compte.getTotalEuros();
		}
	  	operacionsForm.setLstComptes(lstComptes);
	  	operacionsForm.setTotalComptes(totalComptes);
	
		model.addAttribute(OPERACIONS_FORM, operacionsForm);
		
		FiltreOperacionsForm filtreOperacionsForm = new FiltreOperacionsForm();
		filtreOperacionsForm.setFiltreOperacions(filtreOperacions);
		
		model.addAttribute(FILTRE_FORM, filtreOperacionsForm);
		
		return new ModelAndView(MAIN_VIEW);
  }

	@RequestMapping(value = "cercaComptes", method = RequestMethod.GET) 
	public final ModelAndView cercaComptes(FiltreOperacionsForm filtreOperacionsForm, Model model) throws Exception {
		log.info("cercaComptes - Inici");
		FiltreOperacions filtreOperacions = filtreOperacionsForm.getFiltreOperacions();
		
//	  	OperacionsForm operacionsForm = ompleOperacionsFormPerFiltre(filtreOperacionsForm.getFiltreOperacions());
	  	OperacionsForm operacionsForm = new OperacionsForm();
	  	List<Compte> lstComptes = subTipusOpService.cercaComptesPerDates(filtreOperacions.getDataIni(), filtreOperacions.getDataFi());
		Double totalComptes = 0.0;
		Double factor = 0.0;
		for (Compte compte : lstComptes) {
			if (compte.getSubTipusOp().getTipusop().getIdusuari().length() == 1) factor = 1.0;
			else {
				factor = Double.valueOf(compte.getSubTipusOp().getTipusop().getIdusuari().substring(1)) / 100;
			}
			totalComptes += compte.getTotalEuros() * factor;
		}
	  	operacionsForm.setLstComptes(lstComptes);
	  	operacionsForm.setTotalComptes(totalComptes);

		model.addAttribute(OPERACIONS_FORM, operacionsForm);
	
		return new ModelAndView(LLISTA_COMPTES);
	}

	@RequestMapping(value = "cerca", method = RequestMethod.GET) 
	public final ModelAndView cercaOperacions(FiltreOperacionsForm filtreOperacionsForm, Model model) throws Exception {
		log.info("cercaOperacions - Inici");
		
	  	OperacionsForm operacionsForm = ompleOperacionsFormPerFiltre(filtreOperacionsForm.getFiltreOperacions());

		model.addAttribute(OPERACIONS_FORM, operacionsForm);
	
		return new ModelAndView(TAULA_OPERACIONS_VIEW);
	}
	
	@RequestMapping(value = "afegir", method = RequestMethod.GET) 
	public final ModelAndView afegirOperacio(OperacionsForm operacionsForm, Model model) throws Exception {
		log.info("afegirOperacio - Inici");

		Integer codiEventActual = operacionsForm.getCodiEventSelected();
		Long idCompteActual = operacionsForm.getIdCompteActual();

		OperacioForm operacioForm = new OperacioForm();
		
		Operacio operacio = new Operacio();
		Tipus tipus = tipusService.cercaPerId("DX");
		SubTipusOp origen = subTipusOpService.cercaPerId(idCompteActual);
		operacio.setCodievent(codiEventActual);
		operacio.setDia(new Date());
		operacio.setTipus(tipus);
		operacio.setOrigen(origen);

		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);
		List<Ciutat> lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc("0");
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		String tipusLlocSel = "0";
		Long ciutatLlocSel = 0L;
		List<PersonaOp> lstPersonesOp = new ArrayList<PersonaOp>();
				
		if (codiEventActual != null) {
			Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEventActual);
			if (event.getLloc() != null) {
				operacio.setLloc(event.getLloc());
				tipusLlocSel = event.getLloc().getTipuslloc();
				ciutatLlocSel = event.getLloc().getCiutat().getCodiciutat();
				
				lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(ciutatLlocSel);
				lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc("0");
				lstLlocs = llocService.cercaPerTipusCiutatLloc(tipusLlocSel, ciutatLlocSel);
								
				operacio = operacioService.desar(operacio);

				for (EsdevenimentPersona eventPersona : event.getPersones()) {
					PersonaOp personaOpNEW = new PersonaOp();
					personaOpNEW.setOperacio(operacio);
					personaOpNEW.setPersona(eventPersona.getPersona());
					
					personaOpService.desar(personaOpNEW);
					lstPersonesOp.add(personaOpNEW);
				}
			}			
		}
		List<Esdeveniment> lstEvents = esdevenimentService.cercaTots();
		List<Tipus> lstTipus = tipusService.cercaTotsActius();
		List<TipusOp> lstTipusOrigens = tipusOpService.cercaTipusOrigens();
		List<SubTipusOp> lstOrigens = subTipusOpService.cercaComptesOrigen();
		TipusOp tipusDestiSel = new TipusOp();
		List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
		List<SubTipusOp> lstDestins = new ArrayList<SubTipusOp>();
		
		DetallOp detallOp = new DetallOp();
		List<TipusDetallEnum> lstTipusDetall = detallOpService.cercaTotsTipusDetall();
		List<DetallOp> lstDetallsOp = new ArrayList<DetallOp>();
		List<PrestecOp> lstPrestecsOp = new ArrayList<PrestecOp>();
		List<DetallOp> lstLabelsOp = new ArrayList<DetallOp>();
		
		List<Persona> lstPersones = personaService.cercaTotesActives();
		ProducteOp producteOp = new ProducteOp();
		List<ProducteOp> lstProductesOp = new ArrayList<ProducteOp>();
		
		List<Producte> lstProductes = new ArrayList<Producte>();
		List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
		List<SubTipusProd> lstSubTipusProd = new ArrayList<SubTipusProd>();
		TipusProd tipusProdSel = new TipusProd();
		SubTipusProd subTipusProdSel = new SubTipusProd();
		FamiliaProd familiaProdSel = new FamiliaProd();
		VarietatProd varietatProdSel = new VarietatProd();
		if (lstTipusProd.size() > 0) {
			tipusProdSel = lstTipusProd.get(0);
			List<SubTipusProd> lstSubTipusProd2 = new ArrayList<>(tipusProdSel.getSubTipusProd());
			if (lstSubTipusProd2.size() > 0) {
				subTipusProdSel = lstSubTipusProd2.get(0);
				List<FamiliaProd> lstFamiliesProd = new ArrayList<>(subTipusProdSel.getFamiliesProd());
				if (lstFamiliesProd.size() > 0) {
					familiaProdSel = lstFamiliesProd.get(0);
					List<VarietatProd> lstVarietatsProd = new ArrayList<>(familiaProdSel.getVarietatsProd());
					if (lstVarietatsProd.size() > 0) {
						varietatProdSel = lstVarietatsProd.get(0);
						lstProductes = new ArrayList<>(varietatProdSel.getProductes());
					}
				}
			}
		}
		
		operacioForm.setOperacio(operacio);
		operacioForm.setLstEvents(lstEvents);
		operacioForm.setTipusLlocSel(tipusLlocSel);
		operacioForm.setCiutatLlocSel(ciutatLlocSel);
		operacioForm.setLstTipusLloc(lstTipusLloc);
		operacioForm.setLstCiutatsLloc(lstCiutatsLloc);
		operacioForm.setLstLlocs(lstLlocs);
		operacioForm.setLstTipus(lstTipus);
		operacioForm.setLstTipusOrigens(lstTipusOrigens);
		operacioForm.setLstOrigens(lstOrigens);
		operacioForm.setTipusDestiSel(tipusDestiSel);
		operacioForm.setLstTipusDestins(lstTipusDestins);
		operacioForm.setLstDestins(lstDestins);
		operacioForm.setPreuTxt("0.00");
		operacioForm.setDetallOp(detallOp);
		operacioForm.setLstTipusDetall(lstTipusDetall);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstPrestecsOp(lstPrestecsOp);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		operacioForm.setLstPersonesOp(lstPersonesOp);
		operacioForm.setLstPersones(lstPersones);
		operacioForm.setProducteOp(producteOp);
		operacioForm.setLstProductesOp(lstProductesOp);
		operacioForm.setLstProductes(lstProductes);
		operacioForm.setTipusProdSel(tipusProdSel);
		operacioForm.setSubTipusProdSel(subTipusProdSel);
		operacioForm.setFamiliaProdSel(familiaProdSel);
		operacioForm.setVarietatProdSel(varietatProdSel);
		operacioForm.setLstTipusProd(lstTipusProd);
		operacioForm.setLstSubTipusProd(lstSubTipusProd);
		
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		ProductesForm productesForm = new ProductesForm();
		FiltreProductes filtre = new FiltreProductes();		
    	productesForm.setFiltre(filtre);
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);
    	model.addAttribute(PRODUCTES_FORM, productesForm);

    	return new ModelAndView(EDITAR_OPERACIO_MODAL);
	}

	@RequestMapping(value = "editarOperacioEstad", method = RequestMethod.GET) 
	public final ModelAndView editarOperacioEstad(EstadisticaForm estadisticaForm, Model model) throws Exception {	
		Long codiOp = estadisticaForm.getCodiOpSelected();
	  	OperacionsForm operacionsForm = new OperacionsForm();
	  	operacionsForm.setCodiOpSelected(codiOp);
		return editarOperacio(operacionsForm, model);
	}

	@RequestMapping(value = "editar", method = RequestMethod.GET) 
	public final ModelAndView editarOperacio(OperacionsForm operacionsForm, Model model) throws Exception {		
		Long codiOp = operacionsForm.getCodiOpSelected();
		log.info("editarOperacio - codiOp: " + codiOp);

		OperacioForm operacioForm = ompleDadesOperacio(codiOp, true);

		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		ProductesForm productesForm = new ProductesForm();
		FiltreProductes filtre = new FiltreProductes();		
    	productesForm.setFiltre(filtre);
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);

    	model.addAttribute(PRODUCTES_FORM, productesForm);

		return new ModelAndView(EDITAR_OPERACIO_MODAL);
	}

	@RequestMapping(value = "copiar", method = RequestMethod.GET) 
	public final ModelAndView copiarOperacio(OperacionsForm operacionsForm, Model model) throws Exception {
		log.info("copiarOperacio - Inici");
		
		Long codiOp = operacionsForm.getCodiOpSelected();
//		OperacioForm operacioForm = ompleDadesOperacio(codiOp, false);

		Operacio operacioNEW = operacioService.copyOperacio(codiOp, false);
		OperacioForm operacioForm = ompleDadesOperacio(operacioNEW.getCodiop(), false);

//		operacioForm.setFiltreOperacions(operacionsForm.getFiltreOperacions());
		operacioForm.setOperacio(operacioNEW);

		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		ProductesForm productesForm = new ProductesForm();
		FiltreProductes filtre = new FiltreProductes();		
    	productesForm.setFiltre(filtre);
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);

    	model.addAttribute(PRODUCTES_FORM, productesForm);

		return new ModelAndView(EDITAR_OPERACIO_MODAL);
	}

	@RequestMapping(value = "copiarTot", method = RequestMethod.GET) 
	public final ModelAndView copiarTotOperacio(OperacionsForm operacionsForm, Model model) throws Exception {
		log.info("copiarTotOperacio - Inici");
		
		Long codiOp = operacionsForm.getCodiOpSelected();
//		OperacioForm operacioForm = ompleDadesOperacio(codiOp, true);

		Operacio operacioNEW = operacioService.copyOperacio(codiOp, true);
		OperacioForm operacioForm = ompleDadesOperacio(operacioNEW.getCodiop(), true);

		operacioForm.setOperacio(operacioNEW);

		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		ProductesForm productesForm = new ProductesForm();
		FiltreProductes filtre = new FiltreProductes();		
    	productesForm.setFiltre(filtre);
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);

    	model.addAttribute(PRODUCTES_FORM, productesForm);

		return new ModelAndView(EDITAR_OPERACIO_MODAL);
	}
	
	@RequestMapping(value = "eliminar", method = RequestMethod.GET) 
	public final ModelAndView eliminarOperacio(OperacionsForm operacionsForm, Model model) throws Exception {

		log.info("eliminarOperacio - Inici");

		Long codiOp = operacionsForm.getCodiOpSelected();
		
		log.info("eliminarDetall - operacio: " + codiOp );
		
		OperacioForm operacioForm = ompleDadesOperacio(codiOp, true);

//		operacioForm.setFiltreOperacions(operacionsForm.getFiltreOperacions());

		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		ProductesForm productesForm = new ProductesForm();
		FiltreProductes filtre = new FiltreProductes();		
    	productesForm.setFiltre(filtre);
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);

    	model.addAttribute(PRODUCTES_FORM, productesForm);

		return new ModelAndView(EDITAR_OPERACIO_MODAL);
	}

	@RequestMapping(value = "canviarCobrarOperacio", method = RequestMethod.GET) 
	public final ModelAndView canviarCobrarOperacio(OperacionsForm operacionsForm, Model model) throws Exception {

		Long codiOp = operacionsForm.getCodiOpSelected();
		
		log.info("canviarCobrarOperacio - operacio: " + codiOp );
		
		Operacio operacio = operacioService.cercaPerId(codiOp);

		if (operacio.getCobrat().equals("S")) {
			operacio.setCobrat("N");
		} else {
			operacio.setCobrat("S");
		}

		operacioService.desar(operacio);
		
		return new ModelAndView(RETURN_OK_VIEW);
	}
	
	@RequestMapping(value = "canviarVistOperacio", method = RequestMethod.GET) 
	public final ModelAndView canviarVistOperacio(OperacionsForm operacionsForm, Model model) throws Exception {

		Long codiOp = operacionsForm.getCodiOpSelected();
		
		log.info("canviarCobrarOperacio - operacio: " + codiOp );
		
		Operacio operacio = operacioService.cercaPerId(codiOp);

		if (operacio.getVist().equals("S")) {
			operacio.setVist("N");
		} else {
			operacio.setVist("S");
		}

		operacioService.desar(operacio);
		
		return new ModelAndView(RETURN_OK_VIEW);
	}
	
	@RequestMapping(value = "cercarDestins", method = RequestMethod.GET) 
	public final ModelAndView cercarDestins(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cercarDestins - Inici");
		
		Long tipusDestiCodi = operacioForm.getTipusDestiSel().getTipusop();
		TipusOp tipusDestiSel = new TipusOp();
		if (tipusDestiCodi > 0) {
			tipusDestiSel = tipusOpService.cercaPerId(tipusDestiCodi);
		}
		List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
		List<SubTipusOp> lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());

		operacioForm.setTipusDestiSel(tipusDestiSel);
		operacioForm.setLstTipusDestins(lstTipusDestins);
		operacioForm.setLstDestins(lstDestins);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_OPERACIO_VIEW);
	}
	
	@RequestMapping(value = "cercarLlocs", method = RequestMethod.GET) 
	public final ModelAndView cercarLlocs(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cercarDestins - Inici");

		String tipusLlocSel = operacioForm.getTipusLlocSel();
		Long ciutatLlocSel = operacioForm.getCiutatLlocSel();

		List<Ciutat> lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc("0");
		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(ciutatLlocSel);
		if (lstTipusLloc.size() == 1) {
			tipusLlocSel = lstTipusLloc.get(0);
			operacioForm.setTipusLlocSel(tipusLlocSel);
		}
		List<Lloc> lstLlocs = llocService.cercaPerTipusCiutatLloc(tipusLlocSel, ciutatLlocSel);
		if (lstLlocs.size() == 1) {
			operacioForm.getOperacio().getLloc().setCodilloc(lstLlocs.get(0).getCodilloc());
		} else {
			operacioForm.getOperacio().getLloc().setCodilloc(0L);
		}

		if (!tipusLlocSel.equals("0")) {
			Long tipusDestiCodi = llocService.cercarTipusOpPerTipusLloc(tipusLlocSel);
			TipusOp tipusDestiSel = new TipusOp();
			if (tipusDestiCodi > 0) {
				tipusDestiSel = tipusOpService.cercaPerId(tipusDestiCodi);
			}
			List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
			List<SubTipusOp> lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());

			operacioForm.setTipusDestiSel(tipusDestiSel);
			operacioForm.setLstTipusDestins(lstTipusDestins);
			operacioForm.setLstDestins(lstDestins);
		}
		operacioForm.setLstCiutatsLloc(lstCiutatsLloc);
		operacioForm.setLstTipusLloc(lstTipusLloc);
		operacioForm.setLstLlocs(lstLlocs);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_OPERACIO_VIEW);
	}

	@RequestMapping(value = "canviLloc", method = RequestMethod.GET) 
	public final ModelAndView canviLloc(OperacioForm operacioForm, Model model) throws Exception {
		log.info("canviLloc - Inici");

		Long codiLloc = operacioForm.getOperacio().getLloc().getCodilloc();		

		Lloc lloc = llocService.cercaPerId(codiLloc);
		Long ciutatLlocSel = lloc.getCiutat().getCodiciutat();
		String tipusLlocSel = lloc.getTipuslloc();
			
		operacioForm.setCiutatLlocSel(ciutatLlocSel);
		operacioForm.setTipusLlocSel(tipusLlocSel);
		
		List<Ciutat> lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc("0");
		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(ciutatLlocSel);
		List<Lloc> lstLlocs = llocService.cercaPerTipusCiutatLloc(tipusLlocSel, ciutatLlocSel);

		if (!tipusLlocSel.equals("0")) {
			Long tipusDestiCodi = llocService.cercarTipusOpPerTipusLloc(tipusLlocSel);
			TipusOp tipusDestiSel = new TipusOp();
			if (tipusDestiCodi > 0) {
				tipusDestiSel = tipusOpService.cercaPerId(tipusDestiCodi);
			}
			List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
			List<SubTipusOp> lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());

			operacioForm.setTipusDestiSel(tipusDestiSel);
			operacioForm.setLstTipusDestins(lstTipusDestins);
			operacioForm.setLstDestins(lstDestins);
		}
		operacioForm.setLstCiutatsLloc(lstCiutatsLloc);
		operacioForm.setLstTipusLloc(lstTipusLloc);
		operacioForm.setLstLlocs(lstLlocs);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_OPERACIO_VIEW);
	}
	
	@RequestMapping(value = "cercarDetallOp", method = RequestMethod.GET) 
	public final ModelAndView cercarDetallOp(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cercarDetallOp - Inici");

		String tipusDetallSel = operacioForm.getDetallOp().getTipusdetall();

		List<DetallOp> lstDetallsOp = new ArrayList<DetallOp>();
		List<PrestecOp> lstPrestecsOp = new ArrayList<PrestecOp>();
		List<DetallOp> lstLabelsOp = new ArrayList<DetallOp>();
		List<ItemList> lstItems = new ArrayList<ItemList>();
		List<Operacio> lstOperacionsPrestec = new ArrayList<Operacio>();
		if (tipusDetallSel.equals("Fix")) {
			lstItems = fixesService.cercaItemsTotsActius();
		} else if (tipusDetallSel.equals("Prestec")) {
			lstItems = prestecService.cercaItemsTots();
			lstPrestecsOp = prestecOpService.cercaPerOperacio(operacioForm.getOperacio().getCodiop());
			if (operacioForm.getDetallOp().getNumero() != null) {
				lstOperacionsPrestec = prestecService.cercaOperacionsPrestec(operacioForm.getOperacio().getCodiop(), operacioForm.getDetallOp().getNumero().longValue());
			}
		} else if (tipusDetallSel.equals("Viatge")) {
			lstItems = viatgeService.cercaItemsTotsActius();
		} else if (tipusDetallSel.equals("Label")) {
			lstItems = detallOpService.cercaItemsTotsLabels();
		} 
		log.info("cercarDetallOp - Trobem " + lstItems.size() + " items");
		
		operacioForm.setLstItemsDetallOp(lstItems);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		operacioForm.setLstPrestecsOp(lstPrestecsOp);
		operacioForm.setLstItemsDetallOp(lstItems);
		operacioForm.setLstOperacionsPrestec(lstOperacionsPrestec);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_DETALLSOP_VIEW);		
	}

	@RequestMapping(value = "cridarTriaProductes", method = RequestMethod.GET) 
	public final ModelAndView cridarTriaProductes(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cridarTriaProductes - inici");

		ProductesForm productesForm = new ProductesForm();
		
		List<Producte> lstProductes = new ArrayList<Producte>();

		FiltreProductes filtre = new FiltreProductes();		
		List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
		List<SubTipusProd> lstSubTipusProd = new ArrayList<SubTipusProd>();
		TipusProd tipusProdSel = new TipusProd();
		SubTipusProd subTipusProdSel = new SubTipusProd();
		FamiliaProd familiaProdSel = new FamiliaProd();
		VarietatProd varietatProdSel = new VarietatProd();
		filtre.setLstTipusProd(lstTipusProd);
		filtre.setLstSubTipusProd(lstSubTipusProd);
		filtre.setTipusProdSel(tipusProdSel);
		filtre.setSubTipusProdSel(subTipusProdSel);
		filtre.setFamiliaProdSel(familiaProdSel);
		filtre.setVarietatProdSel(varietatProdSel);
		
    	productesForm.setAccio("inici");
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);
    	productesForm.setLstProductes(lstProductes);
    	
    	productesForm.setFiltre(filtre);
    	productesForm.setProducte(new Producte());

		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(PRODUCTES_TRIA_VIEW);				
	}
	
	@RequestMapping(value = "cercarUltimPreuProd", method = RequestMethod.GET) 
	public final ModelAndView cercarUltimPreuProd(OperacioForm operacioForm, Model model) throws Exception {
		Long codiProdAct = operacioForm.getProducteOp().getProducte().getCodi();
		Long codiLlocAct = operacioForm.getOperacio().getLloc().getCodilloc();
		log.info("cercarUltimPreuProd - codiLlocAct: " + codiLlocAct + " codiLlocAct: " + codiLlocAct);

		Double ultimPreu = producteOpService.cercaUltimPreuProductePerLloc(codiLlocAct, codiProdAct);

		ProducteOp producteOp = new ProducteOp();
		producteOp.setPreu(ultimPreu);

		operacioForm.setProducteOp(producteOp);

		model.addAttribute(OPERACIO_FORM, operacioForm);

		return new ModelAndView(FILA_EDITAR_PRODUCTEOP_VIEW);		
	}
	
	@RequestMapping(value = "cercarProductesCarta", method = RequestMethod.GET) 
	public final ModelAndView cercarProductesCarta(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cercarProductesCarta - Inici");

		Long codiLloc = operacioForm.getOperacio().getLloc().getCodilloc();
				
		CartaForm cartaForm = new CartaForm();
		List<Producte> lstProductesCarta = producteService.cercaPerLloc(codiLloc);
		cartaForm.setLstProductesCarta(lstProductesCarta);
		
    	model.addAttribute("cartaForm", cartaForm);
		
		return new ModelAndView(DETALL_PRODUCTES_CARTA_VIEW);
	}
		
	@RequestMapping(value = "cercarProductesOLD", method = RequestMethod.GET) 
	public final ModelAndView cercarProductesOLD(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cercarProductes - Inici");
		
		Long codiTipusProdSel = operacioForm.getTipusProdSel().getCoditipus();
		Long codiSubTipusProdSel = operacioForm.getSubTipusProdSel().getCodisubtipus();
		Long codiFamiliaProdSel = operacioForm.getFamiliaProdSel().getCodifamilia();
		Long codiVarietatProdSel = operacioForm.getVarietatProdSel().getCodivarietat();
		
		List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
		TipusProd tipusProdSel = new TipusProd();
		SubTipusProd subTipusProdSel = new SubTipusProd();
		FamiliaProd familiaProdSel = new FamiliaProd();
		VarietatProd varietatProdSel = new VarietatProd();
		List<Producte> lstProductes = new ArrayList<Producte>();
		if (lstTipusProd.size() > 0) {
			if (codiTipusProdSel == 0) {
				tipusProdSel = lstTipusProd.get(0);
			} else {
				tipusProdSel = tipusProdService.cercaPerId(codiTipusProdSel);
			}
			if (codiSubTipusProdSel == 0) {
				List<SubTipusProd> lstSubTipusProd = new ArrayList<>(tipusProdSel.getSubTipusProd());
				subTipusProdSel = lstSubTipusProd.get(0);
			} else {
				subTipusProdSel = subTipusProdService.cercaPerId(codiSubTipusProdSel);
			}
			if (codiFamiliaProdSel == 0) {
				List<FamiliaProd> lstFamiliesProd = new ArrayList<>(subTipusProdSel.getFamiliesProd());
				familiaProdSel = lstFamiliesProd.get(0);
			} else {
				familiaProdSel = familiaProdService.cercaPerId(codiFamiliaProdSel);
			}
			if (codiVarietatProdSel == 0) {
				List<VarietatProd> lstVarietatsProd = new ArrayList<>(familiaProdSel.getVarietatsProd());
				varietatProdSel = lstVarietatsProd.get(0);
			} else {
				varietatProdSel = varietatProdService.cercaPerId(codiVarietatProdSel);
			}
			lstProductes = new ArrayList<>(varietatProdSel.getProductes());
		}

		operacioForm.setLstTipusProd(lstTipusProd);
		operacioForm.setTipusProdSel(tipusProdSel);
		operacioForm.setSubTipusProdSel(subTipusProdSel);
		operacioForm.setFamiliaProdSel(familiaProdSel);
		operacioForm.setVarietatProdSel(varietatProdSel);
		operacioForm.setLstProductes(lstProductes);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(EDITAR_OPERACIO_MODAL);
	}
	
	@RequestMapping(value = "afegirPrestecOp", method = RequestMethod.GET) 
	public final ModelAndView afegirPrestecOp(OperacioForm operacioForm, Model model) throws Exception {
		log.info("afegirPrestecOp - Inici");

		Operacio operacio = operacioForm.getOperacio();
		
		List<String> lstOpsPrestec = operacioForm.getLstOpsPrestec();
		
		for (String codiPrestecOpTxt : lstOpsPrestec) {
			Long codiPrestecOp = Long.parseLong(codiPrestecOpTxt);
			Operacio operacioDetall = operacioService.cercaPerId(codiPrestecOp);
			
			PrestecOp prestecOp = new PrestecOp();
			prestecOp.setCodiprestec(operacioForm.getCodiPrestec());
			prestecOp.setOperaciomaster(operacio);
			prestecOp.setOperaciodetall(operacioDetall);
			
			prestecOpService.desar(prestecOp);			
		}
		
		
		PrestecOp prestecOpNou = new PrestecOp();
		List<PrestecOp> lstPrestecsOp = new ArrayList<PrestecOp>();
		List<Operacio> lstOperacionsPrestec = new ArrayList<Operacio>();
		Double totalPrestecOp = 0.0;
		
//		prestecOpNou.setCodiprestec(prestecOp.getCodiprestec());
////		prestecOpNou.setCodiopmaster(prestecOp.getCodiopmaster());
////
////		lstPrestecsOp = prestecOpService.cercaPerOperacio(prestecOp.getCodiopmaster());
////		lstOperacionsPrestec = prestecService.cercaOperacionsPrestec(prestecOp.getCodiopmaster(), prestecOp.getCodiprestec());
//		prestecOpNou.setOperaciomaster(prestecOp.getOperaciomaster());

		lstPrestecsOp = prestecOpService.cercaPerOperacio(operacio.getCodiop());
		lstOperacionsPrestec = prestecService.cercaOperacionsPrestec(operacio.getCodiop(), operacioForm.getCodiPrestec());
		for (PrestecOp preOp : lstPrestecsOp) {
			totalPrestecOp += (preOp.getOperaciodetall().getPreu() / preOp.getOperaciodetall().getFactor());
		}					
		
		operacioForm.setLstPrestecsOp(lstPrestecsOp);
		operacioForm.setLstOperacionsPrestec(lstOperacionsPrestec);
		operacioForm.setTotalPrestecOp(totalPrestecOp);

		return new ModelAndView(DETALL_PRESTECOP_VIEW);		
	}
	
	@RequestMapping(value = "eliminarPrestecOp", method = RequestMethod.GET) 
	public final ModelAndView eliminarPrestecOp(OperacioForm operacioForm, Model model) throws Exception {
		log.info("eliminarPrestecOp - Inici");

		List<String> lstOpsPrestec = operacioForm.getLstOpsPrestec();
		
		Long codiPrestecOp = Long.parseLong(lstOpsPrestec.get(0));		
		Long codiop = operacioForm.getOperacio().getCodiop();
		
		log.info("eliminarPrestecOp - operacio: " + codiop + " codiPrestecOp: " + codiPrestecOp);
		
		PrestecOp prestecOp = prestecOpService.cercaPerId(codiPrestecOp);
		prestecOpService.eliminar(prestecOp);

		List<TipusDetallEnum> lstTipusDetall = detallOpService.cercaTipusDetallPendentsPerOperacio(codiop);
		List<DetallOp> lstDetallsOp = detallOpService.cercaPerOperacio(codiop);
		List<DetallOp> lstLabelsOp = detallOpService.cercaLabelsPerOperacio(codiop);

		operacioForm.setLstTipusDetall(lstTipusDetall);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_DETALLSOP_VIEW);
	}
	
	@RequestMapping(value = "afegirDetall", method = RequestMethod.GET) 
	public final ModelAndView afegirDetall(OperacioForm operacioForm, Model model) throws Exception {
		log.info("afegirDetall - Inici");
		
		Long codiop = operacioForm.getOperacio().getCodiop();
		Operacio operacio = operacioService.cercaPerId(codiop);
		
		DetallOp detallOp = operacioForm.getDetallOp();
		detallOp.setOperacio(operacio);
		// Triem la coma que apareix sempre als LABEL sense motiu explicable
		if (detallOp.getTipusdetall().equals(TipusDetallEnum.LABEL.getTipus()) && detallOp.getTexte().startsWith(",")) {
			detallOp.setTexte(detallOp.getTexte().substring(1));
		}
		
		detallOpService.desar(detallOp);

		List<TipusDetallEnum> lstTipusDetall = detallOpService.cercaTipusDetallPendentsPerOperacio(codiop);
		List<DetallOp> lstDetallsOp = detallOpService.cercaPerOperacio(codiop);
		List<DetallOp> lstLabelsOp = detallOpService.cercaLabelsPerOperacio(codiop);

		operacioForm.setLstTipusDetall(lstTipusDetall);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_DETALLSOP_VIEW);
	}
	
	@RequestMapping(value = "eliminarDetall", method = RequestMethod.GET) 
	public final ModelAndView eliminarDetall(OperacioForm operacioForm, Model model) throws Exception {
		log.info("eliminarDetall - Inici");

		Long codiop = operacioForm.getOperacio().getCodiop();
		Long codiDetallOp = operacioForm.getDetallOp().getCodidetallop();
		
		log.info("eliminarDetall - operacio: " + codiop + " codiDetallOp: " + codiDetallOp);
		
		DetallOp detallOp = detallOpService.cercaPerId(codiDetallOp);
		detallOpService.eliminar(detallOp);
		
		List<TipusDetallEnum> lstTipusDetall = detallOpService.cercaTipusDetallPendentsPerOperacio(codiop);
		List<DetallOp> lstDetallsOp = detallOpService.cercaPerOperacio(codiop);
		List<DetallOp> lstLabelsOp = detallOpService.cercaLabelsPerOperacio(codiop);

		operacioForm.setLstTipusDetall(lstTipusDetall);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_DETALLSOP_VIEW);
	}
	
	@RequestMapping(value = "afegirPersona", method = RequestMethod.GET) 
	public final ModelAndView afegirPersona(OperacioForm operacioForm, Model model) throws Exception {
		log.info("afegirPersona - Inici");
		
		Long codiop = operacioForm.getOperacio().getCodiop();
		Operacio operacio = operacioService.cercaPerId(codiop);
		Long personaSel = operacioForm.getPersonaSel();
		Persona persona = personaService.cercaPerId(personaSel);
		
		log.info("afegirPersona - operacio: " + codiop + " persona: " + personaSel);
		
		PersonaOp personaOp = new PersonaOp();
		personaOp.setPersona(persona);
		personaOp.setOperacio(operacio);
		
		personaOpService.desar(personaOp);

		List<PersonaOp> lstPersonesOp = personaOpService.cercaPerOperacio(codiop);
		List<Persona> lstPersones = personaService.cercaTotesActives();
		lstPersones.removeAll(lstPersonesOp);

		operacioForm.setLstPersonesOp(lstPersonesOp);
		operacioForm.setLstPersones(lstPersones);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_PERSONESOP_VIEW);
	}

	@RequestMapping(value = "eliminarPersona", method = RequestMethod.GET) 
	public final ModelAndView eliminarPersona(OperacioForm operacioForm, Model model) throws Exception {
		log.info("eliminarPersona - Inici");

		Long codiop = operacioForm.getOperacio().getCodiop();
		Long personaOpSel = operacioForm.getPersonaOpSel();
		
		log.info("eliminarPersona - codipersoop: " + personaOpSel);
		
		PersonaOp personaOp = personaOpService.cercaPerId(personaOpSel);
		personaOpService.eliminar(personaOp);
		
		List<PersonaOp> lstPersonesOp = personaOpService.cercaPerOperacio(codiop);
		List<Persona> lstPersones = personaService.cercaTotesActives();
		lstPersones.removeAll(lstPersonesOp);

		operacioForm.setLstPersonesOp(lstPersonesOp);
		operacioForm.setLstPersones(lstPersones);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_PERSONESOP_VIEW);
	}

	@RequestMapping(value = "editarProducteOp", method = RequestMethod.GET) 
	public final ModelAndView editarProducteOp(OperacioForm operacioForm, Model model) throws Exception {
		log.info("editarProducteOp - Inici");

		Long codiprodop = operacioForm.getProducteOp().getCodiprodop();
		log.info("editarProducteOp - codiprodop: " + codiprodop);
		ProducteOp producteOp = producteOpService.cercaPerId(codiprodop);

		VarietatProd varietatProdSel = producteOp.getProducte().getVarietatProd();
		FamiliaProd familiaProdSel = varietatProdSel.getFamiliaProd();
		SubTipusProd subTipusProdSel = familiaProdSel.getSubTipusProd();
		TipusProd tipusProdSel = subTipusProdSel.getTipusProd();
		
		List<Producte> lstProductes= new ArrayList<>(varietatProdSel.getProductes());
		
		ProductesForm productesForm = new ProductesForm();		
		FiltreProductes filtre = new FiltreProductes();
		filtre.setTipusProdSel(tipusProdSel);
		filtre.setSubTipusProdSel(subTipusProdSel);
		filtre.setFamiliaProdSel(familiaProdSel);					
		filtre.setVarietatProdSel(varietatProdSel);
		
		filtre = producteService.ompleFiltreEnvasMidaMarca(filtre, lstProductes);
				
		productesForm.setAccio("editarProducteOp");
    	productesForm.setMostrarBotoEditar(false);
    	productesForm.setMostrarBotoCopiar(false);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(true);
		productesForm.setProducteOp(producteOp);
		productesForm.setFiltre(filtre);
		productesForm.setLstProductes(lstProductes);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(PRODUCTES_TRIA_VIEW);
	}
	
	@RequestMapping(value = "eliminarProducte", method = RequestMethod.GET) 
	public final ModelAndView eliminarProducte(OperacioForm operacioForm, Model model) throws Exception {
		log.info("eliminarProducte - Inici");
		
		Long codiop = operacioForm.getOperacio().getCodiop();
		Long codiprodop = operacioForm.getProducteOp().getCodiprodop();
		ProducteOp producteOp = producteOpService.cercaPerId(codiprodop);
		
		producteOpService.eliminar(producteOp);

		Operacio operacio = operacioService.cercaPerId(codiop);
		producteOp = new ProducteOp();
		List<ProducteOp> lstProductesOp = producteOpService.cercaPerOperacio(codiop);
		Double totalProducteOp = 0.0;
		for (ProducteOp prodOp : lstProductesOp) {
			totalProducteOp += (prodOp.getQuant() * prodOp.getPreu());
		}
		
		operacioForm.setOperacio(operacio);
		operacioForm.setProducteOp(producteOp);
		operacioForm.setLstProductesOp(lstProductesOp);
		operacioForm.setTotalProducteOp(totalProducteOp);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_PRODUCTESOP_VIEW);
	}	
	
	@RequestMapping(value = "desarProducte", method = RequestMethod.GET) 
	public final ModelAndView desarProducte(OperacioForm operacioForm, Model model) throws Exception {
		log.info("desarProducte - Inici");
		
		Long codiop = operacioForm.getOperacio().getCodiop();
		Long codiprod = operacioForm.getProducteOp().getProducte().getCodi();
		Operacio operacio = operacioService.cercaPerId(codiop);
		Producte producte = producteService.cercaPerId(codiprod);
		ProducteOp producteOp = operacioForm.getProducteOp();
		producteOp.setOperacio(operacio);
		producteOp.setProducte(producte);
		Double mida= 1.0;
		try {
			mida= Double.parseDouble(producte.getMida());
		} catch (NumberFormatException e) {}
//		log.info("Op Dia:" + prodOp.getOperacio().getDia()  + " Preu: " + prodOp.getPreu() + " Mida: " + mida + " Quant: " + prodOp.getProducte().getQuant() + " Preu/unitat: " + preuUnitat);

		producteOp.setPreuunitat(producteOp.getPreu() / (mida * producte.getQuant()));

		log.info("desarProducte - operacio: " + codiop + " producte: " + codiprod);
		
		producteOpService.desar(producteOp);

		operacio = operacioService.cercaPerId(codiop);

		producteOp = new ProducteOp();
		List<ProducteOp> lstProductesOp = producteOpService.cercaPerOperacio(codiop);
		Double totalProducteOp = 0.0;
		for (ProducteOp prodOp : lstProductesOp) {
			totalProducteOp += (prodOp.getQuant() * prodOp.getPreu());
		}
		
		List<Producte> lstProductes = new ArrayList<Producte>();
		List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
		TipusProd tipusProdSel = new TipusProd();
		SubTipusProd subTipusProdSel = new SubTipusProd();
		FamiliaProd familiaProdSel = new FamiliaProd();
		VarietatProd varietatProdSel = new VarietatProd();
		if (lstTipusProd.size() > 0) {
			tipusProdSel = lstTipusProd.get(0);
			List<SubTipusProd> lstSubTipusProd = new ArrayList<>(tipusProdSel.getSubTipusProd());
			if (lstSubTipusProd.size() > 0) {
				subTipusProdSel = lstSubTipusProd.get(0);
				List<FamiliaProd> lstFamiliesProd = new ArrayList<>(subTipusProdSel.getFamiliesProd());
				if (lstFamiliesProd.size() > 0) {
					familiaProdSel = lstFamiliesProd.get(0);
					List<VarietatProd> lstVarietatsProd = new ArrayList<>(familiaProdSel.getVarietatsProd());
					if (lstVarietatsProd.size() > 0) {
						varietatProdSel = lstVarietatsProd.get(0);
						lstProductes = new ArrayList<>(varietatProdSel.getProductes());
					}
				}
			}
		}
		log.info("desarProducte (codiop: " + operacio.getCodiop() +") - " + lstProductesOp.size() + " ProductesOp");
		Integer i = 0;
		for (ProducteOp oProdOp : lstProductesOp) {
			i++;
			Producte oProd = oProdOp.getProducte();
			log.info("desarProducte - ProducteOp(CodiProd: " + oProdOp.getProducte().getCodi() + ") " + i + " VarietatProd: " + oProd.getVarietatProd().getCodivarietat() + "/FamiliaProd: " + oProd.getVarietatProd().getFamiliaProd().getCodifamilia()
													   + "/SubtipusProd: " + oProd.getVarietatProd().getFamiliaProd().getSubTipusProd().getCodisubtipus() + "/TipusProd: " + oProd.getVarietatProd().getFamiliaProd().getSubTipusProd().getTipusProd().getCoditipus());
		}

		operacioForm.setOperacio(operacio);
		operacioForm.setProducteOp(producteOp);
		operacioForm.setLstProductesOp(lstProductesOp);
		operacioForm.setTotalProducteOp(totalProducteOp);
		operacioForm.setLstProductes(lstProductes);
		operacioForm.setLstTipusProd(lstTipusProd);
		operacioForm.setTipusProdSel(tipusProdSel);
		operacioForm.setSubTipusProdSel(subTipusProdSel);
		operacioForm.setFamiliaProdSel(familiaProdSel);
		operacioForm.setVarietatProdSel(varietatProdSel);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_PRODUCTESOP_VIEW);
	}
	
	@RequestMapping(value = "cancelEditarProducte", method = RequestMethod.GET) 
	public final ModelAndView cancelEditarProducte(OperacioForm operacioForm, Model model) throws Exception {
		log.info("cancelEditarProducte - Inici");

		Long codiop = operacioForm.getOperacio().getCodiop();
		Operacio operacio = operacioService.cercaPerId(codiop);
		ProducteOp producteOp = new ProducteOp();
		List<ProducteOp> lstProductesOp = producteOpService.cercaPerOperacio(codiop);
		if (lstProductesOp.size() > 0) {
			producteOp = lstProductesOp.get(0);
		}
		
		List<Producte> lstProductes = new ArrayList<Producte>();

		operacioForm.setLstProductes(lstProductes);
		operacioForm.setOperacio(operacio);
		operacioForm.setProducteOp(producteOp);
		operacioForm.setLstProductesOp(lstProductesOp);
		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(DETALL_PRODUCTESOP_VIEW);
	}	

	@RequestMapping(value = "desarNOU", method = RequestMethod.GET) 
	public final ModelAndView desarNOU(OperacioForm operacioForm, Model model) throws Exception {

		Operacio operacio = operacioForm.getOperacio();

		operacio = operacioService.desar(operacio);
		Long codiOp = operacio.getCodiop();
		
		List<DetallOp> lstDetallsOp = detallOpService.cercaPerOperacio(codiOp);		
		List<DetallOp> lstLabelsOp = detallOpService.cercaLabelsPerOperacio(codiOp);
		List<PersonaOp> lstPersonesOp = personaOpService.cercaPerOperacio(codiOp);
		List<ProducteOp> lstProductesOp = producteOpService.cercaPerOperacio(codiOp);
		
		operacioForm.setOperacio(operacio);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		operacioForm.setLstPersonesOp(lstPersonesOp);
		operacioForm.setLstProductesOp(lstProductesOp);

		model.addAttribute(OPERACIO_FORM, operacioForm);
		
		return new ModelAndView(FILA_EDITAR_DETALLS_VIEW);		
	}

	@RequestMapping(value = "desar", method = RequestMethod.GET) 
	public final ModelAndView desar(OperacioForm operacioForm, Model model) throws Exception {
		Operacio operacio = operacioForm.getOperacio();
		Long codiOp = operacio.getCodiop();
		log.info("desar - codiOp: " + codiOp);
		
		List<DetallOp> lstDetallsOp = detallOpService.cercaPerOperacio(codiOp);		
		List<PersonaOp> lstPersonesOp = personaOpService.cercaPerOperacio(codiOp);
		List<ProducteOp> lstProductesOp = producteOpService.cercaPerOperacio(codiOp);	
		
		operacio.setDetallsOp(lstDetallsOp);
		operacio.setPersonesOp(lstPersonesOp);
		operacio.setProductesOp(lstProductesOp);
		
		operacioService.desar(operacio);

		return new ModelAndView(RETURN_OK_VIEW);
	}
	
	@RequestMapping(value = "desarEliminar", method = RequestMethod.GET) 
	public final ModelAndView desarEliminar(OperacioForm operacioForm, Model model) throws Exception {
		
		Operacio operacio = operacioForm.getOperacio();

		operacioService.eliminar(operacio.getCodiop());

		return new ModelAndView(RETURN_OK_VIEW);
	}
	
	@RequestMapping(value = "/{idCompte}", method = RequestMethod.GET)
	public final ModelAndView inici(@PathVariable("idCompte") Long idCompte, Model model) {
		log.info("inici - Inici amb idCompte: " + idCompte);
		
		OperacionsForm operacionsForm = new OperacionsForm();
		
		model.addAttribute(OPERACIONS_FORM, operacionsForm);
		
		return new ModelAndView(MAIN_VIEW);

	}
	
	private OperacioForm ompleDadesOperacio(Long codiOp, Boolean copyDetall) {
		log.info("ompleDadesOperacio - Inici");
		log.info("ompleDadesOperacio - codiOp: " + codiOp);
		OperacioForm operacioForm = new OperacioForm();
		
		List<Esdeveniment> lstEvents = esdevenimentService.cercaTots();
		Operacio operacio = null;
		String tipusLlocSel = null;
		Long ciutatLlocSel = null;
		TipusOp tipusDestiSel = null;
		List<String> lstTipusLloc = new ArrayList<>();
		List<Ciutat> lstCiutatsLloc = new ArrayList<>();
		List<Lloc> lstLlocs = new ArrayList<>();
		List<SubTipusOp> lstDestins = new ArrayList<>();
		String preuTxt = "";
		
		if (codiOp != null) {
			operacio = operacioService.cercaPerId(codiOp);

			tipusLlocSel = operacio.getLloc().getTipuslloc();
			ciutatLlocSel = operacio.getLloc().getCiutat().getCodiciutat();
			lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(ciutatLlocSel);
			lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc("0");
			lstLlocs = llocService.cercaPerTipusCiutatLloc(tipusLlocSel, ciutatLlocSel);
			if (operacio.getDesti() != null) {
				tipusDestiSel = operacio.getDesti().getTipusop();
				lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());
			}
			preuTxt = String.format("%10.2f", operacio.getPreu()).trim();
		}
		List<Tipus> lstTipus = tipusService.cercaTots();
		List<TipusOp> lstTipusOrigens = tipusOpService.cercaTipusOrigens();
		List<SubTipusOp> lstOrigens = subTipusOpService.cercaComptesOrigen();
		List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
		
		DetallOp detallOp = new DetallOp();
		Long codiPrestec = null;
		List<TipusDetallEnum> lstTipusDetall = detallOpService.cercaTotsTipusDetall();
		List<DetallOp> lstLabelsOp = new ArrayList<>();
		List<DetallOp> lstDetallsOp = new ArrayList<>();
		List<PrestecOp> lstPrestecsOp = new ArrayList<PrestecOp>();
		List<Operacio> lstOperacionsPrestec = new ArrayList<>();
		Double totalPrestecOp = 0.0;
		
		List<Persona> lstPersones = personaService.cercaTotesActives();
		List<PersonaOp> lstPersonesOp = new ArrayList<>();
		
		ProducteOp producteOp = new ProducteOp();
		List<ProducteOp> lstProductesOp = new ArrayList<>();
		List<Producte> lstProductes = new ArrayList<Producte>();
		Double totalProducteOp = 0.0;
		
		List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
		List<SubTipusProd> lstSubTipusProd = new ArrayList<>();
		TipusProd tipusProdSel = new TipusProd();
		SubTipusProd subTipusProdSel = new SubTipusProd();
		FamiliaProd familiaProdSel = new FamiliaProd();
		VarietatProd varietatProdSel = new VarietatProd();
		if (lstTipusProd.size() > 0) {
			tipusProdSel = lstTipusProd.get(0);
			List<SubTipusProd> lstSubTipusProd2 = new ArrayList<>(tipusProdSel.getSubTipusProd());
			if (lstSubTipusProd2.size() > 0) {
				subTipusProdSel = lstSubTipusProd2.get(0);
				List<FamiliaProd> lstFamiliesProd = new ArrayList<>(subTipusProdSel.getFamiliesProd());
				if (lstFamiliesProd.size() > 0) {
					familiaProdSel = lstFamiliesProd.get(0);
					List<VarietatProd> lstVarietatsProd = new ArrayList<>(familiaProdSel.getVarietatsProd());
					if (lstVarietatsProd.size() > 0) {
						varietatProdSel = lstVarietatsProd.get(0);
						lstProductes = new ArrayList<>(varietatProdSel.getProductes());
					}
				}
			}
		}

		if (copyDetall) {
			lstTipusDetall = detallOpService.cercaTipusDetallPendentsPerOperacio(codiOp);
			lstLabelsOp = detallOpService.cercaLabelsPerOperacio(codiOp);
			lstDetallsOp = detallOpService.cercaPerOperacio(codiOp);
			for (DetallOp detOp : lstDetallsOp) {
				if (detOp.getTipusdetall().equals("Prestec")) {
					codiPrestec = detOp.getNumero().longValue();

					lstPrestecsOp = prestecOpService.cercaPerOperacio(codiOp);
					lstOperacionsPrestec = prestecService.cercaOperacionsPrestec(codiOp, detOp.getNumero().longValue());
					for (PrestecOp preOp : lstPrestecsOp) {
						totalPrestecOp += (preOp.getOperaciodetall().getPreu() / preOp.getOperaciodetall().getFactor());
					}					
				}				
			}
			lstPersonesOp = personaOpService.cercaPerOperacio(codiOp);
			lstProductesOp = producteOpService.cercaPerOperacio(codiOp);	
			for (ProducteOp prodOp : lstProductesOp) {
				totalProducteOp += (prodOp.getQuant() * prodOp.getPreu());
			}
		}
		
		operacioForm.setOperacio(operacio);
		operacioForm.setLstEvents(lstEvents);
		operacioForm.setTipusLlocSel(tipusLlocSel);
		operacioForm.setCiutatLlocSel(ciutatLlocSel);
		operacioForm.setLstTipusLloc(lstTipusLloc);
		operacioForm.setLstCiutatsLloc(lstCiutatsLloc);
		operacioForm.setLstLlocs(lstLlocs);
		operacioForm.setLstTipus(lstTipus);
		operacioForm.setLstTipusOrigens(lstTipusOrigens);
		operacioForm.setLstOrigens(lstOrigens);
		operacioForm.setTipusDestiSel(tipusDestiSel);
		operacioForm.setLstTipusDestins(lstTipusDestins);
		operacioForm.setLstDestins(lstDestins);
		operacioForm.setPreuTxt(preuTxt);
		operacioForm.setDetallOp(detallOp);
		operacioForm.setCodiPrestec(codiPrestec);
		operacioForm.setLstTipusDetall(lstTipusDetall);
		operacioForm.setLstLabelsOp(lstLabelsOp);
		operacioForm.setLstDetallsOp(lstDetallsOp);
		operacioForm.setLstPrestecsOp(lstPrestecsOp);
		operacioForm.setLstOperacionsPrestec(lstOperacionsPrestec);
		operacioForm.setTotalPrestecOp(totalPrestecOp);
		operacioForm.setLstPersonesOp(lstPersonesOp);
		operacioForm.setLstPersones(lstPersones);
		operacioForm.setProducteOp(producteOp);
		operacioForm.setLstProductesOp(lstProductesOp);
		operacioForm.setTotalProducteOp(totalProducteOp);
		operacioForm.setLstProductes(lstProductes);
		operacioForm.setTipusProdSel(tipusProdSel);
		operacioForm.setSubTipusProdSel(subTipusProdSel);
		operacioForm.setFamiliaProdSel(familiaProdSel);
		operacioForm.setVarietatProdSel(varietatProdSel);
		operacioForm.setLstTipusProd(lstTipusProd);
		operacioForm.setLstSubTipusProd(lstSubTipusProd);
		
		return operacioForm;
	}
	
	private List<Operacio> ompleSaldoCompte(Long idCompteActual, List<Operacio> operacions, Double saldoInicial) {
		Double saldoEuros = saldoInicial;
		Double preuMostrar = 0.0;
		Double preuEuros = 0.0;
		for (Operacio operacio : operacions) {
			if (idCompteActual == 0 || operacio.getOrigen().getSubtipusop().equals(idCompteActual) || (operacio.getOrigen().getLligat() != null && operacio.getOrigen().getLligat().equals(idCompteActual))) {
				preuEuros = (operacio.getPreu() / operacio.getFactor());
				if (operacio.getFactor() > 0.0) {
					preuMostrar = (operacio.getPreu());
				} else {
					preuMostrar = (operacio.getPreu() * (-1.0));				
				}
			} else {
				preuEuros = (operacio.getPreu() / operacio.getFactor() * (-1.0));
				if (operacio.getFactor() > 0.0) {
					preuMostrar = (operacio.getPreu() * (-1.0));				
				} else {
					preuMostrar = (operacio.getPreu());
				}
			}
			if (operacio.getCobrat().equals("S")) {
				saldoEuros = saldoEuros + preuEuros;
			}
			operacio.setPreuMostrar(preuMostrar);
			operacio.setSaldo(saldoEuros);		
		}
		
		return operacions;
	}

	private OperacionsForm ompleOperacionsFormPerFiltre(FiltreOperacions filtreOperacions) {
		Long idCompteActual = filtreOperacions.getIdCompte();
		
		log.info("cercaOperacions - compte: " + idCompteActual );
		log.info("cercaOperacions - dates:  des de " + filtreOperacions.getDataIni() + 
										  " fins " + filtreOperacions.getDataFi());
		log.info("cercaOperacions - macro : " + filtreOperacions.getLstMacrosEscollides() );
		log.info("cercaOperacions - cobrat: " + filtreOperacions.getCobrat() );
		log.info("cercaOperacions - vist:   " + filtreOperacions.getVist() );
		
		if (filtreOperacions.getLstMacrosEscollides().isEmpty()) {
			filtreOperacions.getLstMacrosEscollides().add(0L);
		}

		Double saldoInicial = subTipusOpService.cercaSaldoPerDia(filtreOperacions.getDataIni(), idCompteActual);
		List<Operacio> lstOperacions = operacioService.cerca(filtreOperacions);
		lstOperacions = ompleSaldoCompte(idCompteActual, lstOperacions, saldoInicial);
		log.info("cercaOperacions(idCompte: " + idCompteActual + " - Trobem " + lstOperacions.size() + " operacions");
		log.info("cercaOperacions(idCompte: " + idCompteActual + " - Trobem saldoInicial: " + saldoInicial);
		
	  	OperacionsForm operacionsForm = new OperacionsForm();

	  	operacionsForm.setAccio("mostrar");
		operacionsForm.setSaldoInicial(saldoInicial);
		operacionsForm.setLstOperacions(lstOperacions);
		
		return operacionsForm;
	}
		
}
