package cat.xavi.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="SUBTIPUSOP")
@Data
@EqualsAndHashCode
public class SubTipusOp {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="subtipusop")
    private Long subtipusop;

    @ManyToOne
	@JoinColumn(name="tipusop")
    private TipusOp tipusop;

    private Integer ordre;

    private String modus;
    
    private String descrip;
    
    @Transient
    private String descripCompleta;
    
    private String icona;

    private String estat;
    
    private String credit;
    
    private Long lligat;

    private Double factor;
    
    
    public String getDescripCompleta() {
    	String descrip = this.tipusop.getDescrip() + " - " + this.descrip;
    	
    	return descrip;
    }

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
