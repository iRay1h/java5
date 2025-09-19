import java.util.Scanner;

public class arreglo {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de numeros");
        int n = scanner.nextInt();

        int numeros[] = new int [n];

        for (int i = 0; i < n; i++) {
            
            System.out.print("Numero " + (i+1) + ": ");

            numeros[i] = scanner.nextInt();

            
        }

        int[] arreglo = new int[n];


        int tamaño = 0;

        for (int i = 0; i < n; i++) {

            boolean repetido = false;

            for (int j = 0; j < tamaño; j++) {

                if(numeros[i] == arreglo[j]){

                    repetido = true;
                    break;

                }
                
            }

            if (!repetido) {

                arreglo[tamaño] = numeros[i];

                tamaño++;
                
            }
            
        }

        System.out.print("Arreglo sin duplicados: ");
        for (int i = 0; i < tamaño; i++) {

            System.out.print(arreglo[i] + " ");
            
        }
        
    }

}
