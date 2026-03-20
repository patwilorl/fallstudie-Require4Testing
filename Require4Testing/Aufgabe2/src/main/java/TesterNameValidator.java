import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;


/**
 * Custom Validator für Benutzername im Login-Formular
 * 
 * Prüft: Wenn TESTER, darf der Benutzer nur Jutta oder Max sein, ansonsten frei
 * wählbar
 * 
 * Fehlerhafte Eingabe löst ValidatorException, Fehlermeldung in Frontend.
 */

@FacesValidator("testerNameValidator") // Validator für JSF verfügbar
public class TesterNameValidator implements Validator {

	/*
	 * Methode wird von JSF automatisch aufgerufen, wenn Feld validiert werden soll.
	 * U.a. Validierung Input-Feld, das ein Name gesetzt wird.
	 */

	@Override
	public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {

		// Eingegebene Wert als String
		String name = (String) value;

		// Zugriff auf Session-Bean "authentifizierungBean"
		// enthält u.a. Rolle die der Benutzer in Login ausgewählt hat
		AuthentifizierungBean authBean = context.getApplication().evaluateExpressionGet(context,
				"#{authentifizierungBean}", AuthentifizierungBean.class);

		// Vorherige Fehlermeldung für diese Komponente entfernen/überschreiben
		String clientId = component.getClientId(context);
		context.getMessages(clientId).forEachRemaining(m -> m.setDetail(null));

		// Validierung nur, wenn die Rolle "TESTER" gewählt ist
		// Erlaubte Test-User
		// Löst Validierungsfehler aus und wird in UI angezeigt
		if ("TESTER".equals(authBean.getRolle()) && name != null) {
			if (!"Jutta".equals(name) && !"Max".equals(name)) {
				FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ungültiger Name",
						"In der Testversion sind nur Jutta oder Max erlaubt. Beachte Groß-/Kleinschreibung!");
				throw new ValidatorException(msg);
			}
		}
	}
}