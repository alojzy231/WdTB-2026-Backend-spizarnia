package pl.wsb.spizarnia.shopping.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/** Pozycja po id i raport zakupów: cała droga od adresu HTTP do bazy w pamięci z danymi z data.sql. */
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
@Transactional
class ShoppingListItemByIdAndSummaryTest {

    private static final String ITEMS = "/api/shopping-list-items";

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("Pozycja 1 to mleko z Mieszkania Kasi")
    void byIdReturnsItem() throws Exception {
        mvc.perform(get(ITEMS + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.productName").value("Mleko 2%"))
                .andExpect(jsonPath("$.purchased").value(false))
                .andExpect(jsonPath("$.householdName").value("Mieszkanie Kasi"));
    }

    @Test
    @DisplayName("Nieistniejąca pozycja daje 404 z komunikatem")
    void missingItemGives404() throws Exception {
        mvc.perform(get(ITEMS + "/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").isNotEmpty())
                .andExpect(jsonPath("$.detail").value(containsString("999")));
    }

    @Test
    @DisplayName("Tekst zamiast numeru daje 400 z nazwą złego parametru")
    void textInsteadOfIdGives400() throws Exception {
        mvc.perform(get(ITEMS + "/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value("Nieprawidłowy parametr"))
                .andExpect(jsonPath("$.detail").value("Parametr id ma nieprawidłową wartość: abc"));
    }

    @Test
    @DisplayName("Raport ma dwa gospodarstwa, od największej sumy")
    void summaryIsSortedByTotal() throws Exception {
        // ser z Mieszkania Kasi nie ma ceny: liczy się do pozycji, ale nie do sumy
        mvc.perform(get(ITEMS + "/unpurchased-summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].householdName").value("Pokój w akademiku"))
                .andExpect(jsonPath("$[0].items").value(1))
                .andExpect(jsonPath("$[0].estimatedTotal").value(12.49))
                .andExpect(jsonPath("$[1].householdName").value("Mieszkanie Kasi"))
                .andExpect(jsonPath("$[1].items").value(2))
                .andExpect(jsonPath("$[1].estimatedTotal").value(7.98));
    }

    @Test
    @DisplayName("Dom Nowaków nie występuje w raporcie, bo jego jedyna pozycja jest kupiona")
    void summarySkipsHouseholdWithEverythingPurchased() throws Exception {
        mvc.perform(get(ITEMS + "/unpurchased-summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].householdName").value(not(hasItem("Dom Nowaków"))));
    }

    @Test
    @DisplayName("Adres raportu nie trafia do metody szukającej pozycji po id")
    void summaryPathIsNotTreatedAsId() throws Exception {
        // gdyby trafił do /{id}, tekst „unpurchased-summary” dałby 400
        mvc.perform(get(ITEMS + "/unpurchased-summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}
