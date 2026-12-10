/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;
import java.util.Locale;
/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String resultado = ""; 
        double fahrenheit = 20;
        double celsius;

        for (int i = 0; i <= 20; i++) {
            celsius = (fahrenheit - 32) * 5 / 9;

            resultado = resultado + String.format(Locale.forLanguageTag("es-EC"),
                    "Operación(%d) Fahrenheit: %.2f ===> Celcius: %.2f\n",
                    i, fahrenheit, celsius);

            fahrenheit = fahrenheit + 4;
        }

        System.out.print(resultado);  

    }

}
        
