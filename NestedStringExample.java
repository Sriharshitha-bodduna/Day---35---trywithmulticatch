package com.codegnan.trywithmulticatch;


import java.util.Scanner;

public class NestedStringExample {

    public static int nestedStringArray(String str, int index) {
        // Handle "null" input as actual null
        if ("null".equals(str)) {
            str = null;
        }

        String[] arr = {"element"}; // Example array with 1 element
        
        try {
            // Outer try: check string length
            int length = str.length(); // May throw NullPointerException
            
            try {
                // Inner try: access array at given index
                String val = arr[index]; // May throw ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                return -1;
            }
            
            return length; // Return string length if everything is fine
        } catch (NullPointerException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();  // Read string
        int index = sc.nextInt();    // Read index
        
        int result = nestedStringArray(str, index);
        System.out.println(result);
        
        sc.close();
    }
}
