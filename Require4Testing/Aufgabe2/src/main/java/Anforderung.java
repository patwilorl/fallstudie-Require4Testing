import jakarta.persistence.*;

//Entity-Klasse zur Abbildung einer 
//Anforderung in der Datenbank
@Entity
public class Anforderung {
	//Primärschlüssel (PK) der Anforderung
	@Id
	//Automatische Generierung der ID in der Datenbank
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
     
	@Column(length = 3000)
	private String beschreibung;

	@Column(name = "anforderung")
	private String title;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getBeschreibung() {
		return beschreibung;
	}

	public void setBeschreibung(String beschreibung) {
		this.beschreibung = beschreibung;
	}

}
