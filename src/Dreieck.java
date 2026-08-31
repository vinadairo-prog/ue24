public class Dreieck extends FormMitSeiten implements SpezielleFormEigenschaften {
    private double grundseite;
    private double hoehe;

    public Dreieck(String farbe, double grundseite, double hoehe) {
        super(farbe);
        setGrundseite(grundseite);
        setHoehe(hoehe);
    }

    public double getGrundseite() { return grundseite; }
    public void setGrundseite(double grundseite) { this.grundseite = Math.max(grundseite, 0.1); }

    public double getHoehe() { return hoehe; }
    public void setHoehe(double hoehe) { this.hoehe = Math.max(hoehe, 0.1); }

    @Override
    public int getAnzahlSeiten() {
        return 3;
    }

    @Override
    public double berechneFlaeche() {
        return (grundseite * hoehe) / 2.0;
    }

    @Override
    public String getSpezielleEigenschaft() {
        return "Dieses Dreieck hat eine Höhe von " + hoehe + ".";
    }

    @Override
    public void anzeigen() {
        System.out.print("[Dreieck] ");
        super.anzeigen();
        System.out.printf("  Grundseite: %.2f | Höhe: %.2f | Seiten: %d | Fläche: %.2f%n",
                grundseite, hoehe, getAnzahlSeiten(), berechneFlaeche());
    }
}