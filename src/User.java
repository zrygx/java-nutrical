import java.util.*;
import java.io.Serializable;

public class User implements Serializable {
    //Encapsulation
    public ArrayList<DailyLog> history = new ArrayList<>(); //diff logs for each user
    private static final long serialVersionUID = 1L;
    private String userName;
    private String password;
    private int calorieGoal;

    //constructor
    public User(String userName, String password, int calorieGoal) {
        this.userName = userName;
        this.password = password;
        this.calorieGoal = calorieGoal;
    }
    
    //Getters
    public ArrayList<DailyLog> getHistory() {
        return history;
    }
    
    public String getUsername() {
        return userName;
    }

    
    public String getPassword() {
        return password;
    }

    public int getCalorieGoal() {
        return calorieGoal;
    }

    public boolean authenticate(String inputUsername, String inputPassword) {
        return Objects.equals(inputUsername, userName) && Objects.equals(inputPassword, password);
    }
}