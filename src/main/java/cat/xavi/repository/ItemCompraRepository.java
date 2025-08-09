package cat.xavi.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.ItemCompra;

@Repository
public interface ItemCompraRepository extends JpaRepository< ItemCompra, Long> {
	
	@Query( "select distinct itemCom " +
			"  from ItemCompra as itemCom " +
			" where itemCom.codiitemcompra = :codiitemcompra" )
	public ItemCompra cercaPerId(@Param("codiitemcompra") Long codiitemcompra);

	@Query( "select distinct itemCom " +
			"  from ItemCompra as itemCom " +
			" where itemCom.compra.codicompra = :codicompra" + 
			" order by itemCom.varietat.familiaProd.subTipusProd.tipusProd.ordre, " + 
			"			itemCom.varietat.familiaProd.subTipusProd.ordre, " + 
			"			itemCom.varietat.familiaProd.ordre, " + 
			"			itemCom.varietat.ordre ")
	public List<ItemCompra> cercaPerCompra(@Param("codicompra") Long codicompra);
	
	@Query( value = "select distinct prod.codi, prod.nom " +
					"  from Productes as prod, " +
					"		ItemsCompra as item " +
					" where (item.codiitemcompra = :codiitemcompra) " +
					"	and item.codivarietat = prod.codivarietat " +
					"	and (item.marca = prod.marca or item.marca = '') " +
					"	and (item.model = prod.model or item.model = '') " +
					"	and (item.envas = prod.envas or item.envas = '') " +
					"	and (item.mida = prod.mida or item.mida = '') " +
					"	and (item.codiprod = prod.codi or item.codiprod is null) " +
					" order by item.codiitemcompra, prod.codi ", nativeQuery = true)
	public List<Object[]> cercarProductesCompra(@Param("codiitemcompra") Long codiitemcompra);

	@Query( value = "select distinct item.codiitemcompra, prod.codi, op.codilloc, lloc.nom, dia, prodOp.preu " +
					"  from Operacions op, " +
					"		Llocs as lloc, " +
					"		ProductesOp9 as prodOp, " +
					"		Productes as prod, " +
					"		ItemsCompra as item " +
					" where op.codilloc = lloc.codilloc " +
					"	and op.codiop = prodOp.codiop " +
					"	and prodOp.codiprod = prod.codi " +
					"	and (item.codiCompra = :codiCompra) " +
					"	and (date(op.dia) >= :dataInici) " +
					"	and item.codivarietat = prod.codivarietat " +
					"	and (item.marca = prod.marca or item.marca = '') " +
					"	and (item.model = prod.model or item.model = '') " +
					"	and (item.envas = prod.envas or item.envas = '') " +
					"	and (item.mida = prod.mida or item.mida = '') " +
					"	and (item.codiprod = prod.codi or item.codiprod is null) " +
					"	and dia = (SELECT max(op2.dia) " +
					"				 FROM Operacions op2,  " +
					"					  ProductesOp9 as prodOp2 " +
					" 				where op2.codiop = prodOp2.codiop  " +
					"				  and prodOp2.codiprod = prod.codi " +
                    "    			  and op2.codilloc = op.codilloc) " +
					" order by item.codiitemcompra, prod.codi, dia desc ", nativeQuery = true)
	public List<Object[]> cercaPerCompraDetalls(@Param("codiCompra") Long codiCompra, @Param("dataInici") Date dataInici);

}
