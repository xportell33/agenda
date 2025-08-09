package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.FamiliaProd;

@Repository
public interface FamiliaProdRepository extends JpaRepository< FamiliaProd, Long> {
	
	@Query( "select distinct fam " +
			"  from FamiliaProd as fam " +
			" order by fam.ordre ")
	public List<FamiliaProd> cercaTots();

	@Query( "select distinct fam " +
			"  from FamiliaProd as fam " +
			" where fam.codifamilia = :codifamilia ")
	public FamiliaProd cercaPerId(@Param("codifamilia") Long codifamilia);

	@Query( "select distinct fam " +
			"  from Producte as prod " +
			"		inner join prod.productesOp prodOp " +
			"		inner join prodOp.operacio op " +
			"		inner join prod.varietatProd.familiaProd fam " +
			" where op.lloc.codilloc = :codiLloc " +
			" order by fam.ordre ")
	public List<FamiliaProd> cercaPerLloc(@Param("codiLloc") Long codiLloc);

	@Query( "select distinct fam " +
			"  from FamiliaProd as fam " +
			" where fam.subTipusProd.codisubtipus = :subtipusprod " +
			" order by fam.ordre, fam.descrip ")
	public List<FamiliaProd> cercaPerSubTipusProd(@Param("subtipusprod") Long subtipusprod);
}
