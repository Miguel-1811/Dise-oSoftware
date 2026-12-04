/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import control.NegocioException;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author urias
 */
public final class UI {

    private UI() {
    }

    public static DefaultTableModel modelo(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    public static JButton boton(String texto, ActionListener accion) {
        JButton b = new JButton(texto);
        b.addActionListener(accion);
        return b;
    }

    public static JPanel formulario(Object... etiquetasYComponentes) {
        JPanel p = new JPanel(new GridLayout(0, 2, 6, 6));
        for (int i = 0; i < etiquetasYComponentes.length; i += 2) {
            p.add(new JLabel(String.valueOf(etiquetasYComponentes[i])));
            p.add((JComponent) etiquetasYComponentes[i + 1]);
        }
        return p;
    }

    public static <T> void llenarCombo(JComboBox<T> combo, List<T> datos) {
        combo.removeAllItems();
        for (T d : datos) {
            combo.addItem(d);
        }
    }

    public static void mensaje(Component padre, String texto) {
        JOptionPane.showMessageDialog(padre, texto, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void mostrarError(Component padre, Exception e) {
        String texto;
        if (e instanceof NegocioException) {
            texto = e.getMessage();
        } else {
            e.printStackTrace();
            texto = "Ocurrió un error inesperado: " + e.getMessage();
        }
        JOptionPane.showMessageDialog(padre, texto, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public static boolean confirmar(Component padre, String pregunta) {
        return JOptionPane.showConfirmDialog(padre, pregunta, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private static final SimpleDateFormat FECHA = new SimpleDateFormat("dd/MM/yyyy");
    private static final SimpleDateFormat FECHA_HORA = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public static String fecha(Date d) {
        return d == null ? "" : FECHA.format(d);
    }

    public static String fechaHora(Date d) {
        return d == null ? "" : FECHA_HORA.format(d);
    }

    public static Date leerFecha(String texto) {
        try {
            FECHA.setLenient(false);
            return FECHA.parse(texto.trim());
        } catch (ParseException e) {
            throw new NegocioException("Fecha inválida. Usa el formato dd/MM/yyyy (ejemplo 25/12/2026).");
        }
    }
}
