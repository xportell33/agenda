package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import cat.xavi.model.Producte;

@Repository
public interface ProducteRepository extends JpaRepository< Producte, Long> {
	
	@Query( "select max(prod.codi) + 1 " +
			"  from Producte as prod ")
	@Transactional(readOnly = true)
	public Long nouCodiProd();
	
	@Query( "select distinct prod " +
			"  from Producte as prod " +
			" order by prod.varietatProd.familiaProd.subTipusProd.tipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.tipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.ordre, " +
			"		   prod.varietatProd.familiaProd.descrip, " +
			"		   prod.varietatProd.ordre, " +
			"		   prod.varietatProd.descrip, " +
			"		   prod.nom, prod.marca, prod.model, prod.envas, prod.mida, prod.quant ")
	public List<Producte> cercaTots();

	@Query( "select distinct prod.marca " +
			"  from Producte as prod " +
			" order by prod.marca ")
	public List<String> cercaTotesMarques();
	
	@Query( "select distinct prod.model " +
			"  from Producte as prod " +
			" order by prod.model ")
	public List<String> cercaTotsModels();
	
	@Query( "select distinct prod.envas " +
			"  from Producte as prod " +
			" order by prod.marca ")
	public List<String> cercaTotsEnvasos();
	
	@Query( "select distinct prod.mida " +
			"  from Producte as prod " +
			" order by prod.mida ")
	public List<String> cercaTotesMides();
	
	@Query( "select distinct prod " +
			"  from Producte as prod " +
			" where (prod.varietatProd.familiaProd.subTipusProd.tipusProd.coditipus = :codiTipus or 0 = :codiTipus) " +
			"	and (prod.varietatProd.familiaProd.subTipusProd.codisubtipus = :codiSubTipus or 0 = :codiSubTipus) " +
			"	and (prod.varietatProd.familiaProd.codifamilia = :codiFamilia or 0 = :codiFamilia) " +
			"	and (prod.varietatProd.codivarietat = :codiVarietat or 0 = :codiVarietat) " +
			"	and (prod.envas = :envas or '' = :envas) " +
			"	and (prod.mida = :mida or prod.mida || ' ' || prod.varietatProd.unitat = :mida or '' = :mida) " +
			"	and (prod.marca = :marca or '' = :marca) " +
			"	and (prod.model = :model or '' = :model) " +
			" order by prod.varietatProd.familiaProd.subTipusProd.tipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.tipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.ordre, " +
			"		   prod.varietatProd.familiaProd.descrip, " +
			"		   prod.varietatProd.ordre, " +
			"		   prod.varietatProd.descrip, " +
			"		   prod.nom, prod.marca, prod.model, prod.envas, prod.mida, prod.quant ")
	public List<Producte> cercaPerTot(@Param("codiTipus") Long codiTipus, @Param("codiSubTipus") Long codiSubTipus, @Param("codiFamilia") Long codiFamilia, @Param("codiVarietat") Long codiVarietat,
									  @Param("envas") String envas, @Param("mida") String mida, @Param("marca") String marca, @Param("model") String model);

	@Query( "select distinct prod " +
			"  from Producte as prod " +
			" where (prod.varietatProd.familiaProd.subTipusProd.tipusProd.coditipus = :codiTipus or 0 = :codiTipus) " +
			"	and (prod.varietatProd.familiaProd.subTipusProd.codisubtipus = :codiSubTipus or 0 = :codiSubTipus) " +
			"	and (prod.varietatProd.familiaProd.codifamilia = :codiFamilia or 0 = :codiFamilia) " +
			"	and (prod.varietatProd.codivarietat = :codiVarietat or 0 = :codiVarietat) " +
			" order by prod.varietatProd.familiaProd.subTipusProd.tipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.tipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.ordre, " +
			"		   prod.varietatProd.familiaProd.descrip, " +
			"		   prod.varietatProd.ordre, " +
			"		   prod.varietatProd.descrip, " +
			"		   prod.nom, prod.marca, prod.model, prod.envas, prod.mida, prod.quant ")
	public List<Producte> cercaPerTotsTipus(@Param("codiTipus") Long codiTipus, @Param("codiSubTipus") Long codiSubTipus, @Param("codiFamilia") Long codiFamilia, @Param("codiVarietat") Long codiVarietat);

	@Query( "select distinct prod " +
			"  from Producte as prod " +
			"		inner join prod.productesOp prodOp " +
			"		inner join prodOp.operacio op " +
			" where op.lloc.codilloc = :codiLloc " +
//			" order by prod.familiaProd.subTipusProd.tipusProd.ordre, " +
//			"		   prod.familiaProd.subTipusProd.ordre, " +
			" order by prod.varietatProd.familiaProd.subTipusProd.tipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.tipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.ordre, " +
			"		   prod.varietatProd.familiaProd.subTipusProd.descrip, " +
			"		   prod.varietatProd.familiaProd.ordre, " +
			"		   prod.varietatProd.familiaProd.descrip, " +
			"		   prod.varietatProd.ordre, " +
			"		   prod.varietatProd.descrip, " +
			"		   prod.nom, prod.marca, prod.model, prod.envas, prod.mida, prod.quant ")
	public List<Producte> cercaPerLloc(@Param("codiLloc") Long codiLloc);

	@Query( "select distinct prod " +
			"  from Producte as prod " +
			" where prod.codi = :codiProd ")
	public Producte cercaPerId(@Param("codiProd") Long codiProd);

	@Query( value = "select p.marca, max(o.dia), sum( case when (p.mida * 1 = 0) then (po.preu / p.quant) else (po.preu / (p.quant * p.mida)) end )/count(*) as preuMig " + 
					"  from productes p left join productesop9 po on (p.codi = po.codiprod) " + 
					" 					left join operacions o on (o.codiop = po.codiop) " +	
					" where p.codivarietat = :codiVarietat " + 
					" 	and DATEDIFF(CURDATE(),o.dia) between 0 and :diesEstadistiques " +
					" group by p.marca " + 
					" order by preuMig ", nativeQuery = true)
	public List<Object[]> cercaEstadPerVarietat(@Param("codiVarietat") Long codiVarietat,@Param("diesEstadistiques")  Integer diesEstadistiques);
}
