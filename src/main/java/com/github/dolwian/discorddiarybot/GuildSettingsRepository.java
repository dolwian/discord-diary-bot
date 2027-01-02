package com.github.dolwian.discorddiarybot;

import java.sql.*;


public class GuildSettingsRepository {
    private static final String URL = "jdbc:sqlite:bot.db";

    public static void create() {

        try (Connection conn = DriverManager.getConnection(URL);
             var stmt = conn.createStatement()) {
            stmt.execute("""
                        CREATE TABLE IF NOT EXISTS guild_settings (
                            guild_id INTEGER PRIMARY KEY,
                            category_id INTEGER NOT NULL
                        );""");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateCategory(long guildId, long categoryId) {

        String sql = ("""
                    INSERT INTO guild_settings (guild_id, category_id)
                    VALUES(?,?)
                    ON CONFLICT(guild_id) DO UPDATE SET
                        category_id = excluded.category_id""");

        try (Connection conn = DriverManager.getConnection(URL);
             var pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, guildId);
            pstmt.setLong(2, categoryId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Database operation failed", e);
        }
    }

    public static Long getCategoryId(long guildId) {
        var sql = "SELECT category_id FROM guild_settings WHERE guild_id = ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, guildId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                long categoryId = rs.getLong("category_id");

                if (rs.wasNull() || categoryId <= 0L) {
                    return null;
                }
                return categoryId;
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Failed to read category_id for guild", e);
        }
    }
}
