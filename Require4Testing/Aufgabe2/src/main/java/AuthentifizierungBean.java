import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.*;
import java.io.Serializable;

@Named("authentifizierungBean")
@SessionScoped
public class AuthentifizierungBean implements Serializable {
	private static final long serialVersionUID = 1L;
	/*
	 * Rolle muss in dieser Implementierung String sein, da man für die korrekte
	 * einbindung in die xhtml das enum Rolle als @ManagedBean oder @Named verfügbar
	 * gemacht werden.
	 */
    private String username;
    private String rolle;

	public String loginAls(){
		

		/*
		 * Speichert Bean in die SessionMap damit JSF sie findet. Leitet nach
		 * erfolgreichem Login auf "dashboard.xhtml" weiter
		 */
		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("authentifizierungBean", this);

		User aktuellerTester = new UserDAO().findByUsername(username);
		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("loggedInUser", aktuellerTester);

		return "dashboard.xhtml?faces-redirect=true";
	}

	/**
	 * Methode um Validierungsfehlermeldung für Username-Feld zu löschen. Findet
	 * Eingabefeld mit ID "formId:username". Geht über alle Fehlermeldungen für das
	 * Feld. Setzt deren Detailtext auf null (damit Meldung verschwindet)
	 */
	public void clearNameValidation() {
		FacesContext context = FacesContext.getCurrentInstance();
		String clientId = context.getViewRoot().findComponent("formId:username").getClientId();
		context.getMessages(clientId).forEachRemaining(m -> m.setDetail(null));
	}

	/**
	 * Methode zum Ausloggen Entfernt Bean aus SessionMap. Setzt Benutzername und
	 * Rolle zurück auf null
	 */
	public void logout() {

		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("authentifizierungBean");

		this.username = null;
		this.rolle = null;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRolle() {
		return rolle;
	}

	public void setRolle(String rolle) {
		this.rolle = rolle;
	}

}
