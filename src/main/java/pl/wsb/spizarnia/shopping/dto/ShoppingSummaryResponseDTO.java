package pl.wsb.spizarnia.shopping.dto;

import pl.wsb.spizarnia.shopping.repository.ShoppingSummary;

import java.math.BigDecimal;

/** Jeden wiersz raportu dla inwestora: ile niekupionych pozycji i za ile ma jedno gospodarstwo. */
public class ShoppingSummaryResponseDTO {

    private final String householdName;
    private final long items;
    private final BigDecimal estimatedTotal;

    public ShoppingSummaryResponseDTO(String householdName, long items, BigDecimal estimatedTotal) {
        this.householdName = householdName;
        this.items = items;
        this.estimatedTotal = estimatedTotal;
    }

    /** Projekcja → DTO; public, bo woła to serwis z innego pakietu. */
    public static ShoppingSummaryResponseDTO from(ShoppingSummary summary) {
        return new ShoppingSummaryResponseDTO(
                summary.getHouseholdName(), summary.getItems(), summary.getEstimatedTotal());
    }

    public String getHouseholdName() {
        return householdName;
    }

    public long getItems() {
        return items;
    }

    public BigDecimal getEstimatedTotal() {
        return estimatedTotal;
    }
}
