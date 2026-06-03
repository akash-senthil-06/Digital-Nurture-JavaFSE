package Exercise24;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {

    public static void main(String[] args) {
        // create an ArrayList of Strings
        ArrayList<String> cityList = new ArrayList<>();

        // add elements one by one
        cityList.add("Mumbai");
        cityList.add("Delhi");
        cityList.add("Bangalore");
        cityList.add("Chennai");
        cityList.add("Kolkata");

        System.out.println("Initial list: " + cityList);
        System.out.println("Total cities: " + cityList.size());

        // remove an element by value
        boolean wasRemoved = cityList.remove("Delhi");
        System.out.println("Removed Delhi? " + wasRemoved + " | Now: " + cityList);

        // add at a specific index
        cityList.add(1, "Hyderabad");
        System.out.println("After inserting at index 1: " + cityList);

        // get element at index
        String secondCity = cityList.get(1);
        System.out.println("City at index 1: " + secondCity);

        // check if contains
        boolean hasChennai = cityList.contains("Chennai");
        System.out.println("Contains Chennai? " + hasChennai);

        // sort the list
        Collections.sort(cityList);
        System.out.println("Sorted list: " + cityList);

        // iterate using enhanced for-loop
        System.out.println("--- Iterating ---");
        for (String city : cityList) {
            System.out.println(">> " + city);
        }

        // remove all elements
        cityList.clear();
        System.out.println("After clear, size = " + cityList.size());
    }
}
