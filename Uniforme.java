java/**
 * Classe Abstrata Uniforme
 * Superclasse de todos os produtos do catálogo da Sublime Mais.
 * Implementa a interface Calculavel, obrigando as subclasses
 * a definirem sua própria lógica de cálculo de preço (polimorfismo).
 */
public abstract class Uniforme implements Calculavel {

    protected String modelo;
    protected String cor;

    public Uniforme(String modelo, String cor) {
        this.modelo = modelo;
        this.cor    = cor;
    }

    @Override
    public abstract double calcularPreco();

    public String getModelo() { return modelo; }
    public String getCor()    { return cor;    }

    @Override
    public String toString() {
        return modelo + " | Cor: " + cor;
    }
}