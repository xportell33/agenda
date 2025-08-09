package cat.xavi.model;

import javax.persistence.*;

import com.google.api.services.calendar.model.CalendarListEntry;

import lombok.*;

@Entity
@Table(name="CALENDARIS")
@Data
public class Calendari {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codical;

    private String id;
    
    private String nom;

    private String foreground;

    private String background;
    
    private String sync_token;

    private String accessrole;

    private String visible;

    public Calendari() {	
	}

	public Calendari(CalendarListEntry calendar) {	
		this.id = calendar.getId();
		this.nom = calendar.getSummary();
		if (calendar.getSummaryOverride() != null) {
			this.nom = calendar.getSummaryOverride();
		}
		this.foreground = calendar.getForegroundColor();
		this.background = calendar.getBackgroundColor();
		this.accessrole = calendar.getAccessRole();
	}
	
	public void update(CalendarListEntry calendar) {	
		this.nom = calendar.getSummary();
		if (calendar.getSummaryOverride() != null) {
			this.nom = calendar.getSummaryOverride();
		}
		this.foreground = calendar.getForegroundColor();
		this.background = calendar.getBackgroundColor();		
		this.accessrole = calendar.getAccessRole();
	}
}
