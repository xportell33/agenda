package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Compra;

@Repository
public interface CompraRepository extends JpaRepository< Compra, Long> {
	
	@Query( "select distinct com " +
			"  from Compra as com " +
			"  order by com.estat, com.dia desc ")
	public List<Compra> cercaTots();
	
	@Query( "select distinct com " +
			"  from Compra as com " +
			"  		inner join com.itemsCompra as itemCom " +
			"  		inner join itemCom.productes as prodCom " +
			"  		inner join prodCom.producte as prod " +
			"  		inner join prod.productesOp as prodOpCom " +
			" where com.codicompra = :codicompra " +
			"  order by itemCom.varietat.ordre, prodCom.codiproductecompra, prodOpCom.operacio.lloc.nom, prodOpCom.operacio.dia desc ")
	public Compra cercaPerId(@Param("codicompra") Long codicompra);

	@Query( "select distinct com " +
			"  from Compra as com " +
			"  		inner join com.itemsCompra as itemCom " +
			"  		inner join itemCom.productes as prodCom " +
			"  		inner join prodCom.producte as prod " +
			"  		inner join prod.productesOp as prodOpCom " +
			"  		inner join prodOpCom.operacio as op " +
			" where com.codicompra = :codicompra " +
			"	and DATEDIFF(CURDATE(),op.dia) between 0 and com.diescerca " +
			"  order by itemCom.codiitemcompra, prodCom.codiproductecompra, op.lloc.nom, op.dia desc ")
	public Compra cercaPerCodiData(@Param("codicompra") Long codicompra);

}
