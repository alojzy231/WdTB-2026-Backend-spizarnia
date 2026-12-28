package pl.wsb.spizarnia.shopping.dto;

import jakarta.validation.constraints.*;
import pl.wsb.spizarnia.pantry.entity.Unit;

import java.math.BigDecimal;

/**
 * DTO żądania POST. Limity odpowiadają kolumnom encji ShoppingListItem, więc złe dane kończą się 400, a nie błędem bazy.
 * Jackson tworzy obiekt konstruktorem bez argumentów i wypełnia pola setterami.
 */
public class NewShoppingListItemRequestDTO {

    @NotBlank
    @Size(max = 80)
    private String productName;

    @NotNull
    @Positive
    @Digits(integer = 6, fraction = 2)
    private BigDecimal quantity;

    @NotNull
    private Unit unit;

    /** Cena jest opcjonalna: nie zawsze ją znamy. */
    @PositiveOrZero
    @Digits(integer = 6, fraction = 2)
    private BigDecimal estimatedPrice;

    @NotNull
    private Long householdId;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public BigDecimal getEstimatedPrice() {
        return estimatedPrice;
    }

    public void setEstimatedPrice(BigDecimal estimatedPrice) {
        this.estimatedPrice = estimatedPrice;
    }

    public Long getHouseholdId() {
        return householdId;
    }

    public void setHouseholdId(Long householdId) {
        this.householdId = householdId;
    }
}
