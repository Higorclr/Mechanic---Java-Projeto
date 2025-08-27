// Aluno: Higor Claro da Silva RA: 2717387

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormCadCam extends javax.swing.JFrame {
    private static FormCadCam cadCamUnic;
    private Caminhao cam1 = new Caminhao();
    private BdDados bdDad = BdDados.geraBdSist();
    private String placaOriginalEmEdicao = null;
    private boolean modoEdicao = false;
    
    public FormCadCam() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null); 
        enableCRUD(false, "");
    }

    // singleton
    public static FormCadCam geraCadCam(){
        if(cadCamUnic == null){
            cadCamUnic = new FormCadCam();
        }
        return cadCamUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitCaminhao = new javax.swing.JLabel();
        cxTextUltManut = new javax.swing.JTextField();
        lbPotencia = new javax.swing.JLabel();
        cxTextPotencia = new javax.swing.JTextField();
        lbNumEix = new javax.swing.JLabel();
        lbTipOleo = new javax.swing.JLabel();
        cxTextNumEix = new javax.swing.JTextField();
        cxTextTipOleo = new javax.swing.JTextField();
        cxTextBuscar = new javax.swing.JTextField();
        lbCapCarga = new javax.swing.JLabel();
        btBuscar = new javax.swing.JButton();
        btCancelar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabCam = new javax.swing.JTable();
        btSalvar = new javax.swing.JButton();
        btNovoCaminhao = new javax.swing.JButton();
        btAtualizarCaminhao = new javax.swing.JButton();
        btExcluirCaminhao = new javax.swing.JButton();
        lbPlaca = new javax.swing.JLabel();
        cxTextPlaca = new javax.swing.JTextField();
        lbModelo = new javax.swing.JLabel();
        btMenuPrincipal = new javax.swing.JButton();
        cxTextModelo = new javax.swing.JTextField();
        lbMarca = new javax.swing.JLabel();
        cxTextMarca = new javax.swing.JTextField();
        lbAno = new javax.swing.JLabel();
        cxTextAno = new javax.swing.JTextField();
        lbCor = new javax.swing.JLabel();
        cxTextCor = new javax.swing.JTextField();
        lbKmAtual = new javax.swing.JLabel();
        cxTextKmAtual = new javax.swing.JTextField();
        lbKmUltManut = new javax.swing.JLabel();
        cxTextCapCarga = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lbTitCaminhao.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbTitCaminhao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitCaminhao.setText("CAMINHÃO");

        lbPotencia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPotencia.setText("Potência:");

        lbNumEix.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNumEix.setText("Núm. Eixos:");

        lbTipOleo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTipOleo.setText("Tip. Óleo:");

        lbCapCarga.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCapCarga.setText("Cap. Carga:");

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

        tabCam.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Placa", "Modelo", "Marca", "Ano", "Cor", "Tipo Óleo", "Km Atual", "Km Últ. Manutenção", "Potência", "Núm. Eixos", "Cap. Carga"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabCam);

        btSalvar.setText("Salvar");
        btSalvar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarMouseClicked(evt);
            }
        });

        btNovoCaminhao.setText("Novo");
        btNovoCaminhao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btNovoCaminhaoMouseClicked(evt);
            }
        });

        btAtualizarCaminhao.setText("Atualizar");
        btAtualizarCaminhao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btAtualizarCaminhaoMouseClicked(evt);
            }
        });

        btExcluirCaminhao.setText("Excluir");
        btExcluirCaminhao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btExcluirCaminhaoMouseClicked(evt);
            }
        });

        lbPlaca.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPlaca.setText("Placa:");

        lbModelo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbModelo.setText("Modelo:");

        btMenuPrincipal.setText("Menu Principal");
        btMenuPrincipal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btMenuPrincipalMouseClicked(evt);
            }
        });

        lbMarca.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbMarca.setText("Marca:");

        lbAno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbAno.setText("Ano:");

        lbCor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCor.setText("Cor:");

        lbKmAtual.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbKmAtual.setText("Km Atual:");

        lbKmUltManut.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbKmUltManut.setText("Km Últ. Manut:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbTitCaminhao, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 728, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btNovoCaminhao)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btAtualizarCaminhao)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btExcluirCaminhao)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbNumEix)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(lbPlaca)
                                                .addComponent(lbModelo)
                                                .addComponent(lbMarca)
                                                .addComponent(lbAno)
                                                .addComponent(lbCor))
                                            .addGap(55, 55, 55)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(cxTextPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(cxTextModelo)
                                                    .addComponent(cxTextMarca)
                                                    .addComponent(cxTextAno)
                                                    .addComponent(cxTextCor, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(lbTipOleo)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(cxTextTipOleo, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(lbKmAtual)
                                                    .addComponent(lbKmUltManut)
                                                    .addComponent(lbPotencia)
                                                    .addComponent(lbCapCarga))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(cxTextKmAtual)
                                                    .addComponent(cxTextUltManut)
                                                    .addComponent(cxTextPotencia)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addComponent(cxTextNumEix, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addComponent(cxTextCapCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGap(0, 0, Short.MAX_VALUE)))))
                                        .addComponent(btMenuPrincipal)))
                                .addContainerGap(45, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btCancelar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btSalvar)
                                .addGap(158, 158, 158))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitCaminhao)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btBuscar)
                    .addComponent(btMenuPrincipal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbPlaca)
                            .addComponent(cxTextPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbModelo)
                            .addComponent(cxTextModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbMarca)
                            .addComponent(cxTextMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbAno)
                            .addComponent(cxTextAno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCor)
                            .addComponent(cxTextCor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbTipOleo)
                            .addComponent(cxTextTipOleo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbKmAtual)
                            .addComponent(cxTextKmAtual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbKmUltManut)
                            .addComponent(cxTextUltManut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbPotencia)
                            .addComponent(cxTextPotencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbNumEix)
                            .addComponent(cxTextNumEix, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCapCarga)
                            .addComponent(cxTextCapCarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 20, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btNovoCaminhao)
                    .addComponent(btAtualizarCaminhao)
                    .addComponent(btExcluirCaminhao)
                    .addComponent(btCancelar)
                    .addComponent(btSalvar))
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btBuscarMouseClicked
        lisTab(cxTextBuscar.getText());
    }//GEN-LAST:event_btBuscarMouseClicked

    private void btCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btCancelarMouseClicked
        placaOriginalEmEdicao = null;
        enableCRUD(false, "");
        JOptionPane.showMessageDialog(null, "Operação Cancelada!", "Operação", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btCancelarMouseClicked

    private void btSalvarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btSalvarMouseClicked
        if (!btSalvar.isEnabled()) return;

        try {
            // Primeiro, pegamos os valores dos campos de texto
            String placa = cxTextPlaca.getText();
            String modelo = cxTextModelo.getText();
            String marca = cxTextMarca.getText();
            int ano = Integer.parseInt(cxTextAno.getText());
            String cor = cxTextCor.getText();
            String tipoOleo = cxTextTipOleo.getText();
            int kmAtual = Integer.parseInt(cxTextKmAtual.getText());
            int kmUltManut = Integer.parseInt(cxTextUltManut.getText());
            int potencia = Integer.parseInt(cxTextPotencia.getText());
            int numEixos = Integer.parseInt(cxTextNumEix.getText());
            double capacCarga = Double.parseDouble(cxTextCapCarga.getText());

            // Verifica a lógica dos KMs antes de criar o objeto
            if (kmUltManut > kmAtual) {
                throw new IllegalArgumentException("A KM da última manutenção não pode ser maior que a KM atual.");
            }

            // Se a validação dos KMs passou, criamos e populamos o objeto
            Caminhao cm = new Caminhao();
            cm.setPlaca(placa);
            cm.setModelo(modelo);
            cm.setMarca(marca);
            cm.setAno(ano);
            cm.setCor(cor);
            cm.setTipoOleo(tipoOleo);
            cm.setKmAtual(kmAtual);
            cm.setKmUltManut(kmUltManut);
            cm.setPotencia(potencia);
            cm.setNumEixos(numEixos);
            cm.setCapacidadeCarga(capacCarga);

            if (placaOriginalEmEdicao == null) {
                bdDad.cadastrarCaminhao(cm);
                JOptionPane.showMessageDialog(null, "Caminhão cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                bdDad.atualizarCaminhao(placaOriginalEmEdicao, cm);
                JOptionPane.showMessageDialog(null, "Caminhão atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }

            enableCRUD(false, "");

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Erro de Formato: Os campos 'Ano', 'Km', 'Potência', 'Eixos' e 'Capacidade de Carga' devem ser números.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (PlacaException | IllegalArgumentException e) {
            // O catch de IllegalArgumentException já vai pegar o erro do KM que criamos!
            JOptionPane.showMessageDialog(null, "Erro de Validação: " + e.getMessage(), "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarMouseClicked

    private void btNovoCaminhaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btNovoCaminhaoMouseClicked
        placaOriginalEmEdicao = null;
        JOptionPane.showInternalMessageDialog(null, "Informe os novos dados!", "Cadastro de Caminhões", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(true, "");
        cxTextPlaca.requestFocus();
    }//GEN-LAST:event_btNovoCaminhaoMouseClicked

    private void btAtualizarCaminhaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btAtualizarCaminhaoMouseClicked
        int posLin = tabCam.getSelectedRow();

        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um caminhão na tabela para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        enableCRUD(true, cxTextBuscar.getText());
        try {
            Veiculo vei = bdDad.buscarVeiculoPorPlaca(tabCam.getModel().getValueAt(posLin, 0).toString());

            if(vei instanceof Caminhao cam) {
                placaOriginalEmEdicao = cam.getPlaca();
                cxTextPlaca.setText(cam.getPlaca());
                cxTextModelo.setText(cam.getModelo());
                cxTextMarca.setText(cam.getMarca());
                cxTextAno.setText(String.valueOf(cam.getAno()));
                cxTextCor.setText(cam.getCor());
                cxTextTipOleo.setText(cam.getTipoOleo());
                cxTextKmAtual.setText(String.valueOf(cam.getKmAtual()));
                cxTextUltManut.setText(String.valueOf(cam.getKmUltManut()));
                cxTextPotencia.setText(String.valueOf(cam.getPotencia()));
                cxTextNumEix.setText(String.valueOf(cam.getNumEixos()));
                cxTextCapCarga.setText(String.valueOf(cam.getCapacidadeCarga()));

                modoEdicao = true;
            } else {
                JOptionPane.showMessageDialog(null, "O veículo selecionado não é um caminhão.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (PlacaException pe) {
            JOptionPane.showMessageDialog(null, "Erro na Placa: " + pe.getMessage(), "Verificação", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btAtualizarCaminhaoMouseClicked

    private void btExcluirCaminhaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btExcluirCaminhaoMouseClicked
        int posLin = tabCam.getSelectedRow();

        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um caminhão na tabela para excluir!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Veiculo vei = bdDad.buscarVeiculoPorPlaca(tabCam.getModel().getValueAt(tabCam.getSelectedRow(), 0).toString());

            if(vei instanceof Caminhao cam){
                int resposta = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja excluir o dado com a placa: " + cam.getPlaca()+ "?",
                    "Confirmação de Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

                if(resposta == JOptionPane.YES_OPTION){
                    bdDad.removerCaminhao(cam.getPlaca());
                    JOptionPane.showMessageDialog(null, "Dado Excluído Com Sucesso!", "Operação Concluída", JOptionPane.INFORMATION_MESSAGE);

                }else{
                    JOptionPane.showMessageDialog(null, "Exclusão Cancelada.", "Operação Cancelada", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "O veículo selecionado não é um caminhão.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (PlacaException pe) {
            JOptionPane.showMessageDialog(null, "Erro na Placa: " + pe.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
        }
        enableCRUD(false, "");
    }//GEN-LAST:event_btExcluirCaminhaoMouseClicked

    private void btMenuPrincipalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btMenuPrincipalMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btMenuPrincipalMouseClicked

    public void enableCRUD(boolean isEnabled, String termo){
        // os campos abaixo, devem ficar enabled = true na inicialização da tela
        tabCam.setEnabled(!isEnabled);
        btNovoCaminhao.setEnabled(!isEnabled);
        btAtualizarCaminhao.setEnabled(!isEnabled);
        btExcluirCaminhao.setEnabled(!isEnabled);
        
        //os campos abaixo, devem ficar enabled = true na inicialização do CRUD
        //a função se chama HABILITAR CRUD, logo, o parametro de referencia
        //é true para os campos abaixo
        cxTextPlaca.setEnabled(isEnabled);
        cxTextModelo.setEnabled(isEnabled);
        cxTextMarca.setEnabled(isEnabled);
        cxTextAno.setEnabled(isEnabled);
        cxTextCor.setEnabled(isEnabled);
        cxTextTipOleo.setEnabled(isEnabled);
        cxTextKmAtual.setEnabled(isEnabled);
        cxTextUltManut.setEnabled(isEnabled);
        cxTextPotencia.setEnabled(isEnabled);
        cxTextNumEix.setEnabled(isEnabled);
        cxTextCapCarga.setEnabled(isEnabled);
        btSalvar.setEnabled(isEnabled);
        btCancelar.setEnabled(isEnabled);
        
        //limpa os campos de texto
        cxTextPlaca.setText(null);
        cxTextModelo.setText(null);
        cxTextMarca.setText(null);
        cxTextAno.setText(null);
        cxTextCor.setText(null);
        cxTextTipOleo.setText(null);
        cxTextKmAtual.setText(null);
        cxTextUltManut.setText(null);
        cxTextPotencia.setText(null);
        cxTextNumEix.setText(null);
        cxTextCapCarga.setText(null);
        btSalvar.setEnabled(isEnabled);
        btCancelar.setEnabled(isEnabled);
        
        lisTab(termo);
    }
    
    public void lisTab(String termo){
        DefaultTableModel modTab = (DefaultTableModel) tabCam.getModel();
        int posLin = 0;
        modTab.setRowCount(posLin);
      
        if(termo.isEmpty()){
            ArrayList<Caminhao> listaDeCaminhao = bdDad.listarCaminhoes();
            
            if(listaDeCaminhao.isEmpty()){
                modTab.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Nenhum caminhão cadastrado no sistema.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for(Caminhao cam : bdDad.listarCaminhoes()){
            modTab.insertRow(posLin, new Object[]{cam.getPlaca(), cam.getModelo(), cam.getMarca(), cam.getAno(), cam.getCor(), cam.getTipoOleo(), cam.getKmAtual(), cam.getKmUltManut(), cam.getPotencia(), cam.getNumEixos(), cam.getCapacidadeCarga()});
            posLin++;
            }
        }else{
            ArrayList<Caminhao> clientesBuscados = bdDad.buscarCaminhaoGeral(termo);
            for(Caminhao cam : bdDad.buscarCaminhaoGeral(termo)){
            modTab.insertRow(posLin, new Object[]{cam.getPlaca(), cam.getModelo(), cam.getMarca(), cam.getAno(), cam.getCor(), cam.getTipoOleo(), cam.getKmAtual(), cam.getKmUltManut(), cam.getPotencia(), cam.getNumEixos(), cam.getCapacidadeCarga()});
            posLin++;
            }
        } 
    }
    
    public int selecIndex(){
        return tabCam.getSelectedRow();
    } 
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormCadCam.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormCadCam.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormCadCam.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormCadCam.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCadCam().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAtualizarCaminhao;
    private javax.swing.JButton btBuscar;
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btExcluirCaminhao;
    private javax.swing.JButton btMenuPrincipal;
    private javax.swing.JButton btNovoCaminhao;
    private javax.swing.JButton btSalvar;
    private javax.swing.JTextField cxTextAno;
    private javax.swing.JTextField cxTextBuscar;
    private javax.swing.JTextField cxTextCapCarga;
    private javax.swing.JTextField cxTextCor;
    private javax.swing.JTextField cxTextKmAtual;
    private javax.swing.JTextField cxTextMarca;
    private javax.swing.JTextField cxTextModelo;
    private javax.swing.JTextField cxTextNumEix;
    private javax.swing.JTextField cxTextPlaca;
    private javax.swing.JTextField cxTextPotencia;
    private javax.swing.JTextField cxTextTipOleo;
    private javax.swing.JTextField cxTextUltManut;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbAno;
    private javax.swing.JLabel lbCapCarga;
    private javax.swing.JLabel lbCor;
    private javax.swing.JLabel lbKmAtual;
    private javax.swing.JLabel lbKmUltManut;
    private javax.swing.JLabel lbMarca;
    private javax.swing.JLabel lbModelo;
    private javax.swing.JLabel lbNumEix;
    private javax.swing.JLabel lbPlaca;
    private javax.swing.JLabel lbPotencia;
    private javax.swing.JLabel lbTipOleo;
    private javax.swing.JLabel lbTitCaminhao;
    private javax.swing.JTable tabCam;
    // End of variables declaration//GEN-END:variables
}
