import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;
        int guess;

        System.out.println("Я загадал число от 1 до 100. Попробуй угадать!");

        do {
            System.out.print("Твоя догадка: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Больше!");
            } else if (guess > secretNumber) {
                System.out.println("Меньше!");
            } else {
                System.out.println("Поздравляю! Ты угадал число " + secretNumber);
                System.out.println("Количество попыток: " + attempts);
            }
        } while (guess != secretNumber);

        scanner.close();
    }
}