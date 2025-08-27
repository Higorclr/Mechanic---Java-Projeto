//Aluno: Higor Claro da Silva RA 2717387

public class Cliente extends Pessoa {
    private int idCliente;
    private static int proxIdCliente = 1;

    // construtor vazio (sem parâmetros)
    public Cliente() {
        super(); // chama o construtor da superclasse Pessoa
        this.idCliente = proxIdCliente++; // geração automática do id do cliente
    }

    public int setIdCliente(int idCliente) {
        this.idCliente = idCliente;
        return idCliente;
    }

    // getter para o id do cliente
    public int getIdCliente() { 
        return idCliente;
    }

    // se você quiser ainda expor o próximo id (opcional)
    public static int getProximoIdCliente() {
        return proxIdCliente;
    }

    // sobrescrita do toString
    @Override
    public String toString() {
        return super.toString() + "\nID do Cliente: " + idCliente;
    }
}
