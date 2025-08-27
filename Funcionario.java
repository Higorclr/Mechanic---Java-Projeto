//Aluno: Higor Claro da Silva RA 2717387

public class Funcionario extends Pessoa {
    private String cargo;
    private double salario = -1;
    private int idFunc;
    private static int proxIdFunc = 1;
 

    // construtor vazio (sem parâmetros)
    public Funcionario() {
        super(); // Chama o construtor vazio da classe pai
        this.idFunc = proxIdFunc++; // Geração automática do ID
    }
    
    public int getIdFunc() {
        return idFunc;
    }

    public int setIdFunc(int idFunc) { // usa o set apenas para o inicializar o primeiro funcionario
        this.idFunc = idFunc;
        return idFunc;
    }

    
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) throws IllegalArgumentException {
        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException("Cargo não pode ser vazio.");
        }
        this.cargo = cargo.trim();
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) throws IllegalArgumentException {
        if (salario <= 0) {
            throw new IllegalArgumentException("Salário deve ser maior que zero.");
        }
        
        this.salario = salario;
    }
    
    public boolean hasValidSalario() {
        return salario > 0;
    }

    //sobrescrita do objeto da supr classe Object
    @Override
    public String toString() { // nao passei o salario pois é um atributo privado apenas para o funcionario
        return super.toString() + 
            "\nID do Funcionario: " + idFunc + 
            "\nCargo: " + cargo;
    }
}
