package cat.xavi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.model.ProducteOp;
import cat.xavi.repository.ProducteOpRepository;

@Service
public class ProducteOpService {

	@Autowired
	ProducteOpRepository producteOpRepository;
	
	public ProducteOp cercaPerId(Long codiprodop) {		
		ProducteOp producteOp  = producteOpRepository.cercaPerId(codiprodop);
		
		return producteOp;
	}
	
	public List<ProducteOp> cercaPerOperacio(Long codiop) {		
		List<ProducteOp> lstProductesOp  = producteOpRepository.cercaPerOperacio(codiop);
		
		return lstProductesOp;
	}

	public List<ProducteOp> cercaPerLloc(Long codiLloc) {
		List<ProducteOp> lstProductesOp;
		
		lstProductesOp  = producteOpRepository.cercaPerLloc(codiLloc);
		
		return lstProductesOp;
	}

	public List<ProducteOp> cercaProductesCarta(Long codiLloc) {
		List<ProducteOp> lstProductesOp;
		
		lstProductesOp  = producteOpRepository.cercaPerLloc(codiLloc);
		
		return lstProductesOp;
	}

	public Double cercaUltimPreuProductePerLloc(Long codiLloc, Long codiProd) {
		
//		List<Double> lstPreus  = producteOpRepository.cercaUltimPreuProductePerLloc(codiLloc, codiProd);
		List<Double> lstPreus  = producteOpRepository.cercaUltimPreuProducte(codiProd);
		Double ultimPreu = 0.0;
		if (lstPreus.size() > 0) {
			ultimPreu = lstPreus.get(0); 
		}
		
		return ultimPreu;
	}

	public void desar(ProducteOp producteOp) {		
		producteOpRepository.save(producteOp);		
	}

	public void eliminar(ProducteOp producteOp) {		
		producteOpRepository.delete(producteOp);		
	}

}
