package example.container;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Тесты класса {@link Container}
 *
 * @author Daria
 */
@DisplayName("Тесты Container")
public class ContainerTests {

    private Container container;
    private Item item1;
    private Item item2;

    /**
     * Инициализация тестового окружения:
     * Создание экземляра Container
     * Создание двух экземляров Item
     */
    @BeforeEach
    void initEach() {
        this.container = new Container();
        this.item1 = new Item(1);
        this.item2 = new Item(2);
    }

    /**
     * Позитивный тест метода add
     */
    @Test
    @DisplayName("add - позитивная проверка")
    void addTest() {
        container.add(item1);
        Assertions.assertTrue(container.contains(item1));
        Assertions.assertEquals(container.size(), 1);
    }

    /**
     * Позитивный тест метода remove
     */
    @Test
    @DisplayName("remove - позитивная проверка")
    void removeTest() {
        container.add(item1);
        container.add(item2);
        container.remove(item1);
        Assertions.assertFalse(container.contains(item1));
        Assertions.assertEquals(container.size(), 1);
    }
}
