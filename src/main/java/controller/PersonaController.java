package controller;

import dao.PersonaDAO;
import model.Persona;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


// Funciones del controlador:
// Valida antes de insertar, actualizar , eliminar
// Llama a PersonaDAO
// Devuelve los resultados listos para la vista

public class PersonaController {
    private PersonaDAO personaDao =new PersonaDAO();

    public List<Persona> obtener(){
        List<Persona> p=new ArrayList<>();
        try{
            p=personaDao.listartodas();
            return p;
        }catch (SQLException e) {
            System.out.println("Error al listar");
            return p;
        }
    }
    public Persona obtenerPorId(int id){
        Persona p=null;
        try{
            p=personaDao.findByPk(id);
            return p;
        }catch (SQLException e) {
            System.out.println("Error al obtener persona");
            return p;
        }
    }

    public List<Persona> BuscarPorNombre(String nombre){
        List<Persona> p=new ArrayList<>();
        try{
            p=personaDao.listarPorNombre(nombre);
            return p;
        }catch (SQLException e) {
            System.out.println("Error al listar por nombre");
            return p;
        }
    }
    // Control de clave primaria
    public boolean insertar(Persona p) {
        try{
        if (obtenerPorId(p.getId())==null){
            personaDao.insertar(p);
            return true;
        } else {
            System.out.println("No se puede insertar");
            return false;
        }
        }catch(SQLException e){
            System.out.println("Error al insertar");
           return false;}

    }

    // Control si existe persona
    public boolean actualizar(Persona p) {
        try{
            if (obtenerPorId(p.getId())!=null){
                personaDao.actualizar(p);
                return true;
            } else {
                System.out.println("No se puede actualizar");
                return false;
            }
        }catch(SQLException e){
            System.out.println("Error al actualizar");
            return false;}

    }
    // Control si existe persona
    public boolean elimninar(int id) {
        try{
            if (obtenerPorId(id)!=null){
                personaDao.eliminar(id);
                return true;
            } else {
                System.out.println("No se puede eliminar");
                return false;
            }
        }catch(SQLException e){
            System.out.println("Error al eliminar");
            return false;}

    }
}
