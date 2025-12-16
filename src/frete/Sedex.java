package frete;

public class Sedex implements FreteStrategy {

    @Override
    public double calcularFrete() {
        return 50.0;
    }
}
