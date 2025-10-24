package com.example.inventory.util;
import javax.servlet.*;
import java.io.*;
import java.sql.*;
public class DbInitListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try (Connection c = DbUtil.getConnection()) {
            String schema = readResource("/schema.sql");
            String data = readResource("/data.sql");
            executeSql(c, schema);
            executeSql(c, data);
            System.out.println("H2 DB initialized");
        } catch(Exception e) { e.printStackTrace(); }
    }
    private static String readResource(String path) throws IOException {
        InputStream in = DbInitListener.class.getResourceAsStream(path);
        if (in == null) return "";
        try(BufferedReader r=new BufferedReader(new InputStreamReader(in))) {
            StringBuilder sb=new StringBuilder(); String l;
            while((l=r.readLine())!=null){ sb.append(l).append("\n"); }
            return sb.toString();
        }
    }
    private static void executeSql(Connection c, String sql) throws SQLException {
        Statement st = c.createStatement();
        for(String s: sql.split(";")) {
            s = s.trim();
            if(!s.isEmpty()) st.execute(s);
        }
        st.close();
    }
    @Override public void contextDestroyed(ServletContextEvent sce) {}
}
