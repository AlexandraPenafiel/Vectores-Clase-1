
package ec.edu.espoch.classunojava;

import java.util.Scanner;

public class ClassUnoJava {

    public static void main(String[] args) {
    Scanner entrada = new Scanner (System.in);
    int [] ventas=new int[7];
    int ValorTotal=0;
    int ValorMaximo=0;
    int PromedioSuperiorDeVentas=0;
        System.out.println("Ingresa los valores de venta");
        for (int i = 0; i < ventas.length; i++) {
            ventas[i]=entrada.nextInt();   
            ValorTotal=ValorTotal+ventas[i];
        }
        PromedioSuperiorDeVentas= (ValorTotal/ventas.length);
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("venta"+ i + ":"+ventas[i]);  
        }
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("venta"+ i + ":"+ventas[i]);  
            if (ventas [i] > ValorMaximo) {
                ValorMaximo=ventas[i];      
            }
        }
        System.out.println("Valor Total:"+ValorTotal);
        System.out.println("Promedio de Ventas:"+ValorTotal/ventas.length);
        System.out.println("Valor Maximo de Ventas:"+ValorMaximo);
        System.out.println("Nª de Dia con Superior Promedio:"+PromedioSuperiorDeVentas);
    }
}
