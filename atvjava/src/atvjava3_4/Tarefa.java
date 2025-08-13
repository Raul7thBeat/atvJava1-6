/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atvjava3_4;
import java.util.Scanner;
/**
 *
 * @author Admin
 */

public class Tarefa {

    //atributos
        String nome;
        String desc;
        String dataFim;
        
    //métodos
    
    public void exibirInfoAtv3(){
        
        System.out.println("-------------------- Sistema de Gerenciamento de Tarefas --------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + desc);
        System.out.println("Prazo de conclusão: " + dataFim);
        System.out.println("------------------------------------------------------------------------");
    }
}
