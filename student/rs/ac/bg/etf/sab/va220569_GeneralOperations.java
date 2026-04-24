package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.GeneralOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class va220569_GeneralOperations implements GeneralOperations {

    @Override
    public void eraseAll() {

        Connection conn = StudentMain.getConnection();

        String erase = "delete from FILM_LIST where 1=1;" +
                       "delete from PRIPADANJE where 1=1;" +
                       "delete from OCENA where 1=1;" +
                       "delete from TAG_FILM where 1=1;" +
                       "delete from ZANR where 1=1;" +
                       "delete from KORISNIK where 1=1;" +
                       "delete from FILM where 1=1;";



        try (PreparedStatement ps = conn.prepareStatement(erase)) {

            ps.executeUpdate();

        }


        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
