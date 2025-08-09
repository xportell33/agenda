package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.EsdevenimentPersona;

@Repository
public interface EsdevenimentPersonaRepository extends JpaRepository< EsdevenimentPersona, Long> {
	
	@Query( "select distinct perEv " +
			"  from EsdevenimentPersona as perEv " +
			" where perEv.codipersoevent = :codipersoevent " )
	public EsdevenimentPersona cercaPerId(@Param("codipersoevent") Long codipersoevent);

	@Query( "select distinct perEv " +
			"  from EsdevenimentPersona as perEv " +
			" where perEv.event.codievent = :codievent" +
			" order by perEv.persona.nick ")
	public List<EsdevenimentPersona> cercaPerEvent(@Param("codievent") Long codievent);

}
