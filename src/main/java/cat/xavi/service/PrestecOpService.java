package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.DetallOp;
import cat.xavi.model.PrestecOp;
import cat.xavi.repository.PrestecOpRepository;

@Service
public class PrestecOpService {

	@Autowired
	PrestecOpRepository prestecOpRepository;
	
	public PrestecOp cercaPerId(Long codiPrestecOp) {		
		PrestecOp detallOp  = prestecOpRepository.cercaPerId(codiPrestecOp);
		
		return detallOp;
	}
	
	public List<PrestecOp> cercaPerOperacio(Long codiop) {		
		List<PrestecOp> lstDetallsOp  = prestecOpRepository.cercaPerOperacio(codiop);
		
		if (lstDetallsOp.size() == 0) {
			lstDetallsOp = prestecOpRepository.cercaMasterPerOperacio(codiop);
		}

		return lstDetallsOp;
	}
	
	public void desar(PrestecOp detallOp) {		
		prestecOpRepository.save(detallOp);		
	}

	public void eliminar(PrestecOp detallOp) {		
		prestecOpRepository.delete(detallOp);		
	}

}
