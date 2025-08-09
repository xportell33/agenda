package cat.xavi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.ProductesForm;
import cat.xavi.form.pojo.FiltreProductes;
import cat.xavi.form.pojo.ItemEstadProd;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.FamiliaProd;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.SubTipusProd;
import cat.xavi.model.TipusProd;
import cat.xavi.model.VarietatProd;
import cat.xavi.service.FamiliaProdService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.ProducteService;
import cat.xavi.service.SubTipusProdService;
import cat.xavi.service.TipusProdService;
import cat.xavi.service.VarietatProdService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/productes")
@Slf4j
public class ProducteController {
	private static final String PRODUCTES_FORM = 	"productesForm";
	
	private static final String MAIN_VIEW = 		"productes/productesMain";
	private static final String TRIA_VIEW = 		"productes/productesTria";
	private static final String ESTAD_VIEW = 		"productes/productesEstad";
	private static final String FITXA_VIEW = 		"productes/fitxaProducte";
	private static final String DETALL_VIEW = 		"productes/detallProducte";
	private static final String OPERACIONSxLLOC_VIEW = 	"productes/operacionsProductePerLloc";
	
	@Autowired
	private ProducteService producteService;	

	@Autowired
	private TipusProdService tipusProdService;	

	@Autowired
	private SubTipusProdService subTipusProdService;	

	@Autowired
	private FamiliaProdService familiaProdService;	

	@Autowired
	private VarietatProdService varietatProdService;	

	@Autowired
	private OperacioService operacioService;	

	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) {
		log.info("inici - Productes");
		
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
		filtre.setDiesEstadistiques(60);
		
    	productesForm.setAccio("inici");
    	productesForm.setLstProductes(lstProductes);
    	productesForm.setMostrarBotoEditar(true);
    	productesForm.setMostrarBotoCopiar(true);
    	productesForm.setMostrarBotoCopiarTot(false);
    	productesForm.setMostrarBotoAfegir(false);
    	
    	productesForm.setFiltre(filtre);
    	productesForm.setProducte(new Producte());

    	productesForm = ompleDesplegablesFitxa(productesForm);
    	
    	model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(MAIN_VIEW);
	}

	@RequestMapping(value = "cercarSubTipusProd", method = RequestMethod.GET) 
	public final ModelAndView cercarSubTipusProd(ProductesForm productesForm, Model model) throws Exception {
		Long codiTipusProdSel = productesForm.getFiltre().getTipusProdSel().getCoditipus();
		log.info("cercarSubTipusProd - codiTipus: " + codiTipusProdSel);

		List<SubTipusProd> lstSubTipusProd = subTipusProdService.cercaPerTipusProd(codiTipusProdSel);
		List<FamiliaProd> lstFamiliesProd = new ArrayList<>();
		List<VarietatProd> lstVarietatsProd = new ArrayList<>();
		List<Producte> lstProductes = new ArrayList<Producte>();

		productesForm.setLstProductes(lstProductes);
		productesForm.getFiltre().setLstSubTipusProd(lstSubTipusProd);
		productesForm.getFiltre().setLstFamiliesProd(lstFamiliesProd);
		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);		
	}
	
	@RequestMapping(value = "cercarFamiliesProd", method = RequestMethod.GET) 
	public final ModelAndView cercarFamiliesProd(ProductesForm productesForm, Model model) throws Exception {
		Long codiSubTipusProdAct = productesForm.getFiltre().getSubTipusProdSel().getCodisubtipus();
		log.info("cercarFamiliesProd - codiSubTipus: " + codiSubTipusProdAct);

		SubTipusProd subTipusProdAct = subTipusProdService.cercaPerId(codiSubTipusProdAct);
		List<FamiliaProd> lstFamiliesProd = new ArrayList<FamiliaProd>();
		if (subTipusProdAct != null) {
			lstFamiliesProd = new ArrayList<>(subTipusProdAct.getFamiliesProd());
		}
		List<VarietatProd> lstVarietatsProd = new ArrayList<VarietatProd>();
		List<Producte> lstProductes = new ArrayList<Producte>();

		productesForm.setLstProductes(lstProductes);		
		productesForm.getFiltre().setLstFamiliesProd(lstFamiliesProd);
		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);		
	}
	
	@RequestMapping(value = "cercarVarietatsProd", method = RequestMethod.GET) 
	public final ModelAndView cercarVarietatsProd(ProductesForm productesForm, Model model) throws Exception {
		Long codiFamiliaProdAct = productesForm.getFiltre().getFamiliaProdSel().getCodifamilia();
		log.info("cercarFamiliaProd - codiFamilia: " + codiFamiliaProdAct);

		FamiliaProd familiaProdAct = familiaProdService.cercaPerId(codiFamiliaProdAct);
		List<VarietatProd> lstVarietatsProd = new ArrayList<VarietatProd>();		
		if (familiaProdAct != null) {
			lstVarietatsProd = new ArrayList<>(familiaProdAct.getVarietatsProd());
		}
		List<Producte> lstProductes = new ArrayList<Producte>();
		
		productesForm.setLstProductes(lstProductes);
		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);
	}

	@RequestMapping(value = "cercarTriaTipusProd", method = RequestMethod.GET) 
	public final ModelAndView cercarTriaTipusProd(ProductesForm productesForm, Model model) throws Exception {
		Long codiTipusProdAct = productesForm.getFiltre().getTipusProdSel().getCoditipus();
		Long codiSubTipusProdAct = productesForm.getFiltre().getSubTipusProdSel().getCodisubtipus();
		Long codiFamiliaProdAct = productesForm.getFiltre().getFamiliaProdSel().getCodifamilia();
		
		List<TipusProd> lstTipusProd = tipusProdService.cercaTots();
		List<SubTipusProd> lstSubTipusProd = new ArrayList<>();
		List<FamiliaProd> lstFamiliesProd = new ArrayList<>();
		List<VarietatProd> lstVarietatsProd = new ArrayList<>();
		
		if (codiTipusProdAct > 0) {
			TipusProd tipusProdSel = tipusProdService.cercaPerId(codiTipusProdAct);
			lstSubTipusProd = new ArrayList<>(tipusProdSel.getSubTipusProd());
		}
		if (codiSubTipusProdAct > 0) {
			SubTipusProd subTipusProdSel = subTipusProdService.cercaPerId(codiSubTipusProdAct);
			lstFamiliesProd = new ArrayList<>(subTipusProdSel.getFamiliesProd());
		}
		if (codiFamiliaProdAct > 0) {
			FamiliaProd familiaProdSel = familiaProdService.cercaPerId(codiFamiliaProdAct);
			lstVarietatsProd = new ArrayList<>(familiaProdSel.getVarietatsProd());
		}
	
		List<Producte> lstProductes = new ArrayList<Producte>();
		productesForm.setLstProductes(lstProductes);
		productesForm.getFiltre().setLstTipusProd(lstTipusProd);
		productesForm.getFiltre().setLstSubTipusProd(lstSubTipusProd);
		productesForm.getFiltre().setLstFamiliesProd(lstFamiliesProd);
		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);		
	}

	@RequestMapping(value = "cercarEstadProductes", method = RequestMethod.GET) 
	public final ModelAndView cercarEstadProductes(ProductesForm productesForm, Model model) throws Exception {
		FiltreProductes filtre = productesForm.getFiltre();
		Long codiVarietatProdAct = filtre.getVarietatProdSel().getCodivarietat();
		log.info("cercarEstadProductes - codiVarietat: " + codiVarietatProdAct + " - diesEstadistiques: " + filtre.getDiesEstadistiques());

		List<Producte> lstProductes= new ArrayList<>();
		Long codiTipusProdAct = filtre.getTipusProdSel().getCoditipus();
		Long codiSubTipusProdAct = filtre.getSubTipusProdSel().getCodisubtipus();
		Long codiFamiliaProdAct = filtre.getFamiliaProdSel().getCodifamilia();
		
		lstProductes = producteService.cercaPerTotsTipus(codiTipusProdAct, codiSubTipusProdAct, codiFamiliaProdAct, codiVarietatProdAct);
		filtre = producteService.ompleFiltreEnvasMidaMarca(filtre, lstProductes);
		
		productesForm.setFiltre(filtre);
		
		List<ItemEstadProd> lstEstadMarca = producteService.cercaEstadPerVarietat(codiVarietatProdAct, filtre.getDiesEstadistiques() );
		productesForm.setLstEstadMarca(lstEstadMarca);
		
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(ESTAD_VIEW);
	}

	@RequestMapping(value = "cercarProductes", method = RequestMethod.GET) 
	public final ModelAndView cercarProductes(ProductesForm productesForm, Model model) throws Exception {
		FiltreProductes filtre = productesForm.getFiltre();
		Long codiVarietatProdAct = filtre.getVarietatProdSel().getCodivarietat();
		log.info("cercarProductes - codiVarietat: " + codiVarietatProdAct);

		List<Producte> lstProductes= new ArrayList<>();
		Long codiTipusProdAct = filtre.getTipusProdSel().getCoditipus();
		Long codiSubTipusProdAct = filtre.getSubTipusProdSel().getCodisubtipus();
		Long codiFamiliaProdAct = filtre.getFamiliaProdSel().getCodifamilia();
		
		if (codiTipusProdAct == 0) {
			filtre.getTipusProdSel().setDescrip("<Tots>");
			filtre.getSubTipusProdSel().setDescrip("<Tots>");
			filtre.getFamiliaProdSel().setDescrip("<Tots>");
			filtre.getVarietatProdSel().setDescrip("<Tots>");
		} else {
			TipusProd tipusProdSel = tipusProdService.cercaPerId(codiTipusProdAct);
			productesForm.getFiltre().setTipusProdSel(tipusProdSel);
			if (codiSubTipusProdAct == 0) {
				filtre.getSubTipusProdSel().setDescrip("<Tots>");
				filtre.getFamiliaProdSel().setDescrip("<Tots>");
				filtre.getVarietatProdSel().setDescrip("<Tots>");
			} else {
				SubTipusProd subTipusProdSel = subTipusProdService.cercaPerId(codiSubTipusProdAct);
				filtre.setSubTipusProdSel(subTipusProdSel);
				if (codiFamiliaProdAct == 0) {
					filtre.getFamiliaProdSel().setDescrip("<Tots>");
					filtre.getVarietatProdSel().setDescrip("<Tots>");
				} else {
					FamiliaProd familiaProdSel = familiaProdService.cercaPerId(codiFamiliaProdAct);		
					filtre.setFamiliaProdSel(familiaProdSel);					
					if (codiVarietatProdAct == 0) {
						filtre.getVarietatProdSel().setDescrip("<Tots>");
						lstProductes = producteService.cercaPerTotsTipus(codiTipusProdAct, codiSubTipusProdAct, codiFamiliaProdAct, codiVarietatProdAct);
					} else {
						VarietatProd varietatProdSel = varietatProdService.cercaPerId(codiVarietatProdAct);
						filtre.setVarietatProdSel(varietatProdSel);
						lstProductes= new ArrayList<>(varietatProdSel.getProductes());
					}
				}
			}
		}

		lstProductes = producteService.cercaPerTotsTipus(codiTipusProdAct, codiSubTipusProdAct, codiFamiliaProdAct, codiVarietatProdAct);
		if (lstProductes.size() > 0) {
			productesForm.setCodiSelected(lstProductes.get(0).getCodi());
		}
		
		filtre = producteService.ompleFiltreEnvasMidaMarca(filtre, lstProductes);
				
		productesForm.setFiltre(filtre);
		productesForm.setLstProductes(lstProductes);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);
	}

	@RequestMapping(value = "cercarProductesTot", method = RequestMethod.GET) 
	public final ModelAndView cercarProductesTot(ProductesForm productesForm, Model model) throws Exception {
		FiltreProductes filtre = productesForm.getFiltre();
		Long codiVarietatProdAct = filtre.getVarietatProdSel().getCodivarietat();
		log.info("cercarProductes - codiVarietat: " + codiVarietatProdAct);

		List<Producte> lstProductes= new ArrayList<>();
		Long codiTipusProdAct = filtre.getTipusProdSel().getCoditipus();
		Long codiSubTipusProdAct = filtre.getSubTipusProdSel().getCodisubtipus();
		Long codiFamiliaProdAct = filtre.getFamiliaProdSel().getCodifamilia();
		String envasAct = filtre.getEnvasSel();
		String midaAct = filtre.getMidaSel();
		String marcaAct = filtre.getMarcaSel();
		String modelAct = filtre.getModelSel();
		
		lstProductes = producteService.cercaPerTot(codiTipusProdAct, codiSubTipusProdAct, codiFamiliaProdAct, codiVarietatProdAct,
												   envasAct, midaAct, marcaAct, modelAct);
		
		filtre = producteService.ompleFiltreEnvasMidaMarca(filtre);

		productesForm.setFiltre(filtre);
		productesForm.setLstProductes(lstProductes);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);
	}

	@RequestMapping(value = "afegir", method = RequestMethod.GET) 
	public final ModelAndView afegir(ProductesForm productesForm, Model model) throws Exception {
		log.info("afegir - Inici");
		
		productesForm.setCodiSelected(0L);
		productesForm = ompleDadesFitxa(productesForm);

		productesForm.setAccio("afegir");
		productesForm.getProducte().setCodi(null);;
    	model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "editar", method = RequestMethod.GET) 
	public final ModelAndView editar(ProductesForm productesForm, Model model) throws Exception {
		log.info("editar - Inici");
		
		productesForm = ompleDadesFitxa(productesForm);

		productesForm.setAccio("editar");
    	model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(DETALL_VIEW);
	}

	@RequestMapping(value = "refrescarOperacions", method = RequestMethod.GET) 
	public final ModelAndView refrescarOperacions(ProductesForm productesForm, Model model) throws Exception {
		log.info("refrescarOperacions - Inici");
		
		productesForm = ompleDadesOperacionsPerProducte(productesForm);

		productesForm.setAccio("editar");
    	model.addAttribute(PRODUCTES_FORM, productesForm);
    	
//		return new ModelAndView(DETALL_VIEW);
		return new ModelAndView(OPERACIONSxLLOC_VIEW);
	}

	@RequestMapping(value = "desar", method = RequestMethod.GET) 
	public final ModelAndView desar(ProductesForm productesForm, Model model) throws Exception {
		log.info("desar - Inici");
		
		Producte producte = productesForm.getProducte();
		
		producteService.desar(producte);
		
		productesForm.setCodiSelected(producte.getCodi());

    	model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "eliminar", method = RequestMethod.GET) 
	public final ModelAndView eliminar(ProductesForm productesForm, Model model) throws Exception {
		log.info("eliminar - Inici");
		
		Producte producte = productesForm.getProducte();
		
		producteService.eliminar(producte.getCodi());

		productesForm.setAccio("inici");
		productesForm.setLloc(null);
		productesForm.setCodiSelected(0L);
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "afegirFamilia", method = RequestMethod.GET) 
	public final ModelAndView afegirFamilia(ProductesForm productesForm, Model model) throws Exception {
		log.info("afegirFamilia - Inici");
		
		FamiliaProd familia = new FamiliaProd();
		SubTipusProd subTipus = subTipusProdService.cercaPerId(productesForm.getFiltre().getSubTipusProdSel().getCodisubtipus());
		familia.setSubTipusProd(subTipus);
		familia.setDescrip(productesForm.getFiltre().getFamiliaProdSel().getDescrip());
		
		familiaProdService.desar(familia);
		
		List<FamiliaProd> lstFamiliesProd = new ArrayList<FamiliaProd>();
		if (subTipus != null) {
			lstFamiliesProd = new ArrayList<>(subTipus.getFamiliesProd());
		}
		List<VarietatProd> lstVarietatsProd = new ArrayList<VarietatProd>();
		List<Producte> lstProductes = new ArrayList<Producte>();

		productesForm.setLstProductes(lstProductes);		
		productesForm.getFiltre().setLstFamiliesProd(lstFamiliesProd);
		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);	
	}
	
	@RequestMapping(value = "afegirVarietat", method = RequestMethod.GET) 
	public final ModelAndView afegirVarietat(ProductesForm productesForm, Model model) throws Exception {
		log.info("afegirVarietat - Inici");
		
		VarietatProd varietat = new VarietatProd();
		FamiliaProd familia = familiaProdService.cercaPerId(productesForm.getFiltre().getFamiliaProdSel().getCodifamilia());
		varietat.setFamiliaProd(familia);
		varietat.setDescrip(productesForm.getFiltre().getVarietatProdSel().getDescrip());
		
		varietatProdService.desar(varietat);
		
		List<VarietatProd> lstVarietatsProd = new ArrayList<VarietatProd>();		
		if (familia != null) {
			lstVarietatsProd = new ArrayList<>(familia.getVarietatsProd());
			lstVarietatsProd.add(varietat);
		}
		List<Producte> lstProductes = new ArrayList<Producte>();
		
		productesForm.setLstProductes(lstProductes);
		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
		model.addAttribute(PRODUCTES_FORM, productesForm);
		
		return new ModelAndView(TRIA_VIEW);
	}

	@RequestMapping(value = "desarVarietat", method = RequestMethod.GET) 
	public final ModelAndView desarVarietat(ProductesForm productesForm, Model model) throws Exception {
		log.info("desarVarietat - Inici");
		
		VarietatProd varietat = varietatProdService.cercaPerId(productesForm.getFiltre().getVarietatProdSel().getCodivarietat());
		varietat.setDescrip(productesForm.getFiltre().getVarietatProdSel().getDescrip());
		varietat.setUnitat(productesForm.getFiltre().getVarietatProdSel().getUnitat());
		
		varietatProdService.desar(varietat);
		
		return(cercarProductes(productesForm, model));
//		List<VarietatProd> lstVarietatsProd = new ArrayList<VarietatProd>();		
//		if (familia != null) {
//			lstVarietatsProd = new ArrayList<>(familia.getVarietatsProd());
//			lstVarietatsProd.add(varietat);
//		}
//		List<Producte> lstProductes = new ArrayList<Producte>();
//		
//		productesForm.setLstProductes(lstProductes);
//		productesForm.getFiltre().setLstVarietatsProd(lstVarietatsProd);
//		model.addAttribute(PRODUCTES_FORM, productesForm);
//		
//		return new ModelAndView(TRIA_VIEW);
	}

	private ProductesForm ompleDesplegablesFitxa(ProductesForm productesForm) {
//		List<VarietatProd> 	lstVarietatsProd = varietatProdService.cercaTots();
		List<ItemList> 		lstVarietats = varietatProdService.cercaTotsItems();
    	List<String> 		lstMarques = producteService.cercaTotesMarques();
    	List<String> 		lstModels = producteService.cercaTotsModels();
    	List<String> 		lstEnvasos = producteService.cercaTotsEnvasos();
    	List<String> 		lstMides = producteService.cercaTotesMides();
    	
//		productesForm.setLstVarietatsProd(lstVarietatsProd);
		productesForm.setLstMarques(lstMarques);
		productesForm.setLstModels(lstModels);
		productesForm.setLstEnvasos(lstEnvasos);
		productesForm.setLstMides(lstMides);
		productesForm.setLstVarietats(lstVarietats);
		
		return productesForm;
	}

	private ProductesForm ompleDadesFitxa(ProductesForm productesForm) {
		Long codi = productesForm.getCodiSelected();
		log.info("ompleDadesFitxa - codi: " + codi);
		Producte producte = null;
		Boolean  teOperacions = true;
		
		ompleDesplegablesFitxa(productesForm);
		
		if (codi > 0) {
			producte = producteService.cercaPerId(codi);
		} else {
			producte = new Producte();
			if (productesForm.getFiltre().getVarietatProdSel() != null) {
				producte.setVarietatProd(productesForm.getFiltre().getVarietatProdSel());
			}
		}

    	List<String> lstMarques = producteService.cercaTotesMarques();
    	List<String> lstModels = producteService.cercaTotsModels();
    	List<String> lstEnvasos = producteService.cercaTotsEnvasos();
    	List<String> lstMides = producteService.cercaTotesMides();
    	
    	productesForm.setTeOperacions(teOperacions);

    	productesForm.setProducte(producte);
		productesForm.setLstMarques(lstMarques);
		productesForm.setLstModels(lstModels);
		productesForm.setLstEnvasos(lstEnvasos);
		productesForm.setLstMides(lstMides);

//		List<VarietatProd> 	lstVarietatsProd = varietatProdService.cercaTots();
		List<ItemList> 		lstVarietats = varietatProdService.cercaTotsItems();
		
//		productesForm.setLstVarietatsProd(lstVarietatsProd);
		productesForm.setLstVarietats(lstVarietats);
		
		return productesForm;
	}

	private ProductesForm ompleDadesOperacionsPerProducte(ProductesForm productesForm) {
		Long codi = productesForm.getCodiSelected();
		log.info("ompleDadesFitxa - codi: " + codi);
		Producte producte = null;
		Boolean  teOperacions = false;
		
		if (codi > 0) {
			producte = producteService.cercaPerId(codi);
			List<ProducteOp> 	lstOperacionsProd = operacioService.cercaPerProducte(codi);
			List<ItemList> 		lstItemsLlocs = operacioService.cercaItemsLlocsPerProducte(codi);
			log.info("ompleDadesFitxa - Trobem " + lstOperacionsProd.size() + " operacions per producte: " + producte.getNomComplet());
			if (lstOperacionsProd.size() > 0) {
				teOperacions = true;
			}
			productesForm.setLstOperacionsProd(lstOperacionsProd);
			productesForm.setLstItemsLlocs(lstItemsLlocs);
		} else {
			producte = new Producte();
			if (productesForm.getFiltre().getVarietatProdSel() != null) {
				producte.setVarietatProd(productesForm.getFiltre().getVarietatProdSel());
			}
		}

    	List<String> lstMarques = producteService.cercaTotesMarques();
    	List<String> lstModels = producteService.cercaTotsModels();
    	List<String> lstEnvasos = producteService.cercaTotsEnvasos();
    	List<String> lstMides = producteService.cercaTotesMides();
		List<VarietatProd> 	lstVarietatsProd = varietatProdService.cercaTots();
    	
    	productesForm.setTeOperacions(teOperacions);

    	productesForm.setProducte(producte);
		productesForm.setLstMarques(lstMarques);
		productesForm.setLstModels(lstModels);
		productesForm.setLstEnvasos(lstEnvasos);
		productesForm.setLstMides(lstMides);
		productesForm.setLstVarietatsProd(lstVarietatsProd);

//		List<TipusProd> 	lstTipusProd = tipusProdService.cercaTots();		
//		List<SubTipusProd> 	lstSubTipusProd = subTipusProdService.cercaPerTipusProd(producte.getTipusProd().getCoditipus());
//		List<FamiliaProd> 	lstFamiliesProd = familiaProdService.cercaPerSubTipusProd(producte.getSubTipusProd().getCodisubtipus());
//		List<VarietatProd> 	lstVarietatsProd = varietatProdService.cercaPerFamiliaProd(producte.getFamiliaProd().getCodifamilia());
		
//		productesForm.setLstTipusProd(lstTipusProd);
//		productesForm.setLstSubTipusProd(lstSubTipusProd);
//		productesForm.setLstFamiliesProd(lstFamiliesProd);
		
		return productesForm;
	}
}
