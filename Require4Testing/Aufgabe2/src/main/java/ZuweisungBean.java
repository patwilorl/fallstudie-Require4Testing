
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("zuweisungBean")
@SessionScoped

public class ZuweisungBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private Long testlaufId;
	private Long testfallId;
	private Long testerId;

	private Zuweisung zuweisung = new Zuweisung();

	// Bean/DAOs Datenbankzugriff
	private UserBean userBean = new UserBean();

	private ZuweisungDAO zuweisungDAO = new ZuweisungDAO();

	private TestlaufDAO testlaufDAO = new TestlaufDAO();

	private TestfallDAO testfallDAO = new TestfallDAO();

	private UserDAO userDAO = new UserDAO();

	// Wird nach Bean erstellung automatisch aufgerufen
	@PostConstruct
	public void init() {
		// Neues Zuweisungsobjekt vorberieten
		zuweisung = new Zuweisung();
		zuweisung.setTestfall(new Testfall());
		zuweisung.setTestlauf(new Testlauf());
	}

//Speichert neue Zuweisung in DB
	public void save() {
//Objekte über Ids laden
		Testlauf tl = testlaufDAO.findById(testlaufId);
		Testfall tf = testfallDAO.findById(testfallId);
		User tester = userDAO.findById(testerId);

		// Validierung: Nur Tester können zugewiesen werden
		if (tester == null || tester.getRolle() != Rolle.TESTER) {
			throw new IllegalArgumentException("Nur Benutzer mit Rolle TESTER können als Tester zugewiesen werden!");
		}
//Erstellung neue Zuweisung

		Zuweisung z;
		if (zuweisung.getId() != null) {
			z = zuweisungDAO.findById(zuweisung.getId());
			// Entity ist managed...wenn nicht, merge verwenden
			if (z == null) {
				z = new Zuweisung(tf, tl, tester);
			} else {
				// Update bestehender Zuweisung
				z.setTestlauf(tl);
				z.setTestfall(tf);
				z.setTester(tester);
			}
		} else {
			// neue Zuweisung
			z = new Zuweisung(tf, tl, tester);

		}

		// Prüfen ob Testergebnis existiert , sonst neu erstellen
		Testergebnis te = z.getTestergebnis();
		if (te == null) {
			te = new Testergebnis();
			te.setZuweisung(z);
			te.setTestlauf(tl);
			te.setTestfall(tf);
			te.setTester(tester);
			te.setStatus(Teststatus.NICHT_GESTARTET);
			te.setKommentar("");
			z.setTestergebnis(te);

			zuweisungDAO.saveOrUpdate(z);
		}
		// Auswahlfelder zurücksetzen
		testlaufId = null;
		testfallId = null;
		testerId = null;

		zuweisung = new Zuweisung();

	}

	public Long getTestlaufId() {
		return testlaufId;
	}

	public void setTestlaufId(Long testlaufId) {
		this.testlaufId = testlaufId;
	}

	public Long getTestfallId() {
		return testfallId;
	}

	public void setTestfallId(Long testfallId) {
		this.testfallId = testfallId;
	}

	public Long getTesterId() {
		return testerId;
	}

	public void setTesterId(Long testerId) {
		this.testerId = testerId;
	}

	public Zuweisung getZuweisung() {
		return zuweisung;
	}

	public void setZuweisung(Zuweisung zuweisung) {
		this.zuweisung = zuweisung;
	}

	public List<Zuweisung> getAllZuweisungen() {

		return zuweisungDAO.findAllWithTestergebnis();
	}

	// Liefert alle tester aus der DB, legt vordefinierte Tester an
	public List<User> getAllTester() {
		return userBean.getAllTester();
	}

	public List<Testlauf> getAllTestlaeufe() {
		return testlaufDAO.findAll();
	}

	public List<Testfall> getAllTestfaelle() {
		return testfallDAO.findAll();
	}

	// Holt alle Zuweisungen des aktuell eingeloggten Users
	public List<Zuweisung> getmeineZuweisungen() {
		// AuthentifizierungBean aus der Session holen
		AuthentifizierungBean auth = (AuthentifizierungBean) FacesContext.getCurrentInstance().getExternalContext()
				.getSessionMap().get("authentifizierungBean");
		if (auth != null && auth.getUsername() != null) {
			// Aktuellen User anhand Username finden
			User tester = userDAO.findByUsername(auth.getUsername());
			if (tester != null) {
				// Nur Zuweisungen für diesen Tester zurückgeben
				return zuweisungDAO.findByTester(tester);
			}
		}
		return new ArrayList<>();
	}

}
