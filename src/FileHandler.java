import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "nutrical_data.txt";

    // SAVE ALL USERS, LOGS, AND FOODS TO TEXT FILE (like ofstream)
    public static void saveData(ArrayList<User> users) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (User u : users) {
                out.println("USER|" + u.getUsername() + "|" + u.getPassword() + "|" + u.getCalorieGoal());

                for (DailyLog log : u.getHistory()) {
                    out.println("LOG|" + log.getDate());

                    for (Food f : log.getConsumption()) {
                        out.println("FOOD|" + f.getFoodName() + "|" + f.getCalories() + "|"
                                + f.getProtein() + "|" + f.getCarbs() + "|" + f.getFat());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // LOAD ALL USERS, LOGS, AND FOODS FROM TEXT FILE (like ifstream)
    public static void loadData(ArrayList<User> users) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // First time running the app; no file yet
        }

        users.clear();
        User currentUser = null;
        DailyLog currentLog = null;

        try (Scanner in = new Scanner(file)) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                String[] parts = line.split("\\|"); // Split by '|'

                if (parts[0].equals("USER")) {
                    String username = parts[1];
                    String password = parts[2];
                    int goal = Integer.parseInt(parts[3]);
                    currentUser = new User(username, password, goal);
                    users.add(currentUser);

                } else if (parts[0].equals("LOG") && currentUser != null) {
                    String date = parts[1];
                    currentLog = new DailyLog(date);
                    currentUser.getHistory().add(currentLog);

                } else if (parts[0].equals("FOOD") && currentLog != null) {
                    String foodName = parts[1];
                    int cal = Integer.parseInt(parts[2]);
                    int pro = Integer.parseInt(parts[3]);
                    int carb = Integer.parseInt(parts[4]);
                    int fat = Integer.parseInt(parts[5]);
                    currentLog.addFood(new Food(foodName, cal, pro, carb, fat));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}