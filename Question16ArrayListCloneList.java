// Question 16: Write a Java program to clone an array list to another array list.

import java.util.ArrayList;
import java.util.Arrays;

public class Question16ArrayListCloneList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        @SuppressWarnings("unchecked") // clone() returns Object.
        ArrayList<String> copy = (ArrayList<String>) colors.clone();
        System.out.println(copy);
    }
}
