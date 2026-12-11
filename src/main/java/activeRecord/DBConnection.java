package activeRecord;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static Connection connection = null;

    private static String userName = "activerecord";
    private static String password = "activerecord";
    private static String serverName = "127.0.0.1";
    private static String portNumber = "3306";
    private static String nomDB = "testpersonne";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        if (connection == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Properties connectionProps = new Properties();
            connectionProps.put("user", userName);
            connectionProps.put("password", password);

            String urlDB = "jdbc:mysql://" + serverName + ":";
            urlDB += portNumber + "/" + nomDB;

            connection = DriverManager.getConnection(urlDB, connectionProps);
        }

        return connection;
    }

    public static void setNomDB(String nomDB) throws SQLException {
        if (connection != null) {
            connection.close();
            connection = null;
        }

        DBConnection.nomDB = nomDB;
    }
}
