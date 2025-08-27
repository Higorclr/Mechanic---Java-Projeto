// Aluno: Higor Claro da Silva RA 2717387

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class OrdemServico {
    private int id;
    private Cliente cliente;
    private Funcionario funcionario;
    private Veiculo veiculo;
    private Servico servico;
    private LocalDate data;
    private String descricaoAdicional;
    private int kmProximaManutencao;

    public OrdemServico() { // construtor vazio
        id = 0;
        cliente = null;
        funcionario = null;
        veiculo = null;
        servico = null;
        data = null;
        descricaoAdicional = "";
        kmProximaManutencao = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) throws IllegalArgumentException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da ordem de serviço deve ser maior que zero.");
        }
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) throws IllegalArgumentException {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) throws IllegalArgumentException {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário não pode ser nulo.");
        }
        this.funcionario = funcionario;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) throws IllegalArgumentException {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não pode ser nulo.");
        }
        this.veiculo = veiculo;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) throws ServicoException{
        if (servico == null) {
            throw new ServicoException("Serviço não pode ser nulo.");
        }
        this.servico = servico;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) throws IllegalArgumentException {
        if (data == null) {
            throw new IllegalArgumentException("Data não pode ser nula.");
        }
        this.data = data;
    }

    public String getDescricaoAdicional() {
        return descricaoAdicional;
    }

    public void setDescricaoAdicional(String descricaoAdicional) {
        this.descricaoAdicional = (descricaoAdicional != null) ? descricaoAdicional.trim() : null;
    }

    public int getKmProximaManutencao() {
        return kmProximaManutencao;
    }

    public void setKmProximaManutencao(int kmProximaManutencao) throws IllegalArgumentException {
        if (kmProximaManutencao < 0) {
            throw new IllegalArgumentException("KM da próxima manutenção não pode ser negativo.");
        }
        this.kmProximaManutencao = kmProximaManutencao;
    }

    public String toString(){
        return "\nID da Ordem de Serviço: " + id + 
            "\nData: " + data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + 
            "\nCliente: " + cliente +
            "\nFuncionario: " + funcionario +
            "\nVeículo: " + veiculo +
            "\nServiço: " + (servico != null ? servico.getNome() : "N/A") + 
            " (R$ " + String.format("%.2f", servico != null ? servico.getPrecoBase() : 0.0) + ")" +
            "\nDescrição Adicional: " + (descricaoAdicional != null ? descricaoAdicional : "N/A") +
            "\nKM Próxima Manutenção: " + kmProximaManutencao + " km";
    }
}