package lms.service;

import lms.model.*;
import java.sql.*;
import java.util.*;

public class Database {
    private Connection conn;

    public void init() throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite:library.db");
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS members(member_id TEXT PRIMARY KEY, name TEXT, type TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS items(item_id TEXT PRIMARY KEY, title TEXT, author TEXT, type TEXT, extra INTEGER, borrowed INTEGER, borrower_id TEXT)");
        }
    }

    public boolean isEmpty() throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM items")) {
            return rs.getInt(1) == 0;
        }
    }

    public void insertMember(Member m) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("INSERT OR IGNORE INTO members VALUES(?,?,?)")) {
            ps.setString(1, m.getMemberId());
            ps.setString(2, m.getName());
            ps.setString(3, m.getClass().getSimpleName());
            ps.executeUpdate();
        }
    }

    public void insertItem(LibraryItem i) throws SQLException {
        int extra = i instanceof DVD d ? d.getDurationMinutes()
                  : i instanceof Magazine mag ? mag.getIssueNumber() : 0;
        try (PreparedStatement ps = conn.prepareStatement("INSERT OR IGNORE INTO items VALUES(?,?,?,?,?,0,NULL)")) {
            ps.setString(1, i.getItemId());
            ps.setString(2, i.getTitle());
            ps.setString(3, i.getAuthor());
            ps.setString(4, i.getClass().getSimpleName());
            ps.setInt(5, extra);
            ps.executeUpdate();
        }
    }

    public void updateItem(LibraryItem i) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE items SET borrowed=?, borrower_id=? WHERE item_id=?")) {
            ps.setInt(1, i.isBorrowed() ? 1 : 0);
            ps.setString(2, i.getBorrower() == null ? null : i.getBorrower().getMemberId());
            ps.setString(3, i.getItemId());
            ps.executeUpdate();
        }
    }

    public void loadAll(Library library) throws Exception {
        Map<String, Member> byId = new HashMap<>();
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM members")) {
            while (rs.next()) {
                Member m = rs.getString("type").equals("Staff")
                        ? new Staff(rs.getString("member_id"), rs.getString("name"))
                        : new Student(rs.getString("member_id"), rs.getString("name"));
                byId.put(m.getMemberId(), m);
                library.addMember(m);
            }
        }
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM items")) {
            while (rs.next()) {
                LibraryItem i = switch (rs.getString("type")) {
                    case "DVD" -> new DVD(rs.getString("item_id"), rs.getString("title"), rs.getInt("extra"));
                    case "Magazine" -> new Magazine(rs.getString("item_id"), rs.getString("title"), rs.getInt("extra"));
                    default -> new Book(rs.getString("item_id"), rs.getString("title"), rs.getString("author"));
                };
                library.addItem(i);
                if (rs.getInt("borrowed") == 1) {
                    i.loan(byId.get(rs.getString("borrower_id")));
                }
            }
        }
    }
}
