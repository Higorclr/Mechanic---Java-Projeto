
import java.awt.CardLayout;
import java.awt.Dimension;
import java.time.format.DateTimeFormatter;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

// Aluno: Higor Claro da Silva RA 2717387

// por se tratar de um relatório maleável, optei por não utilizar o Singleton APENAS nessa
public class FormRelOrdServ extends javax.swing.JFrame {
    private final OrdemServico osDetalhada;
    
    public FormRelOrdServ(OrdemServico osRecebida) {
        initComponents();
        this.osDetalhada = osRecebida;
        panelContEsp.add(panelCarro, "card_carro");
        panelContEsp.add(panelMoto, "card_moto");
        panelContEsp.add(panelCaminhao, "card_caminhao");
        
        //this.setSize(600, 700);
        preencherDados();
        configuracaoFinalDaTela();
    }
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelPrincipalRolagem = new javax.swing.JScrollPane();
        panelPrincipal = new javax.swing.JPanel();
        lbTitRelOS = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lbIdOS = new javax.swing.JLabel();
        lbSetIdOS = new javax.swing.JLabel();
        lbData = new javax.swing.JLabel();
        lbSetData = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        lbDadosCliente = new javax.swing.JLabel();
        lbNomeCli = new javax.swing.JLabel();
        lbCpfCli = new javax.swing.JLabel();
        lbSetNomeCli = new javax.swing.JLabel();
        lbSetCpfCli = new javax.swing.JLabel();
        lbTelefoneCli = new javax.swing.JLabel();
        lbSetTelefoneCli = new javax.swing.JLabel();
        lbEmailCli = new javax.swing.JLabel();
        lbSetEmailCli = new javax.swing.JLabel();
        lbSetIdClie = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        lbTelefoneFunc = new javax.swing.JLabel();
        lbSetTelefoneFunc = new javax.swing.JLabel();
        lbEmailFunc = new javax.swing.JLabel();
        lbSetCargoFunc = new javax.swing.JLabel();
        lbSetIdFunc = new javax.swing.JLabel();
        lbDadosVeiculo = new javax.swing.JLabel();
        lbNomeFunc = new javax.swing.JLabel();
        lbCpfFunc = new javax.swing.JLabel();
        lbSetNomeFunc = new javax.swing.JLabel();
        lbSetCpfFunc = new javax.swing.JLabel();
        lbCargoFunc = new javax.swing.JLabel();
        lbSetEmailFunc = new javax.swing.JLabel();
        lbDadosFunc1 = new javax.swing.JLabel();
        lbPlacaVei = new javax.swing.JLabel();
        lbSetPlacaVei = new javax.swing.JLabel();
        lbMarcaVei = new javax.swing.JLabel();
        lbSetMarca = new javax.swing.JLabel();
        lbModelo = new javax.swing.JLabel();
        lbSetModelo = new javax.swing.JLabel();
        lbEmailFunc1 = new javax.swing.JLabel();
        lbSetAno = new javax.swing.JLabel();
        lbCor = new javax.swing.JLabel();
        lbSetCor = new javax.swing.JLabel();
        lbCor1 = new javax.swing.JLabel();
        lbSetKmUltManut = new javax.swing.JLabel();
        lbEmailFunc2 = new javax.swing.JLabel();
        lbSetKmAtual = new javax.swing.JLabel();
        lbTipOleo = new javax.swing.JLabel();
        lbSetTipoOleo = new javax.swing.JLabel();
        lbPotencia = new javax.swing.JLabel();
        lbSetPotencia = new javax.swing.JLabel();
        lbEmailFunc3 = new javax.swing.JLabel();
        lbCor2 = new javax.swing.JLabel();
        panelContEsp = new javax.swing.JPanel();
        panelCarro = new javax.swing.JPanel();
        lbSetArCond = new javax.swing.JLabel();
        lbArCond = new javax.swing.JLabel();
        lbNumPort = new javax.swing.JLabel();
        lbSetNumPort = new javax.swing.JLabel();
        panelCaminhao = new javax.swing.JPanel();
        lbSetCapCarga = new javax.swing.JLabel();
        lbCapCarga = new javax.swing.JLabel();
        lbNumEixos = new javax.swing.JLabel();
        lbSetNumEix = new javax.swing.JLabel();
        panelMoto = new javax.swing.JPanel();
        lbSetPartElet = new javax.swing.JLabel();
        lbPartElet = new javax.swing.JLabel();
        lbCilindrada = new javax.swing.JLabel();
        lbSetCilindrada = new javax.swing.JLabel();
        jSeparator6 = new javax.swing.JSeparator();
        lbDadosServico = new javax.swing.JLabel();
        lbServico = new javax.swing.JLabel();
        lbSetServico = new javax.swing.JLabel();
        lbDescAdic = new javax.swing.JLabel();
        lbSetDescAdic = new javax.swing.JLabel();
        lbKmProxManut = new javax.swing.JLabel();
        lbSetModelo1 = new javax.swing.JLabel();
        lbSetKmProxManut = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jSeparator5 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setAutoRequestFocus(false);

        PanelPrincipalRolagem.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        PanelPrincipalRolagem.setMaximumSize(new java.awt.Dimension(1000, 1000));
        PanelPrincipalRolagem.setPreferredSize(new java.awt.Dimension(1000, 1000));

        panelPrincipal.setFocusTraversalPolicyProvider(true);
        panelPrincipal.setPreferredSize(new java.awt.Dimension(1000, 1000));

        lbTitRelOS.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbTitRelOS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitRelOS.setText("RELATÓRIO ORDEM DE SERVIÇO");

        lbIdOS.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbIdOS.setText("ID da Ordem de Serviço:");

        lbSetIdOS.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbData.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbData.setText("Data:");

        lbSetData.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbDadosCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbDadosCliente.setText("DADOS DO CLIENTE");

        lbNomeCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNomeCli.setText("Nome:");

        lbCpfCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCpfCli.setText("CPF:");

        lbSetNomeCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbSetCpfCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbTelefoneCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTelefoneCli.setText("Telefone:");

        lbSetTelefoneCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbEmailCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbEmailCli.setText("E-mail:");

        lbSetEmailCli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbSetIdClie.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbTelefoneFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTelefoneFunc.setText("Telefone:");

        lbSetTelefoneFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbEmailFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbEmailFunc.setText("E-mail:");

        lbSetCargoFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbSetIdFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbDadosVeiculo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbDadosVeiculo.setText("DADOS DO VEÍCULO");

        lbNomeFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNomeFunc.setText("Nome:");

        lbCpfFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCpfFunc.setText("CPF:");

        lbSetNomeFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbSetCpfFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbCargoFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCargoFunc.setText("Cargo:");

        lbSetEmailFunc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbDadosFunc1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbDadosFunc1.setText("DADOS DO FUNCIONÁRIO");

        lbPlacaVei.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPlacaVei.setText("Placa:");

        lbSetPlacaVei.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbMarcaVei.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbMarcaVei.setText("Marca:");

        lbSetMarca.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbModelo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbModelo.setText("Modelo:");

        lbSetModelo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbEmailFunc1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbEmailFunc1.setText("Ano:");

        lbSetAno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbCor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCor.setText("Cor:");

        lbSetCor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbCor1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCor1.setText("Km Última Manutenção:");

        lbSetKmUltManut.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbEmailFunc2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbEmailFunc2.setText("Km Atual:");

        lbSetKmAtual.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbTipOleo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTipOleo.setText("Tipo Óleo:");

        lbSetTipoOleo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbPotencia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPotencia.setText("Potência:");

        lbSetPotencia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbEmailFunc3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbCor2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        panelContEsp.setLayout(new java.awt.CardLayout());

        lbSetArCond.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbArCond.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbArCond.setText("Ar Condicionado:");

        lbNumPort.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNumPort.setText("Número de Portas:");

        lbSetNumPort.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout panelCarroLayout = new javax.swing.GroupLayout(panelCarro);
        panelCarro.setLayout(panelCarroLayout);
        panelCarroLayout.setHorizontalGroup(
            panelCarroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCarroLayout.createSequentialGroup()
                .addGroup(panelCarroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelCarroLayout.createSequentialGroup()
                        .addComponent(lbArCond, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbSetArCond, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelCarroLayout.createSequentialGroup()
                        .addComponent(lbNumPort)
                        .addGap(18, 18, 18)
                        .addComponent(lbSetNumPort, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 47, Short.MAX_VALUE))
        );
        panelCarroLayout.setVerticalGroup(
            panelCarroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCarroLayout.createSequentialGroup()
                .addComponent(lbNumPort)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbArCond))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCarroLayout.createSequentialGroup()
                .addComponent(lbSetNumPort, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addComponent(lbSetArCond, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        panelContEsp.add(panelCarro, "card2");

        lbSetCapCarga.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbCapCarga.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCapCarga.setText("Capacidade de Carga:");

        lbNumEixos.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbNumEixos.setText("Número de Eixos:");

        lbSetNumEix.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout panelCaminhaoLayout = new javax.swing.GroupLayout(panelCaminhao);
        panelCaminhao.setLayout(panelCaminhaoLayout);
        panelCaminhaoLayout.setHorizontalGroup(
            panelCaminhaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCaminhaoLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(panelCaminhaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelCaminhaoLayout.createSequentialGroup()
                        .addComponent(lbCapCarga)
                        .addGap(18, 18, 18)
                        .addComponent(lbSetCapCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelCaminhaoLayout.createSequentialGroup()
                        .addComponent(lbNumEixos)
                        .addGap(18, 18, 18)
                        .addComponent(lbSetNumEix, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelCaminhaoLayout.setVerticalGroup(
            panelCaminhaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelCaminhaoLayout.createSequentialGroup()
                .addGroup(panelCaminhaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbSetNumEix, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbNumEixos, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbSetCapCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(panelCaminhaoLayout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(lbCapCarga))
        );

        panelContEsp.add(panelCaminhao, "card4");

        panelMoto.setPreferredSize(new java.awt.Dimension(100, 100));

        lbSetPartElet.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbPartElet.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbPartElet.setText("Partida Elétrica:");

        lbCilindrada.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbCilindrada.setText("Cilindrada:");

        lbSetCilindrada.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout panelMotoLayout = new javax.swing.GroupLayout(panelMoto);
        panelMoto.setLayout(panelMotoLayout);
        panelMotoLayout.setHorizontalGroup(
            panelMotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMotoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelMotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelMotoLayout.createSequentialGroup()
                        .addComponent(lbPartElet, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbSetPartElet, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelMotoLayout.createSequentialGroup()
                        .addComponent(lbCilindrada)
                        .addGap(18, 18, 18)
                        .addComponent(lbSetCilindrada, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        panelMotoLayout.setVerticalGroup(
            panelMotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMotoLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lbCilindrada)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbPartElet))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMotoLayout.createSequentialGroup()
                .addComponent(lbSetCilindrada, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbSetPartElet, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        panelContEsp.add(panelMoto, "card3");

        lbDadosServico.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbDadosServico.setText("DADOS DO SERVIÇO");

        lbServico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbServico.setText("Serviço:");

        lbSetServico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbDescAdic.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbDescAdic.setText("Descrição Adicional:");

        lbSetDescAdic.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbKmProxManut.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbKmProxManut.setText("Km Próxima Manutenção:");

        lbSetModelo1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbSetKmProxManut.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setText("Sair");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbCor)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetCor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbPlacaVei)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetPlacaVei, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbMarcaVei)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetMarca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbModelo)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetModelo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbEmailFunc1)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetAno, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(82, 82, 82)
                                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbPotencia)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetPotencia, javax.swing.GroupLayout.DEFAULT_SIZE, 616, Short.MAX_VALUE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbTipOleo)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetTipoOleo, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbEmailFunc2)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetKmAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbCor1)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetKmUltManut, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                                            .addComponent(lbCargoFunc)
                                            .addGap(18, 18, 18)
                                            .addComponent(lbSetCargoFunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                                            .addComponent(lbNomeFunc)
                                            .addGap(18, 18, 18)
                                            .addComponent(lbSetNomeFunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(lbDadosFunc1)
                                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                                            .addComponent(lbCpfFunc)
                                            .addGap(18, 18, 18)
                                            .addComponent(lbSetCpfFunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                                            .addComponent(lbTelefoneFunc)
                                            .addGap(18, 18, 18)
                                            .addComponent(lbSetTelefoneFunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                                            .addComponent(lbEmailFunc)
                                            .addGap(18, 18, 18)
                                            .addComponent(lbSetEmailFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                                .addComponent(lbNomeCli)
                                                .addGap(18, 18, 18)
                                                .addComponent(lbSetNomeCli, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addComponent(lbDadosCliente)
                                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                                .addComponent(lbCpfCli)
                                                .addGap(18, 18, 18)
                                                .addComponent(lbSetCpfCli, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                                .addComponent(lbTelefoneCli)
                                                .addGap(18, 18, 18)
                                                .addComponent(lbSetTelefoneCli, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                                .addComponent(lbEmailCli)
                                                .addGap(18, 18, 18)
                                                .addComponent(lbSetEmailCli, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lbSetIdClie, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbIdOS)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetIdOS, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbData)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetData, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lbDadosVeiculo)
                                    .addComponent(lbDadosServico)
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbServico)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetServico, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbKmProxManut)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetKmProxManut, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                                        .addComponent(lbDescAdic)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbSetDescAdic, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(panelContEsp, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(0, 22, Short.MAX_VALUE))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator2)
                            .addComponent(jSeparator3)
                            .addComponent(jSeparator6)))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jSeparator1))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addComponent(lbTitRelOS, javax.swing.GroupLayout.PREFERRED_SIZE, 699, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jSeparator5)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addGap(261, 261, 261)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelPrincipalLayout.createSequentialGroup()
                    .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                            .addGap(221, 221, 221)
                            .addComponent(lbSetIdFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                            .addGap(412, 412, 412)
                            .addComponent(lbSetModelo1)
                            .addGap(647, 647, 647)
                            .addComponent(lbCor2)
                            .addGap(0, 0, 0)
                            .addComponent(lbEmailFunc3)))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitRelOS)
                .addGap(4, 4, 4)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbIdOS)
                    .addComponent(lbSetIdOS, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbData)
                    .addComponent(lbSetData, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(lbSetIdClie, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbDadosCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbNomeCli, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbSetNomeCli, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbCpfCli)
                            .addComponent(lbSetCpfCli, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbTelefoneCli)
                            .addComponent(lbSetTelefoneCli, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbEmailCli)
                            .addComponent(lbSetEmailCli, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(11, 11, 11)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbDadosFunc1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbNomeFunc, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbSetNomeFunc, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbCpfFunc)
                    .addComponent(lbSetCpfFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbTelefoneFunc)
                    .addComponent(lbSetTelefoneFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addComponent(lbEmailFunc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbCargoFunc))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addComponent(lbSetEmailFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbSetCargoFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(5, 5, 5)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(lbDadosVeiculo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbPlacaVei, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbSetPlacaVei, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbMarcaVei)
                            .addComponent(lbSetMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbModelo)
                            .addComponent(lbSetModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                .addComponent(lbEmailFunc1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lbCor))
                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                .addComponent(lbSetAno, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbSetCor, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbPotencia)
                            .addComponent(lbSetPotencia, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbTipOleo)
                            .addComponent(lbSetTipoOleo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbEmailFunc2, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbSetKmAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbCor1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbSetKmUltManut, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelContEsp, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbDadosServico)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbServico, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbSetServico, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbDescAdic)
                    .addComponent(lbSetDescAdic, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbKmProxManut)
                    .addComponent(lbSetKmProxManut, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jButton1)
                .addContainerGap(157, Short.MAX_VALUE))
            .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelPrincipalLayout.createSequentialGroup()
                    .addGap(272, 272, 272)
                    .addComponent(lbSetIdFunc, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 507, Short.MAX_VALUE)
                    .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                            .addComponent(lbEmailFunc3)
                            .addGap(22, 22, 22)
                            .addComponent(lbCor2))
                        .addGroup(panelPrincipalLayout.createSequentialGroup()
                            .addGap(75, 75, 75)
                            .addComponent(lbSetModelo1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addContainerGap()))
        );

        PanelPrincipalRolagem.setViewportView(panelPrincipal);

        getContentPane().add(PanelPrincipalRolagem, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void configuracaoFinalDaTela() {
        panelPrincipal.revalidate();
        panelPrincipal.repaint();

        Dimension tamanhoRealDoConteudo = panelPrincipal.getPreferredSize();

        panelPrincipal.setPreferredSize(tamanhoRealDoConteudo);

        PanelPrincipalRolagem.setViewportView(panelPrincipal);

        this.setSize(650, 700); 

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    
    private void preencherDados() {
        if (osDetalhada == null) {
            JOptionPane.showMessageDialog(null, "Erro ao preencher os dados", "Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }
            
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Preenche dados da OS
        lbSetIdOS.setText(String.valueOf(osDetalhada.getId()));
        lbSetData.setText(osDetalhada.getData().format(formatador));

        // Preenche dados do Cliente
        Cliente c = osDetalhada.getCliente();
        lbSetNomeCli.setText(c.getNome());
        lbSetCpfCli.setText(c.getCpf());
        lbSetTelefoneCli.setText(c.getTelefone());
        lbSetEmailCli.setText(c.getEmail());

        // Preenche dados do Funcionário
        Funcionario f = osDetalhada.getFuncionario();
        lbSetNomeFunc.setText(f.getNome());
        lbSetCpfFunc.setText(f.getCpf());
        lbSetTelefoneFunc.setText(f.getTelefone());
        lbSetEmailFunc.setText(f.getEmail());
        lbSetCargoFunc.setText(f.getCargo());


        // Preenche dados COMUNS do Veículo
        Veiculo v = osDetalhada.getVeiculo();
        lbSetPlacaVei.setText(v.getPlaca());
        lbSetMarca.setText(v.getMarca());
        lbSetModelo.setText(v.getModelo());
        lbSetAno.setText(String.valueOf(v.getAno()));
        lbSetCor.setText(v.getCor());
        lbSetPotencia.setText(String.valueOf(v.getPotencia()));
        lbSetTipoOleo.setText(v.getTipoOleo());
        lbSetKmAtual.setText(String.valueOf(v.getKmAtual()));
        lbSetKmUltManut.setText(String.valueOf(v.getKmUltManut()));

        // LÓGICA DO CARDLAYOUT PARA DADOS ESPECÍFICOS
        CardLayout cl = (CardLayout) (panelContEsp.getLayout());
        if (v instanceof Carro carro) {
            lbSetNumPort.setText(String.valueOf(carro.getNumPortas()));
            lbSetArCond.setText(carro.isPossuiArCond() ? "Sim" : "Não");
            cl.show(panelContEsp, "card_carro");
        } else if (v instanceof Moto moto) {
            lbSetCilindrada.setText(moto.getCilindrada() + " cc");
            lbSetPartElet.setText(moto.isPartidaEletrica() ? "Sim" : "Não");
            cl.show(panelContEsp, "card_moto");
        } else if (v instanceof Caminhao caminhao) {
            lbSetNumEix.setText(String.valueOf(caminhao.getNumEixos()));
            lbSetCapCarga.setText(caminhao.getCapacidadeCarga() + " T");
            cl.show(panelContEsp, "card_caminhao");
        }
        
        Servico s = osDetalhada.getServico();
        lbSetServico.setText(s.getNome() + " (R$ " +String.format("%.2f", s.getPrecoBase()) + ")");
        lbSetDescAdic.setText(s.getDescricao());
        lbSetKmProxManut.setText(String.valueOf(osDetalhada.getKmProximaManutencao()) + " km");
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane PanelPrincipalRolagem;
    private javax.swing.JButton jButton1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JLabel lbArCond;
    private javax.swing.JLabel lbCapCarga;
    private javax.swing.JLabel lbCargoFunc;
    private javax.swing.JLabel lbCilindrada;
    private javax.swing.JLabel lbCor;
    private javax.swing.JLabel lbCor1;
    private javax.swing.JLabel lbCor2;
    private javax.swing.JLabel lbCpfCli;
    private javax.swing.JLabel lbCpfFunc;
    private javax.swing.JLabel lbDadosCliente;
    private javax.swing.JLabel lbDadosFunc1;
    private javax.swing.JLabel lbDadosServico;
    private javax.swing.JLabel lbDadosVeiculo;
    private javax.swing.JLabel lbData;
    private javax.swing.JLabel lbDescAdic;
    private javax.swing.JLabel lbEmailCli;
    private javax.swing.JLabel lbEmailFunc;
    private javax.swing.JLabel lbEmailFunc1;
    private javax.swing.JLabel lbEmailFunc2;
    private javax.swing.JLabel lbEmailFunc3;
    private javax.swing.JLabel lbIdOS;
    private javax.swing.JLabel lbKmProxManut;
    private javax.swing.JLabel lbMarcaVei;
    private javax.swing.JLabel lbModelo;
    private javax.swing.JLabel lbNomeCli;
    private javax.swing.JLabel lbNomeFunc;
    private javax.swing.JLabel lbNumEixos;
    private javax.swing.JLabel lbNumPort;
    private javax.swing.JLabel lbPartElet;
    private javax.swing.JLabel lbPlacaVei;
    private javax.swing.JLabel lbPotencia;
    private javax.swing.JLabel lbServico;
    private javax.swing.JLabel lbSetAno;
    private javax.swing.JLabel lbSetArCond;
    private javax.swing.JLabel lbSetCapCarga;
    private javax.swing.JLabel lbSetCargoFunc;
    private javax.swing.JLabel lbSetCilindrada;
    private javax.swing.JLabel lbSetCor;
    private javax.swing.JLabel lbSetCpfCli;
    private javax.swing.JLabel lbSetCpfFunc;
    private javax.swing.JLabel lbSetData;
    private javax.swing.JLabel lbSetDescAdic;
    private javax.swing.JLabel lbSetEmailCli;
    private javax.swing.JLabel lbSetEmailFunc;
    private javax.swing.JLabel lbSetIdClie;
    private javax.swing.JLabel lbSetIdFunc;
    private javax.swing.JLabel lbSetIdOS;
    private javax.swing.JLabel lbSetKmAtual;
    private javax.swing.JLabel lbSetKmProxManut;
    private javax.swing.JLabel lbSetKmUltManut;
    private javax.swing.JLabel lbSetMarca;
    private javax.swing.JLabel lbSetModelo;
    private javax.swing.JLabel lbSetModelo1;
    private javax.swing.JLabel lbSetNomeCli;
    private javax.swing.JLabel lbSetNomeFunc;
    private javax.swing.JLabel lbSetNumEix;
    private javax.swing.JLabel lbSetNumPort;
    private javax.swing.JLabel lbSetPartElet;
    private javax.swing.JLabel lbSetPlacaVei;
    private javax.swing.JLabel lbSetPotencia;
    private javax.swing.JLabel lbSetServico;
    private javax.swing.JLabel lbSetTelefoneCli;
    private javax.swing.JLabel lbSetTelefoneFunc;
    private javax.swing.JLabel lbSetTipoOleo;
    private javax.swing.JLabel lbTelefoneCli;
    private javax.swing.JLabel lbTelefoneFunc;
    private javax.swing.JLabel lbTipOleo;
    private javax.swing.JLabel lbTitRelOS;
    private javax.swing.JPanel panelCaminhao;
    private javax.swing.JPanel panelCarro;
    private javax.swing.JPanel panelContEsp;
    private javax.swing.JPanel panelMoto;
    private javax.swing.JPanel panelPrincipal;
    // End of variables declaration//GEN-END:variables
}
