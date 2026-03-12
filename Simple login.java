import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        String username = "admin";
        String password = "Cyber@123";

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Username:");
        String user = sc.nextLine();

        System.out.println("Enter Password:");
        String pass = sc.nextLine();

        if(user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful ✔");
        } else {
            System.out.println("Access Denied ❌");
        }

        sc.close();
    }
}