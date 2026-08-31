public abstract class GeometrischeForm {
    private String farbe;

    public GeometrischeForm(String farbe) {
        setFarbe(farbe);
    }

    public String getFarbe() {
        return farbe;
    }

    public void setFarbe(String farbe) {
        if (farbe != null && !farbe.isBlank()) {
            this.farbe = farbe;
        } else {
            this.farbe = "Ozeanblau";
        }
    }

    public void anzeigen() {
        System.out.println("Farbe: " + farbe);
    }

    public void drehen() {
        System.out.println("Die Form wird gedreht.");
    }

    // MÉTODO ABSTRACTO: Obliga a los hijos a implementar cálculos, ***termina en punto y coma, sin corchetes { }.+
    public abstract double berechneFlaeche();
}