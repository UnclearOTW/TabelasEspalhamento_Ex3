package Model;

public class chocolate {
    private double largura;
    private double altura;
    private double comprimento;

    public chocolate(double largura, double altura, double comprimento) {
        this.largura = largura;
        this.altura = altura;
        this.comprimento = comprimento;
    }

    public double calcularVolume() {
        return largura * altura * comprimento;
    }

    @Override
    public String toString() {
        return String.format("Chocolate [%.1f x %.1f x %.1f] = %.1f cm³",
                largura, altura, comprimento, calcularVolume());
    }
}
