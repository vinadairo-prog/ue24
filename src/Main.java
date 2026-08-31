public class Main {
    public static void main(String[] args) {
        System.out.println("--- Test Übung 24---\n");

        // Instancias de los casos concretos
        Kreis kreis = new Kreis("Violett", 5.0);
        Rechteck rechteck = new Rechteck("Ozeanblau", 4.0, 4.0);
        Dreieck dreieck = new Dreieck("Smaragdgrün", 6.0, 3.0);

        System.out.println("TEST KREIS:");
        zeigeFormInformation(kreis);

        System.out.println("TEST RECHTECK:");
        zeigeFormInformation(rechteck);

        System.out.println("TEST DREIECK:");
        zeigeFormInformation(dreieck);

        System.out.println("TEST DREHEN:");
        kreis.drehen();
    }

    // recibe CUALQUIER figura que herede de GeometrischeForm
    public static void zeigeFormInformation(GeometrischeForm form) {
        form.anzeigen();// información básica
        if (form instanceof FormMitUmfang) {// si esta figura en particular "implementa" la interfaz FormMitUmfang
            FormMitUmfang fmu = (FormMitUmfang) form; // Cast para acceder a los métodos del interfaz
            System.out.printf("  Berechneter Umfang: %.2f%n", fmu.berechneUmfang());
        }
        //si implementa la interfaz SpezielleFormEigenschaften
        if (form instanceof SpezielleFormEigenschaften) {
            SpezielleFormEigenschaften sfe = (SpezielleFormEigenschaften) form;
            System.out.println("  Spezielle Eigenschaft: " + sfe.getSpezielleEigenschaft());
        }
    }
}