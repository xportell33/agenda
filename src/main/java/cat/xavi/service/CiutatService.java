package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.Ciutat;
import cat.xavi.repository.CiutatRepository;

@Service
public class CiutatService {

	@Autowired
	CiutatRepository ciutatRepository;
	
	
	public List<Ciutat> cercaTotes() {
		List<Ciutat> ciutats = ciutatRepository.cercaTotes();
		
		return ciutats;
	}

}
