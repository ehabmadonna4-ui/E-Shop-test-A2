import java.util.ArrayList;
import java.util.List;

public class Mitarbeiter extends User {
    private static List<Mitarbeiter> alleMitarbeiter = new ArrayList<>();

    public Mitarbeiter(String name, String benutzerkennung, String passwort) {
        super(name, benutzerkennung, passwort);
    }

    public static void registriereMitarbeiter(Mitarbeiter neuerMitarbeiter) {
        alleMitarbeiter.add(neuerMitarbeiter);
    }

    public static Mitarbeiter mitarbeiterEinloggen(String benutzerkennung, String passwort) {
        for (Mitarbeiter m : alleMitarbeiter) {
            if (m.login(benutzerkennung, passwort)) {
                return m;
            }
        }
        return null;
    }

    public void neuenArtikelAnlegen(List<Artikel> artikelListe, int artikelnummer,
                                    String bezeichnung, int bestand, float preis) {
        for (Artikel a : artikelListe) {
            if (a.getArtikelnummer() == artikelnummer) {
                throw new IllegalArgumentException("Artikel existiert bereits!");
            }
        }
        artikelListe.add(new Artikel(artikelnummer, bezeichnung, bestand, preis));
    }

    public void bestandAendern(List<Artikel> artikelListe, int artikelnummer, int neueMenge) {
        for (Artikel a : artikelListe) {
            if (a.getArtikelnummer() == artikelnummer) {
                if (neueMenge > a.getBestand()) {
                    a.setBestand(neueMenge);
                } else if (neueMenge < a.getBestand()) {
                    a.verringereBestand(a.getBestand() - neueMenge);
                }
                return;
            }
        }
        throw new IllegalArgumentException("Artikel nicht gefunden!");
    }
}