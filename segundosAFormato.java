import java.util.Scanner;

public class segundosAFormato {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de segundos a convertir: ");
        int segundos = scanner.nextInt();
        int minutos=0;
        int horas=0;


        if (segundos>59) {

            minutos = segundos/60;
            segundos = segundos%60;


            if (minutos>59) {
                
                horas = minutos/60;
                minutos = minutos%60;
            }
            
        }

        System.out.println(horas + ":" + minutos + ":" + segundos);
        scanner.close();

    }

}
