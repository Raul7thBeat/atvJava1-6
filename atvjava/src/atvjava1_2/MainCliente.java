/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atvjava1_2;

/**
 *
 * @author Admin
 */
public class MainCliente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // cliente 1
        Cliente c1 = new Cliente();
        c1.nome = "João";
        c1.telefone = 1147495863;
        c1.email = "joao.vision@etec.sp.gov.br";
        c1.registraCompras(150.00);
        c1.registraCompras(200.00);
        c1.exibirInfoAtv1();
        
        
    }
    
}
