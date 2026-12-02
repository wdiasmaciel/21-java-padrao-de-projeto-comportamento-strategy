/**
 * 1. A Interface (Estratégia Comum)
 * 
 * Define o contrato que todas as estratégias de frete devem seguir.
 */

public interface EstrategiaFrete {
    double calcular(double peso);
}
