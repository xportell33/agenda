package cat.xavi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.ProducteCompra;

@Repository
public interface ProducteCompraRepository extends JpaRepository< ProducteCompra, Long> {
	
	@Query( "select distinct prodCom " +
			"  from ProducteCompra as prodCom " +
			" where prodCom.codiproductecompra = :codi" )
	public ProducteCompra cercaPerId(@Param("codi") Long codi);

}
