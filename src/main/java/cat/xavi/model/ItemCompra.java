package cat.xavi.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="ITEMSCOMPRA")
@Getter
@Setter
public class ItemCompra implements Serializable {

	private static final long serialVersionUID = 1333344454495244356L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codiitemcompra;

    @ManyToOne
	@JoinColumn(name="CODICOMPRA")
    private Compra compra;

    private Double quantitat;
    
    @Transient
    private String nomComplet;
    
    @ManyToOne
	@JoinColumn(name="codivarietat")
    private VarietatProd varietat;

    private String marca;

    private String model;

    private String envas;

    private String mida;

    private Long codiprod;
    
    @ManyToOne
    @JoinColumn(name="millorprodop", referencedColumnName="codiprodop")
    private ProducteOp millorProdOp;

    private Double millorpreuunitat;

	@OneToMany(mappedBy="itemCompra")
	private List<ProducteCompra> productes;
	
//    @Transient
//    private List<DadesItemCompra> lstDades;
    
    
	public String getNomComplet() {
//		String txtNomComplet = this.varietatProd.getDescrip();
		if (this.productes != null && this.productes.size() == 1) {
			return(this.productes.get(0).getProducte().getNomComplet());
		}
		
		String txtNomComplet = varietat.getDescrip();
		
		if (!marca.equals("")) {
			txtNomComplet = txtNomComplet + " - " + marca;
		}

		if (!model.equals("")) {
			txtNomComplet = txtNomComplet + " " + model;
		}
		
		if (envas.equals("")) {
			if (mida.equals("")) {
			} else {
				if (this.varietat.getUnitat() == null) {				
					txtNomComplet = txtNomComplet + " (" + mida ;
				} else {
					txtNomComplet = txtNomComplet + " (" + mida + this.varietat.getUnitat();
				}
				txtNomComplet = txtNomComplet + ")";
			}
		} else {
			txtNomComplet = txtNomComplet + " (" + envas;
			if (mida.equals("")) {
			} else {
				if (this.varietat.getUnitat() == null) {				
					txtNomComplet = txtNomComplet + " " + mida ;
				} else {
					txtNomComplet = txtNomComplet + " " + mida + this.varietat.getUnitat();
				}
			}
			txtNomComplet = txtNomComplet + ")";
		}
		
		return txtNomComplet;
	}

}
