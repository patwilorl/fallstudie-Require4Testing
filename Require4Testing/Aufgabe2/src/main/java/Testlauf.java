import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
public class Testlauf {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String beschreibung;
	private String version;

	private Date start;
	private Date ende;

	@ManyToMany
	private List<Testfall> testfälle = new ArrayList<>();

	public String getBeschreibung() {
		return beschreibung;
	}

	public void setBeschreibung(String beschreibung) {
		this.beschreibung = beschreibung;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public Date getStart() {
		return start;
	}

	public void setStart(Date start2) {
		this.start = start2;
	}

	public Date getEnde() {
		return ende;
	}

	public void setEnde(Date end) {
		this.ende = end;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Testfall> getTestfälle() {
		return testfälle;
	}

	public void setTestfälle(List<Testfall> testfälle) {
		this.testfälle = testfälle;
	}

}
