package com.codegnan.trywithmulticatch;


import java.util.Scanner;

public class NestedTryExample {

    public static int nestedProcess(String str, int index) {
        int[] arr = {10, 20, 30}; // Example array to access
        
        try {
            // Outer try: parse the string
            int num = Integer.parseInt(str);
            
            try {
                // Inner try: access array
                int val = arr[index]; // This may throw ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                return -1; // Return -1 if index is invalid
            }
            
            return num; // Return parsed number if everything is fine
        } catch (NumberFormatException e) {
            return -1; // Return -1 if parsing fails
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();      // Read string
        int index = sc.nextInt();        // Read index
        
        int result = nestedProcess(str, index);
        System.out.println(result);
        
        sc.close();
    }
}
