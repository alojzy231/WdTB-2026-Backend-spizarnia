package pl.wsb.spizarnia.shopping.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

@DataJpaTest
class P3ShoppingListItemRepositoryTest {

    @Autowired
    private ShoppingListItemRepository shoppingList;

    @Test
    @DisplayName("P3 Ile niekupionych pozycji i za jaką szacowaną kwotę ma na liście zakupów każde gospodarstwo? Od największej sumy.")
    void p3UnpurchasedSummary() {
        List<ShoppingSummary> rows = shoppingList.unpurchasedSummary();

        // data.sql: akademik ma jajka za 12.49; Mieszkanie Kasi mleko za 7.98 i ser bez ceny;
        // ryż w Domu Nowaków jest już kupiony, więc tego gospodarstwa nie ma w wyniku
        assertThat(rows).extracting(ShoppingSummary::getHouseholdName)
                .containsExactly("Pokój w akademiku", "Mieszkanie Kasi");
        assertThat(rows).extracting(ShoppingSummary::getItems).containsExactly(1L, 2L);
        assertThat(rows).extracting(ShoppingSummary::getEstimatedTotal)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("12.49"), new BigDecimal("7.98"));
    }
}
