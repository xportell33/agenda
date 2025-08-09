package cat.xavi.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.SubTipusProd;

@Repository
public interface SubTipusProdRepository extends JpaRepository< SubTipusProd, Long> {
	
	@Query( "select distinct stip " +
			"  from SubTipusProd as stip " +
			" order by stip.ordre ")
	public List<SubTipusProd> cercaTots();

	@Query( "select distinct stip " +
			"  from SubTipusProd as stip " +
			" where stip.codisubtipus = :subTipusProd ")
	public SubTipusProd cercaPerId(@Param("subTipusProd") Long subTipusProd);

	@Query( "select distinct stip " +
			"  from SubTipusProd as stip " +
			" where stip.tipusProd.coditipus = :tipusProd" +
			" order by stip.ordre ")
	public List<SubTipusProd> cercaPerTipusProd(@Param("tipusProd") Long tipusProd);

	@Query( "select distinct subtip " +
			"  from Producte as prod " +
			"		inner join prod.productesOp prodOp " +
			"		inner join prodOp.operacio op " +
			"		inner join prod.varietatProd.familiaProd.subTipusProd subtip " +
			" where op.lloc.codilloc = :codiLloc " +
			" order by subtip.ordre ")
	public List<SubTipusProd> cercaPerLloc(@Param("codiLloc") Long codiLloc);
	
	@Query( value = "select stip.codisubtipus, stip.descrip, ifnull(round(sum(prodOp.preu * prodOp.quant), 0), 0) " +
			"	  from SubTipusProd stip " +
			"				 join familiaProd fam on (fam.codisubtipus = stip.codisubtipus) " +
			"				 join varietatProd var on (var.codiFamilia = fam.codiFamilia) " +
			"				 join productes prod on (prod.codiVarietat = var.codiVarietat) " +
			"				 join productesOp9 prodOp on (prodOp.codiProd = prod.codi) " +
			"				 join operacions op on (op.codiOp = prodOp.codiOp " +
			"											and date(op.dia) >= :dataIni " +
			"											and date(op.dia) <= :dataFi " +			
			"										   and op.cobrat = 'S' ) " +
			"	 where stip.coditipus = :tipusProd " + 
			"	 group by stip.codisubtipus " +
			"	 order by stip.ordre desc ", nativeQuery = true)
	public List<Object[]> cercaDespesesPerTipusProdPeriode(@Param("tipusProd") Long tipusProd, @Param("dataIni") Date dataIni, @Param("dataFi") Date dataFi);	

}
