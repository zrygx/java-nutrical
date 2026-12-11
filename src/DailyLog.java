import java.util.*;

public class DailyLog{
    private final String date;
    private final ArrayList<Food> consumption; //connects this class to create arraylist of food

    //constructor
    public DailyLog(String date) {
        this.date = date;
        this.consumption = new ArrayList<>(); //initialize as an arraylist
    }

    //initialize food, we will call this to add food in the main menu into daily log
    public void addFood(Food food) {
        if (food != null) {
            consumption.add(food);
        }
    }
    
    public void removeFood(int index) {
        if (index >= 0 && index < consumption.size()) {
            consumption.remove(index);
        }
    }
    
    //Displays details of the daily logs with food details
    public void printLog() {
        System.out.println("\n--- Log for " + date + " ---");

        if (consumption.isEmpty()) {
            System.out.println("No food logged for this day yet.");
            return; //Exit
        }

        int totalCalories = 0;
        int totalProtein = 0;
        int totalCarbs = 0;
        int totalFat = 0;

        //advance for loop to scan each food that is added on that date
        for (Food food : consumption) {
            System.out.println("- " + food.toString()); // Prints the formatted food string in food class

            // Add up the totals
            totalCalories += food.getCalories();
            totalProtein += food.getProtein();
            totalCarbs += food.getCarbs();
            totalFat += food.getFat();
        }

        System.out.println("---------------------------------");
        System.out.println("TOTAL: " + totalCalories + " kcal | P: " + totalProtein + "g, C: " + totalCarbs + "g, F: " + totalFat + "g");
        System.out.println("---------------------------------");
    }

    public String getDate() {
        return date;
    }

    //getter for consumption, to read the contents of the food
    public List<Food> getConsumption() {
        return Collections.unmodifiableList(consumption);
    }

    public int getTotalCalories() {
        int total = 0;
        for (Food food : consumption) {
            total += food.getCalories();
        }
        return total;
    }
    
    
//removes a food item from the daily log
    public boolean removeFood(Food food) {
        return consumption.remove(food);
    }
    
}
