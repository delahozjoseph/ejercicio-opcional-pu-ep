package problema1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DictionaryImplTest {
    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new DictionaryImpl(); // diccionario vacío nuevo antes de cada test
    }

    @Test
    void emptyDictionary()  {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("gato"));
    }

    @Test
    void wordWithOneDefinition() throws NotDefinedException {
        dictionary.defineWord("gato", "animal doméstico");
        assertEquals(List.of("animal doméstico"), dictionary.getDefinitions("gato"));
    }

    @Test
    void wordWithMultipleDefinition() throws NotDefinedException {
        dictionary.defineWord("gato", "animal doméstico");
        dictionary.defineWord("gato", "elevador hidraulico");
        assertEquals(List.of("animal doméstico","elevador hidraulico"), dictionary.getDefinitions("gato"));
    }

    @Test
    void unknownWord() {
        dictionary.defineWord("gato", "animal doméstico");
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("perro"));

    }

    @Test
    void duplicateDifinitions() throws NotDefinedException {
        dictionary.defineWord("gato", "animal doméstico");
        dictionary.defineWord("gato", "animal doméstico");
        assertEquals(List.of("animal doméstico"), dictionary.getDefinitions("gato"));
    }

    @Test
    void multipleWords() throws NotDefinedException {
        dictionary.defineWord("gato", "animal doméstico");
        dictionary.defineWord("perro", "animal doméstico canino");
        assertEquals(List.of("animal doméstico"), dictionary.getDefinitions("gato"));
        assertEquals(List.of("animal doméstico canino"), dictionary.getDefinitions("perro"));
    }

    @Test
    void emptyWords()  {

        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord("", "animal domestico"));
    }

    @Test
    void nullWods() {

        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord(null, "animal domestico"));
    }

    @Test
    void emptyDefinitions() {

        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord("gato", ""));
    }

    @Test
    void nullDefinitions() {

        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord("gato",  null));
    }

    @Test
    void blankWord() {

        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord(" ", "animal domestico"));

    }

    @Test
    void multipleBlanksWord() {

        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord("  ", "animal domestico"));
    }



    @Test
    void blankDefinition() {
        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord("gato", " "));

    }

    @Test
    void multipleBlanksDefinition() {
        assertThrows(InvalidWordsException.class, () -> dictionary.defineWord("perro", "   "));
    }

}