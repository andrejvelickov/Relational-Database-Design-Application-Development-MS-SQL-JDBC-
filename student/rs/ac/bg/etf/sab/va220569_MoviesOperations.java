package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.MoviesOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class va220569_MoviesOperations implements MoviesOperations {

    Connection connection = StudentMain.getConnection();

    @Override
    public Integer addMovie(String s, Integer integer, String s1) {

        Integer i = 0;

        String sql = "insert into FILM (naslov,reziser) values(?,?)";

        try (PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s);
            ps.setString(2, s1);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                i =  rs.getInt(1);
            }

            else {
                i =  null;
            }

            String sql1 = "insert into PRIPADANJE (IDFilm,IDZanr) values(?,?)";

            try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

                ps1.setInt(1, i);
                ps1.setInt(2, integer);
                ps1.executeUpdate();

            }

            catch (SQLException e) {
                throw new RuntimeException(e);
            }

            return i;

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Integer updateMovieTitle(Integer integer, String s) {

        String sql = "select * from FILM where FILM.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE)) {

            ps.setInt(1, integer);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rs.updateString("naslov", s);
                rs.updateRow();
                return integer;
            }

            return null;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Integer addGenreToMovie(Integer integer, Integer integer1) {

        String sql = "select * from FILM where FILM.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, integer);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql1 = "select * from ZANR where ZANR.IDZanr  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer1);

            ResultSet rs1 = ps1.executeQuery();
            if (!rs1.next()) {
                return null;
            }

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql2 = "select * from PRIPADANJE where PRIPADANJE.IDFilm  = ? and PRIPADANJE.IDZanr  = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setInt(2, integer1);

            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) {
                return null;
            }

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql3 = "insert into PRIPADANJE (IDFilm,IDZanr) values(?,?)";

        try (PreparedStatement ps3 = connection.prepareStatement(sql3)) {

            ps3.setInt(1, integer);
            ps3.setInt(2, integer1);
            ps3.executeUpdate();

            return integer;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Integer removeGenreFromMovie(Integer integer, Integer integer1) {

        String sql2 = "select * from PRIPADANJE where PRIPADANJE.IDFilm  = ? and PRIPADANJE.IDZanr  = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setInt(2, integer1);

            ResultSet rs2 = ps2.executeQuery();
            if (!rs2.next()) {
                return null;
            }

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql = "delete from PRIPADANJE where PRIPADANJE.IDFilm =? and PRIPADANJE.IDZanr  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, integer);
            ps.setInt(2, integer1);

            ps.executeUpdate();
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return integer;

    }

    @Override
    public Integer updateMovieDirector(Integer integer, String s) {

        String sql = "select * from FILM where FILM.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE)) {

            ps.setInt(1, integer);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rs.updateString("reziser", s);
                rs.updateRow();
                return integer;
            }

            return null;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Integer removeMovie(Integer integer) {

        String sql1 = "select * from FILM where FILM.IDFilm  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return null;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql = "delete from FILM where FILM.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, integer);

            ps.executeUpdate();

            return integer;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public List<Integer> getMovieIds(String s, String s1) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from FILM where FILM.naslov = ? and FILM.reziser = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);
            ps1.setString(2, s1);

            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("IDFilm"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getAllMovieIds() {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from FILM";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("IDFilm"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getMovieIdsByGenre(Integer integer) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from PRIPADANJE where IDZanr = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("IDFilm"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getGenreIdsForMovie(Integer integer) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDZanr from PRIPADANJE where PRIPADANJE.IDFilm = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("IDZanr"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getMovieIdsByDirector(String s) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from FILM where FILM.reziser = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);

            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("IDFilm"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
