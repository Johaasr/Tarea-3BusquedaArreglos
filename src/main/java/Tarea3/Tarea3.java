
package Tarea3;


public class Tarea3 {

    public static void main(String[] args) {
 // Escribe un programa que incluya una matriz bidimensional
        // (puede ser una matriz pequeña de 3x3) con valores numéricos
        int[][] matriz = {
            {3, 8, 5},
            {6, 7, 8},
            {3, 2, 1}
        };

        // Valor que quiero buscar
        int buscar = 5;

        // Llamo a la función de búsqueda
        int[] pos = buscar(matriz, buscar);

        // Muestro un mensaje que indique si el valorse encontro o no,
        //y muestra su posición en la matriz si se encontro
        // Caso contrario me va a devolver -1 y -1
        if (pos[0] != -1) {
            System.out.println("Valor encontrado en la posicion: fila " + pos[0] + ", columna " + pos[1]);
        } else {
            System.out.println("Valor no encontrado en la matriz.");
        }
    }

    // Función de búsqueda en la matriz
    static int[] buscar(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    return new int[]{i, j}; // Devuelvo fila y columna
                }
            }
        }
        return new int[]{-1, -1}; // Si no lo encuentra
    }
}
    

