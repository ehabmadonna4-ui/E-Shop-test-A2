import java.time.LocalDate;
import java.util.ArrayList;

public class KaufListe {
    private ArrayList<Rechnung> kaufs;
    public KaufListe() {
        kaufs = new ArrayList<Rechnung>();
    }

    public void addKauf(Rechnung k) {
        kaufs.add(k);
    }

    public void removeKauf(Rechnung k) {
        kaufs.remove(k);
    }

    public ArrayList<Rechnung> getKauf(Kunde k) {
        ArrayList<Rechnung> ka = new ArrayList<>();
        for (Rechnung kau: kaufs) {
            if (kau.getKunde().equals(k)) {
                ka.add(kau);
            }
        }
        return ka;
    }

    public ArrayList<Rechnung> getKauf(LocalDate d) {
        ArrayList<Rechnung> ka = new ArrayList<>();
        for (Rechnung kau: kaufs) {
            if (kau.getDatum().equals(d)) {
                ka.add(kau);
            }
        }
        return ka;
    }
}
