// Aluno: Higor Claro da Silva RA: 2717387

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormCadCarro extends javax.swing.JFrame {
    private static FormCadCarro cadCarUnic;
    private Carro car1 = new Carro();
    private BdDados bdDad = BdDados.geraBdSist();
    private String placaOriginalEmEdicao = null;
    private boolean modoEdicao = false;
    
    private FormCadCarro() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null); 
        enableCRUD(false, "");
    }
    
    // singleton
    public static FormCadCarro geraCadCar(){
        if(cadCarUnic == null){
            cadCarUnic = new FormCadCarro();
        }
        return cadCarUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitCarro = new javax.swing.JLabel();
        cxTextBuscar = new javax.swing.JTextField();
        btBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabCar = new javax.swing.JTable();
        btNovoCarro = new javax.swing.JButton();
        btAtualizarCarro = new javax.swing.JButton();
        btExcluirCarro = new javax.swing.JButton();
        lbPlaca = new javax.swing.JLabel();
        cxTextPlaca = new javax.swing.JTextField();
        lbModelo = new javax.swing.JLabel();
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
        cxTextPotencia = new javax.swing.JTextField();
        lbNumPort = new javax.swing.JLabel();
        lbTipOleo = new javax.swing.JLabel();
        cxTextNumPort = new javax.swing.JTextField();
        cxTextTipOleo = new javax.swing.JTextField();
        lbArCond = new javax.swing.JLabel();
        btCancelar = new javax.swing.JButton();
        btSalvar = new javax.swing.JButton();
        chBoxArCond = new javax.swing.JCheckBox();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lbTitCarro.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbTitCarro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitCarro.setText("CARROS");

        btBuscar.setText("Buscar");
        btBuscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btBuscarMouseClicked(evt);
            }
        });

        tabCar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Placa", "Modelo", "Marca", "Ano", "Cor", "Tipo Óleo", "Km Atual", "Km Últ. Manutenção", "Potência", "Núm. Portas", "Ar Cond."
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabCar);

        btNovoCarro.setText("Novo");
        btNovoCarro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btNovoCarroMouseClicked(evt);
            }
        });

        btAtualizarCarro.setText("Atualizar");
        btAtualizarCarro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btAtualizarCarroMouseClicked(evt);
            }
        });

        btExcluirCarro.setText("Excluir");
        btExcluirCarro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btExcluirCarroMouseClicked(evt);
            }
        });

        lbPlaca.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPlaca.setText("Placa:");

        lbModelo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbModelo.setText("Modelo:");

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

        lbNumPort.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNumPort.setText("Núm. Porta:");

        lbTipOleo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTipOleo.setText("Tip. Óleo:");

        lbArCond.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbArCond.setText("Ar Cond:");

        btCancelar.setText("Cancelar");
        btCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btCancelarMouseClicked(evt);
            }
        });

        btSalvar.setText("Salvar");
        btSalvar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSalvarMouseClicked(evt);
            }
        });

        chBoxArCond.setText("Possui ar condicionado");

        jButton1.setText("Menu Principal");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbTitCarro, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btNovoCarro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btAtualizarCarro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btExcluirCarro))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 728, Short.MAX_VALUE)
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
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(btCancelar)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(lbKmAtual)
                                                    .addComponent(lbKmUltManut)
                                                    .addComponent(lbPotencia)))
                                            .addComponent(lbArCond))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(chBoxArCond)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(cxTextKmAtual)
                                                .addComponent(cxTextUltManut)
                                                .addComponent(cxTextPotencia)
                                                .addComponent(cxTextNumPort, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(btSalvar)))))
                                .addComponent(jButton1))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(btBuscar)))
                .addGap(45, 45, 45))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitCarro)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cxTextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btBuscar)
                    .addComponent(jButton1))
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
                            .addComponent(lbNumPort)
                            .addComponent(cxTextNumPort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbArCond)
                            .addComponent(chBoxArCond))
                        .addGap(0, 21, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btNovoCarro)
                    .addComponent(btAtualizarCarro)
                    .addComponent(btExcluirCarro)
                    .addComponent(btCancelar)
                    .addComponent(btSalvar))
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btNovoCarroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btNovoCarroMouseClicked
        placaOriginalEmEdicao = null;
        JOptionPane.showInternalMessageDialog(null, "Informe os novos dados!", "Cadastro de Carros", JOptionPane.INFORMATION_MESSAGE);
        enableCRUD(true, "");
        cxTextPlaca.requestFocus();
    }//GEN-LAST:event_btNovoCarroMouseClicked

    private void btAtualizarCarroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btAtualizarCarroMouseClicked
        int posLin = tabCar.getSelectedRow();
        
        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um carro na tabela para atualizar!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        enableCRUD(true, cxTextBuscar.getText());
        try {
            Veiculo vei = bdDad.buscarVeiculoPorPlaca(tabCar.getModel().getValueAt(posLin, 0).toString());
            
            if(vei instanceof Carro car) {
                placaOriginalEmEdicao = car.getPlaca();
                cxTextPlaca.setText(car.getPlaca());
                cxTextModelo.setText(car.getModelo());
                cxTextMarca.setText(car.getMarca());
                cxTextAno.setText(String.valueOf(car.getAno()));
                cxTextCor.setText(car.getCor());
                cxTextTipOleo.setText(car.getTipoOleo());
                cxTextKmAtual.setText(String.valueOf(car.getKmAtual()));
                cxTextUltManut.setText(String.valueOf(car.getKmUltManut()));
                cxTextPotencia.setText(String.valueOf(car.getPotencia()));
                cxTextNumPort.setText(String.valueOf(car.getNumPortas()));
                chBoxArCond.setSelected(car.isPossuiArCond());
                
                modoEdicao = true;
            } else {
                JOptionPane.showMessageDialog(null, "O veículo selecionado não é um carro.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (PlacaException pe) {
            JOptionPane.showMessageDialog(null, "Erro na Placa: " + pe.getMessage(), "Verificação", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btAtualizarCarroMouseClicked

    private void btExcluirCarroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btExcluirCarroMouseClicked
        int posLin = tabCar.getSelectedRow();
        
        if(posLin == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um carro na tabela para excluir!", "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Veiculo vei = bdDad.buscarVeiculoPorPlaca(tabCar.getModel().getValueAt(tabCar.getSelectedRow(), 0).toString());
            
            if(vei instanceof Carro car){
                int resposta = JOptionPane.showConfirmDialog(
                    null, 
                    "Tem certeza que deseja excluir o dado com a placa: " + car.getPlaca()+ "?",
                    "Confirmação de Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
                
                if(resposta == JOptionPane.YES_OPTION){
                bdDad.removerCarro(car.getPlaca());
                JOptionPane.showMessageDialog(null, "Dado Excluído Com Sucesso!", "Operação Concluída", JOptionPane.INFORMATION_MESSAGE);
                
                }else{
                JOptionPane.showMessageDialog(null, "Exclusão Cancelada.", "Operação Cancelada", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "O veículo selecionado não é um carro.", "Erro", JOptionPane.ERROR_MESSAGE);
            } 
        } catch (PlacaException pe) {
            JOptionPane.showMessageDialog(null, "Erro na Placa: " + pe.getMessage(), "Validação", JOptionPane.ERROR_MESSAGE);
        }
        enableCRUD(false, "");
    }//GEN-LAST:event_btExcluirCarroMouseClicked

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
        int numPortas = Integer.parseInt(cxTextNumPort.getText());
        boolean possuiArCond = chBoxArCond.isSelected();

        // Verifica a lógica dos KMs antes de criar o objeto
        if (kmUltManut > kmAtual) {
            throw new IllegalArgumentException("A KM da última manutenção não pode ser maior que a KM atual.");
        }

        // Se a validação dos KMs passou, criamos e populamos o objeto
        Carro c = new Carro();
        c.setPlaca(placa);
        c.setModelo(modelo);
        c.setMarca(marca);
        c.setAno(ano);
        c.setCor(cor);
        c.setTipoOleo(tipoOleo);
        c.setKmAtual(kmAtual);
        c.setKmUltManut(kmUltManut);
        c.setPotencia(potencia);
        c.setNumPortas(numPortas);
        c.setPossuiArCond(possuiArCond);

        if (placaOriginalEmEdicao == null) {
            bdDad.cadastrarCarro(c);
            JOptionPane.showMessageDialog(null, "Carro cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } else {
            bdDad.atualizarCarro(placaOriginalEmEdicao, c);
            JOptionPane.showMessageDialog(null, "Carro atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }
        
        enableCRUD(false, "");

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Erro de Formato: Os campos 'Ano', 'Km', 'Potência' e 'Portas' devem ser números.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (PlacaException | IllegalArgumentException e) {
            // O catch de IllegalArgumentException já vai pegar o erro do KM que criamos!
            JOptionPane.showMessageDialog(null, "Erro de Validação: " + e.getMessage(), "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarMouseClicked

    private void btCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btCancelarMouseClicked
        placaOriginalEmEdicao = null;
        enableCRUD(false, "");
        JOptionPane.showMessageDialog(null, "Operação Cancelada!", "Operação", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btCancelarMouseClicked

    private void btBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btBuscarMouseClicked
        lisTab(cxTextBuscar.getText());
    }//GEN-LAST:event_btBuscarMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        setVisible(false);
    }//GEN-LAST:event_jButton1MouseClicked
     
    public void enableCRUD(boolean isEnabled, String termo){
        // os campos abaixo, devem ficar enabled = true na inicialização da tela
        tabCar.setEnabled(!isEnabled);
        btNovoCarro.setEnabled(!isEnabled);
        btAtualizarCarro.setEnabled(!isEnabled);
        btExcluirCarro.setEnabled(!isEnabled);
        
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
        cxTextNumPort.setEnabled(isEnabled);
        chBoxArCond.setEnabled(isEnabled);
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
        cxTextNumPort.setText(null);
        chBoxArCond.setSelected(false);
        btSalvar.setEnabled(isEnabled);
        btCancelar.setEnabled(isEnabled);
        
        lisTab(termo);
    }
    
    public void lisTab(String termo){
        DefaultTableModel modTab = (DefaultTableModel) tabCar.getModel();
        int posLin = 0;
        modTab.setRowCount(posLin);
      
        if(termo.isEmpty()){
            ArrayList<Carro> listaDeCarros = bdDad.listarCarros();
            
            if(listaDeCarros.isEmpty()){
                modTab.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Nenhum carro cadastrado no sistema.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for(Carro car : bdDad.listarCarros()){
            modTab.insertRow(posLin, new Object[]{car.getPlaca(), car.getModelo(), car.getMarca(), car.getAno(), car.getCor(), car.getTipoOleo(), car.getKmAtual(), car.getKmUltManut(), car.getPotencia(), car.getNumPortas(), car.isPossuiArCond()});
            posLin++;
            }
        }else{
            ArrayList<Carro> clientesBuscados = bdDad.buscarCarroGeral(termo);
            for(Carro car : bdDad.buscarCarroGeral(termo)){
            modTab.insertRow(posLin, new Object[]{car.getPlaca(), car.getModelo(), car.getMarca(), car.getAno(), car.getCor(), car.getTipoOleo(), car.getKmAtual(), car.getKmUltManut(), car.getPotencia(), car.getNumPortas(), car.isPossuiArCond()});
            posLin++;
            }
        }   
    }
    
    public int selecIndex(){
        return tabCar.getSelectedRow();
    }  
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCadCarro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAtualizarCarro;
    private javax.swing.JButton btBuscar;
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btExcluirCarro;
    private javax.swing.JButton btNovoCarro;
    private javax.swing.JButton btSalvar;
    private javax.swing.JCheckBox chBoxArCond;
    private javax.swing.JTextField cxTextAno;
    private javax.swing.JTextField cxTextBuscar;
    private javax.swing.JTextField cxTextCor;
    private javax.swing.JTextField cxTextKmAtual;
    private javax.swing.JTextField cxTextMarca;
    private javax.swing.JTextField cxTextModelo;
    private javax.swing.JTextField cxTextNumPort;
    private javax.swing.JTextField cxTextPlaca;
    private javax.swing.JTextField cxTextPotencia;
    private javax.swing.JTextField cxTextTipOleo;
    private javax.swing.JTextField cxTextUltManut;
    private javax.swing.JButton jButton1;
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
    private javax.swing.JLabel lbTitCarro;
    private javax.swing.JTable tabCar;
    // End of variables declaration//GEN-END:variables

}
