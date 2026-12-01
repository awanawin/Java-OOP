package pert11;
import java.util.Scanner;

class UserNotFoundException extends Exception {
    public String msg;

    public UserNotFoundException(String message) {
        this.msg = message;
    }

    @Override
    public String getMessage() {
        return msg;
    }
}

class PasswordSalahException extends Exception {
    public String msg;

    public PasswordSalahException(String message) {
        this.msg = message;
    }

    @Override
    public String getMessage() {
        return msg;
    }
}


public class LoginApp {

    public static void main(String[] args) {

        String usernameBenar = "admin";
        String passwordBenar = "12345";

        try (Scanner sc = new Scanner(System.in)) {
            try {
                System.out.print("Masukkan Username: ");
                String inputUser = sc.nextLine();
                
                if (!inputUser.equals(usernameBenar)) {
                    throw new UserNotFoundException("Username tidak ditemukan!");
                }
                
                System.out.print("Masukkan Password: ");
                String inputPass = sc.nextLine();
                
                if (!inputPass.equals(passwordBenar)) {
                    throw new PasswordSalahException("Password salah!");
                    
                }
                
                System.out.println("Login Berhasil!");
                
            } catch (UserNotFoundException | PasswordSalahException e) {
                System.out.println("Error: " + e.getMessage());
            }

            }
}
}
