// Aluno: Higor Claro da Silva RA 2717387

public class Servico  {
    private static int proxId = 0;
    private int id;
    private String nome;
    private String descricao;
    private double precoBase;
    private int kmRecomendadoProximaManutencao;

    public Servico() {
        this.id = proxId++;
        this.nome = "";
        this.descricao = "";
        this.precoBase = 0;
        this.kmRecomendadoProximaManutencao = 0;
    }

    public int getId() {
        return id;
    }

    public static void setProxId(int novoId) {
        proxId = novoId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do serviço não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("A descrição do serviço não pode ser vazia.");
        }
        this.descricao = descricao.trim();
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (precoBase < 0) {
            throw new IllegalArgumentException("Preço base não pode ser negativo.");
        }
        this.precoBase = precoBase;
    }

    public int getKmRecomendadoProximaManutencao() {
        return kmRecomendadoProximaManutencao;
    }

    public void setKmRecomendadoProximaManutencao(int kmRecomendadoProximaManutencao) {
        if (kmRecomendadoProximaManutencao < 0) {
            throw new IllegalArgumentException("KM recomendado para próxima manutenção não pode ser negativo.");
        }
        this.kmRecomendadoProximaManutencao = kmRecomendadoProximaManutencao;
    }

    @Override
    public String toString() {
        return "ID do Serviço: " + id + 
            "\nNome: " + nome + 
            "\nDescrição: " + descricao + 
            "\nPreço Base: R$ " + String.format("%.2f", precoBase) + 
            "\nIntervalo KM Próxima Manutenção: " + kmRecomendadoProximaManutencao + " km";
    }
}