package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Persona;

@Repository
public interface PersonaRepository extends JpaRepository< Persona, Long> {
	
	@Query( "select distinct per " +
			"  from Persona as per " +
			" where per.actiu = 1 " +
			" order by per.nom, per.cognom1 ")
	public List<Persona> cercaTotesActives();

	@Query( "select distinct per " +
			"  from Persona as per " +
			" where per.codiperso = :codiperso ")
	public Persona cercaPerId(@Param("codiperso") Long codiperso);

}
