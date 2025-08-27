// Aluno: Higor Claro da Silva RA: 2717387

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

// método singleton
public class FormCadCliente extends javax.swing.JFrame {
    private static FormCadCliente cadCliUnic;
    private Cliente cli1 = new Cliente();
    private BdDados bdDad = BdDados.geraBdSist();
    private String cpfOriginalEmEdicao = null;
    private boolean modoEdicao = false;

    private FormCadCliente() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null); 
        enableCRUD(false, "");
    }
    
    //método singleton
    public static FormCadCliente geraCadCli(){
        if(cadCliUnic == null){
            cadCliUnic = new FormCadCliente();
        }
        return cadCliUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabCliente = new javax.swing.JTable();
        labTitleCli = new javax.swing.JLabel();
        btNovoCliente = new javax.swing.JButton();
        btAtualCliente = new javax.swing.JButton();
        btExcluirCliente = new javax.swing.JButton();
        btSalvarCliente = new javax.swing.JButton();
        lbNome = new javax.swing.JLabel();
        lbCpf = new javax.swing.JLabel();
        cxTextNome = new javax.swing.JTextField();
        cxTextCpf = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        cxTextTelefone = new javax.swing.JTextField();
        lbEmailCli = new javax.swing.JLabel();
        cxTextEmail = new javax.swing.JTextField();
        btCancelarCliente = new javax.swing.JButton();
        lbId = new javax.swing.JLabel();
        lbSetIdCli = new javax.swing.JLabel();
        cxTextBusca = new javax.swing.JTextField();
        btBusca = new javax.swing.JButton();
        btVoltarMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(750, 400));

        tabCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id Cliente", "Cpf", "Nome", "Telefone", "E-mail"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabCliente);

        labTitleCli.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labTitleCli.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labTitleCli.setText("CLIENTES");
        labTitleCli.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        btNovoCliente.setText("Novo");
        btNovoCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btNovoClienteMouseClicked(evt);
            }
        });

        btAtualCliente.setText("Atualizar");
        btAtualCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btAtualClienteMouseClicked(evt);
            }
        });

        btExcluirCliente.setText("Excluir");
        btExcluirCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btExcluirClienteMouseClicked(evt);
            }
        });

        btSalvarCliente.setText("Salvar");
        btSalvarCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarClienteMouseClicked(evt);
            }
        });

        lbNome.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNome.setText("Nome:");

        lbCpf.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCpf.setText("Cpf:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Telefone:");

        lbEmailCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbEmailCli.setText("E-mail:");

        btCancelarCliente.setText("Cancelar");
        btCancelarCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btCancelarClienteMouseClicked(evt);
            }
        });

        lbId.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbId.setText("ID:");

        lbSetIdCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btBusca.setText("Buscar");
        btBusca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btBuscaMouseClicked(evt);
            }
        });

        btVoltarMenu.setText("Menu Principal");
        btVoltarMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btVoltarMenuMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labTitleCli, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btNovoCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btAtualCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btExcluirCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btCancelarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btSalvarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cxTextBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(btBusca))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel1)
                                            .addComponent(lbEmailCli))
                                        .addComponent(lbId))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(6, 6, 6)
                                            .addComponent(lbSetIdCli, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(cxTextTelefone, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                                        .addGroup(layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(cxTextEmail))))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lbNome, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(cxTextNome))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lbCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(cxTextCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btVoltarMenu))))
                .addGap(21, 21, 21))
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jLabel1, lbCpf, lbEmailCli, lbNome});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(labTitleCli, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cxTextBusca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btBusca)
                    .addComponent(btVoltarMenu))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbId)
                            .addComponent(lbSetIdCli, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCpf)
                            .addComponent(cxTextCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbNome)
                            .addComponent(cxTextNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cxTextTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cxTextEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbEmailCli)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btNovoCliente)
                    .addComponent(btAtualCliente)
                    .addComponent(btExcluirCliente)
                    .addComponent(btCancelarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btSalvarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabel1, lbCpf, lbEmailCli, lbNome});

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {cxTextCpf, cxTextNome, cxTextTelefone});

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btNovoClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btNovoClienteMouseClicked
        JOptionPane.showInternalMessageDialog(null, "Informe os novos dados!", "Cadastro de Cliente", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(true, "");
        cxTextCpf.requestFocus();
    }//GEN-LAST:event_btNovoClienteMouseClicked

    private void btAtualClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btAtualClienteMouseClicked
        int posLin = tabCliente.getSelectedRow();
        
        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um cliente na tabela para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        enableCRUD(true, cxTextBusca.getText());
        try {
            Cliente cli = bdDad.buscarClientePorCpf(tabCliente.getModel().getValueAt(posLin, 1).toString());
            lbSetIdCli.setText(String.valueOf(cli.getIdCliente()));
            cxTextNome.setText(cli.getNome());
            cxTextCpf.setText(cli.getCpf());
            cxTextTelefone.setText(cli.getTelefone());
            cxTextEmail.setText(cli.getEmail());
            
            modoEdicao = true;
            cpfOriginalEmEdicao = cli.getCpf(); // <- define o CPF original
        } catch (CpfException ce) {
            JOptionPane.showMessageDialog(null, "Erro no CPF: " + ce.getMessage(), "Verificação", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btAtualClienteMouseClicked

    private void btSalvarClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btSalvarClienteMouseClicked
        Cliente cli = new Cliente();
        
        try {
            cli.setCpf(cxTextCpf.getText());
        } catch (CpfException ce) {
            JOptionPane.showMessageDialog(null, "Erro no CPF: " + ce.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextCpf.requestFocus();
            return;
        }
        
         try {
            cli.setNome(cxTextNome.getText());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Erro no nome: " + e.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextNome.requestFocus();
            return;
        }

        try {
            cli.setTelefone(cxTextTelefone.getText());
            cli.setEmail(cxTextEmail.getText());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextTelefone.requestFocus();
            return;
        }

        // Tenta adicionar ao banco
        try {
            if(cpfOriginalEmEdicao == null) {
                BdDados.geraBdSist().cadastrarCliente(cli);
                JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");
            } else {
                bdDad.atualizarCliente(cpfOriginalEmEdicao, cli);
                JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso!");
                cpfOriginalEmEdicao = null;
            }
            
            limparCampos();
            enableCRUD(false, "");
            
        } catch (DupCpfException dce) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + dce.getMessage(), " Erro de CPF Duplicado!", JOptionPane.ERROR_MESSAGE);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarClienteMouseClicked

    private void btCancelarClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btCancelarClienteMouseClicked
        JOptionPane.showMessageDialog(null, "Operação Cancelada!", "Operação", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(false, "");
    }//GEN-LAST:event_btCancelarClienteMouseClicked

    private void btExcluirClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btExcluirClienteMouseClicked
        int posLin = tabCliente.getSelectedRow();
        
        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um cliente na tabela para excluir!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Cliente cli = bdDad.buscarClientePorCpf(tabCliente.getModel().getValueAt(tabCliente.getSelectedRow(), 1).toString());
            int resposta = JOptionPane.showConfirmDialog(
                    null, 
                    "Tem certeza que deseja excluir o dado com CPF: " + cli.getCpf() + "?",
                    "Confirmação de Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
           
            if(resposta == JOptionPane.YES_OPTION){
                bdDad.removerCliente(cli.getCpf());
                JOptionPane.showMessageDialog(null, "Dado Excluído Com Sucesso!", "Operação Concluída", JOptionPane.INFORMATION_MESSAGE);
            }
            else{
                JOptionPane.showMessageDialog(null, "Exclusão Cancelada.", "Operação Cancelada", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (CpfException ce) {
            JOptionPane.showMessageDialog(null, "Erro no CPF: " + ce.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
        }
        enableCRUD(false, "");
    }//GEN-LAST:event_btExcluirClienteMouseClicked

    private void btBuscaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btBuscaMouseClicked
        lisTab(cxTextBusca.getText());
    }//GEN-LAST:event_btBuscaMouseClicked

    private void btVoltarMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btVoltarMenuMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btVoltarMenuMouseClicked

    public void enableCRUD(boolean isEnabled, String termo){
        // os campos abaixo, devem ficar enabled = true na inicialização da tela
        tabCliente.setEnabled(!isEnabled);
        btNovoCliente.setEnabled(!isEnabled);
        btAtualCliente.setEnabled(!isEnabled);
        btExcluirCliente.setEnabled(!isEnabled);
        
        //os campos abaixo, devem ficar enabled = true na inicialização do CRUD
        //a função se chama HABILITAR CRUD, logo, o parametro de referencia
        //é true para os campos abaixo
        cxTextNome.setEnabled(isEnabled);
        cxTextCpf.setEnabled(isEnabled);
        cxTextTelefone.setEnabled(isEnabled);
        cxTextEmail.setEnabled(isEnabled);
        btSalvarCliente.setEnabled(isEnabled);
        btCancelarCliente.setEnabled(isEnabled);
        
        //limpa os campos de texto
        lbSetIdCli.setText(null);
        cxTextNome.setText(null);
        cxTextCpf.setText(null);
        cxTextTelefone.setText(null);
        cxTextEmail.setText(null);
        
        lisTab(termo);
    }
    
    public void lisTab(String termo){
        DefaultTableModel modTab = (DefaultTableModel) tabCliente.getModel();
        int posLin = 0;
        modTab.setRowCount(posLin);
      
        if(termo.isEmpty()){
            ArrayList<Cliente> listaDeClientes = bdDad.listarClientes();
            
            if(listaDeClientes.isEmpty()){
                modTab.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Nenhum cliente cadastrado no sistema.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for(Cliente c : bdDad.listarClientes()){
            modTab.insertRow(posLin, new Object[]{c.getIdCliente(), c.getCpf(), c.getNome(), c.getTelefone(), c.getEmail()});
            posLin++;
            }
        }else{
            ArrayList<Cliente> clientesBuscados = bdDad.buscarClienteGeral(termo);
            for(Cliente c : bdDad.buscarClienteGeral(termo)){
            modTab.insertRow(posLin, new Object[]{c.getIdCliente(), c.getCpf(), c.getNome(), c.getTelefone(), c.getEmail()});
            posLin++;
            }
        }
    }
    
    public int selecIndex(){
        return tabCliente.getSelectedRow();
    }
    
    private void limparCampos() {
    cxTextNome.setText("");
    cxTextCpf.setText("");
    cxTextTelefone.setText("");
    cxTextEmail.setText("");
    lbSetIdCli.setText("");
    cpfOriginalEmEdicao = null;
    cxTextCpf.requestFocus();
}

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCadCliente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAtualCliente;
    private javax.swing.JButton btBusca;
    private javax.swing.JButton btCancelarCliente;
    private javax.swing.JButton btExcluirCliente;
    private javax.swing.JButton btNovoCliente;
    private javax.swing.JButton btSalvarCliente;
    private javax.swing.JButton btVoltarMenu;
    private javax.swing.JTextField cxTextBusca;
    private javax.swing.JTextField cxTextCpf;
    private javax.swing.JTextField cxTextEmail;
    private javax.swing.JTextField cxTextNome;
    private javax.swing.JTextField cxTextTelefone;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labTitleCli;
    private javax.swing.JLabel lbCpf;
    private javax.swing.JLabel lbEmailCli;
    private javax.swing.JLabel lbId;
    private javax.swing.JLabel lbNome;
    private javax.swing.JLabel lbSetIdCli;
    private javax.swing.JTable tabCliente;
    // End of variables declaration//GEN-END:variables
}