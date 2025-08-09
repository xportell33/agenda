package cat.xavi.form.pojo;

import java.io.Serializable;
import java.util.ArrayList;

import com.google.gson.Gson;


public class DataTablesSource implements Serializable {

	private static final long serialVersionUID = 1L;


	// Atributs
	ArrayList<? extends Object> data;


	// Constructors
	public DataTablesSource() {}


	// Getters / Setters
	public ArrayList<? extends Object> getData() {
		return data;
	}
	public void setData(ArrayList<? extends Object> data) {
		this.data = data;
	}
 
	// Metodes sobreescrits
	
	public String toString () {
		
		return new Gson().toJson(this);
	}

}