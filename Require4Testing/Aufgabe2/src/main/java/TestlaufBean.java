import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

@Named("testlaufBean")
@ViewScoped

public class TestlaufBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private Testlauf testlauf = new Testlauf();
	
	// DAO für Datenbankzugriff auf Testlauf-Entitys
	private TestlaufDAO testlaufDAO = new TestlaufDAO();
	private List<Testlauf> tableList;

	private String name;
	private String beschreibung;
	private String version;
	private Date start;
	private Date ende;

	@PostConstruct
	public void init() {
		//Nach Bean_Erstellung alle Testläufe aus der DB laden
		tableList = testlaufDAO.findAll();
	}
	
	//Übernimmt die Formulardaten, speichert den Testlauf über das DAO
	public void save() {
		testlauf.setName(name);
		testlauf.setBeschreibung(beschreibung);
		testlauf.setVersion(version);
		testlauf.setStart(start);
		testlauf.setEnde(ende);
		
		if(start != null && ende != null && ende.before(start)) {
			FacesContext context = FacesContext.getCurrentInstance();
			ResourceBundle bundle = ResourceBundle.getBundle("nachrichten", context.getViewRoot().getLocale());
			String msg = bundle.getString("datum.testlauf.falsch");
			context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, null));
			return;
		}
		testlaufDAO.save(testlauf);
		
		//Tabelle aktualisieren, damit neue Einträge angezeigt werden
		tableList = testlaufDAO.findAll();

		//Formular zurücksetzen
		testlauf = new Testlauf();
		name = beschreibung = version = null;
		start = ende = null;
	}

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

	public void setStart(Date start) {
		this.start = start;
	}

	public Date getEnde() {
		return ende;
	}

	public void setEnde(Date ende) {
		this.ende = ende;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
//Liefert alle Testläufe aus der DB (für Dropdowns)
	public List<Testlauf> getAllTestlauf() {
		return testlaufDAO.findAll();
	}

	// Getter für Tabelle
		public List<Testlauf> getTableList() {
			return tableList;
		}

	public Testlauf getTestlauf() {
		return testlauf;
	}

	public void setTestlauf(Testlauf testlauf) {
		this.testlauf = testlauf;
	}

	public TestlaufDAO getTestlaufDAO() {
		return testlaufDAO;
	}

	public void setTestlaufDAO(TestlaufDAO testlaufDAO) {
		this.testlaufDAO = testlaufDAO;
	}

}
