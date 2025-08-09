package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.Persona;
import cat.xavi.repository.PersonaRepository;

@Service
public class PersonaService {

	@Autowired
	PersonaRepository personaRepository;
	
	
	public List<Persona> cercaTotesActives() {
		List<Persona> lstPersones = personaRepository.cercaTotesActives();
		
		return lstPersones;
	}

	public Persona cercaPerId(Long codiperso) {
		
		Persona persona  = personaRepository.cercaPerId(codiperso);
		
		return persona;
	}

}
