package cat.xavi.service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.CalendarList;
import com.google.api.services.calendar.model.CalendarListEntry;

import cat.xavi.model.Calendari;
import cat.xavi.model.Parametre;
import cat.xavi.repository.CalendariRepository;
import cat.xavi.utils.Utils;

@Service
public class CalendariService {
    private static final String CAL_SYNC_TOKEN = "calendarSyncToken";

	@Autowired
	private ParametreService parametreService;	
    
	@Autowired
	private Utils utils;	
    
	@Autowired
	CalendariRepository calendariRepository;
	
	
	public List<Calendari> cercaTots() {
		List<Calendari> llista = calendariRepository.cercaTots();
		
		return llista;
	}

	public List<Calendari> cercaPropis() {
		List<Calendari> llista = calendariRepository.cercaPropis();
		
		return llista;
	}

	public Calendari cercaPerCodi(Integer codi) {
		
		Calendari cal = calendariRepository.cercaPerCodi(codi);
		
		return cal;
	}

	public Calendari cercaPerId(String id) {
		
		Calendari cal = calendariRepository.cercaPerId(id);
		
		return cal;
	}

	public Calendari desar(Calendari cal) {
		
		calendariRepository.save(cal);
		
		return cal;
	}
	
	public void sincronitzarTots() throws IOException, GeneralSecurityException {
        Calendar googleCalendarService = utils.googleCalendarService();
        CalendarList calendarList = null;
        
        Parametre parametreCalSyncToken = parametreService.cercaPerId(CAL_SYNC_TOKEN);
		String calendarSyncToken = parametreCalSyncToken.getValor();
		if (calendarSyncToken == null) {
			System.out.println("Performing full Calendar sync.");
			calendarList = googleCalendarService.calendarList().list()
										.execute();
		} else {
			System.out.println("Performing incremental sync.");
			calendarList = googleCalendarService.calendarList().list()
					.setSyncToken(calendarSyncToken)
					.execute();
		}

        List<CalendarListEntry> itemsCal = calendarList.getItems();
        for (CalendarListEntry calendar : itemsCal) {
        	System.out.println("Sincronitzem calendari " + calendar.getId() + ": " + calendar.getSummary());
        	Calendari cal = cercaPerId(calendar.getId());
        	if (cal == null) {
    			cal = new Calendari(calendar);
        	} else {
        		cal.update(calendar);
        	}
			desar(cal);
        }
        
		System.out.println("Calendar Sync complete.");
		
		calendarSyncToken = calendarList.getNextSyncToken();
		// Store the sync token from the last request to be used during the next execution.
		parametreCalSyncToken.setValor(calendarSyncToken);
		parametreService.desar(parametreCalSyncToken);	
	}
	
}
