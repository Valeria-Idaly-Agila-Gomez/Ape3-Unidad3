import java.util.Scanner;
public class Ape3Unidad3 {
public static void main(String[] args) {
    int[][] matrizA = new int[2][3];
    int[][] matrizB = new int[2][3];
    int[][] resultado;

    completarMatrices(matrizA, matrizB);

    resultado = suma(matrizA, matrizB);
    System.out.println("Resultado de la suma:");
    mostrarResultado(resultado);

    resultado = resta(matrizA, matrizB);
    System.out.println("Resultado de la resta:");
    mostrarResultado(resultado);

    resultado = multiplicacion(matrizA, matrizB);
    System.out.println("Resultado de la multiplicación:");
    mostrarResultado(resultado);
}
 public static void completarMatrices(int[][] matrizA, int[][] matrizB){
    Scanner sc =new Scanner(System.in);
    System.out.println("Ingrese los valores de la matriz 1:");
    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            System.out.print("A[" + i + "][" + j + "]: ");
            matrizA[i][j] = sc.nextInt();
        }
    }
    System.out.println("Ingrese los valores de la matriz 2:");
    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            System.out.print("B[" + i + "][" + j + "]: ");
            matrizB[i][j] = sc.nextInt();
        }
    }

 }
public static int[][] suma(int[][] A, int[][] B) {
    int[][] C = new int[2][3];

    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            C[i][j] = A[i][j] + B[i][j];
        }
    }
    return C;
}

public static int[][] resta(int[][] A, int[][] B) {
    int[][] C = new int[2][3];

    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            C[i][j] = A[i][j] - B[i][j];
        }
    }
    return C;
}

public static int[][] multiplicacion(int[][] A, int[][] B) {
    int[][] C = new int[2][3];

    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            C[i][j] = A[i][j] * B[i][j];
        }
    }
    return C;
}

public static void mostrarResultado(int[][] matriz) {
    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            System.out.print(matriz[i][j] + " ");
        }
        System.out.println();
    }
}
}