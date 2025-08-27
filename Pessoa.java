//Aluno: Higor Claro da Silva RA 2717387

public abstract class Pessoa  {
    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    // Construtor vazio (sem parâmetros)
    public Pessoa() {
        nome = ""; // Inicialização vazia para uso com setters
        cpf = "";
        telefone = "";
        email = "";
    }

    public String formatarCPF(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return cpf; // Retorna sem formatação se inválido
        }
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + 
               cpf.substring(6, 9) + "-" + cpf.substring(9);
    }

    // Getters e Setters com validação
    public String getNome() { 
        return nome; 
    }

    public void setNome(String nome) throws IllegalArgumentException{
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        nome = nome.trim();
        
        // Verifica se contém números
        if (nome.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Nome nao pode conter numeros.");
        }
        
        // Verifica comprimento mínimo
        if (nome.length() < 2) {
            throw new IllegalArgumentException("Nome deve ter pelo menos 2 caracteres.");
        }
        
        this.nome = nome;
    }

    public String getCpf() { 
        return cpf; 
    }

    public void setCpf(String cpf) throws CpfException{
        if (cpf == null || cpf.trim().isEmpty()) { 
            throw new CpfException("CPF não pode ser vazio.");
        }
        
        // Remove formatação
        String cpfNumerico = cpf.replaceAll("[^0-9]", "");
        
        // Validação
        if (cpfNumerico.length() != 11) {
            throw new CpfException("CPF deve conter 11 dígitos numéricos.");
        }
        if (!cpfNumerico.matches("\\d{11}")) {
            throw new CpfException("CPF deve conter apenas números.");
        }
        
        this.cpf = cpfNumerico; // Armazena sem formatação
    }

    public String getTelefone() { 
        return telefone; 
    }

    public void setTelefone(String telefone) throws IllegalArgumentException {
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Telefone nao pode ser vazio.");
        }
        telefone = telefone.trim();
        
        // Remove caracteres especiais (exceto + para códigos internacionais)
        String telefoneLimpo = telefone.replaceAll("[^0-9+]", "");
        
        // Verifica se contém letras
        if (telefone.matches(".*[a-zA-Z].*")) {
            throw new IllegalArgumentException("Telefone nao pode conter letras.");
        }
        
        // Verifica comprimento mínimo (8 dígitos + DDD)
        if (telefoneLimpo.length() != 11 ) {
            throw new IllegalArgumentException("Telefone deve ter apenas 11 digitos (incluindo DDD 00 000000000).");
        }
        
        // Verifica se tem apenas números (exceto o + inicial)
        if (!telefoneLimpo.matches("(\\+?\\d{10,15})")) {
            throw new IllegalArgumentException("Formato de telefone invalido. Use (DDD) + numero.");
        }
        
        this.telefone = telefone;
    }

    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) throws IllegalArgumentException {
        // verifica se o email não é nulo
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Telefone nao pode ser vazio.");
        }
        
        // verifica se o email possui apenas numeros
        if (email.matches("\\d+")) {
            throw new IllegalArgumentException("Email nao pode conter apenas numeros.");
        }
        
        // veriqfica se contém espaços
        if (email.contains(" ")) {
            throw new IllegalArgumentException("Email nao pode conter espacos.");
        }
        // permite que o email seja vazio/nulo opcionalmente
        this.email = email;
    }

    // sobreescrita do toString da superclasse Object
    public String toString() {
        return "Nome: " + nome + 
        "\nCPF: " + cpf + "\nTelefone: " + telefone + 
        "\nEmail: " + (email != null ? email : "N/A");
    }
}
