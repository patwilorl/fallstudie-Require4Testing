import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.*;
import jakarta.transaction.Transactional;

import java.io.Serializable;
import java.util.List;

@Named("testfallBean")
//Bean lebt so lange, wie Benutzer auf JSF-Seite bleibt
@ViewScoped
public class TestfallBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private Testfall testfall = new Testfall();
	private TestfallDAO testfallDAO = new TestfallDAO();
	private Long anforderungId;
	private List<Testfall> tableList;

	public Long getAnforderungId() {
		return anforderungId;
	}

	public void setAnforderungId(Long anforderungId) {
		this.anforderungId = anforderungId;
	}

	// Wird nach Erzeugung der Bean automatisch aufgerufen
	// Lädt initial alle Testfälle aus der Datenbank

	@PostConstruct
	public void init() {
		tableList = testfallDAO.findAll();
		anforderungId = null;
	}
	// Speichern eines Testfalls inklusive Zuweisung einer Anforderung, falls ID
	// vorhanden

	@Transactional
	public void save() {

		// Wenn Anforderung ausgewählt wurde, Testfall mit dieser Anforderung verknüpfen
		if (anforderungId != null) {
			Anforderung a = new AnforderungDAO().findById(anforderungId);
			testfall.setAnforderung(a);
		}
		// Speichern Testfall
		testfallDAO.save(testfall);

		// Tabelle aktualisieren nach Speicherung
		tableList = testfallDAO.findAll();

		// Formular zurücksetzen
		testfall = new Testfall();
		anforderungId = null;
	}

	public List<Testfall> getTableList() {
		return tableList;
	}

	public void setTableList(List<Testfall> tableList) {
		this.tableList = tableList;
	}

	public String getTitle() {
		return testfall.getTitel();
	}

	public void setTitle(String titel) {
		testfall.setTitel(titel);
	}

	public List<Testfall> getAllTestfaelle() {
		return testfallDAO.findAll();
	}

	public Testfall getTestfall() {
		return testfall;
	}

	public void setTestfall(Testfall testfall) {
		this.testfall = testfall;
	}

	public TestfallDAO getTestfallDAO() {
		return testfallDAO;
	}

	public void setTestfallDAO(TestfallDAO testfallDAO) {
		this.testfallDAO = testfallDAO;
	}

	public String getBeschreibung() {
		return testfall.getBeschreibung();
	}

	public void setBeschreibung(String beschreibung) {
		testfall.setBeschreibung(beschreibung);
	}

}
