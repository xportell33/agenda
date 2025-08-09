package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.FamiliaProd;
import cat.xavi.model.VarietatProd;
import cat.xavi.repository.FamiliaProdRepository;

@Service
public class FamiliaProdService {

	@Autowired
	FamiliaProdRepository familiaProdRepository;
	
	
	public List<FamiliaProd> cercaTots() {
		List<FamiliaProd> lstTots;
		
		lstTots  = familiaProdRepository.cercaTots();
		
		return lstTots;
	}

	public FamiliaProd cercaPerId(Long familiaProd) {
		
		FamiliaProd oFamiliaProd  = familiaProdRepository.cercaPerId(familiaProd);
		
		return oFamiliaProd;
	}

	public List<FamiliaProd> cercaPerLloc(Long codiLloc) {
		List<FamiliaProd> tipusOps;
		
		tipusOps  = familiaProdRepository.cercaPerLloc(codiLloc);
		
		return tipusOps;
	}

	public List<FamiliaProd> cercaPerSubTipusProd(Long subtipusprod) {
		List<FamiliaProd> tipusOps;
		
		tipusOps  = familiaProdRepository.cercaPerSubTipusProd(subtipusprod);
		
		return tipusOps;
	}
	
	public FamiliaProd desar(FamiliaProd familia) {
		familiaProdRepository.save(familia);
		
		return familia;
	}

}
