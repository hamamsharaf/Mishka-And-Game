import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt(); // عدد الجولات
        int mishkaWins = 0; // عدد مرات فوز Mishka
        int chrisWins = 0; // عدد مرات فوز Chris

        for (int i = 0; i < n; i++) {
            int mishka = scanner.nextInt();
            int chris = scanner.nextInt();

            if (mishka > chris) {
                mishkaWins++;
            } else if (chris > mishka) {
                chrisWins++;
            }
            // إذا تساوى الرقمان، لا نضيف أي شيء
        }

        // تحديد الفائز
        if (mishkaWins > chrisWins) {
            System.out.println("Mishka");
        } else if (chrisWins > mishkaWins) {
            System.out.println("Chris");
        } else {
            System.out.println("Friendship is magic!^^");
        }

        scanner.close();
    }
}