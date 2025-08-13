package atvjava3_4;
/**
 *
 * @author Admin
 */

public class Conta {

    //atributos
        String cliente;
        double saldo;
        
    //métodos
    public void saque(double valor){
        saldo -= valor;
    }
    public void deposito(double valor){
        saldo += valor;
    }
    public void transferencia(double valor){
        saldo = valor;
    }
    public void exibirInfoAtv4(){
        
        System.out.println("-------------------- Sistema de Banco --------------------");
        System.out.println("Cliente: " + cliente);
        System.out.println("Saldo: " + saldo);
        System.out.println("-----------------------------------------------------------");
    }
}