package cat.xavi.form.pojo;

import java.util.List;

import org.apache.commons.lang.builder.EqualsBuilder;

import lombok.*;

@Getter
@Setter
public class EstadItem {
	
	private String			grup;
	private String			codi;
	private String			descrip;
    private String 			color;
    private String 			lletra;
	
	private Double			valor;
	private Double			valor2;
	private List<Double>	lstValors;
	private List<Double>	lstValors2;
	private List<EstadItem>	lstSubItems;
	
	private Double			total;
	private Double			total2;

	public boolean equals(Object obj) {
		if ((obj == null) || !(obj instanceof EstadItem)) {
			return false;
		}
		final EstadItem compare = (EstadItem) obj;
		return new EqualsBuilder().append(getCodi(), compare.getCodi()).isEquals();
	}

}
