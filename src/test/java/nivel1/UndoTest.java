package nivel1;

import org.example.nivel1.model.Undo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UndoTest {

    @BeforeEach
    void resetSingleton() throws Exception {
        Field instanceField = Undo.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
    }

    @Test
    void shouldAddCommandsToUndoHistory() {
        Undo undo = Undo.getInstance();
        undo.addCommand("comando1");
        undo.addCommand("comando2");
        List<String> history = getHistory(undo);
        assertEquals(2, history.size());
        assertTrue(history.contains("comando2"));
    }

    @Test
    void shouldRemoveLastCommandWithUndo() {
        Undo undo = Undo.getInstance();
        undo.addCommand("comandoA");
        undo.addCommand("comandoB");
        undo.undoCommand();
        List<String> history = getHistory(undo);
        assertEquals(1, history.size());
        assertEquals("comandoA", history.get(0));
    }

    @Test
    void shouldNotThrowErrorWhenUndoOnEmptyHistory() {
        Undo undo = Undo.getInstance();
        undo.undoCommand();
        assertTrue(getHistory(undo).isEmpty());
    }

    @SuppressWarnings("unchecked")
    private List<String> getHistory(Undo undo) {
        try {
            Field field = Undo.class.getDeclaredField("history");
            field.setAccessible(true);
            return (List<String>) field.get(undo);
        } catch (Exception e) {
            fail("Error al acceder al historial: " + e.getMessage());
            return null;
        }
    }
}
