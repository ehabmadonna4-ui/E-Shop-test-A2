import java.util.ArrayList;

public class Kundenverwaltung {
    private ArrayList<Kunde> kunden;

    public Kundenverwaltung() {
        kunden = new ArrayList<Kunde>();
        Kunde k1 = new Kunde("Finn Rusche", "lilBoat", "12345", "Alsenstraße", "22769", "HH");
        kunden.add(k1);
    }

    public void addKunde(Kunde k) {
        kunden.add(k);
    }

    public void deleteKunde(Kunde k) {
        kunden.remove(k);
    }

    public Kunde suchen(String kennung) {
        for (Kunde k: kunden) {
            if (k.getBenutzerkennung().equals(kennung)) {
                return k;
            }
        }
        return null;
    }

    public boolean einloggen(Kunde k, String passwort) {
        try {
            if (k.getPasswort().equals(passwort)) {
                return true;
            }
        } catch (NullPointerException e) {
            System.out.println("Kunde nicht angelegt");
        }
        return false;
    }
}
