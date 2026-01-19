package com.yurii.pavlenko;

/**
 * Task_36_App: Vacation Planner Logic.
 * Demonstrates the precedence of logical operators where AND (&&)
 * is evaluated before OR (||) without the use of extra parentheses.
 */
public class Task_36_App {
    public static void main(String[] args) {
        // Initial planning variables
        boolean toTheSea = true;
        boolean hasPlaneTickets = false;
        boolean hasHotelRooms = true;

        // Logical evaluation: vacationHappened = toTheSea || (hasPlaneTickets && hasHotelRooms)
        // Since && has higher precedence, the hotel/ticket check happens first.
        boolean vacationHappened = toTheSea || hasPlaneTickets && hasHotelRooms;

        // Output the final result to the console
        System.out.println("Did the vacation happen? " + vacationHappened);
    }
}