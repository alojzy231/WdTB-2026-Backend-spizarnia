package pl.wsb.spizarnia.household.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.spizarnia.household.entity.Household;

import java.time.LocalDate;
import java.util.List;

/** Dostęp do gospodarstw domowych. P2: warunek dotyczy produktów, a wynikiem są gospodarstwa, więc join i distinct. */
public interface HouseholdRepository extends JpaRepository<Household, Long> {

    /** Gospodarstwa, które mają w spiżarni co najmniej jeden produkt ważny krócej niż do podanej daty; każde raz. */
    @Query("""
            select distinct h
            from PantryItem p join p.household h
            where p.expiryDate < :date
            order by h.name
            """)
    List<Household> withItemsExpiringBefore(@Param("date") LocalDate date);
}
