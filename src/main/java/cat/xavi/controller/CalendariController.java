package cat.xavi.controller;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.CalendarScopes;
import com.google.api.services.calendar.model.CalendarList;
import com.google.api.services.calendar.model.CalendarListEntry;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.Events;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.model.Calendari;
import cat.xavi.model.Esdeveniment;
import cat.xavi.model.Parametre;
import cat.xavi.service.CalendariService;
import cat.xavi.service.EsdevenimentService;
import cat.xavi.service.ParametreService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/calendari")
@Slf4j
public class CalendariController {
    private static final String APPLICATION_NAME = "Google Calendar API Java Quickstart";
    private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();
    private static final String TOKENS_DIRECTORY_PATH = "tokens";
    private static final String CAL_SYNC_TOKEN = "calendarSyncToken";

    /**
     * Global instance of the scopes required by this quickstart.
     * If modifying these scopes, delete your previously saved tokens/ folder.
     */
    private static final List<String> SCOPES = Collections.singletonList(CalendarScopes.CALENDAR);
    private static final String CREDENTIALS_FILE_PATH = "/credentials.json";

	@Autowired
	private CalendariService calendariService;	

	@Autowired
	private EsdevenimentService esdevenimentService;	

	@Autowired
	private ParametreService parametreService;	


	@RequestMapping(method = RequestMethod.GET)
	public final void inici(Model model) throws IOException, GeneralSecurityException {
		// Build a new authorized API client service.
		final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
		Calendar service = new Calendar.Builder(HTTP_TRANSPORT, JSON_FACTORY, getCredentials(HTTP_TRANSPORT))
						                .setApplicationName(APPLICATION_NAME)
						                .build();

        // Obtenim la llista de calendaris
        CalendarList calendarList = service.calendarList().list()
        										.execute();
        List<CalendarListEntry> itemsCal = calendarList.getItems();

        // Mirem que existeixin tots els calendaris
        for (CalendarListEntry calendarListEntry : itemsCal) {
        	System.out.println(calendarListEntry.getId() + ": " + calendarListEntry.getSummary());
        }

        // List the next 10 events from the primary calendar.
        DateTime now = new DateTime(System.currentTimeMillis());
        Events events = service.events().list("xportell@gmail.com")
					                .setMaxResults(10)
					                .setTimeMin(now)
					                .setOrderBy("startTime")
					                .setSingleEvents(true)
					                .execute();
        List<Event> items = events.getItems();
        if (items.isEmpty()) {
            System.out.println("No upcoming events found.");
        } else {
            System.out.println("Upcoming events");
            for (Event event : items) {
                DateTime start = event.getStart().getDateTime();
                if (start == null) {
                    start = event.getStart().getDate();
                }
                System.out.printf("%s (%s)\n", event.getSummary(), start);
            }
        }		
	}
	
	@RequestMapping(value = "sync", method = RequestMethod.GET)
	private ModelAndView sinc() throws IOException, GeneralSecurityException {
        // Build a new authorized API client service.
        final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
        Calendar service = new Calendar.Builder(HTTP_TRANSPORT, JSON_FACTORY, getCredentials(HTTP_TRANSPORT))
						                .setApplicationName(APPLICATION_NAME)
						                .build();
        CalendarList calendarList = null;
        
        Parametre parametreCalSyncToken = parametreService.cercaPerId(CAL_SYNC_TOKEN);
		String calendarSyncToken = parametreCalSyncToken.getValor();
		if (calendarSyncToken == null) {
			System.out.println("Performing full Calendar sync.");
			calendarList = service.calendarList().list()
										.execute();
		} else {
			System.out.println("Performing incremental sync.");
			calendarList = service.calendarList().list()
					.setSyncToken(calendarSyncToken)
					.execute();
		}

        List<CalendarListEntry> itemsCal = calendarList.getItems();
        for (CalendarListEntry calendar : itemsCal) {
        	System.out.println("Sincronitzem calendari " + calendar.getId() + ": " + calendar.getSummary());
        	Calendari cal = calendariService.cercaPerId(calendar.getId());
        	if (cal == null) {
    			cal = new Calendari(calendar);
        	} else {
        		cal.update(calendar);
        	}
			calendariService.desar(cal);
        }
        
		System.out.println("Calendar Sync complete.");
		
		calendarSyncToken = calendarList.getNextSyncToken();
		// Store the sync token from the last request to be used during the next execution.
		parametreCalSyncToken.setValor(calendarSyncToken);
		parametreService.desar(parametreCalSyncToken);	
        
        List<Calendari> lstCalendaris = calendariService.cercaTots();
        for (Calendari cal : lstCalendaris) {
        	// Load the sync token stored from the last execution, if any.
    		String syncToken = cal.getSync_token();
        	Events events = null;
    		try {
	    		if (syncToken == null) {
	    			System.out.println("Performing full sync.");
	    		    // En el Full Sync limitem els Events a un any enrera
	    			java.util.Calendar c = java.util.Calendar.getInstance();
	    			c.add(java.util.Calendar.YEAR, -1);
	    		    Date oneYearAgo = c.getTime();
	    			events = service.events().list(cal.getId())
	    					.setTimeMin(new DateTime(oneYearAgo, TimeZone.getTimeZone("UTC")))
							.execute();    		    
	    		} else {
	    			System.out.println("Performing incremental sync.");
	    			events = service.events().list(cal.getId())
	    										.setSyncToken(syncToken)
	    										.execute();
	    		}
    		
    			List<Event> items = events.getItems();
    			if (items.size() == 0) {
    				System.out.println("No new events to sync.");
    			} else {
    				for (Event event : items) {
    					System.out.println("Sync event: " + event.getSummary());
    					Esdeveniment esd = esdevenimentService.cercaPerId(event.getId());
    		        	if (esd == null) {
    		        		esd = new Esdeveniment(cal, event);
    		        	} else {
    		        		esd.update(cal, event);
    		        	}
    					esdevenimentService.desar(esd);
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
        
		return new ModelAndView("home");
	}
	
    /**
     * Creates an authorized Credential object.
     * @param HTTP_TRANSPORT The network HTTP Transport.
     * @return An authorized Credential object.
     * @throws IOException If the credentials.json file cannot be found.
     */
    private static Credential getCredentials(final NetHttpTransport HTTP_TRANSPORT) throws IOException {
        // Load client secrets.
        InputStream in = CalendariController.class.getResourceAsStream(CREDENTIALS_FILE_PATH);
        if (in == null) {
            throw new FileNotFoundException("Resource not found: " + CREDENTIALS_FILE_PATH);
        }
        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));

        // Build flow and trigger user authorization request.
        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
                HTTP_TRANSPORT, JSON_FACTORY, clientSecrets, SCOPES)
                .setDataStoreFactory(new FileDataStoreFactory(new java.io.File(TOKENS_DIRECTORY_PATH)))
                .setAccessType("offline")
                .build();
        LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build();
//        return new AuthorizationCodeInstalledApp(flow, receiver).authorize("user");
        return null;
    }	

}
