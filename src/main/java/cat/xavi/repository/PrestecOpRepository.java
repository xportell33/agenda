package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.DetallOp;
import cat.xavi.model.PrestecOp;

@Repository
public interface PrestecOpRepository extends JpaRepository< PrestecOp, Long> {
	
	@Query( "select distinct detOp " +
			"  from PrestecOp as detOp " +
			" where detOp.codiprestecop = :codidetallop ")
	public PrestecOp cercaPerId(@Param("codidetallop") Long codidetallop);

	@Query( "select distinct detOp " +
			"  from PrestecOp as detOp " +
			" where detOp.operaciomaster.codiop = :codiop ")
	public List<PrestecOp> cercaPerOperacio(@Param("codiop") Long codiop);

	@Query( "select distinct detOp " +
			"  from PrestecOp as detOp " +
			" where detOp.operaciodetall.codiop = :codiop ")
	public List<PrestecOp> cercaMasterPerOperacio(@Param("codiop") Long codiop);

}
