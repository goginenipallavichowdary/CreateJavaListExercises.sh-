// Question 10: Write a Java program to shuffle elements in a array list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question10ArrayListShuffleColors {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.shuffle(colors); // The order may change on each run.
        System.out.println(colors);
    }
}
