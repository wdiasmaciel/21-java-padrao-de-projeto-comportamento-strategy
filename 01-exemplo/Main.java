/**
 * 4. Executando o Código (Main) 
 */

public class Main {
    public static void main(String[] args) {
        CarrinhoDeCompra carrinho = new CarrinhoDeCompra();

        // O usuário escolhe o Frete Normal:
        carrinho.setEstrategiaFrete(new FreteNormal());
        System.out.println("Valor do Frete Normal: R$ " + carrinho.calcularFreteFinal());

        // O usuário muda de ideia e escolhe o Frete Expresso:
        carrinho.setEstrategiaFrete(new FreteExpresso());
        System.out.println("Valor do Frete Expresso: R$ " + carrinho.calcularFreteFinal());
    }
}
