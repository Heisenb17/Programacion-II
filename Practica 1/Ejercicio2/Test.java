package Ejercicio2;


import Ejercicio2.EcuacionLineal;

/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        EcuacionLineal e1 = new EcuacionLineal(1.0, 3, 1);
        System.out.println(e1);
        EcuacionLineal e2 = new EcuacionLineal(1, 2.0, 1);
        System.out.println(e2);
        EcuacionLineal e3 = new EcuacionLineal(1, 2, 3);
        System.out.println(e3);
        
    }

}
