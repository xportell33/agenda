package cat.xavi.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;
import org.springframework.format.annotation.DateTimeFormat;

import com.google.api.services.calendar.model.Event;

import lombok.*;

@Entity
@Table(name="ESDEVENIMENTS")
@Data
public class Esdeveniment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codievent;

	@ManyToOne
	@JoinColumn(name="codical")
    private Calendari calendari;

    private String id;

    private String descrip;
    
    private String location;
    
	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
    private Date start;

	@DateTimeFormat (pattern="dd/MM/yyyy HH:mm") 
	@Temporal(TemporalType.TIMESTAMP)
    private Date end;
	@Transient
	private String endTxt;

	@ManyToOne
	@JoinColumn(name="codilloc")
    private Lloc lloc;
    
    private Double importevent;

    private String estat;

	@ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                CascadeType.PERSIST,
                CascadeType.MERGE
            })
    @JoinTable(name = "ESDEVENIMENTSCONTACTES",
            joinColumns = { @JoinColumn(name = "codievent") },
            inverseJoinColumns = { @JoinColumn(name = "codicontacte") })
	private List<Contacte> contactes;
	
	@OneToMany(mappedBy="event")
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<EsdevenimentPersona> persones;
	
	
	public Esdeveniment() {	
	}

	public Esdeveniment(Esdeveniment event) {	
		this.calendari = event.getCalendari();
		this.id = event.getId();		
		this.descrip = event.getDescrip();
		this.lloc = event.getLloc();
		this.location = event.getLocation();
		this.start = event.getStart();
		this.end = event.getEnd();
		this.importevent = event.getImportevent();
	}    

	public Esdeveniment(Calendari calendari, Event event) {	
		this.calendari = calendari;
		this.id = event.getId();		
		this.descrip = event.getSummary();
		this.location = event.getLocation();
		if (event.getStart() != null && event.getStart().getDateTime() != null)		this.start = new Date(event.getStart().getDateTime().getValue());
		else if (event.getStart() != null && event.getStart().getDate() != null)	this.start = new Date(event.getStart().getDate().getValue());
		if (event.getEnd() != null && event.getEnd().getDateTime() != null)			this.end = new Date(event.getEnd().getDateTime().getValue());
		else if (event.getEnd() != null && event.getEnd().getDate() != null)		this.end = null;
	}    

	public void update(Calendari calendari, Event event) {	
		this.calendari = calendari;
		this.descrip = event.getSummary();
		this.location = event.getLocation();
		if (event.getStart() != null && event.getStart().getDateTime() != null)	this.start = new Date(event.getStart().getDateTime().getValue());
		if (event.getEnd() != null && event.getEnd().getDateTime() != null)		this.end = new Date(event.getEnd().getDateTime().getValue());
	}

	public String getEndTxt() {
		if (this.endTxt == null || this.endTxt.equals("")) {
			if (this.end == null) return "--:--";
			else {
				SimpleDateFormat df2 = new SimpleDateFormat("HH:mm");
				return df2.format(this.end);
			}
		} else {
			return this.endTxt;
		}
	}
}
