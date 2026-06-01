public class Artikel {

    protected int artikelnummer;
    protected String bezeichnung;
    protected int bestand;
    protected boolean verfuegbar;
    protected float preis;

    //
    public Artikel(int artikelnummer, String bezeichnung, int bestand, float preis) {
        this(artikelnummer, bezeichnung, bestand, bestand > 0, preis);
    }

    public Artikel(int artikelnummer, String bezeichnung, int bestand, boolean verfuegbar, float preis) {
        this.artikelnummer = artikelnummer;
        this.bezeichnung = bezeichnung;
        this.bestand = bestand;
        this.verfuegbar = verfuegbar;
        this.preis = preis;
    }

    //  Getter
    public int getArtikelnummer() {
        return artikelnummer;
    }

    public String getBezeichnung() {
        return bezeichnung;
    }

    public int getBestand() {
        return bestand;
    }

    public boolean isVerfuegbar() {
        return verfuegbar;
    }
    public float getPreis() {
        return preis;
    }

    public void setPreis(float preis) {
        this.preis = preis;
    }

    // Setter
    public void setBezeichnung(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }

    public void setBestand(int bestand) {
        this.bestand = bestand;
        this.verfuegbar = bestand > 0;
    }

    //  Bestand erhöhen / verringern
//kill
    public boolean verringereBestand(int menge) {
        if (menge > 0 && menge <= this.bestand) {
            this.bestand -= menge;
            if (this.bestand == 0) {
                this.verfuegbar = false;
            }
            return true;
        }
        return false;
    }


    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Artikel)) {
            return false;
        }
        Artikel anderes = (Artikel) obj;
        return this.artikelnummer== anderes.artikelnummer
                && this.bezeichnung.equals(anderes.bezeichnung);
    }


    @Override
    public String toString() {
        String status = verfuegbar ? "verfügbar" : "nicht verfügbar";
        return "Artikelnummer: " + artikelnummer +
                " | Bezeichnung: " + bezeichnung +
                " | Bestand: " + bestand +
                " | Status: " + status +
                " | Preis: " + preis;
    }
}

