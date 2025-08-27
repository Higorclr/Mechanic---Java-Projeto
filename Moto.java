// Aluno: Higor Claro da Silva RA 2717387

public class Moto extends Veiculo {
    private int cilindrada;
    private boolean partidaEletrica;

    public Moto() { //construtor vazio
        super();
        cilindrada = 0;
        partidaEletrica = false;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("Cilindrada deve ser maior que zero.");
        }
        this.cilindrada = cilindrada;
    }

    public boolean isPartidaEletrica() {
        return partidaEletrica;
    }

    public void setPartidaEletrica(boolean partidaEletrica) {
        this.partidaEletrica = partidaEletrica;
    }

    // sobreescrita
    @Override
    public String toString() {
        return super.toString() +
               "\nCilindrada: " + cilindrada + " cc" +
               "\nPartida Elétrica: " + (partidaEletrica ? "Sim" : "Nao");
    }
   
    @Override
    protected int getDifMin() {
        return 1000; //atribui a diferenca minima para a manutencao
    }
}
