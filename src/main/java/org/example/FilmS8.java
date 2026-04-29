package org.example;

import java.sql.*;

import org.h2.tools.Server;

public class FilmS8 {

    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        try {
            Server webServer = Server.createWebServer("-webPort", "8082").start();
            System.out.println("H2 Console started at: http://localhost:8082");

            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
                System.out.println("Connected to H2 in-memory database.\n");

                createTable(connection);

                insertFilm(connection, "American Sniper",140,9.3);
                insertFilm(connection,"Peaky Blinders",200,7.8);
                insertFilm(connection, "Narcos",500,9.9);

                System.out.println("\n==Toate filmele din baza de date==");
                printAll(connection);

                updateFilm(connection,2,5.0);
                System.out.println("\n==Toate filmele dupa update==");
                printAll(connection);

                deleteFilm(connection,1);
                System.out.println("\n Toate filmele dupa delete");
                printAll(connection);


            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }


    private static void createTable(Connection connection) throws SQLException {
        String sql= """
                
                Create Table filme(
                id INT AUTO_INCREMENT PRIMARY KEY,
                denumire VARCHAR(100) NOT NULL,
                durata INT NOT NULL,
                rating FLOAT NOT NULL CHECK ( rating between 0 and 10))
                """;

        try(Statement statement= connection.createStatement()) {
            statement.execute(sql);
            System.out.println("Tablea filme a fost creata");
        }
    }

    private static void insertFilm(Connection connection, String denumire, int durata, double rating) throws SQLException{
        String sql="Insert into filme (denumire,durata,rating) Values (?,?,?)";

        try(PreparedStatement ps=connection.prepareStatement(sql)) {
            ps.setString(1,denumire);
            ps.setInt(2,durata);
            ps.setDouble(3,rating);
            ps.executeUpdate();
            System.out.println("A fost inserat filmul: "+denumire);
        }

    }

    private static void printAll(Connection connection) throws SQLException{

        String sql="SELECT * from filme order by id";
        try(PreparedStatement ps=connection.prepareStatement(sql); ResultSet rs=ps.executeQuery()){
            while (rs.next()){
                System.out.println(rs.getInt("id")+" "+rs.getString("denumire")+" "+
                        rs.getInt("durata")+" "+rs.getDouble("rating"));
            }
        }
    }

    private static void updateFilm(Connection connection, int id, double rating) throws SQLException{
        String sql="Update filme set rating=? where id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setDouble(1,rating);
            ps.setInt(2,id);

            ps.executeUpdate();
            System.out.println("\nA fost modificat ratingul filmului cu id-ul :"+id);
        }

    }

    private static void deleteFilm(Connection connection, int id) throws SQLException{
        String sql="DELETE from filme where id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("\n A fost sters filmul cu id-ul: "+id);
        }
    }

}
