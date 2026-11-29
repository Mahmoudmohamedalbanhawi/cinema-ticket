package org.example;


import java.util.Scanner;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void displaySeats(char[][] seats) {
        System.out.println("Cinema:");
        System.out.print("  ");
        for (int i = 1; i <= seats[0].length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void bookSeat(char[][] seats, int row, int seat) {
        if (seats[row - 1][seat - 1] == 'X') {
            System.out.println("That ticket has already been purchased!");
        } else {
            seats[row - 1][seat - 1] = 'X';
            System.out.println("Ticket booked successfully!");
        }
    }
    public static void cancelSeat(char[][] seats, int row, int seat) {
        if (seats[row - 1][seat - 1] == 'O') {
            System.out.println("That ticket has not been purchased yet!");
        } else {
            seats[row - 1][seat - 1] = 'O';
            System.out.println("Ticket canceled successfully!");
        }
    }
    public static void displayAllMovies(String[] movies) {
        System.out.println("Available Movies:");
        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]);
        }
    }
    public static void showNumberOfAvailableSeats(char[][] seats) {
        int availableSeats = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'O') {
                    availableSeats++;
                }
            }
        }
        System.out.println("Number of available seats: " + availableSeats);
    }
    public static void mainMenu()
    {
        System.out.println("1. Display Seats");
        System.out.println("2. Book a Seat");
        System.out.println("3. Cancel a Seat");
        System.out.println("4. Display All Movies");
        System.out.println("5. Show Number of Available Seats");
        System.out.println("6. Exit");
    }

    public static void main(String[] args) {
    boolean exit = false;
    char [][] seats = new char[5][6] ;
    String[] movies = {"Movie 1", "Movie 2", "Movie 3", "Movie 4", "Movie 5"};
    // Initialize seats with 'O' for available
    for (int i = 0; i < seats.length; i++) {
        for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
        while (!exit) {
            mainMenu();
            System.out.print("Enter your choice: ");
            Scanner scanner = new Scanner(System.in);
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                    System.out.print("Enter row number: ");
                    int row = scanner.nextInt();
                    System.out.print("Enter seat number: ");
                    int seat = scanner.nextInt();
                    bookSeat(seats, row, seat);
                    break;
                case 3:
                    System.out.print("Enter row number: ");
                    row = scanner.nextInt();
                    System.out.print("Enter seat number: ");
                    seat = scanner.nextInt();
                    cancelSeat(seats, row, seat);
                    break;
                case 4:
                    displayAllMovies(movies);
                    break;
                case 5:
                    showNumberOfAvailableSeats(seats);
                    break;
                case 6:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}