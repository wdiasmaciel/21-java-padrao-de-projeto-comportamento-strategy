/**
 * 2. As Estratégia Concreta
 * 
 * Estratégia 1: Frete Normal (mais barato, mais lento).
 */
 
public class FreteNormal implements EstrategiaFrete {
    @Override
    public double calcular(double peso) {
        return peso * 5.0;
    }
}
