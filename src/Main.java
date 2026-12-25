import fotostudio.meniu.AdminMenu;
import fotostudio.meniu.LoginMenu;
import fotostudio.meniu.UserMenu;
import fotostudio.servicii.DataBaseService;

import java.util.*;


public class Main {
    public static void main(String[] args) {
        LoginMenu login = new LoginMenu();
        String rol = login.autentificare();

        if (rol.equals("administrator")) {
            AdminMenu adminMenu = new AdminMenu();
            adminMenu.afiseaza();
        } else if (rol.equals("utilizator")) {
            UserMenu userMenu = new UserMenu();
            userMenu.afiseaza();
        }

        //DataBaseService procesarePreturi = new DataBaseService();
        //System.out.println("Se verifică consistența prețurilor în baza de date...");
        //procesarePreturi.actualizeazaToatePreturileDinSistem();
    }
}