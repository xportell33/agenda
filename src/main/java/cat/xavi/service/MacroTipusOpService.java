package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.MacroTipusOp;
import cat.xavi.repository.MacroTipusOpRepository;

@Service
public class MacroTipusOpService {

	@Autowired
	MacroTipusOpRepository macroTipusOpRepository;
	

	public List<MacroTipusOp> cercaTots() {
		List<MacroTipusOp> macroTipusOps;
		
		macroTipusOps  = macroTipusOpRepository.findAll();
		
		return macroTipusOps;
	}

	public List<MacroTipusOp> cercaTotsActius() {
		List<MacroTipusOp> macroTipusOps;
		
		macroTipusOps  = macroTipusOpRepository.cercaTotsActius();
		
		return macroTipusOps;
	}

	public MacroTipusOp cercaPerId(Long codiMacro) {
		
		MacroTipusOp macroTipusOp  = macroTipusOpRepository.cercaPerId(codiMacro);
		
		return macroTipusOp;
	}

}
