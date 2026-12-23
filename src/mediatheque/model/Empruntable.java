package mediatheque.model;

/*
 * Q (Part VII) Class inheritance vs interface implementation:
 * A class extends only ONE class and receives its state and code ("is a").
 * A class may implement SEVERAL interfaces, which define a contract of behaviour
 * ("can do") that the class must fulfil.
 */
public interface Empruntable {

    boolean emprunter();

    boolean retourner();

    boolean estDisponible();
}
