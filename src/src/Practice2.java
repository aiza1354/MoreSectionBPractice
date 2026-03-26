/*
Section B

Write a program that gets the user to enter a positive integer.
It should keep doing this until they enter a value greater than 0.

The program should then tell the user whether the number is a balanced number, an unbalanced left number,
 an unbalanced right number, or cannot be classified.
To classify a number, split its digits into a left half and a right half.
The middle digit of an odd-length number is ignored.
    • The left sum is the sum of the digits in the left half.
    • The right sum is the sum of the digits in the right half.

A balanced number is one where the left sum equals the right sum.
An unbalanced left number is one where the left sum is greater than the right sum.
An unbalanced right number is one where the right sum is greater than the left sum.
A single digit number cannot be classified.

Examples
    • 1230 has left half 12 and right half 30. Left sum = 3, right sum = 3. It is a balanced number.
    • 123 has left half 1, middle digit 2 (ignored), right half 3. Left sum = 1, right sum = 3. It is an unbalanced right number.
    • 9516 has left half 95 and right half 16. Left sum = 14, right sum = 7. It is an unbalanced left number.
7 cannot be classified.
*/
import java.util.ArrayList;
import java.util.Scanner;

public class Practice2 {
    public static void main (String [] args) {
        Scanner scanner = new Scanner (System.in);
        boolean running = true;
        int userInput = 0;
        String stringuserInput = "";
        while (running) {
            System.out.println("Please enter a positive number.");
            userInput = scanner.nextInt();
            if (userInput > 0) {
                running = false;
                stringuserInput = Integer.toString(userInput);
            }
        }
        int lengthOfInput = stringuserInput.length();
        if (lengthOfInput == 1) {
            System.out.println("Number cannot be classified.");
        } else {
            int middleOfDigit = lengthOfInput/2;
            int leftSum = 0;
            int rightSum = 0;
            for (int i = 0; i < middleOfDigit; i++) {
                leftSum += Character.getNumericValue(stringuserInput.charAt(i));
            }
            int rightStart = 0;
            if (lengthOfInput % 2 == 0){
                rightStart = middleOfDigit;
            } else {
                rightStart = middleOfDigit + 1;
            }
            for (int i = rightStart; i < lengthOfInput; i++) {
                rightSum += Character.getNumericValue(stringuserInput.charAt(i));
            }
            if (leftSum == rightSum) {
                System.out.println("Balanced Number!");
            } else if (leftSum > rightSum) {
                System.out.println("Unbalanced Left Number!");
            } else {
                System.out.println("Unbalanced right number!");
            }
        }
    }
}