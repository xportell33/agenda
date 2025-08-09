package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Viatge;

@Repository
public interface ViatgeRepository extends JpaRepository< Viatge, Long> {
	
	@Query( "select distinct via " +
			"  from Viatge as via " +
			" order by diaini desc ")
	public List<Viatge> cercaTots();

	@Query( "select distinct via " +
			"  from Viatge as via " +
			" where via.codiviatge = :codiviatge ")
	public Viatge cercaPerId(@Param("codiviatge") Long codiviatge);

}
