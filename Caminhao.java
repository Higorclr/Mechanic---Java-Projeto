// Aluno: Higor Claro da Silva RA 2717387

public class Caminhao extends Veiculo {
    private int numEixos;
    private double capacidadeCarga; // em toneladas

    public Caminhao() { // construtor vazio
        super();
        numEixos = 0;
        capacidadeCarga = 0.0;
    }

    public int getNumEixos() {
        return numEixos;
    }

    public void setNumEixos(int numEixos) {
        if (numEixos <= 1) {
            throw new IllegalArgumentException("Numero de eixos deve ser maior que 1.");
        }
        this.numEixos = numEixos;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        if (capacidadeCarga <= 0) {
            throw new IllegalArgumentException("Capacidade de carga deve ser maior que zero.");
        }
        this.capacidadeCarga = capacidadeCarga;
    }

    // sobrescrita
    @Override
    public String toString() {
        return super.toString() +
               "\nNumero de Eixos: " + numEixos +
               "\nCapacidade de Carga: " + capacidadeCarga + " toneladas";
    }

    @Override
    protected int getDifMin() {
        return 10000; // atribui a diferenca minima para a manutencao
    }
}
