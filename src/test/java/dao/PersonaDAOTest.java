package dao;

import model.Persona;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonaDAOTest {
    private static PersonaDAO dao;
    @BeforeAll
    static void setup(){
        dao=new PersonaDAO();
    }


    @Test
    void findByPk() {
    }

    // Debe devolver una lista no vacía
    // No debe lanzar excepciones
    @Test
    void listarPorNombre() {
    }

    @Test
    void testInsertar() throws SQLException {
        LocalDate fecha=LocalDate.of(2012,12,12);
        Persona p=new Persona("Prueba 1","Prueba 2",fecha);
        int id = dao.insertar(p);
        Persona existe=dao.findByPk(id);
        assertNotNull(existe);
        assertEquals("Prueba 1",existe.getNombre());
        assertEquals("Prueba 2",existe.getApellido());
        assertEquals(fecha,existe.getFechaDenacimiento());

        // Este test genera una transacción de alta , hay que eliminar el registro creado
        // se inserta , se prueba y se elimina
        dao.eliminar(id);
    }

    //Modifica la persona insertada y comprueba que los datos se guardaron
    // luego la eliminas para dejar la BDA igual que estaba antes del test
    @Test
    void testActualizar() throws SQLException {

        LocalDate fecha=LocalDate.of(2012,12,12);
        Persona p=new Persona("Nombre 1","Apellido 1",fecha);
        int id = dao.insertar(p);
        Persona modificado=new Persona(id,"Modificado 1","Modificado 2",fecha);
        dao.actualizar(modificado);
        Persona encontrada=dao.findByPk(id);
        assertNotNull(encontrada);
        assertEquals("Modificado 1",encontrada.getNombre());
        assertEquals("Modificado 2",encontrada.getApellido());
        assertEquals(fecha,encontrada.getFechaDenacimiento());

        //Vuelvo al estado anterior ya que la actualización se efectua
        dao.eliminar(id);
    }

    //Elimina la persona insertada y comprueba que ese objeto no está en la BDA
    @Test
    void testEliminar() throws SQLException {
        LocalDate fecha=LocalDate.of(2012,12,12);
        Persona p=new Persona("Nombre eliminar 1","Apellido eliminar 1",fecha);
        int id = dao.insertar(p);
        dao.eliminar(id);
        Persona encontrada=dao.findByPk(id);
        assertNull(encontrada);
    }
}