package cat.xavi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.VarietatProd;
import cat.xavi.repository.VarietatProdRepository;

@Service
public class VarietatProdService {

	@Autowired
	VarietatProdRepository varietatProdRepository;
	
	
	public List<VarietatProd> cercaTots() {
		List<VarietatProd> lstTots;
		
		lstTots  = varietatProdRepository.cercaTots();
		
		return lstTots;
	}

	public List<ItemList> cercaTotsItems() {
		List<ItemList> lstItems = new ArrayList<>();
		List<Object[]> lstResultQuery = varietatProdRepository.cercaTotsItems();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        ItemList item = null;

        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Integer codiINT = (Integer) resultat[0];
            String text1 = (String) resultat[1];
            String text2 = (String) resultat[2];
            String text3 = (String) resultat[3];
            String text4 = (String) resultat[4];

            String codi = codiINT.toString();
            String text = text1 + " - " + text2 + " - " + text3 + " - " + text4;

            item = new ItemList();
            item.setValor(codi);
            item.setText(text);

            lstItems.add(item);
        }
        
		return lstItems;
	}

	public VarietatProd cercaPerId(Long varietatProd) {
		
		VarietatProd oVarietatProd  = varietatProdRepository.cercaPerId(varietatProd);
		
		return oVarietatProd;
	}

	public List<VarietatProd> cercaPerFamiliaProd(Long codifamilia) {
		List<VarietatProd> lstTots;
		
		lstTots  = varietatProdRepository.cercaPerFamiliaProd(codifamilia);
		
		return lstTots;
	}

	public VarietatProd desar(VarietatProd varietat) {
		varietatProdRepository.save(varietat);
		
		return varietat;
	}

}
