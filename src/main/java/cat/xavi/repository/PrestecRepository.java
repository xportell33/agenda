package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Prestec;

@Repository
public interface PrestecRepository extends JpaRepository< Prestec, Long> {
	
	@Query( "select distinct pre " +
			"  from Prestec as pre " +
			"  order by pre.estat, pre.diafi desc ")
	public List<Prestec> cercaTots();
	
//	@Query( value = "select pre.codiprestec, pre.descrip, pre.persona, pre.estat, " +
//			"		ifnull(sum(CASE WHEN ori.credit = 'P' THEN  op.preu / op.factor " +
//			"						  					  ELSE	op.preu / op.factor * -1 " +
//                    "                  END), 0)  " +
//					"  from operacions op, " +
//					"		subtipusop ori, " +
//					"		detallop9 det, " +
//					"		prestecs pre " +
//					" where op.codiop = det.codiop " +
//					"	and op.origen = ori.subtipusop " +
//					"	and det.tipusdetall = 'Prestec' " +
//					"   and det.numero*1 = pre.codiprestec " +
//					" group by pre.codiprestec, pre.descrip, pre.persona, pre.estat " +
//					" order by pre.estat, pre.diafi desc ", nativeQuery = true)	
	@Query( value = "select pre.codiprestec, pre.descrip, pre.persona, pre.estat, " +
					"		ifnull(sum( if (op.origen = 83, op.preu/ op.factor, op.preu/ op.factor * -1) ), 0) " +
					"  from prestecs pre left join detallop9 det on (det.numero*1 = pre.codiprestec and det.tipusdetall = 'Prestec') " +
					"					 left join operacions op on (op.codiop = det.codiop) " +
					" group by pre.codiprestec, pre.descrip, pre.persona, pre.estat " +
					" order by pre.estat, pre.diafi desc ", nativeQuery = true)
	public List<Object[]> cercaTotsAmbTotals();
	
	@Query( "select distinct pre " +
			"  from Prestec as pre " +
			" where pre.estat = 'Pendent' " +
			"  order by pre.diafi desc ")
	public List<Prestec> cercaTotsActius();

	@Query( "select distinct pre " +
			"  from Prestec as pre " +
			" where pre.codiprestec = :codiprestec ")
	public Prestec cercaPerId(@Param("codiprestec") Long codiprestec);

}
