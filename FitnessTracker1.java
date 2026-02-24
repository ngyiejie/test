import java.util.Scanner;

public class FitnessTracker1 {
    // variables
    private String name;
    private String sex;
    private int[] dailySteps;

    // definitions
    public FitnessTracker1(String n, String s, int[] ds) {
        name = n;
        sex = s;
        dailySteps = ds;
    }

    // setters
    public String getName() {return name;}
    public void setName(String newName) {name = newName;}
    public String getSex() {return sex;}
    public void setSex(String s) {sex = s;}
    public int[] getDailySteps() {return dailySteps;}
    public void setDailySteps(int[] ds) {dailySteps = ds;}

    // calculations
    public int calculateTotalSteps() {
        int total = 0;
        for (int steps : dailySteps) {total += steps;}
        return total;
    }

    public String getActivityLevel() {
        int total = calculateTotalSteps();
        if (total > 50000) {
            return "Highly Active";
        }
        else if (total >= 20000) {
            return "Moderately Active";
        }
        else {
            return "Low Activity";
        }
    }

    // main function
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("----- Fitness Tracker -----");

        // ask user details
        System.out.print("Enter name: ");
        String n = input.nextLine();

        System.out.print("Enter sex: ");
        String s = input.nextLine();

        // array for 7 days steps
        int[] stepsArray = new int[7];
        System.out.println("\nEnter steps for 7 days:");

        for (int i = 0; i < 7; i++) {
            int dailyInput;
            do {
                System.out.print("Day " + (i + 1) + " steps: ");
                dailyInput = input.nextInt();
                if (dailyInput < 0) {
                    System.out.println("Invalid please try again. ");
                }
            } while (dailyInput < 0);
            stepsArray[i] = dailyInput;
        }

        // create object
        FitnessTracker1 ft = new FitnessTracker1(n, s, stepsArray);

        // display result
        System.out.println("\n--- Result ---");
        System.out.println("Name: " + ft.getName());
        System.out.println("Sex: " + ft.getSex());
        System.out.println("Total Steps: " + ft.calculateTotalSteps());
        System.out.println("Activity Level: " + ft.getActivityLevel());

        input.close();
    }
}