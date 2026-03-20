import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;

@ApplicationScoped
public class TestergebnisDAO {

	public void save(Testergebnis testergebnis) {

		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();

		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			em.merge(testergebnis);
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

	public Testergebnis findById(Long id) {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.find(Testergebnis.class, id);
		} finally {
			em.close();
		}
	}

	public List<Testergebnis> findAll() {
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
		try {
			return em.createQuery("SELECT te FROM Testergebnis te", Testergebnis.class).getResultList();
		} finally {
			em.close();
		}
	}

	public List<Testergebnis> findByTester(User tester){
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
	try {
		return em.createQuery("SELECT te FROM Testergebnis te WHERE te.tester = :tester", Testergebnis.class).setParameter("tester", tester).getResultList();
	}finally {
		em.close();
	}
	}
	
	public List<Testergebnis> findByZuweisung(Zuweisung z){
		EntityManager em = EntityManagerFactoryProvider.getEntityManagerFactory().createEntityManager();
	try {
		return em.createQuery("SELECT te FROM Testergebnis te WHERE te.zuweisung = :zuweisung", Testergebnis.class).setParameter("zuweisung", z).getResultList();
	}finally {
		em.close();
	}
	}
}
