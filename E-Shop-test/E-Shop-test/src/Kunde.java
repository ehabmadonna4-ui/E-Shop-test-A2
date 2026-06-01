public class Kunde extends User {

    // Attribute
    private String strasse = "";
    private String plz = "";
    private String wohnort = "";
    private float umsatz = 0.0f;
    private Warenkorb warenkorb;

    // Konstruktor
    //braucht man kundennummer auf jedemfall !!!
    public Kunde(String name, String benutzerkennung, String passwort,
                 String strasse, String plz, String wohnort) {
        super(name, benutzerkennung, passwort);

        if (strasse == null || strasse.trim().isEmpty()) {
            throw new IllegalArgumentException("Die Straße darf nicht leer sein!");
        }
        if (plz == null || plz.trim().isEmpty()) {
            throw new IllegalArgumentException("Die PLZ darf nicht leer sein!");
        }

        if (wohnort == null || wohnort.trim().isEmpty()) {
            throw new IllegalArgumentException("Der Wohnort darf nicht leer sein!");
        }

        this.strasse = strasse;
        this.plz = plz;
        this.wohnort = wohnort;
        this.warenkorb = new Warenkorb(); // Neuen Warenkorb für jeden Kunden erstellen
    }



    public String getStrasse() {
        return strasse;
    }

    public String getPlz() {
        return plz;
    }

    public String getWohnort() {
        return wohnort;
    }

    public float getUmsatz() {
        return umsatz;
    }

    public Warenkorb getWarenkorb() {
        return warenkorb;
    }


    public void setStrasse(String strasse) {
        if (strasse == null || strasse.trim().isEmpty()) {
            throw new IllegalArgumentException("Die Straße darf nicht leer sein!");
        }
        this.strasse = strasse;
    }

    public void setPlz(String plz) {
        if (plz == null || plz.trim().isEmpty()) {
            throw new IllegalArgumentException("Die PLZ darf nicht leer sein!");
        }

        if (!plz.matches("\\d{5}")) {  // Prüft ob PLZ genau 5 Ziffern hat
            throw new IllegalArgumentException("Die PLZ muss aus 5 Ziffern bestehen!");
        }
        this.plz = plz;
    }

    public void setWohnort(String wohnort) {
        if (wohnort == null || wohnort.trim().isEmpty()) {
            throw new IllegalArgumentException("Der Wohnort darf nicht leer sein!");
        }
        this.wohnort = wohnort;
    }

    //  Warenkorb (artikeleinfügen , waren leeren , artikel löschen , menge ändern)


    public void artikelHinzufuegen(Artikel artikel, int menge) {
        if (artikel == null) {
            throw new IllegalArgumentException("Der Artikel darf nicht leer sein!");
        } else {
            warenkorb.hinzufuegen(artikel, menge);
        }

        //  die Menge muss größer als 0
    }
    @Override
    public String toString() {
        return "Kunde Nr: " + getNummer() +
                " | Name: " + getName() +
                " | Straße: " + strasse +
                " | PLZ: " + plz +
                " | Wohnort: " + wohnort +
                " | Umsatz: " + umsatz + " €";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Kunde)) return false;
        Kunde anderer = (Kunde) obj;
        return this.getNummer() == anderer.getNummer(); // Vergleich basierend auf der Kundennummer
    }
}

