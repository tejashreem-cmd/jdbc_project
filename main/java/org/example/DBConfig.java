package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DBConfig {

    private static final String dbUrl = "jdbc:mysql://localhost:3306/newdb";

    private static final  String userName = "root";

    private static final String password = "Root@123";

    private static HikariDataSource ds = null;

    static{
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(dbUrl);
        config.setUsername(userName);
        config.setPassword(password);

        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);

        ds = new HikariDataSource(config);
    }

     public static DataSource getConnection() {
          return ds;
     }
}
