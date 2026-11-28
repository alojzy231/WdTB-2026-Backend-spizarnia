package pl.wsb.spizarnia.household.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.spizarnia.household.entity.HouseholdMember;

import java.util.List;

/** Dostęp do domowników. P1: zapytanie pochodne, SQL powstaje z nazwy metody. */
public interface HouseholdMemberRepository extends JpaRepository<HouseholdMember, Long> {

    /** Domownicy gospodarstwa o podanej nazwie, od osoby, która dołączyła najwcześniej. */
    List<HouseholdMember> findByHousehold_NameOrderByJoinedAtAsc(String name);
}
