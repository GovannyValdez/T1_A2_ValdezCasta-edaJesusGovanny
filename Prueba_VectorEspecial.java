
/*
 * Ejemplo TDA 1: Vector especial mutable
 * 
 * 
 * 1)Crear el vector 
 * 2)LLenarlo
 * 3)Agregar elemento al inicio 
 * 4)Agregar elemento al final
 * 5)Eliminar elemento del final
 * 
 * 
 */

import java.util.Scanner;

class VectorEspecial {

    private byte vector[];

    
    public VectorEspecial(int tam) {
        vector = new byte[tam];

        
        vector[0] = 8;
        vector[1] = 5;
        vector[2] = 9;
        vector[3] = 1;
    }

    
    public byte obtenerInicial() {
        return vector[0];
    }

    
    public byte obtenerFinal() {
        return vector[vector.length - 1];
    }

    
    public void agregarElementoFinal(byte dato) {
        byte[] nuevoVector = new byte[vector.length + 1];
        for (int i = 0; i < vector.length; i++) {
            nuevoVector[i] = vector[i]; // copiasao del arreglo
        }
        nuevoVector[nuevoVector.length - 1] = dato; // agregamos el nuevo dato al final
        vector = nuevoVector; // remplazamos el vector original
    }

    
    public int obtenerPosicionInicial() {
        return 0;
    }

    
    public int obtenerPosicionFinal() {
        return vector.length - 1;
    }

    
    public int obtenerCantidadElementos() {
        return vector.length;
    }

    
    public void mostrarTodosElementos() {
        System.out.print("Elementos: ");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + " ");
        }
        System.out.println();
    }

   
    public void insertarEnPosicion(int pos, byte dato) {
        if (pos >= 0 && pos <= vector.length) {
            byte[] nuevoVector = new byte[vector.length + 1];
            for (int i = 0; i < pos; i++) {
                nuevoVector[i] = vector[i]; // copiamos hasta la posicon deseada
            }
            nuevoVector[pos] = dato; // metemos el dato
            for (int i = pos; i < vector.length; i++) {
                nuevoVector[i + 1] = vector[i]; // movemos los elemen
            }
            vector = nuevoVector;
        } else {
            System.out.println("Posición inválida.");
        }
    }

    
    public void insertarAlInicio(byte dato) {
        insertarEnPosicion(0, dato);
    }

    
    public void eliminarEnPosicion(int pos) {
        if (pos >= 0 && pos < vector.length) {
            byte[] nuevoVector = new byte[vector.length - 1];
            for (int i = 0; i < pos; i++) {
                nuevoVector[i] = vector[i];
            }
            for (int i = pos + 1; i < vector.length; i++) {
                nuevoVector[i - 1] = vector[i];
            }
            vector = nuevoVector;
        } else {
            System.out.println("Posición inválida.");
        }
    }

    
    public void eliminarInicio() {
        eliminarEnPosicion(0);
    }

   
    public void eliminarFinal() {
        eliminarEnPosicion(vector.length - 1);
    }

   
    public void invertirArreglo() {
        for (int i = 0; i < vector.length / 2; i++) {
            byte temp = vector[i];
            vector[i] = vector[vector.length - 1 - i];
            vector[vector.length - 1 - i] = temp;
        }
    }

    
    public int buscarElemento(byte dato) {
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] == dato) {
                return i; // devuelve la posición donde se encuentra
            }
        }
        return -1; // si no lo encuentra :(
    }
}

public class Prueba_VectorEspecial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        VectorEspecial v1 = new VectorEspecial(4);

        int opcion;
        do {
            System.out.println("\n--- MENÚ ESPECIAL ---");
            System.out.println("1. Mostrar todos los elementos");
            System.out.println("2. Obtener elemento inicial");
            System.out.println("3. Obtener elemento final");
            System.out.println("4. Insertar al final");
            System.out.println("5. Insertar al inicio");
            System.out.println("6. Insertar en posición específica");
            System.out.println("7. Eliminar inicio");
            System.out.println("8. Eliminar final");
            System.out.println("9. Eliminar en posición específica");
            System.out.println("10. Invertir vector");
            System.out.println("11. Buscar elemento");
            System.out.println("12. Salir");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    v1.mostrarTodosElementos();
                    break;
                case 2:
                    System.out.println("Elemento inicial: " + v1.obtenerInicial());
                    break;
                case 3:
                    System.out.println("Elemento final: " + v1.obtenerFinal());
                    break;
                case 4:
                    System.out.print("Dato a insertar al final: ");
                    byte datoFinal = sc.nextByte();
                    v1.agregarElementoFinal(datoFinal);
                    break;
                case 5:
                    System.out.print("Dato a insertar al inicio: ");
                    byte datoInicio = sc.nextByte();
                    v1.insertarAlInicio(datoInicio);
                    break;
                case 6:
                    System.out.print("Posición donde insertar: ");
                    int pos = sc.nextInt();
                    System.out.print("Dato a insertar: ");
                    byte datoPos = sc.nextByte();
                    v1.insertarEnPosicion(pos, datoPos);
                    break;
                case 7:
                    v1.eliminarInicio();
                    break;
                case 8:
                    v1.eliminarFinal();
                    break;
                case 9:
                    System.out.print("Posición a eliminar: ");
                    int posEliminar = sc.nextInt();
                    v1.eliminarEnPosicion(posEliminar);
                    break;
                case 10:
                    v1.invertirArreglo();
                    System.out.println("Vector invertido.");
                    break;
                case 11:
                    System.out.print("Dato a buscar: ");
                    byte buscar = sc.nextByte();
                    int encontrado = v1.buscarElemento(buscar);
                    if (encontrado != -1) {
                        System.out.println("Elemento encontrado en posición: " + encontrado);
                    } else {
                        System.out.println("Elemento no encontrado.");
                    }
                    break;
                case 12:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 12);

        
    }
}
