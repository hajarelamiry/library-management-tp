package com.tp.realisation.repository;

import com.tp.realisation.entity.Book;
import com.tp.realisation.entity.Loan;
import com.tp.realisation.entity.Member;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class LoanRepositoryTest {
    //test webhook
    //email test

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private BookRepository bookRepository;

    private Member member1;
    private Member member2;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setup() {
        member1 = new Member();
        member1.setName("Hiba");
        member1.setAddress("Rabat");
        member1.setPhoneNumber("0600000001");

        member2 = new Member();
        member2.setName("Hicham");
        member2.setAddress("Casablanca");
        member2.setPhoneNumber("0600000002");

        memberRepository.saveAll(List.of(member1, member2));

        book1 = new Book();
        book1.setTitle("Clean Code");
        book1.setAuthor("Robert Martin");
        book1.setGenre("Programming");

        book2 = new Book();
        book2.setTitle("Spring Boot");
        book2.setAuthor("Pivotal");
        book2.setGenre("Tech");

        bookRepository.saveAll(List.of(book1, book2));

        Loan loan1 = new Loan();
        loan1.setMember(member1);
        loan1.setBook(book1);
        loan1.setLoanDate(LocalDate.now().minusDays(10));
        loan1.setReturnDate(null); // actif

        Loan loan2 = new Loan();
        loan2.setMember(member1);
        loan2.setBook(book2);
        loan2.setLoanDate(LocalDate.now().minusDays(5));
        loan2.setReturnDate(LocalDate.now().minusDays(1)); // rendu

        Loan loan3 = new Loan();
        loan3.setMember(member2);
        loan3.setBook(book2);
        loan3.setLoanDate(LocalDate.now().minusDays(15));
        loan3.setReturnDate(null); // actif

        loanRepository.saveAll(List.of(loan1, loan2, loan3));
    }


    @Test
    void testFindByReturnDateIsNull() {
        List<Loan> activeLoans = loanRepository.findByReturnDateIsNull();
        assertThat(activeLoans).hasSize(2);
    }

    @Test
    void testFindByLoanDate() {
        LocalDate date = LocalDate.now().minusDays(5);
        List<Loan> loans = loanRepository.findByLoanDate(date);
        assertThat(loans).hasSize(1);
    }

    @Test
    void testFindByLoanDateBetween() {
        List<Loan> loans = loanRepository.findByLoanDateBetween(
                LocalDate.now().minusDays(20),
                LocalDate.now().minusDays(7)
        );
        assertThat(loans).hasSize(2);
    }

    @Test
    void testFindByMember() {
        List<Loan> loans = loanRepository.findByMember(member1);
        assertThat(loans).hasSize(2);
    }

    @Test
    void testFindByMemberId() {
        List<Loan> loans = loanRepository.findByMemberId(member2.getId());
        assertThat(loans).hasSize(1);
    }

    @Test
    void testFindByBook() {
        List<Loan> loans = loanRepository.findByBook(book2);
        assertThat(loans).hasSize(2);
    }

    @Test
    void testFindByBookId() {
        List<Loan> loans = loanRepository.findByBookId(book1.getId());
        assertThat(loans).hasSize(1);
    }


    @Test
    void testFindOverdueLoans() {
        List<Loan> overdueLoans =
                loanRepository.findOverdueLoans(LocalDate.now().minusDays(7));

        assertThat(overdueLoans).hasSize(2);
    }

    @Test
    void testFindActiveLoansByMemberId() {
        List<Loan> loans =
                loanRepository.findActiveLoansByMemberId(member1.getId());

        assertThat(loans).hasSize(1);
    }

    @Test
    void testFindActiveLoanByBookId() {
        Optional<Loan> loan =
                loanRepository.findActiveLoanByBookId(book1.getId());

        assertThat(loan).isPresent();
    }

    @Test
    void testCountActiveLoans() {
        long count = loanRepository.countActiveLoans();
        assertThat(count).isEqualTo(2);
    }

    @Test
    void testCountByMember() {
        long count = loanRepository.countByMember(member1);
        assertThat(count).isEqualTo(2);
    }

    @Test
    void testFindReturnedLoansBetween() {
        List<Loan> loans =
                loanRepository.findReturnedLoansBetween(
                        LocalDate.now().minusDays(3),
                        LocalDate.now()
                );

        assertThat(loans).hasSize(1);
    }

    @Test
    void testIsBookCurrentlyLoaned() {
        boolean isLoaned =
                loanRepository.isBookCurrentlyLoaned(book1.getId());

        assertThat(isLoaned).isTrue();
    }
}
