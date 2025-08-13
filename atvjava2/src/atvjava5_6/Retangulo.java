package atvjava5_6;
/**
 *
 * @author Admin
 */

public class Retangulo {

    //atributos
        double base;
        double altura;
        
        
    //métodos
    public void areaRetangulo(){
        double area;
        area = base * altura;
        System.out.println("Area: " + area);
    }
    public void perimetroRetangulo(){
        double perimetro;
        perimetro = (2 * base) + (2 * altura);
        System.out.println("Perimetro: " + perimetro);
    }
    
}