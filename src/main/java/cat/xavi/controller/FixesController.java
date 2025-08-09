package cat.xavi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.FixesForm;
import cat.xavi.model.Ciutat;
import cat.xavi.model.Fixes;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.Tipus;
import cat.xavi.model.TipusOp;
import cat.xavi.service.FixesService;
import cat.xavi.service.LlocService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.SubTipusOpService;
import cat.xavi.service.TipusOpService;
import cat.xavi.service.TipusService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/fixes")
@Slf4j
public class FixesController {
	private static final String FIXES_FORM = "fixesForm";
	private static final String MAIN_VIEW = "fixes/fixesMain";
	private static final String FITXA_VIEW = "fixes/fitxaFix";
	private static final String OPERACIONS_VIEW = "fixes/operacionsFix";
	
	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private FixesService fixesService;	

	@Autowired
	private LlocService llocService;	
	@Autowired
	private SubTipusOpService subTipusOpService;	
	@Autowired
	private TipusOpService tipusOpService;	
	@Autowired
	private TipusService tipusService;	

	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) {
		log.info("inici - Inici");
		
		FixesForm fixesForm = new FixesForm();

    	List<TipusOp> lstTipusOp = tipusOpService.cercaTipusFixes();
    	List<Fixes> lstFixes = fixesService.cercaTotsActius();
    	List<Fixes> lstFixesOld = fixesService.cercaTotsInactius();
    	
    	fixesForm.setLstTipusOp(lstTipusOp);
    	fixesForm.setLstFixes(lstFixes);
    	fixesForm.setLstFixesInactius(lstFixesOld);
    	    	
    	fixesForm = ompleDadesFitxa(fixesForm);
		
    	model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(MAIN_VIEW);
	}

	@RequestMapping(value = "generarFix", method = RequestMethod.GET) 
	public final ModelAndView generarFix(FixesForm fixesForm, Model model) throws Exception {
		Long codi = fixesForm.getFix().getCodifix();

		fixesService.generarFix(codi);
		
    	fixesForm = ompleDadesFitxa(fixesForm);
		
    	model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(MAIN_VIEW);
	}

	@RequestMapping(value = "editar", method = RequestMethod.GET) 
	public final ModelAndView editar(FixesForm fixesForm, Model model) throws Exception {
		log.info("editar - Inici");
		
		fixesForm = ompleDadesFitxa(fixesForm);

		fixesForm.setAccio("editar");
    	model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "afegir", method = RequestMethod.GET) 
	public final ModelAndView afegir(FixesForm fixesForm, Model model) throws Exception {
		log.info("afegir - Inici");
		
		fixesForm = ompleDadesFitxa(fixesForm);

		fixesForm.setAccio("afegir");
    	model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "refrescarOperacions", method = RequestMethod.GET) 
	public final ModelAndView refrescarOperacions(FixesForm fixesForm, Model model) throws Exception {
		log.info("refrescarOperacions - Inici");
		
		fixesForm = ompleDadesOperacionsPerFix(fixesForm);

		fixesForm.setAccio("editar");
    	model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(OPERACIONS_VIEW);
	}
	
	@RequestMapping(value = "desar", method = RequestMethod.GET) 
	public final ModelAndView desar(FixesForm fixesForm, Model model) throws Exception {
		log.info("desar - Inici");
		
		Fixes fix = fixesForm.getFix();
		
		fixesService.desar(fix);
		fixesForm.setAccio("desar");

    	model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "cercarDestins", method = RequestMethod.GET) 
	public final ModelAndView cercarDestins(FixesForm fixesForm, Model model) throws Exception {
		log.info("cercarDestins - Inici");
		
		Long tipusDestiCodi = fixesForm.getTipusDestiSel().getTipusop();
		TipusOp tipusDestiSel = new TipusOp();
		if (tipusDestiCodi > 0) {
			tipusDestiSel = tipusOpService.cercaPerId(tipusDestiCodi);
		}
		List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
		List<SubTipusOp> lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());

		fixesForm.setTipusDestiSel(tipusDestiSel);
		fixesForm.setLstTipusDestins(lstTipusDestins);
		fixesForm.setLstDestins(lstDestins);
		model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "cercarLlocs", method = RequestMethod.GET) 
	public final ModelAndView cercarLlocs(FixesForm fixesForm, Model model) throws Exception {
		log.info("cercarDestins - Inici");

		String tipusLlocSel = fixesForm.getTipusLlocSel();
		Long ciutatLlocSel = fixesForm.getCiutatLlocSel();

		List<Ciutat> lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc("0");
		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(ciutatLlocSel);
		if (lstTipusLloc.size() == 1) {
			tipusLlocSel = lstTipusLloc.get(0);
			fixesForm.setTipusLlocSel(tipusLlocSel);
		}
		List<Lloc> lstLlocs = llocService.cercaPerTipusCiutatLloc(tipusLlocSel, ciutatLlocSel);
		if (lstLlocs.size() == 1) {
			fixesForm.getFix().getLloc().setCodilloc(lstLlocs.get(0).getCodilloc());
		} else {
			fixesForm.getFix().getLloc().setCodilloc(0L);
		}

		if (!tipusLlocSel.equals("0")) {
			Long tipusDestiCodi = llocService.cercarTipusOpPerTipusLloc(tipusLlocSel);
			TipusOp tipusDestiSel = new TipusOp();
			if (tipusDestiCodi > 0) {
				tipusDestiSel = tipusOpService.cercaPerId(tipusDestiCodi);
			}
			List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
			List<SubTipusOp> lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());

			fixesForm.setTipusDestiSel(tipusDestiSel);
			fixesForm.setLstTipusDestins(lstTipusDestins);
			fixesForm.setLstDestins(lstDestins);
		}
		fixesForm.setLstCiutatsLloc(lstCiutatsLloc);
		fixesForm.setLstTipusLloc(lstTipusLloc);
		fixesForm.setLstLlocs(lstLlocs);
		model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "canviLloc", method = RequestMethod.GET) 
	public final ModelAndView canviLloc(FixesForm fixesForm, Model model) throws Exception {
		log.info("canviLloc - Inici");

		Long codiLloc = fixesForm.getFix().getLloc().getCodilloc();		

		Lloc lloc = llocService.cercaPerId(codiLloc);
		Long ciutatLlocSel = lloc.getCiutat().getCodiciutat();
		String tipusLlocSel = lloc.getTipuslloc();
			
		fixesForm.setCiutatLlocSel(ciutatLlocSel);
		fixesForm.setTipusLlocSel(tipusLlocSel);
		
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

			fixesForm.setTipusDestiSel(tipusDestiSel);
			fixesForm.setLstTipusDestins(lstTipusDestins);
			fixesForm.setLstDestins(lstDestins);
		}
		fixesForm.setLstCiutatsLloc(lstCiutatsLloc);
		fixesForm.setLstTipusLloc(lstTipusLloc);
		fixesForm.setLstLlocs(lstLlocs);
		model.addAttribute(FIXES_FORM, fixesForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	private FixesForm ompleDadesFitxa(FixesForm fixesForm) {
		Long codi = fixesForm.getCodiSelected();
		
		Fixes fix = null;
		TipusOp tipusDestiSel = new TipusOp();
		List<SubTipusOp> lstDestins = new ArrayList<SubTipusOp>();
		Long ciutatLlocSel = null;
		String tipusLlocSel = null;
		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);
		List<Ciutat> lstCiutatsLloc = new ArrayList<Ciutat>();
		List<Lloc> lstLlocs = new ArrayList<Lloc>();

		if (codi != null) {
			fix = fixesService.cercaPerId(codi);
			fixesForm.setPreuTxt(String.format("%10.2f", Math.abs(fix.getPreu())).trim());
			tipusDestiSel = fix.getDesti().getTipusop();
			lstDestins = subTipusOpService.cercaDestinsPerTipusOp(tipusDestiSel.getTipusop());
			ciutatLlocSel = fix.getLloc().getCiutat().getCodiciutat();
			tipusLlocSel = fix.getLloc().getTipuslloc();
			lstCiutatsLloc = llocService.cercaCiutatsPerTipusLloc(tipusLlocSel);
			lstLlocs = llocService.cercaPerTipusCiutatLloc(tipusLlocSel, ciutatLlocSel);
		} else {
			fix = new Fixes();
			fix.setActiu("S");
		}
		
    	List<String> lstPeriodes = new ArrayList<String>();
    	lstPeriodes.add("Anual");
    	lstPeriodes.add("Trimestral");
    	lstPeriodes.add("Bi-mensual");
    	lstPeriodes.add("Mensual");
    	
		List<Tipus> lstTipus = tipusService.cercaTotsActius();
		List<TipusOp> lstTipusOrigens = tipusOpService.cercaTipusOrigens();
		List<SubTipusOp> lstOrigens = subTipusOpService.cercaComptesOrigen();
		List<TipusOp> lstTipusDestins = tipusOpService.cercaTipusDestins();
		
		fixesForm.setFix(fix);
    	fixesForm.setLstPeriodes(lstPeriodes);
    	fixesForm.setTipusLlocSel(tipusLlocSel);
    	fixesForm.setCiutatLlocSel(ciutatLlocSel);
    	fixesForm.setLstTipusLloc(lstTipusLloc);
    	fixesForm.setLstCiutatsLloc(lstCiutatsLloc);
    	fixesForm.setLstLlocs(lstLlocs);
    	fixesForm.setLstTipus(lstTipus);
    	fixesForm.setLstTipusOrigens(lstTipusOrigens);
		fixesForm.setLstOrigens(lstOrigens);
		fixesForm.setTipusDestiSel(tipusDestiSel);
		fixesForm.setLstTipusDestins(lstTipusDestins);
		fixesForm.setLstDestins(lstDestins);
		
		return fixesForm;
	}

	private FixesForm ompleDadesOperacionsPerFix(FixesForm fixesForm) {
		Long codi = fixesForm.getCodiSelected();
		
		if (codi != null) {
			List<Operacio> lstOperacionsFix = operacioService.cercaPerFix(codi);

			fixesForm.setLstOperacionsFix(lstOperacionsFix);			
		}		
		
		return fixesForm;
	}

}
