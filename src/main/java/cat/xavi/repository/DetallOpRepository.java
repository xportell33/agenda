package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.DetallOp;

@Repository
public interface DetallOpRepository extends JpaRepository< DetallOp, Long> {
	
	@Query( "select distinct detOp " +
			"  from DetallOp as detOp " +
			" where detOp.codidetallop = :codidetallop ")
	public DetallOp cercaPerId(@Param("codidetallop") Long codidetallop);

//	@Query( "select distinct detOp " +
//			"  from DetallOp as detOp " +
//			" where detOp.tipusdetall = :tipusdetall " +
//			"	and detOp.operacio.codiop = :codiop" )
//	public DetallOp cercaPerId(@Param("codiop") Long codiop, @Param("tipusdetall") String tipusdetall);

	@Query( "select distinct detOp " +
			"  from DetallOp as detOp " +
			" where detOp.operacio.codiop = :codiop " +
			"	and detOp.tipusdetall != 'Descrip.'")
	public List<DetallOp> cercaPerOperacio(@Param("codiop") Long codiop);

	@Query( "select distinct detOp " +
			"  from DetallOp as detOp " +
			" where detOp.operacio.codiop = :codiop " +
			"	and detOp.tipusdetall = 'Label'")
	public List<DetallOp> cercaLabelsPerOperacio(@Param("codiop") Long codiop);

	@Query( "select distinct detOp.texte " +
			"  from DetallOp as detOp " +
			" where detOp.tipusdetall = 'Label'")
	public List<String> cercaTotsLabels();

}
