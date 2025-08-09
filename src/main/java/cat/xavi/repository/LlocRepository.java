package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import cat.xavi.model.Ciutat;
import cat.xavi.model.Lloc;

@Repository
public interface LlocRepository extends JpaRepository<Lloc, Long> {
	
	@Query( "select distinct lloc " +
			"  from Lloc as lloc " +
			" order by lloc.tipuslloc, lloc.ciutat.ciutat, lloc.nom ")
	@Transactional(readOnly = true)
	public List<Lloc> cercaTotsOrderByTipus();

	@Query( "select distinct lloc " +
			"  from Lloc as lloc " +
			" order by lloc.ciutat.pais, lloc.ciutat.provincia, lloc.ciutat.ciutat, tipuslloc, nom ")
	@Transactional(readOnly = true)
	public List<Lloc> cercaTotsOrderByCiutat();

	@Query( "select distinct lloc " +
			"  from Lloc as lloc " +
			" where lloc.codilloc = :codilloc ")
	@Transactional(readOnly = true)
	public Lloc cercaPerId(@Param("codilloc") Long codilloc);

	@Query( "select distinct lloc " +
			"  from Lloc as lloc " +
			" where lloc.nom = :nom ")
	@Transactional(readOnly = true)
	public Lloc cercaPerNom(@Param("nom") String nom);

	@Query( "select distinct lloc " +
			"  from Lloc as lloc " +
			" where lloc.tipuslloc = :tipuslloc " +
			" order by nom ")
//			" order by lloc.ciutat.pais, lloc.ciutat.provincia, lloc.ciutat.ciutat, nom ")
	@Transactional(readOnly = true)
	public List<Lloc> cercaPerTipusLloc(@Param("tipuslloc") String tipuslloc);

	@Query( "select distinct lloc " +
			"  from Lloc as lloc " +
			" where ('0' = :tipuslloc OR lloc.tipuslloc = :tipuslloc) " +
			"	and (0L = :ciutatlloc OR lloc.ciutat.codiciutat = :ciutatlloc) " +
			" order by nom ")
	@Transactional(readOnly = true)
	public List<Lloc> cercaPerTipusCiutatLloc(@Param("tipuslloc") String tipuslloc, @Param("ciutatlloc") Long ciutatlloc);

	@Query( "select distinct lloc.tipuslloc " +
			"  from Lloc as lloc " +
			" order by tipuslloc ")
	@Transactional(readOnly = true)
	public List<String> cercaTipusLlocs();

	@Query( value="select lloc.tipuslloc, count(*) " +
			"  from Llocs as lloc " +
			" group by lloc.tipuslloc " +
			" order by lloc.tipuslloc " , nativeQuery = true)
	public List<Object[]> cercaItemsTipusLlocs();

	@Query( "select distinct lloc.tipuslloc " +
			"  from Lloc as lloc " +
			" where (0L = :ciutatlloc OR lloc.ciutat.codiciutat = :ciutatlloc) " +
			" order by tipuslloc ")
	@Transactional(readOnly = true)
	public List<String> cercaTipusLlocsPerCiutat(@Param("ciutatlloc") Long ciutatlloc);

	@Query( "select distinct lloc.ciutat " +
			"  from Lloc as lloc " +
			" where ('0' = :tipuslloc OR lloc.tipuslloc = :tipuslloc) " +
			" order by lloc.ciutat.pais, lloc.ciutat.provincia, lloc.ciutat.ciutat ")
	@Transactional(readOnly = true)
	public List<Ciutat> cercaCiutatsPerTipusLloc(@Param("tipuslloc") String tipuslloc);
	
	@Query( "select distinct lloc.ciutat.ciutat, count(*) " +
			"  from Lloc as lloc " +
			" where ('0' = :tipuslloc OR lloc.tipuslloc = :tipuslloc) " +
			" group by lloc.ciutat.ciutat " +
			" order by lloc.ciutat.pais, lloc.ciutat.provincia, lloc.ciutat.ciutat ")
	@Transactional(readOnly = true)
	public List<Object[]> cercaItemsCiutatsPerTipusLloc(@Param("tipuslloc") String tipuslloc);
	
	@Query( "select max(tipRel.tipusOp.tipusop) " +
			"  from TipusRel as tipRel " +
			" where (tipRel.tipuslloc = :tipusLloc) ")
	@Transactional(readOnly = true)
	public Long cercarTipusOpPerTipusLloc(@Param("tipusLloc") String tipusLloc);

}
