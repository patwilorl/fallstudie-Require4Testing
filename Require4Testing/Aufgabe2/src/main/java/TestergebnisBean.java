import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.primefaces.event.RowEditEvent;

@Named("testergebnisBean")
@ViewScoped

public class TestergebnisBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private TestergebnisDAO testergebnisDAO = new TestergebnisDAO();
	private ZuweisungDAO zuweisungDAO = new ZuweisungDAO();
	private User aktuellerTester;
	private List<Testergebnis> meineTestergebnisse;

	@PostConstruct

	public void init() {
		FacesContext fc = FacesContext.getCurrentInstance();
		this.aktuellerTester = (User) fc.getExternalContext().getSessionMap().get("loggedInUser");

		if (aktuellerTester != null) {
			List<Zuweisung> meineZuweisungen = zuweisungDAO.findByTester(aktuellerTester);
			for (Zuweisung z : meineZuweisungen) {
				// Prüfe ob Zuweisung bereits ein Testergebnis hat
				List<Testergebnis> existierende = testergebnisDAO.findByZuweisung(z);
				if (existierende.isEmpty()) {
					Testergebnis te = new Testergebnis();
					te.setZuweisung(z);
					te.setTestfall(z.getTestfall());
					te.setTestlauf(z.getTestlauf());
					te.setTester(aktuellerTester);
					te.setStatus(Teststatus.NICHT_GESTARTET);
					te.setKommentar("");
					testergebnisDAO.save(te);
				}
			}
			// Danach Testergebnisse für Tabelle laden
			meineTestergebnisse = testergebnisDAO.findByTester(aktuellerTester);
		}
	}

	public void onRowEdit(RowEditEvent<Testergebnis> event) {
		Testergebnis te = event.getObject();
		testergebnisDAO.save(te);

		// Tabelle neu laden, zum Anzeigen der Änderungen
		meineTestergebnisse = testergebnisDAO.findByTester(aktuellerTester);

		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Gespeichert",
				"Testergebnis für " + te.getTestfall().getTitel() + "wurde gespeichert"));
	}

	public Teststatus[] getAllStatus() {
		return Teststatus.values();
	}

	public User getAktuellerTester() {
		return aktuellerTester;
	}

	public void setAktuellerTester(User aktuellerTester) {
		this.aktuellerTester = aktuellerTester;
	}

	public List<Testergebnis> getMeineTestergebnisse() {
	
		return meineTestergebnisse != null ? meineTestergebnisse : new ArrayList<>();
	}

}
