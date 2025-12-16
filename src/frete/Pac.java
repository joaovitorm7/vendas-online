package frete;

public class Pac implements FreteStrategy {
    @Override
    public double calcularFrete() {
        return 20.0;
    }
}
