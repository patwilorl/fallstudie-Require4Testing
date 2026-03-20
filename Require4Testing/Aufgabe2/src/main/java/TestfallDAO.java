import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;

@ApplicationScoped

public class TestfallDAO {

	public void save(Testfall testfall) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			em.merge(testfall);
			tx.commit();
		} catch (Exception e) {
			if (tx.isActive()) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public Testfall findById(Long id) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.find(Testfall.class, id);
		} finally {
			em.close();
		}
	}

	public List<Testfall> findAll() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT t FROM Testfall t", Testfall.class).getResultList();
		} finally {
			em.close();
		}
	}

}
