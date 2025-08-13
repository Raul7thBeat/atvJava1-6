package atvjava3_4;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class MainTarefa {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // tarefa 1
        Tarefa t1 = new Tarefa();
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Nome da tarefa:");
        t1.nome = Scanner.nextLine();
        System.out.println("Descrição da tarefa:");
        t1.desc = Scanner.nextLine();
        System.out.println("Prazo de conclusão da tarefa:");
        t1.dataFim = Scanner.nextLine();
        t1.exibirInfoAtv3();
    }
    
}