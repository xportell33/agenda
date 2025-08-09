package cat.xavi.form.pojo;

import java.util.List;

import lombok.*;

@Getter
@Setter
public class ItemGrafic {
	
	private String codi;
	private String descrip;
	private String color;
	private List<DadesGrafic> lstDades;
	
	private String[] lstValors;

	public ItemGrafic() {
	}

	public ItemGrafic(String valorA, String valorB, String valorC) {
		String[] lstValors = new String[3];
        lstValors[0] = valorA;
        lstValors[1] = valorB;
        lstValors[2] = valorC;
		this.lstValors = lstValors;
	}
		
}
