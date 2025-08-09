package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.VarietatProd;

@Repository
public interface VarietatProdRepository extends JpaRepository< VarietatProd, Long> {
	
	@Query( "select distinct var " +
			"  from VarietatProd as var " +
			" order by var.familiaProd.subTipusProd.tipusProd.ordre, var.familiaProd.subTipusProd.ordre, var.familiaProd.ordre, var.ordre ")
	public List<VarietatProd> cercaTots();

	@Query( value = "select distinct var.codivarietat, tip.descrip as text1, sub.descrip as text2, fam.descrip as text3, var.descrip as text4 " +
					"  from VarietatProd var, " +
					"		FamiliaProd fam, " +
					"	    subTipusProd sub, " +
					"	    tipusProd tip " +
					" where var.codifamilia = fam.codifamilia " +
					"	and fam.codisubtipus = sub.codisubtipus " +
					"	and sub.coditipus = tip.coditipus " +
					" order by tip.ordre, sub.ordre, fam.ordre, var.ordre", nativeQuery = true)
	public List<Object[]> cercaTotsItems();	
	
	@Query( "select distinct var " +
			"  from VarietatProd as var " +
			" where var.codivarietat = :codivarietat ")
	public VarietatProd cercaPerId(@Param("codivarietat") Long codivarietat);

	@Query( "select distinct var " +
			"  from VarietatProd as var " +
			" where var.familiaProd.codifamilia = :codifamilia " +
			" order by var.ordre ")
	public List<VarietatProd> cercaPerFamiliaProd(@Param("codifamilia") Long codifamilia);

}
