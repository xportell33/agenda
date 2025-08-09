package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Fixes;

@Repository
public interface FixesRepository extends JpaRepository< Fixes, Long> {
	
	@Query( "select distinct fix " +
			"  from Fixes as fix " +
			" where fix.actiu = 'S' ")
	public List<Fixes> cercaTotsActius();

	@Query( "select distinct fix " +
			"  from Fixes as fix " +
			" where fix.actiu = 'N' " +
			" order by fix.desti.tipusop.ordre, fix.desti.ordre, fix.desti.descrip")
	public List<Fixes> cercaTotsInactius();

	@Query( "select distinct fix " +
			"  from Fixes as fix " +
			" where fix.codifix = :codifix ")
	public Fixes cercaPerId(@Param("codifix") Long codifix);

}
