package cat.xavi.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name="PRODUCTESCOMPRA")
@Getter
@Setter
public class ProducteCompra implements Serializable {

	private static final long serialVersionUID = 1333344454495244356L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codiproductecompra;

    @ManyToOne
	@JoinColumn(name="codiitemcompra")
    private ItemCompra itemCompra;
    
    @ManyToOne
    @JoinColumn(name="codiprod", referencedColumnName="codi")
    private Producte producte;

    @ManyToOne
    @JoinColumn(name="millorprodop", referencedColumnName="codiprodop")
    private ProducteOp millorProdOp;
    
    private Double millorpreuunitat;

    @Transient
	private List<Lloc>	lstLlocs;
    
	public ProducteCompra() {
		this.setProducte(new Producte());
		this.codiproductecompra = 0L;
		this.getProducte().setCodi(0L);
	}

	public void setLstLlocs (List<Lloc>	lstLlocs) {
		this.lstLlocs = lstLlocs;
	}
	
	public String getNomComplet() {
		if (this.producte.getNom() == null) {
			return("");
		}
		
		String txtNomComplet = this.producte.getNom();
		
		if (itemCompra.getMarca().equals("")) {
			if (!this.producte.getMarca().equals("-")) {
				if (txtNomComplet.equals("")) 	txtNomComplet = this.producte.getMarca();
				else 							txtNomComplet = txtNomComplet + " - " + this.producte.getMarca();
			}
		}
		
		if (itemCompra.getModel().equals("")) {
			if (!this.producte.getModel().equals("-")) {
				txtNomComplet = txtNomComplet + " " + this.producte.getModel();
			}
		}				
		
		if (!itemCompra.getEnvas().equals("")) {
			if (!itemCompra.getMida().equals("")) {
				if (this.producte.getQuant() != 1) {
					txtNomComplet = txtNomComplet + " (x" + this.producte.getQuant() + ")";
				}
			} else {
				if (this.producte.getVarietatProd().getUnitat() == null) {				
					txtNomComplet = txtNomComplet + " (" + this.producte.getMida() ;
				} else {
					txtNomComplet = txtNomComplet + " (" + this.producte.getMida() + this.producte.getVarietatProd().getUnitat();
				}
				if (this.producte.getQuant() != 1) {
					txtNomComplet = txtNomComplet + " x" + this.producte.getQuant();
				}
				txtNomComplet = txtNomComplet + ")";
			}
		} else {
			if (!itemCompra.getEnvas().equals("-")) {
				txtNomComplet = txtNomComplet + " (" + this.producte.getEnvas();
				if (!itemCompra.getMida().equals("")) {
					if (this.producte.getQuant() != 1) {
						txtNomComplet = txtNomComplet + " x" + this.producte.getQuant();
					}
				} else {
					if (!this.producte.getMida().equals("-")) {
						if (this.producte.getVarietatProd().getUnitat() == null) {				
							txtNomComplet = txtNomComplet + " " + this.producte.getMida() ;
						} else {
							txtNomComplet = txtNomComplet + " " + this.producte.getMida() + this.producte.getVarietatProd().getUnitat();
						}
						if (this.producte.getQuant() != 1) {
							txtNomComplet = txtNomComplet + " x" + this.producte.getQuant();
						}
					}
				}
				txtNomComplet = txtNomComplet + ")";
			} else {
				if (!itemCompra.getMida().equals("")) {
					if (this.producte.getQuant() != 1) {
						txtNomComplet = txtNomComplet + "(x" + this.producte.getQuant() + ")";
					}
				} else {
					if (!this.producte.getMida().equals("-")) {
						if (this.producte.getVarietatProd().getUnitat() == null) {				
							txtNomComplet = txtNomComplet + " (" + this.producte.getMida() ;
						} else {
							txtNomComplet = txtNomComplet + " (" + this.producte.getMida() + this.producte.getVarietatProd().getUnitat();
						}
						if (this.producte.getQuant() != 1) {
							txtNomComplet = txtNomComplet + " x" + this.producte.getQuant();
						}
						txtNomComplet = txtNomComplet + ")";
					} else {
						if (this.producte.getQuant() != 1) {
							txtNomComplet = txtNomComplet + "(x" + this.producte.getQuant() + ")";
						}
					}
				}	
			}
		}

		return txtNomComplet;
	}
}
