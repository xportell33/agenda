package cat.xavi.form.pojo;

import lombok.*;

@Getter
@Setter
public class DadesGrafic {
	
	private String valorX;
	
	private String valorY;
	
	public DadesGrafic(String valorX, String valorY) {
		this.valorX = valorX;
		this.valorY = valorY;
	}

}
