package pl.wsb.spizarnia.household.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.spizarnia.household.entity.Household;

import java.time.LocalDate;
import java.util.List;

@DataJpaTest
class P2HouseholdRepositoryTest {

    @Autowired
    private HouseholdRepository households;

    @Test
    @DisplayName("P2 Które gospodarstwa mają w spiżarni produkt, którego termin ważności upływa przed podaną datą? Każde raz.")
    void p2HouseholdsWithItemsExpiringBefore() {
        // przed 1.12.2026 kończą się: mleko (Mieszkanie Kasi) i jajka (akademik)
        List<Household> found = households.withItemsExpiringBefore(LocalDate.of(2026, 12, 1));

        assertThat(found).extracting(Household::getName).containsExactly("Mieszkanie Kasi", "Pokój w akademiku");
    }

    @Test
    @DisplayName("P2 Gospodarstwo z dwoma pasującymi produktami pojawia się raz")
    void p2EachHouseholdOnce() {
        // przed 1.07.2027 kończą się wszystkie 4 produkty, a Mieszkanie Kasi ma dwa z nich (mleko, makaron)
        List<Household> found = households.withItemsExpiringBefore(LocalDate.of(2027, 7, 1));

        assertThat(found).extracting(Household::getName)
                .containsExactly("Dom Nowaków", "Mieszkanie Kasi", "Pokój w akademiku");
    }
}
