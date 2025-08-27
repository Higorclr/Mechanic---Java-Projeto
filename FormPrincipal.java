// Versão do NetBeans: Apache NetBeans 25 IDE
// Aluno: Higor Claro da Silva RA: 2717387

public class FormPrincipal extends javax.swing.JFrame {
    private static FormPrincipal formPriUnic;
    private FormPrincipal() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null); 
    }
    
    // metodo singleton
    public static FormPrincipal geraFormPrin(){
        if(formPriUnic == null){
            formPriUnic = new FormPrincipal();
        }
        return formPriUnic;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        jPopupMenu2 = new javax.swing.JPopupMenu();
        btSair = new javax.swing.JButton();
        lbTitle = new javax.swing.JLabel();
        mnPrincipal = new javax.swing.JMenuBar();
        mnPrincipalVeic = new javax.swing.JMenu();
        mnItemCar = new javax.swing.JMenuItem();
        mnItemMot = new javax.swing.JMenuItem();
        mnItemCam = new javax.swing.JMenuItem();
        mnPrincipalPes = new javax.swing.JMenu();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mnItemCli = new javax.swing.JMenuItem();
        mnItemFunc = new javax.swing.JMenuItem();
        mnPrincipalServ = new javax.swing.JMenu();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        mnItemServ = new javax.swing.JMenuItem();
        mnItemOrdServ = new javax.swing.JMenuItem();

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        jMenu3.setText("jMenu3");

        jMenu4.setText("jMenu4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btSair.setText("Sair");
        btSair.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btSairMouseClicked(evt);
            }
        });

        lbTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbTitle.setText("Bem Vindo à Mecânica HC");
        lbTitle.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbTitle.setEnabled(false);
        lbTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        mnPrincipalVeic.setText("Veiculos");

        mnItemCar.setText("Carros");
        mnItemCar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemCarActionPerformed(evt);
            }
        });
        mnPrincipalVeic.add(mnItemCar);

        mnItemMot.setText("Motos");
        mnItemMot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemMotActionPerformed(evt);
            }
        });
        mnPrincipalVeic.add(mnItemMot);

        mnItemCam.setText("Caminhões");
        mnItemCam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemCamActionPerformed(evt);
            }
        });
        mnPrincipalVeic.add(mnItemCam);

        mnPrincipal.add(mnPrincipalVeic);

        mnPrincipalPes.setText("Pessoas");
        mnPrincipalPes.add(jSeparator1);

        mnItemCli.setText("Clientes");
        mnItemCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemCliActionPerformed(evt);
            }
        });
        mnPrincipalPes.add(mnItemCli);

        mnItemFunc.setText("Funcionários");
        mnItemFunc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemFuncActionPerformed(evt);
            }
        });
        mnPrincipalPes.add(mnItemFunc);

        mnPrincipal.add(mnPrincipalPes);

        mnPrincipalServ.setText("Serviços");
        mnPrincipalServ.add(jSeparator2);

        mnItemServ.setText("Serviços");
        mnItemServ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemServActionPerformed(evt);
            }
        });
        mnPrincipalServ.add(mnItemServ);

        mnItemOrdServ.setText("Ordens de Serviços");
        mnItemOrdServ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemOrdServActionPerformed(evt);
            }
        });
        mnPrincipalServ.add(mnItemOrdServ);

        mnPrincipal.add(mnPrincipalServ);

        setJMenuBar(mnPrincipal);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(152, 152, 152)
                .addComponent(btSair, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(152, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbTitle)
                .addGap(84, 84, 84))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(lbTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(130, 130, 130)
                .addComponent(btSair)
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSairMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btSairMouseClicked
        setVisible(false);
    }//GEN-LAST:event_btSairMouseClicked

    private void mnItemCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemCliActionPerformed
        FormCadCliente.geraCadCli().setVisible(true);
    }//GEN-LAST:event_mnItemCliActionPerformed

    private void mnItemFuncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemFuncActionPerformed
        FormCadFuncionario.geraCadFunc().setVisible(true);
    }//GEN-LAST:event_mnItemFuncActionPerformed

    private void mnItemCarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemCarActionPerformed
        FormCadCarro.geraCadCar().setVisible(true);
    }//GEN-LAST:event_mnItemCarActionPerformed

    private void mnItemMotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemMotActionPerformed
        FormCadMoto.geraCadMot().setVisible(true);
    }//GEN-LAST:event_mnItemMotActionPerformed

    private void mnItemCamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemCamActionPerformed
        FormCadCam.geraCadCam().setVisible(true);
    }//GEN-LAST:event_mnItemCamActionPerformed

    private void mnItemServActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemServActionPerformed
        FormCadServ.geraCadServ().setVisible(true);
    }//GEN-LAST:event_mnItemServActionPerformed

    private void mnItemOrdServActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemOrdServActionPerformed
        FormCadOrdServ.geraCadOrdServ().setVisible(true);
    }//GEN-LAST:event_mnItemOrdServActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btSair;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JMenuItem mnItemCam;
    private javax.swing.JMenuItem mnItemCar;
    private javax.swing.JMenuItem mnItemCli;
    private javax.swing.JMenuItem mnItemFunc;
    private javax.swing.JMenuItem mnItemMot;
    private javax.swing.JMenuItem mnItemOrdServ;
    private javax.swing.JMenuItem mnItemServ;
    private javax.swing.JMenuBar mnPrincipal;
    private javax.swing.JMenu mnPrincipalPes;
    private javax.swing.JMenu mnPrincipalServ;
    private javax.swing.JMenu mnPrincipalVeic;
    // End of variables declaration//GEN-END:variables
}
