/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atvjava5_6;

/**
 *
 * @author Admin
 */
public class MainCarro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // carro 1
        Carro c1 = new Carro();
        c1.modelo = "lorem ipsum";
        c1.aluguelDia = 150.00;
        c1.precoTotal(255);
        c1.exibirInfoAtv5();
    }
}
