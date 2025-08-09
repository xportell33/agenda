package cat.xavi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.Ciutat;
import cat.xavi.model.Lloc;
import cat.xavi.repository.LlocRepository;
import cat.xavi.repository.OperacioRepository;
import cat.xavi.utils.Utils;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LlocService {

	@Autowired
	LlocRepository llocRepository;

	@Autowired
	OperacioRepository operacioRepository;
	
	@Autowired
	Utils utils;
	
	
	public List<Lloc> cercaTots() {
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		
		lstLlocs  = llocRepository.findAll();
		
		return lstLlocs;
	}

	public List<Lloc> cercaTotsOrderByTipus() {
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		
		lstLlocs  = llocRepository.cercaTotsOrderByTipus();
		
		return lstLlocs;
	}

	public List<Lloc> cercaTotsOrderByCiutat() {
		List<Lloc> lstLlocs = new ArrayList<Lloc>();
		
		lstLlocs  = llocRepository.cercaTotsOrderByCiutat();
		
		return lstLlocs;
	}

	public Lloc cercaPerId(Long id) {
		Lloc lloc = llocRepository.cercaPerId(id);
				
		return lloc;
	}

	public Lloc cercaPerNom(String nom) {
		return llocRepository.cercaPerNom(nom);
	}

	public List<Lloc> cercaPerTipusLloc(String tipusLloc) {
		List<Lloc> lstLlocs = new ArrayList<Lloc>();;
		
		lstLlocs  = llocRepository.cercaPerTipusLloc(tipusLloc);
		
		return lstLlocs;
	}

	public List<Lloc> cercaPerTipusCiutatLloc(String tipusLloc, Long ciutatLloc) {
		List<Lloc> lstLlocs = new ArrayList<Lloc>();;
		
		lstLlocs  = llocRepository.cercaPerTipusCiutatLloc(tipusLloc, ciutatLloc);
		
		return lstLlocs;
	}

	public List<String> cercaTipusLlocs() {
		List<String> lstTipusLlocs;
		
		lstTipusLlocs  = llocRepository.cercaTipusLlocs();
		
		return lstTipusLlocs;
	}

	public List<ItemList> cercaItemsTipusLlocs() {
		return utils.getItemsFromObjects(llocRepository.cercaItemsTipusLlocs());
	}

	public List<String> cercaTipusLlocsPerCiutat(Long ciutatLloc) {
		List<String> lstTipusLlocs;
		
		lstTipusLlocs  = llocRepository.cercaTipusLlocsPerCiutat(ciutatLloc);
		
		return lstTipusLlocs;
	}

	public List<Ciutat> cercaCiutatsPerTipusLloc(String tipusLloc) {
		List<Ciutat> lstCiutatsLlocs;
		
		lstCiutatsLlocs  = llocRepository.cercaCiutatsPerTipusLloc(tipusLloc);
		
		return lstCiutatsLlocs;
	}
	
	public List<ItemList> cercaItemsCiutatsPerTipusLloc(String tipusLloc) {
		return utils.getItemsFromObjects(llocRepository.cercaItemsCiutatsPerTipusLloc(tipusLloc));
	}
	
	public Long cercarTipusOpPerTipusLloc(String tipusLloc) {
		Long tipusOp  = llocRepository.cercarTipusOpPerTipusLloc(tipusLloc);
		
		return tipusOp;
	}

	public Boolean teOperacions(Long codiLloc) {
		Integer numOperacions  = operacioRepository.cercaPerCodiLloc(codiLloc);
		
		if (numOperacions > 0) 	return true;
		else					return false;

	}
	
	public Lloc desar(Lloc lloc) {
//		if (lloc.getCodilloc() == null) {
//			log.info("insert - NOU lloc");
//		} else {
//			log.info("update - codiOp: " + lloc.getCodilloc() );
//		}
		
		llocRepository.save(lloc);
		
		return lloc;
	}

	public void eliminar(Long codiLloc) {
		log.info("eliminar - codiLloc:" + codiLloc);
		Lloc lloc = llocRepository.cercaPerId(codiLloc);

		if (lloc != null) {
			log.info("eliminar - Cridem llocRepository.delete()");		
			llocRepository.delete(lloc);
		}
		log.info("eliminar - Retornem de llocRepository.delete()");		
	}

}
