package cat.xavi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.DadesItemCompra;
import cat.xavi.form.pojo.ItemTree;
import cat.xavi.model.ItemCompra;
import cat.xavi.model.Lloc;
import cat.xavi.model.Producte;
import cat.xavi.model.ProducteCompra;
import cat.xavi.model.ProducteOp;
import cat.xavi.repository.ItemCompraRepository;
import cat.xavi.repository.ProducteCompraRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ItemCompraService {

	@Autowired
	ItemCompraRepository itemCompraRepository;
	
	@Autowired
	ProducteCompraRepository producteCompraRepository;

	@Autowired
	private ProducteService producteService;	

	
	public ItemCompra cercaPerId(Long codiitemcompra) {		
		ItemCompra item  = itemCompraRepository.cercaPerId(codiitemcompra);
		
		return item;
	}
	
	public List<ItemCompra> cercaPerCompra(Long codicompra) {		
		List<ItemCompra> lstItems  = itemCompraRepository.cercaPerCompra(codicompra);
		
		return lstItems;
	}
	
	public ItemCompra afegirProductesCompra(ItemCompra itemCompra) {
		List<ProducteCompra> lstProductesCompra = cercarProductesCompra(itemCompra.getCodiitemcompra());
		log.info("afegirProductesCompra - Trobats " + lstProductesCompra.size() + " Productes");
		for (ProducteCompra producteCompra : lstProductesCompra) {
			producteCompraRepository.save(producteCompra);
		}
		itemCompra.setProductes(lstProductesCompra);
		return itemCompra;
	}
	
	public List<ProducteCompra> cercarProductesCompra(Long codiitemcompra) {
		ItemCompra itemCompra = itemCompraRepository.cercaPerId(codiitemcompra);
		List<Object[]> lstResultQuery = itemCompraRepository.cercarProductesCompra(codiitemcompra);
		List<ProducteCompra> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Double codiProd = (Double) resultat[0];
            Producte producte = producteService.cercaPerId(codiProd.longValue());
            ProducteCompra producteCompra = new ProducteCompra();
            producteCompra.setItemCompra(itemCompra);
            producteCompra.setProducte(producte);
            
            lstItems.add(producteCompra);
        }
		
		return lstItems;
	}
	
	public List<ItemCompra> ompleLlistaLlocsProd(List<ItemCompra> lstItems) {
		for (ItemCompra item: lstItems) {
			for (ProducteCompra prod: item.getProductes()) {
				List<Lloc> lstLlocs = new ArrayList<>();
				
				List<ProducteOp> lstProdOp = prod.getProducte().getProductesOp();
				if (lstProdOp.size() > 0) {
					Collections.sort(lstProdOp, (o1, o2) -> o2.getOperacio().getDia().compareTo(o1.getOperacio().getDia()));
					prod.setMillorProdOp(prod.getProducte().getProductesOp().get(0));
					
					for (ProducteOp prodOp : lstProdOp) {
						Lloc lloc = prodOp.getOperacio().getLloc();
						if (lstLlocs.indexOf(lloc) == -1)
							lstLlocs.add(lloc);
					}
				}
				prod.setLstLlocs(lstLlocs);
				
				prod.getProducte().setProductesOp(lstProdOp);
			}			
		}
		
		return lstItems;
	}
	
	public List<ItemTree> ompleLlistaItemsTipus(List<ItemCompra> lstItems) {		
		List<ItemTree> lstTipusItems  = new ArrayList<>();
		ItemTree itemTipus = null;
		ItemTree itemSubTipus = null;
		ItemTree itemFamilia = null;
		ItemTree itemVarietat = null;
		Long tipusProdAct = 0L;
		Long subTipusProdAct = 0L;
		Long familiaProdAct = 0L;
		Long varietatProdAct = 0L;
		
		for (ItemCompra item: lstItems) {
			tipusProdAct = item.getVarietat().getFamiliaProd().getSubTipusProd().getTipusProd().getCoditipus();
			itemTipus = new ItemTree();
			itemTipus.setValor(tipusProdAct.toString());
			if (lstTipusItems.contains(itemTipus)) {
				itemTipus = lstTipusItems.get(lstTipusItems.indexOf(itemTipus));
			} else {
				itemTipus.setText(item.getVarietat().getFamiliaProd().getSubTipusProd().getTipusProd().getDescrip());
				itemTipus.setLstItems(new ArrayList<>());
				
				lstTipusItems.add(itemTipus);
			}

			subTipusProdAct = item.getVarietat().getFamiliaProd().getSubTipusProd().getCodisubtipus();
			itemSubTipus = new ItemTree();
			itemSubTipus.setValor(subTipusProdAct.toString());
			if (itemTipus.getLstItems().contains(itemSubTipus)) {
				itemSubTipus = itemTipus.getLstItems().get(itemTipus.getLstItems().indexOf(itemSubTipus));
			} else {
				itemSubTipus.setText(item.getVarietat().getFamiliaProd().getSubTipusProd().getDescrip());
				itemSubTipus.setLstItems(new ArrayList<>());

				itemTipus.getLstItems().add(itemSubTipus);
			}

			familiaProdAct = item.getVarietat().getFamiliaProd().getCodifamilia();
			itemFamilia = new ItemTree();
			itemFamilia.setValor(familiaProdAct.toString());
			if (itemSubTipus.getLstItems().contains(itemFamilia)) {
				itemFamilia = itemSubTipus.getLstItems().get(itemSubTipus.getLstItems().indexOf(itemFamilia));
			} else {
				itemFamilia.setText(item.getVarietat().getFamiliaProd().getDescrip());
				itemFamilia.setLstItems(new ArrayList<>());
				
				itemSubTipus.getLstItems().add(itemFamilia);
			}

			varietatProdAct = item.getVarietat().getCodivarietat();
			itemVarietat = new ItemTree();
			itemVarietat.setValor(varietatProdAct.toString());
			if (itemFamilia.getLstItems().contains(itemVarietat)) {
				itemVarietat = itemFamilia.getLstItems().get(itemFamilia.getLstItems().indexOf(itemVarietat));
			} else {
				itemVarietat.setValor(varietatProdAct.toString());
				itemVarietat.setText(item.getNomComplet());
				
				itemFamilia.getLstItems().add(itemVarietat);
			}
		}
		return lstTipusItems;
	}
	
	public List<DadesItemCompra> cercaPerCompraDetalls(Long codiCompra, Integer dies) {
		Date avui = new Date();
		Long segonsAbans = dies.longValue() * 24 * 3600 * 1000;
		Date diaInici = new Date(avui.getTime() - segonsAbans );
		List<Object[]> lstResultQuery = itemCompraRepository.cercaPerCompraDetalls(codiCompra,diaInici);
		List<DadesItemCompra> lstItems = new ArrayList<>();
        ListIterator<Object[]> listIterator =  lstResultQuery.listIterator();

        while(listIterator.hasNext()) {
            Object[] resultat = (Object[]) listIterator.next();
            
            Integer codiItemCompra = (Integer) resultat[0];
            Double codiProd = (Double) resultat[1];
            String descProd = "";
            Double codiLloc = (Double) resultat[2];
            String descLloc = (String) resultat[3];
            Date  dia = (Date) resultat[4];
            BigDecimal  preu = (BigDecimal) resultat[5];

            DadesItemCompra item = new DadesItemCompra(codiItemCompra.longValue(), codiProd.longValue(), descProd, dia, codiLloc.longValue(), descLloc, preu.doubleValue());

            lstItems.add(item);
        }
        
        return lstItems;
	}	
	
	public ItemCompra desar(ItemCompra oItem) {
		itemCompraRepository.save(oItem);
		
		return oItem;
	}
	
	public void eliminar(long codi) {
		ItemCompra item = itemCompraRepository.cercaPerId(codi);

		for (ProducteCompra prod : item.getProductes()) {
			producteCompraRepository.delete(prod);
		}
		if (item != null) {
			itemCompraRepository.delete(item);
		}
	}	
}
