package cat.xavi.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.util.StringUtils;

import cat.xavi.form.pojo.ItemList;
import cat.xavi.model.DetallOp;
import cat.xavi.model.Fixes;
import cat.xavi.model.Operacio;
import cat.xavi.repository.FixesRepository;
import cat.xavi.utils.Utils;

@Service
public class FixesService {

	@Autowired
	FixesRepository fixesRepository;
	
	@Autowired
	private OperacioService operacioService;	

	@Autowired
	private DetallOpService detallOpService;	

	@Autowired
	Utils utils;

	public List<Fixes> cercaTotsActius() {
		List<Fixes> fixes = fixesRepository.cercaTotsActius();
		
		return fixes;
	}

	public List<ItemList> cercaItemsTotsActius() {
		List<ItemList> lstItemsFixes = new ArrayList<ItemList>();
		List<Fixes> lstFixes = fixesRepository.cercaTotsActius();
		
		for (Fixes fix : lstFixes) {
			ItemList item = new ItemList();
			item.setValor(fix.getCodifix().toString());
			item.setText(fix.getTipusDescrip() + " - " + fix.getDestiDescrip() + ": " + fix.getDescrip());
			
			lstItemsFixes.add(item);
		}
		
		return lstItemsFixes;
	}

	public List<Fixes> cercaTotsInactius() {
		List<Fixes> fixes = fixesRepository.cercaTotsInactius();
		
		return fixes;
	}

	public Fixes cercaPerId(Long codifix) {
		
		Fixes oFixes  = fixesRepository.cercaPerId(codifix);
		
		return oFixes;
	}

	public void generarFix(Long codifix) {
		
		Fixes fix = cercaPerId(codifix);
		
		int cops = 0;
		int incrementMesos = 0;
		if (fix.getPeriode().equals("Anual")) {
			cops = 1;
			incrementMesos = 12;
		} else if (fix.getPeriode().equals("Trimestral")) {
			cops = 4;
			incrementMesos = 3;
		} else if (fix.getPeriode().equals("Bi-mensual")) {
			cops = 6;
			incrementMesos = 2;
		} else if (fix.getPeriode().equals("Mensual")) {
			cops = 12;
			incrementMesos = 1;
		}  
		

		Date dia = fix.getDia_cobrar();
		Calendar cal = Calendar.getInstance();
		cal.setTime(dia);
		int any = cal.get(Calendar.YEAR) - 2000;
		
		for (int i= 1; i <= cops; i++) {			
			Operacio operacio = new Operacio();
			operacio.setDia(dia);
			operacio.setLloc(fix.getLloc());
			operacio.setOrigen(fix.getOrigen());
			operacio.setDesti(fix.getDesti());
			operacio.setTipus(fix.getTipus());
			if(fix.getPreu() > 0) {
				operacio.setFactor(1.0);
			} else {
				operacio.setFactor(-1.0);
			}
			operacio.setPreu(Math.abs(fix.getPreu()));
			operacio.setCobrat("N");
			operacio.setVist("N");
//			operacio.setDescrip(fix.getDescrip() + ' ' + new DateFormatSymbols().getMonths()[cal.get(Calendar.MONTH)] + " '" + cal.get(Calendar.YEAR - 2000));
			if (fix.getPeriode().equals("Anual")) {
				operacio.setDescrip(fix.getDescrip() + " - " +  String.valueOf(cal.get(Calendar.YEAR)));
			} else if (fix.getPeriode().equals("Trimestral")) {
				if (i == 1) {
					operacio.setDescrip(fix.getDescrip() + " - 1er. Trimestre '" +  String.valueOf(any));
				} else if (i == 2) {
					operacio.setDescrip(fix.getDescrip() + " - 2on. Trimestre '" +  String.valueOf(any));
				} else if (i == 3) {
					operacio.setDescrip(fix.getDescrip() + " - 3er. Trimestre '" +  String.valueOf(any));
				} else if (i == 4) {
					operacio.setDescrip(fix.getDescrip() + " - 4rt. Trimestre '" +  String.valueOf(any));
				}  
			} else if (fix.getPeriode().equals("Bi-mensual")) {
				if (cal.get(Calendar.MONTH) == 0) {
					operacio.setDescrip(fix.getDescrip() + " - " + StringUtils.capitalize(utils.getMesCatalà(12)) + "/" + StringUtils.capitalize(utils.getMesCatalà(cal.get(Calendar.MONTH) + 1)) + " '" +  String.valueOf(any));
				} else {
					operacio.setDescrip(fix.getDescrip() + " - " + StringUtils.capitalize(utils.getMesCatalà(cal.get(Calendar.MONTH))) + "/" + StringUtils.capitalize(utils.getMesCatalà(cal.get(Calendar.MONTH) + 1)) + " '" +  String.valueOf(any));
				}
			} else if (fix.getPeriode().equals("Mensual")) {
				operacio.setDescrip(fix.getDescrip() + " - " + StringUtils.capitalize(utils.getMesCatalà(cal.get(Calendar.MONTH) + 1)) + " '" +  String.valueOf(any));
			}  
			
			operacioService.desar(operacio);
			
			DetallOp detallFix = new DetallOp();
			detallFix.setOperacio(operacio);
			detallFix.setTipusdetall("Fix");
			detallFix.setNumero(codifix.doubleValue());
		
			detallOpService.desar(detallFix);
			
	        cal.add(Calendar.MONTH, incrementMesos);
			dia = cal.getTime();
		}
	}

	public Fixes desar(Fixes fix) {
		fixesRepository.save(fix);
		
		return fix;
	}
	
}
