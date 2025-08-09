package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Contacte;

@Repository
public interface ContacteRepository extends JpaRepository< Contacte, Long> {
	
	@Query( "select con " +
			"  from Contacte as con " +
			" order by con.nom, con.cognoms ")
	public List<Contacte> cercaTots();

	@Query( "select distinct con " +
			"  from Contacte as con " +
			" where con.codicontacte = :codiContacte ")
	public Contacte cercaPerCodi(@Param("codiContacte") Long codiContacte);

	@Query( "select distinct con " +
			"  from Contacte as con " +
			" where con.resourcename = :resourceName ")
	public Contacte cercaPerResourceName(@Param("resourceName") String resourceName);

}
