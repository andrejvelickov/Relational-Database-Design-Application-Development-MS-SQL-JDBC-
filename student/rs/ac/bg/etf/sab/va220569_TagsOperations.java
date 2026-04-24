package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.TagsOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class va220569_TagsOperations implements TagsOperations {

    Connection connection = StudentMain.getConnection();

    @Override
    public Integer addTag(Integer integer, String s) {

        String sql1 = "select IDFilm from FILM where FILM.IDFilm  = ?";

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

        String sql2 = "select IDFilm,tag from TAG_FILM where TAG_FILM.IDFilm  = ? and TAG_FILM.tag = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setString(2, s);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                return null;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql3 = "insert into TAG_FILM (IDFilm, tag) values (?,?)";

        try (PreparedStatement ps3 = connection.prepareStatement(sql3)) {

            ps3.setInt(1, integer);
            ps3.setString(2, s);

            ps3.executeUpdate();

            return integer;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public Integer removeTag(Integer integer, String s) {

        String sql2 = "select IDFilm,tag from TAG_FILM where TAG_FILM.IDFilm  = ? and TAG_FILM.tag = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setString(2, s);

            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next()) {
                return null;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql3 = "delete from TAG_FILM where TAG_FILM.IDFilm  = ? and TAG_FILM.tag = ?";

        try (PreparedStatement ps3 = connection.prepareStatement(sql3)) {

            ps3.setInt(1, integer);
            ps3.setString(2, s);

            ps3.executeUpdate();

            return integer;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int removeAllTagsForMovie(Integer integer) {

        int i = 0;

        String sql2 = "select IDFilm from TAG_FILM where TAG_FILM.IDFilm  = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                i++;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql3 = "delete from TAG_FILM where TAG_FILM.IDFilm  = ?";

        try (PreparedStatement ps3 = connection.prepareStatement(sql3)) {

            ps3.setInt(1, integer);

            ps3.executeUpdate();

            return i;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean hasTag(Integer integer, String s) {

        String sql2 = "select IDFilm,tag from TAG_FILM where TAG_FILM.IDFilm  = ? and TAG_FILM.tag = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setString(2, s);

            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next()) {
                return false;
            }

            return true;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<String> getTagsForMovie(Integer integer) {

        List<String> list = new ArrayList<>();

        String sql1 = "select tag from TAG_FILM where TAG_FILM.IDFilm  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                list.add(rs1.getString("tag"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getMovieIdsByTag(String s) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from TAG_FILM where TAG_FILM.tag  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);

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
    public List<String> getAllTags() {

        List<String> list = new ArrayList<>();

        String sql1 = "select distinct tag from TAG_FILM";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                list.add(rs1.getString("tag"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
