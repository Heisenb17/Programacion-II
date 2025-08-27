/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Ejercicio3;


public class Estadistica {
    private double x1, x2, x3, x4, x5, x6, x7, x8, x9, x10;
    
    public Estadistica(double a,double b,double c,double d,double e,double f,double g,double h,double i, double j)
    {
        x1 = a;
        x2 = b;
        x3 = c;
        x4 = d;
        x5 = e;
        x6 = f;
        x7 = g;
        x8 = h;
        x9 = i;
        x10 = j;
    }
    public double promedio()
    {
        return (x1+x2+x3+x4+x5+x6+x7+x8+x9+x10) / 10;
    }
    public double desviacion()
    {
        return Math.sqrt(((Math.pow(x1-promedio(), 2))+(Math.pow(x2-promedio(), 2))+(Math.pow(x3-promedio(), 2))
                +(Math.pow(x4-promedio(), 2))+(Math.pow(x5-promedio(), 2))+(Math.pow(x6-promedio(), 2))
                +(Math.pow(x7-promedio(), 2))+(Math.pow(x8-promedio(), 2))+(Math.pow(x9-promedio(), 2))
                +(Math.pow(x10-promedio(), 2)))/9);
    }
    public String toString()
    {
        return "El promedio es " + String.format("%.2f",promedio())+ 
                "\nLa desviacion estandard es " + String.format("%.5f",desviacion());
    }
}
