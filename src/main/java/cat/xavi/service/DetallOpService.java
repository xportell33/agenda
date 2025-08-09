package cat.xavi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.DetallOp;
import cat.xavi.model.Fixes;
import cat.xavi.model.Prestec;
import cat.xavi.model.Viatge;
import cat.xavi.repository.DetallOpRepository;
import cat.xavi.utils.Utils.TipusDetallEnum;

@Service
public class DetallOpService {

	@Autowired
	DetallOpRepository detallOpRepository;
	
	@Autowired
	FixesService fixesService;
	
	@Autowired
	ViatgeService viatgeService;
	
	@Autowired
	PrestecService prestecService;
	
	public DetallOp cercaPerId(Long codidetall) {		
		DetallOp detallOp  = detallOpRepository.cercaPerId(codidetall);
		
		return detallOp;
	}
	
	public List<DetallOp> cercaPerOperacio(Long codiop) {		
		List<DetallOp> lstDetallsOp  = detallOpRepository.cercaPerOperacio(codiop);
		
		for (DetallOp detallOp : lstDetallsOp) {
			String descrip = "-";
		    	
	    	if (detallOp.getTipusdetall().equals("Fix")) {
	    		Fixes fix = fixesService.cercaPerId(detallOp.getNumero().longValue());
	    		
	    		descrip = fix.getDescrip();
	    	} else if (detallOp.getTipusdetall().equals("Viatge")) {
	    		Viatge viatge = viatgeService.cercaPerId(detallOp.getNumero().longValue());
	    		
	    		descrip = viatge.getDescrip();
	    	} else if (detallOp.getTipusdetall().equals("Prestec")) {
	    		Prestec prestec = prestecService.cercaPerId(detallOp.getNumero().longValue());
	    		
	    		descrip = prestec.getDescrip();
	    	} else  if (detallOp.getTipusdetall().equals("Label")) {
	    		descrip = detallOp.getTexte();
	    	} else  if (detallOp.getTipusdetall().equals("Saldo")) {
	    		descrip = detallOp.getNumero().toString() + " €";
	    	} else  if (detallOp.getTipusdetall().equals("Gasoil")) {
	    		descrip = detallOp.getNumero().toString() + " Km.";
	    	}  

	    	detallOp.setTexte(descrip);
		}
		return lstDetallsOp;
	}
	
	public List<DetallOp> cercaLabelsPerOperacio(Long codiop) {		
		List<DetallOp> lstDetallsOp  = detallOpRepository.cercaLabelsPerOperacio(codiop);
		
		return lstDetallsOp;
	}
	
	public List<ItemList> cercaItemsTotsLabels() {
		List<ItemList> lstItems = new ArrayList<ItemList>();
		List<String> lstLabels  = detallOpRepository.cercaTotsLabels();
		
		for (String label : lstLabels) {
			ItemList item = new ItemList();
			item.setValor(label);
			item.setText(label);
			
			lstItems.add(item);
		}
		
		return lstItems;
	}
	
	public List<TipusDetallEnum> cercaTotsTipusDetall() {		
		List<TipusDetallEnum> lstTipsDetall  = new ArrayList<TipusDetallEnum>();
		
		TipusDetallEnum[] lstEnums = TipusDetallEnum.values();

		for (TipusDetallEnum tipusEnum : lstEnums) {
			lstTipsDetall.add(tipusEnum);
		}
//		lstTipsDetall.add("Label");
//		lstTipsDetall.add("Fix");
//		lstTipsDetall.add("Prestec");
//		lstTipsDetall.add("Viatge");
//		lstTipsDetall.add("Saldo");
//		lstTipsDetall.add("Gasoil");
		
		return lstTipsDetall;
	}
	
	public List<TipusDetallEnum> cercaTipusDetallPendentsPerOperacio(Long codiop) {		
		List<TipusDetallEnum> lstTotsTipusDetall = cercaTotsTipusDetall();
		List<DetallOp> lstDetallsOp = cercaPerOperacio(codiop);
		List<TipusDetallEnum> lstTipusDetall = new ArrayList<TipusDetallEnum>();
		for (TipusDetallEnum tipusDetallTMP : lstTotsTipusDetall) {
			Boolean noExisteix = true;
			for (DetallOp detallOpTMP : lstDetallsOp) {
				if (tipusDetallTMP.getTipus().equals(detallOpTMP.getTipusdetall())) {
					noExisteix = false;
				}
			}
			
			if (noExisteix || tipusDetallTMP.equals(TipusDetallEnum.LABEL)) {
				lstTipusDetall.add(tipusDetallTMP);
			}
		}
		
		return lstTipusDetall;
	}
	
	public void desar(DetallOp detallOp) {		
		detallOpRepository.save(detallOp);		
	}

	public void eliminar(DetallOp detallOp) {		
		detallOpRepository.delete(detallOp);		
	}

}
