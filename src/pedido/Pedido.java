package pedido;
import frete.FreteStrategy;

public class Pedido {

    private double valorProdutos;
    private FreteStrategy frete;
    private EstadoPedido estado;

    public Pedido(double valorProdutos) {
        this.valorProdutos = valorProdutos;
        this.estado = new AguardandoPagamento();
    }

    // STRATEGY
    public void setFrete(FreteStrategy frete) {
        this.frete = frete;
    }

    public double calcularTotal() {
        return valorProdutos + frete.calcularFrete();
    }

    // STATE
    public void pagar() {
        estado.pagar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
}
