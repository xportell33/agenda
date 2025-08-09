package cat.xavi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.DetallOp;
import cat.xavi.model.Operacio;
import cat.xavi.model.Persona;
import cat.xavi.model.Prestec;
import cat.xavi.repository.PrestecRepository;

@Service
public class PrestecService {

	@Autowired
	PrestecRepository prestecRepository;
	
	@Autowired
	private OperacioService operacioService;
	
	@Autowired
	private PersonaService personaService;	

	
	public List<Prestec> cercaTots() {
		List<Prestec> prestecs = prestecRepository.cercaTots();
		
		return prestecs;
	}
	
	public List<Prestec> cercaTotsActius() {
		List<Prestec> prestecs = prestecRepository.cercaTotsActius();
		
		return prestecs;
	}

	public List<Prestec> cercaTotsAmbTotals() {
		List<Object[]> lstResultQuery = prestecRepository.cercaTotsAmbTotals();
		List<Prestec> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Integer codi = (Integer) resultat[0];
            String  descrip = (String) resultat[1];
            Integer codiPersona = (Integer) resultat[2];
            String  estat = (String) resultat[3];
            BigDecimal  total = (BigDecimal) resultat[4];

            Prestec item = new Prestec();
            item.setCodiprestec(codi.longValue());
            item.setDescrip(descrip);
            if (codiPersona != null) {
            	Persona persona = personaService.cercaPerId(codiPersona.longValue());
                item.setPersona(persona);
            }
            item.setEstat(estat);
            item.setTotal(total.doubleValue());

            lstItems.add(item);
        }
        
        return lstItems;
	}	
	
	public List<ItemList> cercaItemsTots() {
		List<ItemList> lstItemsPrestecs = new ArrayList<ItemList>();
		List<Prestec> lstPrestecs = prestecRepository.cercaTots();
		
		for (Prestec prestec : lstPrestecs) {
			ItemList item = new ItemList();
			item.setValor(prestec.getCodiprestec().toString());
			item.setText(prestec.getDescrip() + " (" + prestec.getPersona().getNick() + ")");
			
			lstItemsPrestecs.add(item);
		}
		
		return lstItemsPrestecs;
	}

	public List<ItemList> cercaItemsTotsActius() {
		List<ItemList> lstItemsPrestecs = new ArrayList<ItemList>();
		List<Prestec> lstPrestecs = prestecRepository.cercaTotsActius();
		
		for (Prestec prestec : lstPrestecs) {
			ItemList item = new ItemList();
			item.setValor(prestec.getCodiprestec().toString());
			item.setText(prestec.getDescrip() + " (" + prestec.getPersona().getNick() + ")");
			
			lstItemsPrestecs.add(item);
		}
		
		return lstItemsPrestecs;
	}

	public List<Operacio> cercaOperacionsPrestec(Long codiOp, Long codiPrestec) {
		if (codiPrestec == null) {
			return null;
		} else {
			List<Operacio> lstOperacions = operacioService.cercaOperacionsPendentsPerPrestec(codiOp, codiPrestec);
	
			return lstOperacions;
		}
	}

	public Prestec cercaPerId(Long codiprestec) {
		
		Prestec oPrestec  = prestecRepository.cercaPerId(codiprestec);
		
		return oPrestec;
	}

	public Boolean teOperacions(Long codi) {
		Integer numOperacions  = operacioService.cercaPerPrestec(codi).size();
		
		if (numOperacions > 0) 	return true;
		else					return false;

	}
	
	public Prestec desar(Prestec oPrestec) {
		prestecRepository.save(oPrestec);
		
		return oPrestec;
	}
	
	public void eliminar(Long codi) {
		Prestec oPrestec = prestecRepository.cercaPerId(codi);

		if (oPrestec != null) {
			prestecRepository.delete(oPrestec);
		}
	}

}
