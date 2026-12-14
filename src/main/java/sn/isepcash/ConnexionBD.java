package sn.isepcash;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConnexionBD {
    private ConnexionBD() {}

    public static Connection obtenirConnexion() throws SQLException {
        Properties config = new Properties();
        try (InputStream flux = ConnexionBD.class.getResourceAsStream("/db.properties")) {
            if (flux == null) throw new SQLException("Fichier db.properties introuvable.");
            config.load(flux);
        } catch (IOException e) {
            throw new SQLException("Impossible de lire db.properties.", e);
        }
        String url = config.getProperty("db.url");
        String user = config.getProperty("db.user");
        String password = config.getProperty("db.password");
        if (url == null || user == null || password == null)
            throw new SQLException("Configuration JDBC incomplète.");
        return DriverManager.getConnection(url, user, password);
    }
}
