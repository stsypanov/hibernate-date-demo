package com.example.hibernatedate;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.test.database.replace=none")
class EventRepositoryTest {

    @Autowired
    private EventRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldLoadEventWithDateFromDatabase() {
        long millis = System.currentTimeMillis();
        Date expectedDate = new Date(millis);

        Event saved = repository.saveAndFlush(new Event("Test event", expectedDate));
        Long id = assertThat(saved.getId()).isNotNull().actual();

        // вызываем принудительный загрузку из H2, а не из наличия
        entityManager.clear();

        Event loaded = repository.findById(id).orElseThrow();

        System.out.printf("Сравнение дат через laoded.getCreatedAt().equals(expectedDate): %b%n", loaded.getCreatedAt().equals(expectedDate));
        System.out.printf("Сравнение дат через expectedDate.equals(laoded.getCreatedAt()): %b%n", expectedDate.equals(loaded.getCreatedAt()));

        assertThat(loaded).isNotSameAs(saved);
        assertThat(loaded.getCreatedAt()).isEqualTo(expectedDate);
    }
}
