import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.*;
import java.io.Serializable;
import java.util.List;

@Named("userBean")
@ViewScoped

public class UserBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO = new UserDAO();

	@PostConstruct

	public void init() {
		// Sorgt, dass vordefinierte Tester existieren
		userDAO.initialisiereStandardTester();
	}
	// Liefert alle User mit der Rolle TESTER zurück

	// Vordefinierte Tester anlegen, falls noch keine existieren
	public List<User> getAllTester() {
		return userDAO.findByRolle(Rolle.TESTER);
	}

	public List<User> getAllUsers() {
		return userDAO.findAll();

	}

}
