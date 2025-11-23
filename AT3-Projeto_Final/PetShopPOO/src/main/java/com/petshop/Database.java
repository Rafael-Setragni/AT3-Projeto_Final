package com.petshop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:petshop.db";

    static {
        try (Connection conn = getConnection();
            Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS animais ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nome TEXT NOT NULL, "
                    + "idade INTEGER NOT NULL, "
                    + "tipo TEXT NOT NULL"
                    + ");";

            stmt.execute(sql);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
