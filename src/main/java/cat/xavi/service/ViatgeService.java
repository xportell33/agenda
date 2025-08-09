package cat.xavi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.Viatge;
import cat.xavi.repository.ViatgeRepository;

@Service
public class ViatgeService {

	@Autowired
	ViatgeRepository viatgeRepository;
	
	
	public List<Viatge> cercaTots() {
		List<Viatge> lstViatges = viatgeRepository.cercaTots();
		
		return lstViatges;
	}

	public List<ItemList> cercaItemsTotsActius() {
		List<ItemList> lstItemsViatges = new ArrayList<ItemList>();
		List<Viatge> lstViatges = viatgeRepository.cercaTots();
		
		for (Viatge viatge : lstViatges) {
			ItemList item = new ItemList();
			item.setValor(viatge.getCodiviatge().toString());
			item.setText(viatge.getDescrip());
			
			lstItemsViatges.add(item);
		}
		
		return lstItemsViatges;
	}

	public Viatge cercaPerId(Long codioViatge) {
		
		Viatge oViatge  = viatgeRepository.cercaPerId(codioViatge);
		
		return oViatge;
	}

}
