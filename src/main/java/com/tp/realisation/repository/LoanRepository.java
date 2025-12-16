package com.tp.realisation.repository;
import com.tp.realisation.entity.Book;
import com.tp.realisation.entity.Loan;
import com.tp.realisation.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByReturnDateIsNull();
    List<Loan> findByLoanDate(LocalDate loanDate);

    @Query("SELECT l FROM Loan l WHERE l.returnDate IS NULL AND l.loanDate < :date")
    List<Loan> findOverdueLoans(@Param("date") LocalDate date);
    List<Loan> findByLoanDateBetween(LocalDate startDate, LocalDate endDate);
    List<Loan> findByMember(Member member);

    @Query("SELECT l FROM Loan l WHERE l.member.id = :memberId")
    List<Loan> findByMemberId(@Param("memberId") Long memberId);
    List<Loan> findByBook(Book book);

    @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId")
    List<Loan> findByBookId(@Param("bookId") Long bookId);

    @Query("SELECT l FROM Loan l WHERE l.member.id = :memberId AND l.returnDate IS NULL")
    List<Loan> findActiveLoansByMemberId(@Param("memberId") Long memberId);

    @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.returnDate IS NULL")
    Optional<Loan> findActiveLoanByBookId(@Param("bookId") Long bookId);

    @Query("SELECT COUNT(l) FROM Loan l WHERE l.returnDate IS NULL")
    long countActiveLoans();
    long countByMember(Member member);

    @Query("SELECT l FROM Loan l WHERE l.returnDate BETWEEN :startDate AND :endDate")
    List<Loan> findReturnedLoansBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT CASE WHEN COUNT(l) > 0 THEN true ELSE false END FROM Loan l WHERE l.book.id = :bookId AND l.returnDate IS NULL")
    boolean isBookCurrentlyLoaned(@Param("bookId") Long bookId);
}

