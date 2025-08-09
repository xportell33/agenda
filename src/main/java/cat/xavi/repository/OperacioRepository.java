package cat.xavi.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import cat.xavi.model.Operacio;
import cat.xavi.model.ProducteOp;

@Repository
public interface OperacioRepository extends JpaRepository<Operacio, Long> {
//public interface EquipRepository extends CrudRepository<Equip, Long> {
	
	@Query( "select distinct op " +
			"  from Operacio as op " +
////			"		left join op.detallsOp detOp " +
////			"		left join op.personesOp persoOp " +
//			"		left join op.productesOp prodOp " +
//			"		left join prodOp.producte prod " +
//			"		left join prod.varietatProd varProd " +
//			"		left join varProd.familiaProd famProd " +
//			"		left join famProd.subTipusProd subTipProd " +
//			"		left join subTipProd.tipusProd tipProd " +
			" where op.codiop = :codiOp ")
	@Transactional(readOnly = true)
	public Operacio cercaPerId(@Param("codiOp") Long codiOp);
	
	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			"		inner join dest.tipusop tipus " +
			"		inner join tipus.macrotipusop mac " +
			"		inner join op.tipus cat " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
			"	and cat.tipus in :lstCategories " +
			"	and mac.macrotipusop in :lstMacros " +
			"	and op.cobrat like :cobrat " +
			"	and op.cobrat like :vist " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerFiltre(@Param("idCompte") Long idCompte, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi, 
										 @Param("lstCategories") List<String> lstCategories, 
										 @Param("lstMacros") List<Long> lstMacros, @Param("cobrat") String cobrat, @Param("vist") String vist);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			"		inner join op.tipus cat " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
			"	and cat.tipus in :lstCategories " +
			"	and op.cobrat like :cobrat " +
			"	and op.cobrat like :vist " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerCompteDatesCategoriesCobratVist(@Param("idCompte") Long idCompte, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi, 
										 @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat, @Param("vist") String vist);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			"		inner join dest.tipusop tipus " +
			"		inner join tipus.macrotipusop mac " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
			"	and mac.macrotipusop in :lstMacros " +
			"	and op.cobrat like :cobrat " +
			"	and op.cobrat like :vist " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerCompteDatesMacrosCobratVist(@Param("idCompte") Long idCompte, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi, 
															  @Param("lstMacros") List<Long> lstMacros, @Param("cobrat") String cobrat, @Param("vist") String vist);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			"		inner join dest.tipusop tipus " +
			"		inner join tipus.macrotipusop mac " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
			"	and op.cobrat like :cobrat " +
			"	and op.cobrat like :vist " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerCompteDatesCobratVist(@Param("idCompte") Long idCompte, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi, @Param("cobrat") String cobrat, @Param("vist") String vist);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			"		inner join dest.tipusop tipus " +
			"		inner join tipus.macrotipusop mac " +
			"		inner join op.detallsOp detOp " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
			"	and op.cobrat like :cobrat " +
			"	and op.cobrat like :vist " +
			"	and (detOp.tipusdetall = 'Label' and detOp.texte in :lstLabels) " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerCompteDatesCobratVistLabels(@Param("idCompte") Long idCompte, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi, 
															  @Param("cobrat") String cobrat, @Param("vist") String vist, @Param("lstLabels") List<String> lstLabels);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
//			"		left join op.detallsOp detOp " +
//			"		left join op.personesOp persoOp " +
//			"		left join op.productesOp prodOp " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and (:idCompte = 0L OR ori.subtipusop = :idCompte OR ori.subtipusop.lligat = :idCompte " +
			"						OR dest.subtipusop = :idCompte OR dest.subtipusop.lligat = :idCompte) " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaCompteDates(@Param("idCompte") Long idCompte, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi);

	@Query( "select max(op.codiop) + 1 " +
			"  from Operacio as op ")
	@Transactional(readOnly = true)
	public Long nouCodiOp();
	
	@Query( "select count(*) " +
			"  from Operacio as op " +
			" where op.lloc.codilloc = :codilloc " )
	@Transactional(readOnly = true)
	public Integer cercaPerCodiLloc(@Param("codilloc") Long codilloc);

//	@Query( "select distinct cli " +
//			"  from Client as cli " +
//			" 		left join fetch cli.clientLocales as cliLoc " +
//			" where cli.memo = :memo " +
//			"   and cliLoc.id.idIdioma = :idioma ")
//	@Transactional(readOnly = true)
//	public Client cercaPerMemoAmbLocale(@Param("memo") String memo, @Param("idioma") String idioma);

//	public Lloc cercaTots();
//	public Lloc cercaPerId(@Param("codilloc") String codilloc);
	
	@Query( value = "select year(op.dia), month(op.dia), ifnull(sum(op.preu / op.factor * tipus.factor), 0) " +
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
					"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
					"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
					"	   and op.cobrat like :cobrat " +
					"	 group by year(op.dia), month(op.dia) " +
					"	 order by year(op.dia), month(op.dia)	 ", nativeQuery = true)
	public List<Object[]> cercaResumPerAny(@Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			" where op.tipus.tipus = :tipus " +
			"   and month(op.dia) = :mes " +
			"   and year(op.dia) = :any " +			
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerTipusMes(@Param("tipus") String tipus, @Param("mes") Integer mes, @Param("any") Integer any);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			" where (dest.tipusop.tipusop = :tipusop) " +
			"   and month(op.dia) = :mes " +
			"   and year(op.dia) = :any " +			
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerTipusopMes(@Param("tipusop") Long tipusop, @Param("mes") Integer mes, @Param("any") Integer any);
	
	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.origen ori " +
			"		inner join op.desti dest " +
			" where (dest.subtipusop = :subtipusop) " +
			"   and month(op.dia) = :mes " +
			"   and year(op.dia) = :any " +			
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerSubtipusopMes(@Param("subtipusop") Long subtipusop, @Param("mes") Integer mes, @Param("any") Integer any);
	
	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.desti dest " +
			" where (dest.subtipusop = :subtipusop) " +
			"   and year(op.dia) = :any " +			
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerSubtipusopAny(@Param("subtipusop") Long subtipusop, @Param("any") Integer any);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			" where op.lloc.codilloc = :codilloc " +			
			" order by op.dia desc ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerLloc(@Param("codilloc") Long codilloc);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.detallsOp det " +
			" where det.tipusdetall = 'Fix' " +
			"   and det.numero*1 = :codifix " +			
			" order by op.dia desc ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerFix(@Param("codifix") Double codifix);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.detallsOp det " +
			" where det.tipusdetall = 'Prestec' " +
			"   and det.numero*1 = :codi " +			
			" order by op.dia desc ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerPrestec(@Param("codi") Double codi);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			"		inner join op.detallsOp det " +
			" where det.tipusdetall = 'Prestec' " +
			"   and det.numero*1 = :codiPrestec " + 
			"   and op.codiop != :codiOp " +
			"	and op.codiop NOT IN (SELECT preOp.operaciodetall.codiop" +
			"							FROM PrestecOp preOp) " +
			"	and op.codiop NOT IN (SELECT preOp.operaciomaster.codiop " +
			"							FROM PrestecOp preOp) " +
			" order by op.dia desc ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaOperacionsPendentsPerPrestec(@Param("codiOp") Long codiOp, @Param("codiPrestec") Double codiPrestec);
	
	@Query( "select distinct prodOp " +
			"  from ProducteOp as prodOp " +
			" where (prodOp.producte.codi = :codiprod) " +
			" order by prodOp.operacio.dia desc ")
	@Transactional(readOnly = true)
	public List<ProducteOp> cercaPerProducte(@Param("codiprod") Long codiprod);
	
	@Query( "select distinct op " +
			"  from Operacio as op " +
			" where (op.codievent is null or op.codievent != :codi) " +			
			"	and date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaSenseEventPerData(@Param("codi") Integer codi, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi);

	@Query( "select distinct op " +
			"  from Operacio as op " +
			" where op.codievent = :codi " +			
			" order by op.dia ")
	@Transactional(readOnly = true)
	public List<Operacio> cercaPerEsdeveniment(@Param("codi") Integer codi);

	@Query( "select distinct lloc.nom, count(*) " +
			"  from ProducteOp as prodOp " +
			"		inner join prodOp.operacio op " +
			"		inner join op.lloc lloc " +
			" where (prodOp.producte.codi = :codiprod) " +
			" group by lloc.nom " +
			" order by max(prodOp.operacio.dia) desc ")
	@Transactional(readOnly = true)
	public List<Object[]> cercaItemsLlocsPerProducte(@Param("codiprod") Long codiprod);

	@Query( "select max(year(op.dia)) " +
			"  from Operacio as op ")
	@Transactional(readOnly = true)
	public Integer cercaAnyFinal();
}
