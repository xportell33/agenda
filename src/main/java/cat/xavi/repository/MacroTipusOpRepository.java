package cat.xavi.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.MacroTipusOp;

@Repository
public interface MacroTipusOpRepository extends JpaRepository< MacroTipusOp, Long> {
	
	@Query( "select distinct mac " +
			"  from MacroTipusOp as mac " +
			" where mac.estat = 'A' " +
			" order by mac.ordre ")
	public List<MacroTipusOp> cercaTotsActius();

	@Query( "select distinct mac " +
			"  from MacroTipusOp as mac " +
			" where mac.macrotipusop = :macroTipusOp ")
	public MacroTipusOp cercaPerId(@Param("macroTipusOp") Long macroTipusOp);

	@Query( value = "select case when (op.factor > 0) then 'Ingressos' else 'Despeses' end as ingdes, year(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
			"	  from operacions op, " +
			"			subtipusop subTip, " +
			"	        tipusop tip, " +
			"	        macrotipusop mac, " +
			"	        tipus " +
			"	 where op.tipus = tipus.tipus " +
			"	   and op.desti = subTip.subtipusop " +
			"	   and subTip.tipusop = tip.tipusop " +
			"	   and tip.macrotipusop = mac.macrotipusop " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and op.cobrat like :cobrat " +
			"	 group by ingdes, year(op.dia) " +
			"	 order by ingdes desc, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaIngDesPerAny(@Param("cobrat") String cobrat);	

//	@Query( value = "select mac.ingdes, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
	@Query( value = "select case when (op.factor > 0) then 'Ingressos' else 'Despeses' end as ingdes, " +
				"			month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
				"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
				"	   and op.cobrat like :cobrat " +
				"	 group by ingdes, month(op.dia) " +
				"	 order by ingdes desc, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaIngDesPerMes(@Param("any") Integer any, @Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select case when (op.factor > 0) then 'Ingressos' else 'Despeses' end as ingdes, ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from macrotipusop mac " +
				"				left join tipusop tip on (tip.macrotipusop = mac.macrotipusop) " +
				"				left join subtipusop subTip on (subTip.tipusop = tip.tipusop) " +
				"				left join operacions op on (op.desti = subTip.subtipusop " +
				"										   and substring(op.tipus,1,1) <> 'M' " +
				"										   and DATEDIFF(:ultimDia, op.dia) between 0 and :diesEnrera" +
				"										   and op.cobrat = 'S' ) " +
				"				left join tipus on (op.tipus = tipus.tipus ) " +
				"	 group by ingdes " +
				"	 order by ingdes desc ", nativeQuery = true)
	public List<Object[]> cercaIngDesPerDies(@Param("ultimDia") Date ultimDia, @Param("diesEnrera") Integer diesEnrera);	

@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 0), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by mac.macrotipusop, mac.descrip, mac.color, year(op.dia)" +
				"	 order by mac.ordre, mac.descrip, year(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerAny2(@Param("cobrat") String cobrat);	

	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
				"	 group by mac.macrotipusop, mac.descrip, mac.color, year(op.dia) " +
				"	 order by mac.ordre, mac.descrip, year(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerAny(@Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);
	
	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
			"	  from operacions op, " +
			"			subtipusop subTip, " +
			"	        tipusop tip, " +
			"	        macrotipusop mac, " +
			"	        tipus " +
			"	 where op.tipus = tipus.tipus " +
			"	   and op.desti = subTip.subtipusop " +
			"	   and subTip.tipusop = tip.tipusop " +
			"	   and tip.macrotipusop = mac.macrotipusop " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and mac.ingdes = :codi " +
			"	   and op.cobrat like :cobrat " +
			"	 group by mac.macrotipusop, mac.descrip, mac.color, year(op.dia) " +
			"	 order by mac.ordre, mac.descrip, year(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerAnyPerIngDes(@Param("codi") String codi, @Param("cobrat") String cobrat);	

	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        macrotipusop mac, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.macrotipusop = mac.macrotipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and tipus.tipus = :codi " +
					"	   and op.cobrat like :cobrat " +
					"	 group by mac.macrotipusop, mac.descrip, mac.color, year(op.dia) " +
					"	 order by mac.ordre, mac.descrip, year(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerAnyPerCategoria(@Param("codi") String codi, @Param("cobrat") String cobrat);	

	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, 1, ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and DATEDIFF(:ultimDia, op.dia) between 0 and :diesEnrera" +
				"	   and op.cobrat = 'S' " +
				"	 group by mac.macrotipusop, mac.descrip, mac.color " +
				"	 order by mac.ordre, mac.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerDies(@Param("ultimDia") Date ultimDia, @Param("diesEnrera") Integer diesEnrera);	

	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
				"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
				"	   and op.cobrat like :cobrat " +
				"	 group by mac.macrotipusop, mac.descrip, mac.color, month(op.dia) " +
				"	 order by mac.ordre, mac.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerMes(@Param("any") Integer any, @Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, " +
			"				ifnull(round(sum( case when (concat(month(op.dia),'', year(op.dia)) = :mesAny) then op.preu / op.factor * tipus.factor " + 
			"               					                                                           else 0 " + 
			"								  end ), 2), 0) , " + 
			"				ifnull(round(sum( case when (concat(month(op.dia),'', year(op.dia)) = :mesAny2) then op.preu / op.factor * tipus.factor " + 
			"               					                                                           else 0 " + 
			"								  end ), 2), 0)  " + 
			"	  from operacions op, " +
			"			subtipusop subTip, " +
			"	        tipusop tip, " +
			"	        macrotipusop mac, " +
			"	        tipus " +
			"	 where op.tipus = tipus.tipus " +
			"	   and op.desti = subTip.subtipusop " +
			"	   and subTip.tipusop = tip.tipusop " +
			"	   and tip.macrotipusop = mac.macrotipusop " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and (concat(month(op.dia),'', year(op.dia)) = :mesAny " +
			"		 or concat(month(op.dia),'', year(op.dia)) = :mesAny2) " +
			"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
			"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
			"	   and op.cobrat like :cobrat " +
			"	 group by mac.macrotipusop, mac.descrip, mac.color " +
			"	 order by mac.ordre, mac.descrip ", nativeQuery = true)
	public List<Object[]> cercaMacroComparaPerMes(@Param("mesAny") String mesAny, @Param("mesAny2") String mesAny2, @Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	

	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
				"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +				
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
				"	 group by mac.macrotipusop, mac.descrip, mac.color, month(op.dia) " +
				"	 order by mac.ordre, mac.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerMesPerIngDes(@Param("ingDes") String ingDes, @Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        macrotipusop mac, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.macrotipusop = mac.macrotipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and tipus.tipus = :codi " +
					"	   and year(op.dia) = :any " +
					"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
					"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
					"	   and op.cobrat like :cobrat " +
					"	 group by mac.macrotipusop, mac.descrip, mac.color, month(op.dia) " +
					"	 order by mac.ordre, mac.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerMesPerCategoria(@Param("codi") String codi, @Param("any") Integer any, @Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	

	@Query( value = "select mac.macrotipusop, mac.descrip, mac.color, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        macrotipusop mac, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.macrotipusop = mac.macrotipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and tipus.tipus = :codi " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by mac.macrotipusop, mac.descrip, mac.color, month(op.dia) " +
					"	 order by mac.ordre, mac.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaMacroPerMesPerCategoriaPerIngDes(@Param("ingDes") String ingDes, @Param("codi") String codi, @Param("any") Integer any, @Param("cobrat") String cobrat);	

}
