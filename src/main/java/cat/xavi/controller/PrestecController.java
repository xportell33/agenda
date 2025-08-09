package cat.xavi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.LlocsForm;
import cat.xavi.form.PrestecsForm;
import cat.xavi.model.Operacio;
import cat.xavi.model.Persona;
import cat.xavi.model.Prestec;
import cat.xavi.service.OperacioService;
import cat.xavi.service.PersonaService;
import cat.xavi.service.PrestecService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/prestecs")
@Slf4j
public class PrestecController {
	private static final String MAIN_FORM = "prestecsForm";
	private static final String MAIN_VIEW = "prestecs/prestecsMain";
	private static final String TRIA_VIEW = "prestecs/prestecsTria";
	private static final String FITXA_VIEW = "prestecs/fitxaPrestec";
	private static final String OPERACIONS_VIEW = "prestecs/operacionsPrestec";
	private static final String	TIPUS_PRESTEC = "P";
	
	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private PrestecService prestecService;	

	@Autowired
	private PersonaService personaService;	

	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) {
		log.info("inici - Inici");
		
		PrestecsForm mainForm = new PrestecsForm();

    	List<Prestec> lstMains = prestecService.cercaTotsAmbTotals();
    	
    	mainForm.setLstMains(lstMains);
    	
    	mainForm = ompleDadesFitxa(mainForm);
		
    	model.addAttribute(MAIN_FORM, mainForm);
		
		return new ModelAndView(MAIN_VIEW);
	}
	
	@RequestMapping(value = "refrescarTot", method = RequestMethod.GET) 
	public final ModelAndView refrescarTria(PrestecsForm mainForm, Model model) throws Exception {
    	List<Prestec> lstMains = prestecService.cercaTotsAmbTotals();
    	
    	mainForm.setLstMains(lstMains);
    	
    	mainForm = ompleDadesFitxa(mainForm);

    	model.addAttribute(MAIN_FORM, mainForm);
		
		return new ModelAndView(MAIN_VIEW);
	}
	
	@RequestMapping(value = "refrescarOperacions", method = RequestMethod.GET) 
	public final ModelAndView refrescarOperacions(PrestecsForm mainForm, Model model) throws Exception {
		log.info("refrescarOperacions - Inici");
		
		mainForm = ompleDadesOperacions(mainForm);

		mainForm.setAccio("cercarOperacions");
    	model.addAttribute(MAIN_FORM, mainForm);
		
		return new ModelAndView(OPERACIONS_VIEW);
	}
	
	@RequestMapping(value = "afegir", method = RequestMethod.GET) 
	public final ModelAndView afegir(PrestecsForm mainForm, Model model) throws Exception {
		log.info("afegir - Inici");
		
		mainForm.setCodiSelected(null);
		mainForm = ompleDadesFitxa(mainForm);

		mainForm.setAccio("afegir");
    	model.addAttribute(MAIN_FORM, mainForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "editar", method = RequestMethod.GET) 
	public final ModelAndView editar(PrestecsForm mainForm, Model model) throws Exception {
		log.info("editar - Inici");
		
		mainForm = ompleDadesFitxa(mainForm);

		mainForm.setAccio("editar");
    	model.addAttribute(MAIN_FORM, mainForm);
		
		return new ModelAndView(FITXA_VIEW);
	}
	
	@RequestMapping(value = "desar", method = RequestMethod.GET) 
	public final ModelAndView desar(PrestecsForm mainForm, Model model) throws Exception {
		log.info("desar - Inici");
		
		Prestec prestec = mainForm.getMain();
		
		prestecService.desar(prestec);
		mainForm.setAccio("desar");

    	model.addAttribute(MAIN_FORM, mainForm);
		
		return new ModelAndView(FITXA_VIEW);
	}

	@RequestMapping(value = "eliminar", method = RequestMethod.GET) 
	public final ModelAndView eliminar(PrestecsForm mainForm, Model model) throws Exception {
		log.info("eliminar - Inici");
		
		Long codi = mainForm.getMain().getCodiprestec();
		
		prestecService.eliminar(codi);

		mainForm.setAccio("inici");
		mainForm.setMain(null);
		return new ModelAndView(FITXA_VIEW);
	}

	private PrestecsForm ompleDadesOperacions(PrestecsForm mainForm) {
		Long codi = mainForm.getCodiSelected();
		
		List<Operacio> lstOperacionsMain = operacioService.cercaPerPrestec(codi);
		Double preuMostrar = 0.0;
		Double saldoVist = 0.0;
		Double totalCobrat = 0.0;
		
		for (Operacio operacio : lstOperacionsMain) {
			Long signeFactor = 1L;
			if (operacio.getFactor() < 0L)	signeFactor = -1L;

			if (operacio.getDesti().getCredit().equals(TIPUS_PRESTEC))	{
				preuMostrar = (operacio.getPreu() * signeFactor);
				totalCobrat += (operacio.getPreu() / operacio.getFactor());
				if (operacio.getVist().equals("S")) saldoVist += (operacio.getPreu() / operacio.getFactor());
				log.info("ompleDadesOperacions - Ori: " + operacio.getOrigen().getDescrip() + "(" + operacio.getOrigen().getCredit() + ")"  +
						" Des: " + operacio.getDesti().getDescrip() + "(" + operacio.getDesti().getCredit() + ")"  + 
						" CANVI Preu: " + operacio.getPreu() + " Factor: " + operacio.getFactor() + 
						" preuMostrar: " + preuMostrar + " saldoVist: " + saldoVist + " totalCobrat: " + totalCobrat);
			} else if (operacio.getOrigen().getCredit().equals(TIPUS_PRESTEC))	{
				preuMostrar = (operacio.getPreu() * (-1.0) * signeFactor);
				totalCobrat += (operacio.getPreu() / operacio.getFactor() * (-1.0));
				if (operacio.getVist().equals("S")) saldoVist += (operacio.getPreu() / operacio.getFactor() * (-1.0));
				log.info("ompleDadesOperacions - Ori: " + operacio.getOrigen().getDescrip() + "(" + operacio.getOrigen().getCredit() + ")"  +
						" Des: " + operacio.getDesti().getDescrip() + "(" + operacio.getDesti().getCredit() + ")"  + 
						" Preu: " + operacio.getPreu() + " Factor: " + operacio.getFactor() + 
						" preuMostrar: " + preuMostrar + " saldoVist: " + saldoVist + " totalCobrat: " + totalCobrat);
			} else if (operacio.getOrigen().getTipusop().getPrincipal().equals("S"))	{
				preuMostrar = (operacio.getPreu() * signeFactor);
				totalCobrat += (operacio.getPreu() / operacio.getFactor());
				if (operacio.getVist().equals("S")) saldoVist += (operacio.getPreu() / operacio.getFactor());
				log.info("ompleDadesOperacions - Ori: " + operacio.getOrigen().getDescrip() + "(" + operacio.getOrigen().getCredit() + ")"  +
						" Des: " + operacio.getDesti().getDescrip() + "(" + operacio.getDesti().getCredit() + ")"  + 
						" Preu: " + operacio.getPreu() + " Factor: " + operacio.getFactor() + 
						" preuMostrar: " + preuMostrar + " saldoVist: " + saldoVist + " totalCobrat: " + totalCobrat);
			}
			
//			if (operacio.getFactor() > 0.0) {
//				if (operacio.getDesti().getTipusop().getTipusop() == COMPTE_CREDIT)	{
//					preuMostrar = (operacio.getPreu() * (-1.0));
//					totalCobrat += (preuMostrar / operacio.getFactor());
//					saldoVist += (preuMostrar/ operacio.getFactor());
//				} else {
//					preuMostrar = (operacio.getPreu());
//				}
//			} else {
//				if (operacio.getDesti().getTipusop().getTipusop() == COMPTE_CREDIT)	preuMostrar = (operacio.getPreu());
//				else														preuMostrar = (operacio.getPreu() * (-1.0));
//			}
//
//			if (operacio.getCobrat().equals("S")) 	totalCobrat += (preuMostrar / operacio.getFactor());
//			if (operacio.getVist().equals("S")) 	saldoVist += (preuMostrar/ operacio.getFactor());

			operacio.setPreuMostrar(preuMostrar);
			operacio.setSaldo(saldoVist);		
		}

		mainForm.setLstOperacions(lstOperacionsMain);
		mainForm.setTotalOperacionsCobrat(totalCobrat);
		mainForm.setTotalOperacionsVist(saldoVist);

		return mainForm;
	}
	
	private PrestecsForm ompleDadesFitxa(PrestecsForm mainForm) {
		Long codi = mainForm.getCodiSelected();
		
		Prestec main = null;
		List<Persona> lstPersones = personaService.cercaTotesActives();

		if (codi != null) {
			main = prestecService.cercaPerId(codi);
//			mainForm = ompleDadesOperacions(mainForm);	
			mainForm.setTeOperacions(prestecService.teOperacions(codi));

		} else {
			main = new Prestec();
	    	mainForm.setAccio("inici");
		}

		mainForm.setMain(main);
		mainForm.setLstPersones(lstPersones);
		
		return mainForm;
	}

}
