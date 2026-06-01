public class ArtikelNichtVorhandenException extends Exception{

    public ArtikelNichtVorhandenException(String e) {
        super("Der Artikel " + e + "ist bei uns nicht vorhanden");
    }
}
