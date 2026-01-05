package teoria;
import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int [][] matriz =  new int[5][5];

        //estrutura de repetição que irá preencher os espaços do Array
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("insira o número na linha " + i + " e na coluna " + j);
                matriz [i][j] = scanner.nextInt();
            }
        }

        //estrutura que irá percorrer pelo Array
        System.out.println("=========== MATRIZ 3X3 ===========");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + "\t");
                }
            System.out.println();
            }
        }
    }
