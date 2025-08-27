// Aluno: Higor Claro da Silva RA: 2717387

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormCadMoto extends javax.swing.JFrame {
    private static FormCadMoto cadMotUnic;
    private Moto mot1 = new Moto();
    private BdDados bdDad = BdDados.geraBdSist();
    private String placaOriginalEmEdicao = null;
    private boolean modoEdicao = false;

    private FormCadMoto() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        enableCRUD(false, "");
    }
    
    // singleton
    public static FormCadMoto geraCadMot(){
        if(cadMotUnic == null){
            cadMotUnic = new FormCadMoto();
        }
        return cadMotUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitMoto = new javax.swing.JLabel();
        cxTextCilin = new javax.swing.JTextField();
        cxTextTipOleo = new javax.swing.JTextField();
        btAtualizarMoto = new javax.swing.JButton();
        lbArCond = new javax.swing.JLabel();
        btExcluirMoto = new javax.swing.JButton();
        btCancelar = new javax.swing.JButton();
        lbPlaca = new javax.swing.JLabel();
        btSalvar = new javax.swing.JButton();
        cxTextPlaca = new javax.swing.JTextField();
        chBoxPartElet = new javax.swing.JCheckBox();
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
        cxTextUltManut = new javax.swing.JTextField();
        lbPotencia = new javax.swing.JLabel();
        cxTextBuscar = new javax.swing.JTextField();
        cxTextPotencia = new javax.swing.JTextField();
        btBuscar = new javax.swing.JButton();
        lbNumPort = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabMot = new javax.swing.JTable();
        lbTipOleo = new javax.swing.JLabel();
        btNovaMoto = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1100, 470));

        lbTitMoto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbTitMoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitMoto.setText("MOTOS");

        btAtualizarMoto.setText("Atualizar");
        btAtualizarMoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btAtualizarMotoMouseClicked(evt);
            }
        });

        lbArCond.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbArCond.setText("Partida Elétrica:");

        btExcluirMoto.setText("Excluir");
        btExcluirMoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btExcluirMotoMouseClicked(evt);
            }
        });

        btCancelar.setText("Cancelar");
        btCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btCancelarMouseClicked(evt);
            }
        });

        lbPlaca.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPlaca.setText("Placa:");

        btSalvar.setText("Salvar");
        btSalvar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarMouseClicked(evt);
            }
        });

        chBoxPartElet.setText("Possui partida elétrica");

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

        lbPotencia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPotencia.setText("Potência:");

        btBuscar.setText("Buscar");
        btBuscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btBuscarMouseClicked(evt);
            }
        });

        lbNumPort.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNumPort.setText("Cilindrada:");

        tabMot.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Placa", "Modelo", "Marca", "Ano", "Cor", "Tipo Óleo", "Km Atual", "Km Últ. Manutenção", "Potência", "Cilindrada", "Partida Elétrica"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabMot);

        lbTipOleo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTipOleo.setText("Tip. Óleo:");

        btNovaMoto.setText("Novo");
        btNovaMoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btNovaMotoMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbTitMoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(btBuscar)
                                .addGap(516, 516, 516)
                                .addComponent(btMenuPrincipal)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 728, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbNumPort)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(lbPlaca)
                                                .addComponent(lbModelo)
                                                .addComponent(lbMarca)
                                                .addComponent(lbAno)
                                                .addComponent(lbCor))
                                            .addGap(43, 43, 43))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbTipOleo)
                                            .addComponent(lbKmAtual)
                                            .addComponent(lbKmUltManut)
                                            .addComponent(lbPotencia)
                                            .addComponent(lbArCond))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(chBoxPartElet)
                                    .addComponent(cxTextCilin, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextPotencia, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextUltManut, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextKmAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextTipOleo, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextCor, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextAno, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cxTextPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(45, 45, 45))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btNovaMoto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btAtualizarMoto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btExcluirMoto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btCancelar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btSalvar)
                        .addGap(158, 158, 158))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitMoto)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btBuscar)
                    .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btMenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbPlaca)
                        .addGap(8, 8, 8)
                        .addComponent(lbModelo)
                        .addGap(8, 8, 8)
                        .addComponent(lbMarca)
                        .addGap(8, 8, 8)
                        .addComponent(lbAno)
                        .addGap(8, 8, 8)
                        .addComponent(lbCor)
                        .addGap(8, 8, 8)
                        .addComponent(lbTipOleo)
                        .addGap(8, 8, 8)
                        .addComponent(lbKmAtual)
                        .addGap(8, 8, 8)
                        .addComponent(lbKmUltManut)
                        .addGap(8, 8, 8)
                        .addComponent(lbPotencia)
                        .addGap(8, 8, 8)
                        .addComponent(lbNumPort)
                        .addGap(8, 8, 8)
                        .addComponent(lbArCond))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cxTextPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextAno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextCor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextTipOleo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextKmAtual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextUltManut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextPotencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxTextCilin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chBoxPartElet))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 322, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btCancelar)
                    .addComponent(btSalvar)
                    .addComponent(btNovaMoto)
                    .addComponent(btAtualizarMoto)
                    .addComponent(btExcluirMoto))
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btAtualizarMotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btAtualizarMotoMouseClicked
        int posLin = tabMot.getSelectedRow();

        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione uma moto na tabela para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        enableCRUD(true, cxTextBuscar.getText());
        try {
            Veiculo vei = bdDad.buscarVeiculoPorPlaca(tabMot.getModel().getValueAt(posLin, 0).toString());

            if(vei instanceof Moto mot) {
                placaOriginalEmEdicao = mot.getPlaca();
                cxTextPlaca.setText(mot.getPlaca());
                cxTextModelo.setText(mot.getModelo());
                cxTextMarca.setText(mot.getMarca());
                cxTextAno.setText(String.valueOf(mot.getAno()));
                cxTextCor.setText(mot.getCor());
                cxTextTipOleo.setText(mot.getTipoOleo());
                cxTextKmAtual.setText(String.valueOf(mot.getKmAtual()));
                cxTextUltManut.setText(String.valueOf(mot.getKmUltManut()));
                cxTextPotencia.setText(String.valueOf(mot.getPotencia()));
                cxTextCilin.setText(String.valueOf(mot.getCilindrada()));
                chBoxPartElet.setSelected(mot.isPartidaEletrica());

                modoEdicao = true;
            } else {
                JOptionPane.showMessageDialog(null, "O veículo selecionado não é uma moto.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (PlacaException pe) {
            JOptionPane.showMessageDialog(null, "Erro na Placa: " + pe.getMessage(), "Verificação", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btAtualizarMotoMouseClicked

    private void btExcluirMotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btExcluirMotoMouseClicked
        int posLin = tabMot.getSelectedRow();

        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione uma moto na tabela para excluir!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Veiculo vei = bdDad.buscarVeiculoPorPlaca(tabMot.getModel().getValueAt(tabMot.getSelectedRow(), 0).toString());

            if(vei instanceof Moto car){
                int resposta = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja excluir o dado com a placa: " + car.getPlaca()+ "?",
                    "Confirmação de Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

                if(resposta == JOptionPane.YES_OPTION){
                    bdDad.removerMoto(car.getPlaca());
                    JOptionPane.showMessageDialog(null, "Dado Excluído Com Sucesso!", "Operação Concluída", JOptionPane.INFORMATION_MESSAGE);

                }else{
                    JOptionPane.showMessageDialog(null, "Exclusão Cancelada.", "Operação Cancelada", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "O veículo selecionado não é uma moto.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (PlacaException pe) {
            JOptionPane.showMessageDialog(null, "Erro na Placa: " + pe.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
        }
        enableCRUD(false, "");
    }//GEN-LAST:event_btExcluirMotoMouseClicked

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
            int cilindrada = Integer.parseInt(cxTextCilin.getText());
            boolean partidaEletrica = chBoxPartElet.isSelected();

            // Verifica a lógica dos KMs antes de criar o objeto
            if (kmUltManut > kmAtual) {
                throw new IllegalArgumentException("A KM da última manutenção não pode ser maior que a KM atual.");
            }

            // Se a validação dos KMs passou, criamos e populamos o objeto
            Moto m = new Moto();
            m.setPlaca(placa);
            m.setModelo(modelo);
            m.setMarca(marca);
            m.setAno(ano);
            m.setCor(cor);
            m.setTipoOleo(tipoOleo);
            m.setKmAtual(kmAtual);
            m.setKmUltManut(kmUltManut);
            m.setPotencia(potencia);
            m.setCilindrada(cilindrada);
            m.setPartidaEletrica(partidaEletrica);

            if (placaOriginalEmEdicao == null) {
                bdDad.cadastrarMoto(m);
                JOptionPane.showMessageDialog(null, "Moto cadastrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                bdDad.atualizarMoto(placaOriginalEmEdicao, m);
                JOptionPane.showMessageDialog(null, "Moto atualizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }

            enableCRUD(false, "");

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Erro de Formato: Os campos 'Ano', 'Km', 'Potência' e 'Cilindrada' devem ser números.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (PlacaException | IllegalArgumentException e) {
            // O catch de IllegalArgumentException já vai pegar o erro do KM que criamos!
            JOptionPane.showMessageDialog(null, "Erro de Validação: " + e.getMessage(), "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarMouseClicked

    private void btMenuPrincipalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btMenuPrincipalMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btMenuPrincipalMouseClicked

    private void btNovaMotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btNovaMotoMouseClicked
        placaOriginalEmEdicao = null;
        JOptionPane.showInternalMessageDialog(null, "Informe os novos dados!", "Cadastro de Motos", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(true, "");
        cxTextPlaca.requestFocus();
    }//GEN-LAST:event_btNovaMotoMouseClicked

    private void btBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btBuscarMouseClicked
        lisTab(cxTextBuscar.getText());
    }//GEN-LAST:event_btBuscarMouseClicked
    
    public void enableCRUD(boolean isEnabled, String termo){
        // os campos abaixo, devem ficar enabled = true na inicialização da tela
        tabMot.setEnabled(!isEnabled);
        btNovaMoto.setEnabled(!isEnabled);
        btAtualizarMoto.setEnabled(!isEnabled);
        btExcluirMoto.setEnabled(!isEnabled);
        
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
        cxTextCilin.setEnabled(isEnabled);
        chBoxPartElet.setEnabled(isEnabled);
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
        cxTextCilin.setText(null);
        chBoxPartElet.setSelected(false);
        btSalvar.setEnabled(isEnabled);
        btCancelar.setEnabled(isEnabled);
        
        lisTab(termo);
    }
    
    public void lisTab(String termo){
        DefaultTableModel modTab = (DefaultTableModel) tabMot.getModel();
        int posLin = 0;
        modTab.setRowCount(posLin);
      
        if(termo.isEmpty()){
            ArrayList<Moto> listaDeMotos = bdDad.listarMotos();
            
            if(listaDeMotos.isEmpty()){
                modTab.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Nenhuma moto cadastrado no sistema.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for(Moto mot : bdDad.listarMotos()){
            modTab.insertRow(posLin, new Object[]{mot.getPlaca(), mot.getModelo(), mot.getMarca(), mot.getAno(),  mot.getCor(), mot.getTipoOleo(), mot.getKmAtual(), mot.getKmUltManut(), mot.getPotencia(), mot.getCilindrada(), mot.isPartidaEletrica()});
            posLin++;
            }
        }else{
            ArrayList<Moto> motosBuscadas = bdDad.buscarMotoGeral(termo);
            for(Moto mot : bdDad.buscarMotoGeral(termo)){
            modTab.insertRow(posLin, new Object[]{mot.getPlaca(), mot.getModelo(), mot.getMarca(), mot.getAno(),  mot.getCor(), mot.getTipoOleo(), mot.getKmAtual(), mot.getKmUltManut(), mot.getPotencia(), mot.getCilindrada(), mot.isPartidaEletrica()});
            posLin++;
            }
        }  
    }
   
    public int selecIndex(){
        return tabMot.getSelectedRow();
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
            java.util.logging.Logger.getLogger(FormCadMoto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormCadMoto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormCadMoto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormCadMoto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCadMoto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAtualizarMoto;
    private javax.swing.JButton btBuscar;
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btExcluirMoto;
    private javax.swing.JButton btMenuPrincipal;
    private javax.swing.JButton btNovaMoto;
    private javax.swing.JButton btSalvar;
    private javax.swing.JCheckBox chBoxPartElet;
    private javax.swing.JTextField cxTextAno;
    private javax.swing.JTextField cxTextBuscar;
    private javax.swing.JTextField cxTextCilin;
    private javax.swing.JTextField cxTextCor;
    private javax.swing.JTextField cxTextKmAtual;
    private javax.swing.JTextField cxTextMarca;
    private javax.swing.JTextField cxTextModelo;
    private javax.swing.JTextField cxTextPlaca;
    private javax.swing.JTextField cxTextPotencia;
    private javax.swing.JTextField cxTextTipOleo;
    private javax.swing.JTextField cxTextUltManut;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbAno;
    private javax.swing.JLabel lbArCond;
    private javax.swing.JLabel lbCor;
    private javax.swing.JLabel lbKmAtual;
    private javax.swing.JLabel lbKmUltManut;
    private javax.swing.JLabel lbMarca;
    private javax.swing.JLabel lbModelo;
    private javax.swing.JLabel lbNumPort;
    private javax.swing.JLabel lbPlaca;
    private javax.swing.JLabel lbPotencia;
    private javax.swing.JLabel lbTipOleo;
    private javax.swing.JLabel lbTitMoto;
    private javax.swing.JTable tabMot;
    // End of variables declaration//GEN-END:variables
}
