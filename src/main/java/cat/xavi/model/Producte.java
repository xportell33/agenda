package cat.xavi.model;

import java.util.List;
import java.util.Set;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="PRODUCTES")
@Getter
@Setter
public class Producte {

	@Id
    private Long codi;

    @ManyToOne
	@JoinColumn(name="codivarietat")
    private VarietatProd varietatProd;	
    
    private String nom;

    @Transient
    private String nomComplet;

    private String marca;

    private String model;

    private String envas;

    private Integer quant;

    private String imatge;

    private String mida;

    private Double preumig;

    private Double preufin;

    private Double cops;
    
    
	@OneToMany(mappedBy="producte")
	private List<ProducteOp> productesOp;
    
	public Producte() {
		this.varietatProd = new VarietatProd();
		this.varietatProd.setCodivarietat(0L);
		this.varietatProd.setDescrip("");
		this.varietatProd.setUnitat("");
		this.codi = 0L;
		this.nom = "-- Nou Producte --";
		this.marca = "-";
		this.model = "-";
		this.envas = "-";
		this.mida = "-";
		this.quant = 1;
	}

	public String getNomComplet() {
		if (this.nom == null) {
			return("");
		}
		
		String txtNomComplet = this.nom;
		
		if (!marca.equals("-")) {
			if (txtNomComplet.equals("")) 	txtNomComplet = marca;
			else 							txtNomComplet = txtNomComplet + " - " + marca;
		}
		
		if (!model.equals("-")) {
			txtNomComplet = txtNomComplet + " " + model;
		}
		
		if (envas.equals("-")) {
			if (mida.equals("-")) {
				if (quant != 1) {
					txtNomComplet = txtNomComplet + " (x" + quant + ")";
				}
			} else {
				if (this.varietatProd.getUnitat() == null) {				
					txtNomComplet = txtNomComplet + " (" + mida ;
				} else {
					txtNomComplet = txtNomComplet + " (" + mida + this.varietatProd.getUnitat();
				}
				if (quant != 1) {
					txtNomComplet = txtNomComplet + " x" + quant;
				}
				txtNomComplet = txtNomComplet + ")";
			}
		} else {
			txtNomComplet = txtNomComplet + " (" + envas;
			if (mida.equals("-")) {
				if (quant != 1) {
					txtNomComplet = txtNomComplet + " x" + quant;
				}
			} else {
				if (this.varietatProd.getUnitat() == null) {				
					txtNomComplet = txtNomComplet + " " + mida ;
				} else {
					txtNomComplet = txtNomComplet + " " + mida + this.varietatProd.getUnitat();
				}
				if (quant != 1) {
					txtNomComplet = txtNomComplet + " x" + quant;
				}
			}
			txtNomComplet = txtNomComplet + ")";
		}
		
		return txtNomComplet;
	}

}
