
package sumadeelementos;
import java.util.Scanner;

public class Sumadeelementos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[]numeros = new int[5];
        int suma = 0;
        
        for(int i = 0; i < numeros.length; i++){
            System.out.print("Ingrese el numero " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
            
            suma += numeros[i];
        }
        
        System.out.print("\nLista de numeros Ingresdaos:");
        for (int num : numeros){
            System.out.print(num + " ");
        }
        System.out.println("\nSuma total de los Elementos: " + suma);
        
        scanner.close();
    }
    
}
