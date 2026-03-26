package Rationcard;

import java.sql.*;

public class RationCardDAO {

    // ─── CREATE ───────────────────────────────
    public void createCard(String name, String address, int members,
                           String type, String mobile) {
        String sql = "INSERT INTO ration_card(holder_name, address, members, card_type, mobile) "
                   + "VALUES(?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setInt   (3, members);
            ps.setString(4, type);
            ps.setString(5, mobile);
            ps.executeUpdate();
            System.out.println("Card created successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── READ ─────────────────────────────────
    public void viewCard(int id) {
        String sql = "SELECT * FROM ration_card WHERE card_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("ID    : " + rs.getInt("card_id"));
                System.out.println("Name  : " + rs.getString("holder_name"));
                System.out.println("Addr  : " + rs.getString("address"));
                System.out.println("Members: " + rs.getInt("members"));
                System.out.println("Type  : " + rs.getString("card_type"));
                System.out.println("Mobile: " + rs.getString("mobile"));
            } else {
                System.out.println("No card found with ID: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── READ ALL ─────────────────────────────
    public void viewAllCards() {
        String sql = "SELECT * FROM ration_card";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("card_id") + " | " +
                                   rs.getString("holder_name") + " | " +
                                   rs.getString("card_type") + " | " +
                                   rs.getString("mobile"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── UPDATE ───────────────────────────────
    public void updateCard(int id, String name, String address,
                           int members, String type, String mobile) {
        String sql = "UPDATE ration_card SET holder_name=?, address=?, members=?, "
                   + "card_type=?, mobile=? WHERE card_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setInt   (3, members);
            ps.setString(4, type);
            ps.setString(5, mobile);
            ps.setInt   (6, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Card updated!" : "ID not found.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── DELETE ───────────────────────────────
    public void deleteCard(int id) {
        String sql = "DELETE FROM ration_card WHERE card_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Card deleted!" : "ID not found.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}