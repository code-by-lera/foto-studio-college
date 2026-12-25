package fotostudio.meniu;

import fotostudio.util.Connect;
import java.util.Scanner;

public class LoginMenu {
    Scanner sc = new Scanner(System.in);

    public String autentificare() {
        Connect.connect();

        while (true) {
            System.out.println("LOG IN --> Administrator / Utilizator");
            String raspuns = sc.next();

            if (raspuns.equalsIgnoreCase("administrator")) {
                int gresit = 0;
                while (gresit < 3) {
                    System.out.println("Pentru a intra ca Administrator introduceți datele de logare.");
                    System.out.print("Login: ");
                    String login = sc.next();
                    System.out.print("Parola: ");
                    String parola = sc.next();

                    if (login.equals("admin") && parola.equals("a1")) {
                        System.out.println("Autentificare reușită!");
                        return "administrator";
                    } else {
                        gresit++;
                        if (gresit < 3) {
                            System.out.println("Login sau Parola incorectă! Mai încercați.");
                            System.out.println("Încercări rămase: " + (3 - gresit));
                        } else {
                            System.out.println("Login sau Parola incorectă!");
                            System.out.println("Nu mai aveți încercări.");
                            System.exit(0);
                        }
                    }
                }
            } else if (raspuns.equalsIgnoreCase("utilizator")) {
                return "utilizator";
            } else {
                System.out.println("Acest rol nu există!");
                System.out.println("Introduceți administrator sau utilizator.\n");
            }
        }
    }
}