// Hereda del padre general, pero sigue siendo abstracta porque
// "una forma con lados" todavía es un concepto demasiado general.
public abstract class FormMitSeiten extends GeometrischeForm {

    public FormMitSeiten(String farbe) {
        super(farbe);
    }

    public abstract int getAnzahlSeiten();
}
