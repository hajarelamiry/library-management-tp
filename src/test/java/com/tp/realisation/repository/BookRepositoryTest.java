package com.tp.realisation.repository;

import com.tp.realisation.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void setup() {
        Book b1 = new Book();
        b1.setTitle("Clean Code");
        b1.setAuthor("Robert Martin");
        b1.setGenre("Programming");

        Book b2 = new Book();
        b2.setTitle("Spring Boot in Action");
        b2.setAuthor("Craig Walls");
        b2.setGenre("Programming");

        Book b3 = new Book();
        b3.setTitle("Design Patterns");
        b3.setAuthor("Erich Gamma");
        b3.setGenre("Software Engineering");

        bookRepository.saveAll(List.of(b1, b2, b3));
    }

    @Test
    void testFindByTitleContainingIgnoreCase() {
        List<Book> books = bookRepository.findByTitleContainingIgnoreCase("clean");
        assertThat(books).hasSize(1);
    }

    @Test
    void testFindByAuthorContainingIgnoreCase() {
        List<Book> books = bookRepository.findByAuthorContainingIgnoreCase("martin");
        assertThat(books).hasSize(1);
    }

    @Test
    void testFindByGenre() {
        List<Book> books = bookRepository.findByGenre("Programming");
        assertThat(books).hasSize(2);
    }

    @Test
    void testExistsByTitle() {
        boolean exists = bookRepository.existsByTitle("Clean Code");
        assertThat(exists).isTrue();
    }

    @Test
    void testFindByTitle() {
        Optional<Book> book = bookRepository.findByTitle("Design Patterns");
        assertThat(book).isPresent();
        assertThat(book.get().getAuthor()).isEqualTo("Erich Gamma");
    }

    @Test
    void testFindByAuthor() {
        List<Book> books = bookRepository.findByAuthor("Craig Walls");
        assertThat(books).hasSize(1);
    }

    @Test
    void testSearchByTitleAndAuthor() {
        List<Book> books =
                bookRepository.searchByTitleAndAuthor("spring", "walls");

        assertThat(books).hasSize(1);
    }

    @Test
    void testCountByGenre() {
        long count = bookRepository.countByGenre("Programming");
        assertThat(count).isEqualTo(2);
    }
}
