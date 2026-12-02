public class CarrinhoDeCompra {
    private Frete frete;
    private double pesoTotal = 2.5; // peso em kg simulado.

    public void setFrete(Frete frete) {
        this.frete = frete;
    }

    public double calcularFreteFinal() {
        if (frete == null) {
            throw new IllegalStateException("Por favor, selecione um tipo de frete.");
        }
        return frete.calcular(pesoTotal);
    }
}
