package com.tp.realisation.repository;

import com.tp.realisation.entity.Member;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;


import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MemberRepositoryTest {

    @Autowired
    private MemberRepository memberRepository;

    @BeforeEach
    void setup() {
        Member m1 = new Member();
        m1.setName("Hiba");
        m1.setAddress("Rabat");
        m1.setPhoneNumber("0600000001");

        Member m2 = new Member();
        m2.setName("Hicham");
        m2.setAddress("Casablanca");
        m2.setPhoneNumber("0600000002");

        Member m3 = new Member();
        m3.setName("Hajar");
        m3.setAddress("Rabat");
        m3.setPhoneNumber("0600000003");

        memberRepository.saveAll(List.of(m1, m2, m3));
    }

    @Test
    void testFindByNameContainingIgnoreCase() {
        List<Member> result = memberRepository.findByNameContainingIgnoreCase("hi");
        assertThat(result).hasSize(2);
    }

    @Test
    void testFindByPhoneNumber() {
        Optional<Member> member = memberRepository.findByPhoneNumber("0600000001");
        assertThat(member).isPresent();
        assertThat(member.get().getName()).isEqualTo("Hiba");
    }

    @Test
    void testExistsByPhoneNumber() {
        boolean exists = memberRepository.existsByPhoneNumber("0600000002");
        assertThat(exists).isTrue();
    }

    @Test
    void testFindByAddressContainingIgnoreCase() {
        List<Member> members = memberRepository.findByAddressContainingIgnoreCase("rabat");
        assertThat(members).hasSize(2);
    }

    @Test
    void testFindByName() {
        Optional<Member> member = memberRepository.findByName("Hajar");
        assertThat(member).isPresent();
    }

    @Test
    void testFindByNameStartingWith() {
        List<Member> members = memberRepository.findByNameStartingWith("Hi");
        assertThat(members).hasSize(2);
    }

    @Test
    void testCountByCity() {
        long count = memberRepository.countByCity("Rabat");
        assertThat(count).isEqualTo(2);
    }

    @Test
    void testFindAllOrderByName() {
        List<Member> members = memberRepository.findAllOrderByName();

        assertThat(members).hasSize(3);
        assertThat(members.get(0).getName()).isEqualTo("Hajar");
        assertThat(members.get(1).getName()).isEqualTo("Hiba");
        assertThat(members.get(2).getName()).isEqualTo("Hicham");
    }

    @Test
    void testSearchByNameAndAddress() {
        List<Member> members =
                memberRepository.searchByNameAndAddress("ha", "rabat");

        assertThat(members).hasSize(1);
    }
}
