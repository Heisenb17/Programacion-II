/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Ejercicio1;


public class EcuacionLineal {
    private double a, b, c, d, e, f;
    
    public EcuacionLineal(double a, double b, double c, double d, double e, double f)
    {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }
    public boolean tieneSolucion()
    {
        return (a * d - b * c) != 0;
    }
    public double getX()
    {
        return (e * d - b * f) / (a * d - b * c);
    }
    public double getY()
    {
        return (a * f - e * c) / (a * d - b * c);
    }
    public String toString()
    {
        if(tieneSolucion())
            return "x = " + getX() + ", y = " + getY();
        else
            return "La ecuacion no tiene solucion";
    }
}
