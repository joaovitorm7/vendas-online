import frete.*;
import pedido.*;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(200.0);

        // Strategy
        pedido.setFrete(new Sedex());
        System.out.println("Total com Sedex: R$ " + pedido.calcularTotal());

        pedido.setFrete(new RetiradaLoja());
        System.out.println("Total com Retirada: R$ " + pedido.calcularTotal());

        // State
        pedido.enviar();   
        pedido.pagar();    
        pedido.enviar();   
        pedido.cancelar(); 
    }
}
