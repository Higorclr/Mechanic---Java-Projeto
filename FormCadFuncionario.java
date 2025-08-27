// Aluno: Higor Claro da Silva RA: 2717387

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormCadFuncionario extends javax.swing.JFrame {
    private static FormCadFuncionario cadFuncUnic;
    private Funcionario func1 = new Funcionario();
    private BdDados bdDad = BdDados.geraBdSist();
    private String cpfOriginalEmEdicao = null;
    private boolean modoEdicao = false;

    private FormCadFuncionario() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null); 
        enableCRUD(false, "");
    }
    
    // metodo singleton
    public static FormCadFuncionario geraCadFunc(){
        if(cadFuncUnic == null){
            cadFuncUnic = new FormCadFuncionario();
        }
        return cadFuncUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labTitleFunc = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabFunc = new javax.swing.JTable();
        lbIdFunc = new javax.swing.JLabel();
        lbSetIdFunc = new javax.swing.JLabel();
        lbNomeFunc = new javax.swing.JLabel();
        cxTextNomeFunc = new javax.swing.JTextField();
        lbCpfFunc = new javax.swing.JLabel();
        cxTextCpfFunc = new javax.swing.JTextField();
        lbTelefoneFunc = new javax.swing.JLabel();
        cxTextTelefoneFunc = new javax.swing.JTextField();
        lbEmailFunc = new javax.swing.JLabel();
        cxTextEmailFunc = new javax.swing.JTextField();
        lbCargo = new javax.swing.JLabel();
        cxTextCargo = new javax.swing.JTextField();
        lbSalario = new javax.swing.JLabel();
        cxTextSalario = new javax.swing.JTextField();
        btNovoFuncionario = new javax.swing.JButton();
        btAtualFuncionario = new javax.swing.JButton();
        btExcluirFuncionario = new javax.swing.JButton();
        btCancelarFuncionario = new javax.swing.JButton();
        btSalvarFuncionario = new javax.swing.JButton();
        cxTextBusca = new javax.swing.JTextField();
        btBusca = new javax.swing.JButton();
        btVoltarMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        labTitleFunc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labTitleFunc.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labTitleFunc.setText("FUNCIONÁRIOS");
        labTitleFunc.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        tabFunc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Id Funcionário", "Cpf", "Nome", "Telefone", "Email", "Cargo", "Salário"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabFunc);

        lbIdFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbIdFunc.setText("ID:");

        lbNomeFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNomeFunc.setText("Nome:");

        lbCpfFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCpfFunc.setText("Cpf:");

        lbTelefoneFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTelefoneFunc.setText("Telefone:");

        lbEmailFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbEmailFunc.setText("E-mail:");

        lbCargo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCargo.setText("Cargo:");

        lbSalario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbSalario.setText("Salário:");

        btNovoFuncionario.setText("Novo");
        btNovoFuncionario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btNovoFuncionarioMouseClicked(evt);
            }
        });

        btAtualFuncionario.setText("Atualizar");
        btAtualFuncionario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btAtualFuncionarioMouseClicked(evt);
            }
        });

        btExcluirFuncionario.setText("Excluir");
        btExcluirFuncionario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btExcluirFuncionarioMouseClicked(evt);
            }
        });

        btCancelarFuncionario.setText("Cancelar");
        btCancelarFuncionario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btCancelarFuncionarioMouseClicked(evt);
            }
        });

        btSalvarFuncionario.setText("Salvar");
        btSalvarFuncionario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarFuncionarioMouseClicked(evt);
            }
        });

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
            .addComponent(labTitleFunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbIdFunc)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbEmailFunc)
                                            .addComponent(lbCargo)
                                            .addComponent(lbSalario))
                                        .addGap(29, 29, 29))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbNomeFunc)
                                            .addComponent(lbCpfFunc)
                                            .addComponent(lbTelefoneFunc))
                                        .addGap(18, 18, 18)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(cxTextNomeFunc)
                                        .addComponent(cxTextCpfFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(cxTextTelefoneFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(cxTextSalario)
                                        .addComponent(cxTextCargo)
                                        .addComponent(cxTextEmailFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(btVoltarMenu, javax.swing.GroupLayout.Alignment.TRAILING)))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btNovoFuncionario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btAtualFuncionario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btExcluirFuncionario))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cxTextBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(btBusca)
                        .addGap(228, 228, 228)
                        .addComponent(lbSetIdFunc))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(679, 679, 679)
                        .addComponent(btCancelarFuncionario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btSalvarFuncionario)))
                .addGap(29, 29, 29))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labTitleFunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btVoltarMenu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbSetIdFunc))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cxTextBusca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btBusca)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbIdFunc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCpfFunc)
                            .addComponent(cxTextCpfFunc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbNomeFunc)
                            .addComponent(cxTextNomeFunc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbTelefoneFunc)
                            .addComponent(cxTextTelefoneFunc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbEmailFunc)
                            .addComponent(cxTextEmailFunc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCargo)
                            .addComponent(cxTextCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbSalario)
                            .addComponent(cxTextSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE))
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btNovoFuncionario)
                    .addComponent(btAtualFuncionario)
                    .addComponent(btExcluirFuncionario)
                    .addComponent(btCancelarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btSalvarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btNovoFuncionarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btNovoFuncionarioMouseClicked
        JOptionPane.showInternalMessageDialog(null, "Informe os novos dados!", "Cadastro de Funcionário", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(true, "");
        cxTextCpfFunc.requestFocus();
    }//GEN-LAST:event_btNovoFuncionarioMouseClicked

    private void btAtualFuncionarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btAtualFuncionarioMouseClicked
        int posLin = tabFunc.getSelectedRow();
        
        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um funcionário para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        enableCRUD(true, cxTextBusca.getText());
        try {
            Funcionario func = bdDad.buscarFuncionarioPorCpf(tabFunc.getModel().getValueAt(posLin, 1).toString());
            lbSetIdFunc.setText(String.valueOf(func.getIdFunc()));
            cxTextNomeFunc.setText(func.getNome());
            cxTextCpfFunc.setText(func.getCpf());
            cxTextTelefoneFunc.setText(func.getTelefone());
            cxTextEmailFunc.setText(func.getEmail());
            cxTextCargo.setText(func.getCargo());
            cxTextSalario.setText(String.valueOf(func.getSalario()));
            
            modoEdicao = true;
            cpfOriginalEmEdicao = func.getCpf(); // <- define o CPF original
        } catch (CpfException ce) {
            JOptionPane.showMessageDialog(null, "Erro no CPF: " + ce.getMessage(), "Verificação", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btAtualFuncionarioMouseClicked

    private void btExcluirFuncionarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btExcluirFuncionarioMouseClicked
        int posLin = tabFunc.getSelectedRow();
        
        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um funcionário para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // TODO add your handling code here:
            Funcionario func = bdDad.buscarFuncionarioPorCpf(tabFunc.getModel().getValueAt(tabFunc.getSelectedRow(), 1).toString());
            int resposta = JOptionPane.showConfirmDialog(
                    null, 
                    "Tem certeza que deseja excluir o dado com CPF: " + func.getCpf() + "?",
                    "Confirmação de Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
           
            if(resposta == JOptionPane.YES_OPTION){
                bdDad.removerFuncionario(func.getCpf());
                JOptionPane.showMessageDialog(null, "Dado Excluído Com Sucesso!");
            }
            else{
                JOptionPane.showMessageDialog(null, "Exclusão Cancelada.");
            }
        } catch (CpfException ce) {
            JOptionPane.showMessageDialog(null, "Erro no CPF: " + ce.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
        }
        enableCRUD(false, "");
    }//GEN-LAST:event_btExcluirFuncionarioMouseClicked

    private void btCancelarFuncionarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btCancelarFuncionarioMouseClicked
        JOptionPane.showMessageDialog(null, "Operação Cancelada!", "Operação", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(false, "");
    }//GEN-LAST:event_btCancelarFuncionarioMouseClicked

    private void btSalvarFuncionarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btSalvarFuncionarioMouseClicked
        Funcionario func = new Funcionario();
        
        try {
            func.setCpf(cxTextCpfFunc.getText());
        } catch (CpfException ce) {
            JOptionPane.showMessageDialog(null, "Erro no CPF: " + ce.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextCpfFunc.requestFocus();
            return;
        }
        
         try {
            func.setNome(cxTextNomeFunc.getText());
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(null, "Erro no nome: " + iae.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextNomeFunc.requestFocus();
            return;
        }

        try {
            func.setTelefone(cxTextTelefoneFunc.getText());
            func.setEmail(cxTextEmailFunc.getText());
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(null, "Erro: " + iae.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextTelefoneFunc.requestFocus();
            return;
        }
        
        try {
            func.setCargo(cxTextCargo.getText());
        } catch (IllegalArgumentException iae){
            JOptionPane.showMessageDialog(null, "Erro: " + iae.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextCargo.requestFocus();
            return;
        }
        
        try {
           func.setSalario(Double.valueOf(cxTextSalario.getText()));
        } catch (IllegalArgumentException iae) {
           JOptionPane.showMessageDialog(null, "Erro: " + iae.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextSalario.requestFocus();
            return;
        }

        // Tenta adicionar ao banco
        try {
            if(cpfOriginalEmEdicao == null) {
                BdDados.geraBdSist().cadastrarFuncionario(func);
                JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
            } else {
                bdDad.atualizarFuncionario(cpfOriginalEmEdicao, func);
                JOptionPane.showMessageDialog(null, "Funcionário atualizado com sucesso!");
                cpfOriginalEmEdicao = null;
            }
            
            limparCampos();
            enableCRUD(false, "");
            
        } catch (DupCpfException dce) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + dce.getMessage(), " Erro de CPF Duplicado!", JOptionPane.ERROR_MESSAGE);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarFuncionarioMouseClicked

    private void btBuscaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btBuscaMouseClicked
        lisTab(cxTextBusca.getText());
    }//GEN-LAST:event_btBuscaMouseClicked

    private void btVoltarMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btVoltarMenuMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btVoltarMenuMouseClicked

    public void enableCRUD(boolean isEnabled, String termo){
        // os campos abaixo, devem ficar enabled = true na inicialização da tela
        tabFunc.setEnabled(!isEnabled);
        btNovoFuncionario.setEnabled(!isEnabled);
        btAtualFuncionario.setEnabled(!isEnabled);
        btExcluirFuncionario.setEnabled(!isEnabled);
        
        //os campos abaixo, devem ficar enabled = true na inicialização do CRUD
        //a função se chama HABILITAR CRUD, logo, o parametro de referencia
        //é true para os campos abaixo
        cxTextNomeFunc.setEnabled(isEnabled);
        cxTextCpfFunc.setEnabled(isEnabled);
        cxTextTelefoneFunc.setEnabled(isEnabled);
        cxTextEmailFunc.setEnabled(isEnabled);
        cxTextCargo.setEnabled(isEnabled);
        cxTextSalario.setEnabled(isEnabled);
        btSalvarFuncionario.setEnabled(isEnabled);
        btCancelarFuncionario.setEnabled(isEnabled);
        
        //limpa os campos de texto
        lbSetIdFunc.setText(null);
        cxTextNomeFunc.setText(null);
        cxTextCpfFunc.setText(null);
        cxTextTelefoneFunc.setText(null);
        cxTextEmailFunc.setText(null);
        cxTextCargo.setText(null);
        cxTextSalario.setText(null);
        
        lisTab(termo);
    }
    
    public void lisTab(String termo){
        DefaultTableModel modTab = (DefaultTableModel) tabFunc.getModel();
        int posLin = 0;
        modTab.setRowCount(posLin);
      
        if(termo.isEmpty()){
            ArrayList<Funcionario> listaDeFuncionarios = bdDad.listarFuncionarios();
            
            if(listaDeFuncionarios.isEmpty()){
                modTab.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Nenhum funcionário cadastrado no sistema.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for(Funcionario f : bdDad.listarFuncionarios()){
            modTab.insertRow(posLin, new Object[]{f.getIdFunc(), f.getCpf(), f.getNome(), f.getTelefone(), f.getEmail(), f.getCargo(), f.getSalario()});
            posLin++;
            }
        }else{
            ArrayList<Funcionario> funcionariosBuscados = bdDad.buscarFuncionarioGeral(termo);
            for(Funcionario f : bdDad.buscarFuncionarioGeral(termo)){
            modTab.insertRow(posLin, new Object[]{f.getIdFunc(), f.getCpf(), f.getNome(), f.getTelefone(), f.getEmail(), f.getCargo(), f.getSalario()});
            posLin++;
            }
        }
        
    }
    
    public int selecIndex(){
        return tabFunc.getSelectedRow();
    }
    
    private void limparCampos() {
    cxTextNomeFunc.setText("");
    cxTextCpfFunc.setText("");
    cxTextTelefoneFunc.setText("");
    cxTextEmailFunc.setText("");
    cxTextCargo.setText("");
    cxTextSalario.setText("");
    cpfOriginalEmEdicao = null;
    cxTextCpfFunc.requestFocus();
}
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCadFuncionario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAtualFuncionario;
    private javax.swing.JButton btBusca;
    private javax.swing.JButton btCancelarFuncionario;
    private javax.swing.JButton btExcluirFuncionario;
    private javax.swing.JButton btNovoFuncionario;
    private javax.swing.JButton btSalvarFuncionario;
    private javax.swing.JButton btVoltarMenu;
    private javax.swing.JTextField cxTextBusca;
    private javax.swing.JTextField cxTextCargo;
    private javax.swing.JTextField cxTextCpfFunc;
    private javax.swing.JTextField cxTextEmailFunc;
    private javax.swing.JTextField cxTextNomeFunc;
    private javax.swing.JTextField cxTextSalario;
    private javax.swing.JTextField cxTextTelefoneFunc;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labTitleFunc;
    private javax.swing.JLabel lbCargo;
    private javax.swing.JLabel lbCpfFunc;
    private javax.swing.JLabel lbEmailFunc;
    private javax.swing.JLabel lbIdFunc;
    private javax.swing.JLabel lbNomeFunc;
    private javax.swing.JLabel lbSalario;
    private javax.swing.JLabel lbSetIdFunc;
    private javax.swing.JLabel lbTelefoneFunc;
    private javax.swing.JTable tabFunc;
    // End of variables declaration//GEN-END:variables
}