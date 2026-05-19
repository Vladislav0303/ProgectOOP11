import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Scanner;

public class UserRegistry {
    LinkedList<UserIdentifier> linkedList = new LinkedList<>();
    UserIdentifier identifier = new UserIdentifier();
    User user = new User();
    public int id = 1;
    boolean c;

    public void registerUser(String login, String password) {
        UserIdentifier identifier_user = new UserIdentifier();
        if(login.equals(identifier.name)) {
            System.out.println("Користувач " + login + " вже є у списку");
        } else {
        identifier_user.name = login;
        identifier_user.setNum(id);
        user.setPassword(password);
        linkedList.add(identifier_user);
        id++;
        System.out.println("Ви успішно зареєструвалися");
        user.setLastLoginDate(LocalDateTime.now());
        System.out.println(LocalDateTime.now());
        identifier = identifier_user;
        }
    }
    public void loginUser(String login, String password) {
        if(!login.equals(identifier.name) || !password.equals(user.getPassword())) {
            System.out.println("Неможливо ідентифікувати або аутентифікувати користувача");
        } else {
            System.out.println("Ви успішно увійшли в систему");
            user.setLoggedIn(true);
            System.out.println("Користувач онлайн");
        }
    }
    public void logoutUser(int userId) {
        id = userId;
        user.setLoggedIn(false);
        System.out.println("Ви вийшли з системи");
    }
    public void isUserRegistered(String login) {
        if(login.equals(identifier.name)) {
            System.out.println("Користувач " + login + " зареєстрований");
        } else {
            System.out.println("Такий користувач не зареєстрований");
        }
    }
    public void removeUser(int Id) {
        id = Id;
        identifier.setNum(Integer.parseInt(""));
        identifier.name = "";
        user.setLoggedIn(false);
    }
    public void displayAllUsers() {
        int i = 0;
        for (var usernames : linkedList) {
            i++;
            System.out.print("|" + i + ". " + usernames.name + " " + user.isLoggedIn() + "| ");
        }
        System.out.println();
    }
    public LinkedList<UserIdentifier> getUserList() {
        LinkedList<UserIdentifier> linkedList = new LinkedList<>();
        UserIdentifier identifier_user = new UserIdentifier();
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть порядок");
        identifier_user.name = sc.nextLine();
        linkedList.add(identifier_user);
        for (var l : linkedList) {
            System.out.print("|" + l.name + "| ");
        }
        System.out.println();
        return linkedList;
    }
    public void getInOrder() {
        for (var i : linkedList) {
            System.out.println(i);
        }
        User us = new User();
       UserSort sort = (user, user1) -> {
           us.compare(user.name, user1.name);
           return c = true;
           };
        System.out.println(sort.sort(user,us));
        }
        public void getFiltered() {
            FilterUser filterUser = user -> {
                LocalDateTime dateTime = LocalDateTime.of(2025, 1, 1, 1, 0, 0);
                for (var i : linkedList) {
                    if (user.getLastLoginDate().isBefore(dateTime)) {
                        System.out.println(i.name + " " + user.getLastLoginDate());
                        c = true;
                    }
                    else {
                        c = false;
                    }
                }
                return c;
            };
            System.out.println(filterUser.filter(user));
        }
}
