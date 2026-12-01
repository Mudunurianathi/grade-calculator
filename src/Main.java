
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Grade Calculator
 * Collects and validates grading category information
 * to calculate the score needed on a final exam.
 *
 * @author Anathi Mudunuri CS 19300
 * @version November 30th, 2026
 */

public class Main {
    
    /**
     * Collects category information and calculates the 
     * score needed on the final exam.
     */

    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(
                new InputStreamReader(System.in));

        ArrayList<Category> categories = new ArrayList<Category>();

        System.out.println("Welcome to the Grade Calculator!");
        System.out.println("Find out what score you need on your final exam.");

        int numberOfCategories = readCategoryCount(input);
	
	// Collect the name, weight, and score of each category.
        for (int i = 0; i < numberOfCategories; i++) {
            System.out.println("\nCategory " + (i + 1));

            System.out.print("Enter category name: ");
            String name = input.readLine();

            while (name.trim().isEmpty()) {
                System.out.println("Category name cannot be empty.");
                System.out.print("Enter category name: ");
                name = input.readLine();
            }

            double weight = readNumber(input,
                    "Enter category weight (%): ", 0.01, 100);

            // The final exam has no current score yet,
            // so -1 represents an unknown score.
            double currentScore = -1;

            if (i != numberOfCategories - 1) {
                currentScore = readNumber(input,
                        "Enter your current score (%): ", 0, 100);
            }

            Category category = new Category(name, weight, currentScore);
            categories.add(category);
       
        }
       	
	// Make sure that all category weights add up to 100%
	double totalWeight = 0;

	for (Category category : categories) {
    	    totalWeight += category.getWeight();
	}

	if (Math.abs(totalWeight - 100) > 0.000001) {
    	    System.out.println("Error: Category weights must add up to 100%.");
            System.out.println("Your total weight is " + totalWeight + "%.");
            input.close();
            return;
	}

	System.out.println("\nCategory weights successfully add up to 100%.");
	
	double targetGrade = readTargetGrade(input);

	System.out.println("Your target grade percentage: "
        	+ targetGrade + "%");

	double weightedScore = 0;
	double finalWeight = 0;

	// Calculate the weighted points already earned
	// and identify the weight of the final exam.

	for (Category category : categories) {
    	    if (category.getCurrentScore() == -1) {
        	finalWeight = category.getWeight();
    	    } else {
        	weightedScore += category.getCurrentScore()
                	* category.getWeight() / 100;
    	    }
	}

	double requiredFinalScore = (targetGrade - weightedScore)
        	/ finalWeight * 100;

	System.out.println("\nCurrent weighted points: " + weightedScore);

	// Display a message based on the required score.
	if (requiredFinalScore > 100) {
    	   System.out.printf("You would need %.2f%% on your final exam.%n",
            	   requiredFinalScore);
    	   System.out.println("Your target grade is not achievable.");
	} else if (requiredFinalScore <= 0) {
    	    System.out.println("You have already secured your target grade!");
            System.out.println("You need 0% on your final exam.");
	} else {
    	    System.out.printf("You need %.2f%% on your final exam "
            	    + "to achieve your target grade.%n", requiredFinalScore);
	}        

	printSummary(categories);

        input.close();
    }

    /*
     * Reads and validates the number of grading categories.
     * Must do at least two categories, including the final exam category.
     */

    public static int readCategoryCount(BufferedReader input)
            throws IOException {

        while (true) {
            System.out.print(
                    "Enter the number of categories, including the final: ");

            try {
                int number = Integer.parseInt(input.readLine().trim());

                if (number >= 2) {
                    return number;
                }

                System.out.println("Enter at least 2 categories.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }

    /**
     * Reads a number and checks that it is within 
     * the specfied minimum and maximum.
     */

    public static double readNumber(BufferedReader input,
            String prompt, double minimum, double maximum)
            throws IOException {

        // Reuse this method for weights and scores to avoid
        // repeating the same input validation logic.
        while (true) {
            System.out.print(prompt);

            try {
                double number = Double.parseDouble(input.readLine());

                if (number >= minimum && number <= maximum) {
                    return number;
                }

                System.out.println("Enter a number between "
                        + minimum + " and " + maximum + ".");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }


    /**
     * Reads the target letter grade and converts it
     * to the corresponding percentage.
     */

    public static double readTargetGrade(BufferedReader input)
            throws IOException {

        while (true) {
           System.out.print("Enter your target letter grade: ");
           String grade = input.readLine().trim().toUpperCase();

           switch (grade) {
              case "A":
                 return 90;
              case "B":
                 return 80;
              case "C":
                 return 70;
              case "D":
                 return 60;
              case "F":
                 return 0;
              default:
                 System.out.println("Invalid grade. Enter A, B, C, D, or F.");
	    }
        }
    }

    
    /**
     * Displays a summary table of all grading categories.
     * including their weights, scores, and weighted points.
     */
    public static void printSummary(ArrayList<Category> categories) {

        double totalWeight = 0;
        double totalPoints = 0;

        System.out.println("\nCATEGORY SUMMARY");
        System.out.println("----------------------------------------------------------");

        System.out.printf("%-20s %10s %10s %10s%n",
                "Category", "Weight", "Score", "Points");

        System.out.println("----------------------------------------------------------");

        for (Category category : categories) {

            totalWeight += category.getWeight();

            if (category.getCurrentScore() == -1) {

                System.out.printf("%-20s %9.2f%% %10s %10s%n",
                        category.getName(),
                        category.getWeight(),
                        "Pending",
                        "N/A");

            } else {

                double points = category.getWeight()
                        * category.getCurrentScore() / 100;

                totalPoints += points;

                System.out.printf("%-20s %9.2f%% %9.2f%% %10.2f%n",
                        category.getName(),
                        category.getWeight(),
                        category.getCurrentScore(),
                        points);
            }
        }

        System.out.println("----------------------------------------------------------");

        System.out.printf("%-20s %9.2f%% %10s %10.2f%n",
                "Total", totalWeight, "", totalPoints);
    }
}
