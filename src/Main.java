import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        PasswordChecker passwordChecker = new PasswordChecker();
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Введите минимальную длинну пароля:");
            int passLength = Integer.parseInt(scanner.nextLine());
            passwordChecker.setMinLength(passLength);
            System.out.println("Введите максимально допустимое количество повторений символа подряд:");
            int repeatLength = Integer.parseInt(scanner.nextLine());
            passwordChecker.setMaxRepeats(repeatLength);

        } catch (NumberFormatException e) {
            System.out.println("Неверное значение " + e + ". Введите число.");
            return;
        } catch (IllegalArgumentException e) {

            System.out.println("Ошибка в настройках: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("Введите пароль или end для завершения: ");
            String password = scanner.nextLine();

            if (password.equals("end")) {
                System.out.println("Программа завершена");
                break;
            }

            if (passwordChecker.verify(password)) {
                System.out.println("Подходит!");
            } else {
                System.out.println("Не подходит!");
            }

        }
    }
}
