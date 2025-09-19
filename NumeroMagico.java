import java.util.Scanner;

public class NumeroMagico {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero para verificar si es magico: ");
        int num = scanner.nextInt();
        boolean variosDigitos=true;

        while (variosDigitos) {
            
            int suma = 0;
            while (num !=0) {

                int digito = num %10;
                suma+=digito;
                num = num/10;
                
            } 

            num = suma;
            if (num<10) {

                variosDigitos = false; 
                
            }

            
            
        }
        
        if (num == 1) {

            System.out.print("El numero es magico");
            
        }

        else{

            System.out.print("El numero no es magico");
        }
        scanner.close();

}
}
