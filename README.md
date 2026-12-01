# grade-calculator

A Java command-line program that calculates the score a student needs on their final to reach the target grade of their choice.

## Project Goal 

## The Problem

When I'm trying to figure out what I need on a final exam, I have to dig through the syllabus to find how much each category weighs and do the math by hand. This takes too long and is easy to get wrong, so I want a program that does it for me with fewer mistakes. It matters to me because I miscalculated this once for a class, and I don't want anyone else to go through that.

## Solution

I built a Java command line program that takes the weighted categories of a class (like homework and exams), along with the user's current scores, and calculates the score they need on the final to reach a target letter grade. It prints the required score so the user knows what they need on the final.

## How It Works

The program prompts the user for the number of categories and the details of each category such as the category name, weight and current grade, excluding the final exam. The program verifies that the weights and grades are numeric and the weights add up to 100 percent. The user is then asked to input the desired letter grade, which is then converted to a percentage. The program calculates the current weighted points and determines the score needed on the final exam. It tells the user if their target grade is not achievable or if they have already secured it, if they input invalid numbers. Finally, the program displays a summary table containing each category's name, weight, current score, and the weighted points (everything needed).

![Grade Calculator Flowchart](docs/grade-calculator-flowchart.drawio.png)

## MVP Scope

- Calculate the score needed on the final
- Reject letters where numbers go 
- Make sure that all the weights add up to 100%
- Enter a target letter for the final grade
- Enter the number of categories then each name, weight, and current score (repeat based on the number of categories)
- Print the score needed on the final

## Additional Feature 

I added a category summary table that displays the name, weight, current score, and weighted points of each category. It includes the total weight and total weighted points. This was tested on a separate branch called 'feature/category-summary' before being merged into the main branch.

## Future Plans 

- Let the user fix a mistake without restarting the program 
- Multiple scores in one category

## Tech Stack

- Language: Java
- Libraries: BufferedReader, InputStreamReader, IOException, ArrayList (Java standard library)
- Custom class: Category 
- Data Storage: In memory
- Data source: User input
- Tools: Git, GitHub, and draw.io

## Setup Instruction 

## Requirements

- Java Development Kit (JDK)
- Git

## Running the Program 

1. Clone the GitHub repository.

  ```bash
  git clone https://github.com/Mudunurianathi/grade-calculator.git
  ```

3. Navigate to the project folder.

  ```bash
  cd grade-calculator
  ```

4. Compile the program using javac src/*.java.

  ```bash
  javac src/*.java
  ```

5. Run the program using java -cp src Main.

  ```bash
  javac -cp src Main
  ```

Enter the final exam as the last grading category (it will calculate that one).

## Example Input and Output

## Example Input

| Category | Weight | Current Score | 
| --- | --- | --- | 
| Homework | 20% | 90% | 
| Midterms | 50% | 80% | 
| Final Exam | 30% | Pending | 

Target letter grade: B (80%)

## Example Output 

```text
Category weights successfully add up to 100%.

Your target grade percentage: 80.0%

Current weighted points: 58.0

You need 73.33% on your final exam to achieve your target grade.

CATEGORY SUMMARY
----------------------------------------------------------
Category                 Weight      Score     Points
----------------------------------------------------------
Homework                 20.00%     90.00%      18.00
Midterms                 50.00%     80.00%      40.00
Final Exam               30.00%    Pending        N/A
----------------------------------------------------------
Total                   100.00%                 58.00
```

## Assumptions and Limitations

- The program uses a standard grading scale of A = 90%, B = 80%, C = 70%, D = 60%, and F = 0%
- The final exam must be entered as the last category
- The program does not account for extra credit, curves, or plus/minus letter grades.

## Roadmap 

- [x] Create GitHub repository
- [x] Create Eisenhower matrix
- [x] Create project flowchart
- [x] Add Main.java to a src/ folder that prints a start message
- [x] Create a Category class with a name, weight, current score and getters
- [x] Ask for the number of categories and read each one's name and weight into an ArrayList<Category> with scores for everything but the final one
- [x] Reject letters and others where there is supposed to be a number
- [x] Check that the weights add up to 100%
- [x] Convert the target letter into a percentage
- [x] Calculate the score needed on the final to reach the target percentage
- [x] Print the needed score
- [x] Test with the course syllabus I used to calculate my grade by hand
- [x] Create a feature branch
- [x] Implement one feature from the Schedule quadrant
- [x] Test the new feature and original MVP
- [x] Merge the feature branch into main
- [ ] Clean up the comments and README
- [ ] Test the setup instructions using a freshly cloned repository
- [ ] Record a 3-4 minute video walkthrough

## Demo

Video walkthrough coming soon.

