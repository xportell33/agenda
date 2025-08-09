package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Calendari;

@Repository
public interface CalendariRepository extends JpaRepository< Calendari, Integer> {
	
	@Query( "select distinct cal " +
			"  from Calendari as cal ")
	public List<Calendari> cercaTots();

	@Query( "select distinct cal " +
			"  from Calendari as cal " +
			" where cal.accessrole in ('owner', 'writer') ")
	public List<Calendari> cercaPropis();

	@Query( "select distinct cal " +
			"  from Calendari as cal " +
			" where cal.codical = :codi ")
	public Calendari cercaPerCodi(@Param("codi") Integer codi);
	
	@Query( "select distinct cal " +
			"  from Calendari as cal " +
			" where cal.id = :id ")
	public Calendari cercaPerId(@Param("id") String id);

}
