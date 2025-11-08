package example.note;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Тесты класса {@link NoteLogic}
 *
 * @author Daria
 */
@DisplayName("Тесты NoteLogic")
public class NoteLogicTests {

    private NoteLogic noteLogic;

    /**
     * Инициализация тестового окружения:
     * Создание экземляра NoteLogic
     */
    @BeforeEach
    void initEach() {
        this.noteLogic = new NoteLogic();
    }

    /**
     * Позитивный тест команды /add
     */
    @Test
    @DisplayName("/add - позитивная проверка")
    void handleMessageAddTest() {
        String addNote = noteLogic.handleMessage("/add test");
        String notes = noteLogic.handleMessage("/notes");
        Assertions.assertEquals("Note added!", addNote);
        Assertions.assertEquals("Your notes: 1. test", notes);
    }

    /**
     * Позитивный тест команды /notes
     */
    @Test
    @DisplayName("/notes - позитивная проверка")
    void handleMessageNotesTest() {
        noteLogic.handleMessage("/add test1");
        noteLogic.handleMessage("/add test2");
        String notes = noteLogic.handleMessage("/notes");
        Assertions.assertEquals("Your notes: 1. test1; 2. test2", notes);
    }

    /**
     * Позитивный тест команды /edit
     */
    @Test
    @DisplayName("/edit - позитивная проверка")
    void handleMessageEditTest() {
        noteLogic.handleMessage("/add test");
        String editNote = noteLogic.handleMessage("/edit 1 test1");
        String notes = noteLogic.handleMessage("/notes");
        Assertions.assertEquals("Note edited!", editNote);
        Assertions.assertEquals("Your notes: 1. test1", notes);
    }

    /**
     * Позитивный тест команды /del
     */
    @Test
    @DisplayName("/del - позитивная проверка")
    void handleMessageDelTest() {
        noteLogic.handleMessage("/add test1");
        noteLogic.handleMessage("/add test2");
        String delNote = noteLogic.handleMessage("/del 2");
        String notes = noteLogic.handleMessage("/notes");
        Assertions.assertEquals("Note deleted!", delNote);
        Assertions.assertEquals("Your notes: 1. test1", notes);
    }
}
