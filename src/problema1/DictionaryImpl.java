package problema1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {
    private final Map<String, List<String>> words= new HashMap<>();

    @Override
    public void defineWord(String word, String definition) {
        if (word == null || word.isBlank()){
            throw new InvalidWordsException("la palabra no puede ser null ni estar vacio");
        }
        if (definition == null || definition.isBlank()){
            throw new InvalidWordsException("la definición no puede ser null ni estar vacio");
        }
        if (!words.containsKey(word)) {
            words.put(word, new ArrayList<>());
        }
        if (!words.get(word).contains(definition)) {
            words.get(word).add(definition);
        }
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!words.containsKey(word)) {
            throw new NotDefinedException("La palabra '" + word + "' no está en el diccionario");
        }
        return words.get(word);
    }
}
