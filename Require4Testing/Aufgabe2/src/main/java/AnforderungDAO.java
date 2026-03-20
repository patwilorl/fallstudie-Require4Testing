
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;

//Bean existiert einmal für die ganze Anwendung
@ApplicationScoped

public class AnforderungDAO {

	// Speichert oder aktualisiert eine Anforderung in der Datenbank

	public void save(Anforderung anforderung) {

		// EntityManager für Zugriff auf Datenbank

		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		// Transaktion starten
		EntityTransaction tx = em.getTransaction();  

		try {
			tx.begin();
			em.merge(anforderung); // speichert neue Entites oder aktualisiert vorhandene
			tx.commit();
		} catch (Exception e) {
			//Falls Fehler passiert, Rollback durchführen
			if (tx.isActive()) {
				tx.rollback();
			}
			e.printStackTrace();
			// EntityManager schließen um Speicher zu sparen
		} finally {
			em.close();
		}
	}

	public Anforderung findById(Long id) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.find(Anforderung.class, id);
		} finally {
			em.close();
		}
	}

	public List<Anforderung> findAll() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			//JPQL-Query: alle Anforderung-Entitys holen
			return em.createQuery("SELECT a FROM Anforderung a", Anforderung.class).getResultList();
		} finally {
			em.close();
		}

	}

}
