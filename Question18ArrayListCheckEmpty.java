// Question 18: Write a Java program to test an array list is empty or not.

import java.util.ArrayList;
import java.util.Arrays;

public class Question18ArrayListCheckEmpty {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println("Before clear: " + colors.isEmpty());
        colors.clear();
        System.out.println("After clear: " + colors.isEmpty());
    }
}
