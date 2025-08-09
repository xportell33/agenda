package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.SubTipusProd;
import cat.xavi.repository.SubTipusProdRepository;

@Service
public class SubTipusProdService {

	@Autowired
	SubTipusProdRepository subTipusProdRepository;
	
	
	public List<SubTipusProd> cercaTots() {
		List<SubTipusProd> lstTots;
		
		lstTots  = subTipusProdRepository.cercaTots();
		
		return lstTots;
	}

	public SubTipusProd cercaPerId(Long subTipusProd) {
		
		SubTipusProd oSubTipusProd  = subTipusProdRepository.cercaPerId(subTipusProd);
		
		return oSubTipusProd;
	}

	public List<SubTipusProd> cercaPerTipusProd(Long tipusProd) {
		
		List<SubTipusProd> lstSubTipusProd  = subTipusProdRepository.cercaPerTipusProd(tipusProd);
		
		return lstSubTipusProd;
	}

	public List<SubTipusProd> cercaPerLloc(Long codiLloc) {
		List<SubTipusProd> tipusOps;
		
		tipusOps  = subTipusProdRepository.cercaPerLloc(codiLloc);
		
		return tipusOps;
	}

}
