
package ut3a307;

import java.util.Scanner;


public class Ut3a307 {
  static final int FILAS= 4;
  static final int COLUMNAS = 4;
  static int matriz[][] = new int[FILAS][COLUMNAS];
  // Matriz estándar.
    static int[][] matrizEstandar = {
    {16, 2, 3, 13},
    {5, 11, 10, 8},
    {9, 7, 6, 12},
    {4, 14, 15, 1}
  };
  // Matriz de Durero.
  static int[][] matrizDurero = {
    {16, 3, 2, 13},
    {5, 10, 11, 8},
    {9, 6, 7, 12},
    {4, 15, 14, 1}
  };
  // Matriz de la Sagrada Familia.
  static int[][] matrizSagradaFamilia = {
    {1, 14, 14, 4},
    {11, 7, 6, 9},
    {8, 10, 10, 5},
    {13, 2, 3, 15}
  };
  
  public static void main(String[] args) {
    // Inicio.
    System.out.println("Matriz mágica.");
    
    // Leer.
    //leerMatriz();
    matriz = matrizEstandar;
    
    // Mostrar.
    mostrarMatriz();
    
    // Comprobar si es mágica.
    System.out.println("");
    System.out.printf("Comprobaciones:\n");
    System.out.printf(" - La primera fila suma %d.\n", sumaFila(0));
    System.out.printf(" - La primera columna suma %d.\n", sumaColumna(0));
    System.out.printf(" - La primera diagonal suma %d.\n", sumaDiagonal(1));
    System.out.printf(" - La segunda diagonal suma %d.\n", sumaDiagonal(2));
    
    System.out.println("");
    if (esMagica()) {
      System.out.println("¡TENEMOS UNA MATRIZ MÁGICA!");
    }
    else {
      System.out.println("Tenemos una matriz del montón.");
    }
  }
  
  public static void leerMatriz() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Introduce los números de una matriz de dimensiones, 4x4, fila a fila:");
    for (int i = 0; i < FILAS; i++) {
      for (int j = 0; j < COLUMNAS; j++) {
        matriz[i][j] = sc.nextInt();
      }
    }    
  }
  
  public static void mostrarMatriz() {
    System.out.println("");
    System.out.println("Has introducido esta matriz: ");
    for (int i = 0; i < FILAS; i++) {
      for (int j = 0; j < COLUMNAS; j++) {
        System.out.printf("%2d ", matriz[i][j]);
      }
      System.out.println("");
    }    
  }
  
  public static int sumaFila(int fila) {
    int suma = 0;
    for (int i = 0; i < COLUMNAS; i++) {
      suma += matriz[fila][i];
    }
    return suma;
  }
  
  public static int sumaColumna(int columna) {
    int suma = 0;
    for (int i = 0; i < FILAS; i++) {
      suma += matriz[i][columna];
    }
    return suma;
  }
  
  public static int sumaDiagonal(int diagonal) {
    int suma = 0;
    if (diagonal == 1) {
      for (int i = 0; i < FILAS; i++) {
        suma += matriz[i][i];
      }
    }
    else if (diagonal == 2) {
      for (int i = 0; i < FILAS; i++) {
        suma += matriz[i][COLUMNAS-1-i];
      }    
    }
    return suma;
  }
  public static boolean esMagica() {
    // Primera suma.
    int suma = sumaFila(0);
    // Comprobar filas.
    int fila = 1;
    do {
      if (sumaFila(fila) != suma) {
        return false;
      }
      fila++;
    } while (fila < FILAS);
    // Comprobar columnas.
    int columna = 0;
    do {
      if (sumaColumna(columna) != suma) {
        return false;
      }
      columna++;
    } while (columna < COLUMNAS);
    // Comprobar diagonales.
    int diagonal = 1;
    do {
      if (sumaDiagonal(diagonal) != suma) {
        return false;
      }
      diagonal++;
    } while (diagonal < 3);
    // Es mágica.
    return true;
  }
}
