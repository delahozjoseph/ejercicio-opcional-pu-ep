package problema2;

import java.util.List;
import java.util.stream.Stream;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2) throws IllegalArgumentException{
        if (!isSortedWithoutDuplicates(list1)) throw new IllegalArgumentException("lista 1 no ordenada o tiene elementos repetidos");
        if (!isSortedWithoutDuplicates(list2)) throw new IllegalArgumentException("lista 2 no ordenada o tiene elementos repetidos");

        return  Stream.concat(list1.stream(), list2.stream()).distinct().sorted().toList();

    }

    private boolean isSortedWithoutDuplicates(List<Integer> list){
        for (int n = 1; n < list.size(); n++) {
            if (list.get(n) <= list.get(n-1)){
                return false;
            }
        }
        return true;
    }

}
