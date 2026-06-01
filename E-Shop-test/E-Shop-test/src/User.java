public abstract class User {
    protected int nummer;
    protected String name;
    protected String benutzerkennung;
    protected String passwort;

    private static int nächsteNummer = 0;

    public User( String name, String benutzerkennung, String passwort) {
        this.nummer = nächsteNummer++;
        this.name = name;
        this.benutzerkennung = benutzerkennung;
        this.passwort = passwort;
    }

    public int getNummer() { return nummer; }
    public String getName() { return name; }
    public String getBenutzerkennung() { return benutzerkennung; }
    public int getKundenNr() {return nummer;}
    public String getPasswort() {return passwort;}

    public void setNummer(int nummer) { this.nummer = nummer; }

    public boolean login(String benutzerkennung, String passwort) {
        return this.benutzerkennung.equals(benutzerkennung) && this.passwort.equals(passwort);
    }

    @Override
    public String toString() {
        return name + " (" + benutzerkennung + ")";
    }
}
