package mediatheque.model;

/*
 * Q (Part VII) Class inheritance vs interface implementation:
 * Livre extends one superclass, Document, and reuses its state and methods.
 * A class may implement several interfaces. Empruntable specifies operations
 * without storing the loan state. Document implements them, so a Livre or a
 * Revue can be used through an Empruntable reference in DemonstrationPOO.
 */
public interface Empruntable {

    boolean emprunter();

    boolean retourner();

    boolean estDisponible();
}
