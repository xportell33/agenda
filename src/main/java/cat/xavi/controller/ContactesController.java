package cat.xavi.controller;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import cat.xavi.form.ContactesForm;
import cat.xavi.model.Contacte;
import cat.xavi.model.ContacteGrup;
import cat.xavi.service.ContacteService;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping(value = "/contactes")
@Slf4j
public class ContactesController {
    private static final String CONTACTES_FORM = "contactesForm";
    private static final String MAIN_VIEW = "contactes/contactesMain";

	@Autowired
	private ContacteService contacteService;	


	@GetMapping()
	public final ModelAndView inici(Model model) throws IOException, GeneralSecurityException {
		contacteService.sincronitzarGrups();
		contacteService.sincronitzarTots();
		
        List<ContacteGrup> lstContactesGrups = contacteService.cercaGrupsTots();
        List<Contacte> lstContactes = contacteService.cercaTots();
        
        ContactesForm contactesForm = new ContactesForm();
		
        contactesForm.setAccio("inici");
        contactesForm.setLstContactesGrups(lstContactesGrups);
        contactesForm.setLstContactes(lstContactes);

		model.addAttribute(CONTACTES_FORM, contactesForm);
		
		return new ModelAndView(MAIN_VIEW);
    }	

}
