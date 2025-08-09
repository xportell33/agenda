package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.TipusProd;

@Repository
public interface TipusProdRepository extends JpaRepository< TipusProd, Long> {
	
	@Query( "select distinct tip " +
			"  from TipusProd as tip " +
			" order by tip.ordre ")
	public List<TipusProd> cercaTots();

	@Query( "select distinct tip " +
			"  from TipusProd as tip " +
			" where tip.coditipus = :tipusProd ")
	public TipusProd cercaPerId(@Param("tipusProd") Long tipusProd);
	
//	@Query( "select distinct tip " +
//			"  from Producte as prod " +
//			"		left join prod.productesOp prodOp " +
//			"		left join prodOp.operacio op " +
//			"		left join prod.varietatProd var " +
//			"		left join var.familiaProd fam " +
//			"		left join fam.subTipusProd subTipus " +
//			"		left join subTipus.tipusProd tip " +
//	@Query( "select distinct tip " +
//			"  from TipusProd as tip " +
//			"		inner join tip.subTipusProd subTip " +
//			"		inner join subTip.familiesProd fam " +
//			"		inner join fam.varietatsProd var " +
//			"		inner join var.productes prod " +
//			"		inner join prod.productesOp prodOp " +
//			"		inner join prodOp.operacio op " +
//			" where op.lloc.codilloc = :codiLloc " +
//			" order by tip.ordre ")	
	@Query( "select distinct tip " +
					"  from Producte as prod " +
					"		inner join prod.productesOp prodOp " +
					"		inner join prodOp.operacio op " +
					"		inner join prod.varietatProd.familiaProd.subTipusProd.tipusProd tip " +
					" where op.lloc.codilloc = :codiLloc " +
					" order by tip.ordre ")
	public List<TipusProd> cercaPerLloc(@Param("codiLloc") Long codiLloc);
}
