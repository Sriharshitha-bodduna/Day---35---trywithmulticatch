package com.codegnan.trywithmulticatch;


import java.util.Scanner;

public class NestedAccessExample {

    public static int nestedAccess(String str, int index) {
        boolean processed = false;
        int result = -1;
        
        // Convert "null" input to actual null
        if ("null".equals(str)) {
            str = null;
        }
        
        String[] arr = {"element"}; // Example array with 1 element
        
        try {
            // Outer try: get string length
            int length = str.length(); // may throw NullPointerException
            
            try {
                // Inner try: access array at given index
                String val = arr[index]; // may throw ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                return -1; // Inner exception
            }
            
            result = length; // Set result if everything is fine
        } catch (NullPointerException e) {
            result = -1; // Outer exception
        } finally {
            processed = true;
            System.out.println(processed); // Print processed flag
        }
        
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();  // Read string
        int index = sc.nextInt();    // Read index
        
        int result = nestedAccess(str, index);
        System.out.println(result);  // Print result
        
        sc.close();
    }
}
