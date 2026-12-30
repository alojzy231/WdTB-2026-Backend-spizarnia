package pl.wsb.spizarnia.shopping.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.spizarnia.shopping.application.ShoppingListItemService;
import pl.wsb.spizarnia.shopping.dto.*;

import java.net.URI;
import java.util.List;

/** Kontroler REST listy zakupów: przyjmuje żądanie, woła jedną metodę serwisu i oddaje DTO. */
@RestController
@RequestMapping("/api/shopping-list-items")
public class ShoppingListItemController {

    private final ShoppingListItemService service;

    public ShoppingListItemController(ShoppingListItemService service) {
        this.service = service;
    }

    // ===== Damian =====

    // GET /api/shopping-list-items → 200 i lista
    @GetMapping
    public List<ShoppingListItemResponseDTO> all() {
        return service.all();
    }

    // POST /api/shopping-list-items → 201 i nagłówek Location; 400 przy błędach walidacji, 404 bez gospodarstwa
    @PostMapping
    public ResponseEntity<ShoppingListItemResponseDTO> add(@Valid @RequestBody NewShoppingListItemRequestDTO request) {
        ShoppingListItemResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // ===== Paulina =====

    @GetMapping("/{id}")
    public ShoppingListItemResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // stały adres ma pierwszeństwo przed /{id}, więc raport nie jest mylony z numerem pozycji
    @GetMapping("/unpurchased-summary")
    public List<ShoppingSummaryResponseDTO> unpurchasedSummary() {
        return service.unpurchasedSummary();
    }

    // ===== Cezary =====

    // ===== wspólne =====
}
