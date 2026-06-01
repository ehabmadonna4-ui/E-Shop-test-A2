public class MassengutArtikel extends Artikel {
    private int packungsGroeße;

    public MassengutArtikel(int artikelnummer, String bezeichnung, int bestand, boolean verfuegbar, float preis, int packungsGroeße) {
        super(artikelnummer, bezeichnung, bestand, verfuegbar, preis);
        this.packungsGroeße = packungsGroeße;
    }

    public boolean pruefEinkauf(int anz) {
        return anz % packungsGroeße == 0;
    }

    public void setPackungsGroeße(int packungsGroeße) {
        this.packungsGroeße = packungsGroeße;
    }

    public int getPackungsGroeße() {
        return packungsGroeße;
    }
}
