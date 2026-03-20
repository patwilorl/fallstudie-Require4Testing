import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;

@ApplicationScoped

public class UserDAO {

	public void save(User user) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			em.merge(user);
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

	public User findById(Long testerId) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.find(User.class, testerId);
		} finally {
			em.close();
		}
	}

	public List<User> findByRolle(Rolle rolle) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT u FROM User u WHERE u.rolle=:rolle", User.class).setParameter("rolle", rolle)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<User> findAll() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT u FROM User u ", User.class).getResultList();
		} finally {
			em.close();
		}
	}

	public User findByUsername(String username) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
					.setParameter("username", username).getSingleResult();
		} catch (NoResultException e) {
			return null;
		} finally {
			em.close();
		}
	}

	public List<Zuweisung> findByTester(User tester) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		try {
			return em.createQuery("SELECT z FROM Zuweisung WHERE z.tester = :tester", Zuweisung.class)
					.setParameter("tester", tester).getResultList();

		} finally {
			em.close();
		}
	}

	// Legt Standardtester in der DB an, falls noch keine existieren
	
	public void initialisiereStandardTester() {
		List<User> testers = findByRolle(Rolle.TESTER);
		if (testers == null || testers.isEmpty()) {
			User t1 = new User();
			t1.setUsername("Max");
			t1.setRolle(Rolle.TESTER);
			save(t1);

			User t2 = new User();
			t2.setUsername("Jutta");
			t2.setRolle(Rolle.TESTER);
			save(t2);
		}
	}

}
