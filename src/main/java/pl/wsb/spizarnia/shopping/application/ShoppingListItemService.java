package pl.wsb.spizarnia.shopping.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.spizarnia.household.entity.Household;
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

    public List<ShoppingListItemResponseDTO> all() {
        return shoppingList.findAll().stream().map(ShoppingListItemResponseDTO::from).toList();
    }

    @Transactional
    public ShoppingListItemResponseDTO add(NewShoppingListItemRequestDTO request) {
        Household household = households.findById(request.getHouseholdId())
                .orElseThrow(() -> new HouseholdNotFoundException(request.getHouseholdId()));
        // null: nowa pozycja nie uzupełnia żadnego produktu ze spiżarni
        ShoppingListItem saved = shoppingList.save(new ShoppingListItem(request.getProductName(), request.getQuantity(),
                request.getUnit(), request.getEstimatedPrice(), household, null));
        return ShoppingListItemResponseDTO.from(saved);
    }

    // ===== Paulina =====

    /** Jedna pozycja; gdy jej nie ma, find zgłasza to wyjątkiem (404). */
    public ShoppingListItemResponseDTO byId(Long id) {
        return ShoppingListItemResponseDTO.from(find(id));
    }

    /** Raport P3: pozycje liczy i sumuje baza (GROUP BY), serwis tylko zamienia wynik na DTO. */
    public List<ShoppingSummaryResponseDTO> unpurchasedSummary() {
        return shoppingList.unpurchasedSummary().stream().map(ShoppingSummaryResponseDTO::from).toList();
    }

    // ===== Cezary =====

    // ===== wspólne =====

    /** Encja do użytku wewnątrz serwisu; brak pozycji kończy się odpowiedzią 404. */
    private ShoppingListItem find(Long id) {
        return shoppingList.findById(id).orElseThrow(() -> new ShoppingListItemNotFoundException(id));
    }
}
