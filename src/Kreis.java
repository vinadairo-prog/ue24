public class Kreis extends GeometrischeForm implements FormMitUmfang {
    private double radius;

    public Kreis(String farbe, double radius) {
        super(farbe);
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = Math.max(radius, 0.1); // vuelve la función para practicar
    }

    public double berechneDurchmesser() {
        return radius * 2;
    }

    @Override
    public double berechneFlaeche() {
        return Math.PI * radius * radius;
    }

    @Override
    public double berechneUmfang() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void anzeigen() {
        System.out.print("[Kreis] ");
        super.anzeigen();
        System.out.printf("  Radius: %.2f | Durchmesser: %.2f | Fläche: %.2f%n",
                radius, berechneDurchmesser(), berechneFlaeche());
    }
}