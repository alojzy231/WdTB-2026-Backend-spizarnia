package pl.wsb.spizarnia.shopping.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.spizarnia.shopping.repository.ShoppingListItemRepository;

/** Lista i dodawanie przez HTTP: własna baza w pamięci z danymi z data.sql, zmiany cofane po każdym teście. */
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
@Transactional
class ShoppingListItemListAndAddTest {

    private static final String URL = "/api/shopping-list-items";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ShoppingListItemRepository shoppingList;

    @Test
    @DisplayName("GET listy zwraca wszystkie pozycje z nazwą gospodarstwa, bez encji household")
    void listsAllItems() throws Exception {
        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[0].productName").value("Mleko 2%"))
                .andExpect(jsonPath("$[0].householdName").value("Mieszkanie Kasi"))
                .andExpect(jsonPath("$[0].household").doesNotExist());
    }

    @Test
    @DisplayName("POST zapisuje pozycję: 201, adres w Location i niekupiona pozycja na liście")
    void addsItem() throws Exception {
        add("""
                {"productName": "Masło", "quantity": 2, "unit": "PACK", "estimatedPrice": 8.50, "householdId": 1}""")
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", Matchers.matchesPattern(".*" + URL + "/\\d+")))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.productName").value("Masło"))
                .andExpect(jsonPath("$.estimatedPrice").value(8.5))
                .andExpect(jsonPath("$.purchased").value(false))
                .andExpect(jsonPath("$.addedAt").isNotEmpty())
                .andExpect(jsonPath("$.householdName").value("Mieszkanie Kasi"));

        mockMvc.perform(get(URL)).andExpect(jsonPath("$", hasSize(5)));
    }

    @Test
    @DisplayName("POST bez ceny też zapisuje pozycję, bo cena jest opcjonalna")
    void addsItemWithoutPrice() throws Exception {
        add("""
                {"productName": "Chleb", "quantity": 1, "unit": "PIECE", "householdId": 2}""")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.estimatedPrice").value(nullValue()));
    }

    @ParameterizedTest(name = "{0}")
    @DisplayName("POST z błędnymi danymi: 400 i nic się nie zapisuje")
    @CsvSource(delimiter = '|', quoteCharacter = '`', textBlock = """
            pusta nazwa         | {"productName": " ", "quantity": 1, "unit": "PACK", "householdId": 1}
            ujemna ilość        | {"productName": "Masło", "quantity": -1, "unit": "PACK", "householdId": 1}
            za dużo cyfr        | {"productName": "Masło", "quantity": 1234567, "unit": "PACK", "householdId": 1}
            ujemna cena         | {"productName": "Masło", "quantity": 1, "unit": "PACK", "estimatedPrice": -1, "householdId": 1}
            brak gospodarstwa   | {"productName": "Masło", "quantity": 1, "unit": "PACK"}
            nieznana jednostka  | {"productName": "Masło", "quantity": 1, "unit": "WIADRO", "householdId": 1}
            """)
    void rejectsInvalidRequest(String reason, String body) throws Exception {
        add(body).andExpect(status().isBadRequest());

        assertThat(shoppingList.count()).as(reason).isEqualTo(4);
    }

    @Test
    @DisplayName("POST do nieistniejącego gospodarstwa: 404 w formacie ProblemDetail")
    void rejectsUnknownHousehold() throws Exception {
        add("""
                {"productName": "Masło", "quantity": 1, "unit": "PACK", "householdId": 999}""")
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Nie znaleziono gospodarstwa"))
                .andExpect(jsonPath("$.detail").value("Gospodarstwo 999 nie istnieje"));

        assertThat(shoppingList.count()).isEqualTo(4);
    }

    private ResultActions add(String body) throws Exception {
        return mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body));
    }
}
