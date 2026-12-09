public class MainAlumnos {

    static void main(String[] args) {
        int[][] tablero1 = {
                {2, 2, 3, 4, 5, 6, 7, 8, 9},
                {4, 5, 6, 7, 8, 9, 1, 2, 3},
                {7, 8, 9, 1, 2, 3, 4, 5, 6},

                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},

                {3, 4, 5, 6, 7, 8, 9, 1, 2},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},
                {9, 1, 2, 3, 4, 5, 6, 7, 8}
        };

        int[][] tablero2 = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9},
                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {3, 4, 5, 6, 7, 8, 9, 1, 2},

                {4, 5, 6, 7, 8, 9, 1, 2, 3},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},

                {7, 8, 9, 1, 2, 3, 4, 5, 6},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},
                {9, 1, 2, 3, 4, 5, 6, 7, 8}
        };

        int[][] tablero3 = {
                {5, 2, 3, 4, 5, 6, 7, 8, 9},
                {4, 1, 6, 7, 8, 9, 1, 2, 3},
                {7, 8, 9, 1, 2, 3, 4, 5, 6},

                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},

                {3, 4, 5, 6, 7, 8, 9, 1, 2},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},
                {9, 1, 2, 3, 4, 5, 6, 7, 8}
        };

        int[][] tablero4 = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9},
                {4, 5, 6, 7, 8, 9, 1, 2, 3},
                {7, 8, 9, 1, 2, 3, 4, 5, 6},

                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},

                {3, 4, 5, 6, 7, 8, 9, 1, 2},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},
                {9, 1, 2, 3, 4, 5, 6, 7, 8}
        };

        int[][] tablero5 = {
                {4, 2, 3, 4, 5, 6, 7, 8, 9},
                {1, 5, 6, 7, 8, 9, 1, 2, 3},
                {7, 8, 9, 1, 2, 3, 4, 5, 6},

                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},

                {3, 4, 5, 6, 7, 8, 9, 1, 2},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},
                {9, 1, 2, 3, 4, 5, 6, 7, 8}
        };

        int[][] tablero6 = {
                {2, 1, 3, 4, 5, 6, 7, 8, 9},
                {4, 5, 6, 7, 8, 9, 1, 2, 3},
                {7, 8, 9, 1, 2, 3, 4, 5, 6},

                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},

                {3, 4, 5, 6, 7, 8, 9, 1, 2},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},
                {9, 1, 2, 3, 4, 5, 6, 7, 8}
        };

        int[][] tablero7 = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9},
                {4, 5, 6, 7, 8, 9, 1, 2, 3},
                {7, 8, 9, 1, 2, 3, 4, 5, 6},

                {2, 3, 4, 5, 6, 7, 8, 9, 1},
                {5, 6, 7, 8, 9, 1, 2, 3, 4},
                {8, 9, 1, 2, 3, 4, 5, 6, 7},

                {3, 4, 5, 6, 7, 8, 9, 1, 2},
                {6, 7, 8, 9, 1, 2, 3, 4, 5},
                {9, 1, 2, 3, 4, 5, 6, 7}
        };

        System.out.printf("El tablero 1 %s válido%n", esSolucionValida(tablero1) ? "es" : "no es");
        System.out.printf("El tablero 2 %s válido%n", esSolucionValida(tablero2) ? "es" : "no es");
        System.out.printf("El tablero 3 %s válido%n", esSolucionValida(tablero3) ? "es" : "no es");
        System.out.printf("El tablero 4 %s válido%n", esSolucionValida(tablero4) ? "es" : "no es");
        System.out.printf("El tablero 5 %s válido%n", esSolucionValida(tablero5) ? "es" : "no es");
        System.out.printf("El tablero 6 %s válido%n", esSolucionValida(tablero6) ? "es" : "no es");
        System.out.printf("El tablero 7 %s válido%n", esSolucionValida(tablero7) ? "es" : "no es");

    }

    public static boolean esSolucionValida(int[][] tablero) {
        boolean valido = false;
        boolean matrix = true;
        boolean filas = true;
        boolean columnas = true;
        boolean bloques = true;

        //tablero
        //Tiene que comprobar que toda la matrix sea un 9x9

        matrix = isMatrix(tablero, matrix);

        //Filas
        //Tiene que comprobar que toda la fila de la primera a la última sea distinta

        filas = isFilas(tablero, filas);

        //columnas
        //Tiene que comprobar que en la columna toda sea distinta

        columnas = isColumnas(tablero, columnas);

        /*No funciona bien*/
        //Bloques
        //Tiene que comprobar si dentro de la misma matrix si en cada bloque es diferente
        bloques = isBloques(tablero, bloques);

        if (matrix && filas &&  columnas && bloques) {
            valido = true;
        }

        return valido;
    }
    // Deveria comprovar de 3 x 3 y hacer una busqueda dentro bloque especifico se recorre y sigue hasta el final
    private static boolean isBloques(int[][] tablero, boolean bloques) {
        for (int i = 0; i < tablero.length; i += 3) {
            for (int j = 0; j < tablero[i].length; j += 3) {

                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {
                        for (int m = 0; m < 3; m++) {
                            if (j + l != j + m) {

                                if (tablero[i + k][j + l] == tablero[i + k][j + m]) {
                                    bloques = false;
                                    break;
                                }
                                if (tablero[j + l][i + k] == tablero[j + m][i + k]) {
                                    bloques = false;
                                    break;
                                }
                            }

                        }

                    }
                }


            }
        }
        return bloques;
    }

    //Comprueba las columnas i señala la linea y j señala el numero de la columna mientras que k mira el numero y si se repite en diagonal
    private static boolean isColumnas(int[][] tablero, boolean columnas) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                for (int k = 0; k < tablero.length; k++) {
                    if (j != k) {
                        if (tablero[j][i] == tablero[k][i]) {
                            columnas = false;
                            break;
                        }
                    }
                }
            }
        }
        return columnas;
    }

    //Comprueba las filas i señala la linea y j señala el numero de la columna mientras que k mira el numero y si se repite en horizontal
    private static boolean isFilas(int[][] tablero, boolean filas) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                for (int k = 0; k < tablero.length; k++) {
                    if (j != k) {
                        if (tablero[i][j] == tablero[i][k]) {
                            filas = false;
                            break;
                        }
                    }
                }
            }
        }
        return filas;
    }

    //Comprueba el tamaño de la matrix si es un 9x9
    private static boolean isMatrix(int[][] tablero, boolean matrix) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == 0) {
                    matrix = false;
                    break;
                }
            }
        }
        return matrix;
    }
}
