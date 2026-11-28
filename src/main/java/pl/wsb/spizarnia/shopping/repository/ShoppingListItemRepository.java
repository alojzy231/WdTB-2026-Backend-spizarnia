package pl.wsb.spizarnia.shopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.spizarnia.shopping.entity.ShoppingListItem;

import java.util.List;

/** Dostęp do listy zakupów. P3: zestawienie GROUP BY zwracające projekcję ShoppingSummary. */
public interface ShoppingListItemRepository extends JpaRepository<ShoppingListItem, Long> {

    /** Dla każdego gospodarstwa: liczba niekupionych pozycji i suma ich szacowanych cen, od największej sumy. */
    @Query("""
            select h.name as householdName, count(s) as items, sum(s.estimatedPrice) as estimatedTotal
            from ShoppingListItem s join s.household h
            where s.purchased = false
            group by h.id, h.name
            order by sum(s.estimatedPrice) desc
            """)
    List<ShoppingSummary> unpurchasedSummary();
}
