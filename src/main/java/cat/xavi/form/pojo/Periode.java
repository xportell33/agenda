package cat.xavi.form.pojo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class Periode {

	private String				modus;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date dataIni;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private Date dataFi;
	private String				txtData;
	
	private Integer				any;
	private Integer				mes;
	
}
