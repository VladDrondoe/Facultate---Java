package org.example;
import java.sql.*;

import org.h2.tools.Server;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;



public class BD {
    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";


    public static void createTables(Connection connection) throws SQLException{
        String sql= """
                Create table if not exists Carti(
                 id int auto_increment Primary key,
                 autor Varchar(200) Not null,
                 titlu Varchar(200) Not null,
                 pret double);
                
                CREATE table if not exists Clienti(
                id int auto_increment Primary key,
                email varchar(100) Not null,
                sold decimal
                );
                
                DELETE FROM Carti;
                
                DELETE FROM Clienti;
                """;
        try (Statement statement=connection.createStatement()){
            statement.execute(sql);
            System.out.println("Tabelele Carti si Clienti au fost create");
        }
    }

    public static void inserareCarti(Connection connection,String autor, String titlu, double pret) throws SQLException{
        String sql= """
                INSERT INTO Carti (autor, titlu, pret) VALUES (?,?,?)
                """;
        try(PreparedStatement statement=connection.prepareStatement(sql)){
            statement.setString(1,autor);
            statement.setString(2,titlu);
            statement.setDouble(3,pret);
            statement.executeUpdate();
            System.out.println("A fost introdusa cartea: "+titlu+" in tabela Carti");
        }
    }

    public static void inserareCLient(Connection connection,String email, double sold) throws SQLException{
        String sql= """
                INSERT INTO Clienti (email, sold) VALUES (?,?)
                """;
        try(PreparedStatement statement=connection.prepareStatement(sql)){
            statement.setString(1,email);
            statement.setDouble(2,sold);
            statement.executeUpdate();
            System.out.println("A fost introdus clientul: "+email+" in tabela Clienti");
        }
    }

    public static String viewCarti(Connection connection) throws SQLException{
        var sql="Select id, autor, titlu, pret from Carti order by id";

        try(PreparedStatement statement= connection.prepareStatement(sql)){
            ResultSet rs= statement.executeQuery();
            StringBuilder sg=new StringBuilder();
            while (rs.next()){
                System.out.println("Interogare tabela Carti:");
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("titlu") + " " +
                                rs.getString("autor") + " " +
                                rs.getDouble("pret")
                );

                sg.append(rs.getInt("id") + " " +
                        rs.getString("titlu") + " " +
                        rs.getString("autor") + " " +
                        rs.getDouble("pret")+", ");
            }
            return sg.toString();
        }

    }

    public static void main(String[] args) throws IOException {
        try {
            Server webServer = Server.createWebServer("-webPort", "8082", "-tcpAllowOthers").start();

            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)){
                createTables(connection);
                inserareCarti(connection,"Ion Creanga","Harap Alb",20.5);
                inserareCarti(connection,"Mihai Eminescu", "Luceafarul",30.7);
                inserareCarti(connection,"Vlad","Cartea de furat",100.2);

                inserareCLient(connection,"vlad@gmail.com",500);
                inserareCLient(connection,"cacamaca@gamil.com",200.4);

                viewCarti(connection);

                int port=5001;
                ServerSocket sv=new ServerSocket(port);
                System.out.println("Serverul este conectat pe portul: "+ port);

                while (true){
                    Socket cl= sv.accept();
                    System.out.println("Clientul s-a conectat");
                    BufferedReader in=new BufferedReader(new InputStreamReader(cl.getInputStream()));

                    PrintWriter out=new PrintWriter(new PrintWriter(cl.getOutputStream()),true);

                    String message;
                    out.println("Apasa 1 pt a vedea cartile deja existente sau apasa 2 pt a adauga o carte");
                    while((message=in.readLine())!=null){
                        if(message.equals("1")){
                            out.println(viewCarti(connection));
                        } else if (message.equals("2")) {
                            out.println("Autor: ");
                            String autor=in.readLine();
                            out.println("Titlu");
                            String titlu=in.readLine();
                            out.println("Pret: ");
                            double pret=Double.parseDouble( in.readLine());
                            inserareCarti(connection,autor,titlu,pret);

                        }
                        else out.println("Apasa 1 pt a vedea cartile deja existente sau apasa 2 pt a adauga o carte");
                    }
                    cl.close();
                    sv.close();
                    break;
                }

            }
        }
        catch (Exception e){
            e.printStackTrace();
        }




    }

}
