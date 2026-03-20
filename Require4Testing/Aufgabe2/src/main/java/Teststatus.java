
//Enum für den Status eines Testfalls

public enum Teststatus {

	// Enum-Konstanten mit zugehörigen labels für die Anzeigge
	NICHT_GESTARTET("Nicht gestartet"), BESTANDEN("Bestanden"), BLOCKIERT("Blockiert");

	// Feld, um die lesbare Bezeichnung für die Anzeige zu speichern

	private final String label;

//Konstruktor für das Enum, wird intern aufgerufen	
	Teststatus(String label) {
		this.label = label;
	}

	public String getLabel() {
		return label;
	}
}
