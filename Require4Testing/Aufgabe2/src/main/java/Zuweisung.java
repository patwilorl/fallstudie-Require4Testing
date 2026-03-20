import jakarta.persistence.*;

@Entity
public class Zuweisung {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

//Beziehung Testfall

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "testfall_id", nullable = false)
	private Testfall testfall;

//Beziehung Testlauf

	@ManyToOne(optional = false)
	@JoinColumn(name = "testlauf_id", nullable = false)
	private Testlauf testlauf;

//Beziehung User

	@ManyToOne(optional = false)
	@JoinColumn(name = "tester_id", nullable = false)
	private User tester;

	// Verknüpfung zur Zuweisung Bidirektionale Beziehung

	@OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "testergebnis_id") //FK auf Testergebnis
	private Testergebnis testergebnis;
//

// Konstruktor, um Zuweisung direkt mit Testfall,Testlauf und Tester zu erstellen

	public Zuweisung() {
	}

	public Zuweisung(Testfall testfall, Testlauf testlauf, User tester) {
		this.testfall = testfall;
		this.testlauf = testlauf;
		this.tester = tester;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Testfall getTestfall() {
		return testfall;
	}

	public void setTestfall(Testfall testfall) {
		this.testfall = testfall;
	}

	public Testlauf getTestlauf() {
		return testlauf;
	}

	public void setTestlauf(Testlauf testlauf) {
		this.testlauf = testlauf;
	}

	public User getTester() {
		return tester;
	}

	public void setTester(User tester) {
		this.tester = tester;
	}

	public Testergebnis getTestergebnis() {
		return testergebnis;
	}

	public void setTestergebnis(Testergebnis testergebnis) {
		this.testergebnis = testergebnis;
	}

}
