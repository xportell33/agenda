package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Parametre;

@Repository
public interface ParametreRepository extends JpaRepository< Parametre, Integer> {
	
	@Query( "select distinct par " +
			"  from Parametre as par ")
	public List<Parametre> cercaTots();

	@Query( "select distinct par " +
			"  from Parametre as par " +
			" where par.parametre = :id ")
	public Parametre cercaPerId(@Param("id") String id);

}
