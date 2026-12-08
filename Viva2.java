/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2;

/**
 *
 * @author chiam
 */


import java.util.Scanner;

public class Viva2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] available = new int[3];

        String[] lockerNames = {
            "Small", "Medium", "Large"
        };

        int[] largeLocker = {30, 40, 50};

        boolean validLockers;

        do {
            System.out.print(
                "Enter available lockers (Small Medium Large): "
            );

            validLockers = true;

            for (int i = 0; i < 3; i++) {

                if (input.hasNextInt()) {        //check whether the next input is integer

                    available[i] = input.nextInt();        //read the next integer entered by the user

                    if (available[i] < 0 || available[i] > 20) {
                        validLockers = false;
                    }   // must between 0 and 200

                } else {
                    input.next();
                    validLockers = false;    //if user input like abc, return false
                }
            }

            if (!validLockers) {
                System.out.println(
                    "Invalid input. Locker quantities must be integers between 0 and 20."
                );
            }

        } while (!validLockers);


        System.out.print("Enter number of parcels: ");

        int numParcels = readValidInt(input, 1, 20);


        String[] results = new String[numParcels];     //if user enters 3 parcel, it will create array with 3 parcel


        for (int p = 0; p < numParcels; p++) {

            int[] parcel = new int[3];    //store 3 dimension of current parcel

            boolean validDimensions;

            do {
                System.out.print(
                    "Parcel " + (p + 1) + " dimensions: "     //p+1 cuz loop start at 1 but user expected parcel numbering start at 1
                );

                validDimensions = true;

                for (int i = 0; i < 3; i++) {

                    if (input.hasNextInt()) {

                        parcel[i] = input.nextInt();

                        if (parcel[i] < 1 || parcel[i] > 100) {
                            validDimensions = false;
                        }

                    } else {
                        input.next();
                        validDimensions = false;
                    }
                }

                if (!validDimensions) {
                    System.out.println(
                        "Invalid input. Dimensions must be integers between 1 and 100."
                    );
                }

            } while (!validDimensions);


            sortDimensions(parcel);

            int result = assignLocker(parcel, available);

            if (result != -1) {

                results[p] = lockerNames[result]
                             + " locker assigned.";

            } else if (!canFit(parcel, largeLocker)) {

                results[p] = "Parcel exceeds all locker sizes.";

            } else {

                results[p] = "No suitable locker available.";
            }
        }


        System.out.println();

        for (int p = 0; p < numParcels; p++) {

            System.out.println(
                "Parcel " + (p + 1) + ": " + results[p]
            );
        }


        System.out.println("\nRemaining lockers:");

        for (int i = 0; i < 3; i++) {

            System.out.println(
                lockerNames[i] + ": " + available[i]
            );
        }

        input.close();
    }


    public static void sortDimensions(int[] dimensions) {

        for (int i = 0; i < dimensions.length - 1; i++) {

            for (int j = i + 1; j < dimensions.length; j++) {

                if (dimensions[i] > dimensions[j]) {

                    int temp = dimensions[i];

                    dimensions[i] = dimensions[j];

                    dimensions[j] = temp;
                }
            }
        }
    }


    public static boolean canFit(int[] parcel, int[] locker) {

        return parcel[0] <= locker[0]
            && parcel[1] <= locker[1]
            && parcel[2] <= locker[2];
    }


    public static int assignLocker(int[] parcel, int[] available) {

        int[][] lockers = {
            {10, 20, 30},
            {20, 30, 40},
            {30, 40, 50}
        };

        for (int i = 0; i < lockers.length; i++) {

            if (canFit(parcel, lockers[i])
                    && available[i] > 0) {

                available[i]--;

                return i;
            }
        }

        return -1;
    }


    public static int readValidInt(
            Scanner input, int min, int max) {

        int value;

        do {

            while (!input.hasNextInt()) {

                System.out.print(
                    "Invalid input. Enter an integer: "
                );

                input.next();
            }

            value = input.nextInt();

            if (value < min || value > max) {

                System.out.print(
                    "Enter a value between "
                    + min + " and " + max + ": "
                );
            }

        } while (value < min || value > max);

        return value;
    }
}


