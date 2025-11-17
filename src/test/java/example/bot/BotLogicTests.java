package example.bot;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Тесты класса {@link BotLogic}
 *
 * @author Daria
 */
@DisplayName("Тесты BotLogic")
public class BotLogicTests {

    private TestBot testBot;
    private BotLogic botLogic;
    private static final User user = new User(1L);;

    /**
     * Инициализация тестового окружения:
     * Создание экземляра TestBot
     * Создание экземляра BotLogic
     * Создание экземляра User
     */
    @BeforeEach
    void initEach() {
        this.testBot = new TestBot();
        this.botLogic = new BotLogic(testBot);
    }

    /**
     * Позитивный тест команды /test
     */
    @Test
    @DisplayName("/test - позитивная проверка")
    void processCommandTestTest() {
        botLogic.processCommand(user, "/test");
        Assertions.assertEquals("Вычислите степень: 10^2", testBot.getMessage(0));
        botLogic.processCommand(user, "100");
        Assertions.assertEquals("Правильный ответ!", testBot.getMessage(1));
        Assertions.assertEquals("Сколько будет 2 + 2 * 2", testBot.getMessage(2));
        botLogic.processCommand(user, "6");
        Assertions.assertEquals("Правильный ответ!", testBot.getMessage(3));
        Assertions.assertEquals("Тест завершен", testBot.getMessage(4));
    }

    /**
     * Негативный тест команды /test
     * Обработка неправильных ответов
     */
    @Test
    @DisplayName("/test - негативная проверка (неправ. ответ)")
    void processCommandTestIncorrectAnswerTest() {
        botLogic.processCommand(user, "/test");
        Assertions.assertEquals("Вычислите степень: 10^2", testBot.getMessage(0));
        botLogic.processCommand(user, "101");
        Assertions.assertEquals("Вы ошиблись, верный ответ: 100", testBot.getMessage(1));
        Assertions.assertEquals("Сколько будет 2 + 2 * 2", testBot.getMessage(2));
        botLogic.processCommand(user, "7");
        Assertions.assertEquals("Вы ошиблись, верный ответ: 6", testBot.getMessage(3));
        Assertions.assertEquals("Тест завершен", testBot.getMessage(4));
    }

    /**
     * Позитивный тест команды /notify
     */
    @Test
    @DisplayName("/notify - позитивная проверка")
    void processCommandNotifyTest() throws InterruptedException {
        botLogic.processCommand(user, "/notify");
        Assertions.assertEquals("Введите текст напоминания", testBot.getMessage(0));
        botLogic.processCommand(user, "test");
        Assertions.assertEquals("Через сколько секунд напомнить?", testBot.getMessage(1));
        botLogic.processCommand(user, "1");
        Assertions.assertEquals("Напоминание установлено", testBot.getMessage(2));
        Assertions.assertEquals(3, testBot.getMessages().size());
        Thread.sleep(1020); // +20 мс для отправки сообщения
        Assertions.assertEquals("Сработало напоминание: 'test'", testBot.getMessage(3));
    }

    /**
     * Негативный тест команды /notify
     * Невалидный ввод времени
     */
    @Test
    @DisplayName("/notify - негативная проверка (невалид. ввод)")
    void processCommandNotifyInvalidInputTimeTest() {
        botLogic.processCommand(user, "/notify");
        Assertions.assertEquals("Введите текст напоминания", testBot.getMessage(0));
        botLogic.processCommand(user, "test");
        Assertions.assertEquals("Через сколько секунд напомнить?", testBot.getMessage(1));
        botLogic.processCommand(user, "invalid");
        Assertions.assertEquals("Пожалуйста, введите целое число", testBot.getMessage(2));
    }

    /**
     * Позитивный тест команды /repeat
     * Проверка с повторной ошибкой в задачи
     * Проверка удаления вопроса из списка для повторения после правильного ответа
     */
    @Test
    @DisplayName("/repeat - позитивная проверка")
    void processCommandRepeatTest() {
        botLogic.processCommand(user, "/test");
        botLogic.processCommand(user, "101");
        botLogic.processCommand(user, "6");

        botLogic.processCommand(user, "/repeat");
        Assertions.assertEquals("Вычислите степень: 10^2", testBot.getMessage(5));
        botLogic.processCommand(user, "101");
        Assertions.assertEquals("Вы ошиблись, верный ответ: 100", testBot.getMessage(6));
        botLogic.processCommand(user, "/repeat");
        botLogic.processCommand(user, "100");
        Assertions.assertEquals("Правильный ответ!", testBot.getMessage(9));
        Assertions.assertEquals("Тест завершен", testBot.getMessage(10));
        botLogic.processCommand(user, "/repeat");
        Assertions.assertEquals("Нет вопросов для повторения", testBot.getMessage(11));
    }
}
