package atvjava3_4;

/**
 *
 * @author Admin
 */
public class MainConta{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // cliente 1
        Conta c1 = new Conta();
        c1.cliente = "João";
        c1.saldo = 0.00;
        c1.saque(50.00);
        c1.deposito(100.00);
        c1.exibirInfoAtv4();
        
        
        
    }
    
}