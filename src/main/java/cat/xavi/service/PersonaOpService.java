package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.PersonaOp;
import cat.xavi.repository.PersonaOpRepository;

@Service
public class PersonaOpService {

	@Autowired
	PersonaOpRepository personaOpRepository;
	
	public PersonaOp cercaPerId(Long codipersoop) {		
		PersonaOp personaOp  = personaOpRepository.cercaPerId(codipersoop);
		
		return personaOp;
	}
	
	public List<PersonaOp> cercaPerOperacio(Long codiop) {		
		List<PersonaOp> lstPersonesOp  = personaOpRepository.cercaPerOperacio(codiop);
		
		return lstPersonesOp;
	}
	
	public void desar(PersonaOp personaOp) {		
		personaOpRepository.save(personaOp);		
	}

	public void eliminar(PersonaOp personaOp) {		
		personaOpRepository.delete(personaOp);		
	}

}
