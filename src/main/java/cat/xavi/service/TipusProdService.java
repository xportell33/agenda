package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.TipusProd;
import cat.xavi.repository.TipusProdRepository;

@Service
public class TipusProdService {

	@Autowired
	TipusProdRepository tipusProdRepository;
	
	
	public List<TipusProd> cercaTots() {
		List<TipusProd> tipusOps;
		
		tipusOps  = tipusProdRepository.cercaTots();
		
		return tipusOps;
	}

	public TipusProd cercaPerId(Long tipusProd) {
		
		TipusProd oTipusProd  = tipusProdRepository.cercaPerId(tipusProd);
		
		return oTipusProd;
	}

	public List<TipusProd> cercaPerLloc(Long codiLloc) {
		List<TipusProd> tipusOps;
		
		tipusOps  = tipusProdRepository.cercaPerLloc(codiLloc);
		
		return tipusOps;
	}

}
