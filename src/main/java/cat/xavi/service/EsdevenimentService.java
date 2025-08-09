package cat.xavi.service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventDateTime;
import com.google.api.services.calendar.model.Events;

import cat.xavi.model.Calendari;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.EsdevenimentPersona;
import cat.xavi.model.Operacio;
import cat.xavi.model.OperacioEsdeveniment;
import cat.xavi.model.Persona;
import cat.xavi.repository.EsdevenimentPersonaRepository;
import cat.xavi.repository.EsdevenimentRepository;
import cat.xavi.utils.Utils;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EsdevenimentService {
	private String	COMFIRMAT = "confirmed";
	private String	CANCELLAT = "cancelled";
	
	@Autowired
	private CalendariService calendariService;	

	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private Utils utils;	
	
	@Autowired
	EsdevenimentRepository esdevenimentRepository;
	@Autowired
	EsdevenimentPersonaRepository esdevenimentPersonaRepository;
	
	
	public List<Esdeveniment> cercaTots() {
		List<Esdeveniment> llista = esdevenimentRepository.cercaTots();
		
		return llista;
	}

	public Esdeveniment cercaPerCodiEvent(Integer codi) {
		
		Esdeveniment ev = esdevenimentRepository.cercaPerCodiEvent(codi);
		
		return ev;
	}

	public Esdeveniment cercaPerId(String id) {
		
		Esdeveniment ev = esdevenimentRepository.cercaPerId(id);
		
		return ev;
	}

	public List<Esdeveniment> cercaPerDates(Date dataIni, Date dataFi) {
		
		List<Esdeveniment> ev = esdevenimentRepository.cercaPerDates(dataIni, dataFi);
		
		return ev;
	}

	public List<OperacioEsdeveniment> cercaTotPerDates(Date dataIni, Date dataFi) {
		
		List<OperacioEsdeveniment> lstTot = esdevenimentRepository.cercaTotPerDates(dataIni, dataFi);
		List<Esdeveniment> lstEvents = esdevenimentRepository.cercaPerDates(dataIni, dataFi);

		for (Esdeveniment event : lstEvents) {
			OperacioEsdeveniment op = new OperacioEsdeveniment(event);
			lstTot.add(op);			
		}
		Collections.sort(lstTot, (o1, o2) -> o1.getDia().compareTo(o2.getDia()));

		return lstTot;
	}
	
	public Esdeveniment desar(Esdeveniment ev) {
		esdevenimentRepository.save(ev);
		
		return ev;
	}
	
	public Event crearEvent(Esdeveniment ev) throws IOException, GeneralSecurityException {
		log.info("crearEvent - Esdeveniment codical: " + ev.getCalendari().getCodical() + 
										  " descrip: " + ev.getDescrip() + " location: " + ev.getLocation() +
										  " start: " + ev.getStart() + " end: " + ev.getEnd());

		Calendar googleCalendarService = utils.googleCalendarService();

		Event event = new Event()
			    .setSummary(ev.getDescrip())
			    .setLocation(ev.getLocation());

		DateTime startDateTime = new DateTime(ev.getStart(), TimeZone.getTimeZone("Europe/Andorra"));
		
		EventDateTime start = new EventDateTime()
		    .setDateTime(startDateTime)
		    .setTimeZone("Europe/Andorra");
		event.setStart(start);

		DateTime endDateTime = new DateTime(ev.getEnd(), TimeZone.getTimeZone("Europe/Andorra"));
		EventDateTime end = new EventDateTime()
		    .setDateTime(endDateTime)
		    .setTimeZone("Europe/Andorra");
		event.setEnd(end);

		String calendarId = calendariService.cercaPerCodi(ev.getCalendari().getCodical()).getId();
		
		log.info("crearEvent - Event calId: " + calendarId + 
				  " summary: " + event.getSummary() + " location: " + event.getLocation() +
				  " start: " + event.getStart() + " end: " + event.getEnd());
		
		event = googleCalendarService.events().insert(calendarId, event).execute();
//			System.out.printf("Event created: %s\n", event.getHtmlLink());
		
		return event;
	}

	public Event updateEvent(Esdeveniment ev) throws IOException, GeneralSecurityException {
		log.info("updateEvent - Esdeveniment codical: " + ev.getCalendari().getCodical() + 
										  " eventId: " + ev.getId() + 
										  " descrip: " + ev.getDescrip() + " location: " + ev.getLocation() +
										  " start: " + ev.getStart() + " end: " + ev.getEnd());

		String calendarId = calendariService.cercaPerCodi(ev.getCalendari().getCodical()).getId();

		Calendar googleCalendarService = utils.googleCalendarService();

		Event event = googleCalendarService.events().get(calendarId, ev.getId()).execute();

		DateTime startDateTime = new DateTime(ev.getStart(), TimeZone.getTimeZone("Europe/Andorra"));
		
		EventDateTime start = new EventDateTime()
		    .setDateTime(startDateTime)
		    .setTimeZone("Europe/Andorra");
		event.setStart(start);

		DateTime endDateTime = new DateTime(ev.getEnd(), TimeZone.getTimeZone("Europe/Andorra"));
		EventDateTime end = new EventDateTime()
		    .setDateTime(endDateTime)
		    .setTimeZone("Europe/Andorra");
		event.setEnd(end);

		log.info("updateEvent - Event calId: " + calendarId + 
				  " summary: " + event.getSummary() + " location: " + event.getLocation() +
				  " start: " + event.getStart() + " end: " + event.getEnd());
		
		event = googleCalendarService.events().update(calendarId, event.getId(), event).execute();
//			System.out.printf("Event created: %s\n", event.getHtmlLink());
		
		return event;
	}
		
	public void eliminarEvent(Esdeveniment ev) throws IOException, GeneralSecurityException {
        Calendar googleCalendarService = utils.googleCalendarService();
		
		googleCalendarService.events().delete(ev.getCalendari().getId(), ev.getId()).execute();
	}
	
 	public Esdeveniment eliminar(Esdeveniment ev) {
		
		esdevenimentRepository.delete(ev);
		
		return ev;
	}
	
	public Esdeveniment updateImport(Integer codievent) {
		log.info("updateImport - codievent:" + codievent);

		List<Operacio> lstOperacions = operacioService.cercaPerEsdeveniment(codievent);
		Double importEvent = 0.0;
		
		for (Operacio operacio : lstOperacions) {
			if (!operacio.getTipus().getTipus().equals("MX"))
			importEvent += operacio.getPreu() / operacio.getFactor();
		}
		
		Esdeveniment ev = esdevenimentRepository.cercaPerCodiEvent(codievent);
		ev.setImportevent(Math.abs(Math.abs(importEvent)));
		esdevenimentRepository.save(ev);
		
		return ev;
	}
	
	public void sincronitzarTots() throws IOException, GeneralSecurityException {
        Calendar googleCalendarService = utils.googleCalendarService();

        List<Calendari> lstCalendaris = calendariService.cercaTots();
        for (Calendari cal : lstCalendaris) {
        	// Load the sync token stored from the last execution, if any.
    		String syncToken = cal.getSync_token();
        	Events events = null;
    		try {
	    		if (syncToken == null) {
	    			System.out.println("Performing full sync Calendari: " + cal.getNom());
	    		    // En el Full Sync limitem els Events a un any enrera
	    			java.util.Calendar c = java.util.Calendar.getInstance();
	    			c.add(java.util.Calendar.YEAR, -1);
	    		    Date oneYearAgo = c.getTime();
	    			events = googleCalendarService.events().list(cal.getId())
									    					.setTimeMin(new DateTime(oneYearAgo, TimeZone.getTimeZone("UTC")))
															.execute();    		    
	    		} else {
	    			System.out.println("Performing incremental sync Calendari: " + cal.getNom());
	    			events = googleCalendarService.events().list(cal.getId())
					    										.setSyncToken(syncToken)
					    										.execute();
	    		}
    		
    			List<Event> items = events.getItems();
    			if (items.size() == 0) {
    				System.out.println("No new events to sync.");
    			} else {
    				for (Event event : items) {
    					System.out.println("Sync event: " + event.getSummary());
    					Esdeveniment esd = cercaPerId(event.getId());
    					if (event.getStatus().equals(CANCELLAT)) {
        		        	if (esd != null) 	eliminar(esd);
    					} else if (event.getStatus().equals(COMFIRMAT)) {
	    		        	if (esd == null) {
	    		        		esd = new Esdeveniment(cal, event);
	    		        	} else {
	    		        		esd.update(cal, event);
	    		        	}
	    					desar(esd);
    					}
    				}
    			}
    			syncToken = events.getNextSyncToken();

    			System.out.println("Sync complete.");

    		} catch (GoogleJsonResponseException e) {
    			if (e.getStatusCode() == 410) {
    				// A 410 status code, "Gone", indicates that the sync token is invalid.
    				System.out.println("Invalid sync token, clearing event store and re-syncing.");
    				syncToken = null;
    			} else {
    				throw e;
    			}
    		} finally {
    			// Store the sync token from the last request to be used during the next execution.
    			cal.setSync_token(syncToken);
    			calendariService.desar(cal);		    	  
    		}
        }
	}	

	public Esdeveniment desarSync(Esdeveniment ev) throws IOException, GeneralSecurityException {
		
		if (ev.getCodievent() == null) {
			Event event = crearEvent(ev);
			ev.setId(event.getId());
		} else {
			Event event = updateEvent(ev);
			ev.setId(event.getId());
		}
		esdevenimentRepository.save(ev);
		
		return ev;
	}

	public void eliminarSync(Esdeveniment ev) throws IOException, GeneralSecurityException {
		
		eliminarEvent(ev);

		esdevenimentRepository.delete(ev);
	}
}
