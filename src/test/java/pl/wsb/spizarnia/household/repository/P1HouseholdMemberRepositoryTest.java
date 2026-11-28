package pl.wsb.spizarnia.household.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.spizarnia.household.entity.HouseholdMember;

import java.util.List;

@DataJpaTest
class P1HouseholdMemberRepositoryTest {

    @Autowired
    private HouseholdMemberRepository members;

    @Test
    @DisplayName("P1 Kto należy do gospodarstwa domowego o podanej nazwie? Od osoby, która dołączyła najwcześniej.")
    void p1MembersOfHousehold() {
        List<HouseholdMember> found = members.findByHousehold_NameOrderByJoinedAtAsc("Mieszkanie Kasi");

        // data.sql: Ola dołączyła 2026-10-01, Paulina 2026-10-03
        assertThat(found).extracting(HouseholdMember::getNickname).containsExactly("Ola", "Paulina");
    }

    @Test
    @DisplayName("P1 Nieznana nazwa gospodarstwa daje pustą listę")
    void p1UnknownHousehold() {
        assertThat(members.findByHousehold_NameOrderByJoinedAtAsc("Nie ma takiego")).isEmpty();
    }
}
