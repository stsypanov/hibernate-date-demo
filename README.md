# Hibernate Date Demo

Пример опасного использования `java.util.Date` в сущностях Hibernate.

## Запуск

Требуются JDK 21, Maven 3.9+ и доступ к Maven Central для первой загрузки зависимостей.

## EventRepositoryTest

Запустите `EventRepositoryTest` и он упадёт на сравнении дат. Их перестановка решает проблему.
См. https://habr.com/ru/articles/1119966/
