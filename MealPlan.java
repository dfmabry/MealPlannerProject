import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * The MealPlan class represents a weekly meal planner.
 * It organizes meals by day and type (Breakfast, Lunch, Dinner), 
 * allowing meals to be added, removed, displayed, or cleared.
 *
 * Other team members can integrate with Recipe, Meal, ShoppingList classes.
 */
public class MealPlan {
	
	/**
	 * Weekly calendar storing meals
	 * Structure: Day -> MealType -> List of meals (Strings)
	 */
	private HashMap<String, HashMap<String, ArrayList<String>>> weeklyMeals;
	
	/** Array of valid days in a week */
	private final String[] days = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
	
	/** Array of meal types for each day */
	private final String[] mealTypes = {"Breakfast","Lunch","Dinner"};
	
	/**
	 * Constructor initializes the weeklyMeals HashMap.
	 * Each day is mapped to a HashMap of meal types,
	 * each of which starts with an empty list of meals.
	 */
	public MealPlan() {
		weeklyMeals = new HashMap<>();
		for (String day : days) {
			HashMap<String, ArrayList<String>> mealsPerType = new HashMap<>();
			for (String mealType : mealTypes) {
				mealsPerType.put(mealType, new ArrayList<>()); // start empty
			}
			weeklyMeals.put(day, mealsPerType);
		}
	}
	
	/**
	 * Adds a meal to a specific day and meal type (Breakfast, Lunch, Dinner).
	 * 
	 * @param day 		The day of the week (case-insensitive, e.g. "Monday")
	 * @param mealType	The type of meal ("Breakfast", "Lunch", "Dinner")
	 * @param meal		The name of the meal to add
	 */
	public boolean addMeal(String day, String mealType, String meal) {
		day = capitalize(day);
		mealType = capitalize(mealType);
		
		if (!weeklyMeals.containsKey(day)) {
			System.out.println("Error: Invalid day.");
			return false;
		}
		if (!weeklyMeals.get(day).containsKey(mealType)) {
			System.out.println("Error: Invalid meal type.");
			return false;
		}
		if (meal == null || meal.trim().isEmpty()) {
			System.out.println("Error: Meal name cannot be empty.");
			return false;
		}
		
		weeklyMeals.get(day).get(mealType).add(meal);
		System.out.println("Added " + meal + " to " + day + " " + mealType);
		return true;
	}
	
	/**
	 * Removes a meal from a specific day and meal type.
	 *
	 * @param day		The day of the week
	 * @param mealType	The type of meal
	 * @param meal		The name of the meal to remove
	 */
	public boolean removeMeal(String day, String mealType, String meal) {
		day = capitalize(day);
		mealType = capitalize(mealType);
		
		if (!weeklyMeals.containsKey(day) || !weeklyMeals.get(day).containsKey(mealType)) {
			System.out.println("Error: Invalid day or meal type.");
			return false;
		}
		
		if (!weeklyMeals.get(day).get(mealType).remove(meal)) {
			System.out.println("Error: Meal not found in that day/type.");
			return false;
		} else {
			System.out.println("Removed " + meal + " from " + day + " " + mealType);
			return true;
		}
	}
	
	/**
	 * Display full weekly meal plan in a readable format.
	 * If a meal type has no meals, "No meals" is displayed.
	 */
	public void displayWeek() {
		for (String day : days) {
			System.out.println(day + ":");
			for (String mealType : mealTypes) {
				ArrayList<String> meals = weeklyMeals.get(day).get(mealType);
				System.out.println(" " + mealType + ": " + (meals.isEmpty() ? "No meals" : meals));
			}
		}
	}
	
	/**
	 * Helper: capitalize first letter of a string.
	 * Converts the rest of the string to lowercase.
	 *
	 * @param str The string to capitalize
	 * @return The capitalized string
	 */
	private String capitalize(String str) {
		if (str == null || str.isEmpty()) return str;
		return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
	}
	
	/**
	 * Clears all meals from day or meal type.
	 *
	 * @param day 		The day of the week
	 * @param mealType	The type of meal to clear
	 */
	public boolean clearMeals(String day, String mealType) {
		day = capitalize(day);
		mealType = capitalize(mealType);
		
		if (weeklyMeals.containsKey(day) && weeklyMeals.get(day).containsKey(mealType)) {
			weeklyMeals.get(day).get(mealType).clear();
			System.out.println("Cleared " + mealType + " for " + day);
			return true;
		} else {
			System.out.println("Error: Invalid day or meal type.");
			return false;
		}
	}
	
/**
 * Runnable example to demonstrate class usage of MealPlan:
 */
	public static void main(String[] args) {
		MealPlan plan = new MealPlan();		

		// Add meals
		plan.addMeal("Monday", "Breakfast", "Pancakes");
		plan.addMeal("Friday", "Lunch", "Chicken Salad");

		// Remove a meal
		plan.removeMeal("Monday", "Breakfast", "Pancakes");

		// Display weekly plan
		plan.displayWeek();
	
		// Clear all dinners on Friday
		plan.clearMeals("Friday", "Dinner");
	}
}	