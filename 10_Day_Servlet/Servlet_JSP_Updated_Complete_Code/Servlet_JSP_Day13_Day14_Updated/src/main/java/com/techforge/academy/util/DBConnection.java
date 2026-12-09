package com.techforge.academy.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new IllegalStateException("db.properties was not found on the classpath.");
            }
            PROPERTIES.load(input);

            // Explicit loading gives a clear error if Connector/J is missing from the WAR.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String url = getSetting("DB_URL", "db.url");
        String username = getSetting("DB_USERNAME", "db.username");
        String password = getSetting("DB_PASSWORD", "db.password");

        if (url == null || username == null || password == null) {
            throw new SQLException("Configure DB_URL, DB_USERNAME and DB_PASSWORD or their db.properties equivalents.");
        }

        return DriverManager.getConnection(url.trim(), username.trim(), password);
    }

    private static String getSetting(String environmentVariable, String property) {
        String value = System.getenv(environmentVariable);
        return value != null && !value.isBlank() ? value : PROPERTIES.getProperty(property);
    }
}
