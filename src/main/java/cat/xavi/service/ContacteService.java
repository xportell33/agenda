package cat.xavi.service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.api.services.people.v1.PeopleService;
import com.google.api.services.people.v1.model.Address;
import com.google.api.services.people.v1.model.Birthday;
import com.google.api.services.people.v1.model.ContactGroup;
import com.google.api.services.people.v1.model.ListConnectionsResponse;
import com.google.api.services.people.v1.model.ListContactGroupsResponse;
import com.google.api.services.people.v1.model.Membership;
import com.google.api.services.people.v1.model.Person;
import com.google.api.services.people.v1.model.PhoneNumber;
import com.google.api.services.people.v1.model.Url;

import cat.xavi.model.Contacte;
import cat.xavi.model.ContacteGrup;
import cat.xavi.model.Parametre;
import cat.xavi.repository.ContacteGrupRepository;
import cat.xavi.repository.ContacteRepository;
import cat.xavi.utils.Utils;

@Service
public class ContacteService {
    private static final String PEOPLE_SYNC_TOKEN = "peopleSyncToken";
    private static final String GROUP_SYNC_TOKEN = "peopleGroupSyncToken";

	@Autowired
	private ParametreService parametreService;	

	@Autowired
	private Utils utils;	
    
	@Autowired
	ContacteRepository contacteRepository;
	
	@Autowired
	ContacteGrupRepository contacteGrupRepository;

//	@Autowired
//	ContacteGrupMembreRepository contacteGrupMembreRepository;
	
	public List<Contacte> cercaTots() {
		List<Contacte> contactes = contacteRepository.cercaTots();
		
		return contactes;
	}

	public List<ContacteGrup> cercaGrupsTots() {
		List<ContacteGrup> contactesGrups = contacteGrupRepository.cercaTots();
		
		return contactesGrups;
	}

	public Contacte cercaPerCodi(Long codiContacte) {
		
		Contacte cont = contacteRepository.cercaPerCodi(codiContacte);
		
		return cont;
	}

	public Contacte cercaPerResourceName(String resourceName) {
		
		Contacte cont = contacteRepository.cercaPerResourceName(resourceName);
		
		return cont;
	}

	public ContacteGrup cercaGrupPerResourceName(String resourceName) {
		
		ContacteGrup grup = contacteGrupRepository.cercaPerResourceName(resourceName);
		
		return grup;
	}

	public Contacte desar(Contacte cont) {		
		contacteRepository.save(cont);
		
		return cont;
	}
	
	public ContacteGrup desarGrup(ContacteGrup grup) {		
		contacteGrupRepository.save(grup);
		
		return grup;
	}
	
	public void sincronitzarTots() throws IOException, GeneralSecurityException {
		PeopleService googlePeopleService = utils.googlePeopleService();
		ListConnectionsResponse response = null;
		
        Parametre parametrePeopleSyncToken = parametreService.cercaPerId(PEOPLE_SYNC_TOKEN);
		String peopleSyncToken = parametrePeopleSyncToken.getValor();
		if (peopleSyncToken == null) {
			System.out.println("Performing full People sync.");
			response = googlePeopleService.people().connections().list("people/me")
				    .setPersonFields("names,nicknames,addresses,emailAddresses,birthdays,urls,photos,memberships")
				    .setPageSize(2000)
				    .execute();
		} else {
			System.out.println("Performing incremental sync.");
			response = googlePeopleService.people().connections().list("people/me")
				    .setPersonFields("names,nicknames,addresses,emailAddresses,birthdays,urls,photos,memberships")
				    .setPageSize(2000)
					.setSyncToken(peopleSyncToken)
				    .execute();
		}

		List<Person> lstPersons = response.getConnections();
		System.out.println("Retorna " + response.getTotalItems() + " persons");

		if (lstPersons != null) {
			for (Person person : lstPersons) {
				Contacte contacte = cercaPerResourceName(person.getResourceName());
				if (contacte == null) {
					// NOU Contacte
					System.out.println("NOU Contacte (ResourceName: " + person.getResourceName() + ")");
					contacte = new Contacte(person);
				} else {
					System.out.println("UPDATE Contacte (ResourceName: " + person.getResourceName() + ")");
					contacte.update(person);
				}
				
				List<Membership> lstGroups = person.getMemberships();
				if (lstGroups != null) {
					for (Membership mem : lstGroups) {
//						ContacteGrupMembre contacteGrupMembre = new ContacteGrupMembre(mem.getContactGroupMembership().getContactGroupResourceName(),
//																					   contacte.getCodicontacte());
						ContacteGrup contacteGrup = contacteGrupRepository.cercaPerResourceName(mem.getContactGroupMembership().getContactGroupResourceName());
						if (!contacte.getGrups().contains(contacteGrup)) {
							contacte.getGrups().add(contacteGrup);
//							System.out.println("Afegim Contacte al Gruo: " + mem.getContactGroupMembership().getContactGroupId());
//							contacteGrupMembreRepository.save(contacteGrupMembre);
						}
					}
				}

				desar(contacte);
				
				List<Address> lstAddress = person.getAddresses();
				if (lstAddress != null) {
					for (Address adr : lstAddress) {
						if (adr.getMetadata().getSource().getType().equals("CONTACT")) {
							System.out.println("StreetAddress: " + adr.getStreetAddress());
							System.out.println("ExtendedAddress: " + adr.getExtendedAddress());
							System.out.println("City: " + adr.getCity());
							System.out.println("Region: " + adr.getRegion());
							System.out.println("PostalCode: " + adr.getPostalCode());
							System.out.println("Country: " + adr.getCity());
						}
					}
				}
				List<PhoneNumber> lstPhones = person.getPhoneNumbers();
				if (lstPhones != null) {
					for (PhoneNumber tel : lstPhones) {
						if (tel.getMetadata().getSource().getType().equals("CONTACT")) {
							System.out.println("Type: " + tel.getType());
							System.out.println("Value: " + tel.getValue());
						}
					}
				}
				List<Url> lstUrls = person.getUrls();
				if (lstUrls != null) {
					for (Url url : lstUrls) {
						if (url.getMetadata().getSource().getType().equals("CONTACT")) {
							System.out.println("Type: " + url.getType());
							System.out.println("Value: " + url.getValue());
						}
					}
				}
				List<Birthday> lstBirthdate = person.getBirthdays();
				if (lstBirthdate != null) {
					for (Birthday bd : lstBirthdate) {
						if (bd.getMetadata().getSource().getType().equals("CONTACT")) {
							System.out.println("Aniversari: " + bd.getDate());
						}
					}
				}
			}
		}
		peopleSyncToken = response.getNextSyncToken();
		// Store the sync token from the last request to be used during the next execution.
		parametrePeopleSyncToken.setValor(peopleSyncToken);
		parametreService.desar(parametrePeopleSyncToken);
	}	

	public void sincronitzarGrups() throws IOException, GeneralSecurityException {
		PeopleService googlePeopleService = utils.googlePeopleService();
		ListContactGroupsResponse response = null;
		
        Parametre parametreGroupSyncToken = parametreService.cercaPerId(GROUP_SYNC_TOKEN);
		String peopleGroupSyncToken = parametreGroupSyncToken.getValor();
		if (peopleGroupSyncToken == null) {
			System.out.println("Performing full Contact Group sync.");
			response = googlePeopleService.contactGroups().list().setPageSize(500)
				    .execute();
		} else {
			System.out.println("Performing incremental sync.");
			response = googlePeopleService.contactGroups().list().setPageSize(500)
					.setSyncToken(peopleGroupSyncToken)
				    .execute();
		}
		
		List<ContactGroup> lstGroups = response.getContactGroups();
		System.out.println("Retorna " + response.getTotalItems() + " groups");

		if (lstGroups != null) {
			for (ContactGroup group : lstGroups) {
				ContacteGrup grup = cercaGrupPerResourceName(group.getResourceName());
				if (grup == null) {
					// NOU Contacte
					System.out.println("NOU Grup (ResourceName: " + group.getResourceName() + ")");
					grup = new ContacteGrup(group);
				} else {
					System.out.println("UPDATE Grup (ResourceName: " + group.getResourceName() + ")");
					grup.update(group);
				}
				
				desarGrup(grup);
			}
		}
		
		peopleGroupSyncToken = response.getNextSyncToken();
		// Store the sync token from the last request to be used during the next execution.
		parametreGroupSyncToken.setValor(peopleGroupSyncToken);
		parametreService.desar(parametreGroupSyncToken);
	}
}
