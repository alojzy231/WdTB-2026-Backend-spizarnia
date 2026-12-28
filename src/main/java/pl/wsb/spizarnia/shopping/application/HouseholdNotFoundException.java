package pl.wsb.spizarnia.shopping.application;

/** Pozycję dopisujemy do gospodarstwa, którego nie ma. ApiErrors zamienia ten wyjątek na 404. */
public class HouseholdNotFoundException extends RuntimeException {

    public HouseholdNotFoundException(Long id) {
        super("Gospodarstwo " + id + " nie istnieje");
    }
}
