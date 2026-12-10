/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

/**
 *
 * @author SALASC
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int suma1 = 0;
        int suma2 = 0;
        int suma3 = 0;
        int suma4 = 0;
        int num = 0;
        String reporte = "";
        
        for (int i = 30; i >= 10; i--){
            num = i;
            for (int contador = 1; contador <= 4; contador++){
       
                switch (contador){
                    case 1: 
                        suma1 = suma1 + num;
                        break;
                    case 2: 
                        suma2 = suma2 + num;
                        break;
                    case 3: 
                        suma3 = suma3 + num;
                        break;
                    case 4: 
                        suma4 = suma4 + num;
                        break;   
                }
                if (contador == 4){
                    reporte = String.format("%s%d", reporte, num);
                }else{
                   reporte = String.format("%s%d-", reporte, num);
                }
                num = num + i;
            }
        reporte = String.format("%s\n", reporte);
        }
        
        reporte = String.format("%sTotales = %d-%d-%d-%d\n",
                reporte, suma1, suma2, suma3, suma4);
        System.out.printf("%s", reporte);
        
        
        
    }
    
}
