package config;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.sql.SQLException;

public class AppConfig {

    public static DataSource getMySqlDataSource() throws SQLException { // consider singleton pattern
        MysqlDataSource dataSource = new MysqlDataSource();
        dataSource.setServerName("localhost");
        dataSource.setDatabaseName("grading_system");
        dataSource.setUser("root");
        dataSource.setPassword("");
        dataSource.setUseSSL(false);
        dataSource.setAllowPublicKeyRetrieval(true);
        return dataSource;
    }
}
