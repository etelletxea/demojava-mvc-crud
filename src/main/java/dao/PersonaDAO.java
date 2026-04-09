package dao;
import model.Persona;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    public List<Persona> listartodas() throws SQLException {
        List<Persona> lista=new ArrayList<>();
        String sql="SELECT * from personas";

        //Statement stm = cnx.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY))

        // Debes manejas el la excepción SQLException en el controlador o la vista
        // que se ha declarado en la primera línea

        Connection cnx=DBConnection.getConnection();
        Statement stm = cnx.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        while (rs.next()) {

            int id =rs.getInt("id");
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            Date fechaDenacimiento = rs.getDate("fechaDenacimiento");
            LocalDate fechaDenacimientoLD = fechaDenacimiento.toLocalDate();

            Persona p=new Persona(id,nombre,apellido,fechaDenacimientoLD);
            lista.add(p);
        }
        rs.close();
        stm.close();
        return(lista);

    }

    // Buscar persona por clave primaria
    public Persona findByPk(int id) throws SQLException {
        String sql="SELECT * from personas  WHERE id = "+id;
        Connection cnx=DBConnection.getConnection();
        Statement stm = cnx.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        Persona result = null;
        if (rs.next()) {
            result = new Persona(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"),
                    rs.getDate("fechaDenacimiento").toLocalDate());
        }
        rs.close();
        stm.close();
        return result;
    }

    // Buscar persona por nombre contenido
    //ignora mayúsculas y minúsculas
    public List<Persona> listarPorNombre(String nombre) throws SQLException {
        Persona result=null;
        List<Persona> lista=new ArrayList<>();
        String sql="SELECT * from personas  WHERE LOWER(nombre) like ? ";
        Connection cnx=DBConnection.getConnection();
        PreparedStatement ps = cnx.prepareStatement(sql);
        ps.setString(1, "%"+nombre+"%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()){
            result = new Persona(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"),
                    rs.getDate("fechaDenacimiento").toLocalDate());
            lista.add(result);
                   }
        cnx.close();
        ps.close();
        return lista;
    }

    // Método insertar: el control sobre la posible ejecución de la sentencia
    // con clave duplicada lo debe realizar el controlador.
    public int insertar(Persona p) throws SQLException {
        Connection cnx=DBConnection.getConnection();
        String nombre=p.getNombre();
        String apellido=p.getApellido();
        LocalDate fc=p.getFechaDenacimiento();
        String sql="INSERT INTO personas (nombre, apellido, fechaDenacimiento) VALUES (?, ?, ?)";
        PreparedStatement ps = cnx.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, nombre);
        ps.setString(2, apellido);
        ps.setDate(3, Date.valueOf(fc));
        ps.executeUpdate();

        // nuevo código quiero devolver el nuevo id generado con el INSERT --> relación con el test de pruebas
        ResultSet rs=ps.getGeneratedKeys();
        int idGenerado=-1;
        if (rs.next()){
            idGenerado =rs.getInt(1);
        }

        ps.close();
        cnx.close();
        return idGenerado;

    }

    public void actualizar(Persona p) throws SQLException {
        Connection cnx=DBConnection.getConnection();
        int id=p.getId();
        String nombre=p.getNombre();
        String apellido=p.getApellido();
        LocalDate fc=p.getFechaDenacimiento();
        String sql="UPDATE personas SET nombre = ?, apellido = ?, fechaDenacimiento = ? WHERE id = ?";

        PreparedStatement ps = cnx.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setString(2, apellido);
        ps.setDate(3, Date.valueOf(fc));
        ps.setInt(4,id);

        ps.executeUpdate();
        ps.close();
        cnx.close();
    }
    public void eliminar(int id) throws SQLException {
        Connection cnx=DBConnection.getConnection();
        String sql="DELETE FROM personas  WHERE id = ?";
        PreparedStatement ps = cnx.prepareStatement(sql);
        ps.setInt(1,id);
        ps.executeUpdate();
        ps.close();
        cnx.close();
    }
}
