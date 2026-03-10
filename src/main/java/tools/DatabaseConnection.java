package tools;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import constants.ServerConstants;

/**
 * @author Frz (Big Daddy)
 * @author The Real Spookster (some modifications to this beautiful code)
 * @author Ronan (some connection pool to this beautiful code)
 */
public class DatabaseConnection {
    private static HikariDataSource ds;

    public static Connection getConnection() throws SQLException {
        if (ds != null) {
            return ds.getConnection();
        }

        try {
            return DriverManager.getConnection(ServerConstants.DB_URL, ServerConstants.DB_USER,
                    ServerConstants.DB_PASS);
        } catch (SQLException sqle) {
            FilePrinter.printError(FilePrinter.SQL_EXCEPTION,
                    "SQL Driver refused to give a connection. Error: " + sqle.getMessage());
            return null;
        }
    }

    private static int getNumberOfAccounts() {
        try (Connection con = DriverManager.getConnection(ServerConstants.DB_URL, ServerConstants.DB_USER,
                ServerConstants.DB_PASS);
                PreparedStatement ps = con.prepareStatement("SELECT count(*) FROM accounts");
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException sqle) {
            return 20;
        }
    }

    public DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // touch the mysql driver
        } catch (ClassNotFoundException e) {
            System.out.println("[SEVERE] SQL Driver Not Found. Consider death by clams.");
            e.printStackTrace();
        }

        ds = null;

        if (ServerConstants.DB_EXPERIMENTAL_POOL) {
            // Connection Pool on database ftw!

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(ServerConstants.DB_URL);

            config.setUsername(ServerConstants.DB_USER);
            config.setPassword(ServerConstants.DB_PASS);

            int poolSize = getNumberOfAccounts() * 10; // make sure pool size is comfortable for the worst case scenario
            if (poolSize < 100)
                poolSize = 100;
            else if (poolSize > 10000)
                poolSize = 10000;

            config.setConnectionTimeout(30 * 1000);
            config.setMaximumPoolSize(poolSize);

            config.addDataSourceProperty("cachePrepStmts", true);
            config.addDataSourceProperty("prepStmtCacheSize", 25);
            config.addDataSourceProperty("prepStmtCacheSqlLimit", 2048);

            ds = new HikariDataSource(config);
        }
    }
}
