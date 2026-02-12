package org.example;

import org.example.model.Users;
import org.example.model.servise.Database;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        Scanner scannerInt = new Scanner(System.in);
        Scanner scannerString = new Scanner(System.in);


        System.out.println("""
                1.Create
                2.Read
                3.update
                4.Delate
                """);

        int tanlash =  scannerInt.nextInt();

        switch (tanlash){
            case 1 ->{
                System.out.println("Enter id:");
                Long userid= scannerInt.nextLong();

                System.out.println("Enter firstname");
                String ism  = scannerString.nextLine();

                System.out.println("Enter lastname :");
                String familya = scannerString.nextLine();

                System.out.println("Enter age");
                int yosh = scannerInt.nextInt();


                Users users = new Users(userid , ism , familya , yosh);
                Database database = new Database();
                database.createUser(users);
            }
            case 2-> {
                Database database = new Database();

            }
        }






    }
}
