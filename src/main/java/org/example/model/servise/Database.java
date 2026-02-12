package org.example.model.servise;

import org.example.model.Users;

import java.sql.*;

public class Database {

    String url = "jdbc:postgresql: // localhost:5432/sinf9b";
    String username  = "postgres";
    String password = "root";



     public void createUser(Users users){
         try {
             Connection connection  = DriverManager.getConnection(url , username , password);
             Statement statement = connection.createStatement();
             String query ="insert into users(id , firstname , lastname , age) values ("+users.getId()+
                     " ,'"+ users.getFirstname()+"' , '"+users.getLastname()+"',"+ users.getAge()+");";

             statement.execute(query);
             System.out.println("saqlandi!!!");

         } catch (SQLException e) {
             throw new RuntimeException(e);
         }
     }


    {

        try {
            Connection connection = DriverManager.getConnection(url , username , password);
            Statement statement = connection.createStatement();

            String query= "select* from users";

            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                long userid = resultSet.getLong(1);
                String ism = resultSet.getString(2);
                String familiya = resultSet.getString(3);
                int yosh = resultSet.getInt(4);

                Users users = new Users(userid , ism , familiya , yosh);
                System.out.println(userid);



            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
