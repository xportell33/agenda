package cat.xavi.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.Compte;
import cat.xavi.model.SubTipusOp;
import cat.xavi.model.TipusOp;
import cat.xavi.repository.SubTipusOpRepository;

@Service
@Slf4j
public class SubTipusOpService {

	@Autowired
	SubTipusOpRepository subTipusOpRepository;
	
	
	public List<SubTipusOp> cercaTots() {
		List<SubTipusOp> subTipusOps;
		
		subTipusOps  = subTipusOpRepository.findAll();
		
		return subTipusOps;
	}

	public SubTipusOp cercaPerId(Long id) {
		SubTipusOp subTipusOp = subTipusOpRepository.cercaPerId(id);
				
		return subTipusOp;
	}

	public List<SubTipusOp> cercaPerTipusOp(Long tipusOp) {
		List<SubTipusOp> lstSubTipus = new ArrayList<SubTipusOp>();
		
		lstSubTipus  = subTipusOpRepository.cercaPerTipusOp(tipusOp);
		
		return lstSubTipus;
	}

	public List<SubTipusOp> cercaComptesOrigen() {
		List<SubTipusOp> comptesOrigen = new ArrayList<SubTipusOp>();
		
		comptesOrigen  = subTipusOpRepository.cercaComptesOrigen();
		
		return comptesOrigen;
	}

	public List<SubTipusOp> cercaDestinsPerTipusOp(Long tipusOp) {
		List<SubTipusOp> destins = new ArrayList<SubTipusOp>();
		
		destins  = subTipusOpRepository.cercaDestinsPerTipusOp(tipusOp);
		
		return destins;
	}
	
	public List<Compte> cercaComptesPerDataFi(Date dataFi, Boolean bActius) {
		List<Compte> comptes = new ArrayList<Compte>();
		List<SubTipusOp> subTipusOps;
		
		if (bActius) 	subTipusOps  = subTipusOpRepository.cercaComptesActius();
		else 			subTipusOps  = subTipusOpRepository.cercaComptes();
		
		for (SubTipusOp subTipusOp : subTipusOps) {
			BigDecimal saldoOrigen = subTipusOpRepository.cercaSaldoCompteOrigenPerDataFi(subTipusOp.getSubtipusop(), dataFi);
			BigDecimal saldoDesti = subTipusOpRepository.cercaSaldoCompteDestiPerDataFi(subTipusOp.getSubtipusop(), dataFi);
			log.info("cercaComptesPerDataFi - Tractem compte: (" + subTipusOp.getSubtipusop() + ")" + subTipusOp.getDescrip() + 
					" " + saldoOrigen + " - " + saldoDesti + " = " + saldoOrigen.subtract(saldoDesti));
			Double totalCompte = saldoOrigen.subtract(saldoDesti).doubleValue();
			
			if (totalCompte != 0.0 || bActius) {
				BigDecimal saldoEurosOrigen = subTipusOpRepository.cercaSaldoEurosCompteOrigenPerDataFi(subTipusOp.getSubtipusop(), dataFi);
				BigDecimal saldoEurosDesti = subTipusOpRepository.cercaSaldoEurosCompteDestiPerDataFi(subTipusOp.getSubtipusop(), dataFi);
				log.info("cercaComptesPerDataFi -   Euros compte: (" + subTipusOp.getSubtipusop() + ")" + subTipusOp.getDescrip() + 
						" " + saldoEurosOrigen + " - " + saldoEurosDesti + " = " + saldoEurosOrigen.subtract(saldoEurosDesti));
				Double totalEurosCompte = saldoEurosOrigen.subtract(saldoEurosDesti).doubleValue();
				Compte compte = new Compte(subTipusOp);
				compte.setTotal(totalCompte);
				compte.setTotalEuros(totalEurosCompte);
				
				comptes.add(compte);				
			}
			
		}
		
		return comptes;
	}

	public List<Compte> cercaComptesPerDates(Date dataInici, Date dataFi) {
		List<Compte> comptes = new ArrayList<Compte>();
		List<SubTipusOp> subTipusOps = subTipusOpRepository.cercaComptes();
		
		for (SubTipusOp subTipusOp : subTipusOps) {
			BigDecimal saldoOrigen = subTipusOpRepository.cercaSaldoCompteOrigenPerDataFi(subTipusOp.getSubtipusop(), dataFi);
			BigDecimal saldoDesti = subTipusOpRepository.cercaSaldoCompteDestiPerDataFi(subTipusOp.getSubtipusop(), dataFi);
			BigDecimal saldo = saldoOrigen.subtract(saldoDesti).setScale(2, RoundingMode.HALF_UP);
			log.info("cercaComptesPerDataFi - Tractem compte: (" + subTipusOp.getSubtipusop() + ")" + subTipusOp.getDescrip() + 
					" " + saldoOrigen + " - " + saldoDesti + " = " + saldo);
			Double totalCompte = saldo.doubleValue();
			
			Long countOperacionsPerDates = subTipusOpRepository.cercaCountOperacionsPerDates(subTipusOp.getSubtipusop(), dataInici, dataFi);
			
			if (totalCompte != 0.0 || countOperacionsPerDates > 0 || subTipusOp.getEstat().equals('A')) {
				BigDecimal saldoEurosOrigen = subTipusOpRepository.cercaSaldoEurosCompteOrigenPerDataFi(subTipusOp.getSubtipusop(), dataFi);
				BigDecimal saldoEurosDesti = subTipusOpRepository.cercaSaldoEurosCompteDestiPerDataFi(subTipusOp.getSubtipusop(), dataFi);
				BigDecimal saldoEuros = saldoEurosOrigen.subtract(saldoEurosDesti).setScale(2, RoundingMode.HALF_UP);
				log.info("cercaComptesPerDataFi -   Euros compte: (" + subTipusOp.getSubtipusop() + ")" + subTipusOp.getDescrip() + 
						" " + saldoEurosOrigen + " - " + saldoEurosDesti + " = " + saldoEuros);
				Double totalEurosCompte = saldoEuros.doubleValue();
				Compte compte = new Compte(subTipusOp);
				compte.setTotal(totalCompte);
				compte.setTotalEuros(totalEurosCompte);
				
				comptes.add(compte);				
			}
			
		}
		
		return comptes;
	}

	public Double cercaSaldoPerDia(Date dataIni, Long idCompte) {
		
		// Restem un dia perquè el càlcul també compta el dia passat
		Calendar c = Calendar.getInstance();
		c.setTime(dataIni);
		c.add(Calendar.DATE, -1);  // number of days to add
		Date dataFi = c.getTime();
		BigDecimal saldoOri = subTipusOpRepository.cercaSaldoCompteOrigenPerDataFi(idCompte, dataFi);
		BigDecimal saldoDesti = subTipusOpRepository.cercaSaldoCompteDestiPerDataFi(idCompte, dataFi);
		Double saldo = saldoOri.subtract(saldoDesti).doubleValue();
		log.info("cercaSaldoPerDia - Saldo Origen: " + saldoOri + " - Saldo Destí: " + saldoDesti + " = " + saldo);	
		
		return saldo;
	}
	
//	public void update(Convocatoria convocatoria) {
//		log.info("update - idConv:" + convocatoria.getIdConvocatoria() );
//		convocatoriaRepository.save(convocatoria);
//		log.info("update - Retornem de convocatoriaRepository.save()");		
//	}
//
//	@Override
//	public void delete(long idConv) {
//		log.info("delete - idConv:" + idConv);
//		Convocatoria convocatoria = convocatoriaRepository.findPerId(idConv);
//
//		if (convocatoria != null) {
//			log.info("delete - Cridem convocatoriaRepository.delete()");		
//			convocatoriaRepository.delete(convocatoria);
//		}
//		log.info("delete - Retornem de convocatoriaRepository.delete()");		
//	}
}
