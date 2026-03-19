package exercicio05;

public class Veiculo {
    String marca;
    String modelo;
    String placa;
    Proprietario proprietario;
    Veiculo[] veiculos;

    public Veiculo(Proprietario proprietario, int tamEstacionamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.proprietario = proprietario;
        this.veiculos = new Veiculo[tamEstacionamento];
    }

    public static void entradaVeiculos() {

    }
}
