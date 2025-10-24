package com.example.inventory.util;
import java.sql.*;
public class DbUtil {
    private static final String URL = "jdbc:h2:mem:db1;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PWD = "";
    static { try { Class.forName("org.h2.Driver"); } catch(Exception e){ e.printStackTrace(); } }
    public static Connection getConnection() throws SQLException { return DriverManager.getConnection(URL,USER,PWD); }
}
