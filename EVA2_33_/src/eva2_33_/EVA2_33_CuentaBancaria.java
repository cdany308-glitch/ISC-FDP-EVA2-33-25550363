/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva2_33_;

/**
 *
 * @author acer
 */
import java.util.Scanner;

public class EVA2_33_CuentaBancaria {
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int saldo = 1000000;  // saldo inicial
        int retiro;

        System.out.println("Tu saldo inicial es: $" + saldo);

        while (saldo > 0) {
            System.out.print("¿Cuánto deseas retirar?: ");
            retiro = captu.nextInt();

            saldo = saldo - retiro;

            if (saldo > 0) {
                System.out.println("Retiro exitoso. Tu saldo actual es: $" + saldo);
            } else if (saldo == 0) {
                System.out.println("Tu cuenta se ha quedado sin saldo.");
            } else {
                System.out.println("Tu cuenta ha quedado en números negativos. Saldo actual: $" + saldo);
            }
        }

        captu.close();
    }
}
    

