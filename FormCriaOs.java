// Aluno: Higor Claro da Silva RA: 2717387

import java.time.LocalDate;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class FormCriaOs extends javax.swing.JFrame {
    private static FormCriaOs criaOSUnic;
    private OrdemServico OrdServ = new OrdemServico();
    private BdDados bdDad = BdDados.geraBdSist();
    private OrdemServico osEmEdicao;
    private boolean modoEdicao = false;

    private FormCriaOs() {
        initComponents();
        configuracoesIniciais();
        carregarComboBoxes();
    }
    
    // singleton
    public static FormCriaOs geraCriaOrdServ(){
        if(criaOSUnic == null){
            criaOSUnic = new FormCriaOs();
        }
        return criaOSUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitCriaOS = new javax.swing.JLabel();
        cbClientes = new javax.swing.JComboBox<>();
        cbVeiculos = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cbServicos = new javax.swing.JComboBox<>();
        cbFuncionarios = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        taDescricaoAdicional = new javax.swing.JTextArea();
        btSalvar = new javax.swing.JButton();
        btCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });

        lbTitCriaOS.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbTitCriaOS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitCriaOS.setText("NOVA ORDEM DE SERVIÇO");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Cliente:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Veículo:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Funcionário:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Serviço:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Descrição:");

        taDescricaoAdicional.setColumns(20);
        taDescricaoAdicional.setRows(5);
        jScrollPane1.setViewportView(taDescricaoAdicional);

        btSalvar.setText("Salvar");
        btSalvar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarMouseClicked(evt);
            }
        });

        btCancelar.setText("Cancelar");
        btCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btCancelarMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbVeiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1))
                                .addGap(18, 18, 18)
                                .addComponent(cbClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(cbFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbServicos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(80, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lbTitCriaOS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(103, 103, 103)
                .addComponent(btSalvar)
                .addGap(18, 18, 18)
                .addComponent(btCancelar)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitCriaOS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(30, 30, 30)
                        .addComponent(jLabel2))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(cbClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)))
                .addGap(1, 1, 1)
                .addComponent(cbVeiculos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(jLabel3)
                .addGap(7, 7, 7)
                .addComponent(cbFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(11, 11, 11)
                .addComponent(cbServicos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btSalvar)
                    .addComponent(btCancelar))
                .addGap(0, 24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSalvarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btSalvarMouseClicked
        try {
            // ... (código para pegar os dados dos combo boxes, como antes) ...
            Cliente cliente = (Cliente) cbClientes.getSelectedItem();
            Veiculo veiculo = (Veiculo) cbVeiculos.getSelectedItem();
            Funcionario funcionario = (Funcionario) cbFuncionarios.getSelectedItem();
            Servico servico = (Servico) cbServicos.getSelectedItem();

            if (cliente == null || veiculo == null || funcionario == null || servico == null) {
                JOptionPane.showMessageDialog(null, "Todos os campos devem ser selecionados!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int kmNecessaria = veiculo.getKmUltManut() + servico.getKmRecomendadoProximaManutencao();
            
            if(veiculo.getKmAtual() < kmNecessaria){
                int resposta = JOptionPane.showConfirmDialog(
                null, 
                "ATENÇÃO: O veículo ainda não atingiu a KM recomendada (" + kmNecessaria + " km).\nDeseja criar a Ordem de Serviço mesmo assim?", 
                "Confirmação de Regra de Negócio", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE
            );
            
                if (resposta == JOptionPane.NO_OPTION) {
                    JOptionPane.showMessageDialog(null, "Criação da Ordem de Serviço cancelada pelo usuário.", "Cancelado", JOptionPane.INFORMATION_MESSAGE);
                    return; // Sai do método Salvar
                }
            }
            
            OrdemServico novaOS = new OrdemServico();
            novaOS.setId(bdDad.geraIdOs());
            novaOS.setCliente(cliente);
            novaOS.setVeiculo(veiculo);
            novaOS.setFuncionario(funcionario);
            novaOS.setServico(servico);
            novaOS.setData(LocalDate.now());
            novaOS.setDescricaoAdicional(taDescricaoAdicional.getText());
            novaOS.setKmProximaManutencao(veiculo.calcularProxManut());

            // Tenta cadastrar a OS
            bdDad.cadastrarOrdemServico(novaOS);

            // Se o cadastro deu certo, atualiza a KM do veículo
            veiculo.setKmUltManut(veiculo.getKmAtual());

            JOptionPane.showMessageDialog(null, "Ordem de Serviço criada com sucesso! ID: " + novaOS.getId(), "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();

        } catch (OrdemServicoException ose) {
            JOptionPane.showMessageDialog(null, "Não foi possível criar a OS:\n" + ose.getMessage(), "Regra de Negócio Violada", JOptionPane.WARNING_MESSAGE);

        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(null, "Erro de Validação:\n" + iae.getMessage(), "Erro de Entrada", JOptionPane.ERROR_MESSAGE);

        } catch (Exception e) {           
            JOptionPane.showMessageDialog(null, "Ocorreu um erro inesperado ao salvar:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarMouseClicked

    private void btCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btCancelarMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btCancelarMouseClicked

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        carregarComboBoxes();
    }//GEN-LAST:event_formComponentShown

    // Método para centralizar as configurações
    private void configuracoesIniciais() {
        this.osEmEdicao = null; // Garante que estamos no modo "Novo"
        carregarComboBoxes();
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Apenas esta janela fecha
    }   

    // Método para carregar os dados
    private void carregarComboBoxes() {
        // --- Carregar Clientes ---
        // Usamos um DefaultComboBoxModel para ter mais controle
        DefaultComboBoxModel<Cliente> modelClientes = new DefaultComboBoxModel<>();
        for (Cliente c : bdDad.listarClientes()) {
            modelClientes.addElement(c);
        }
        cbClientes.setModel(modelClientes);

        // --- Carregar Veículos ---
        DefaultComboBoxModel<Veiculo> modelVeiculos = new DefaultComboBoxModel<>();
        modelVeiculos.addAll(bdDad.listarCarros());
        modelVeiculos.addAll(bdDad.listarMotos());
        modelVeiculos.addAll(bdDad.listarCaminhoes());
        cbVeiculos.setModel(modelVeiculos);

        // --- Carregar Funcionários ---
        DefaultComboBoxModel<Funcionario> modelFuncionarios = new DefaultComboBoxModel<>();
        for (Funcionario f : bdDad.listarFuncionarios()) {
            modelFuncionarios.addElement(f);
        }
        cbFuncionarios.setModel(modelFuncionarios);

        // --- Carregar Serviços ---
        DefaultComboBoxModel<Servico> modelServicos = new DefaultComboBoxModel<>();
        for (Servico s : bdDad.listarServicos()) {
            modelServicos.addElement(s);
        }
        cbServicos.setModel(modelServicos);
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCriaOs().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btSalvar;
    private javax.swing.JComboBox<Cliente> cbClientes;
    private javax.swing.JComboBox<Funcionario> cbFuncionarios;
    private javax.swing.JComboBox<Servico> cbServicos;
    private javax.swing.JComboBox<Veiculo> cbVeiculos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lbTitCriaOS;
    private javax.swing.JTextArea taDescricaoAdicional;
    // End of variables declaration//GEN-END:variables
}
