package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.WatchlistsOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class va220569_WatchlistsOperations implements WatchlistsOperations {

    Connection connection = StudentMain.getConnection();

    @Override
    public boolean addMovieToWatchlist(Integer integer, Integer integer1) {

        String sql1 = "select IDFilm,IDKor from FILM_LIST where FILM_LIST.IDFilm  = ? and FILM_LIST.IDKor  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer1);
            ps1.setInt(2, integer);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                return false;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }


        String sql3 = "insert into FILM_LIST (IDFilm, IDKor) values (?,?)";

        try (PreparedStatement ps3 = connection.prepareStatement(sql3)) {

            ps3.setInt(1, integer1);
            ps3.setInt(2, integer);

            ps3.executeUpdate();

            return true;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean removeMovieFromWatchlist(Integer integer, Integer integer1) {

        String sql1 = "select IDFilm,IDKor from FILM_LIST where FILM_LIST.IDFilm  = ? and FILM_LIST.IDKor  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer1);
            ps1.setInt(2, integer);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return false;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql3 = "delete from FILM_LIST where FILM_LIST.IDFilm  = ? and FILM_LIST.IDKor  = ?";

        try (PreparedStatement ps3 = connection.prepareStatement(sql3)) {

            ps3.setInt(1, integer1);
            ps3.setInt(2, integer);

            ps3.executeUpdate();

            return true;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isMovieInWatchlist(Integer integer, Integer integer1) {

        String sql1 = "select IDFilm,IDKor from FILM_LIST where FILM_LIST.IDFilm  = ? and FILM_LIST.IDKor  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer1);
            ps1.setInt(2, integer);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return false;
            }

            return true;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getMoviesInWatchlist(Integer integer) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from FILM_LIST where FILM_LIST.IDKor  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                list.add(rs1.getInt("IDFilm"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getUsersWithMovieInWatchlist(Integer integer) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDKor from FILM_LIST where FILM_LIST.IDFilm  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                list.add(rs1.getInt("IDKor"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
