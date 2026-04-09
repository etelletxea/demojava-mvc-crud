package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// las variables que comparte la clase son estáticas ya que no dependen de la instancia en concreto
// se comparten por toda la aplicación, por tanto, son globales para toda ella.
// con static sólo existirá una copia en memoria que será compartida por todas las clases de la app

// Si se cambia de gestor de BDA (postgres,sqllite,..) sólo habrá que modificar aquí
public class DBConnection {
    private static final String url="jdbc:mariadb://localhost:3306/demo_java";
    private static final String user="root";
    private static final String password="";
    public static Connection getConnection() throws SQLException {
        Connection cnx= DriverManager.getConnection(url,user,password);
        return cnx;
    }
    }

