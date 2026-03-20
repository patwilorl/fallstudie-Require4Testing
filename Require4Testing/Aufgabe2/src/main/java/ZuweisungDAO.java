
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;

@ApplicationScoped
public class ZuweisungDAO {

	public void save(Zuweisung zuweisung) {

		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			if (zuweisung.getId() == null) {
				em.persist(zuweisung);
			} else {
				em.persist(zuweisung);
			}
			tx.commit();
		} catch (Exception e) {
			if (tx.isActive())
				tx.rollback();
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public Zuweisung saveAndReturn(Zuweisung zuweisung) {

		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			if (zuweisung.getId() == null) {
				em.persist(zuweisung);
			} else {
				zuweisung = em.merge(zuweisung);
			}
			tx.commit();
			return zuweisung;
		} catch (Exception e) {
			if (tx.isActive())
				tx.rollback();
			e.printStackTrace();
			return zuweisung;
		} finally {
			em.close();
		}
	}
	
	public void saveOrUpdate(Zuweisung zuweisung) {

		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			if (zuweisung.getId() == null) {
				em.persist(zuweisung);
			} else {
				em.merge(zuweisung);
			}
			tx.commit();
		} catch (Exception e) {
			if (tx.isActive())
				tx.rollback();
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public Zuweisung findById(Long id) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.find(Zuweisung.class, id);
		} finally {
			em.close();
		}
	}

	public List<Zuweisung> findAll() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT z FROM Zuweisung z", Zuweisung.class).getResultList();
		} finally {
			em.close();
		}
	}

	// nochmal schreiben ChatGPT
	public List<Zuweisung> findByTester(User tester) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT z FROM Zuweisung z WHERE z.tester = :tester", Zuweisung.class)
					.setParameter("tester", tester).getResultList();
		} finally {
			em.close();
		}
	}

	public List<Zuweisung> findAllWithTestergebnis() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em
					.createQuery("SELECT z FROM Zuweisung z " + "LEFT JOIN FETCH z.testergebnis te "
							+ "LEFT JOIN FETCH te.testlauf " + "LEFT JOIN FETCH te.testfall "
							+ "LEFT JOIN FETCH te.tester " + "LEFT JOIN FETCH z.testlauf "
							+ "LEFT JOIN FETCH z.testfall " + "LEFT JOIN FETCH z.tester ", Zuweisung.class)
					.getResultList();
		} finally {
			em.close();
		}
	}
}
