package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Ciutat;

@Repository
public interface CiutatRepository extends JpaRepository< Ciutat, Long> {
	
	@Query( "select ciu " +
			"  from Ciutat as ciu " +
			" order by ciu.ciutat ")
	public List<Ciutat> cercaTotes();

}
