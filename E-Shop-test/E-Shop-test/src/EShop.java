import java.util.ArrayList;

public class EShop {
    private Kundenverwaltung KundenVW;
    private Artikelverwaltung ArtikelVW;
    private Kaufverwaltung KaufVW;
    private Kunde kunde;
    private Mitarbeiter aktuellerMitarbeiter;

    public EShop() {
        this.KundenVW = new Kundenverwaltung();
        this.ArtikelVW = new Artikelverwaltung();
        this.KaufVW = new Kaufverwaltung();

        // 1 mitarbeiter: bayan / 12345
        Mitarbeiter bayan = new Mitarbeiter("Bayan", "bayan", "12345");
        Mitarbeiter.registriereMitarbeiter(bayan);
    }

    // Kunden-Methoden

   public boolean einloggen(String benutzerkennung, String passwort) 
        throws LoginFehlgeschlagenException {
    Kunde k = KundenVW.suchen(benutzerkennung);
    if (k != null && k.getPasswort().equals(passwort)) {
        kunde = k;
        return true;
    }
    throw new LoginFehlgeschlagenException("Login fehlgeschlagen: Benutzername oder Passwort falsch.");
    }

    public void zuWarenkorbHinzufuegen(Artikel artikel, int menge) 
        throws BestandNichtAusreichendException {
    if (ArtikelVW.getMenge(artikel) < menge) {
        throw new BestandNichtAusreichendException(
            "Bestand nicht ausreichend! Verfügbar: " + ArtikelVW.getMenge(artikel));
    }
    KaufVW.einpacken(kunde, artikel, menge);
    }

    public Artikel artikelSuchen(String name) {
        return ArtikelVW.suchen(name);
    }

    public Rechnung kaufen() {
        if (kunde.getWarenkorb().istLeer()) {
            System.out.println("warenkorb ist leer!");
            return null;
        }
        return KaufVW.kaufen(kunde);
    }

    public ArrayList<Artikel> gibArtikelaus() {
        return ArtikelVW.getBestand();
    }

    public Warenkorb gibWarenkorb() {
        return kunde.getWarenkorb();
    }

    public void warenkorbLeeren() {
        kunde.getWarenkorb().leeren();
    }


    // Mitarbeiter-Methoden

    public boolean mitarbeiterEinloggen(String benutzerkennung, String passwort) 
        throws LoginFehlgeschlagenException {
    aktuellerMitarbeiter = Mitarbeiter.mitarbeiterEinloggen(benutzerkennung, passwort);
    if (aktuellerMitarbeiter == null) {
        throw new LoginFehlgeschlagenException("Mitarbeiter-Login fehlgeschlagen.");
    }
    return true;
    }

    public void neuenArtikelAnlegen(int artikelnummer, String bezeichnung, int bestand, float preis) {
        aktuellerMitarbeiter.neuenArtikelAnlegen(ArtikelVW.getBestand(), artikelnummer, bezeichnung, bestand, preis);
    }

    public void bestandAendern(int artikelnummer, int neueMenge) {
        aktuellerMitarbeiter.bestandAendern(ArtikelVW.getBestand(), artikelnummer, neueMenge);
    }

    public void mitarbeiterRegistrieren(String name, String benutzerkennung, String passwort) {
        Mitarbeiter neuer = new Mitarbeiter(name, benutzerkennung, passwort);
        Mitarbeiter.registriereMitarbeiter(neuer);
    }

    public void kundeRegistrieren(Kunde k) {
        KundenVW.addKunde(k);
    }
}