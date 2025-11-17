package example.bot;

import java.util.ArrayList;
import java.util.List;

/**
 * Бот для тестирования класса {@link BotLogic}
 *
 * @author Daria
 */
public class TestBot implements Bot {

    private final List<String> messages = new ArrayList<>();

    /**
     * Добавляет сообщение в коллекцию
     * Тестовый вариант реализации
     */
    @Override
    public void sendMessage(Long chatId, String message) {
        messages.add(message);
    }

    /**
     * Возвращет все сообщения бота
     */
    public List<String> getMessages() {
        return messages;
    }

    /**
     * Возвращет элемент по индексу
     */
    public String getMessage(int index) {
        return messages.get(index);
    }
}
