package problema1;


import java.util.*;

public class DictionaryImpl implements Dictionary {
    private final Map<String, List<String>> words= new HashMap<>();

    @Override
    public void defineWord(String word, String definition) {
        if (!words.containsKey(word)) {
            words.put(word, new ArrayList<>());
        }
        words.get(word).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!words.containsKey(word)) {
            throw new NotDefinedException("La palabra '" + word + "' no está en el diccionario");
        }
        return words.get(word);
    }
}
