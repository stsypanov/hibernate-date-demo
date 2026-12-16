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

        var event = new Event(expectedDate);
        Event saved = repository.saveAndFlush(event);
        Long id = assertThat(saved.getId()).isNotNull().actual();

        // вызываем принудительный загрузку из БД, а не из наличия
        entityManager.clear();

        Event loaded = repository.findById(id).orElseThrow();

        System.out.printf("Сравнение дат через loaded.getCreatedAt().equals(expectedDate): %b%n", loaded.getEventTime().equals(expectedDate));
        System.out.printf("Сравнение дат через expectedDate.equals(loaded.getCreatedAt()): %b%n", expectedDate.equals(loaded.getEventTime()));

        assertThat(loaded).isNotSameAs(saved);
        assertThat(loaded.getEventTime()).isEqualTo(expectedDate);
    }
}
