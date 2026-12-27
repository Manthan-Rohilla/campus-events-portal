package com.easycampus.db;

import com.easycampus.model.Event;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Database helper using JDBC to store and fetch events.
 */
public class EventDAO {
    private static final String URL = "jdbc:h2:./data/easycampus";
    private static final String USER = "sa";
    private static final String PASS = "";
    private static boolean ready = false;

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static synchronized void init() {
        if (ready) return;
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS events (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "title VARCHAR(100), " +
                    "category VARCHAR(50), " +
                    "venue VARCHAR(100), " +
                    "seats INT)");

            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM events");
            if (rs.next() && rs.getInt(1) == 0) {
                stmt.execute("INSERT INTO events (title, category, venue, seats) VALUES " +
                        "('Java Web Workshop', 'Workshop', 'Lab 101', 10), " +
                        "('Annual Tech Hackathon', 'Hackathon', 'Main Hall', 20), " +
                        "('JDBC & SQL Seminar', 'Seminar', 'Room 205', 15)");
            }
            ready = true;
        } catch (SQLException e) {
            throw new RuntimeException("DB init failed", e);
        }
    }

    public static List<Event> getAllEvents() {
        init();
        List<Event> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM events ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Event(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("venue"),
                        rs.getInt("seats")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public static void addEvent(String title, String category, String venue, int seats) {
        init();
        String sql = "INSERT INTO events (title, category, venue, seats) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, category);
            ps.setString(3, venue);
            ps.setInt(4, seats);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean decrementSeat(int eventId) {
        init();
        String sql = "UPDATE events SET seats = seats - 1 WHERE id = ? AND seats > 0";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
