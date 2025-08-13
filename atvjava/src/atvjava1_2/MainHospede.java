package atvjava1_2;
/**
 *
 * @author Admin
 */
public class MainHospede {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // hospede 1
        Hospede h1 = new Hospede();
        h1.nome = "João";
        h1.diasEstadia = 12;
        h1.registraDiaria();
        h1.exibirInfoAtv2();
        
    }
    
}
