package pl.wsb.spizarnia.shopping.dto;

import pl.wsb.spizarnia.pantry.entity.Unit;
import pl.wsb.spizarnia.shopping.entity.ShoppingListItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO odpowiedzi: to, co klient API widzi o pozycji listy zakupów. Encja nie wychodzi poza serwis. */
public class ShoppingListItemResponseDTO {

    private final Long id;
    private final String productName;
    private final BigDecimal quantity;
    private final Unit unit;
    private final BigDecimal estimatedPrice;
    private final Boolean purchased;
    private final LocalDateTime addedAt;
    private final String householdName;

    public ShoppingListItemResponseDTO(Long id, String productName, BigDecimal quantity, Unit unit,
                                       BigDecimal estimatedPrice, Boolean purchased, LocalDateTime addedAt,
                                       String householdName) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.unit = unit;
        this.estimatedPrice = estimatedPrice;
        this.purchased = purchased;
        this.addedAt = addedAt;
        this.householdName = householdName;
    }

    /** Mapowanie encja → DTO w jednym miejscu. Woła je serwis w trakcie transakcji, bo household jest LAZY. */
    public static ShoppingListItemResponseDTO from(ShoppingListItem item) {
        return new ShoppingListItemResponseDTO(item.getId(), item.getProductName(), item.getQuantity(), item.getUnit(),
                item.getEstimatedPrice(), item.getPurchased(), item.getAddedAt(), item.getHousehold().getName());
    }

    public Long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public Unit getUnit() {
        return unit;
    }

    public BigDecimal getEstimatedPrice() {
        return estimatedPrice;
    }

    public Boolean getPurchased() {
        return purchased;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public String getHouseholdName() {
        return householdName;
    }
}
