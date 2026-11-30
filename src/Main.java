
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Grade Calculator
 * Collects grading category information to calculate
 * the score needed on a final exam.
 *
 * @author Anathi Mudunuri, CS 19300
 * @version November 29, 2026
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(
                new InputStreamReader(System.in));

        ArrayList<Category> categories = new ArrayList<Category>();

        System.out.println("Welcome to the Grade Calculator!");
        System.out.println("Find out what score you need on your final exam.");

        System.out.print("Enter the number of categories, including the final: ");
        int numberOfCategories = Integer.parseInt(input.readLine());

        for (int i = 0; i < numberOfCategories; i++) {
            System.out.println("\nCategory " + (i + 1));

            System.out.print("Enter category name: ");
            String name = input.readLine();

            System.out.print("Enter category weight (%): ");
            double weight = Double.parseDouble(input.readLine());

            double currentScore = -1;

            if (i != numberOfCategories - 1) {
                System.out.print("Enter your current score (%): ");
                currentScore = Double.parseDouble(input.readLine());
            }

            Category category = new Category(name, weight, currentScore);
            categories.add(category);
        }

        System.out.println("\nYour categories:");

        for (Category category : categories) {
            System.out.println("Name: " + category.getName());
            System.out.println("Weight: " + category.getWeight() + "%");

            if (category.getCurrentScore() == -1) {
                System.out.println("Current score: Final exam");
            } else {
                System.out.println("Current score: "
                        + category.getCurrentScore() + "%");
            }
        }

        input.close();
    }
}

