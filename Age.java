import java.util.Scanner;

public class Age {
        public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age to the lowest 10");
        int age = sc.nextInt();

        switch (age)
        {
            case 0:
            case 10:
                System.out.println("You cannot drink");
                break;
            case 20:
                System.out.println("You can maybe drink");
                break;
            case 30:
            case 40:
            case 50:
            case 60:
            case 70:
            case 80:
            case 90:
                System.out.println("You can drink");
                break;
            default:
                System.out.println("Invalid input");
        }
    }
}