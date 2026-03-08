package arbolnario;

import javax.swing.*;

public class ArbolMenu {

    public static void main(String[] args) {
        int opcion = 0;
        int opcion1 = 0;
        int opcion2 = 0;
        int opcion3 = 0;

        Nodo persona;

        Estructura_Arbol arbol = new Estructura_Arbol();

        do {
            opcion = menuPrincipal();
            switch (opcion) {
                case 1:
                    //Mostrar el Arbol n-ario
                    System.out.println("\n----------Mostrando el árbol n-ario:----------");

                    if (arbol.getRaiz() != null) {
                        arbol.mostrar(arbol.getRaiz());
                    } else {
                        System.out.println("\nEl árbol está vacío.");
                    }
                    break;
                case 2:
                    //Gestión de Personas
                    do {
                        opcion1 = menuSecundario1();
                        switch (opcion1) {
                            case 1:
                                //Insertar una persona
                                String nombre = JOptionPane.showInputDialog("Ingrese el nombre de la persona:");
                                int cedula = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cedula de la persona:"));
                                int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad de la persona:"));

                                if (arbol.getRaiz() == null) {
                                    arbol.insertarNodoArbol(nombre, cedula, edad);
                                } else {
                                    int cedulaPadre = Integer.parseInt(
                                            JOptionPane.showInputDialog("Ingrese la cedula del padre:"));
                                    arbol.insertarNodoArbol(nombre, cedula, edad, cedulaPadre);
                                }
                                break;
                            case 2:
                                //Eliminar una persona (apartir de su cedula)
                                //int cedulaEliminar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona a eliminar:"));
                                //arbol.eliminarNodoArbol(cedulaEliminar);
                                break;
                            case 3:
                                //Actualizar una persona
                                int cedulaActualizar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona a actualizar:"));
                                String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre de la persona:");
                                int nuevaCedula = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la nueva cedula de la persona:"));
                                int nuevaEdad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la nueva edad de la persona:"));
                                arbol.actualizarNodoArbol(cedulaActualizar, nuevoNombre, nuevaCedula, nuevaEdad);
                                break;
                            case 4:
                                //Salir
                                System.out.println("\nSaliendo del menú de gestión de personas...");
                                break;
                            default:
                                System.out.println("Opcion no valida. Ingrese una opcion del 1 al 4.");
                        }
                    } while (opcion1 != 4);
                    break;
                case 3:
                    //Consultas de Relaciones Familiares
                    do {
                        opcion2 = menuSecundario2();
                        switch (opcion2) {
                            case 1:
                                //Mostrar el padre de una persona (apartir de su cedula)
                                if (arbol.getRaiz() == null) {
                                    System.out.println("El árbol está vacío.");
                                } else {
                                    int cedulaConsulta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona para mostrar su padre:"));
                                    persona = arbol.buscarPersona(arbol.getRaiz(), cedulaConsulta);
                                    if (persona == null) {
                                        System.out.println("\nNo se encontró a la persona con cédula " + cedulaConsulta + ".");
                                    } else {
                                        //Se guarda el nodo padre en una variable para mostrar su información
                                        Nodo padre = arbol.mostrarPadre(arbol.getRaiz(), cedulaConsulta, arbol.getRaiz());

                                        if(padre == null) {
                                            System.out.println("\nLa persona con cédula " + cedulaConsulta + " no tiene padre registrado en el árbol.");
                                        } else {
                                            System.out.println("\nEl padre de la persona con cédula " + cedulaConsulta + " es:");
                                            System.out.println("Nombre: " + padre.getNombre());
                                            System.out.println("Cédula: " + padre.getCedula());
                                            System.out.println("Edad: " + padre.getEdad());
                                        }
                                    }
                                }
                                break;
                            case 2:
                                //Mostrar los hijos de una persona (apartir de su cedula)
                                if (arbol.getRaiz() == null) {
                                    System.out.println("El árbol está vacío.");
                                } else {
                                    int cedulaConsulta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona para mostrar sus hijos:"));
                                    persona = arbol.buscarPersona(arbol.getRaiz(), cedulaConsulta);
                                    if (persona == null) {
                                        System.out.println("\nNo se encontró a la persona con cédula " + cedulaConsulta + ".");
                                    } else {
                                        //Se llama el metodo mostrarHijos para mostrar la información de los hijos de la persona consultada
                                        System.out.println("\nLos hijos de la persona con cédula " + cedulaConsulta);
                                        arbol.mostrarHijos(arbol.getRaiz(), cedulaConsulta);
                                    }
                                }
                                break;
                            case 3:
                                //Mostrar los hermanos de una persona (apartir de su cedula)
                                if (arbol.getRaiz() == null) {
                                    System.out.println("El árbol está vacío.");
                                } else {
                                    int cedulaConsulta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona para mostrar sus hrmanos:"));
                                    persona = arbol.buscarPersona(arbol.getRaiz(), cedulaConsulta);
                                    if (persona == null) {
                                        System.out.println("\nNo se encontró a la persona con cédula " + cedulaConsulta + ".");
                                    } else {
                                        //Mostrar hermanos
                                        Nodo padre = arbol.mostrarPadre(arbol.getRaiz(), cedulaConsulta, arbol.getRaiz());

                                        if (padre == null) {
                                            System.out.println("\nLa persona con cédula " + cedulaConsulta + " es la raíz y no tiene hermanos.");
                                        } else {
                                            int nivelCedula = arbol.mostrarNivel(arbol.getRaiz(), cedulaConsulta, 0);
                                            int nivelPadre = arbol.mostrarNivel(arbol.getRaiz(), padre.getCedula(), 0);
                                            System.out.println("\nLos hermanos de la persona con cédula " + cedulaConsulta + " son:");
                                            arbol.mostrarHermanos(arbol.getRaiz(), nivelCedula, nivelPadre, cedulaConsulta, padre);
                                        }
                                        System.out.println();
                                    }
                                }
                                break;
                            case 4:
                                //Mostrar los ancestros de una persona (apartir de su cedula)
                                int cedulaConsulta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona para mostrar sus ancestros:"));
                                arbol.mostrarAncestros(arbol.getRaiz(), cedulaConsulta);
                                break;
                            case 5:
                                //Mostrar los descendientes de una persona (apartir de su cedula)
                                int cedulaConsultada = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula de la persona para mostrar sus descendientes:"));
                                arbol.mostrarDescendientes(arbol.getRaiz(), cedulaConsultada);
                                break;
                            case 6:
                                //Salir
                                System.out.println("\nSaliendo del menú de consultas de relaciones familiares...");
                                break;
                            default:
                                System.out.println("Opcion no valida. Ingrese una opcion del 1 al 6.");
                        }
                    } while (opcion2 != 6);
                    break;
                case 4:
                    //Consultas sobre la Estructura del Arbol
                    do{
                        opcion3 = menuSecundario3();
                        switch (opcion3) {
                            case 1:
                                //Mostrar Nodo con mayor numero de hijos (Mayor Grado)

                                break;
                            case 2:
                                //Mostrar Nodo con Mayor Nivel (Mayor Profundidad)
                                break;
                            case 3:
                                //Altura del arbol
                                break;
                            case 4:
                                //Nivel de una persona (apartir de su cedula)
                                break;
                            case 5:
                                //Registros por Nivel (apartir del nivel)
                                break;
                            case 6:
                                //Salir
                                System.out.println("\nSaliendo del menú de consultas sobre la estructura del árbol...");
                                break;
                            default:
                                System.out.println("Opcion no valida. Ingrese una opcion del 1 al 6.");
                        }
                    } while (opcion3 != 6);


                    break;
                case 5:
                    //Eliminacion de todos los nodos de un nivel (apartir del nivel) -------------------------------------
                case 6:
                    System.out.println("\nSaliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida. Ingrese una opcion del menu principal.");
            }
        } while (opcion != 6);
    }

    public static int menuPrincipal(){
        int opcion = Integer.parseInt(JOptionPane.showInputDialog("""
                        -----------------------MENU PRINCIPAL-----------------------
                        1. Mostrar el Arbol n-ario
                        2. Gestión de Personas
                        3. Consultas de Relaciones Familiares
                        4. Consultas sobre la Estructura del Arbol
                        5. Eliminacion todos los nodos de un nivel (apartir del nivel)
                        6.  Salir"""));
        return opcion;
    }

    public static int menuSecundario1(){
        int opcion1 = Integer.parseInt(JOptionPane.showInputDialog("""
                        ------------------Gestión de Personas------------------
                        1. Insertar una persona
                        2. Eliminar una persona (apartir de su cedula)
                        3. Actualizar una persona
                        4.Salir"""));
        return opcion1;
    }

    public static int menuSecundario2() {
        int opcion2 = Integer.parseInt(JOptionPane.showInputDialog("""
                ------------------Consultas de Relaciones Familiares------------------
                 1. Mostrar el padre de una persona (apartir de su cedula)
                 2. Mostrar los hijos de una persona (apartir de su cedula)
                 3. Mostrar los hermanos de una persona (apartir de su cedula)
                 4. Mostrar los ancestros de una persona (apartir de su cedula)
                 5. Mostrar los descendientes de una persona (apartir de su cedula)
                 6.Salir"""));
        return opcion2;
    }

    public static int menuSecundario3(){
        int opcion3 = Integer.parseInt(JOptionPane.showInputDialog("""
                        ------------------Consultas sobre la Estrucuta del Arbol------------------
                        1. Mostrar Nodo con mayor numero de hijos (Mayor Grado)
                        2. Mostrar Nodo con Mayor Nivel (Mayor Profundidad)
                        3. Altura del Arbol
                        4. Nivel de una persona (apartir de su cedula)
                        5. Registros por Nivel (apartir del nivel)
                        6.Salir"""));
        return opcion3;
    }

}
