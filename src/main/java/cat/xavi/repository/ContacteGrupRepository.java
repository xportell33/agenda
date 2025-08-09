package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.ContacteGrup;

@Repository
public interface ContacteGrupRepository extends JpaRepository< ContacteGrup, Long> {
	
	@Query( "select grup " +
			"  from ContacteGrup as grup " +
			" order by grup.nom ")
	public List<ContacteGrup> cercaTots();

	@Query( "select distinct grup " +
			"  from ContacteGrup as grup " +
			" where grup.resourcename = :resourceName ")
	public ContacteGrup cercaPerResourceName(@Param("resourceName") String resourceName);

}