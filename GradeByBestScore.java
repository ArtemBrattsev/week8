/**
 * GradeByBestScore.java
 * COP2250 - Assignment 7 (Exercise 7.1)
 * 
 * Read student scores, find the best, assign grades on a curve.
 * 
 * DIRECTIONS: Follow each STEP below. Do them in order.
 *             Compile and test after each STEP.
 */

import java.util.Scanner;

public class GradeByBestScore {

    public static void main(String[] args) {

        // STEP 1: Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // STEP 2: Ask the user how many students there are
        System.out.print("Enter the number of students: ");
        int n = input.nextInt();  // store the number of students

        // STEP 3: Create an integer array to store student scores
        // The size of the array is n (number of students)
        int[] scores = new int[n];

        // STEP 4: Read scores into the array
        System.out.print("Enter " + n + " scores: ");

        // Loop through the array and store each score
        for (int i = 0; i < n; i++) {
            scores[i] = input.nextInt();
        }

        // STEP 5: Find the best (maximum) score
        // Assume the first score is the best initially
        int best = scores[0];

        // Start from index 1 since we already used index 0
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > best) {
                best = scores[i];  // update best if a higher score is found
            }
        }

        // STEP 6: Assign grades based on the curve
        // Loop through the array again to determine each student's grade
        for (int i = 0; i < scores.length; i++) {

            char grade;  // variable to store letter grade

            // Grade is based on how far the score is from the best score
            if (scores[i] >= best - 10)
                grade = 'A';
            else if (scores[i] >= best - 20)
                grade = 'B';
            else if (scores[i] >= best - 30)
                grade = 'C';
            else if (scores[i] >= best - 40)
                grade = 'D';
            else
                grade = 'F';

            // Print student number, score, and assigned grade
            System.out.println("Student " + i +
                               " score is " + scores[i] +
                               " and grade is " + grade);
        }

        // STEP 7: Close the Scanner
        input.close();
    }
}