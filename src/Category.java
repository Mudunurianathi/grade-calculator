/**
 * Category
 * Stores the name, weight, and the current score
 * of a grading section.
 *
 * @author Anathi Mudunuri, CS 19300
 * @version November 29, 2026
 */

public class Category {
  private String name;
  private double weight;
  private double currentScore;

  public Category(String name, double weight, double currentScore) {
    this.name = name;
    this.weight = weight;
    this.currentScore = currentScore;
  }

  public String getName() {
    return name;
  }

  public double getWeight() {
    return weight;
  }

  public double getCurrentScore() {
    return currentScore;
  }
}
