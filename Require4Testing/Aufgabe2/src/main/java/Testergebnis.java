import jakarta.persistence.*;

@Entity

public class Testergebnis {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	private Testlauf testlauf;
	
	@ManyToOne
	private Testfall testfall;


	@ManyToOne
	private User tester;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Teststatus status = Teststatus.NICHT_GESTARTET;
	
	@Column(length =3000)
	private String kommentar;
	
	//Bidirektionale Beziehung
	@OneToOne(mappedBy = "testergebnis")
	private Zuweisung zuweisung;
	

	public Zuweisung getZuweisung() {
		return zuweisung;
	}

	public void setZuweisung(Zuweisung zuweisung) {
		this.zuweisung = zuweisung;
	}

	public String getKommentar() {
		return kommentar;
	}

	public void setKommentar(String kommentar) {
		this.kommentar = kommentar;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Teststatus getStatus() {
		return status;
	}

	public void setStatus(Teststatus status) {
		this.status = status;
	}
	
	public Testfall getTestfall() {
		return testfall;
	}

	public void setTestfall(Testfall testfall) {
		this.testfall = testfall;
	}

}
