package cat.xavi.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.DetallOp;
import cat.xavi.model.MacroTipusOp;
import cat.xavi.model.Operacio;
import cat.xavi.model.PersonaOp;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.Tipus;
import cat.xavi.repository.OperacioRepository;
import cat.xavi.utils.Utils;

@Service
@Slf4j
public class OperacioService {

	@Autowired
	OperacioRepository operacioRepository;
	
	@Autowired
	private EsdevenimentService esdevenimentService;	

	@Autowired
	private TipusService tipusService;	

	@Autowired
	private MacroTipusOpService macroTipusOpService;	

	@Autowired
	private DetallOpService detallOpService;	

	@Autowired
	private PersonaOpService personaOpService;	

	@Autowired
	private ProducteOpService producteOpService;	


	@Autowired
	Utils utils;
		
	public List<Operacio> cercaTots() {
		List<Operacio> operacions;
		
		operacions = operacioRepository.findAll();
		
		return operacions;
	}

	public Operacio cercaPerId(Long codiop) {
		Operacio subTipusOp = operacioRepository.cercaPerId(codiop);
				
		return subTipusOp;
	}

	public List<Operacio> cerca(FiltreOperacions filtre) {
		List<Operacio> operacions =  new ArrayList<Operacio>();;
		
		Date dataFi = filtre.getDataFi();
//		Calendar c = Calendar.getInstance();
//		c.setTime(dataFi);
//		c.add(Calendar.DATE, 1);  // number of days to add
		
//		dataFi = c.getTime();
//		operacions = operacioRepository.cercaCompteDates(filtre.getIdCompte(), filtre.getDataIni(), dataFi);
//		operacions = operacioRepository.cercaPerFiltre(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getLstMacrosEscollides(), filtre.getCobrat(), filtre.getVist());

		if ((filtre.getFiltreMacros() && filtre.getLstMacrosEscollides().size() == 0)
				 || (filtre.getFiltreCategories() && filtre.getLstCategoriesEscollides().size() == 0)
				 || (filtre.getFiltreLabels() && filtre.getLstLabelsEscollides().size() == 0)) {
//			operacions = operacioRepository.cercaPerCompteDatesCobratVist(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getCobrat(), filtre.getVist());
		} else if (!filtre.getFiltreMacros()) {
			if (!filtre.getFiltreCategories()) {
				if (!filtre.getFiltreLabels()) {
					operacions = operacioRepository.cercaPerCompteDatesCobratVist(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getCobrat(), filtre.getVist());
				} else {
					operacions = operacioRepository.cercaPerCompteDatesCobratVistLabels(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getCobrat(), filtre.getVist(), filtre.getLstLabelsEscollides());
				}
			} else {
				operacions = operacioRepository.cercaPerCompteDatesCategoriesCobratVist(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getLstCategoriesEscollides(), filtre.getCobrat(), filtre.getVist());
			}
		} else {
			if (!filtre.getFiltreCategories()) {
				operacions = operacioRepository.cercaPerCompteDatesMacrosCobratVist(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getLstMacrosEscollides(), filtre.getCobrat(), filtre.getVist());
			} else {
				operacions = operacioRepository.cercaPerFiltre(filtre.getIdCompte(), filtre.getDataIni(), dataFi, filtre.getLstCategoriesEscollides(), filtre.getLstMacrosEscollides(), filtre.getCobrat(), filtre.getVist());
			}
		}
		
		return operacions;
	}
	
	public List<Operacio> cercaCompteDates(Long idCompte, Date dataIni, Date dataFi) {
		List<Operacio> operacions;
		
		Calendar c = Calendar.getInstance();
		c.setTime(dataFi);
		c.add(Calendar.DATE, 1);  // number of days to add
		
		dataFi = c.getTime();
		operacions = operacioRepository.cercaCompteDates(idCompte, dataIni, dataFi);
		
		return operacions;
	}
	
	public List<Operacio> cercaPerCategoriaMes(String coditipus, Integer mes, Integer any) {
		List<Operacio> operacions;
		
		operacions = operacioRepository.cercaPerTipusMes(coditipus, mes, any);
		
		return operacions;
	}
	
	public List<Operacio> cercaPerTipusopMes(Long coditipusop, Integer mes, Integer any) {
		List<Operacio> operacions;
		
		operacions = operacioRepository.cercaPerTipusopMes(coditipusop, mes, any);
		
		return operacions;
	}

	public List<Operacio> cercaPerSubtipusopMes(Long codisubtipusop, Integer mes, Integer any) {
		List<Operacio> operacions;
		
		operacions = operacioRepository.cercaPerSubtipusopMes(codisubtipusop, mes, any);
		
		return operacions;
	}

	public List<Operacio> cercaPerSubtipusopAny(Long codisubtipusop, Integer any) {
		List<Operacio> operacions;
		
		operacions = operacioRepository.cercaPerSubtipusopAny(codisubtipusop, any);
		
		return operacions;
	}

	public List<Operacio> cercaPerLloc(Long codilloc) {
		List<Operacio> operacions = operacioRepository.cercaPerLloc(codilloc);
		
		return operacions;
	}
	
	public List<Operacio> cercaPerFix(Long codifix) {
		List<Operacio> operacions;
		Double dCodiFix = codifix.doubleValue();
		operacions = operacioRepository.cercaPerFix(dCodiFix);
		
		return operacions;
	}
	
	public List<Operacio> cercaPerPrestec(Long codi) {
		List<Operacio> operacions;
		Double dCodi = codi.doubleValue();
		operacions = operacioRepository.cercaPerPrestec(dCodi);
		
		return operacions;
	}
	public List<Operacio> cercaOperacionsPendentsPerPrestec(Long codiOp, Long codiPrestec) {
		List<Operacio> operacions;
		Double dCodi = codiPrestec.doubleValue();
		operacions = operacioRepository.cercaOperacionsPendentsPerPrestec(codiOp, dCodi);
		
		return operacions;
	}
	
	public List<ProducteOp> cercaPerProducte(Long codiprod) {
		List<ProducteOp> operacions;
		
		operacions = operacioRepository.cercaPerProducte(codiprod);
		
		return operacions;
	}
	public List<Operacio> cercaLinkOperacionsPerEvent(Integer codievent, Date dataIni, Date dataFi) {
		List<Operacio> operacions;
		
//		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codievent);
//		Calendar c = Calendar.getInstance();
//		c.setTime(event.getStart());
////		c.add(Calendar.DATE, -3);  		
//		Date dataIni = c.getTime();
////		c.add(Calendar.DATE, 6);  		
//		Date dataFi = c.getTime();
		operacions = operacioRepository.cercaSenseEventPerData(codievent, dataIni, dataFi);
		
		return operacions;
	}
	
	public List<Operacio> cercaPerEsdeveniment(Integer codievent) {
		List<Operacio> operacions;
		
		operacions = operacioRepository.cercaPerEsdeveniment(codievent);
		
		return operacions;
	}
	
	public List<ItemList> cercaItemsLlocsPerProducte(Long codiprod) {
		return utils.getItemsFromObjects(operacioRepository.cercaItemsLlocsPerProducte(codiprod));
	}
	
	public Operacio copyOperacio (Long codiOp, Boolean copyDetall) {
		Operacio operacio = cercaPerId(codiOp);

		Operacio operacioNEW = new Operacio();
		operacioNEW.setDia(operacio.getDia());
		operacioNEW.setOrigen(operacio.getOrigen());
		operacioNEW.setDesti(operacio.getDesti());
		operacioNEW.setLloc(operacio.getLloc());
		operacioNEW.setDescrip(operacio.getDescrip());
		operacioNEW.setTipus(operacio.getTipus());
		operacioNEW.setPreu(operacio.getPreu());
		operacioNEW.setFactor(operacio.getFactor());
		operacioNEW.setVist(operacio.getVist());
		operacioNEW.setCobrat(operacio.getCobrat());

		operacioNEW = desar(operacioNEW);

		if (copyDetall) {
			
			for (DetallOp detallOp : operacio.getDetallsOp()) {
				DetallOp detallOpNEW = new DetallOp();
				detallOpNEW.setOperacio(operacioNEW);
				detallOpNEW.setTipusdetall(detallOp.getTipusdetall());
				detallOpNEW.setTexte(detallOp.getTexte());
				detallOpNEW.setNumero(detallOp.getNumero());
				
				detallOpService.desar(detallOpNEW);
			}

			for (PersonaOp personaOp : operacio.getPersonesOp()) {
				PersonaOp personaOpNEW = new PersonaOp();
				personaOpNEW.setOperacio(operacioNEW);
				personaOpNEW.setPersona(personaOp.getPersona());
				
				personaOpService.desar(personaOpNEW);
			}

			for (ProducteOp producteOp : operacio.getProductesOp()) {
				ProducteOp producteOpNEW = new ProducteOp();
				producteOpNEW.setOperacio(operacioNEW);
				producteOpNEW.setProducte(producteOp.getProducte());
				producteOpNEW.setQuant(producteOp.getQuant());
				producteOpNEW.setPreu(producteOp.getPreu());
				producteOpNEW.setOrdre(producteOp.getOrdre());
				producteOpNEW.setValoracio(producteOp.getValoracio());
				
				producteOpService.desar(producteOpNEW);
			}
			operacioNEW = cercaPerId(operacioNEW.getCodiop());
		}

		return operacioNEW;
	}
	
	public Operacio desar(Operacio operacio) {
		if (operacio.getCodiop() == null) {
//			operacio.setCodiop(operacioRepository.nouCodiOp());
			log.info("insert - NOU codiOp: " + operacio.getCodiop() );
		} else {
			log.info("update - codiOp: " + operacio.getCodiop() );
		}
		
		operacioRepository.save(operacio);
		if (operacio.getCodievent() != null) {
			esdevenimentService.updateImport(operacio.getCodievent());
		}
		
		return operacio;
	}

	public void eliminar(long codiOp) {
		log.info("eliminar - codiOp:" + codiOp);
		Operacio operacio = operacioRepository.cercaPerId(codiOp);

		if (operacio != null) {
			log.info("eliminar - Cridem operacioRepository.delete()");		
			operacioRepository.delete(operacio);
		}
		log.info("eliminar - Retornem de operacioRepository.delete()");		
	}
	
	public FiltreOperacions ompleFiltreOperacions(Long idCompteActual, Boolean veureFiltreDates, Boolean veureFiltreVist, Boolean veureFiltreLabels) {
		FiltreOperacions filtreOperacions = new FiltreOperacions();

		if (idCompteActual == 0) 	filtreOperacions.setFiltreCompte(false);
		else						filtreOperacions.setFiltreCompte(true);
		filtreOperacions.setIdCompte(idCompteActual);
		
        Calendar cal = Calendar.getInstance();
        filtreOperacions.setAny(cal.get(Calendar.YEAR));
        filtreOperacions.setMes(cal.get(Calendar.MONTH));
        filtreOperacions.setAny2(cal.get(Calendar.YEAR) - 1);
        filtreOperacions.setMes2(cal.get(Calendar.MONTH));
		filtreOperacions.setVeureFiltreDates(veureFiltreDates);
    	Date dataFi = new Date();
        cal.setTime(dataFi);
        cal.add(Calendar.DATE, -30); //minus number would decrement the days
		Date dataIni = cal.getTime();
		filtreOperacions.setDataIni(dataIni);
		filtreOperacions.setDataFi(dataFi);
		
		List<MacroTipusOp> lstMacros = macroTipusOpService.cercaTotsActius();
		List<Long> lstMacrosEscollides = new ArrayList<Long>();
		for (MacroTipusOp macro : lstMacros) {
			lstMacrosEscollides.add(macro.getMacrotipusop());
		}
		List<Tipus> lstCategories = tipusService.cercaTotsActius();
		List<String> lstCategoriesEscollides = new ArrayList<String>();
		for (Tipus tipus : lstCategories) {
			lstCategoriesEscollides.add(tipus.getTipus());
		}
		filtreOperacions.setFiltreMacros(false);
		filtreOperacions.setLstMacros(lstMacros);
		filtreOperacions.setLstMacrosEscollides(lstMacrosEscollides);
		
		filtreOperacions.setFiltreCategories(false);
		filtreOperacions.setLstCategoriesEscollides(lstCategoriesEscollides);
		filtreOperacions.setLstCategories(lstCategories);
		
		filtreOperacions.setFiltreCobrat(false);
		filtreOperacions.setCobrat("%");
		
		filtreOperacions.setVeureFiltreVist(veureFiltreVist);
		filtreOperacions.setFiltreVist(false);
		filtreOperacions.setVist("%");

		filtreOperacions.setVeureFiltreLabels(veureFiltreLabels);
		filtreOperacions.setFiltreLabels(false);
		filtreOperacions.setLstLabels(detallOpService.cercaItemsTotsLabels());
		filtreOperacions.setLstLabelsEscollides(new ArrayList<String>());

		return filtreOperacions;
	}
	
}
