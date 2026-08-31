public class Rechteck extends FormMitSeiten implements FormMitUmfang {
    private double laenge;
    private double breite;

    public Rechteck(String farbe, double laenge, double breite) {
        super(farbe);
        setLaenge(laenge);
        setBreite(breite);
    }

    public double getLaenge() { return laenge; }
    public void setLaenge(double laenge) { this.laenge = Math.max(laenge, 0.1); }

    public double getBreite() { return breite; }
    public void setBreite(double breite) { this.breite = Math.max(breite, 0.1); }

    public boolean istQuadrat() {
        return laenge == breite;
    }

    @Override
    public int getAnzahlSeiten() {
        return 4;
    }

    @Override
    public double berechneFlaeche() {
        return laenge * breite;
    }

    @Override
    public double berechneUmfang() {
        return 2 * (laenge + breite);
    }

    @Override
    public void anzeigen() {
        System.out.print("[Rechteck] ");
        super.anzeigen();
        System.out.printf("  Länge: %.2f | Breite: %.2f | Seiten: %d | Quadrat: %s | Fläche: %.2f%n",
                laenge, breite, getAnzahlSeiten(), (istQuadrat() ? "Ja" : "Nein"), berechneFlaeche());
    }
}