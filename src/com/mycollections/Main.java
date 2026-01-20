/**
 *  Java program to illustrate collection of unic elements Set.
 */

package com.mycollections;

import java.util.HashSet;
import java.util.Set;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating a HashSet.
        // Declaring an object of type String.
        Set<String> mySet = new HashSet<>();

        // Adding elements using add() method.
        mySet.add("Venigret");
        mySet.add("Cesar");
        mySet.add("Potatoes Salad");
        mySet.add("Olive Salad");
        mySet.add("Autumn Salad");

        // Printing elements of the mySet to console.
        System.out.println(mySet); // Output: [Potatoes Salad, Autumn Salad, Venigret, Olive Salad, Cesar]

        // Adding "Cesar" one more time.
        mySet.add("Cesar");

        // Printing elements of the mySet to console. No change. Only unic elements.
        System.out.println(mySet); // Output: [Potatoes Salad, Autumn Salad, Venigret, Olive Salad, Cesar]

    }
}