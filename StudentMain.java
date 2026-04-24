package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.*;
import rs.ac.bg.etf.sab.tests.*;

import java.sql.*;

public class StudentMain {

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection != null) return connection;

        try {
            connection = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;encrypt=false;database=FILMOVI", "va", "123");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

    public static void main(String[] args) throws Exception {


        GeneralOperations generalOperations = new va220569_GeneralOperations();
        GenresOperations genresOperations = new va220569_GenresOperations();
        MoviesOperations moviesOperations = new va220569_MoviesOperations();
        RatingsOperations ratingsOperation = new va220569_RatingsOperations();
        TagsOperations tagsOperations = new va220569_TagsOperations();
        UsersOperations usersOperations = new va220569_UsersOperations();
        WatchlistsOperations watchlistsOperations = new va220569_WatchlistsOperations();

        TestHandler.createInstance(
                genresOperations,
                moviesOperations,
                ratingsOperation,
                tagsOperations,
                usersOperations,
                watchlistsOperations,
                generalOperations);
        TestRunner.runTests();
    }
}