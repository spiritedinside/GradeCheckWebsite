import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Throughout the code, I decided to use System.out.println() and its Scanner method
        // instead of IO.println() & IO.readln() to keep the formatting consistent. Using code such
        // as input.close() helps end programs so input doesn't leak into other input.
        System.out.println("Welcome to grade checker!");
        System.out.print("Enter the number of classes: ");
        int numberOfClasses = input.nextInt();

        System.out.print("Enter the number of weighted categories: ");
        int numberOfCategories = input.nextInt();

        if (numberOfClasses <= 0 || numberOfCategories <= 0) {
            System.out.println("The number of classes and/or categories must be greater than 0.");
            input.close();
            return;
        }

        // Using ArrayList<> for storing user inputs as the user creates the array
        // size, rather than a normal array, which would need a fixed size.
        ArrayList<Double> weights = new ArrayList<>();
        int totalWeight = 0;

        for (int category = 0; category < numberOfCategories; category++) {
            System.out.print("Enter the whole-number weight for category " + (category + 1) + ": ");
            int weight = input.nextInt();

            if (weight < 0 || weight > 100) {
                System.out.println("Each weight must be between 0 and 100.");
                input.close();
                return;
            }

            // These lines shocked me! I didn't realize how simple it was to add on weights as
            // the user inserts them. It also allows the program to check whether the entered 
            // weights add up to 100, giving more sensible logic to the program, and less room
            // for user errors.
            weights.add((double) weight);
            totalWeight += weight;
        }

        if (totalWeight != 100) {
            System.out.println("The category weights must add up to 100. They add up to " + totalWeight + ".");
            input.close();
            return;
        }

        // This nested for-loop was trickiest for me. Figuring out how to iterate several weight categories
        // for each earned/total input was a challenge, but I figured it out through a nested for-loop,
        // where I originally thought I would need to use a 2D ArrayList<> (yes it's just as nightmarish as it sounds).
        
        // walking through the logic so I can also remember how it works.
        // The for-loop starts off by iterating through the number of classes. For however many classes
        // the user inputs, the program will ask for the earned and total points for each weight category.
        for (int classNumber = 0; classNumber < numberOfClasses; classNumber++) {
            double classGrade = 0;

            System.out.println("\nClass " + (classNumber + 1));

            // This for-loop iterates through the weighted categories that are nested within the class for-loop.
            for (int category = 0; category < numberOfCategories; category++) {
                System.out.print("Category " + (category + 1) + " ~ earned points: ");
                double earnedPoints = input.nextDouble();

                System.out.print("Category " + (category + 1) + " ~ total possible points: ");
                double totalPoints = input.nextDouble();

                // trick! This if-statement doesn't check for earned points being greater than total points,
                // making it possible for the user to input extra credit points.
                if (earnedPoints < 0 || totalPoints <= 0) {
                    System.out.println("Points earned must be 0 or more, and total points must be greater than 0.");
                    input.close();
                    return;
                }

                // these two math lines of code calculate the percentage points in each weight category,
                // including the weight of that category, then it adds that total to the overall class grade.
                double categoryPercent = (earnedPoints / totalPoints) * weights.get(category);

                classGrade += categoryPercent;

                System.out.printf("Category %d contributes: %.2f%%%n", category + 1, categoryPercent);
            }

            System.out.printf("Final grade for Class %d: %.2f%%%n", classNumber + 1, classGrade);
        }

        input.close();
    }
}
