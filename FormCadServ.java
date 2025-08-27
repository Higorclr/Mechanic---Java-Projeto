// Aluno: Higor Claro da Silva RA: 2717387

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormCadServ extends javax.swing.JFrame {
    private static FormCadServ cadServUnic;
    private Servico serv1 = new Servico();
    private BdDados bdDad = BdDados.geraBdSist();
    private int idOriginalEmEdicao = 0;
    private boolean modoEdicao = false;

    private FormCadServ() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null); 
        enableCRUD(false, "");
    }
    
    // singleton
    public static FormCadServ geraCadServ(){
        if(cadServUnic == null){
            cadServUnic = new FormCadServ();
        }
        return cadServUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbNome = new javax.swing.JLabel();
        btMenuPrincipal = new javax.swing.JButton();
        lbTitServico = new javax.swing.JLabel();
        cxTextNome = new javax.swing.JTextField();
        lbDescricao = new javax.swing.JLabel();
        lbPrecoBase = new javax.swing.JLabel();
        cxTextPrecoBase = new javax.swing.JTextField();
        lbKmProxManut = new javax.swing.JLabel();
        cxTextKmProxManut = new javax.swing.JTextField();
        cxTextBuscar = new javax.swing.JTextField();
        btBuscar = new javax.swing.JButton();
        btCancelar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabServ = new javax.swing.JTable();
        btSalvar = new javax.swing.JButton();
        btNovoServico = new javax.swing.JButton();
        btAtualizarServico = new javax.swing.JButton();
        btExcluirServico = new javax.swing.JButton();
        lbIdServ = new javax.swing.JLabel();
        lbSetIdServ = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lbNome.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNome.setText("Nome:");

        btMenuPrincipal.setText("Menu Principal");
        btMenuPrincipal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btMenuPrincipalMouseClicked(evt);
            }
        });

        lbTitServico.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbTitServico.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitServico.setText("SERVIÇOS");

        lbDescricao.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbDescricao.setText("Descrição:");

        lbPrecoBase.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPrecoBase.setText("Preço Base:");

        lbKmProxManut.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbKmProxManut.setText("Recomendação Futura:");

        btBuscar.setText("Buscar");
        btBuscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btBuscarMouseClicked(evt);
            }
        });

        btCancelar.setText("Cancelar");
        btCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btCancelarMouseClicked(evt);
            }
        });

        tabServ.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Serviço", "Nome", "Descrição", "Preço Base", "Km Recomendado Próx. Manutenção"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabServ);

        btSalvar.setText("Salvar");
        btSalvar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarMouseClicked(evt);
            }
        });

        btNovoServico.setText("Novo");
        btNovoServico.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btNovoServicoMouseClicked(evt);
            }
        });

        btAtualizarServico.setText("Atualizar");
        btAtualizarServico.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btAtualizarServicoMouseClicked(evt);
            }
        });

        btExcluirServico.setText("Excluir");
        btExcluirServico.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btExcluirServicoMouseClicked(evt);
            }
        });

        lbIdServ.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbIdServ.setText("ID Serviço:");

        lbSetIdServ.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbTitServico, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(btBuscar)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btNovoServico)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btAtualizarServico)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btExcluirServico))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 612, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(btMenuPrincipal)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addComponent(lbPrecoBase)
                                                            .addComponent(lbKmProxManut))
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                            .addComponent(cxTextPrecoBase)
                                                            .addComponent(cxTextKmProxManut, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addComponent(lbIdServ)
                                                            .addComponent(lbNome)
                                                            .addComponent(lbDescricao))
                                                        .addGap(130, 130, 130)
                                                        .addComponent(lbSetIdServ, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addGap(49, 49, 49))))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                            .addGap(163, 163, 163)
                                            .addComponent(cxTextNome, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(18, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btCancelar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btSalvar)
                                .addGap(106, 106, 106))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitServico)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btBuscar)
                    .addComponent(btMenuPrincipal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbIdServ)
                            .addComponent(lbSetIdServ, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 18, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cxTextNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbNome))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbDescricao))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(lbPrecoBase)
                                .addGap(8, 8, 8)
                                .addComponent(lbKmProxManut))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cxTextPrecoBase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(cxTextKmProxManut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btCancelar)
                            .addComponent(btSalvar)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btNovoServico)
                    .addComponent(btAtualizarServico)
                    .addComponent(btExcluirServico))
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btMenuPrincipalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btMenuPrincipalMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btMenuPrincipalMouseClicked

    private void btBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btBuscarMouseClicked
        lisTab(cxTextBuscar.getText());
    }//GEN-LAST:event_btBuscarMouseClicked

    private void btCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btCancelarMouseClicked
        enableCRUD(false, "");
        JOptionPane.showMessageDialog(null, "Operação Cancelada!", "Operação", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btCancelarMouseClicked

    private void btSalvarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btSalvarMouseClicked
        if (!btSalvar.isEnabled()) return;

        Servico serv = new Servico();
        
        try {
            serv.setNome(cxTextNome.getText());
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(null, "Erro no Nome: " + iae.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextNome.requestFocus();
            return;
        }
        
         try {
            serv.setDescricao(jTextArea1.getText());
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(null, "Erro na Descrição: " + iae.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextNome.requestFocus();
            return;
        }

        try {
            serv.setPrecoBase(Double.parseDouble(cxTextPrecoBase.getText()));
            serv.setKmRecomendadoProximaManutencao(Integer.parseInt(cxTextKmProxManut.getText()));
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Erro: Os campos 'Preço Base' e 'Km Recomendado Próxima Manutenção' devem ser números.", "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextPrecoBase.requestFocus();
            return;
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
            cxTextPrecoBase.requestFocus();
            return;
        }

        // Tenta adicionar ao banco
        try {
            if(idOriginalEmEdicao == 0) {
                BdDados.geraBdSist().cadastrarServico(serv);
                JOptionPane.showMessageDialog(null, "Serviço cadastrado com sucesso!");
            } else {
                bdDad.atualizarServico(idOriginalEmEdicao, serv);
                JOptionPane.showMessageDialog(null, "Serviço atualizado com sucesso!");
                idOriginalEmEdicao = 0;
            }
            
            enableCRUD(false, "");

        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarMouseClicked

    private void btNovoServicoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btNovoServicoMouseClicked
        idOriginalEmEdicao = 0;
        JOptionPane.showInternalMessageDialog(null, "Informe os novos dados!", "Cadastro de Serviços", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(true, "");
        cxTextNome.requestFocus();
    }//GEN-LAST:event_btNovoServicoMouseClicked

    private void btAtualizarServicoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btAtualizarServicoMouseClicked
        int posLin = tabServ.getSelectedRow();

        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um serviço na tabela para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        enableCRUD(true, cxTextBuscar.getText());
        try {
            int idSelec = Integer.parseInt(tabServ.getModel().getValueAt(posLin, 0).toString());
            Servico serv = bdDad.buscarServicoPorId(idSelec);

            idOriginalEmEdicao = serv.getId();
            lbSetIdServ.setText(String.valueOf(serv.getId()));
            cxTextNome.setText(serv.getNome());
            jTextArea1.setText(serv.getDescricao());
            cxTextPrecoBase.setText(String.valueOf(serv.getPrecoBase()));
            cxTextKmProxManut.setText(String.valueOf(serv.getKmRecomendadoProximaManutencao()));

            modoEdicao = true;
            
        } catch (ServicoException se) {
            JOptionPane.showMessageDialog(null, "Erro no Serviço: " + se.getMessage(), "Verificação", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btAtualizarServicoMouseClicked

    private void btExcluirServicoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btExcluirServicoMouseClicked
        int posLin = tabServ.getSelectedRow();

        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um serviço na tabela para excluir!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Servico serv = bdDad.buscarServicoPorId(tabServ.getModel().getValueAt(tabServ.getSelectedRow(), 0).hashCode());
            
            int resposta = JOptionPane.showConfirmDialog(
                null,
                "Tem certeza que deseja excluir o serviço com o ID: " + serv.getId()+ "?",
                "Confirmação de Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

            if(resposta == JOptionPane.YES_OPTION){
                bdDad.removerServico(serv.getId());
                JOptionPane.showMessageDialog(null, "Dado Excluído Com Sucesso!", "Operação Concluída", JOptionPane.INFORMATION_MESSAGE);

            }else{
                JOptionPane.showMessageDialog(null, "Exclusão Cancelada.", "Operação Cancelada", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (ServicoException se) {
            JOptionPane.showMessageDialog(null, "Erro no Serviço: " + se.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
        }
        enableCRUD(false, "");
    }//GEN-LAST:event_btExcluirServicoMouseClicked
    
    public void enableCRUD(boolean isEnabled, String termo){
        // os campos abaixo, devem ficar enabled = true na inicialização da tela
        tabServ.setEnabled(!isEnabled);
        btNovoServico.setEnabled(!isEnabled);
        btAtualizarServico.setEnabled(!isEnabled);
        btExcluirServico.setEnabled(!isEnabled);
        
        //os campos abaixo, devem ficar enabled = true na inicialização do CRUD
        //a função se chama HABILITAR CRUD, logo, o parametro de referencia
        //é true para os campos abaixo
        cxTextNome.setEnabled(isEnabled);
        jTextArea1.setEnabled(isEnabled);
        cxTextPrecoBase.setEnabled(isEnabled);
        cxTextKmProxManut.setEnabled(isEnabled);
        btSalvar.setEnabled(isEnabled);
        btCancelar.setEnabled(isEnabled);
        
        //limpa os campos de texto
        lbSetIdServ.setText(null);
        cxTextNome.setText(null);
        jTextArea1.setText(null);
        cxTextPrecoBase.setText(null);
        cxTextKmProxManut.setText(null);
        btSalvar.setEnabled(isEnabled);
        btCancelar.setEnabled(isEnabled);
        
        lisTab(termo);
    }
    
    public void lisTab(String termo){
        DefaultTableModel modTab = (DefaultTableModel) tabServ.getModel();
        int posLin = 0;
        modTab.setRowCount(posLin);
      
        if(termo.isEmpty()){
            ArrayList<Servico> listaDeServicos = bdDad.listarServicos();
            
            if(listaDeServicos.isEmpty()){
                modTab.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Nenhum serviço cadastrado no sistema.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for(Servico s : bdDad.listarServicos()){
            modTab.insertRow(posLin, new Object[]{s.getId(), s.getNome(), s.getDescricao(), s.getPrecoBase(), s.getKmRecomendadoProximaManutencao()});
            posLin++;
            }
        }else{
            ArrayList<Servico> servicosBuscados = bdDad.buscarServicoGeral(termo);
            for(Servico s : bdDad.buscarServicoGeral(termo)){
            modTab.insertRow(posLin, new Object[]{s.getId(), s.getNome(), s.getDescricao(), s.getPrecoBase(), s.getKmRecomendadoProximaManutencao()});
            posLin++;
            }
        }
    }
   
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCadServ().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAtualizarServico;
    private javax.swing.JButton btBuscar;
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btExcluirServico;
    private javax.swing.JButton btMenuPrincipal;
    private javax.swing.JButton btNovoServico;
    private javax.swing.JButton btSalvar;
    private javax.swing.JTextField cxTextBuscar;
    private javax.swing.JTextField cxTextKmProxManut;
    private javax.swing.JTextField cxTextNome;
    private javax.swing.JTextField cxTextPrecoBase;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lbDescricao;
    private javax.swing.JLabel lbIdServ;
    private javax.swing.JLabel lbKmProxManut;
    private javax.swing.JLabel lbNome;
    private javax.swing.JLabel lbPrecoBase;
    private javax.swing.JLabel lbSetIdServ;
    private javax.swing.JLabel lbTitServico;
    private javax.swing.JTable tabServ;
    // End of variables declaration//GEN-END:variables
}
