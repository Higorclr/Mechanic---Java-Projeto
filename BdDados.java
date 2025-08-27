// Aluno: Higor Claro da Silva RA: 2717387
// classe de serviço, responsável por gerenciamento de armazenamento e manipulação dos dados
import java.time.LocalDate;
import java.util.ArrayList;
        
public class BdDados {
    private static BdDados bdDadosUnic;
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Carro> carros;
    private ArrayList<Moto> motos;
    private ArrayList<Caminhao> caminhoes;
    private ArrayList<Servico> servicos;
    private ArrayList<OrdemServico> ordensServico;
    
    private BdDados() {
        clientes = new ArrayList<>();
        funcionarios = new ArrayList<>();
        carros = new ArrayList<>();
        motos = new ArrayList<>();
        caminhoes = new ArrayList<>();
        servicos = new ArrayList<>();
        ordensServico = new ArrayList<>();
    
        // cliente 1
        try {
            Cliente cl1 = new Cliente();
            cl1.setIdCliente(1);
            cl1.setNome("Higor Claro");
            cl1.setCpf("91465750908"); // utilizei um site para gerar um ficticio
            cl1.setTelefone("43934385471");
            cl1.setEmail("higor@email.com");
            clientes.add(cl1);
        } catch (IllegalArgumentException | CpfException e) { // Adicionado CpfException
            System.out.println("Erro ao carregar dados iniciais do cliente: " + e.getMessage());
        }
        // funcionario 1
        try{
            Funcionario f1 = new Funcionario();
            f1.setIdFunc(1);
            f1.setNome("Joao Marcos");
            f1.setCpf("30933017936"); // utilizei um site para gerar um ficticio
            f1.setTelefone("43928753526");
            f1.setEmail("joao@mecanica.com");
            f1.setCargo("Mecanico Chefe");
            f1.setSalario(5600.00); // adicionado salário exemplo
            funcionarios.add(f1);
        } catch (IllegalArgumentException | CpfException e) {
            System.out.println("Erro ao carregar dados iniciais do funcionário: "+e.getMessage());
        }
        // carro 1
        try{
            Carro c1 = new Carro();
            c1.setPlaca("ABC1234");
            c1.setModelo("Gol");
            c1.setCor("Prata");
            c1.setTipoOleo("5w-40");
            c1.setKmAtual(100000);
            c1.setKmUltManut(90000);
            c1.setPotencia(78);
            c1.setAno(2006);
            c1.setMarca("Volkswagen");
            c1.setNumPortas(4);
            c1.setPossuiArCond(true);
            carros.add(c1);
        } catch (IllegalArgumentException | PlacaException e) {
            System.out.println("Erro ao caregar dados iniciais do carro: "+e.getMessage());
        }
        // moto 1
        try{
            Moto m1 = new Moto();
            m1.setPlaca("DEF5678");
            m1.setModelo("Start");
            m1.setMarca("Honda");
            m1.setAno(2022);
            m1.setCor("Preto");
            m1.setTipoOleo("10w-30");
            m1.setKmAtual(32000);
            m1.setKmUltManut(30000);
            m1.setPotencia(50);
            m1.setCilindrada(162);
            m1.setPartidaEletrica(true);
            motos.add(m1);
        } catch (IllegalArgumentException | PlacaException e) {
            System.out.println("Erro ao caregar dados iniciais da moto: "+e.getMessage());
        }
        // caminhao 1
        try{
            Caminhao cm1 = new Caminhao();
            cm1.setPlaca("GHI9012");
            cm1.setModelo("FH 540");
            cm1.setCor("Vermelho");
            cm1.setTipoOleo("15W-40");
            cm1.setKmAtual(220000);
            cm1.setKmUltManut(210000);
            cm1.setPotencia(540);
            cm1.setAno(2020);
            cm1.setMarca("Volvo");
            cm1.setNumEixos(9);
            cm1.setCapacidadeCarga(15000);
            caminhoes.add(cm1);
        } catch (IllegalArgumentException | PlacaException e) {
            System.out.println("Erro ao caregar dados iniciais do caminhão: "+e.getMessage());
        }
        
        try{
            // servico 1
            Servico s1 = new Servico();
            s1.setNome("Troca Óleo e Filtros");
            s1.setDescricao("Troca de óleo e Troca dos filtros, para prevenir o seu veículo de desgastes prematuros, aumentando a vida útil do motor.");
            s1.setPrecoBase(350.0);
            s1.setKmRecomendadoProximaManutencao(6000);
            servicos.add(s1);

            // servico 2
            Servico s2 = new Servico();
            s2.setNome("Alinhamento e Balanceamento");
            s2.setDescricao("O alinhamento de carro refere-se a correção da posicão das rodas, garantindo que estejam paralelas entre si e perpendiculares ao solo. Já o balanceamento envolve a distribuição uniforme do peso das rodas e pneus, prevenindo vibrações indesejadas.");
            s2.setPrecoBase(400.0);
            s2.setKmRecomendadoProximaManutencao(6000);
            servicos.add(s2);

            // servico 3
            Servico s3 = new Servico();
            s3.setNome("Troca dos Rolamentos");
            s3.setDescricao("Troca dos rolamentos dos cubos de roda");
            s3.setPrecoBase(80.00);
            s3.setKmRecomendadoProximaManutencao(6000);
            servicos.add(s3);

            } catch (IllegalArgumentException e) {
                System.out.println("Erro ao carregar dados iniciais do serviço: "+e.getMessage());
            }
        try{
            // ordem de Servico 1 (Exemplo)
            OrdemServico os1 = new OrdemServico();
            os1.setId(1);
            os1.setCliente(buscarClientePorCpf("91465750908"));
            os1.setFuncionario(buscarFuncionarioPorCpf("30933017936"));
            Veiculo veiculoOS1 = buscarVeiculoPorPlaca("ABC1234");
            veiculoOS1.setKmUltManut(veiculoOS1.getKmAtual());
            os1.setVeiculo(veiculoOS1);
            os1.setServico(buscarServicoPorId(1));
            os1.setData(LocalDate.now());
            os1.setDescricaoAdicional("OS Inicial de Exemplo");

            if (veiculoOS1 instanceof Calc) {
                int kmProxima = ((Calc) veiculoOS1).calcularProxManut();
                os1.setKmProximaManutencao(kmProxima);
            }

            ordensServico.add(os1);

        } catch (CpfException | PlacaException | ServicoException | IllegalArgumentException e) {
            System.out.println("Erro ao carregar dados iniciais: " + e.getMessage());
        } catch (Exception e) { // Captura genérica para outros erros inesperados no setup
            System.out.println("Aviso: Erro inesperado ao carregar dados iniciais de exemplo: " + e.getMessage());
        }
    }
    
    // MÉTODO SINGLETON
    public static BdDados geraBdSist() {
        if (bdDadosUnic == null) {
            bdDadosUnic = new BdDados();
        }
        return bdDadosUnic;
    }
    
    // MÉTODOS AUXILIARES DE BUSCAS (lançam exceções personalizadas)
    public Cliente buscarClientePorCpf(String cpf) throws CpfException {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new CpfException("CPF não pode ser nulo ou vazio para busca.");
        }
        for (Cliente cl : clientes) {
            if (cl != null && cl.getCpf() != null && cl.getCpf().equals(cpf)) {
                return cl;
            }
        }
        throw new CpfException("Cliente com CPF " + cpf + " não encontrado.");
    }
    
    public ArrayList<Cliente> buscarClienteGeral(String termo) {
        ArrayList<Cliente> clientesBuscados = new ArrayList<>();
        for (Cliente cl : clientes) {
            if (cl != null  && (cl.getCpf().contains(termo) || cl.getNome().contains(termo) || cl.getTelefone().contains(termo))) {
                clientesBuscados.add(cl);
            }
        }
        return clientesBuscados;
    }

    public Funcionario buscarFuncionarioPorCpf(String cpf) throws CpfException {
         if (cpf == null || cpf.trim().isEmpty()) {
            throw new CpfException("CPF não pode ser nulo ou vazio para busca.");
        }
        for (Funcionario f : funcionarios) {
            if (f != null && f.getCpf() != null && f.getCpf().equals(cpf)) {
                return f;
            }
        }
        throw new CpfException("Funcionario com CPF " + cpf + " não encontrado.");
    }

    public ArrayList<Funcionario> buscarFuncionarioGeral(String termo) {
        ArrayList<Funcionario> funcionariosBuscados = new ArrayList<>();
        for (Funcionario f : funcionarios) {
            if (f != null  && (f.getCpf().contains(termo) || f.getNome().contains(termo) || f.getTelefone().contains(termo) || f.getCargo().contains(termo))) {
                funcionariosBuscados.add(f);
            }
        }
        return funcionariosBuscados;
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) throws PlacaException {
        if (placa == null || placa.trim().isEmpty()) {
            throw new PlacaException("Placa não pode ser nula ou vazia para busca.");
        }
        String placaUpper = placa.toUpperCase(); // padroniza para maiúscula
        for (Carro c : carros) {
            if (c != null && c.getPlaca() != null && c.getPlaca().equalsIgnoreCase(placaUpper)) return c;
        }
        for (Moto m : motos) {
             if (m != null && m.getPlaca() != null && m.getPlaca().equalsIgnoreCase(placaUpper)) return m;
        }
        for (Caminhao cm : caminhoes) {
             if (cm != null && cm.getPlaca() != null && cm.getPlaca().equalsIgnoreCase(placaUpper)) return cm;
        }
        throw new PlacaException("Veículo com placa " + placa + " não encontrado.");
    }

    public ArrayList<Carro> buscarCarroGeral(String termo) {
        ArrayList<Carro> carrosBuscados = new ArrayList<>();
        String termoUpper = termo.toUpperCase();
        for (Carro c : carros) {
            if (c != null  && (
                    c.getPlaca().toUpperCase().contains(termoUpper) || 
                    c.getModelo().toUpperCase().contains(termoUpper) || 
                    c.getMarca().toUpperCase().contains(termoUpper) || 
                    String.valueOf(c.getAno()).toUpperCase().contains(termoUpper) || 
                    c.getTipoOleo().toUpperCase().contains(termoUpper) || 
                    String.valueOf(c.getKmAtual()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(c.getKmUltManut()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(c.getPotencia()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(c.getNumPortas()).toUpperCase().toUpperCase().contains(termoUpper))) {
                carrosBuscados.add(c);
            }
        }
        return carrosBuscados;
    }
    
    public ArrayList<Moto> buscarMotoGeral(String termo){
        ArrayList<Moto> motosBuscadas = new ArrayList<>();
        String termoUpper = termo.toUpperCase();
        for (Moto m : motos) {
            if (m != null  && (m.getPlaca().toUpperCase().contains(termoUpper) || 
                    m.getModelo().toUpperCase().contains(termoUpper) || 
                    m.getMarca().toUpperCase().contains(termoUpper) || 
                    String.valueOf(m.getAno()).toUpperCase().contains(termoUpper) || 
                    m.getTipoOleo().toUpperCase().contains(termoUpper) || 
                    String.valueOf(m.getKmAtual()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(m.getKmUltManut()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(m.getPotencia()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(m.getCilindrada()).toUpperCase().contains(termoUpper))) {
                motosBuscadas.add(m);
            }
        }
        return motosBuscadas;
    }
    
    public ArrayList<Caminhao> buscarCaminhaoGeral(String termo){
        ArrayList<Caminhao> caminhoesBuscados = new ArrayList<>();
        String termoUpper = termo.toUpperCase();
        for (Caminhao cm : caminhoes) {
            if (cm != null  && (cm.getPlaca().toUpperCase().contains(termoUpper) || 
                    cm.getModelo().toUpperCase().contains(termoUpper) || 
                    cm.getMarca().toUpperCase().contains(termoUpper) || 
                    String.valueOf(cm.getAno()).toUpperCase().contains(termoUpper) || 
                    cm.getTipoOleo().toUpperCase().contains(termoUpper) || 
                    String.valueOf(cm.getKmAtual()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(cm.getKmUltManut()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(cm.getPotencia()).toUpperCase().contains(termoUpper) || 
                    String.valueOf(cm.getCapacidadeCarga()).toUpperCase().contains(termoUpper))) {
                caminhoesBuscados.add(cm);
            }
        }
        return caminhoesBuscados;
    }
    
    
    public Servico buscarServicoPorId(int id) throws ServicoException {
        for (Servico s : servicos) {
            if (s != null && s.getId() == id) {
                return s;
            }
        }
        throw new ServicoException("Servico com ID " + id + " não encontrado.");
    }
    
    public ArrayList<Servico> buscarServicoGeral(String termo) {
        ArrayList<Servico> servicosBuscados = new ArrayList<>();
    String termoUpper = termo.toUpperCase(); // Converte o termo da busca uma vez

    for (Servico s : servicos) {
        if (s != null  && (
            String.valueOf(s.getId()).contains(termo) || // Busca por ID geralmente não precisa de toUpperCase
            s.getNome().toUpperCase().contains(termoUpper) ||
            s.getDescricao().toUpperCase().contains(termoUpper) ||
            String.valueOf(s.getPrecoBase()).contains(termo) ||
            String.valueOf(s.getKmRecomendadoProximaManutencao()).contains(termo)
        )) {
            servicosBuscados.add(s);
        }
    }
    return servicosBuscados;
    }

    public OrdemServico buscarOrdemServicoPorId(int id) throws OrdemServicoException {
        for (OrdemServico os : ordensServico) {
            if (os != null && os.getId() == id) {
                return os;
            }
        }
        throw new OrdemServicoException("Ordem de Serviço com ID " + id + " não encontrada.");
    }
    
    public ArrayList<OrdemServico> buscarOrdemServicoGeral(String termo) {
        ArrayList<OrdemServico> ordensServicosBuscadas = new ArrayList<>();

        // Se a busca for vazia, retorna uma lista vazia para não dar erro.
        if (termo == null || termo.trim().isEmpty()) {
            return ordensServicosBuscadas;
        }

        String termoUpper = termo.toUpperCase();

        for (OrdemServico os : ordensServico) {
            if (os != null && (
                // 1. Busca pelo ID da própria Ordem de Serviço
                String.valueOf(os.getId()).contains(termo) ||

                // 2. Busca nos dados do Cliente associado
                os.getCliente().getNome().toUpperCase().contains(termoUpper) ||
                os.getCliente().getCpf().contains(termo) ||

                // 3. Busca nos dados do Veículo associado
                os.getVeiculo().getPlaca().toUpperCase().contains(termoUpper) ||
                os.getVeiculo().getModelo().toUpperCase().contains(termoUpper) ||

                // 4. Busca nos dados do Funcionário associado
                os.getFuncionario().getNome().toUpperCase().contains(termoUpper) ||

                // 5. Busca nos dados do Serviço associado
                os.getServico().getNome().toUpperCase().contains(termoUpper)
            )) {
                ordensServicosBuscadas.add(os);
            }
        }
        return ordensServicosBuscadas;
    }
    
    // MÉTODOS PARA OS CLIENTES
    public void cadastrarCliente(Cliente novo) throws DupCpfException {
        try {
            // Verifica se o CPF já existe
            for (Cliente c : clientes) {
                if (c.getCpf().equals(novo.getCpf())) {
                    throw new DupCpfException("Já existe um cliente com o CPF " + novo.getCpf());
                }
            }

            int novoId = clientes.isEmpty() ? 1 : clientes.get(clientes.size() - 1).getIdCliente() + 1;
            novo.setIdCliente(novoId);
            clientes.add(novo);
        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException("Erro de entrada: " + iae.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Erro inesperado ao cadastrar cliente: " + e.getMessage());
        }
    }


    public ArrayList<Cliente> listarClientes() {
        if (clientes == null || clientes.isEmpty()) {
            System.out.println("\nNenhum cliente cadastrado.\n");
            return new ArrayList<>();
        }
        return clientes;
    }

    public void atualizarCliente(String cpf, Cliente clienteAtualizado) {
        try {
            Cliente cl = buscarClientePorCpf(cpf); // pode lançar CpfException
            
            cl.setNome(clienteAtualizado.getNome());
            cl.setTelefone(clienteAtualizado.getTelefone());
            cl.setEmail(clienteAtualizado.getEmail());
            

        } catch (CpfException ce) {
             System.out.println("\nErro ao atualizar: " + ce.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar cliente: " + e.getMessage());
        }
    }

    public void removerCliente(String cpf) {
         try {
            Cliente remover = buscarClientePorCpf(cpf); // pode lançar CpfException
            
            // A confirmação será feita na GUI, não aqui
            if (clientes.remove(remover)) {
                System.out.println("\nCliente removido com sucesso!\n");
            } else {
                System.out.println("\nErro: Cliente não pode ser removido da lista.\n");
            }
        } catch (CpfException ce) {
             System.out.println("\nErro ao remover: " + ce.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover cliente: " + e.getMessage());
        }
    }
    
    //MÉTODOS PARA OS FUNCIONÁRIOS
    public void cadastrarFuncionario(Funcionario novo) throws DupCpfException {
        try {
            // Verifica se o CPF já existe
            for (Funcionario f : funcionarios) {
                if (f.getCpf().equals(novo.getCpf())) {
                    throw new DupCpfException("Já existe um funcionário com o CPF " + novo.getCpf());
                }
            }
            
            int novoId = funcionarios.isEmpty() ? 1 : funcionarios.get(funcionarios.size() - 1).getIdFunc()+ 1;
            novo.setIdFunc(novoId);
            funcionarios.add(novo);
            System.out.println("\nFuncionário cadastrado com sucesso!\n");
        } catch (IllegalArgumentException iae) {
            System.out.println("Erro de entrada: " + iae.getMessage() + ". Cadastro cancelado.");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado ao cadastrar funcionário: " + e.getMessage() + ". Cadastro cancelado.");
        }
    }

    public ArrayList<Funcionario> listarFuncionarios() {
        if (funcionarios == null || funcionarios.isEmpty()) {
            System.out.println("\nNenhum funcionário cadastrado.\n"); return new ArrayList<>();
        }
        return funcionarios;
    }

    public void atualizarFuncionario(String cpf, Funcionario funcionarioAtualizado) {
        try {
            Funcionario f = buscarFuncionarioPorCpf(cpf); // pode lançar CpfException
            
            f.setNome(funcionarioAtualizado.getNome());
            f.setTelefone(funcionarioAtualizado.getTelefone());
            f.setEmail(funcionarioAtualizado.getEmail());
            f.setCargo(funcionarioAtualizado.getCargo());
            f.setSalario(funcionarioAtualizado.getSalario());
            
        } catch (CpfException ce) {
             System.out.println("\nErro ao atualizar: " + ce.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar funcionário: " + e.getMessage());
        }
    }

    public void removerFuncionario(String cpf) {
        try {
            Funcionario remover = buscarFuncionarioPorCpf(cpf); // pode lançar CpfException

            // A confirmação será feita na GUI, não aqui
            if (funcionarios.remove(remover)) {
                //System.out.println("\nFuncionário removido com sucesso!\n");
            } else {
                System.out.println("\nErro: Funcionário não pode ser removido da lista.\n");
            }
        } catch (CpfException ce) {
             System.out.println("\nErro ao remover: " + ce.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover funcionário: " + e.getMessage());
        }
    }
    
    //MÉTODOS PARA OS CARROS
    public void cadastrarCarro(Carro novo) {
        try {
            // Verifica duplicidade ANTES de tentar setar
            try {
                buscarVeiculoPorPlaca(novo.getPlaca());
                System.out.println("Erro: Já existe um carro com esta placa.");
                return; 
            } catch (PlacaException pe) { /* Placa disponível, continua */ }

            carros.add(novo);
            System.out.println("\nCarro cadastrado com sucesso!\n");
        } catch (IllegalArgumentException iae) {
            System.out.println("Erro de entrada: " + iae.getMessage() + ". Cadastro cancelado.");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado ao cadastrar carro: " + e.getMessage() + ". Cadastro cancelado.");
        }
    }

    public ArrayList<Carro> listarCarros() {
        if (carros == null || carros.isEmpty()) {
            System.out.println("\nNenhum carro cadastrado.\n"); return new ArrayList<>();
        }
        return carros;
    }

    public void atualizarCarro(String placa, Carro carroAtualizado) {
        try {
            Carro c = (Carro) buscarVeiculoPorPlaca(placa); // pode lançar PlacaException
            
            c.setModelo(carroAtualizado.getModelo());
            c.setCor(carroAtualizado.getCor());
            c.setTipoOleo(carroAtualizado.getTipoOleo());
            c.setKmAtual(carroAtualizado.getKmAtual());
            c.setKmUltManut(carroAtualizado.getKmUltManut());
            c.setPotencia(carroAtualizado.getPotencia());
            c.setAno(carroAtualizado.getAno());
            c.setMarca(carroAtualizado.getMarca());
            c.setNumPortas(carroAtualizado.getNumPortas());
            c.setPossuiArCond(carroAtualizado.isPossuiArCond()); // Corrigido para isPossuiArCond()
            
            System.out.println("\nCarro atualizado com sucesso!\n");
        } catch (PlacaException pe) {
             System.out.println("\nErro ao atualizar: " + pe.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar carro: " + e.getMessage());
        }
    }

    public void removerCarro(String placa) {
        try {
            Carro remover = (Carro) buscarVeiculoPorPlaca(placa); // pode lançar PlacaException

            // A confirmação será feita na GUI, não aqui
            if (carros.remove(remover)) {
                System.out.println("\nCarro removido com sucesso!\n");
            } else {
                System.out.println("\nErro: Carro não pode ser removido da lista.\n");
            }
        } catch (PlacaException pe) {
             System.out.println("\nErro ao remover: " + pe.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover carro: " + e.getMessage());
        }
    }
    //MÉTODOS PARA AS MOTOS
    public void cadastrarMoto(Moto novo) {
        try {
            // Verifica duplicidade ANTES de tentar setar
            try {
                buscarVeiculoPorPlaca(novo.getPlaca());
                System.out.println("Erro: Já existe uma moto com esta placa.");
                return; 
            } catch (PlacaException pe) { /* Placa disponível, continua */ }

            motos.add(novo);
            System.out.println("\nMoto cadastrada com sucesso!\n");
        } catch (IllegalArgumentException iae) {
            System.out.println("Erro de entrada: " + iae.getMessage() + ". Cadastro cancelado.");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado ao cadastrar moto: " + e.getMessage() + ". Cadastro cancelado.");
        }
    }

    public ArrayList<Moto> listarMotos() {
        if (motos == null || motos.isEmpty()) {
            System.out.println("\nNenhuma moto cadastrada.\n"); return new ArrayList<>();
        }
        return motos;
    }

    public void atualizarMoto(String placa, Moto motoAtualizada) {
        try {
            Moto m = (Moto) buscarVeiculoPorPlaca(placa); // pode lançar PlacaException
            
            m.setModelo(motoAtualizada.getModelo());
            m.setCor(motoAtualizada.getCor());
            m.setTipoOleo(motoAtualizada.getTipoOleo());
            m.setKmAtual(motoAtualizada.getKmAtual());
            m.setKmUltManut(motoAtualizada.getKmUltManut());
            m.setPotencia(motoAtualizada.getPotencia());
            m.setAno(motoAtualizada.getAno());
            m.setMarca(motoAtualizada.getMarca());
            m.setCilindrada(motoAtualizada.getCilindrada());
            m.setPartidaEletrica(motoAtualizada.isPartidaEletrica()); // Corrigido para isPartidaEletrica()
            
            System.out.println("\nMoto atualizada com sucesso!\n");
        } catch (PlacaException pe) {
             System.out.println("\nErro ao atualizar: " + pe.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar moto: " + e.getMessage());
        }
    }

    public void removerMoto(String placa) {
        try {
            Moto remover = (Moto)buscarVeiculoPorPlaca(placa); // pode lançar PlacaException

            // A confirmação será feita na GUI, não aqui
            if (motos.remove(remover)) {
                System.out.println("\nMoto removida com sucesso!\n");
            } else {
                System.out.println("\nErro: Moto não pode ser removida da lista.\n");
            }
        } catch (PlacaException pe) {
             System.out.println("\nErro ao remover: " + pe.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover moto: " + e.getMessage());
        }
    }
    //MÉTODOS PARA OS CAMINHÕES
    public void cadastrarCaminhao(Caminhao novo) {
        try {
            // Verifica duplicidade ANTES de tentar setar
            try {
                buscarVeiculoPorPlaca(novo.getPlaca());
                System.out.println("Erro: Já existe um caminhão com esta placa.");
                return; 
            } catch (PlacaException pe) { /* Placa disponível, continua */ }

            caminhoes.add(novo);
            System.out.println("\nCaminhão cadastrado com sucesso!\n");
        } catch (IllegalArgumentException iae) {
            System.out.println("Erro de entrada: " + iae.getMessage() + ". Cadastro cancelado.");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado ao cadastrar caminhão: " + e.getMessage() + ". Cadastro cancelado.");
        }
    }

    public ArrayList<Caminhao> listarCaminhoes() {
        if (caminhoes == null || caminhoes.isEmpty()) {
            System.out.println("\nNenhum caminhão cadastrado.\n"); return new ArrayList<>();
        }
        return caminhoes;
    }

    public void atualizarCaminhao(String placa, Caminhao caminhaoAtualizado) {
        try {
            Caminhao cm = (Caminhao)buscarVeiculoPorPlaca(placa); // pode lançar PlacaException
            
            cm.setModelo(caminhaoAtualizado.getModelo());
            cm.setCor(caminhaoAtualizado.getCor());
            cm.setTipoOleo(caminhaoAtualizado.getTipoOleo());
            cm.setKmAtual(caminhaoAtualizado.getKmAtual());
            cm.setKmUltManut(caminhaoAtualizado.getKmUltManut());
            cm.setPotencia(caminhaoAtualizado.getPotencia());
            cm.setAno(caminhaoAtualizado.getAno());
            cm.setMarca(caminhaoAtualizado.getMarca());
            cm.setNumEixos(caminhaoAtualizado.getNumEixos());
            cm.setCapacidadeCarga(caminhaoAtualizado.getCapacidadeCarga());
            
            System.out.println("\nCaminhão atualizado com sucesso!\n");
        } catch (PlacaException pe) {
             System.out.println("\nErro ao atualizar: " + pe.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar caminhão: " + e.getMessage());
        }
    }

    public void removerCaminhao(String placa) {
        try {
            Caminhao remover = (Caminhao)buscarVeiculoPorPlaca(placa); // pode lançar PlacaException

            // A confirmação será feita na GUI, não aqui
            if (caminhoes.remove(remover)) {
                System.out.println("\nCaminhão removido com sucesso!\n");
            } else {
                System.out.println("\nErro: Caminhão não pode ser removido da lista.\n");
            }
        } catch (PlacaException pe) {
             System.out.println("\nErro ao remover: " + pe.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover caminhão: " + e.getMessage());
        }
    }
    //MÉOTODOS PARA OS SERVIÇOS
    public void cadastrarServico(Servico novo) {
        try {
            // Não há verificação de duplicidade por nome ou ID aqui, pois IDs são gerados automaticamente
            servicos.add(novo);
            System.out.println("\nServiço cadastrado com sucesso!\n");
        } catch (IllegalArgumentException iae) {
            System.out.println("Erro de entrada: " + iae.getMessage() + ". Cadastro cancelado.");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado ao cadastrar serviço: " + e.getMessage() + ". Cadastro cancelado.");
        }
    }

    public ArrayList<Servico> listarServicos() {
        if (servicos == null || servicos.isEmpty()) {
            System.out.println("\nNenhum serviço cadastrado.\n"); return new ArrayList<>();
        }
        return servicos;
    }

    public void atualizarServico(int id, Servico servicoAtualizado) {
        try {
            Servico s = buscarServicoPorId(id); // pode lançar ServicoException
            
            s.setNome(servicoAtualizado.getNome());
            s.setDescricao(servicoAtualizado.getDescricao());
            s.setPrecoBase(servicoAtualizado.getPrecoBase());
            s.setKmRecomendadoProximaManutencao(servicoAtualizado.getKmRecomendadoProximaManutencao());
            
            System.out.println("\nServiço atualizado com sucesso!\n");
        } catch (ServicoException se) {
             System.out.println("\nErro ao atualizar: " + se.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar serviço: " + e.getMessage());
        }
    }

    public void removerServico(int id) {
        try {
            Servico remover = buscarServicoPorId(id); // pode lançar ServicoException

            // A confirmação será feita na GUI, não aqui
            if (servicos.remove(remover)) {
                System.out.println("\nServiço removido com sucesso!\n");
            } else {
                System.out.println("\nErro: Serviço não pode ser removido da lista.\n");
            }
        } catch (ServicoException se) {
             System.out.println("\nErro ao remover: " + se.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover serviço: " + e.getMessage());
        }
    }
    //MÉTODOS PARA AS ORDENS DE SERVIÇOS
    
    public int geraIdOs(){
        return this.ordensServico.size() + 1;
    }
    public void cadastrarOrdemServico(OrdemServico novaOS) throws OrdemServicoException{
        if (novaOS == null) {
            throw new IllegalArgumentException("Ordem de Serviço não pode ser nula.");
        }
        ordensServico.add(novaOS);
    }

    public ArrayList<OrdemServico> listarOrdensServico() {
        if (ordensServico == null || ordensServico.isEmpty()) {
            System.out.println("\nNenhuma Ordem de Serviço cadastrada.\n"); return new ArrayList<>();
        }
        return ordensServico;
    }

    public void atualizarOrdemServico(int id, OrdemServico osAtualizada) {
        try {
            OrdemServico os = buscarOrdemServicoPorId(id); // pode lançar OrdemServicoException
            
            os.setCliente(osAtualizada.getCliente());
            os.setFuncionario(osAtualizada.getFuncionario());
            os.setVeiculo(osAtualizada.getVeiculo());
            os.setServico(osAtualizada.getServico());
            os.setData(osAtualizada.getData());
            os.setDescricaoAdicional(osAtualizada.getDescricaoAdicional());
            os.setKmProximaManutencao(osAtualizada.getKmProximaManutencao());
            
            System.out.println("\nOrdem de Serviço atualizada com sucesso!\n");
        } catch (OrdemServicoException ose) {
             System.out.println("\nErro ao atualizar: " + ose.getMessage() + "\n");
        } catch (IllegalArgumentException iae) {
             System.out.println("Erro de entrada ao atualizar: " + iae.getMessage() + ". Atualização cancelada.");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao atualizar Ordem de Serviço: " + e.getMessage());
        }
    }

    public void removerOrdemServico(int id) {
        try {
            OrdemServico remover = buscarOrdemServicoPorId(id); // pode lançar OrdemServicoException

            // A confirmação será feita na GUI, não aqui
            if (ordensServico.remove(remover)) {
                System.out.println("\nOrdem de Serviço removida com sucesso!\n");
            } else {
                System.out.println("\nErro: Ordem de Serviço não pode ser removida da lista.\n");
            }
        } catch (OrdemServicoException ose) {
             System.out.println("\nErro ao remover: " + ose.getMessage() + "\n");
        } catch (Exception e) {
             System.out.println("Ocorreu um erro inesperado ao remover Ordem de Serviço: " + e.getMessage());
        }
    }
}
