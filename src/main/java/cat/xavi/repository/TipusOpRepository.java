package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.form.pojo.EstadItem;
import cat.xavi.model.TipusOp;

@Repository
public interface TipusOpRepository extends JpaRepository< TipusOp, Long> {
//public interface EquipRepository extends CrudRepository<Equip, Long> {
	
	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" where tip.tipusop = :tipusOp ")
	public TipusOp cercaPerId(@Param("tipusOp") Long tipusOp);

	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" where tip.macrotipusop.macrotipusop = :macroOp ")
	public List<TipusOp> cercaPerMacroOp(@Param("macroOp") Long macroOp);

	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" where tip.principal = 'S' " +
//			"	and tip.estat = 'A' " +
			"	and substring(tip.idusuari,1,1) in ('X', 'J') " +
			" order by tip.estat, tip.ordre ")
	public List<TipusOp> cercaTipusOrigens();
	
	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" order by tip.estat, tip.ordre ")
	public List<TipusOp> cercaTipusDestins();
	
	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" where tip.estat = 'A' " +
			" order by tip.ordre ")
	public List<TipusOp> cercaTipusDestinsActius();
	
	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" 		inner join fetch tip.subTipusOps as subTip " +
			" where tip.principal = 'S' " +
			"	and tip.estat = 'A' " +
			"	and subTip.credit in ('E', 'B', 'C', 'D') " +
			"	and subTip.estat = 'A' " +
			"	and subTip.lligat = null " +
			"	and substring(tip.idusuari,1,1) in ('X', 'J') " +
			" order by tip.ordre, subTip.ordre ")
	public List<TipusOp> cercaTipusComptes();

	@Query( "select distinct tip " +
			"  from Fixes as fix " +
			" 		inner join fix.desti as subTip " +
			" 		inner join subTip.tipusop as tip " +
			" where fix.actiu = 'S' " +
			" order by tip.ordre ")
	public List<TipusOp> cercaTipusFixes();

//	@Query( value ="select op " +
//			"  from Operacio as op " +
//			"		inner join op.origen ori " +
//			"		inner join op.desti dest " +
////			"		left join op.detallsOp detOp " +
////			"		left join op.personesOp persoOp " +
////			"		left join op.productesOp prodOp " +
//			" where op.dia BETWEEN :dataIni AND :dataFi " +
//			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
//			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
//			" order by op.dia ", nativeQuery = true)
					
	@Query( "select distinct tip " +
			"  from TipusOp as tip " +
			" where tip.estat = 'A' " +
			" order by tip.ordre ")
	public List<TipusOp> cercaTipusOpPerMes(@Param("tipusOp") Integer any);

	@Query( value = "select subTip.tipusop, tip.descrip, year(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, year(op.dia) " +
					"	 order by tip.ordre, tip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerAny(@Param("cobrat") String cobrat);	
	
	@Query( value = "select subTip.tipusop, tip.descrip, year(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
				"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, year(op.dia) " +
				"	 order by tip.ordre, tip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerAnyPerIngDes(@Param("ingDes") String ingDes, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, year(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and tipus.tipus = :idCat " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, year(op.dia) " +
				"	 order by tip.ordre, tip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerAnyPerCategoria(@Param("idCat") String idCat, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, year(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and tip.macrotipusop = :codiMacro " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, year(op.dia) " +
				"	 order by tip.ordre, tip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerAnyPerMacro(@Param("codiMacro") Integer codiMacro, @Param("cobrat") String cobrat);	
	
	@Query( value = "select subTip.tipusop * 1, tip.descrip, '666666', year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 0), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and tip.macrotipusop = :codiMacro " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, year(op.dia) " +
				"	 order by tip.ordre, tip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerAnyPerMacro2(@Param("codiMacro") Integer codiMacro, @Param("cobrat") String cobrat);	
	
	
	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
					"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMes(@Param("any") Integer any, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
				"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
				"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerIngDes(@Param("ingDes") String ingDes, @Param("any") Integer any, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and tipus.tipus = :idCat " +
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
				"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerCategoria(@Param("idCat") String idCat, @Param("any") Integer any, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and tipus.tipus = :idCat " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
					"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerCategoriaPerIngDes(@Param("ingDes") String ingDes, @Param("idCat") String idCat, @Param("any") Integer any, @Param("cobrat") String cobrat);		

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and tip.macrotipusop = :codiMacro " +
					"	   and year(op.dia) = :any " +
					"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
					"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerMacro(@Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select subTip.tipusop, tip.descrip, null, " +
			"				ifnull(round(sum( case when (concat(month(op.dia),'', year(op.dia)) = :mesAny) then op.preu / op.factor * tipus.factor " + 
			"               					                                                           else 0 " + 
			"								  end ), 2), 0) , " + 
			"				ifnull(round(sum( case when (concat(month(op.dia),'', year(op.dia)) = :mesAny2) then op.preu / op.factor * tipus.factor " + 
			"               					                                                           else 0 " + 
			"								  end ), 2), 0)  " + 
			"	  from operacions op, " +
			"			subtipusop subTip, " +
			"	        tipusop tip, " +
			"	        tipus " +
			"	 where op.tipus = tipus.tipus " +
			"	   and op.desti = subTip.subtipusop " +
			"	   and subTip.tipusop = tip.tipusop " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and tip.macrotipusop = :codiMacro " +
			"	   and (concat(month(op.dia),'', year(op.dia)) = :mesAny " +
			"		 or concat(month(op.dia),'', year(op.dia)) = :mesAny2) " +
			"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
			"	   and op.cobrat like :cobrat " +
			"	 group by subTip.tipusop, tip.descrip " +
			"	 order by tip.ordre, tip.descrip	 ", nativeQuery = true)
	public List<Object[]> cercaTipusComparaPerMesPerMacro(@Param("mesAny") String mesAny, @Param("mesAny2") String mesAny2, @Param("codiMacro") Integer codiMacro, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and tip.macrotipusop = :codiMacro " +
					"	   and year(op.dia) = :any " +
					"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
					"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerMacroPerIngDes(@Param("ingDes") String ingDes, @Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and tip.macrotipusop = :codiMacro " +
				"	   and tipus.tipus = :idCat " +
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
				"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerMacroPerCategoria(@Param("idCat") String idCat, @Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("cobrat") String cobrat);	

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and tip.macrotipusop = :codiMacro " +
					"	   and tipus.tipus = :idCat " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, month(op.dia) " +
					"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaTipusPerMesPerMacroPerCategoriaPerIngDes(@Param("ingDes") String ingDes, @Param("idCat") String idCat, @Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("cobrat") String cobrat);	
	
}
