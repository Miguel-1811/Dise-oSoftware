/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package presentacion;

import control.ControlPerfiles;
import entidades.Perfil;
import interfaces.IPerfiles;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import utilidades.Sesion;
import utilidades.UI;

/**
 *
 * @author urias
 */
public class PantallaPerfiles1 extends javax.swing.JFrame {

    private final IPerfiles control = new ControlPerfiles();

    private List<Perfil> perfiles = new ArrayList<>();

    /**
     * Creates new form PantallaPerfiles1
     */
    public PantallaPerfiles1() {
        initComponents();

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        configurarTabla();

        limpiarFormulario();

        cargarPerfiles();
    }

    private void configurarTabla() {

        DefaultTableModel modelo
                = new DefaultTableModel(
                        new String[]{
                            "Nombre",
                            "Avatar",
                            "Idioma",
                            "Infantil"
                        },
                        0
                ) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        tblPerfiles.setModel(modelo);

        tblPerfiles.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tblPerfiles.setRowHeight(32);

        tblPerfiles.setAutoCreateRowSorter(true);

        tblPerfiles.setBackground(
                new Color(32, 34, 46)
        );

        tblPerfiles.setForeground(Color.WHITE);

        tblPerfiles.setSelectionBackground(
                new Color(81, 49, 127)
        );

        tblPerfiles.setSelectionForeground(
                Color.WHITE
        );

        tblPerfiles.setGridColor(
                new Color(65, 67, 84)
        );

        tblPerfiles.getTableHeader().setBackground(
                new Color(56, 49, 79)
        );

        tblPerfiles.getTableHeader().setForeground(
                Color.WHITE
        );

        tblPerfiles.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        tblPerfiles.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        tblPerfiles.getColumnModel()
                .getColumn(0).setPreferredWidth(200);

        tblPerfiles.getColumnModel()
                .getColumn(1).setPreferredWidth(180);

        tblPerfiles.getColumnModel()
                .getColumn(2).setPreferredWidth(140);

        tblPerfiles.getColumnModel()
                .getColumn(3).setPreferredWidth(80);

        tblPerfiles.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        mostrarSeleccionado();

                        actualizarBotones();
                    }
                });
    }

    private void cargarPerfiles() {

        try {

            tblPerfiles.clearSelection();

            List<Perfil> resultado
                    = control.consultarPerfiles(
                            Sesion.getIdUsuario()
                    );

            perfiles = resultado == null
                    ? new ArrayList<>()
                    : new ArrayList<>(resultado);

            DefaultTableModel modelo
                    = (DefaultTableModel) tblPerfiles.getModel();

            modelo.setRowCount(0);

            for (Perfil p : perfiles) {

                modelo.addRow(new Object[]{
                    p.getNombre(),
                    p.getAvatar(),
                    p.getIdioma(),
                    p.isInfantil() ? "Sí" : "No"
                });
            }

        } catch (Exception ex) {

            perfiles.clear();

            DefaultTableModel modelo
                    = (DefaultTableModel) tblPerfiles.getModel();

            modelo.setRowCount(0);

            UI.mostrarError(this, ex);

        } finally {

            actualizarBotones();
        }
    }

    private Perfil perfilSeleccionado() {

        int fila = tblPerfiles.getSelectedRow();

        if (fila < 0) {

            return null;
        }

        int indice
                = tblPerfiles.convertRowIndexToModel(fila);

        if (indice < 0 || indice >= perfiles.size()) {

            return null;
        }

        return perfiles.get(indice);
    }

    private void mostrarSeleccionado() {

        Perfil p = perfilSeleccionado();

        if (p == null) {

            return;
        }

        txtNombre.setText(
                p.getNombre()
        );

        txtAvatar.setText(
                p.getAvatar()
        );

        cmbIdioma.setSelectedItem(
                p.getIdioma()
        );

        chkInfantil.setSelected(
                p.isInfantil()
        );
    }

    private void limpiarFormulario() {

        tblPerfiles.clearSelection();

        txtNombre.setText("");

        txtAvatar.setText("");

        if (cmbIdioma.getItemCount() > 0) {

            cmbIdioma.setSelectedIndex(0);
        }

        chkInfantil.setSelected(false);

        txtNombre.requestFocusInWindow();

        actualizarBotones();
    }

    private boolean validarFormulario() {

        String nombre
                = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            UI.mensaje(this,
                    "Escribe el nombre del perfil.");

            txtNombre.requestFocusInWindow();

            return false;
        }

        if (cmbIdioma.getSelectedItem() == null) {

            UI.mensaje(this,
                    "Selecciona un idioma.");

            return false;
        }

        return true;
    }

    private void actualizarBotones() {

        boolean seleccionado
                = perfilSeleccionado() != null;

        btnEditar.setEnabled(seleccionado);

        btnEliminar.setEnabled(seleccionado);

        btnPreferencias.setEnabled(seleccionado);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cmbIdioma = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txtAvatar = new javax.swing.JTextField();
        chkInfantil = new javax.swing.JCheckBox();
        btnAgregar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPerfiles = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        btnPreferencias = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Mis Perfiles");

        jLabel2.setFont(new java.awt.Font("Ebrima", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Crea y diseña tu perfil");

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));

        jLabel3.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Informacion del perfil");

        jLabel4.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Nombre del perfil:");

        txtNombre.setBackground(new java.awt.Color(102, 102, 102));

        jLabel5.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Idioma:");

        cmbIdioma.setBackground(new java.awt.Color(102, 102, 102));
        cmbIdioma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Español", "Inglés", "Frances", "Portugués" }));

        jLabel6.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Avatar:");

        txtAvatar.setBackground(new java.awt.Color(102, 102, 102));

        chkInfantil.setBackground(new java.awt.Color(51, 51, 51));
        chkInfantil.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        chkInfantil.setForeground(new java.awt.Color(255, 255, 255));
        chkInfantil.setText("Perfil infantil");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbIdioma, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(txtAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkInfantil))
                .addGap(34, 34, 34))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtAvatar, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addComponent(txtNombre))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbIdioma, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkInfantil))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        btnAgregar.setBackground(new java.awt.Color(102, 0, 153));
        btnAgregar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnLimpiar.setBackground(new java.awt.Color(51, 51, 51));
        btnLimpiar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnEliminar.setBackground(new java.awt.Color(255, 0, 51));
        btnEliminar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnRegresar.setBackground(new java.awt.Color(51, 51, 51));
        btnRegresar.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setText("Regresar ");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        tblPerfiles.setBackground(new java.awt.Color(102, 0, 153));
        tblPerfiles.setForeground(new java.awt.Color(255, 255, 255));
        tblPerfiles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nombre", "Avatar", "Idioma", "Infantil"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPerfiles);

        jLabel8.setFont(new java.awt.Font("Ebrima", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Perfiles registrados");

        btnPreferencias.setBackground(new java.awt.Color(102, 0, 153));
        btnPreferencias.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnPreferencias.setForeground(new java.awt.Color(255, 255, 255));
        btnPreferencias.setText("Preferencias");
        btnPreferencias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPreferenciasActionPerformed(evt);
            }
        });

        btnEditar.setBackground(new java.awt.Color(0, 51, 153));
        btnEditar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRegresar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(btnPreferencias, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel8)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jScrollPane1))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(37, 37, 37))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPreferencias, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRegresar)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        // TODO add your handling code here:

        if (!validarFormulario()) {

            return;
        }

        try {

            control.agregarPerfil(
                    Sesion.getIdUsuario(),
                    txtNombre.getText().trim(),
                    txtAvatar.getText().trim(),
                    (String) cmbIdioma.getSelectedItem(),
                    chkInfantil.isSelected()
            );

            limpiarFormulario();

            cargarPerfiles();

            UI.mensaje(this,
                    "Perfil agregado correctamente.");

        } catch (Exception ex) {

            UI.mostrarError(this, ex);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        Perfil p = perfilSeleccionado();

        if (p == null) {

            UI.mensaje(this,
                    "Selecciona un perfil de la tabla.");

            return;
        }

        if (!UI.confirmar(this,
                "¿Eliminar el perfil \""
                + p.getNombre()
                + "\"?")) {

            return;
        }

        try {

            control.eliminarPerfil(
                    p.getIdPerfil()
            );

            limpiarFormulario();

            cargarPerfiles();

            UI.mensaje(this,
                    "Perfil eliminado correctamente.");

        } catch (Exception ex) {

            UI.mostrarError(this, ex);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnPreferenciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPreferenciasActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_btnPreferenciasActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        Perfil p = perfilSeleccionado();

        if (p == null) {

            UI.mensaje(this,
                    "Selecciona un perfil de la tabla.");

            return;
        }

        if (!validarFormulario()) {

            return;
        }

        try {

            control.editarPerfil(
                    p.getIdPerfil(),
                    txtNombre.getText().trim(),
                    txtAvatar.getText().trim(),
                    (String) cmbIdioma.getSelectedItem(),
                    chkInfantil.isSelected()
            );

            limpiarFormulario();

            cargarPerfiles();

            UI.mensaje(this,
                    "Perfil actualizado correctamente.");

        } catch (Exception ex) {

            UI.mostrarError(this, ex);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(PantallaPerfiles1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(PantallaPerfiles1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(PantallaPerfiles1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(PantallaPerfiles1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new PantallaPerfiles1().setVisible(true);
//            }
//        });
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnPreferencias;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JCheckBox chkInfantil;
    private javax.swing.JComboBox<String> cmbIdioma;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPerfiles;
    private javax.swing.JTextField txtAvatar;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
