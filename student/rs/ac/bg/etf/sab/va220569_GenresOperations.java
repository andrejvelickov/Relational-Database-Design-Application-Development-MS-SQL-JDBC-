package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.GenresOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class va220569_GenresOperations implements GenresOperations {

    Connection connection = StudentMain.getConnection();

    @Override
    public Integer addGenre(String s) {

        String sql1 = "select * from ZANR where naziv = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);

            ResultSet rs1 = ps1.executeQuery();
            if (rs1.next()) {
                return null;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql = "insert into ZANR (naziv) values(?)";

        try (PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

            return null;

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public Integer updateGenre(Integer integer, String s) {

        String sql = "select * from ZANR where ZANR.IDZanr  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE)) {

            ps.setInt(1, integer);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rs.updateString("naziv", s);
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
    public Integer removeGenre(Integer integer) {

        String sql1 = "select * from ZANR where IDZanr  = ?";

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

        String sql = "delete from ZANR where IDZanr  = ?";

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
    public boolean doesGenreExist(String s) {

        String sql1 = "select IDZanr from ZANR where ZANR.naziv = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);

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
    public Integer getGenreId(String s) {

        String sql1 = "select IDZanr from ZANR where naziv = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return null;
            }

            return rs1.getInt("IDZanr");
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getAllGenreIds() {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDZanr from ZANR";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                list.add(rs1.getInt("IDZanr"));
            }

            return list;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
