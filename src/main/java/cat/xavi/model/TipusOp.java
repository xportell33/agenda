package cat.xavi.model;

import java.util.List;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="TIPUSOP")
@Data
@EqualsAndHashCode
public class TipusOp {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long tipusop;
    
    @ManyToOne
	@JoinColumn(name="macrotipusop")
    private MacroTipusOp macrotipusop;

    private Integer ordre;
    
    private String descrip;
    
    private String icona;
    
    private String estat;
    
    private String principal;
    
    private String idusuari;

	@OneToMany(mappedBy="tipusop")
	private List<SubTipusOp> subTipusOps;

	public String getDescrip() {
		String descrip = "";
		
		if(this.estat.equals("A")) {
			descrip = this.descrip;
		} else {
			descrip = "(" + this.estat + ") - " + this.descrip;
		}
		
		return descrip;
	}
}
