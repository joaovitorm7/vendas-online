package pedido;

public class AguardandoPagamento implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado com sucesso.");
        pedido.setEstado(new Pago());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: Pedido não pode ser enviado sem pagamento.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado com sucesso.");
    }
}
