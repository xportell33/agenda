package cat.xavi.repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.SubTipusOp;

@Repository
public interface SubTipusOpRepository extends JpaRepository< SubTipusOp, Long> {
//public interface EquipRepository extends CrudRepository<Equip, Long> {
	
	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" where subTip.subtipusop = :subTipusOp ")
	public SubTipusOp cercaPerId(@Param("subTipusOp") Long subTipusOp);

	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" where subTip.tipusop.tipusop = :tipusOp ")
	public List<SubTipusOp> cercaPerTipusOp(@Param("tipusOp") Long tipusOp);
	
	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" 		left join fetch subTip.tipusop as tip " +
			" where tip.principal = 'S' " +
			"	and subTip.credit in ('E', 'B', 'C', 'P') " +
			"	and subTip.lligat = null " +
			"	and substring(tip.idusuari,1,1) in ('X', 'J') " +
			" order by tip.ordre, subTip.ordre ")
	public List<SubTipusOp> cercaComptes();

	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" 		left join fetch subTip.tipusop as tip " +
			" where tip.principal = 'S' " +
			"	and tip.estat = 'A' " +
			"	and subTip.credit in ('E', 'B', 'C', 'P') " +
			"	and subTip.estat = 'A' " +
			"	and subTip.lligat = null " +
			"	and substring(tip.idusuari,1,1) in ('X', 'J') " +
			" order by tip.ordre, subTip.ordre ")
	public List<SubTipusOp> cercaComptesActius();
	
	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" 		left join fetch subTip.tipusop as tip " +
			" where tip.principal = 'S' " +
//			"	and tip.estat = 'A' " +
//			"	and subTip.estat = 'A' " +
			"	and substring(tip.idusuari,1,1) in ('X', 'J', 'M') " +
			" order by subTip.estat, tip.ordre, subTip.ordre ")
	public List<SubTipusOp> cercaComptesOrigen();
	
	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" 		left join fetch subTip.tipusop as tip " +
			" where tip.tipusop = :tipusOp " +
			" order by tip.ordre, subTip.estat, subTip.ordre ")
	public List<SubTipusOp> cercaDestinsPerTipusOp(@Param("tipusOp") Long tipusOp);
	
	@Query( "select distinct subTip " +
			"  from SubTipusOp as subTip " +
			" 		left join fetch subTip.tipusop as tip " +
			" where subTip.estat = 'A' " +
			"	and tip.tipusop = :tipusOp " +
			" order by tip.ordre, subTip.ordre ")
	public List<SubTipusOp> cercaDestinsActiusPerTipusOp(@Param("tipusOp") Long tipusOp);
	
//	@Query( value = "select ifnull(round(sum(opOri.preu * SIGN(opOri.factor)),2), 0)  " +
	@Query( value = "select ifnull(round(sum(opOri.preu / CASE WHEN (subOri.factor != 1) THEN SIGN(opOri.factor) ELSE opOri.factor END),2), 0)  " +
					"	  FROM operacions opOri, " +
					"		   subTipusOp subOri " +
					"	 WHERE date(opOri.dia) <= :dataFi " +
					"	   AND opOri.cobrat = 'S' " +
					"	   AND (subOri.subtipusop = :idCompte OR subOri.lligat = :idCompte) " +
					"	   AND opOri.origen = subOri.subtipusop ", nativeQuery = true)
	public BigDecimal cercaSaldoCompteOrigenPerDataFi(@Param("idCompte") Long idCompte, @Param("dataFi") Date dataFi);

//	@Query( value = "select ifnull(round(sum(opDesti.preu * SIGN(opDesti.factor)),2), 0) " +
	@Query( value = "select ifnull(round(sum(opDesti.preu / CASE WHEN (subDesti.factor != 1) THEN SIGN(opDesti.factor) ELSE opDesti.factor END),2), 0) " +
					"	  FROM operacions opDesti, " +
					"		   subTipusOp subDesti " +
					"	 WHERE date(opDesti.dia) <= :dataFi " +
					"	   AND opDesti.cobrat = 'S' " +
					"	   AND (subDesti.subtipusop = :idCompte OR subDesti.lligat = :idCompte) " +
					"	   AND opDesti.desti = subDesti.subtipusop ", nativeQuery = true)
	public BigDecimal cercaSaldoCompteDestiPerDataFi(@Param("idCompte") Long idCompte, @Param("dataFi") Date dataFi);
	
	@Query( value = "select ifnull(round(sum(opOri.preu / opOri.factor),2), 0)  " +
				"	  FROM operacions opOri, " +
				"		   subTipusOp subOri " +
				"	 WHERE date(opOri.dia) <= :dataFi " +
				"	   AND opOri.cobrat = 'S' " +
				"	   AND (subOri.subtipusop = :idCompte OR subOri.lligat = :idCompte) " +
				"	   AND opOri.origen = subOri.subtipusop ", nativeQuery = true)
	public BigDecimal cercaSaldoEurosCompteOrigenPerDataFi(@Param("idCompte") Long idCompte, @Param("dataFi") Date dataFi);
	
	@Query( value = "select ifnull(round(sum(opDesti.preu / opDesti.factor),2), 0) " +
				"	  FROM operacions opDesti, " +
				"		   subTipusOp subDesti " +
				"	 WHERE date(opDesti.dia) <= :dataFi " +
				"	   AND opDesti.cobrat = 'S' " +
				"	   AND (subDesti.subtipusop = :idCompte OR subDesti.lligat = :idCompte) " +
				"	   AND opDesti.desti = subDesti.subtipusop ", nativeQuery = true)
	public BigDecimal cercaSaldoEurosCompteDestiPerDataFi(@Param("idCompte") Long idCompte, @Param("dataFi") Date dataFi);
	
	@Query( value = "select count(*) " +
				"	  FROM operacions op " +
				"	 WHERE date(op.dia) >= :dataInici " +
				"	   AND date(op.dia) <= :dataFi " +
				"	   AND op.cobrat = 'S' " +
				"	   AND (op.origen = :idCompte OR op.desti = :idCompte) ", nativeQuery = true)
	public Long cercaCountOperacionsPerDates(@Param("idCompte") Long idCompte, @Param("dataInici") Date dataInici, @Param("dataFi") Date dataFi);
	
//	@Query( "select sum(op.preu / op.factor) " +
//			"  from Operacio as op " +
//			"		inner join op.origen ori " +
//			"		inner join ori.tipusop tip " +
//			" where op.dia < :dataIni " +
//			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte) " +
//			"	and tip.idusuari = 'X' " )
//	@Transactional(readOnly = true)
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor),2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAny(@Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor),2), 0) " +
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
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerIngDes(@Param("ingDes") String ingDes, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and op.tipus = :idCat " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerCategoria(@Param("idCat") String idCat, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and mac.macrotipusop = tip.macrotipusop " +
				"	   and mac.macrotipusop = :codiMacro " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerMacro(@Param("codiMacro") Integer codiMacro, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and mac.macrotipusop = tip.macrotipusop " +
				"	   and mac.macrotipusop = :codiMacro " +
				"	   and op.tipus = :idCat " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerMacroPerCategoria(@Param("idCat") String idCat, @Param("codiMacro") Integer codiMacro, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.tipusop = :tipusOp " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerTipus(@Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, '748723', year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.tipusop = :tipusOp " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerTipus2(@Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.tipusop = :tipusOp " +
				"	   and op.tipus = :idCat " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, year(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerAnyPerTipusPerCategoria(@Param("idCat") String idCat, @Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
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
			"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
			"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMes(@Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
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
				"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerIngDes(@Param("ingDes") String ingDes, @Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and op.tipus = :idCat " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerCategoria(@Param("idCat") String idCat, @Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and op.tipus = :idCat " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerCategoriaPerIngDes(@Param("ingDes") String ingDes, @Param("idCat") String idCat, @Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and mac.macrotipusop = tip.macrotipusop " +
				"	   and mac.macrotipusop = :codiMacro " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerMacro(@Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        macrotipusop mac, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and mac.macrotipusop = tip.macrotipusop " +
					"	   and mac.macrotipusop = :codiMacro " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerMacroPerIngDes(@Param("ingDes") String ingDes, @Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and mac.macrotipusop = tip.macrotipusop " +
				"	   and mac.macrotipusop = :codiMacro " +
				"	   and op.tipus = :idCat " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerMacroPerCategoria(@Param("idCat") String idCat, @Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.tipusop = :tipusOp " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerTipus(@Param("tipusOp") Integer tipusOp, @Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, null, " +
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
			"	   and tip.tipusop = :tipusOp " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and (concat(month(op.dia),'', year(op.dia)) = :mesAny " +
			"		 or concat(month(op.dia),'', year(op.dia)) = :mesAny2) " +
			"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
			"	   and op.cobrat like :cobrat " +
			"	 group by subTip.subtipusop, subTip.descrip " +
			"	 order by subTip.ordre, subTip.descrip 	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusComparaPerMesPerTipus(@Param("mesAny") String mesAny, @Param("mesAny2") String mesAny2, @Param("tipusOp") Integer tipusOp, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.tipusop = :tipusOp " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and year(op.dia) = :any " +
					"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerTipusPerIngDes(@Param("ingDes") String ingDes, @Param("tipusOp") Integer tipusOp, @Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);		
	
	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.tipusop = :tipusOp " +
				"	   and op.tipus = :idCat " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and op.cobrat like :cobrat " +
				"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
				"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerTipusPerCategoria(@Param("idCat") String idCat, @Param("tipusOp") Integer tipusOp, @Param("any") Integer any, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.tipusop = :tipusOp " +
					"	   and op.tipus = :idCat " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerTipusPerCategoriaPerIngDes(@Param("ingDes") String ingDes, @Param("idCat") String idCat, @Param("tipusOp") Integer tipusOp, @Param("any") Integer any, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        macrotipusop mac, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and op.tipus = :idCat " +
					"	   and mac.macrotipusop = tip.macrotipusop " +
					"	   and mac.macrotipusop = :codiMacro " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and (('Ingressos' = :ingDes and op.factor > 0) " +
					"		 or ('Despeses' = :ingDes and op.factor <= 0)) " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaSubtipusPerMesPerMacroPerCategoriaPerIngDes(@Param("ingDes") String ingDes, @Param("idCat") String idCat, @Param("codiMacro") Integer codiMacro, @Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select cat.ingdes, cat.tipus, cat.desc, cat.color, cat.lletra, year(op.dia), ifnull(round(sum(op.preu / op.factor * cat.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus cat " +
					"	 where op.tipus = cat.tipus " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and op.cobrat like :cobrat " +
					"	 group by cat.ingdes, cat.tipus, cat.desc, year(op.dia) " +
					"	 order by cat.ordre, cat.desc, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatCategoriaPerTotsAnys(@Param("cobrat") String cobrat);
	
	@Query( value = "select cat.tipus, cat.desc, subTip.tipusop, tip.descrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * cat.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus cat " +
					"	 where op.tipus = cat.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and op.tipus = :codiCat " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, year(op.dia) " +
					"	 order by tip.ordre, tip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatTipusPerTotsAnysCategoria(@Param("codiCat") String codiCat, @Param("cobrat") String cobrat);
	
	@Query( value = "select subTip.tipusop, tip.descrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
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
	public List<Object[]> cercaQuantitatTipusPerTotsAnys(@Param("cobrat") String cobrat);

	@Query( value = "select subTip.tipusop, tip.descrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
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
	public List<Object[]> cercaQuantitatTipusPerAny(@Param("any") Integer any, @Param("cobrat") String cobrat);
	
	@Query( value = "select cat.tipus, cat.desc, subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * cat.factor), 2), 0) " +
					"  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus cat " +
					"	 where op.tipus = cat.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and op.tipus = :codiCat " +
					"	   and tip.tipusop = :tipusOp " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and op.cobrat like :cobrat " +
					"	 group by cat.tipus, cat.desc, subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip, year(op.dia) " +
					"	 order by cat.tipus, cat.desc, subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatSubTipusPerTotsAnysCategoriaTipus(@Param("codiCat") String codiCat, @Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip as subTipDescrip, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.tipusop = :tipusOp " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip, year(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, year(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatSubTipusPerTotsAnysTipus(@Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);

	@Query( value = "select subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus " +
					"	 where op.tipus = tipus.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.tipusop = :tipusOp " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatSubTipusPerAnyTipus(@Param("any") Integer any, @Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);
	
	@Query( value = "   select cat.ingdes, cat.tipus, cat.desc, cat.color, cat.lletra, month(op.dia), ifnull(round(sum(op.preu / op.factor * cat.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus cat " +
					"	 where op.tipus = cat.tipus " +
					"	   and cat.ingdes <> 'Mixt' " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by cat.ingdes, cat.tipus, cat.desc, month(op.dia) " +
					"	 order by cat.ordre, cat.desc, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatCategoriaPerAny(@Param("any") Integer any, @Param("cobrat") String cobrat);

	@Query( value = "select cat.tipus, cat.desc, subTip.tipusop, tip.descrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * cat.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus cat " +
					"	 where op.tipus = cat.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and cat.tipus = :tipus " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by cat.tipus, cat.desc, subTip.tipusop, tip.descrip, month(op.dia) " +
					"	 order by tip.ordre, tip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatTipusPerAnyCategoria(@Param("any") Integer any, @Param("tipus") String tipus, @Param("cobrat") String cobrat);

	@Query( value = "select cat.tipus, cat.desc, subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip as subTipDescrip, month(op.dia), ifnull(round(sum(op.preu / op.factor * cat.factor), 2), 0) " +
					"	  from operacions op, " +
					"			subtipusop subTip, " +
					"	        tipusop tip, " +
					"	        tipus cat " +
					"	 where op.tipus = cat.tipus " +
					"	   and op.desti = subTip.subtipusop " +
					"	   and subTip.tipusop = tip.tipusop " +
					"	   and tip.tipusop = :tipusOp " +
					"	   and cat.tipus = :tipus " +
					"	   and substring(op.tipus,1,1) <> 'M' " +
					"	   and year(op.dia) = :any " +
					"	   and op.cobrat like :cobrat " +
					"	 group by cat.tipus, cat.desc, subTip.tipusop, tip.descrip, subTip.subtipusop, subTip.descrip, month(op.dia) " +
					"	 order by subTip.ordre, subTip.descrip, month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaQuantitatSubTipusPerAnyCategoriaTipus(@Param("any") Integer any, @Param("tipus") String tipus, @Param("tipusOp") Integer tipusOp, @Param("cobrat") String cobrat);
	
} 
