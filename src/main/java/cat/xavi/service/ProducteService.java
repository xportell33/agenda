package cat.xavi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.EstadItem;
import cat.xavi.form.pojo.FiltreProductes;
import cat.xavi.form.pojo.ItemEstadProd;
import cat.xavi.model.Producte;
import cat.xavi.repository.OperacioRepository;
import cat.xavi.repository.ProducteRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProducteService {

	@Autowired
	ProducteRepository producteRepository;

	@Autowired
	OperacioRepository operacioRepository;

	
	public List<Producte> cercaTots() {
		List<Producte> tipusOps;
		
		tipusOps  = producteRepository.cercaTots();
		
		return tipusOps;
	}

	public List<Producte> cercaPerTotsTipus(Long codiTipus, Long codiSubTipus, Long codiFamilia, Long codiVarietat) {
		List<Producte> tipusOps;
		
		tipusOps  = producteRepository.cercaPerTotsTipus(codiTipus, codiSubTipus, codiFamilia, codiVarietat);
		
		return tipusOps;
	}

	public List<Producte> cercaPerTot(Long codiTipus, Long codiSubTipus, Long codiFamilia, Long codiVarietat,
									  String envas, String mida, String marca, String model) {
		List<Producte> tipusOps;
		
		tipusOps  = producteRepository.cercaPerTot(codiTipus, codiSubTipus, codiFamilia, codiVarietat,
												   envas, mida, marca, model);
		
		return tipusOps;
	}

	public List<Producte> cercaPerLloc(Long codiLloc) {
		List<Producte> lstProductes;
		
		lstProductes  = producteRepository.cercaPerLloc(codiLloc);
		
		return lstProductes;
	}

	public Producte cercaPerId(Long codiProd) {
		
		Producte oProducte  = producteRepository.cercaPerId(codiProd);
		
		return oProducte;
	}

	public FiltreProductes ompleFiltreEnvasMidaMarca(FiltreProductes filtre) {

		Long codiTipusProdAct = filtre.getTipusProdSel().getCoditipus();
		Long codiSubTipusProdAct = filtre.getSubTipusProdSel().getCodisubtipus();
		Long codiFamiliaProdAct = filtre.getFamiliaProdSel().getCodifamilia();
		Long codiVarietatProdAct = filtre.getVarietatProdSel().getCodivarietat();

		List<String> lstEnvasos = new ArrayList<>();
		List<String> lstMides = new ArrayList<>();
		List<String> lstMarques = new ArrayList<>();
		List<String> lstModels = new ArrayList<>();

		List<Producte> lstProductes = cercaPerTotsTipus(codiTipusProdAct, codiSubTipusProdAct, codiFamiliaProdAct, codiVarietatProdAct);
		
		for (Producte prod : lstProductes) {
			if (!lstEnvasos.contains(prod.getEnvas())) {
				lstEnvasos.add(prod.getEnvas());
			}
			if (prod.getVarietatProd().getUnitat() == null || prod.getMida().equals("-")) {
				if (!lstMides.contains(prod.getMida())) {
					lstMides.add(prod.getMida());
				}
			} else {
				if (!lstMides.contains(prod.getMida()+ " " +prod.getVarietatProd().getUnitat())) {
					lstMides.add(prod.getMida()+ " " +prod.getVarietatProd().getUnitat());
				}
			}
			if (!lstMarques.contains(prod.getMarca())) {
				lstMarques.add(prod.getMarca());
			}
			if (!lstModels.contains(prod.getModel())) {
				lstModels.add(prod.getModel());
			}
		}
		Collections.sort(lstEnvasos);
		Collections.sort(lstMides);
		Collections.sort(lstMarques);
		Collections.sort(lstModels);

		filtre.setLstEnvasos(lstEnvasos);
		filtre.setLstMides(lstMides);
		filtre.setLstMarques(lstMarques);
		filtre.setLstModels(lstModels);
		
		return filtre;
	}

	public FiltreProductes ompleFiltreEnvasMidaMarca(FiltreProductes filtre, List<Producte> lstProductes) {
		List<String> lstEnvasos = new ArrayList<>();
		List<String> lstMides = new ArrayList<>();
		List<String> lstMarques = new ArrayList<>();
		List<String> lstModels = new ArrayList<>();
		
		for (Producte prod : lstProductes) {
			if (!lstEnvasos.contains(prod.getEnvas())) {
				lstEnvasos.add(prod.getEnvas());
			}
			if (prod.getVarietatProd().getUnitat() == null || prod.getMida().equals("-")) {
				if (!lstMides.contains(prod.getMida())) {
					lstMides.add(prod.getMida());
				}
			} else {
				if (!lstMides.contains(prod.getMida()+ " " +prod.getVarietatProd().getUnitat())) {
					lstMides.add(prod.getMida()+ " " +prod.getVarietatProd().getUnitat());
				}
			}
			if (!lstMarques.contains(prod.getMarca())) {
				lstMarques.add(prod.getMarca());
			}
			if (!lstModels.contains(prod.getModel())) {
				lstModels.add(prod.getModel());
			}
		}
		Collections.sort(lstEnvasos);
		Collections.sort(lstMides);
		Collections.sort(lstMarques);
		Collections.sort(lstModels);

		filtre.setLstEnvasos(lstEnvasos);
		filtre.setLstMides(lstMides);
		filtre.setLstMarques(lstMarques);
		filtre.setLstModels(lstModels);
		
		return filtre;
	}

	public List<String> getLstEnvasos(List<Producte> lstProductes) {
		List<String> lstEnvasos = new ArrayList<>();
		
		for (Producte prod : lstProductes) {
			if (!lstEnvasos.contains(prod.getEnvas())) {
				lstEnvasos.add(prod.getEnvas());
			}
		}
		Collections.sort(lstEnvasos);
		return lstEnvasos;
	}

	public List<String> getLstMides(List<Producte> lstProductes) {
		List<String> lstMides = new ArrayList<>();
		
		for (Producte prod : lstProductes) {
			if (!lstMides.contains(prod.getMida())) {
				lstMides.add(prod.getMida());
			}
		}
		Collections.sort(lstMides);
		return lstMides;
	}
	
	public List<String> getLstMarques(List<Producte> lstProductes) {
		List<String> lstMarques = new ArrayList<>();
		
		for (Producte prod : lstProductes) {
			if (!lstMarques.contains(prod.getMarca())) {
				lstMarques.add(prod.getMarca());
			}
		}
		Collections.sort(lstMarques);
		return lstMarques;
	}
	
	public List<String> getLstModels(List<Producte> lstProductes) {
		List<String> lstModels = new ArrayList<>();
		
		for (Producte prod : lstProductes) {
			if (!lstModels.contains(prod.getModel())) {
				lstModels.add(prod.getModel());
			}
		}
		Collections.sort(lstModels);
		return lstModels;
	}
	
	public List<String> cercaTotesMarques() {
		List<String> lstMarques = producteRepository.cercaTotesMarques();
				
		return lstMarques;
	}

	public List<String> cercaTotsModels() {
		List<String> lstModels = producteRepository.cercaTotsModels();
				
		return lstModels;
	}

	public List<String> cercaTotsEnvasos() {
		List<String> lstEnvasos = producteRepository.cercaTotsEnvasos();
				
		return lstEnvasos;
	}

	public List<String> cercaTotesMides() {
		List<String> lstMides = producteRepository.cercaTotesMides();
				
		return lstMides;
	}
	
	public List<ItemEstadProd> cercaEstadPerVarietat(Long codiVarietat, Integer diesRecerca) {
		List<Object[]> lstResultQuery = producteRepository.cercaEstadPerVarietat(codiVarietat, diesRecerca);
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

		List<ItemEstadProd> lstItems = new ArrayList<>();
		
        
        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            String 	marca = (String) resultat[0];
        	Date dia = (Date) resultat[1];            
            Double  preuMig = (Double) resultat[2];
            
            ItemEstadProd item = new ItemEstadProd();
            item.setMarca(marca);
//            item.setPreuMig(preuMig.doubleValue());
            item.setPreuMig(preuMig);
            
            lstItems.add(item);
        }
		return lstItems;
	}
	
	public Producte desar(Producte producte) {
		if (producte.getCodi() == null) {
			producte.setCodi(producteRepository.nouCodiProd());
			log.info("insert - NOU codi: " + producte.getCodi() );
		} else {
			log.info("update - codi: " + producte.getCodi() );
		}
		
		producteRepository.save(producte);
		
		return producte;
	}

	public void eliminar(long codiOp) {
		log.info("eliminar - codiOp:" + codiOp);
		Producte producte = producteRepository.cercaPerId(codiOp);

		if (producte != null) {
			log.info("eliminar - Cridem producteRepository.delete()");		
			producteRepository.delete(producte);
		}
		log.info("eliminar - Retornem de producteRepository.delete()");		
	}
}
