/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atvjava1_2;
/**
 *
 * @author Admin
 */

public class Cliente {

    //atributos
        String nome;
        String email;
        int telefone;
        double totalcompras;
        
    //métodos
    public void registraCompras(double valor){
        totalcompras += valor;
    }
    public void exibirInfoAtv1(){
        
        System.out.println("-------------------- Sistema de Cadastro de Cliente --------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("Total de compras: " + totalcompras);
        System.out.println("------------------------------------------------------------------------");
    }
}


    

