package org.example.Kleidtausch;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KleidDBHelper {

    final static String url = "jdbc:sqlite:/Users/inna/Documents/IT/SWENG_Campus02/2Semester/DB2/DB2_Kleiderparty/Kleider.db";
    private Connection connection;

    public void connectToDatabase() throws ClassNotFoundException {

        try {
            connection = DriverManager.getConnection(url);
            System.out.println("Connection establish " + connection);
            // language=SQLite
            connection.createStatement().execute("PRAGMA foreign_keys = ON");
            System.out.println("Connection to SQLite has been established.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void closeDatabaseConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }

    }

    public void createTablePerson(String sql, String tableName) {

        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabelle " + tableName + " erfolgreich erstellt.");
        } catch (SQLException e) {
            if (e.getMessage().contains("already exists")) {
                System.out.println("Tabelle " + tableName + " existiert bereits!");
            } else {
                System.out.println("Fehler beim Erstellen der Tabelle " + tableName + ": " + e.getMessage());
            }
        }
    }

    public void createTable(String sql, String tableName) {
        // String sql = "CREATE TABLE IF NOT EXISTS Wettbewerbe ("
        if (connection == null) {
            System.out.println("Keine DB-Verbindung! Bitte zuerst connectToDatabase() aufrufen.");
            return;
        }

        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            if (e.getMessage().contains("already exists")) {
                System.out.println("Tabelle " + tableName + " existiert bereits!");
            } else {
                System.out.println("Fehler beim Erstellen der Tabelle " + tableName + ": " + e.getMessage());
            }
        }
    }

    public void insertDataIntoPersonen(String sql, Personen person) {

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, person.getName());
            ps.setString(2, person.getLastName());
            ps.executeUpdate();
            System.out.println("Daten erfolgreich eingefügt.");
        } catch (SQLException e) {
            System.out.println("Fehler beim Einfügen der Daten: " + e.getMessage());
        }
    }

    public void insertDataIntoKleider(String sql, Kleider kleider) {

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, kleider.getTitle());
            ps.setInt(2, kleider.getAmount());
            ps.executeUpdate();
            System.out.println("Daten erfolgreich eingefügt.");
        } catch (SQLException e) {
            System.out.println("Fehler beim Einfügen der Daten: " + e.getMessage());
        }
    }

    public void insertDataIntoAusleichliste(String sql, long personId, long kleidId) {
        try (
                PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, personId);
            pstmt.setLong(2, kleidId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Personen> getAllPersons(String sql) {
        List<Personen> list = new ArrayList<>();
        try (
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Personen p = new Personen(
                        rs.getLong("id"),
                        rs.getString("Name"),
                        rs.getString("LastName")
                );
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Kleider> getAllKleider(String sql) {
        List<Kleider> list = new ArrayList<>();
        try (
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Kleider k = new Kleider(
                        rs.getLong("kleidId"),
                        rs.getString("title"),
                        rs.getInt("amount")
                );
                list.add(k);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Ausleichliste> getAllAusleichliste(String sql) {
        List<Ausleichliste> list = new ArrayList<>();
        try (
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Ausleichliste a = new Ausleichliste(
                        rs.getLong("personId"),
                        rs.getLong("kleidId")
                );
                list.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean borrowItem(long personId, long kleidId) {
        String countQuery = SQLHelper.countQuery;
        String checkQuery = SQLHelper.checkQuery;
        String insertQuery = SQLHelper.insertAusleichliste;
        String amountQuery = SQLHelper.amountQuery;
        String updateAmount = SQLHelper.updateAmount;

        try (PreparedStatement pstmt = connection.prepareStatement(countQuery)) {
            pstmt.setLong(1, personId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next() && rs.getInt(1) >= 3) {
                System.out.println("You have already borrowed 3 items! Can't borrow more.");
                return false;
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

        try (PreparedStatement pstmt = connection.prepareStatement(checkQuery)) {
            pstmt.setLong(1, personId);
            pstmt.setLong(2, kleidId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("This close is borrowed");
                return false;
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

        try (PreparedStatement pstmt = connection.prepareStatement(insertQuery)) {
            pstmt.setLong(1, personId);
            pstmt.setLong(2, kleidId);
            pstmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

        int availableAmount;
        try (PreparedStatement pstmt = connection.prepareStatement(amountQuery)) {
            pstmt.setLong(1, kleidId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                availableAmount = rs.getInt("amount");
                if (availableAmount <= 0) {
                    System.out.println("This item is out of stock!");
                    return false;
                }
            } else {
                System.out.println("Item does not exist!");
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try (PreparedStatement pstmt = connection.prepareStatement(updateAmount)) {
            pstmt.setLong(1, kleidId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Borrowed successfully!");
        return true;
    }
}
