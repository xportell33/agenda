package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.PersonaOp;

@Repository
public interface PersonaOpRepository extends JpaRepository< PersonaOp, Long> {
	
	@Query( "select distinct perOp " +
			"  from PersonaOp as perOp " +
			" where perOp.codipersoop = :codipersoop " )
	public PersonaOp cercaPerId(@Param("codipersoop") Long codipersoop);

	@Query( "select distinct perOp " +
			"  from PersonaOp as perOp " +
			" where perOp.id.operacio.codiop = :codiop" +
			" order by perOp.id.persona.nick ")
	public List<PersonaOp> cercaPerOperacio(@Param("codiop") Long codiop);

}
