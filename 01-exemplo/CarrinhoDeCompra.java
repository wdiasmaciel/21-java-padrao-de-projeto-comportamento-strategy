/**
 * 3. O Contexto (Quem utiliza as estratégias)
 * 
 * O carrinho de compras não precisa saber como o cálculo é feito, 
 * ele apenas executa a estratégia que foi injetada nele. 
 */

public class CarrinhoDeCompra {
    private EstrategiaFrete estrategiaFrete;
    private double pesoTotal = 2.5; // peso em kg simulado.

    // Permite trocar a estratégia a qualquer momento:
    public void setEstrategiaFrete(EstrategiaFrete estrategiaFrete) {
        this.estrategiaFrete = estrategiaFrete;
    }

    public double calcularFreteFinal() {
        if (estrategiaFrete == null) {
            throw new IllegalStateException("Por favor, selecione um método de frete.");
        }
        return estrategiaFrete.calcular(pesoTotal);
    }
}
