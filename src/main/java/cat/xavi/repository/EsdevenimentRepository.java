package cat.xavi.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Esdeveniment;
import cat.xavi.model.OperacioEsdeveniment;

@Repository
public interface EsdevenimentRepository extends JpaRepository< Esdeveniment, Integer> {
	
	@Query( "select distinct ev " +
			"  from Esdeveniment as ev " +
			" order by ev.start ")
	public List<Esdeveniment> cercaTots();

	@Query( "select distinct ev " +
			"  from Esdeveniment as ev " +
//			"		inner join ev.calendari cal " +
			" where ev.codievent = :codievent ")
	public Esdeveniment cercaPerCodiEvent(@Param("codievent") Integer codievent);

	@Query( "select distinct ev " +
			"  from Esdeveniment as ev " +
			" where ev.id = :id ")
	public Esdeveniment cercaPerId(@Param("id") String id);

	@Query( "select distinct ev " +
			"  from Esdeveniment as ev " +
			" where ev.calendari.visible = 'S' " +
			"	and date(ev.start) >= :dataIni " +
			"	and date(ev.start) <= :dataFi " +
			" order by ev.start " )
	public List<Esdeveniment> cercaPerDates(@Param("dataIni") Date start, @Param("dataFi") Date end);

	@Query( "select distinct op " +
			"  from OperacioEsdeveniment as op " +
			" where date(op.dia) >= :dataIni " +
			"	and date(op.dia) <= :dataFi " +
			"	and op.event is null " +
			" order by op.dia ")
	public List<OperacioEsdeveniment> cercaTotPerDates(@Param("dataIni") Date start, @Param("dataFi") Date end);

}
