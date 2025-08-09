package cat.xavi.controller;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.EsdevenimentForm;
import cat.xavi.form.EsdevenimentsForm;
import cat.xavi.form.FiltreOperacionsForm;
import cat.xavi.form.OperacionsForm;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.model.Calendari;
import cat.xavi.model.Contacte;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.EsdevenimentPersona;
import cat.xavi.model.Lloc;
import cat.xavi.model.Operacio;
import cat.xavi.model.OperacioEsdeveniment;
import cat.xavi.model.Persona;
import cat.xavi.service.CalendariService;
import cat.xavi.service.ContacteService;
import cat.xavi.service.EsdevenimentPersonaService;
import cat.xavi.service.EsdevenimentService;
import cat.xavi.service.LlocService;
import cat.xavi.service.OperacioService;
import cat.xavi.service.PersonaService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/events")
@Slf4j
public class EsdevenimentController {
    private static final String EVENT_FORM = "eventForm";
    private static final String EVENTS_FORM = "eventsForm";
    private static final String OPERACIONS_FORM = "operacionsForm";
    private static final String MAIN_VIEW = "events/eventsMain";
    private static final String TOT_VIEW = "events/eventsMainTot";
    private static final String EVENTS_VIEW = "events/taulaEvents";
    private static final String AGENDA_VIEW = "events/taulaEventsOperacions";
    private static final String EVENT_FILA = "events/filaEvent";
    private static final String EVENT_MODAL = "events/modalEditarEvent";
    private static final String OPERACIONS_VIEW = "events/operacionsEvent";
	private static final String RETURN_OK_VIEW = 	"fragments/returnOK";
	private static final String FILTRE_FORM = 		"filtreForm";

	@Autowired
	private CalendariService calendariService;	

	@Autowired
	private EsdevenimentService esdevenimentService;	

	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private LlocService llocService;	

	@Autowired
	private ContacteService contacteService;	
	
	@Autowired
	private PersonaService personaService;	
	
	@Autowired
	private EsdevenimentPersonaService esdevenimentPersonaService;	

	
	@RequestMapping(method = RequestMethod.GET)
	public final ModelAndView inici(Model model) throws IOException, GeneralSecurityException {
    	Date dataFi = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(dataFi);
        cal.add(Calendar.DATE, -30); //minus number would decrement the days
		Date dataIni = cal.getTime();
		
		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, true, true, true);
        
		FiltreOperacionsForm filtreOperacionsForm = new FiltreOperacionsForm();
		filtreOperacionsForm.setFiltreOperacions(filtreOperacions);
		
		model.addAttribute(FILTRE_FORM, filtreOperacionsForm);        
        
        List<Calendari> lstCalendaris = calendariService.cercaTots();
        List<OperacioEsdeveniment> lstOperacionsEvents = esdevenimentService.cercaTotPerDates(dataIni, dataFi);
        		
		EsdevenimentsForm eventsForm = new EsdevenimentsForm();
		
		eventsForm.setAccio("inici");
        eventsForm.setLstCalendaris(lstCalendaris);
        eventsForm.setLstOperacionsEvents(lstOperacionsEvents);
        eventsForm.setDataIni(dataIni);
        eventsForm.setDataFi(dataFi);

		model.addAttribute(EVENTS_FORM, eventsForm);
		
		return new ModelAndView(TOT_VIEW);
    }	

//	public final ModelAndView inici(Model model) throws IOException, GeneralSecurityException {
//		calendariService.sincronitzarTots();
//		esdevenimentService.sincronitzarTots();
//    	Date dataFi = new Date();
//        Calendar cal = Calendar.getInstance();
//        cal.setTime(dataFi);
//        cal.add(Calendar.DATE, -30); //minus number would decrement the days
//		Date dataIni = cal.getTime();
//		
//        List<Calendari> lstCalendaris = calendariService.cercaTots();
//        List<Esdeveniment> lstEvents = esdevenimentService.cercaPerDates(dataIni, dataFi);
//        
//		EsdevenimentsForm eventsForm = new EsdevenimentsForm();
//		
//		eventsForm.setAccio("inici");
//        eventsForm.setLstCalendaris(lstCalendaris);
//        eventsForm.setLstEvents(lstEvents);
//        eventsForm.setDataIni(dataIni);
//        eventsForm.setDataFi(dataFi);
//
//		model.addAttribute(EVENTS_FORM, eventsForm);
//		
//		return new ModelAndView(MAIN_VIEW);
//    }	

	@GetMapping(value = "agenda")
	public final ModelAndView agenda(Model model) throws IOException, GeneralSecurityException {
    	Date dataFi = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(dataFi);
        cal.add(Calendar.DATE, -30); //minus number would decrement the days
		Date dataIni = cal.getTime();
		
		FiltreOperacions filtreOperacions = operacioService.ompleFiltreOperacions(0L, true, true, true);
        
		FiltreOperacionsForm filtreOperacionsForm = new FiltreOperacionsForm();
		filtreOperacionsForm.setFiltreOperacions(filtreOperacions);
		
		model.addAttribute(FILTRE_FORM, filtreOperacionsForm);        
        
        List<Calendari> lstCalendaris = calendariService.cercaTots();
        List<Esdeveniment> lstEvents = esdevenimentService.cercaPerDates(filtreOperacions.getDataIni(), filtreOperacions.getDataFi());
        List<OperacioEsdeveniment> lstOperacionsEvents = esdevenimentService.cercaTotPerDates(dataIni, dataFi);
        		
		EsdevenimentsForm eventsForm = new EsdevenimentsForm();
		
		eventsForm.setAccio("inici");
        eventsForm.setLstCalendaris(lstCalendaris);
        eventsForm.setLstEvents(lstEvents);
        eventsForm.setLstOperacionsEvents(lstOperacionsEvents);
        eventsForm.setDataIni(dataIni);
        eventsForm.setDataFi(dataFi);

		model.addAttribute(EVENTS_FORM, eventsForm);
		
		return new ModelAndView(MAIN_VIEW);
    }	
	
	@GetMapping(value = "cercaEvents")
	public final ModelAndView cercaEvents(EsdevenimentsForm eventsForm, Model model) throws IOException, GeneralSecurityException {
		
		String accio = eventsForm.getAccio();
		Date dataIni = eventsForm.getDataIni();
    	Date dataFi = eventsForm.getDataFi();
		log.info("cercaEvents - accio: " + accio);
    	
        Calendar cal = Calendar.getInstance();
    	
    	if (accio.equals("cercaMenysEvents")) {
            cal.setTime(dataIni);
            cal.add(Calendar.DATE, -1); 
            dataFi = cal.getTime();
            
            cal.add(Calendar.DATE, -14); 
            dataIni = cal.getTime();
    	} else if (accio.equals("cercaMesEvents")) {
            cal.setTime(dataFi);
            cal.add(Calendar.DATE, 1); 
            dataIni = cal.getTime();
            
            cal.add(Calendar.DATE, 14); 
            dataFi = cal.getTime();
        }

		log.info("cercaEvents - dataIni: " + dataIni + " dataFi: " + dataFi);

//        List<Calendari> lstCalendaris = calendariService.cercaTots();
        List<Esdeveniment> lstEvents = esdevenimentService.cercaPerDates(dataIni, dataFi);
        List<OperacioEsdeveniment> lstOperacionsEvents = esdevenimentService.cercaTotPerDates(dataIni, dataFi);
        
//        eventsForm.setLstCalendaris(lstCalendaris);
        eventsForm.setLstEvents(lstEvents);
        eventsForm.setLstOperacionsEvents(lstOperacionsEvents);
        eventsForm.setDataIni(dataIni);
        eventsForm.setDataFi(dataFi);

		model.addAttribute(EVENTS_FORM, eventsForm);
		
		return new ModelAndView(AGENDA_VIEW);
    }	

	@RequestMapping(value = "afegeixEvent", method = RequestMethod.GET) 
	public final ModelAndView afegeixEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		log.info("afegeixEvent - Inici");

		EsdevenimentForm eventForm = new EsdevenimentForm();
		
		Esdeveniment event = new Esdeveniment();
		List<Calendari> lstCalendaris = calendariService.cercaPropis();
		event.setCalendari(lstCalendaris.get(0));

		event.setStart(new Date());
		Calendar cal = Calendar.getInstance();
		cal.setTime(event.getStart());
		cal.add(Calendar.HOUR, 1);
//		SimpleDateFormat df2 = new SimpleDateFormat("HH:mm");
		event.setEnd(cal.getTime());
//		event.setEndTxt(df2.format(event.getEnd()));
		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		List<Persona> lstPersones = personaService.cercaTotesActives();
		
		eventForm.setEvent(event);
		eventForm.setLstCalendaris(lstCalendaris);
		eventForm.setLstTipusLloc(lstTipusLloc);
		eventForm.setLstLlocs(lstLlocs);
		eventForm.setLstPersones(lstPersones);
		
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}
	
	@RequestMapping(value = "editaEvent", method = RequestMethod.GET) 
	public final ModelAndView editaEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		log.info("editaEvent - Inici (codiEvent: " + codiEvent + ")");
		
		EsdevenimentForm eventForm = new EsdevenimentForm();
		
		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
		List<Calendari> lstCalendaris = calendariService.cercaPropis();

		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		if (event.getLloc() != null) {
			lstLlocs = llocService.cercaPerTipusLloc(event.getLloc().getTipuslloc());
			eventForm.setTipusLlocSel(event.getLloc().getTipuslloc());
		}
		List<Contacte> lstContactes = contacteService.cercaTots();
		List<Persona> lstPersones = personaService.cercaTotesActives();
		
		eventForm.setEvent(event);
		eventForm.setLstCalendaris(lstCalendaris);
		eventForm.setLstTipusLloc(lstTipusLloc);
		eventForm.setLstLlocs(lstLlocs);
		eventForm.setLstContactes(lstContactes);
		eventForm.setLstPersones(lstPersones);
		
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}
	
	@RequestMapping(value = "copiaEvent", method = RequestMethod.GET) 
	public final ModelAndView copiaEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEventOrigen = eventsForm.getCodiEventSelected();
		log.info("copiaEvent - Inici (codiEventOrigen: " + codiEventOrigen + ")");
		
		EsdevenimentForm eventForm = new EsdevenimentForm();
		
		Esdeveniment eventOrigen = esdevenimentService.cercaPerCodiEvent(codiEventOrigen);
		Esdeveniment event = new Esdeveniment(eventOrigen);

		esdevenimentService.desar(event);
		for (EsdevenimentPersona evPersona : eventOrigen.getPersones()) {		
			Persona persona = personaService.cercaPerId(evPersona.getPersona().getCodiperso());
			
			EsdevenimentPersona eventPersona = new EsdevenimentPersona();
			eventPersona.setPersona(persona);
			eventPersona.setEvent(event);
			
			esdevenimentPersonaService.desar(eventPersona);
		}
		
		List<Calendari> lstCalendaris = calendariService.cercaPropis();

		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		if (event.getLloc() != null) lstLlocs = llocService.cercaPerTipusLloc(event.getLloc().getTipuslloc());
		
		eventForm.setAccio(eventsForm.getAccio());
		eventForm.setCodiEventOrigen(codiEventOrigen);
		eventForm.setEvent(event);
		eventForm.setLstCalendaris(lstCalendaris);
		eventForm.setLstTipusLloc(lstTipusLloc);
		eventForm.setLstLlocs(lstLlocs);
		
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}
	
	@GetMapping(value = "location2Lloc") 
	public final ModelAndView location2Lloc(EsdevenimentForm eventForm, Model model) throws Exception {
		log.info("location2Lloc - Inici");

		String location = eventForm.getEvent().getLocation();
		Esdeveniment  event = eventForm.getEvent();

		if (location != null) {
			String cercaNom = location;
			if (location.indexOf(".") > 0) {
				cercaNom = location.substring(0, location.indexOf("."));
			}
			
			Lloc lloc = llocService.cercaPerNom(cercaNom);
			
			if (lloc != null) {
				event.setLloc(lloc);
			}
		}

		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		if (event.getLloc() != null) lstLlocs = llocService.cercaPerTipusLloc(event.getLloc().getTipuslloc());
		
		eventForm.setLstTipusLloc(lstTipusLloc);
		eventForm.setLstLlocs(lstLlocs);
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}
	
	@GetMapping(value = "canviTipusLloc") 
	public final ModelAndView canviTipusLloc(EsdevenimentForm eventForm, Model model) throws Exception {
		log.info("canviTipusLloc - Inici");

		String tipusLlocSel = eventForm.getTipusLlocSel();
		
		List<Lloc> lstLlocs = llocService.cercaPerTipusLloc(tipusLlocSel);
		if (lstLlocs.size() == 1) {
			eventForm.getEvent().getLloc().setCodilloc(lstLlocs.get(0).getCodilloc());
		} else {
			eventForm.getEvent().getLloc().setCodilloc(0L);
		}

		List<String> lstTipusLloc = llocService.cercaTipusLlocsPerCiutat(0L);

		eventForm.setLstTipusLloc(lstTipusLloc);
		eventForm.setLstLlocs(lstLlocs);
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}
	
	@GetMapping(value = "afegirContacte") 
	public final ModelAndView afegirContacte(EsdevenimentForm eventForm, Model model) throws Exception {
		log.info("afegirContacte - Inici");

//		Integer codiEvent = eventForm.getEvent().getCodievent();
//		Long contacteSel = eventForm.getContacteSel();
//		
//		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
//		Contacte contacte = contacteService.cercaPerCodi(contacteSel);
//		
//		event.getContactes().add(contacte);
//		contacteService.desar(contacte);
//		
//		model.addAttribute(EVENT_FORM, eventForm);
//		
//		return new ModelAndView(EVENT_MODAL);
		
		Integer codiEvent = eventForm.getEvent().getCodievent();
		if (codiEvent == null) {
			Esdeveniment nouEvent = esdevenimentService.desar(eventForm.getEvent());
			codiEvent = nouEvent.getCodievent();
		}
		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
		Long personaSel = eventForm.getPersonaSel();
		Persona persona = personaService.cercaPerId(personaSel);
		
		log.info("afegirContacte - event: " + codiEvent + " persona: " + personaSel);
		
		EsdevenimentPersona eventPersona = new EsdevenimentPersona();
		eventPersona.setPersona(persona);
		eventPersona.setEvent(event);
		
		esdevenimentPersonaService.desar(eventPersona);

		if (event.getPersones() == null)
			event.setPersones(new ArrayList<EsdevenimentPersona>());
		event.getPersones().add(eventPersona);
		List<Persona> lstPersones = personaService.cercaTotesActives();
		lstPersones.removeAll(event.getPersones());

		eventForm.setEvent(event);
		eventForm.setLstPersones(lstPersones);
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
		
	}	
		
	@RequestMapping(value = "eliminarContacte", method = RequestMethod.GET) 
	public final ModelAndView eliminarContacte(EsdevenimentForm eventForm, Model model) throws Exception {		
		log.info("eliminarContacte - Inici");

		Integer codiEvent = eventForm.getEvent().getCodievent();
		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
		Long personaSel = eventForm.getPersonaSel();
		
		log.info("eliminarContacte - event: " + codiEvent + " persona: " + personaSel);
		EsdevenimentPersona eventPersona = esdevenimentPersonaService.cercaPerId(personaSel);
		esdevenimentPersonaService.eliminar(eventPersona);
		
		event.getPersones().remove(eventPersona);
		List<Persona> lstPersones = personaService.cercaTotesActives();
		lstPersones.removeAll(event.getPersones());

		eventForm.setEvent(event);
		eventForm.setLstPersones(lstPersones);
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}

	@GetMapping(value = "desaEvent") 
	public final ModelAndView desaEvent(EsdevenimentForm eventForm, Model model) throws Exception {
		Esdeveniment event = eventForm.getEvent();
		String  accio = eventForm.getAccio();
		log.info("desaEvent - Inici (codiEvent: " + event.getCodievent() + ", accio: " + accio + ")");

//		SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
//		SimpleDateFormat df2 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
//		String endDateTxt = df.format(event.getStart()) + " " + event.getEndTxt();
//		event.setEnd(df2.parse(endDateTxt));
		esdevenimentService.desar(event);
//		esdevenimentService.desarSync(event);
		
		Integer codiEventNEW = event.getCodievent();
		if (accio.equals("copiaEventAmbOperacions")) {
			Integer codiEventOrigen = eventForm.getCodiEventOrigen();
			Esdeveniment eventOrigen = esdevenimentService.cercaPerCodiEvent(codiEventOrigen);
		    LocalDateTime dataActual = event.getStart().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		    LocalDateTime dataOrigen = eventOrigen.getStart().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		 
		    Duration duration = Duration.between(dataOrigen, dataActual);
//		    Long diff = Math.abs(duration.toMinutes());
		    Long diff = duration.toMinutes();
			Calendar cal = Calendar.getInstance();
			
			List<Operacio> lstOperacions = operacioService.cercaPerEsdeveniment(codiEventOrigen);
			for (Operacio op : lstOperacions) {
				Operacio operacioNEW = operacioService.copyOperacio(op.getCodiop(), true);
				operacioNEW.setCodievent(codiEventNEW);
				log.info("desaEvent - Copia Operació (codiOpOrigen: " + op.getCodiop() + ", diff: " + diff + ")");

				cal.setTime(operacioNEW.getDia());
				cal.add(Calendar.MINUTE, diff.intValue());
				operacioNEW.setDia(cal.getTime());
				
				operacioService.desar(operacioNEW);
			}

		} else {
		}
		
		model.addAttribute(EVENT_FORM, eventForm);
		
		return new ModelAndView(EVENT_MODAL);
	}
	
	@GetMapping(value = "eliminaEvent") 
	public ModelAndView eliminaEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		String  accio = eventsForm.getAccio();
		log.info("eliminaEvent - Inici (codiEvent: " + codiEvent + ", accio: " + accio + ")");
		
		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
		
		if (accio.equals("eliminaEvent")) {
			
		} else {
			
			List<Operacio> lstOperacions = operacioService.cercaPerEsdeveniment(codiEvent);
			for (Operacio op : lstOperacions) {
				if (accio.equals("eliminaTotEvent")) {
					operacioService.eliminar(op.getCodiop());
				} else if (accio.equals("eliminaNomesEvent")) {
					op.setCodievent(null);
					operacioService.desar(op);
				}
			}
		}

		esdevenimentService.eliminar(event);
//		esdevenimentService.eliminarSync(event);
		
		return new ModelAndView(RETURN_OK_VIEW);
	}
	
	@RequestMapping(value = "cercaLinkOperacionsPerEvent", method = RequestMethod.GET) 
	public final ModelAndView cercaLinkOperacionsPerEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		log.info("cercaLinkOperacionsPerEvent - Inici");
		Integer codiEvent = eventsForm.getCodiEventSelected();
		
		String accio = eventsForm.getAccio();
		Date dataIni = eventsForm.getDataIniLink();
    	Date dataFi = eventsForm.getDataFiLink();
		log.info("cercaMesEvents - accio: " + accio);
    	
        Calendar cal = Calendar.getInstance();

    	if (accio.equals("cercaMenysLinkOperacions")) {
            cal.setTime(dataIni);
            cal.add(Calendar.DATE, -1); 
            dataFi = cal.getTime();
            
            cal.add(Calendar.DATE, -3); 
            dataIni = cal.getTime();
    	} else if (accio.equals("cercaMesLinkOperacions")) {
            cal.setTime(dataFi);
            cal.add(Calendar.DATE, 1); 
            dataIni = cal.getTime();
            
            cal.add(Calendar.DATE, 3); 
            dataFi = cal.getTime();
        }

    	OperacionsForm operacionsForm = new OperacionsForm();
		operacionsForm.setAccio(accio);
		operacionsForm.setIdCompteActual(codiEvent.longValue());
		operacionsForm.setDataIni(dataIni);
		operacionsForm.setDataFi(dataFi);
		operacionsForm.setLstOperacions(operacioService.cercaLinkOperacionsPerEvent(codiEvent, dataIni, dataFi));

		model.addAttribute(OPERACIONS_FORM, operacionsForm);

		return new ModelAndView(OPERACIONS_VIEW);
	}
	
	@RequestMapping(value = "cercaEsdeveniments", method = RequestMethod.GET) 
	public final ModelAndView cercaEsdeveniments(FiltreOperacions filtreOperacions, Model model) throws Exception {
		log.info("cercaEsdeveniments - dates:  des de " + filtreOperacions.getDataIni() + 
				  " fins " + filtreOperacions.getDataFi());

        List<Esdeveniment> lstEvents = esdevenimentService.cercaPerDates(filtreOperacions.getDataIni(), filtreOperacions.getDataFi());
		
		EsdevenimentsForm eventsForm = new EsdevenimentsForm();
		
		eventsForm.setAccio("inici");
        eventsForm.setLstEvents(lstEvents);

		model.addAttribute(EVENTS_FORM, eventsForm);
		
		return new ModelAndView(EVENTS_VIEW);
	}
	
	@RequestMapping(value = "cercaOperacions", method = RequestMethod.GET) 
	public final ModelAndView cercaOperacions(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		log.info("cercaOperacions - Inici (codiEvent: " + codiEvent + ")");

		OperacionsForm operacionsForm = new OperacionsForm();
		operacionsForm.setAccio("mostrar");
		operacionsForm.setLstOperacions(operacioService.cercaPerEsdeveniment(codiEvent));

		model.addAttribute(OPERACIONS_FORM, operacionsForm);

		return new ModelAndView(OPERACIONS_VIEW);
	}

	@RequestMapping(value = "linkOperacio", method = RequestMethod.GET) 
	public final ModelAndView linkOperacio(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		Long codiOp = eventsForm.getCodiOpSelected();
		log.info("linkOperacio - Inici (codiEvent: " + codiEvent + ", codiOp: " + codiOp + ")");

		Operacio operacio = operacioService.cercaPerId(codiOp);
		operacio.setCodievent(codiEvent);
		operacioService.desar(operacio);
		
		OperacionsForm operacionsForm = new OperacionsForm();
		operacionsForm.setAccio("mostrar");
		operacionsForm.setLstOperacions(operacioService.cercaPerEsdeveniment(codiEvent));

		model.addAttribute(OPERACIONS_FORM, operacionsForm);

		return new ModelAndView(OPERACIONS_VIEW);
	}

	@RequestMapping(value = "unlinkOperacio", method = RequestMethod.GET) 
	public final ModelAndView unlinkOperacio(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		Long codiOp = eventsForm.getCodiOpSelected();
		log.info("unlinkOperacio - Inici (codiEvent: " + codiEvent + ", codiOp: " + codiOp + ")");

		Operacio operacio = operacioService.cercaPerId(codiOp);
		operacio.setCodievent(null);
		operacioService.desar(operacio);
		
		OperacionsForm operacionsForm = new OperacionsForm();
		operacionsForm.setAccio("mostrar");
		operacionsForm.setLstOperacions(operacioService.cercaPerEsdeveniment(codiEvent));

		model.addAttribute(OPERACIONS_FORM, operacionsForm);

		return new ModelAndView(OPERACIONS_VIEW);
	} 
	
	@RequestMapping(value = "copiarOperacioLinkEvent", method = RequestMethod.GET) 
	public final ModelAndView copiarOperacioLinkEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		Long codiOp = eventsForm.getCodiOpSelected();
		log.info("copiarOperacioLinkEvent - Inici (codiEvent: " + codiEvent + ", codiOp: " + codiOp + ")");

		Boolean copyDetall = false;
		if (eventsForm.getAccio().equals("copiarTotOperacioLinkEvent")) 	copyDetall = true;
		
		Operacio operacioNEW = operacioService.copyOperacio(codiOp, copyDetall);
		operacioNEW.setCodievent(codiEvent);

		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
	    LocalDateTime dataActual = event.getStart().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	    LocalDateTime dataOrigen = operacioNEW.getDia().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	 
	    Duration duration = Duration.between(dataOrigen, dataActual);
	    Long diff = duration.toMinutes();
		Calendar cal = Calendar.getInstance();

		log.info("copiarOperacioLinkEvent - Copia Operació (codiOpOrigen: " + codiOp + ", diff: " + diff + ")");

		cal.setTime(operacioNEW.getDia());
		cal.add(Calendar.MINUTE, diff.intValue());
		operacioNEW.setDia(cal.getTime());
		
		operacioService.desar(operacioNEW);
		
		OperacionsForm operacionsForm = new OperacionsForm();
		operacionsForm.setAccio("mostrar");
		operacionsForm.setLstOperacions(operacioService.cercaPerEsdeveniment(codiEvent));

		model.addAttribute(OPERACIONS_FORM, operacionsForm);

		return new ModelAndView(OPERACIONS_VIEW);
	}
	
	@RequestMapping(value = "refrescaEvent", method = RequestMethod.GET) 
	public final ModelAndView refrescaEvent(EsdevenimentsForm eventsForm, Model model) throws Exception {
		Integer codiEvent = eventsForm.getCodiEventSelected();
		log.info("refrescaEvent - Inici (codiEvent: " + codiEvent + ")");

		Esdeveniment event = esdevenimentService.cercaPerCodiEvent(codiEvent);
		eventsForm.setEvent(event);

		model.addAttribute(EVENTS_FORM, eventsForm);

		return new ModelAndView(EVENT_FILA);
	}
}
