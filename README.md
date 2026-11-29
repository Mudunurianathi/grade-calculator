# grade-calculator

A Java command-line program that calculates the score a student needs on their final to reach the target grade of their choice.

## Project Goal 

## The Problem

When I'm trying to figure out what I need on a final exam, I have to dig through the syllabus to find how much each category weighs and do the math by hand. This takes too long and is easy to get wrong, so I want a program that does it for me with fewer mistakes. It matters to me because I miscalculated this once for a class, and I don't want anyone else to go through that.

## Solution

I'm going to build a Java command-line program that takes the weighted categories of a class (like homework and exams), along with the user's current scores, and calculates the score they need on the final to reach a target letter grade. It will print that score as a number, so the user knows what they need on the final.

## How It Works

The program prompts the user for the number of categories and the details of each category such as the category name, weight and current grade, excluding the final exam. The program verifies that the weights and grades are numeric and the weights add up to 100 percent. The user is then asked to input the desired letter grade which is then converted to a percentage.

![Grade Calculator Flowchart](docs/grade-calculator-flowchart.drawio.png)

## MVP Scope

- Calculating the score needed on the final
- Rejecting letters where numbers go 
- Making sure that all the weights add up to 100%
- Enter a target final grade
- Enter the number of categories then each name, weight, and current score 
- Print the score needed on the final

## Future Plans 

- Let the user fix a mistake without restarting the program
- Print a summary table of all the categories 
- Multiple scores in one category

## Tech Stack

- Language: Java
- Libraries: java.util.Scanner, java.util.ArrayList, Math, String.format, NumberFormatException (Standard library only and my own Category Class)
- Data Storage: In memory
- Data source: User input
- Tools: GitHub and draw.io

## Setup Instruction 

## Running the Program 

1. Clone the GitHub repository.
2. Open a terminal in grade calculator.
3. Compile the program using javac src/Main.java.
4. Run the program using java -cp src Main.

The program currently displays a welcome message.

## Requirements

- Java Development Kit (JDK)
- Git

This program is still in development. Directions on how to compile and run this program will be provided once the project is developed.

## Example Input and Output

An example will be added once the MVP is completed.

## Roadmap 

- [x] Create GitHub repository
- [x] Create Eisenhower matrix
- [x] Create project flowchart
- [x] Add Main.java to a src/ folder that prints a start message
- [ ] Create a Category class with a name, weight, current score and getters
- [ ] Ask for the number of categories and read each one's name and weight into an ArrayList<Category> with scores for everything but the final one
- [ ] Reject letters and others where there is supposed to be a number
- [ ] Check that the weights add up to 100%
- [ ] Convert the target letter into a percentage
- [ ] Calculate the score needed on the final to reach the target percentage
- [ ] Print the needed score
- [ ] Test with the course syllabus I used to calculate my grade by hand
- [ ] Create a feature branch
- [ ] Implement one feature from the Schedule quadrant
- [ ] Test the new feature and original MVP
- [ ] Merge the feature branch into main
- [ ] Clean up the comments and README
- [ ] Test the setup instructions using a freshly cloned repository
- [ ] Record a 3-4 minute video walkthrough

## Demo

Video walkthrough coming soon.

