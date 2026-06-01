import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

public class CUI {

    private EShop shop;
    private BufferedReader in;
    private boolean eingeloggt = false;
    private boolean istMitarbeiter = false;

    public CUI() throws IOException {
        shop = new EShop();
        in = new BufferedReader(new InputStreamReader(System.in));
    }

    private void gibMenueAus() {
        if (!eingeloggt) {
            System.out.print("Befehle:\n  Kunde einloggen: 'e'\n  Mitarbeiter einloggen: 'm'\n  registrieren: 'R'\n> ");
        } else if (istMitarbeiter) {
            System.out.print("Befehle (Mitarbeiter):\n  Artikel anlegen: 'n'\n  Bestand ändern: 'b'\n  Mitarbeiter registrieren: 'r' \n  Kunden registrieren: 'kr' \n  Ausloggen: 'q'\n > ");
        } else {
            System.out.print("Befehle (Kunde):\n  Artikel ansehen: 'a'\n  In Warenkorb: 'k'\n  Warenkorb ansehen: 'w'\n  Kaufen: 'c'\n  Ausloggen: 'q'\n > ");
        }
    }

    private String liesEingabe() throws IOException {
        return in.readLine();
    }

    private void verarbeiteEingabe(String line) throws IOException {
        HashMap<Artikel, Integer> korb;
        switch (line) {
            case "R":
                System.out.print("Name: ");
                String name = liesEingabe();
                System.out.print("Benutzerkennung: ");
                String benutzer = liesEingabe();
                System.out.print("Passwort: ");
                String pw = liesEingabe();
                System.out.print("Straße: ");
                String str = liesEingabe();
                System.out.print("PLZ: ");
                String plz = liesEingabe();
                System.out.print("Wohnort: ");
                String ort = liesEingabe();
                Kunde neuerKunde = new Kunde(name, benutzer, pw, str, plz, ort);
                shop.kundeRegistrieren(neuerKunde);
                System.out.println("Registrierung erfolgreich");
                break;
            //einloggen von kunden
            case "e":
            System.out.print("Benutzername: ");
            String Logname = liesEingabe();
            System.out.print("Passwort: ");
            String Logpw = liesEingabe();
            try {
           eingeloggt = shop.einloggen(Logname, Logpw);
           istMitarbeiter = false;
           System.out.println("Eingeloggt als Kunde");
           } catch (LoginFehlgeschlagenException ex) {
           System.out.println("Fehler: " + ex.getMessage());
           }
    break;
// einloggen von mitarbeiter
            case "m":
         System.out.print("Benutzername: ");
         String mName = liesEingabe();
         System.out.print("Passwort: ");
         String mPw = liesEingabe();
          try {
         eingeloggt = shop.mitarbeiterEinloggen(mName, mPw);
         istMitarbeiter = true;
         System.out.println("Eingeloggt als Mitarbeiter");
         } catch (LoginFehlgeschlagenException ex) {
         System.out.println("Fehler: " + ex.getMessage());
         }
         break;
//artikeln zeigen
            case "a":
                if (eingeloggt && !istMitarbeiter) {
                    for (Artikel a : shop.gibArtikelaus()) {
                        System.out.println(a);
                    }
                }
                break;
//artikeln zum Warenkorb einfügen
            case "k":
         if (eingeloggt && !istMitarbeiter) {
         System.out.print("Artikelname: ");
         String artikelName = liesEingabe();
         Artikel a = shop.artikelSuchen(artikelName);
         if (a == null) {
            System.out.println("Artikel nicht gefunden");
            break;
         }
         System.out.print("Menge: ");
         int menge = Integer.parseInt(liesEingabe());
         try {
            shop.zuWarenkorbHinzufuegen(a, menge);
            System.out.println("Hinzugefügt");
         } catch (BestandNichtAusreichendException ex) {
            System.out.println("Fehler: " + ex.getMessage());
         }
         }
    break;
//artikel anzeigen
            case "w":
                if (eingeloggt && !istMitarbeiter) {
                    korb = shop.gibWarenkorb().getArtikel();
                    if (korb.isEmpty()) {
                        System.out.println("Warenkorb ist leer");
                    } else {
                        gibWarenkorbAus(korb);
                    }
                }
                break;
//einkauf von kunden abschlissen
            case "c":
                if (eingeloggt && !istMitarbeiter) {
                    Rechnung r = shop.kaufen();
                    gibRechnungAus(r);
                    System.out.println(" Danke für Ihren Einkauf");
                    shop.warenkorbLeeren();
                }
                break;
// artikeln anlegen.
            case "n":
                if (eingeloggt && istMitarbeiter) {
                    System.out.print("Artikelnummer: ");
                    int nr = Integer.parseInt(liesEingabe());

                    System.out.print("Bezeichnung: ");
                    String bez = liesEingabe();
                    System.out.print("Bestand: ");
                    int best = Integer.parseInt(liesEingabe());
                    System.out.print("Preis: ");
                    float preis = Float.parseFloat(liesEingabe());
                    shop.neuenArtikelAnlegen(nr, bez, best, preis);
                    System.out.println(" Artikel angelegt");
                }
                break;
//bestand ändern von mitarbiter
            case "b":
                if (eingeloggt && istMitarbeiter) {
                    System.out.print("Artikelnummer: ");
                    int nr = Integer.parseInt(liesEingabe());
                    System.out.print("Neue Menge: ");
                    int menge = Integer.parseInt(liesEingabe());
                    shop.bestandAendern(nr, menge);
                    System.out.println("Bestand geändert");
                }
                break;
//anderer mitarbeiter registieren
            case "r":
                if (eingeloggt && istMitarbeiter) {
                    System.out.print("Name: ");
                    String nameM = liesEingabe();
                    System.out.print("Benutzerkennung: ");
                    String kennung = liesEingabe();
                    System.out.print("Passwort: ");
                    String pass = liesEingabe();
                    shop.mitarbeiterRegistrieren(nameM, kennung, pass);
                    System.out.println(" Mitarbeiter registriert");
                }
                break;
            case "kr":
                if (eingeloggt && istMitarbeiter) {
                    System.out.print("Name: ");
                    String kname = liesEingabe();
                    System.out.print("Benutzerkennung: ");
                    String kbenutzer = liesEingabe();
                    System.out.print("Passwort: ");
                    String kpw = liesEingabe();
                    System.out.print("Straße: ");
                    String kstr = liesEingabe();
                    System.out.print("PLZ: ");
                    String kplz = liesEingabe();
                    System.out.print("Wohnort: ");
                    String kOrt = liesEingabe();
                    Kunde kneuerKunde = new Kunde(kname, kbenutzer, kpw, kstr, kplz, kOrt);
                    shop.kundeRegistrieren(kneuerKunde);
                    System.out.println("Registrierung erfolgreich");
                    break;
                }
            case "q":
                eingeloggt = false;
                istMitarbeiter = false;
                System.out.println("Ausgeloggt");
                break;
        }
    }

    private void gibWarenkorbAus(HashMap<Artikel, Integer> liste) {
        float preis = 0;
        for (Artikel a : liste.keySet()) {
            preis += a.getPreis()* liste.get(a);
            System.out.println(a.getBezeichnung() + " - " + liste.get(a) + "x  " + a.getPreis() * liste.get(a));
        }
        System.out.println("Gesamtpreis:" + preis);
    }

    private void gibRechnungAus(Rechnung kauf) {
        Kunde k = kauf.getKunde();
        Warenkorb warenkorb = k.getWarenkorb();
        float preis = 0;
        System.out.println(kauf.getDatum()+":");
        for (Artikel a: warenkorb.getArtikel().keySet()) {
            int anzahl = warenkorb.getArtikel().get(a);
            preis += a.getPreis() * anzahl;
            System.out.println(a.getBezeichnung() + "  " + anzahl +"x" + "  " + a.getPreis()  + ": " + a.getPreis() * anzahl);
        }
        System.out.println("Gesamt: " + preis);
    }

    public void run() {
        String input = "";
        do {
            gibMenueAus();
            try {
                input = liesEingabe();
                verarbeiteEingabe(input);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } while (!input.equals("x"));
        System.out.println("Auf Wiedersehen!");
    }

    public static void main(String[] args) {
        try {
            CUI cui = new CUI();
            cui.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}