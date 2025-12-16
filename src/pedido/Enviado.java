package pedido;

public class Enviado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pedido já foi pago e enviado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido já foi enviado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("ERRO: Pedido enviado não pode ser cancelado.");
    }
}
