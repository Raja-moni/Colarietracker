
import java.util.ArrayList;
import java.util.Scanner;

class Meal {
    private String name;
    private int calories;

    public Meal(String name, int calories) {
        this.name = name;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }
}

public class Calorietracker {
    private ArrayList<Meal> meals = new ArrayList<>();
    private int totalCalories = 0;

    public void addMeal(String name, int calories) {
        meals.add(new Meal(name, calories));
        totalCalories += calories;
        System.out.println("Meal added: " + name + " (" + calories + " calories)");
    }

    public void displayMeals() {
        System.out.println("\n--- Meals Consumed ---");
        for (Meal meal : meals) {
            System.out.println(meal.getName() + " - " + meal.getCalories() + " calories");
        }
        System.out.println("Total Calories: " + totalCalories + " kcal");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calorietracker tracker = new Calorietracker();

        System.out.println("Welcome to the Diet & Calorie Tracker!");
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add a Meal");
            System.out.println("2. View Meals and Total Calories");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter meal name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter calorie count: ");
                    int calories = scanner.nextInt();
                    tracker.addMeal(name, calories);
                    break;
                case 2:
                    tracker.displayMeals();
                    break;
                case 3:
                    System.out.println("Thank you for using the Calorie Tracker. Stay healthy!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}