import java.time.LocalDate;
import java.util.HashMap;

public class Rechnung {

    // Attribute
    private int rechnungsNummer;
    private Kunde kunde;
    private LocalDate datum;
    private HashMap<Artikel, Integer> warenkorb;
    private String[] produktNamen;
    private float[] einzelPreise;
    private int[] mengen;
    private int anzahlProdukte;
    private float gesamtPreis;
    private int anzahlPositionen;
    private static int anzahlKauf = 0;


    public Rechnung(int rechnungsNummer, Kunde kunde, float gesamtPreis) {
        this.rechnungsNummer = rechnungsNummer;
        this.kunde = kunde;
        this.datum = LocalDate.now();
        this.anzahlProdukte = anzahlPositionen;
        this.gesamtPreis = gesamtPreis;


        this.produktNamen = new String[anzahlPositionen];
        this.einzelPreise = new float[anzahlPositionen];
        this.mengen = new int[anzahlPositionen];
        this.warenkorb = kunde.getWarenkorb().getArtikel();
        this.anzahlPositionen = warenkorb.size();
        anzahlKauf++;

    }

    /**
     * Druckt die vollständige Rechnung
     */
    public void drucken() {
        System.out.println("rechnung ");
        System.out.println("Rechnungsnummer: " + rechnungsNummer);
        System.out.println("Datum: " + datum);


        // Kundeninformationen
        System.out.println(" KUNDENINFORMATIONEN ");
                System.out.println("Kunde Nr: " + kunde.getNummer());
        System.out.println("Name: " + kunde.getName());
        System.out.println("Adresse: " + kunde.getStrasse() + ", " + kunde.getPlz() + " " + kunde.getWohnort());

        // einkUFSLISTE
        System.out.println(" GEKAUFTE ARTIKEL ");


        for (int i = 0; i < anzahlProdukte; i = i + 1) {
            float gesamtPreisArtikel = einzelPreise[i] * mengen[i];
            System.out.println(mengen[i] + " x " + produktNamen[i] + " | " + einzelPreise[i] + " € | = " + gesamtPreisArtikel + " €");
        }


        System.out.println("GESAMTPREIS: " + gesamtPreis + " €");
        System.out.println("Vielen Dank für Ihren Einkauf!");

    }


    public int getRechnungsNummer() { return rechnungsNummer; }
    public Kunde getKunde() { return kunde; }
    public LocalDate getDatum() { return datum; }
    public String[] getProduktNamen() { return produktNamen; }
    public float[] getEinzelPreise() { return einzelPreise; }
    public int[] getMengen() { return mengen; }
    public int getAnzahlProdukte() { return anzahlProdukte; }
    public float getGesamtPreis() { return gesamtPreis; }
    public static int getAnzahlKauf() {
        return anzahlKauf;
    }
}

