import java.util.HashMap;

public class Warenkorb {
    HashMap<Artikel, Integer> korb;

    public Warenkorb() {
        korb = new HashMap<>();
    }

    public HashMap<Artikel, Integer> getArtikel() {
        return korb;
    }

    public void hinzufuegen(Artikel artikel, int menge) {
        korb.put(artikel, menge);
    }

    public void löschen(Artikel artikel) {
        korb.remove(artikel);
    }

    public void leeren() {
        korb = new HashMap<>();
    }

    public boolean istLeer() {
        return korb.isEmpty();
    }

    public int getAnzahlArtikel() {
        return korb.size();
    }
}
