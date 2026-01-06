import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int numero;
        int suma = 0;
        List<Integer> numeros = new ArrayList<>();

        boolean bandera = true;
        while (bandera){
            System.out.println("Ingresa un numero: ");
            numero = num.nextInt();
            if(numero == 0){
                System.out.println("Numero ingresado: " + numero);
                break;
            }

            for(int i = 0; i < numeros.size(); i++){
                System.out.println(numeros.get(i) + "");
            }
            System.out.println("Numero ingresado: " + numero);
            suma = suma + numero;
        }
        System.out.println("Numero ingresado es correcto, la suma es: " + suma);
    }
}