package cat.xavi.form.pojo;

import java.util.List;

import org.apache.commons.lang.builder.EqualsBuilder;

import lombok.*;

@Getter
@Setter
public class ItemTree {
	
	private String valor;
	
	private String text;
	
	private List<ItemTree> 	lstItems;
	
	public boolean equals(Object obj) {
		if ((obj == null) || !(obj instanceof ItemTree)) {
			return false;
		}
		final ItemTree treeCompare = (ItemTree) obj;
		return new EqualsBuilder().append(getValor(), treeCompare.getValor()).isEquals();
	}

}
