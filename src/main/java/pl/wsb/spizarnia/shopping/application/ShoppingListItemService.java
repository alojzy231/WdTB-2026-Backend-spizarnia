package pl.wsb.spizarnia.shopping.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.spizarnia.household.repository.HouseholdRepository;
import pl.wsb.spizarnia.shopping.dto.*;
import pl.wsb.spizarnia.shopping.entity.ShoppingListItem;
import pl.wsb.spizarnia.shopping.repository.ShoppingListItemRepository;

import java.util.List;

/** Przypadki użycia listy zakupów. Domyślnie transakcje tylko do odczytu; metody zapisu mają własne @Transactional. */
@Service
@Transactional(readOnly = true)
public class ShoppingListItemService {

    private final ShoppingListItemRepository shoppingList;
    private final HouseholdRepository households;

    public ShoppingListItemService(ShoppingListItemRepository shoppingList, HouseholdRepository households) {
        this.shoppingList = shoppingList;
        this.households = households;
    }

    // ===== Damian =====

    // ===== Paulina =====

    // ===== Cezary =====

    // ===== wspólne =====

    /** Encja do użytku wewnątrz serwisu; brak pozycji kończy się odpowiedzią 404. */
    private ShoppingListItem find(Long id) {
        return shoppingList.findById(id).orElseThrow(() -> new ShoppingListItemNotFoundException(id));
    }
}
