package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.ProducteOp;

@Repository
public interface ProducteOpRepository extends JpaRepository< ProducteOp, Long> {
	
	@Query( "select distinct prodOp " +
			"  from ProducteOp as prodOp " +
//			"		left join prodOp.producte prod " +
//			"		left join prod.varietatProd varProd " +
//			"		left join varProd.familiaProd famProd " +
//			"		left join famProd.subTipusProd subTipProd " +
//			"		left join subTipProd.tipusProd tipProd " +
//			" where prodOp.producte.codi = :codiprod " +
//			"	and prodOp.operacio.codiop = :codiop" )
			" where prodOp.codiprodop = :codiprodop" )
	public ProducteOp cercaPerId(@Param("codiprodop") Long codiprodop);

	@Query( "select distinct prodOp " +
			"  from ProducteOp as prodOp " +
//			" where prodOp.operacio.codiop = :codiop")
			" where prodOp.operacio.codiop = :codiop" + 
			" order by prodOp.producte.varietatProd.familiaProd.subTipusProd.tipusProd.ordre, " + 
			"		prodOp.producte.varietatProd.familiaProd.subTipusProd.ordre, " + 
			"		prodOp.producte.varietatProd.familiaProd.ordre, " + 
			"		prodOp.producte.varietatProd.ordre ")
	public List<ProducteOp> cercaPerOperacio(@Param("codiop") Long codiop);

	@Query( "select distinct prodOp " +
			"  from ProducteOp prodOp " +
//			"		inner join prodOp.producte prod " +
//			"		inner join prodOp.operacio op " +
			" where prodOp.operacio.lloc.codilloc = :codiLloc " + 
			" order by prodOp.producte.varietatProd.familiaProd.subTipusProd.tipusProd.ordre, " + 
			"		prodOp.producte.varietatProd.familiaProd.subTipusProd.ordre, " + 
			"		prodOp.producte.varietatProd.familiaProd.ordre, " + 
			"		prodOp.producte.varietatProd.ordre, " +
			"		prodOp.producte.nom, " +
			"		prodOp.operacio.dia desc ")
	public List<ProducteOp> cercaPerLloc(@Param("codiLloc") Long codiLloc);

//	@Query( value= "select prod.* " +
//			"  from productesop9 prodOp join productes prod on (prodOp.codiprod = prod.codi) " +
//			"		 join operacions op on (prodOp.codiop = op.codiop)  " +
//			" where op.codilloc = :codiLloc " + 
//			" order by prod.codivarietat ", nativeQuery = true)
	@Query( "select prodOp.preu " +
			"  from ProducteOp prodOp " +
//			"		inner join prodOp.producte prod " +
//			"		inner join prodOp.operacio op " +
			" where prodOp.operacio.lloc.codilloc = :codiLloc " + 
			" 	and prodOp.producte.codi = :codiProd " + 
			" order by prodOp.operacio.dia desc ")
	public List<Double> cercaUltimPreuProductePerLloc(@Param("codiLloc") Long codiLloc, @Param("codiProd") Long codiProd);

	@Query( "select prodOp.preu " +
			"  from ProducteOp prodOp " +
			" where prodOp.producte.codi = :codiProd " + 
			" order by prodOp.operacio.dia desc ")
	public List<Double> cercaUltimPreuProducte(@Param("codiProd") Long codiProd);
}
