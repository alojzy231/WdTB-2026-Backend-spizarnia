package pl.wsb.spizarnia.shopping.application;

/** Nie ma pozycji listy zakupów o podanym id. ApiErrors zamienia ten wyjątek na 404. */
public class ShoppingListItemNotFoundException extends RuntimeException {

    public ShoppingListItemNotFoundException(Long id) {
        super("Pozycja listy zakupów " + id + " nie istnieje");
    }
}
