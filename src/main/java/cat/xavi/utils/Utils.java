package cat.xavi.utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.google.api.client.auth.oauth2.Credential;
//import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.CalendarScopes;
import com.google.api.services.people.v1.PeopleService;

import cat.xavi.form.pojo.ItemList;

@Service
public class Utils {
	
    private static final String APPLICATION_NAME = "Google Calendar API Java Quickstart";
    private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();
    private static final String TOKENS_DIRECTORY_PATH = "tokens";

    /**
     * Global instance of the scopes required by this quickstart.
     * If modifying these scopes, delete your previously saved tokens/ folder.
     */
    private static final List<String> SCOPES = Collections.singletonList(CalendarScopes.CALENDAR + " https://www.googleapis.com/auth/contacts");
    private static final String CREDENTIALS_FILE_PATH = "/credentials.json";
    
    
	public List<ItemList> getItemsFromObjects(List<Object[]> lstObjs) {
		List<ItemList> lstItems =  new ArrayList<ItemList> ();
		
		for (Object[] e : lstObjs) {
			String nomAtribut = e[1].toString();
			String valorAtribut = e[0].toString();
			ItemList item = new ItemList();
			item.setText(nomAtribut);
			item.setValor(valorAtribut);
			
			lstItems.add(item);
		}
		return lstItems;
	}
	
	public String getMesCatalà(Integer mes) {
    	String shortMonth = new DateFormatSymbols().getMonths()[mes-1];
    	
    	if (mes == 4 || mes == 8 || mes == 10) {
    		shortMonth = shortMonth.substring(2, shortMonth.length());
    	} else {
    		shortMonth = shortMonth.substring(3, shortMonth.length());
    	}
    			
    	return (shortMonth);
		
	}

	public enum TipusDetallEnum {
		LABEL("Label"),
		FIX("Fix"),
		PRESTEC("Prestec"),
		SALDO("Saldo"),
		GASOIL("Gasoil"),
		VIATGE("Viatge");

		private String tipus;	
		
		private TipusDetallEnum(String tipus){
			this.tipus = tipus;
		}
		
		public String getTipus(){
			return tipus;
		}
	}

	public Calendar googleCalendarService() throws IOException, GeneralSecurityException {
        // Build a new authorized API client service.
        final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
        Calendar service = new Calendar.Builder(HTTP_TRANSPORT, JSON_FACTORY, getCredentials(HTTP_TRANSPORT))
						                .setApplicationName(APPLICATION_NAME)
						                .build();
        
        return service;
	}
	
	public PeopleService googlePeopleService() throws IOException, GeneralSecurityException {
		  
        final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
//		HttpTransport httpTransport = new NetHttpTransport();
		  
		PeopleService peopleService =
				new PeopleService.Builder(HTTP_TRANSPORT, JSON_FACTORY, getCredentials(HTTP_TRANSPORT)).build();		  
		  
		return peopleService;
	}
//		    HttpTransport httpTransport = new NetHttpTransport();
//		    JacksonFactory jsonFactory = new JacksonFactory();
//
//		    // Go to the Google API Console, open your application's
//		    // credentials page, and copy the client ID and client secret.
//		    // Then paste them into the following code.
//		    String clientId = "YOUR_CLIENT_ID";
//		    String clientSecret = "YOUR_CLIENT_SECRET";
//
//		    // Or your redirect URL for web based applications.
//		    String redirectUrl = "urn:ietf:wg:oauth:2.0:oob";
//		    String scope = "https://www.googleapis.com/auth/contacts.readonly";
//
//		    // Step 1: Authorize -->
//		    String authorizationUrl =
//		        new GoogleBrowserClientRequestUrl(clientId, redirectUrl, Arrays.asList(scope)).build();
//
//		    // Point or redirect your user to the authorizationUrl.
//		    System.out.println("Go to the following link in your browser:");
//		    System.out.println(authorizationUrl);
//
//		    // Read the authorization code from the standard input stream.
//		    BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
//		    System.out.println("What is the authorization code?");
//		    String code = in.readLine();
//		    // End of Step 1 <--
//
//		    // Step 2: Exchange -->
//		    GoogleTokenResponse tokenResponse =
//		        new GoogleAuthorizationCodeTokenRequest(
//		            httpTransport, jsonFactory, clientId, clientSecret, code, redirectUrl)
//		        .execute();
//		    // End of Step 2 <--
//
//		    GoogleCredential credential = new GoogleCredential.Builder()
//		        .setTransport(httpTransport)
//		        .setJsonFactory(jsonFactory)
//		        .setClientSecrets(clientId, clientSecret)
//		        .build()
//		        .setFromTokenResponse(tokenResponse);
//
//		    PeopleService peopleService =
//		        new PeopleService.Builder(httpTransport, jsonFactory, credential).build();
	
    /**
     * Creates an authorized Credential object.
     * @param HTTP_TRANSPORT The network HTTP Transport.
     * @return An authorized Credential object.
     * @throws IOException If the credentials.json file cannot be found.
     */
    private static Credential getCredentials(final NetHttpTransport HTTP_TRANSPORT) throws IOException {
        // Load client secrets.
        InputStream in = Utils.class.getResourceAsStream(CREDENTIALS_FILE_PATH);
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
