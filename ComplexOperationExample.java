package com.codegnan.trywithmulticatch;


import java.util.Scanner;

public class ComplexOperationExample {

    // Method declares that it may throw Exception
    public static int complexOperation(String str, int index) throws Exception {
        int[] arr = {10}; // Example array with 1 element
        int result = -1;

        try {
            // Attempt to parse string
            int num = Integer.parseInt(str); // may throw NumberFormatException

            // Throw an exception if index is negative for demonstration
            if (index < 0) {
                throw new Exception("Negative index not allowed");
            }

            try {
                // Attempt to access array element
                int val = arr[index]; // may throw ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                return -1;
            }

            result = num; // parsing successful and array access valid
        } catch (NumberFormatException | NullPointerException e) { // multi-catch
            result = -1;
        } finally {
            // This block always runs
            // Could log or clean up resources
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        int index = sc.nextInt();

        int result;
        try {
            result = complexOperation(str, index);
        } catch (Exception e) {
            result = -1; // In case any Exception thrown from method
        }

        System.out.println(result);

        sc.close();
    }
}
