//package cat.xavi.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import cat.xavi.model.ContacteGrupMembre;
//
//@Repository
//public interface ContacteGrupMembreRepository extends JpaRepository< ContacteGrupMembre, Long> {
//	
//	@Query( "select distinct grupMem " +
//			"  from ContacteGrupMembre as grupMem " +
//			" where grupMem.contactgroupresourcename = :resourceName " +
//			"	and grupMem.codicontacte = :codiContacte ")
//	public ContacteGrupMembre cercaPerId(@Param("resourceName") String resourceName, @Param("resourceName") Long codiContacte);
//
//}