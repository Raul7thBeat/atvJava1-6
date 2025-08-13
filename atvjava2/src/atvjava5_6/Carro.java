package atvjava5_6;
/**
 *
 * @author Admin
 */

public class Carro {

    //atributos
        String modelo;
        double aluguelDia;
        double aluguelTotal;
        
    //métodos
    public void precoTotal(double dias){
        aluguelTotal = aluguelDia * dias;
    }
    public void exibirInfoAtv5(){
        
        System.out.println("-------------------- Sistema de Locação de Carros --------------------");
        System.out.println("Modelo: " + modelo);
        System.out.println("Aluguel por dia: " + aluguelDia);
        System.out.println("Aluguel total: " + aluguelTotal);
        System.out.println("----------------------------------------------------------------------");
    }
}