package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.RatingsOperations;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class va220569_RatingsOperations implements RatingsOperations {

    Connection connection = StudentMain.getConnection();

    @Override
    public boolean addRating(Integer integer, Integer integer1, Integer integer2) {

        boolean result = false;

        String sql1 = "select IDKor,IDFilm from OCENA where OCENA.IDKor  = ? and OCENA.IDFilm  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);
            ps1.setInt(2, integer1);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                return false;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql = "insert into OCENA (IDKor,IDFilm,ocena) values(?,?,?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, integer);
            ps.setInt(2, integer1);
            ps.setInt(3, integer2);

            ps.executeUpdate();

        }

        catch (SQLException e) {
            return false;
        }

        String sql2 = "select IDKor,IDFilm, ocena from OCENA where OCENA.IDKor  = ? and OCENA.IDFilm  = ? and OCENA.ocena = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setInt(2, integer1);
            ps2.setInt(3, integer2);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                result = true;
            }

            else {
                result = false;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(result)
        {
            try (CallableStatement cs = connection.prepareCall("{ call dbo.SP_REWARD_USER_(?, ?) }")) {
                cs.setInt(1, integer);
                cs.setInt(2, integer1);
                cs.execute();
            }

            catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return result;

    }

    @Override
    public boolean updateRating(Integer integer, Integer integer1, Integer integer2) {

        boolean result = false;

        String sql1 = "select IDKor,IDFilm from OCENA where OCENA.IDKor  = ? and OCENA.IDFilm  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);
            ps1.setInt(2, integer1);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return false;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql = "select * from OCENA where OCENA.IDKor = ? and OCENA.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE)) {

            ps.setInt(1, integer);
            ps.setInt(2, integer1);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rs.updateInt("ocena", integer2);
                rs.updateRow();
            }

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql2 = "select IDKor,IDFilm,ocena from OCENA where OCENA.IDKor  = ? and OCENA.IDFilm  = ? and OCENA.ocena = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setInt(2, integer1);
            ps2.setInt(3, integer2);

            ResultSet rs2 = ps2.executeQuery();
            if (!rs2.next()) {
                result = false;
            }

            else {
                result = true;
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(result)
        {
            try (CallableStatement cs = connection.prepareCall("{ call dbo.SP_REWARD_USER_(?, ?) }")) {
                cs.setInt(1, integer);
                cs.setInt(2, integer1);
                cs.execute();
            }

            catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }

        return result;

    }

    @Override
    public boolean removeRating(Integer integer, Integer integer1) {

        String sql = "select * from OCENA where OCENA.IDKor = ? and OCENA.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, integer);
            ps.setInt(2, integer1);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return false;
            }

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql1 = "delete from OCENA where OCENA.IDKor  = ? and OCENA.IDFilm  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);
            ps1.setInt(2, integer1);

            ps1.executeUpdate();

            return true;
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Integer getRating(Integer integer, Integer integer1) {

        String sql = "select ocena from OCENA where OCENA.IDKor = ? and OCENA.IDFilm  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, integer);
            ps.setInt(2, integer1);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }

            return rs.getInt("ocena");

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getRatedMoviesByUser(Integer integer) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDFilm from OCENA where OCENA.IDKor  = ?";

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
    public List<Integer> getUsersWhoRatedMovie(Integer integer) {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDKor from OCENA where OCENA.IDFilm  = ?";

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
