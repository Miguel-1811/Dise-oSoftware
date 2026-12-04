/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package presentacion;

import control.ControlSuscripcion;

import entidades.Plan;
import entidades.Suscripcion;

import interfaces.ISuscripcion;

import java.awt.Color;
import java.awt.Component;
import java.util.Locale;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

import utilidades.Sesion;
import utilidades.UI;

/**
 *
 * @author urias
 */
public class PantallaSuscripcion1 extends javax.swing.JFrame {

    private final ISuscripcion control = new ControlSuscripcion();

    private Suscripcion suscripcionActual;

    private boolean datosCargados = false;

    /**
     * Creates new form PantallaSuscripcion1
     */
    public PantallaSuscripcion1() {
        initComponents();

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        

        setLocationRelativeTo(null);

        configurarComboBox();

        cargarPlanes();

        actualizarEstado();
    }

    private void configurarComboBox() {

        cmbPlanes.setEditable(false);

        cmbPlanes.removeAllItems();

        cmbPlanes.setRenderer(
                new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list,
                        value,
                        index,
                        isSelected,
                        cellHasFocus
                );

                if (value instanceof Plan) {

                    Plan plan = (Plan) value;

                    setText(
                            plan.getNombre()
                            + " - "
                            + String.format(
                                    "$%.2f",
                                    plan.getPrecio()
                            )
                    );

                } else {

                    setText("Selecciona un plan");
                }

                return this;
            }
        });

        actualizarBotones();
    }

    private void cargarPlanes() {

        try {

            cmbPlanes.removeAllItems();

            UI.llenarCombo(
                    cmbPlanes,
                    control.consultarPlanes()
            );

            if (cmbPlanes.getItemCount() > 0) {

                cmbPlanes.setSelectedIndex(0);

            }

        } catch (Exception ex) {

            cmbPlanes.removeAllItems();
            UI.mostrarError(this, ex);

        } finally {

            actualizarBotones();
        }
    }

    private void actualizarEstado() {

        datosCargados = false;

        suscripcionActual = null;

        try {

            suscripcionActual
                    = control.consultarSuscripcion(
                            Sesion.getIdUsuario()
                    );

            if (suscripcionActual == null) {
                
                lblPlan.setText("-");

                lblVigencia.setText("-");

            } else {

                if (suscripcionActual.getPlan() != null) {

                    lblPlan.setText(
                            suscripcionActual
                                    .getPlan()
                                    .getNombre()
                    );

                } else {

                    lblPlan.setText("Sin plan");
                }

                if (suscripcionActual.getFechaInicio()
                        == null) {

                    lblVigencia.setText(
                            "Pendiente de pago"
                    );

                } else if (suscripcionActual.getFechaFin()
                        == null) {

                    lblVigencia.setText(
                            UI.fecha(
                                    suscripcionActual
                                            .getFechaInicio()
                            )
                            + " - Sin fecha de término"
                    );

                } else {

                    lblVigencia.setText(
                            UI.fecha(
                                    suscripcionActual
                                            .getFechaInicio()
                            )
                            + " al "
                            + UI.fecha(
                                    suscripcionActual
                                            .getFechaFin()
                            )
                    );
                }
            }

            datosCargados = true;

        } catch (Exception ex) {

            lblPlan.setText("-");

            lblVigencia.setText("-");

            UI.mostrarError(this, ex);

        } finally {
            actualizarBotones();
        }
    }

    private String obtenerEstado() {

        if (suscripcionActual == null
                || suscripcionActual.getEstado() == null) {

            return "";
        }

        return suscripcionActual
                .getEstado()
                .trim()
                .toUpperCase(Locale.ROOT);
    }

    private void actualizarBotones() {

        String estado = obtenerEstado();

        boolean tieneSuscripcion
                = suscripcionActual != null;

        boolean tienePlan
                = tieneSuscripcion
                && suscripcionActual.getPlan() != null;

        boolean pendiente
                = estado.equals("PENDIENTE")
                || estado.equals("PENDIENTE DE PAGO")
                || estado.equals("PENDIENTE_PAGO");

        boolean activa
                = estado.equals("ACTIVA")
                || estado.equals("ACTIVO");

        boolean cancelada
                = estado.equals("CANCELADA")
                || estado.equals("CANCELADO");

        btnElegirPlan.setEnabled(
                datosCargados
                && cmbPlanes.getSelectedItem() != null
        );

        btnPagar.setEnabled(
                datosCargados
                && tienePlan
                && pendiente
        );

        btnCancelar.setEnabled(
                datosCargados
                && tieneSuscripcion
                && activa
        );

        btnReactivar.setEnabled(
                datosCargados
                && tieneSuscripcion
                && cancelada
        );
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
        btnPagar = new javax.swing.JButton();
        btnReactivar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        cmbPlanes = new javax.swing.JComboBox<>();
        btnElegirPlan = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblVigencia = new javax.swing.JLabel();
        lblPlan = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        lblPlan1 = new javax.swing.JLabel();
        btnCancelar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        btnPagar.setBackground(new java.awt.Color(102, 0, 153));
        btnPagar.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        btnPagar.setForeground(new java.awt.Color(255, 255, 255));
        btnPagar.setText("Pagar");
        btnPagar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPagarActionPerformed(evt);
            }
        });

        btnReactivar.setBackground(new java.awt.Color(0, 153, 0));
        btnReactivar.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        btnReactivar.setForeground(new java.awt.Color(255, 255, 255));
        btnReactivar.setText("Reactivar");
        btnReactivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReactivarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Mi Suscripcion");

        jLabel2.setFont(new java.awt.Font("Ebrima", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Renueve su suscripcion para poder seguir disfrutando de las cosas");

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Ebrima", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText(" Metodo de pago");

        cmbPlanes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPlanesActionPerformed(evt);
            }
        });

        btnElegirPlan.setBackground(new java.awt.Color(102, 0, 153));
        btnElegirPlan.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        btnElegirPlan.setForeground(new java.awt.Color(255, 255, 255));
        btnElegirPlan.setText("Elegir plan");
        btnElegirPlan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnElegirPlanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(cmbPlanes, javax.swing.GroupLayout.PREFERRED_SIZE, 397, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnElegirPlan, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbPlanes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnElegirPlan, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));
        jPanel3.setForeground(new java.awt.Color(255, 255, 255));

        jLabel6.setFont(new java.awt.Font("Ebrima", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Suscripcion actual");

        jLabel7.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 153, 153));
        jLabel7.setText("Estado");
        jLabel7.setToolTipText("");

        jLabel8.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(153, 153, 153));
        jLabel8.setText("Plan actual");
        jLabel8.setToolTipText("");

        lblVigencia.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        lblVigencia.setForeground(new java.awt.Color(255, 255, 255));
        lblVigencia.setText("Activa");
        lblVigencia.setToolTipText("");

        lblPlan.setFont(new java.awt.Font("Ebrima", 1, 24)); // NOI18N
        lblPlan.setForeground(new java.awt.Color(204, 0, 255));
        lblPlan.setText("Premium");

        jLabel9.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(153, 153, 153));
        jLabel9.setText("Vigencia");
        jLabel9.setToolTipText("");

        lblPlan1.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        lblPlan1.setForeground(new java.awt.Color(255, 255, 255));
        lblPlan1.setText("Activa");
        lblPlan1.setToolTipText("");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblVigencia))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblPlan))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblPlan1)))))
                .addGap(39, 39, 39))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(lblPlan1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(lblPlan))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(lblVigencia))
                .addContainerGap())
        );

        btnCancelar.setBackground(new java.awt.Color(255, 0, 51));
        btnCancelar.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar.setText("Cancelar ");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnRegresar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(45, 45, 45)
                                .addComponent(btnReactivar, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(39, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(26, 26, 26)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReactivar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRegresar)
                .addContainerGap(28, Short.MAX_VALUE))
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

    private void btnPagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagarActionPerformed
        // TODO add your handling code here:

        if (suscripcionActual == null
                || suscripcionActual.getPlan() == null) {

            UI.mensaje(this,
                    "Primero debes seleccionar un plan.");

            return;
        }

        try {

            PantallaPago1 pantalla
                    = new PantallaPago1(
                            this,
                            this::actualizarEstado
                    );

            pantalla.setLocationRelativeTo(this);

            pantalla.setVisible(true);

            actualizarEstado();

        } catch (Exception ex) {

            UI.mostrarError(this, ex);
        }
    }//GEN-LAST:event_btnPagarActionPerformed

    private void btnReactivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReactivarActionPerformed
        // TODO add your handling code here:
        if (suscripcionActual == null) {

            UI.mensaje(this,
                    "No tienes una suscripción.");

            return;
        }

        if (!UI.confirmar(this,
                "¿Deseas reactivar tu suscripción?")) {

            return;
        }

        try {

            control.reactivarSuscripcion(
                    Sesion.getIdUsuario()
            );

            actualizarEstado();

            UI.mensaje(this,
                    "Solicitud de reactivación procesada."
                    + "\nConsulta el estado actual "
                    + "de tu suscripción."
            );

        } catch (Exception ex) {

            UI.mostrarError(this, ex);

            actualizarEstado();
        }
    }//GEN-LAST:event_btnReactivarActionPerformed

    private void cmbPlanesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPlanesActionPerformed
        // TODO add your handling code here:
        actualizarBotones();
    }//GEN-LAST:event_cmbPlanesActionPerformed

    private void btnElegirPlanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnElegirPlanActionPerformed
        // TODO add your handling code here:
        Plan plan
                = (Plan) cmbPlanes.getSelectedItem();

        if (plan == null) {

            UI.mensaje(this,
                    "No hay planes disponibles.");

            return;
        }

        String mensaje
                = "¿Deseas seleccionar este plan?"
                + "\n\nPlan: "
                + plan.getNombre()
                + "\nPrecio: "
                + String.format(
                        "$%.2f",
                        plan.getPrecio()
                );

        if (!UI.confirmar(this, mensaje)) {

            return;
        }

        try {

            control.administrarPlan(
                    Sesion.getIdUsuario(),
                    plan.getIdPlan()
            );

            actualizarEstado();

            UI.mensaje(this,
                    "Plan seleccionado correctamente."
                    + "\nSi está pendiente, presiona "
                    + "Pagar para activarlo."
            );

        } catch (Exception ex) {

            UI.mostrarError(this, ex);

            actualizarEstado();
        }
    }//GEN-LAST:event_btnElegirPlanActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        if (suscripcionActual == null) {

            UI.mensaje(this,
                    "No tienes una suscripción.");

            return;
        }

        if (!UI.confirmar(this,
                "¿Seguro que quieres cancelar "
                + "tu suscripción?")) {

            return;
        }

        try {

            control.cancelarSuscripcion(
                    Sesion.getIdUsuario()
            );

            actualizarEstado();

            UI.mensaje(this,
                    "Solicitud de cancelación procesada.");

        } catch (Exception ex) {

            UI.mostrarError(this, ex);

            actualizarEstado();
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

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
//            java.util.logging.Logger.getLogger(PantallaSuscripcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(PantallaSuscripcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(PantallaSuscripcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(PantallaSuscripcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new PantallaSuscripcion1().setVisible(true);
//            }
//        });
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnElegirPlan;
    private javax.swing.JButton btnPagar;
    private javax.swing.JButton btnReactivar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JComboBox<Plan> cmbPlanes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblPlan;
    private javax.swing.JLabel lblPlan1;
    private javax.swing.JLabel lblVigencia;
    // End of variables declaration//GEN-END:variables
}
