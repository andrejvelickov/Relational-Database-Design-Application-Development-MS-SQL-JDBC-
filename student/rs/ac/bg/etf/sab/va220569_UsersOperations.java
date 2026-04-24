package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.UsersOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class va220569_UsersOperations implements UsersOperations {

    Connection connection = StudentMain.getConnection();

    @Override
    public Integer addUser(String s) {

        String sql1 = "select * from KORISNIK where korisnicko_ime = ?";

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

        String sql = "insert into KORISNIK (korisnicko_ime,broj_nagrada) values(?,0)";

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
    public Integer updateUser(Integer integer, String s) {

        String sql = "select * from KORISNIK where KORISNIK.IDKor  = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE)) {

            ps.setInt(1, integer);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rs.updateString("korisnicko_ime", s);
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
    public Integer removeUser(Integer integer) {


        String sql1 = "select IDKor from KORISNIK where KORISNIK.IDKor  = ?";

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

        String sql = "delete from KORISNIK where KORISNIK.IDKor  = ?";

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
    public boolean doesUserExist(String s) {

        String sql1 = "select IDKor from KORISNIK where KORISNIK.korisnicko_ime = ?";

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
    public Integer getUserId(String s) {

        String sql1 = "select IDKor from KORISNIK where KORISNIK.korisnicko_ime = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setString(1, s);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return null;
            }

            return rs1.getInt("IDKor");
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Integer> getAllUserIds() {

        List<Integer> list = new ArrayList<>();

        String sql1 = "select IDKor from KORISNIK";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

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

    @Override
    public List<Integer> getRecommendedMoviesFromFavoriteGenres(Integer integer) {


        List<Integer> list1 = new ArrayList<>();

        String sql2 =
                "select o10.IDFilm, avg(cast(o10.ocena as decimal(10,3))) as prosek " +
                        "from OCENA o10 " +
                        "where ( " +
                        "  (o10.IDFilm in (select o.IDFilm from OCENA o group by o.IDFilm having count(*)>=4 and avg(cast(o.Ocena as decimal(10,3)))>=7.5) " +
                        "   or o10.IDFilm in (select o.IDFilm from OCENA o group by o.IDFilm having count(*)<4 and avg(cast(o.Ocena as decimal(10,3)))>=9)) " +
                        "  and not exists (select 1 from FILM_LIST fl where fl.IDKor=? and fl.IDFilm=o10.IDFilm) " +
                        "  and not exists (select 1 from OCENA o2 where o2.IDKor=? and o2.IDFilm=o10.IDFilm) " +
                        "  and exists ( " +
                        "       select 1 from PRIPADANJE px " +
                        "       where px.IDFilm=o10.IDFilm " +
                        "         and px.IDZanr in ( " +
                        "             select py.IDZanr " +
                        "             from OCENA o join PRIPADANJE py on py.IDFilm=o.IDFilm " +
                        "             where o.IDKor=? " +
                        "             group by py.IDZanr " +
                        "             having avg(cast(o.Ocena as decimal(10,3)))>=8) " +
                        "  ) " +
                        ") " +
                        "group by o10.IDFilm " +
                        "order by prosek desc, o10.IDFilm asc";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);
            ps2.setInt(2, integer);
            ps2.setInt(3, integer);

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                list1.add(rs2.getInt("IDFilm"));
            }

            return list1;

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Integer getRewards(Integer integer) {

        String sql1 = "select broj_nagrada from KORISNIK where KORISNIK.IDKor  = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return null;
            }

            return rs1.getInt("broj_nagrada");
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<String> getThematicSpecializations(Integer integer) {

        List<String> list = new ArrayList<>();

        String sql1 = "select tag from TAG_FILM where IDFilm in (select IDFilm from OCENA where IDKor = ? and ocena >= 8) group by tag having count(*)>=2";

        try (PreparedStatement ps2 = connection.prepareStatement(sql1)) {

            ps2.setInt(1, integer);

            ResultSet rs2 = ps2.executeQuery();

            while(rs2.next()) {
                list.add(rs2.getString("tag"));
            }

            return list;

        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getUserDescription(Integer integer) {

        int filmovi = 0;
        int tagovi = 0;

        String sql1 = "select count(*) from OCENA where IDKor = ?";

        try (PreparedStatement ps1 = connection.prepareStatement(sql1)) {

            ps1.setInt(1, integer);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                filmovi = rs1.getInt(1);
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String sql2 = "select count(distinct TAG_FILM.tag) from TAG_FILM join OCENA on TAG_FILM.IDFilm = OCENA.IDFilm where OCENA.IDKor = ?";

        try (PreparedStatement ps2 = connection.prepareStatement(sql2)) {

            ps2.setInt(1, integer);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                tagovi = rs2.getInt(1);
            }

            if(filmovi >= 10 && tagovi >= 10) {
                return "radoznao";
            }

            else if (filmovi >= 10 && tagovi < 10) {
                return "focused";
            }

            else {
                return "nedefinisan";
            }
        }

        catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
