/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

import java.util.Scanner;
import java.util.Locale;
/**
 *
 * @author SALASC
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        String nombre;
        double saldoInicial;
        double saldo;
        double monto;
        int opcion;
        int consultasSaldo = 0;
        int numDepositos = 0;    
        int numRetiros = 0;      
        double totalDepositado = 0;     
        double totalRetirado = 0;       
        String reporte = "REPORTE DE OPERACIONES BANCARIAS\n";
        
        System.out.print("Ingrese el nombre del cliente: ");
        nombre = entrada.nextLine();

        System.out.print("Ingrese el saldo inicial: ");
        saldoInicial = entrada.nextDouble();
        saldo = saldoInicial;
        
        reporte = String.format("%s\nCliente: %s\nSaldo inicial: $%.2f\n",
                reporte, nombre, saldoInicial);
        
        do {
            System.out.println("\nOPERACIONES BANCARIAS\n\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n\n"
                    + "Seleccione una opción:");
            opcion = entrada.nextInt();
            
            switch (opcion){
                case 1:
                    System.out.printf("Saldo disponible: $%.2f\n", saldo);
                    consultasSaldo = consultasSaldo + 1;
                    break;

                case 2:
                    System.out.print("Ingrese el monto a depositar: ");
                    monto = entrada.nextDouble();
                    if (monto <= 0) {
                        System.out.println("El monto debe ser mayor que 0.");
                    } else {
                        saldo = saldo + monto;
                        numDepositos = numDepositos + 1;
                        totalDepositado = totalDepositado + monto;
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el monto a retirar: ");
                    monto = entrada.nextDouble();
                    if (monto <= 0 || monto > saldo) {
                        System.out.println("El monto debe ser mayor que 0"
                                + " y menor que el saldo actual.");
                    } else {
                        saldo = saldo - monto;
                        numRetiros = numRetiros + 1;
                        totalRetirado = totalRetirado + monto;
                    }
                    break;

                case 4:
                    System.out.println("\nFinalizando...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 4);
        
        reporte = String.format("%s\nResumen de operaciones:\n\n"
                + "Número de consultas de saldo: %d\n"
                + "Número de depósitos: %d\n"
                + "Número de retiros: %d\n"
                + "Total depositado: $%.2f\n"
                + "Total retirado: $%.2f\n"
                + "Saldo final: $%.2f\n",
                reporte, consultasSaldo, numDepositos, numRetiros,
                totalDepositado, totalRetirado, saldo);
        
        System.out.printf("%s", reporte);
    }
    
}
