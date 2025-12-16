package pedido;

public class Pago implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pedido já está pago.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido enviado para entrega.");
        pedido.setEstado(new Enviado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado após pagamento.");
    }
}
