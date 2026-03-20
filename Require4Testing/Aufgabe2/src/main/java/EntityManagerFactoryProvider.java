import jakarta.persistence.*;

public final class EntityManagerFactoryProvider {
	// Die EntityManagerFactory als statisches Feld 
	private static final EntityManagerFactory emf = 
			Persistence.createEntityManagerFactory("Require4TestingPersistenceUnit");

	// Statische Methode, um auf die EntityManagerFactory zuzugreifen
	public static EntityManagerFactory getEntityManagerFactory() {
		return emf;
	}
	// Methode zum Schließen der EntityManagerFactory
	public static void closeEntityManagerFactory() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}