/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.assignments;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author GAAMA
 */
public class Assignments {

    static Scanner in = new Scanner(System.in);

    public static int mainMenu() {
        System.out.println("Main Menu: ");
        System.out.println("1.Display Seats");
        System.out.println("2.Book Seat");
        System.out.println("3.Cancel Booking");
        System.out.println("4.Show All Movies");
        System.out.println("5.Show Number Of Avvailable and Booked Seats");
        System.out.println("0.Exit");

        System.out.print("Enter Your option: ");
        return in.nextInt();
    }

    public static void displayseats(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[0].length; j++) {
                System.out.print("Seat" + (j + 1) + " : " + seats[i][j] + " ");
            }
            System.out.println("");
        }

    }

    public static boolean checkSeatNumber(int n) {

        int colNum = n % 10;

        int rowNum = n / 10;

        if ((rowNum >= 1 && rowNum <= 5) && (colNum >= 1 && colNum <= 6)) {
            return true;
        } else {
            return false;
        }

    }

    public static void bookSeat(int seatNum, char[][] seats) {
        int rowNum = seatNum / 10, colNum = seatNum % 10;

        seats[rowNum - 1][colNum - 1] = 'X'; //because out of range error
        System.out.println("The seat Number " + seatNum + " is Reserved");
    }

    public static void cancelBooking(int seatNum, char seats[][]) {
        int colNum = seatNum % 10;
        int rowNum = seatNum / 10;
        seats[rowNum-1][colNum-1] = 'O';
        System.out.println("Your Book Has Been Canceled");

    }

    public static void bookedAvailableSeats(char[][] seats) {
        int bookedCntr = 0;
        int availableCntr = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[0].length; j++) {
                if (seats[i][j] == 'X') {
                    bookedCntr++;
                } else {
                    availableCntr++;
                }
            }
            
        }

        System.out.println("Available Seat: " + availableCntr + " , " + "Booked seats: " + bookedCntr);
        if(bookedCntr>=24)
            System.out.println("Almost Full");
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        char[][] seats = {{'O', 'O', 'O', 'O', 'O', 'O'}, {'O', 'O', 'O', 'O', 'O', 'O'}, {'O', 'O', 'O', 'O', 'O', 'O'}, {'O', 'O', 'O', 'O', 'O', 'O'}, {'O', 'O', 'O', 'O', 'O', 'O'}};
        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};

      int seatNum=0;

        All:
        {
            while (true) {
                int option = mainMenu();
                switch (option) {
                    case 1:
                        displayseats(seats);
                        break;
                    case 2:
                        while (true) {
                            System.out.println("Enter Seat Number: ");
                            seatNum = in.nextInt();
                            if (!checkSeatNumber(seatNum)) {
                                System.out.println("Invalid Seat");
                            } else {
                                break;
                            }
                        }
                        bookSeat(seatNum, seats);
                        break;
                    case 3:
                        cancelBooking(seatNum, seats);
                        break;
                    case 4:
                        for (int i = 0; i < movieNames.length; i++) {
                            System.out.print(movieNames[i] + " ");
                        }
                        break;
                    case 5:
                        bookedAvailableSeats(seats);
                        break;
                    case 0:
                        System.out.println("Good Bye,and Thanks for using Our System");
                        break All;

                }

            }

        }

    }
}
