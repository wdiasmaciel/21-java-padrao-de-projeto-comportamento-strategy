/**
 * 2. As Estratégia Concreta
 * 
 * Estratégia 2: Frete Expresso (mais caro, mais rápido).
 */

public class FreteExpresso implements EstrategiaFrete {
    @Override
    public double calcular(double peso) {
        return (peso * 10.0) + 15.0;
    }
}
