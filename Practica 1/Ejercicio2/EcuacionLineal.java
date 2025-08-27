package Ejercicio2;

/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class EcuacionLineal {
    private double a;
    private double b;
    private double c;
    
    public EcuacionLineal(double x, double y, double z)
    {
        this.a = x;
        this.b = y;
        this.c = z;
    }
    public double getDiscriminante()
    {
        return Math.sqrt(b * b - 4 * a * c);
    }
    public double getRaiz1()
    {
        return (-b + getDiscriminante()) / 2 * a;
    }
    public double getRaiz2()
    {
        return (-b - getDiscriminante()) / 2 * a;
    }
    public String toString()
    {
        if(getDiscriminante() > 0)
            return "La ecuacion tiene dos raices " + String.format("%.6f",getRaiz1()) + " y " + String.format("%.5f",getRaiz2());
        else if(getDiscriminante() == 0)
            return "Le ecuacion tiene una raiz " + String.format("%.0f",getRaiz1());
        else
            return "La ecuacion no tiene raices reales";
    }
}
