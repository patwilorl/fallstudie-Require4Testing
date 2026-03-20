
import jakarta.faces.view.ViewScoped;
import jakarta.inject.*;
import java.io.Serializable;
import java.util.List;

//Bean in XHTML-Seiten über Expression Language verfügbar
@Named("anforderungBean") 
//Bean bleibt bis aktuelle Seite geöffnte ist aktiv. 
@ViewScoped
public class AnforderungBean implements Serializable {
//Konstante zur Versionskontrolle
	private static final long serialVersionUID = 1L;
	
//Aktuelle Anforderung, die im Formular erstellt oder bearbeitet wird
	private Anforderung anforderung = new Anforderung();
	
//DAO-Klasse für den Datenbankzugriff auf Anforderungen
	private AnforderungDAO anforderungDAO = new AnforderungDAO();
	
//Speichert neue Anforderung in Datenbank
//und setzt anschließend ein neues Objekt für das Formular zurück 
	public void save() {
		anforderungDAO.save(anforderung);
		anforderung = new Anforderung();
	}

	public Anforderung getAnforderung() {
		return anforderung;
	}

	public void setAnforderung(Anforderung anforderung) {
		this.anforderung = anforderung;
	}

	public String getTitle() {
		return anforderung.getTitle();
	}

	public void setTitle(String title) {
		anforderung.setTitle(title);
	}

	public String getBeschreibung() {
		return anforderung.getBeschreibung();
	}

	public void setBeschreibung(String beschreibung) {
		anforderung.setBeschreibung(beschreibung);
	}

	public List<Anforderung> getAllAnforderungen() {
		return anforderungDAO.findAll();
	}
}
