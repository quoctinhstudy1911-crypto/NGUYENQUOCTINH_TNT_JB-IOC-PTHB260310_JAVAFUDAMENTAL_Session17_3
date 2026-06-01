package com.stu.library.config;

import java.sql.*;

public class DBUtility {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/library_db";

    private static final String USER =
            "postgres";

    private static final String PASSWORD =
            "123456";

    public static Connection getConnection() {

        try {

            Class.forName(
                    "org.postgresql.Driver"
            );

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public static void closeConnection(
            ResultSet rs,
            PreparedStatement ps,
            Connection con) {

        try {

            if (rs != null)
                rs.close();

            if (ps != null)
                ps.close();

            if (con != null)
                con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}