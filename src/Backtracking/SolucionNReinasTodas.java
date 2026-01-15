package Backtracking;

public class SolucionNReinasTodas {
    static final int N = 8; // Tamaño del tablero
    static int contadorSoluciones = 0;

    public static void main(String[] args) {
        int[][] tablero = new int[N][N];
        
        System.out.println("Buscando todas las soluciones para N = " + N + "...");
        resolverNReinasTodas(tablero, 0);
        System.out.println("\nTotal de soluciones encontradas: " + contadorSoluciones);
    }

    /*
     * Método que encuentra TODAS las soluciones
     */
    static void resolverNReinasTodas(int[][] tablero, int col) {
        // CASO BASE: Si todas las reinas están colocadas
        if (col >= N) {
            contadorSoluciones++;
            System.out.println("\nSolución #" + contadorSoluciones + ":");
            imprimirSolucion(tablero);
            return;
        }

        // PASO RECURSIVO
        for (int i = 0; i < N; i++) {
            // Comprobar si es seguro colocar una reina
            if (esSeguro(tablero, i, col)) {
                // Colocar la reina
                tablero[i][col] = 1;

                // Llamada recursiva para la siguiente columna
                resolverNReinasTodas(tablero, col + 1);

                // BACKTRACK: Deshacer el movimiento para probar otras posibilidades
                tablero[i][col] = 0;
            }
        }
    }

    /*
     * Método de verificación de seguridad (igual que antes)
     */
    static boolean esSeguro(int[][] tablero, int fila, int col) {
        // Verificar la fila hacia la izquierda
        for (int i = 0; i < col; i++) {
            if (tablero[fila][i] == 1) {
                return false;
            }
        }

        // Verificar la diagonal superior izquierda
        for (int i = fila, j = col; i >= 0 && j >= 0; i--, j--) {
            if (tablero[i][j] == 1) {
                return false;
            }
        }

        // Verificar la diagonal inferior izquierda
        for (int i = fila, j = col; j >= 0 && i < N; i++, j--) {
            if (tablero[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    /*
     * Método para imprimir la solución
     */
    static void imprimirSolucion(int[][] tablero) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(" " + (tablero[i][j] == 1 ? "Q" : ".") + " ");
            }
            System.out.println();
        }
    }
}
