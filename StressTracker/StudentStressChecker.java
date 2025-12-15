import java.util.Scanner;

public class StudentStressChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("=== Student Stress Level Checker ===");
        System.out.println();

        // Question 1: Sleep
        System.out.println("1. How many hours do you sleep per day?");
        System.out.println("   1) Less than 5 hours");
        System.out.println("   2) 5 - 7 hours");
        System.out.println("   3) More than 7 hours");
        System.out.print("Enter your choice: ");
        int sleep = sc.nextInt();

        if (sleep == 1) score += 3;
        else if (sleep == 2) score += 2;
        else if (sleep == 3) score += 1;

        System.out.println();

        // Question 2: Workload
        System.out.println("2. How heavy is your study workload?");
        System.out.println("   1) Very heavy");
        System.out.println("   2) Moderate");
        System.out.println("   3) Light");
        System.out.print("Enter your choice: ");
        int workload = sc.nextInt();

        if (workload == 1) score += 3;
        else if (workload == 2) score += 2;
        else if (workload == 3) score += 1;

        System.out.println();

        // Question 3: Mood
        System.out.println("3. How do you usually feel?");
        System.out.println("   1) Anxious or Sad");
        System.out.println("   2) Sometimes stressed");
        System.out.println("   3) Calm and happy");
        System.out.print("Enter your choice: ");
        int mood = sc.nextInt();

        if (mood == 1) score += 3;
        else if (mood == 2) score += 2;
        else if (mood == 3) score += 1;

        System.out.println();
        System.out.println("Your Stress Score: " + score);
        System.out.println();

        // Stress level result
        if (score <= 4) {
            System.out.println("Stress Level: LOW");
            System.out.println("Tip: Keep maintaining a balanced routine 😊");
        } 
        else if (score <= 7) {
            System.out.println("Stress Level: MEDIUM");
            System.out.println("Tip: Take short breaks and manage time well ⏳");
        } 
        else {
            System.out.println("Stress Level: HIGH");
            System.out.println("Tip: Talk to someone, rest well, and relax 🧘");
        }

        sc.close();
    }
}
