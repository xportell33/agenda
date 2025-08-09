package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.Tipus;
import cat.xavi.repository.TipusRepository;

@Service
public class TipusService {

	@Autowired
	TipusRepository tipusRepository;
	
	
	public List<Tipus> cercaTots() {
		List<Tipus> tipus = tipusRepository.cercaTots();
		
		return tipus;
	}

	public List<Tipus> cercaTotsActius() {
		List<Tipus> tipus = tipusRepository.cercaTotsActius();
		
		return tipus;
	}

	public Tipus cercaPerId(String tipus) {
		
		Tipus oTipus  = tipusRepository.cercaPerId(tipus);
		
		return oTipus;
	}

}
