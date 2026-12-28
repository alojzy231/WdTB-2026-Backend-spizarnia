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

    // ===== Paulina =====

    // ===== Cezary =====

    // ===== wspólne =====
}
