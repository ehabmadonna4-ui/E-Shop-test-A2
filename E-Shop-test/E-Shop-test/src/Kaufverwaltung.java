import java.time.LocalDate;

public class Kaufverwaltung {
    private KaufListe kaufListe;

    public Kaufverwaltung() {
        kaufListe = new KaufListe();
    }

    public float rechnung(Kunde kunde) {
        float preis = 0.0F;
        Warenkorb warenkorb = kunde.getWarenkorb();
        for (Artikel key: warenkorb.getArtikel().keySet()) {
            int bestand = key.getBestand();
            int anzahl = warenkorb.getArtikel().get(key);
            if(anzahl <= bestand) {
                preis = preis + (key.getPreis() * anzahl);
                key.setBestand(key.getBestand() - anzahl);
            }
            else {
                throw new IllegalStateException("Der Artikel ist ausverkauft!");
            }
        }
        System.out.println(preis);
        return preis;
    }

    public Rechnung kaufen(Kunde kunde) {
        float preis = rechnung(kunde);
        int nr = Rechnung.getAnzahlKauf();
        Rechnung kauf = new Rechnung(nr, kunde, preis);
        kaufListe.addKauf(kauf);
        return kauf;
    }

    public KaufListe getKaufListe() {
        return kaufListe;
    }

    public void einpacken(Kunde k, Artikel a, int menge){

        k.artikelHinzufuegen(a, menge);

    }
}
