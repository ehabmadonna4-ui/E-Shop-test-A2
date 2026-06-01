import java.util.ArrayList;

public class Artikelverwaltung {
    private ArrayList<Artikel> bestand;
    public Artikelverwaltung() {
        this.bestand = new ArrayList<>();
        bestand.add(new Artikel(1, "Laptop", 10, 999.99f));
        bestand.add(new Artikel(2, "Maus", 50, 19.99f));
        bestand.add(new Artikel(3, "Tastatur", 30, 49.99f));
        bestand.add(new Artikel(4, "Monitor", 20, 199.99f));
        bestand.add(new Artikel(5, "Drucker", 15, 149.99f));
    }

    public void hinzufuegen(Artikel a) {
        bestand.add(a);
    }

    public void ändereBestand(Artikel a, int menge) {
        a.setBestand(a.getBestand() - menge);
    }

    public void loeschen(Artikel a) {
        bestand.remove(a);
    }

    public Artikel suchen(String name) {
        for (Artikel a: bestand) {
            if (a.getBezeichnung().equals(name)) {
                return a;
            }
        }
        return null;
    }

    public int getMenge(Artikel a) {
        return a.getBestand();
    }

    public void setMenge(Artikel a, int n) {
        a.setBestand(n);
    }

    public ArrayList<Artikel> getBestand() {
        return bestand;
    }

}
