package problema2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MergerTest {

    private Merger merge;

    @BeforeEach
    void setUp() {
        merge = new Merger();
    }

    @Test
    void firstListIsEmpty(){

        List<Integer> list2= Arrays.asList(2,4,6);

        assertEquals(Arrays.asList(2,4,6), merge.mergeSorted(Collections.emptyList(), list2));
    }

    @Test
    void secondListIsEmpty(){

        List<Integer> list1= Arrays.asList(1,3,5);

        assertEquals(Arrays.asList(1,3,5), merge.mergeSorted(list1, Collections.emptyList()));
    }

    @Test
    void unsortedFirstList(){
        List<Integer> list1= Arrays.asList(1,5,3);
        List<Integer> list2= Arrays.asList(2,4,6);

        assertThrows(IllegalArgumentException.class , () -> merge.mergeSorted(list1,list2));
    }

    @Test
    void unsortedSecondList(){
        List<Integer> list1= Arrays.asList(1,3,5);
        List<Integer> list2= Arrays.asList(2,6,4);

        assertThrows(IllegalArgumentException.class , () -> merge.mergeSorted(list1,list2));
    }

    @Test
    void correctFunction(){
        List<Integer> list1= Arrays.asList(1,3,5);
        List<Integer> list2= Arrays.asList(2,4,6);

        assertEquals(Arrays.asList(1,2,3,4,5,6), merge.mergeSorted(list1, list2));

    }

    @Test
    void firstListFirst(){
        List<Integer> list1= Arrays.asList(1,2,3);
        List<Integer> list2= Arrays.asList(4,5,6);

        assertEquals(Arrays.asList(1,2,3,4,5,6), merge.mergeSorted(list1, list2));
    }

    @Test
    void secondListFirst(){

        List<Integer> list1= Arrays.asList(4,5,6);
        List<Integer> list2= Arrays.asList(1,2,3);


        assertEquals(Arrays.asList(1,2,3,4,5,6), merge.mergeSorted(list1, list2));
    }

    @Test
    void commonNumbers(){
        List<Integer> list1= Arrays.asList(1,3,5);
        List<Integer> list2= Arrays.asList(3,5,6);

        assertEquals(Arrays.asList(1,3,5,6), merge.mergeSorted(list1, list2));
    }

    @Test
    void sameList(){
        List<Integer> list1= Arrays.asList(1,3,5);
        List<Integer> list2= Arrays.asList(1,3,5);

        assertEquals(Arrays.asList(1,3,5), merge.mergeSorted(list1, list2));
    }

    @Test
    void negativeNumbers(){
        List<Integer> list1= Arrays.asList(-6,4,5);
        List<Integer> list2= Arrays.asList(-2,1,3);


        assertEquals(Arrays.asList(-6,-2,1,3,4,5), merge.mergeSorted(list1, list2));
    }

    @Test
    void bothLishEmpty() {

        assertEquals(Collections.emptyList(), merge.mergeSorted(Collections.emptyList(), Collections.emptyList()));
    }

    @Test
    void firstListDuplicatedNumbers() {
        List<Integer> list1= Arrays.asList(1,3,3);
        List<Integer> list2= Arrays.asList(2,4,6);

        assertThrows(IllegalArgumentException.class , () -> merge.mergeSorted(list1,list2));
    }

    @Test
    void secondListDuplicatedNumbers() {
        List<Integer> list1= Arrays.asList(1,3,5);
        List<Integer> list2= Arrays.asList(2,4,4);

        assertThrows(IllegalArgumentException.class , () -> merge.mergeSorted(list1,list2));
    }


}