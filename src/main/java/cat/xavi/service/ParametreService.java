package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.Parametre;
import cat.xavi.repository.ParametreRepository;

@Service
public class ParametreService {

	@Autowired
	ParametreRepository parametreRepository;
	
	
	public List<Parametre> cercaTots() {
		List<Parametre> llista = parametreRepository.cercaTots();
		
		return llista;
	}

	public Parametre cercaPerId(String id) {
		
		Parametre item = parametreRepository.cercaPerId(id);
		
		return item;
	}

	public Parametre desar(Parametre item) {
		
		parametreRepository.save(item);
		
		return item;
	}
}
