package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.EsdevenimentPersona;
import cat.xavi.repository.EsdevenimentPersonaRepository;

@Service
public class EsdevenimentPersonaService {

	@Autowired
	EsdevenimentPersonaRepository esdevenimentPersonaRepository;
	
	public EsdevenimentPersona cercaPerId(Long codipersoevent) {		
		EsdevenimentPersona esdevenimentPersona  = esdevenimentPersonaRepository.cercaPerId(codipersoevent);
		
		return esdevenimentPersona;
	}
	
	public List<EsdevenimentPersona> cercaPerEvent(Long codievent) {		
		List<EsdevenimentPersona> lstPersonesOp  = esdevenimentPersonaRepository.cercaPerEvent(codievent);
		
		return lstPersonesOp;
	}
	
	public void desar(EsdevenimentPersona esdevenimentPersona) {		
		esdevenimentPersonaRepository.save(esdevenimentPersona);		
	}

	public void eliminar(EsdevenimentPersona esdevenimentPersona) {		
		esdevenimentPersonaRepository.delete(esdevenimentPersona);		
	}

}
