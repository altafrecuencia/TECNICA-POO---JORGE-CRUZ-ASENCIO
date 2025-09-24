package Vista;
//librerias
import Modelo.*;
import Procesos.ProcesoForm1;
import javax.swing.table.DefaultTableModel;

public class Formulario1 extends javax.swing.JFrame {
    DefaultTableModel modelo;
    String encabezado[] = {"Nro.Registro","Tipo","Minutos",
                           "Horario","Costo Minuto","Costo Llamada"};
    //crea el objeto impresion
    Impresion imp = new Impresion();

    public Formulario1() {
        initComponents();
        modelo = new DefaultTableModel(null, encabezado);
        tblMostrar.setModel(modelo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        cbxTipoLla = new javax.swing.JComboBox<>();
        spnMinutos = new javax.swing.JSpinner();
        cbxHorario = new javax.swing.JComboBox<>();
        btnRegTexArea = new javax.swing.JButton();
        btnRegistrarTabla = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaMostrar = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMostrar = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "REGISTRO LLAMADA", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cbxTipoLla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "FIJO", "CELULAR" }));
        cbxTipoLla.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tipo de Llamada", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel1.add(cbxTipoLla, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 70));

        spnMinutos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Minuto de Llamada", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel1.add(spnMinutos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 180, 70));

        cbxHorario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MAÑANA", "TARDE", "NOCHE", "MADRUGADA" }));
        cbxHorario.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Horario de Llamada", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel1.add(cbxHorario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 180, 80));

        btnRegTexArea.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegTexArea.setText("REGISTRAR EN TEXTAREA");
        btnRegTexArea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegTexAreaActionPerformed(evt);
            }
        });
        jPanel1.add(btnRegTexArea, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, -1, 50));

        btnRegistrarTabla.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegistrarTabla.setText("REGISTRAR EN LA TABLA");
        btnRegistrarTabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarTablaActionPerformed(evt);
            }
        });
        jPanel1.add(btnRegistrarTabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, -1, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 210, 400));

        txaMostrar.setColumns(20);
        txaMostrar.setRows(5);
        jScrollPane1.setViewportView(txaMostrar);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 360, 200));

        tblMostrar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblMostrar);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 230, 360, 190));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegTexAreaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegTexAreaActionPerformed
        imp.mostrarTextArea(txaMostrar, ProcesoForm1.leerRegistro(this));
        ProcesoForm1.limpiarEntradas(this);        
    }//GEN-LAST:event_btnRegTexAreaActionPerformed

    private void btnRegistrarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarTablaActionPerformed
       imp.mostrarTabla(modelo, ProcesoForm1.leerRegistro(this));
       ProcesoForm1.limpiarEntradas(this);              
    }//GEN-LAST:event_btnRegistrarTablaActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(Formulario1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Formulario1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Formulario1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Formulario1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Formulario1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnRegTexArea;
    public javax.swing.JButton btnRegistrarTabla;
    public javax.swing.JComboBox<String> cbxHorario;
    public javax.swing.JComboBox<String> cbxTipoLla;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JSpinner spnMinutos;
    public javax.swing.JTable tblMostrar;
    public javax.swing.JTextArea txaMostrar;
    // End of variables declaration//GEN-END:variables
}
