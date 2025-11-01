import java.sql.*;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection conn;

    private DatabaseManager() {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:battle.db");
            try (Statement st = conn.createStatement()) {
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS events(
                      id INTEGER PRIMARY KEY AUTOINCREMENT,
                      type TEXT, actor TEXT, target TEXT, value INTEGER, message TEXT, ts DATETIME DEFAULT CURRENT_TIMESTAMP
                    )
                """);
            }
        } catch (Exception e) {
            throw new RuntimeException("DB init failed: " + e.getMessage());
        }
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) instance = new DatabaseManager();
        return instance;
    }

    public void insertEvent(GameEvent e) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO events(type, actor, target, value, message) VALUES(?,?,?,?,?)")) {
            ps.setString(1, e.type.name());
            ps.setString(2, e.actor);
            ps.setString(3, e.target);
            ps.setInt(4, e.value);
            ps.setString(5, e.message);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("DB insert failed: " + ex.getMessage());
        }
    }
}

