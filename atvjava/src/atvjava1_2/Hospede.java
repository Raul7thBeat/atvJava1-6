/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atvjava1_2;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Hospede {
     //atributos
        String nome;
        int diasEstadia;
        double totalEstadia;
        
    //métodos
    public void registraDiaria(){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("A estadia foi em um quarto comum, uma suite, ou a suite presidencial?");
        String quarto = Scanner.nextLine();
            double valor = 0;
                switch (quarto){
                case "comum" -> valor=50.00;
                case "suite" -> valor=80.00;
                case "presidencial" -> valor=130.00;
                default -> System.out.println("Esse valor não corresponde a nenhuma das opções. As opções são 'comum', 'suite', ou 'presidencial'. Tente novamente.");
                }
            totalEstadia = diasEstadia * valor;
    }
    public void exibirInfoAtv2(){
        
        System.out.println("-------------------- Sistema de Gerenciamento de Reservas --------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Dias desde o Check-In: " + diasEstadia);
        System.out.println("Preço da estadia: " + totalEstadia);
        System.out.println("------------------------------------------------------------------------");
}
}