import java.util.Scanner;

public class Promedio {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner (System.in);

        System.out.println("Ingrese la cantidad de estudiantes: ");
        int nEstudiantes = scanner.nextInt();

        int[] notas = new int[nEstudiantes];

        for (int i = 0; i < nEstudiantes; i++) {
            
            System.out.println("Ingrese la nota numero " + (i+1) + ": ");
            notas[i] = scanner.nextInt();

        }

         int suma = 0;
        int mayor = notas[0];
        int menor = notas[0];

        for (int i = 0; i < nEstudiantes; i++) {

            suma += notas[i];
            if (notas[i]> mayor){
                mayor =notas [i];
            }

            if (notas[i] < menor) {

                menor = notas[i];
                
            }
            
        }

        double promedio = (double) suma / nEstudiantes;


        System.out.println("Promedio: "+ promedio);
        System.out.println("Nota mas alta "+ mayor);
        System.out.println("Nota mas baja: " + menor);


        
        scanner.close();
    }

}
