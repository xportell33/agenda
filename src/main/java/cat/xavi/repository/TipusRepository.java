package cat.xavi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cat.xavi.model.Tipus;

@Repository
public interface TipusRepository extends JpaRepository< Tipus, Long> {
	
	@Query( "select distinct tip " +
			"  from Tipus as tip " +
			" order by tip.actiu desc, tip.ordre ")
	public List<Tipus> cercaTots();

	@Query( "select distinct tip " +
			"  from Tipus as tip " +
			" where tip.actiu = 1 " +
			" order by tip.ordre ")
	public List<Tipus> cercaTotsActius();

	@Query( "select distinct tip " +
			"  from Tipus as tip " +
			" where tip.tipus = :tipus " +
			"	and tip.actiu = 1 ")
	public Tipus cercaPerId(@Param("tipus") String tipus);

	@Query( value = "select tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and op.cobrat like :cobrat " +
				"	 group by tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, year(op.dia) " +
				"	 order by tipus.ordre, tipus.descrip, year(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaCategoriaPerAny(@Param("cobrat") String cobrat);	
	
	@Query( value = "select tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, year(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
			"	  from operacions op, " +
			"	        tipus " +
			"	 where op.tipus = tipus.tipus " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and (('Ingressos' = :codi and op.factor > 0) " +
			"		 or ('Despeses' = :codi and op.factor <= 0)) " +			
			"	   and op.cobrat like :cobrat " +
			"	 group by tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, year(op.dia) " +
			"	 order by tipus.ordre, tipus.descrip, year(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaCategoriaPerAnyPerIngDes(@Param("codi") String codi, @Param("cobrat") String cobrat);	
	
	@Query( value = "select tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
				"	  from operacions op, " +
				"			subtipusop subTip, " +
				"	        tipusop tip, " +
				"	        macrotipusop mac, " +
				"	        tipus " +
				"	 where op.tipus = tipus.tipus " +
				"	   and op.desti = subTip.subtipusop " +
				"	   and subTip.tipusop = tip.tipusop " +
				"	   and tip.macrotipusop = mac.macrotipusop " +
				"	   and substring(op.tipus,1,1) <> 'M' " +
				"	   and year(op.dia) = :any " +
				"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
				"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
				"	   and op.cobrat like :cobrat " +
				"	 group by tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, month(op.dia) " +
				"	 order by tipus.ordre, tipus.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaCategoriaPerMes(@Param("any") Integer any, @Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select tipus.tipus, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
			"	  from operacions op, " +
			"	        detallop9 detOp, " +
			"	        tipus " +
			"	 where op.codiop = detOp.codiop " +
			"	   and detOp.tipusdetall = 'Fix' " +
			"	   and op.tipus = tipus.tipus " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and year(op.dia) = :any " +
			"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
			"	   and op.cobrat like :cobrat " +
			"	 group by tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, month(op.dia) " +
			"	 order by tipus.ordre, tipus.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaCategoriaFixPerMes(@Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
	@Query( value = "select tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
			"	  from operacions op, " +
			"			subtipusop subTip, " +
			"	        tipusop tip, " +
			"	        macrotipusop mac, " +
			"	        tipus " +
			"	 where op.tipus = tipus.tipus " +
			"	   and op.desti = subTip.subtipusop " +
			"	   and subTip.tipusop = tip.tipusop " +
			"	   and tip.macrotipusop = mac.macrotipusop " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and (('Ingressos' = :codi and op.factor > 0) " +
			"		 or ('Despeses' = :codi and op.factor <= 0)) " +
			"	   and year(op.dia) = :any " +
			"	   and ( :filtreMacros = false or mac.macrotipusop in :lstMacros ) " +
			"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
			"	   and op.cobrat like :cobrat " +
			"	 group by tipus.tipus, tipus.descrip, tipus.color, tipus.lletra, month(op.dia) " +
			"	 order by tipus.ordre, tipus.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaCategoriaPerMesPerIngDes(@Param("codi") String codi, @Param("any") Integer any, @Param("filtreMacros") Boolean filtreMacros, @Param("lstMacros") List<Long> lstMacros, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	

	@Query( value = "select tipus.tipus, month(op.dia), ifnull(round(sum(op.preu / op.factor * tipus.factor), 2), 0) " +
			"	  from operacions op, " +
			"	        detallop9 detOp, " +
			"	        tipus " +
			"	 where op.codiop = detOp.codiop " +
			"	   and detOp.tipusdetall = 'Fix' " +
			"	   and op.tipus = tipus.tipus " +
			"	   and substring(op.tipus,1,1) <> 'M' " +
			"	   and tipus.ingdes = :codi " +
			"	   and year(op.dia) = :any " +
			"	   and ( :filtreCategories = false or tipus.tipus in :lstCategories ) " +
			"	   and op.cobrat like :cobrat " +
			"	 group by tipus.tipus, month(op.dia) " +
			"	 order by tipus.ordre, tipus.descrip, month(op.dia) ", nativeQuery = true)
	public List<Object[]> cercaCategoriaFixPerMesPerIngDes(@Param("codi") String codi, @Param("any") Integer any, @Param("filtreCategories") Boolean filtreCategories, @Param("lstCategories") List<String> lstCategories, @Param("cobrat") String cobrat);	
	
}
