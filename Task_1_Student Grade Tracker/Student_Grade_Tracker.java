
import java.util.Scanner;

public class Student_Grade_Tracker {

  // Method created for print Arrays
  public static void print(String[] name, int[] score) {

    for (int i = 0; i < name.length; i++) {
      System.out.println(name[i] + "                 " + score[i]);
    }
  }

  // Method Created for Get Max Score in the Students
  public static int max(int[] score) {

    int max = Integer.MIN_VALUE;
    for (int i = 0; i < score.length; i++) {

      if (max < score[i]) {
        max = score[i];
      }
    }
    return max;
  }

  // Method Created for Get Max Score in the Students
  public static int min(int[] score) {

    int min = Integer.MAX_VALUE;
    for (int i = 0; i < score.length; i++) {

      if (score[i] < min) {
        min = score[i];
      }
    }
    return min;
  }

  // Method Created for Getting Average Score of Students
  public static double avg(int[] score) {

    int sum = 0;
    for (int i = 0; i < score.length; i++) {

      sum = sum + score[i];
    }
    double avg = (double) sum / score.length;

    return avg;
  }

  // Main Program
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    // UI Design
    System.out.println("========================================");
    System.out.println("          STUDENT SUMMARY");
    System.out.println("========================================");

    // For knowing how much studnet's we want to enter
    System.out.print("Enter number of students:");
    int num = sc.nextInt();
    sc.nextLine();

    // Memeory Allocated for Student name & for theirs Score by the Help of ARRAY
    int[] score = new int[num];
    String[] name = new String[num];

    System.out.println();
    System.out.println("Enter student details...");

    // For Loop Uses for getting every Student Details
    for (int i = 0; i < num; i++) {

      boolean flag = true;

      System.out.println("Student " + (i + 1));

      // For name input
      System.out.print("Name : ");
      name[i] = sc.nextLine();

      // For Score input
      System.out.print("Score : ");

      // while we use for run the input score code until unless we got the correct
      // score between 0 to 100
      while (flag) {

        score[i] = sc.nextInt();

        // condition we add to fill the correct student score between 0 to 100
        if (score[i] >= 0 && score[i] <= 100) {

          flag = false;
          break;

        } else {

          System.out.println("Invalid score! Enter score between 0 and 100.");
        }
      }

      sc.nextLine(); // consume Enter

      System.out.println();
    }

    // Report console-based Design
    System.out.println("========================================");
    System.out.println("          SUMMARY REPORT ");
    System.out.println("========================================");
    System.out.println();

    System.out.println("Student Name                 Score");
    System.out.println("----------------------------------------");

    print(name, score); // Print method

    System.out.println();
    System.out.println("----------------------------------------");

    System.out.println("Average Score : " + avg(score)); // Avg Method
    System.out.println("Highest Score : " + max(score)); // Max Method
    System.out.println("Lowest Score : " + min(score)); // Min Method

    System.out.println("========================================");

    sc.close();
  }
}
