
package com.hexaware.agritech.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {

    private static Connection connection;

    private DBConnection() {
    }

    public static synchronized Connection getConnection()
            throws SQLException {

        if (connection == null || connection.isClosed()) {

            String url = PropertyReader.jdbcUrl();

            // Enable MySQL public key retrieval for local development
            if (!url.contains("allowPublicKeyRetrieval=")) {
                url += url.contains("?") ? "&" : "?";
                url += "allowPublicKeyRetrieval=true";
            }

            // Disable SSL for local development only
            if (!url.contains("useSSL=")) {
                url += "&useSSL=false";
            }

            connection = DriverManager.getConnection(
                    url,
                    PropertyReader.get("db.user"),
                    PropertyReader.get("db.password")
            );
        }

        return connection;
    }

    public static synchronized void close() throws SQLException {

        if (connection != null && !connection.isClosed()) {
            connection.close();
        }

        connection = null;
    }
}
