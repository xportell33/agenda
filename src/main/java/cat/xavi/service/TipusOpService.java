package cat.xavi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.Compte;
import cat.xavi.form.pojo.TipusCompte;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.TipusOp;
import cat.xavi.repository.SubTipusOpRepository;
import cat.xavi.repository.TipusOpRepository;

@Service
public class TipusOpService {

	@Autowired
	TipusOpRepository tipusOpRepository;
	
	@Autowired
	SubTipusOpRepository subTipusOpRepository;
	
	
	public List<TipusOp> cercaTots() {
		List<TipusOp> tipusOps;
		
		tipusOps  = tipusOpRepository.findAll();
		
		return tipusOps;
	}

	public TipusOp cercaPerId(Long tipusop) {
		
		TipusOp oTipusOp  = tipusOpRepository.cercaPerId(tipusop);
		
		return oTipusOp;
	}

	public List<TipusOp> cercaPerMacroOp(Long macroOp) {
		List<TipusOp> lstTipus = new ArrayList<TipusOp>();
		
		lstTipus  = tipusOpRepository.cercaPerMacroOp(macroOp);
		
		return lstTipus;
	}

	public List<TipusOp> cercaTipusOrigens() {
		List<TipusOp> comptesOrigen = new ArrayList<TipusOp>();
		
		comptesOrigen  = tipusOpRepository.cercaTipusOrigens();
		
		return comptesOrigen;
	}

	public List<TipusOp> cercaTipusDestins() {
		List<TipusOp> comptesOrigen = new ArrayList<TipusOp>();
		
		comptesOrigen  = tipusOpRepository.cercaTipusDestins();
		
		return comptesOrigen;
	}

	public List<TipusCompte> cercaTipusComptes() {
		List<TipusCompte> lstTipusComptes = new ArrayList<TipusCompte>();
		List<TipusOp> lstTipusOp  = tipusOpRepository.cercaTipusComptes();
    	Date dataFi = new Date();

		for (TipusOp tipusOp : lstTipusOp) {
			TipusCompte tipusCompte = new TipusCompte(tipusOp);
			List<Compte> lstComptes = new ArrayList<Compte>();
			Double totalTipusCompte = 0.0;
			
			for (SubTipusOp subTipusOp : tipusOp.getSubTipusOps()) {
				Compte compte = new Compte(subTipusOp);
				BigDecimal saldoOrigen = subTipusOpRepository.cercaSaldoCompteOrigenPerDataFi(subTipusOp.getSubtipusop(), dataFi);
				BigDecimal saldoDesti = subTipusOpRepository.cercaSaldoCompteDestiPerDataFi(subTipusOp.getSubtipusop(), dataFi);
				Double saldoTotal = saldoOrigen.subtract(saldoDesti).doubleValue();
				compte.setTotal(saldoTotal);

				totalTipusCompte += saldoTotal;
				lstComptes.add(compte);
			}

			tipusCompte.setLstComptes(lstComptes);
			tipusCompte.setTotal(totalTipusCompte);
			
			lstTipusComptes.add(tipusCompte);
		}
		
		return lstTipusComptes;
	}

	public List<TipusOp> cercaTipusFixes() {
		List<TipusOp> tipusFixes = new ArrayList<TipusOp>();
		
		tipusFixes  = tipusOpRepository.cercaTipusFixes();
		
		return tipusFixes;
	}

}
