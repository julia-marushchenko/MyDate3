/**
 *  Java program to demonstrate Date class.
 */

package com.mydate;

import java.util.Date;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating Date instance.
        Date date = new Date();

        // Printing current date with String month and date representation.
        System.out.println(date);

        // Printing current date on timeline with number date representation.
        System.out.println(date.toInstant());

        // Creating another date.
        Date date1 = new Date();

        // Setting date of 01.01.2020.
        date1.setTime(31556952000L * 50);

        // Printing setted date.
        System.out.println(date1); // Output: Wed Jan 01 04:00:00 CET 2020

        // Creating another date.
        Date date2 = new Date();

        // Setting date of 14.03.2025.
        date2.setTime(31556952000L * 56 + 86400000L * 73);

        // Printing setted date.
        System.out.println(date2); // Output: Sat Mar 14 14:55:12 CET 2026

        // Checking if date2 is before current date.
        boolean isBefore = date2.before(date);

        // Printing result to console.
        if (isBefore) {

            System.out.println("date2 14.03.2026 is before current date.");

        }

    }
}
