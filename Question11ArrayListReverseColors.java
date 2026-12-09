// Question 11: Write a Java program to reverse elements in a array list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question11ArrayListReverseColors {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.reverse(colors); // Reverse the current order.
        System.out.println(colors);
    }
}
