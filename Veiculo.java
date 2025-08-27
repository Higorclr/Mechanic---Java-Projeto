// Aluno: Higor Claro da Silva RA 2717387

public abstract class Veiculo implements Calc {
    private String placa;
    private String modelo;
    private String cor;
    private String tipoOleo;
    private int kmAtual;
    private int kmUltManut;
    private int potencia;
    private int ano;
    private String marca;

    // Construtor vazio
    public Veiculo() {
        placa = "";
        modelo = "";
        cor = "";
        tipoOleo = "";
        kmAtual = 0;
        kmUltManut = 0;
        potencia = 0;
        ano = 0;
        marca = "";
    }

    // Getters e Setters
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) throws PlacaException {
        if (placa == null || placa.trim().isEmpty()) {
            throw new PlacaException("Placa não pode ser vazia.");
        }
        
        placa = placa.trim().toUpperCase();
        
        // Validação para placas tradicionais e Mercosul
        if (placa.matches("[A-Z]{3}-?[0-9][A-Z][0-9]{2}") || // Mercosul: AAA9A99
            placa.matches("[A-Z]{3}-?[0-9]{4}")) {        // Tradicional: AAA9999
            this.placa = placa.replace("-", "");
        } else {
            throw new PlacaException("Formato inválido! Use: AAA9999 (tradicional) ou AAA9A99 (Mercosul)");
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) throws IllegalArgumentException {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("Modelo não pode ser vazio.");
        }
        this.modelo = modelo.trim();
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) throws IllegalArgumentException {
        if (cor == null || cor.trim().isEmpty()) {
            throw new IllegalArgumentException("Cor não pode ser vazia.");
        }
        if (cor.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Cor não pode conter números.");
        }
        this.cor = cor.trim();
    }

    public String getTipoOleo() {
        return tipoOleo;
    }

    public void setTipoOleo(String tipoOleo) throws IllegalArgumentException {
        if (tipoOleo == null || tipoOleo.trim().isEmpty()) {
            throw new IllegalArgumentException("Tipo de óleo não pode ser vazio.");
        }
        this.tipoOleo = tipoOleo.trim();
    }

    public int getKmAtual() {
        return kmAtual;
    }

    public void setKmAtual(int kmAtual) throws IllegalArgumentException {
        if (kmAtual < 0) {
            throw new IllegalArgumentException("Kilometragem atual não pode ser negativa.");
        }
        this.kmAtual = kmAtual;
    }

    public int getKmUltManut() {
        return kmUltManut;
    }

    public void setKmUltManut(int kmUltManut) throws IllegalArgumentException {
        if (kmUltManut < 0) {
            throw new IllegalArgumentException("Kilometragem da última manutenção não pode ser negativa.");
        }
        this.kmUltManut = kmUltManut;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) throws IllegalArgumentException {
        if (potencia <= 0) {
            throw new IllegalArgumentException("Potência deve ser maior que zero.");
        }
        this.potencia = potencia;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) throws IllegalArgumentException {
        if (ano < 1900 || ano > 2025) {
            throw new IllegalArgumentException("Ano deve estar entre 1900 e 2025.");
        }
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) throws IllegalArgumentException {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("Marca não pode ser vazia.");
        }
        if (marca.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Marca não pode conter números.");
        }
        this.marca = marca.trim();
    }

    // sobreescrita
    @Override
    public String toString() {
        return "Placa: " + placa + 
            "\nMarca: " + marca + 
            "\nModelo: " + modelo + 
            "\nAno: " + ano + 
            "\nCor: " + cor + 
            "\nPotência: " + potencia + " cv" +
            "\nTipo de Óleo: " + tipoOleo + 
            "\nKm Atual: " + kmAtual + " km" + 
            "\nKm Última Manutenção: " + kmUltManut + " km";
    }
    
    // sobreescricao do metodo da interface
    @Override
    public int calcularProxManut() {
        return getKmUltManut() + getDifMin();
    }

    protected abstract int getDifMin() ;
}