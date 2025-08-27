// Aluno: Higor Claro da Silva RA 2717387

public class Carro extends Veiculo {
    private int numPortas;
    private boolean possuiArCond;

    public Carro() { // construtor vazio
        super();
        numPortas = 0;
        possuiArCond = false;
    }

    public int getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(int numPortas) {
        if (numPortas <= 0) {
            throw new IllegalArgumentException("Numero de portas deve ser maior que zero.");
        }
        this.numPortas = numPortas;
    }

    public boolean isPossuiArCond() {
        return possuiArCond;
    }

    public void setPossuiArCond(boolean possuiArCond) {
        this.possuiArCond = possuiArCond;
    }

    //sobreescrita
    @Override
    public String toString() {
        return super.toString() +
               "\nNumero de Portas: " + numPortas +
               "\nAr Condicionado: " + (possuiArCond ? "Sim" : "Nao");
    }

    @Override
    protected int getDifMin() {
        return 7000; //atribui a diferenca minima para a manutencao
    }
}
