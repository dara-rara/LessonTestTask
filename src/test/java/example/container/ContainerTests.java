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
    private static final Item item1 = new Item(1);;
    private static final Item item2  = new Item(2);
    private Container container;

    /**
     * Инициализация тестового окружения:
     * Создание экземляра Container
     */
    @BeforeEach
    void initEach() {
        this.container = new Container();
    }

    /**
     * Позитивный тест метода add
     */
    @Test
    @DisplayName("add - позитивная проверка")
    void addItemTest() {
        container.add(item1);
        Assertions.assertTrue(container.contains(item1));
        Assertions.assertEquals(1, container.size());
    }

    /**
     * Позитивный тест метода remove
     */
    @Test
    @DisplayName("remove - позитивная проверка")
    void removeItemTest() {
        container.add(item1);
        container.add(item2);
        container.remove(item1);
        Assertions.assertFalse(container.contains(item1));
        Assertions.assertEquals(1, container.size());
    }
}
