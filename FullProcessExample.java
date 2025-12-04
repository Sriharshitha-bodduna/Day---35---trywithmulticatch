package com.codegnan.trywithmulticatch;


import java.util.Scanner;

public class FullProcessExample {

    public static int fullProcess(String str, int divisor) {
        int result = 0;
        
        try {
            // Try to parse the string and divide
            int num = Integer.parseInt(str); // may throw NumberFormatException
            result = num / divisor;          // may throw ArithmeticException (e.g., divide by 0)
        } catch (NumberFormatException e) {
            result = 0; // invalid number
        } catch (ArithmeticException e) {
            result = 0; // division error
        } finally {
            System.out.println("Logged"); // always logs
        }
        
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();   // Read string
        int divisor = sc.nextInt();   // Read divisor
        
        int result = fullProcess(str, divisor);
        System.out.println(result);   // Print result
        
        sc.close();
    }
}
