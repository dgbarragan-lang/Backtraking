package Backtracking;

public class SolucionNReinas {
    static final int N = 8; // Tamaño del tablero

    public static void main(String[] args) {
        int[][] tablero = new int[N][N];

        if (resolverNReinas(tablero, 0)) {
            System.out.println("¡Solución encontrada para N = " + N + "!");
            imprimirSolucion(tablero);
        } else {
            System.out.println("No se encontró una solución.");
        }
    }

    /*
     * Método que utiliza backtracking para resolver el problema de las N-Reinas
     */
    static boolean resolverNReinas(int[][] tablero, int col) {
        boolean exito = false; // Bandera de estado

        // CASO BASE: Si todas las reinas están colocadas
        if (col >= N) {
            exito = true;
        } else {
            // PASO RECURSIVO
            int i = 0;
            // Iteramos mientras haya filas y NO hayamos encontrado el éxito aún
            while (i < N && !exito) {
                // Comprobar si es seguro colocar una reina
                if (esSeguro(tablero, i, col)) {
                    // 1. Colocar la reina
                    tablero[i][col] = 1;

                    // 2. Llamada recursiva: actualizamos 'exito' con el resultado
                    exito = resolverNReinas(tablero, col + 1);

                    // 3. BACKTRACK: Si la llamada recursiva devolvió false, deshacemos el movimiento
                    if (!exito) {
                        tablero[i][col] = 0;
                    }
                }
                i++;
            }
        }
        return exito;
    }

    /*
     * Método de verificación de seguridad
     */
    static boolean esSeguro(int[][] tablero, int fila, int col) {
        boolean esSegura = true; // Asumimos que es segura hasta demostrar lo contrario
        int i, j;

        // 1. Verificar la fila hacia la izquierda
        for (i = 0; i < col && esSegura; i++) {
            if (tablero[fila][i] == 1) {
                esSegura = false;
            }
        }

        // 2. Verificar la diagonal superior izquierda
        for (i = fila, j = col; i >= 0 && j >= 0 && esSegura; i--, j--) {
            if (tablero[i][j] == 1) {
                esSegura = false;
            }
        }

        // 3. Verificar la diagonal inferior izquierda
        for (i = fila, j = col; j >= 0 && i < N && esSegura; i++, j--) {
            if (tablero[i][j] == 1) {
                esSegura = false;
            }
        }

        return esSegura;
    }

    /*
     * Método para imprimir la solución en consola
     */
    static void imprimirSolucion(int[][] tablero) {
        System.out.println("\nSolución para " + N + "-Reinas:");
        System.out.println("=".repeat(N * 3));
        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(" " + (tablero[i][j] == 1 ? "Q" : ".") + " ");
            }
            System.out.println();
        }
        System.out.println("=".repeat(N * 3));
    }
}
