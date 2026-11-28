package pl.wsb.spizarnia.shopping.repository;

import java.math.BigDecimal;

/**
 * Projekcja: jeden wiersz zestawienia listy zakupów (P3). To nie encja, tylko kształt wyniku zapytania;
 * Spring Data wypełnia gettery wartościami kolumn o tych samych aliasach.
 */
public interface ShoppingSummary {

    String getHouseholdName();

    long getItems();

    /** Suma pomija pozycje bez ceny (null). */
    BigDecimal getEstimatedTotal();
}
