package atvjava5_6;
/**
 *
 * @author Admin
 */

public class Circulo {

    //atributos
        double raio;
        
        
    //métodos
    public void areaCirculo(){
        double potencia;
        double area;
        potencia = Math.pow(raio, 2);
        area = potencia * 3.1415926535898;
        System.out.println("Area: " + area);
    }
    public void perimetroCirculo(){
        double perimetro;
        perimetro = 2 * raio * 3.1415926535898;
        System.out.println("Perimetro: " + perimetro);
    }
    
}
