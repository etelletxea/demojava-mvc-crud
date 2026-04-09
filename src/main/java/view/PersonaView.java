package view;

import controller.PersonaController;
import model.Persona;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PersonaView {

    public static void main(String[] args) {
        List<Persona> lista=new ArrayList<>();
        boolean todoOk=false;
        Persona p;
        int id,opcion=1;
        String nombre,apellidos,strFecha;
        String msg="Introduzca la fecha de nacimiento (dd/mm/aaaa) : ";
        LocalDate fecha;
        PersonaController personaController=new PersonaController();
        Scanner sc = new Scanner(System.in);
        do {
            menu();

           //continue salta directamente a la condición del bucle
            System.out.println("Elige opcion: ");
            if (!sc.hasNextInt()){
                System.out.println("Debes introducir un número.");
                sc.nextLine();
                continue;
            }
            opcion=sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                case 1:
                    lista=personaController.obtener();
                    lista.forEach(System.out::println);
                    break;
                case 2:
                    //System.out.print("Introduzca el ID: ");
                    //id = Integer.parseInt(sc.nextLine());
                    id=leerId(sc,"Introduzca el ID: ");
                    p=personaController.obtenerPorId(id);
                    System.out.println( p.toString());
                    break;
                case 3:
                    System.out.print("Introduzca el nombre: ");
                    nombre = sc.nextLine();
                    lista=personaController.BuscarPorNombre(nombre);
                    lista.forEach(System.out::println);
                    break;
                case 4:
                    System.out.println("Nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Apellidos: ");
                    apellidos = sc.nextLine();
                    /*
                    System.out.println("Fecha de nacimiento (dd/mm/aaaa) : ");
                    strFecha = sc.nextLine();
                    fecha = LocalDate.parse(strFecha, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                     */
                    fecha=leerFecha(sc,msg);
                    p=new Persona(nombre,apellidos,fecha);
                    todoOk=personaController.insertar(p);
                    if (todoOk) System.out.println("Inserción realizada correctamente");
                    break;
                case 5:
                    System.out.println("Actualización de una persona");
                    // System.out.print("Introduzca el ID: ");
                    // id = Integer.parseInt(sc.nextLine());
                    id=leerId(sc,"Introduzca el ID: ");
                    p=personaController.obtenerPorId(id);
                    if (p!=null) {
                        System.out.println("Los datos actuales son");
                        System.out.println(p.toString());
                        System.out.print("Introduzca el nombre: ");
                        nombre = sc.nextLine();
                        p.setNombre(nombre);
                        System.out.print("Introduzca los apellidos: ");
                        apellidos = sc.nextLine();
                        p.setApellido(apellidos);
                        fecha=leerFecha(sc,msg);
                        p.setFechaDenacimiento(fecha);
                        todoOk=personaController.actualizar(p);
                        if (todoOk) System.out.println("Actualización realizada correctamente");
                    }
                    break;
                case 6:
                    System.out.println("Baja de una persona");
                    System.out.print("Introduzca el ID: ");
                    id = Integer.parseInt(sc.nextLine());
                    p=personaController.obtenerPorId(id);
                    if(p!=null){
                        System.out.println( p.toString());
                        System.out.println(" Este registro se eliminará de la base de datos");
                        System.out.println(" ¿ Desea continuar con la operación S/N? ");
                        String c=sc.nextLine();
                        c.toLowerCase();
                        if (c.equals("s")){
                            todoOk=personaController.elimninar(p.getId());
                        if (todoOk) System.out.println("Operación de baja realizada");}
                        else System.out.println("Operación de baja cancelada");

                    }
                    break;
                default:
                    System.out.println("Introduzca una opción válida.");
            }
        } while (opcion != 0);
    }
    public static void menu() {

        System.out.println("SISTEMA DE GESTIÓN DE PERSONAS");
        System.out.println("===============================");
        System.out.println("0. Salir");
        System.out.println("1. Listar todos las personas");
        System.out.println("2. Listar persona por su ID");
        System.out.println("3. Listar persona por su Nombre");
        System.out.println("4. Insertar una nueva persona");
        System.out.println("5. Actualizar una persona");
        System.out.println("6. Eliminar una persona");
    }

    public static LocalDate leerFecha(Scanner sc,String mensaje)
    {
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fecha=null;
        boolean valido=false;
        do {
            System.out.println(mensaje);
            String entrada=sc.nextLine();
            try{
                fecha=LocalDate.parse(entrada,formatter);
                valido=true;
            }catch (DateTimeParseException e){
                System.out.println("Formato fecha (dd/mm/yyyy) incorrecto");
                valido=false;
            }

        }while (!valido);
        return (fecha);
    }
    public static int leerId(Scanner sc,String mensaje)
    {
        int valor=0;
        boolean valido=false;
        do {
            System.out.println(mensaje);
            try{
                valor=Integer.parseInt(sc.nextLine());
                valido=true;
            }catch (NumberFormatException e){
                System.out.println("Debes introducir un número entero válido.");
                valido=false;
            }

        }while (!valido);
        return (valor);
    }
}
