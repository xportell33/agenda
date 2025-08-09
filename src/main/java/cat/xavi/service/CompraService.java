package cat.xavi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;

import cat.xavi.form.pojo.EstadItem;
import cat.xavi.form.pojo.EstadTaula;
import cat.xavi.form.pojo.FiltreOperacions;
import cat.xavi.form.pojo.ItemGrafic;
import cat.xavi.form.pojo.ItemList;
import cat.xavi.form.pojo.Periode;
import cat.xavi.model.Compra;
import cat.xavi.model.ItemCompra;
import cat.xavi.model.ProducteCompra;
import cat.xavi.model.ProducteOp;
import cat.xavi.model.SubTipusProd;
import cat.xavi.repository.CompraRepository;
import cat.xavi.repository.SubTipusProdRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CompraService {

	@Autowired
	CompraRepository compraRepository;
	@Autowired
	SubTipusProdRepository subTipusProdRepository;

	
	public List<Compra> cercaTots() {
		List<Compra> compres = compraRepository.cercaTots();
		
		return compres;
	}
	
	public Compra cercaPerId(Long codiCompra) {
	
		Compra oCompra  = compraRepository.cercaPerId(codiCompra);
		
		return oCompra;
	}
	
	public Compra cercaPerCodiData(Long codiCompra) {
		Date avui = new Date();
		Compra oCompra = compraRepository.cercaPerCodiData(codiCompra);
		List<ItemCompra> lstItemsCompra = oCompra.getItemsCompra();
		Long segonsAbans = oCompra.getDiescerca().longValue() * 24 * 3600 * 1000;
		Date diaInici = new Date(avui.getTime() - segonsAbans );
		log.info("COMPRA: (" + oCompra.getCodicompra() + ") " + oCompra.getDescripcio());
		log.info("Trobats " + lstItemsCompra.size() + " Items");
		for (ItemCompra item : lstItemsCompra) {
			log.info("Item: (" + item.getCodiitemcompra() + ") " + item.getNomComplet() + " - " + item.getProductes().size() + " prductes");
			ProducteOp millorItemProdOp = null;
			Double millorPreuUnitat = 9999999.00;
			for (ProducteCompra prod : item.getProductes()) {
				log.info("Prod: (" + prod.getCodiproductecompra() + ") " + prod.getProducte().getNomComplet());
				ProducteOp millorProdOp = null;
				Double millorPreuUnitatProd = 9999999.00;

				if (prod.getProducte().getProductesOp().size() > 0) {


					for (ProducteOp prodOp : prod.getProducte().getProductesOp()) {
						if (prodOp.getOperacio().getDia().compareTo(diaInici) > 0) {
							Double preuUnitat = prodOp.getPreuunitat();
							String txtUnitat = prod.getProducte().getMida();
							if (preuUnitat != null) {
								if (Double.compare(preuUnitat, millorPreuUnitat) < 0) {
									millorItemProdOp = prodOp;
									millorPreuUnitat = preuUnitat;
								}
								if (Double.compare(preuUnitat, millorPreuUnitatProd) < 0) {
									millorProdOp = prodOp;
									millorPreuUnitatProd = preuUnitat;
								}
							}
						}
					}
				}
				prod.setMillorProdOp(millorProdOp);
				prod.setMillorpreuunitat(millorPreuUnitatProd);
			}
			item.setMillorProdOp(millorItemProdOp);
			if (millorItemProdOp == null)
				millorPreuUnitat = null;
			item.setMillorpreuunitat(millorPreuUnitat);
		}		
		
		return oCompra;
	}
	
	//	public List<ItemList> cercaItemsTots() {
//		List<ItemList> lstItemsPrestecs = new ArrayList<ItemList>();
//		List<Prestec> lstPrestecs = prestecRepository.cercaTots();
//		
//		for (Prestec prestec : lstPrestecs) {
//			ItemList item = new ItemList();
//			item.setValor(prestec.getCodiprestec().toString());
//			item.setText(prestec.getDescrip() + " (" + prestec.getPersona().getNick() + ")");
//			
//			lstItemsPrestecs.add(item);
//		}
//		
//		return lstItemsPrestecs;
//	}
//
//	public List<ItemList> cercaItemsTotsActius() {
//		List<ItemList> lstItemsPrestecs = new ArrayList<ItemList>();
//		List<Prestec> lstPrestecs = prestecRepository.cercaTotsActius();
//		
//		for (Prestec prestec : lstPrestecs) {
//			ItemList item = new ItemList();
//			item.setValor(prestec.getCodiprestec().toString());
//			item.setText(prestec.getDescrip() + " (" + prestec.getPersona().getNick() + ")");
//			
//			lstItemsPrestecs.add(item);
//		}
//		
//		return lstItemsPrestecs;
//	}
//

//	public Boolean teOperacions(Long codi) {
//		Integer numOperacions  = operacioService.cercaPerPrestec(codi).size();
//		
//		if (numOperacions > 0) 	return true;
//		else					return false;
//
//	}
//	
	public Compra desar(Compra oCompra) {
		compraRepository.save(oCompra);
		
		return oCompra;
	}
	
	public void eliminar(Long codi) {
		Compra oCompra = compraRepository.cercaPerId(codi);

		if (oCompra != null) {
			compraRepository.delete(oCompra);
		}
	}

	public List<Object[]> cercaDespesesPerTipusProdPeriode(Long tipusProd, Date dataIni, Date dataFi) {
		
		List<Object[]> lstDespesesPerTipus  = subTipusProdRepository.cercaDespesesPerTipusProdPeriode(tipusProd, dataIni, dataFi);
		
		return lstDespesesPerTipus;
	}
	
	public EstadTaula getTaulaDespesesAlimentacio(Periode periode1, Periode periode2) {
		EstadTaula 		taula = new EstadTaula();
		ArrayList<EstadItem>	lstItems = new ArrayList<>();
		EstadItem item = null;
		
		List<SubTipusProd> lstSubTipusProd  = subTipusProdRepository.cercaPerTipusProd(1L);
				
		List<Object[]> lstDespesesPerTipusPeriode1  = subTipusProdRepository.cercaDespesesPerTipusProdPeriode(1L, periode1.getDataIni(), periode1.getDataFi());		
        ListIterator<Object[]> listIteratorPeriode1 =  lstDespesesPerTipusPeriode1.listIterator();		
		ArrayList<EstadItem>	lstItemsPeriode1 = new ArrayList<>();
		
        while(listIteratorPeriode1.hasNext()) {
            Object[] resultat = (Object[]) listIteratorPeriode1.next();
            
            Integer codiSubtipus = (Integer) resultat[0];
            BigDecimal  quantitat = (BigDecimal) resultat[2];      

            item = new EstadItem();
            item.setCodi(codiSubtipus.toString());
            item.setValor(quantitat.doubleValue());
            
            lstItemsPeriode1.add(item);
        }

		List<Object[]> lstDespesesPerTipusPeriode2  = subTipusProdRepository.cercaDespesesPerTipusProdPeriode(1L, periode2.getDataIni(), periode2.getDataFi());		
        ListIterator<Object[]> listIteratorPeriode2 =  lstDespesesPerTipusPeriode2.listIterator();		
		ArrayList<EstadItem>	lstItemsPeriode2 = new ArrayList<>();
		
        while(listIteratorPeriode2.hasNext()) {
            Object[] resultat = (Object[]) listIteratorPeriode2.next();
            
            Integer codiSubtipus = (Integer) resultat[0];
            Date dataMax = (Date) resultat[1];
            BigDecimal  quantitat = (BigDecimal) resultat[2];      

            item = new EstadItem();
            item.setCodi(codiSubtipus.toString());
            item.setValor(quantitat.doubleValue());
            
            lstItemsPeriode2.add(item);
        }

		EstadItem itemTotals = new EstadItem();
        Double totalPeriode1 = 0.0;
        Double totalPeriode2 = 0.0;
                
		for (SubTipusProd subTipus : lstSubTipusProd) {
            item = new EstadItem();
            item.setGrup("Tipus");
            item.setCodi(subTipus.getCodisubtipus().toString());
            item.setDescrip(subTipus.getDescrip());
            List<Double> lstValors = new ArrayList<>();
            
            Boolean trobat = false;
            for (EstadItem stPer : lstItemsPeriode1) {
            	if (stPer.getCodi().compareTo(subTipus.getCodisubtipus().toString()) == 0) {
            		lstValors.add(stPer.getValor());
            		totalPeriode1 += stPer.getValor();
            		trobat = true;
            	}
            }
            if (!trobat)
                lstValors.add(0.0);

            trobat = false;
            for (EstadItem stPer : lstItemsPeriode2) {
            	if (stPer.getCodi().compareTo(subTipus.getCodisubtipus().toString()) == 0) {
            		lstValors.add(stPer.getValor());
            		totalPeriode2 += stPer.getValor();
            		trobat = true;
            	}
            }
            if (!trobat)
                lstValors.add(0.0);
            
            lstValors.add(lstValors.get(1) - lstValors.get(0));
            item.setLstValors(lstValors);

            lstItems.add(item);
		}     

		List<Double> lstValorsTotals = new ArrayList<>();
		lstValorsTotals.add(totalPeriode1);
		lstValorsTotals.add(totalPeriode2);
		itemTotals.setLstValors(lstValorsTotals);
		
		taula.setLstItems(lstItems);
		taula.setTotals(itemTotals);

		return taula;		
		
	}
//		this.opcio = opcio;
//		this.filtre = filtre;
//		
//		List<String> lstCategoriesEscollides = new ArrayList<>();
//		lstCategoriesEscollides.add("-");
//		if ((filtre.getFiltreMacros() && filtre.getLstMacrosEscollides().size() == 0)
//		 || (filtre.getFiltreCategories() && filtre.getLstCategoriesEscollides().size() == 0)) {
//		} else {
//			if (filtre.getFiltreCategories()) {
//				lstCategoriesEscollides = filtre.getLstCategoriesEscollides();
//			}
//		}
//
//		Integer 		any = filtre.getAny();
//		String 			cobrat = filtre.getCobrat();
//		EstadTaula 		taula = new EstadTaula();
//		String			titol = "";
//        List<ItemList> 	lstCapcaleres = new ArrayList<>();
//		List<EstadItem>	lstItems = new ArrayList<>();
//		EstadItem 		totals = new EstadItem();;
//		List<Double> lstValorsTotals = new ArrayList<>();
//        Double totalTotals = 0.0;	
	
//	taula.setTitol(titol);
//	taula.setLstCapcaleres(lstCapcaleres);
//	taula.setLstItems(lstItems);
//	taula.setTotals(totals);
//
//	return taula;
}
