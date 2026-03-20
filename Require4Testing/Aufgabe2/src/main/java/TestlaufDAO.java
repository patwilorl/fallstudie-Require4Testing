
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;

@ApplicationScoped
public class TestlaufDAO {

	public void save(Testlauf testlauf) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			em.merge(testlauf);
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

	public Testlauf findById(Long id) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.find(Testlauf.class, id);
		} finally {
			em.close();
		}
	}

	public List<Testlauf> findAll() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT tl FROM Testlauf tl", Testlauf.class).getResultList();
		} finally {
			em.close();
		}
	}
	

}
