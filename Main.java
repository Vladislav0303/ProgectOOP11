import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserRegistry userRegistry = new UserRegistry();
        Scanner sc = new Scanner(System.in);
        while (true) {
        System.out.println("Оберіть дію: ");
        System.out.println("1.Зареєструватися");
        System.out.println("2.Увійти в акаунт");
        System.out.println("3.Всі користувачі");
        System.out.println("4.Видалити користувача з системи");
        System.out.println("5.Вийти з системи");
        System.out.println("6.Перевірити чи зареєстрований користувач");
        System.out.println("7.Вивести всіх користувачів");
        System.out.println("8.Сортування користувачів");
        System.out.println("9.Фільтрація користувачів");
        byte c = sc.nextByte();
        sc.nextLine();
        switch (c) {
            case 1:
            System.out.println("Введіть логін: ");
            String login = sc.nextLine();
            System.out.println("Введіть пароль: ");
            String password = sc.nextLine();
            userRegistry.registerUser(login, password);
            break;
            case 2:
                System.out.println("Введіть логін: ");
                String login1 = sc.nextLine();
                System.out.println("Введіть пароль: ");
                String password1 = sc.nextLine();
                userRegistry.loginUser(login1, password1);
                break;
                case 3:
                userRegistry.displayAllUsers();
                break;
                case 4:
                    System.out.println("Введіть айді користувача: ");
                    int userId = sc.nextInt();
                userRegistry.removeUser(userId);
                break;
            case 5:
                System.out.println("Введіть айді: ");
                int userid = sc.nextInt();
                userRegistry.logoutUser(userid);
                break;
            case 6:
                System.out.println("Введіть логін: ");
                String login_user = sc.nextLine();
                userRegistry.isUserRegistered(login_user);
                break;
            case 7:
                System.out.println("Ввивід всіх користувачів");
                userRegistry.getUserList();
                break;
            case  8:
                System.out.println("Сортувати користувачів");
                userRegistry.getInOrder();
                System.out.println();
                break;
            case 9:
                System.out.println("Фільтрація користувачів за датою реєстрації");
                userRegistry.getFiltered();
            default:
                System.out.println("Не вірне значення!");
        }
        }
    }
}