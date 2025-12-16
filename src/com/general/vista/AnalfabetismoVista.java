/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author kimye
 */
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import com.general.modelo.Analfabetismo;

public class AnalfabetismoVista extends JPanel {

    private final Color AZUL_PASTEL = new Color(167, 211, 243); 
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    private JTable tablaAnalfabetismo;
    private DefaultTableModel modelo;
    private JTextField[] camposTexto;
    public JButton btnInsertar, btnActualizar, btnBorrar; 

    private String[] columnas = {
            "ENTIDAD", "MUN", "LOC",
            "P3A5_NOA", "P3A5_NOA_F", "P3A5_NOA_M",
            "P6A11_NOA", "P6A11_NOAF", "P6A11_NOAM",
            "P12A14NOA", "P12A14NOAF", "P12A14NOAM",
            "P8A14AN", "P8A14AN_F", "P8A14AN_M",
            "P15YM_AN", "P15YM_AN_F", "P15YM_AN_M",
            "P15YM_SE", "P15YM_SE_F", "P15YM_SE_M"
    };

    public AnalfabetismoVista() {
        setLayout(new BorderLayout(15, 15));
        setBackground(AZUL_PASTEL);
        setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel("ESTADÍSTICAS DE ANALFABETISMO", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 28));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(15, 10, 5, 10));
        add(lblTitulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tablaAnalfabetismo = new JTable(modelo);
        
        estilizarTablaRetro(tablaAnalfabetismo);

        JScrollPane scroll = new JScrollPane(tablaAnalfabetismo);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);
        
        add(panelTabla, BorderLayout.CENTER);

        JPanel panelCamposInterno = new JPanel(new GridLayout(columnas.length, 2, 10, 8));
        panelCamposInterno.setBackground(AZUL_PASTEL);
        panelCamposInterno.setBorder(new EmptyBorder(10, 10, 10, 10));

        camposTexto = new JTextField[columnas.length];
        for (int i = 0; i < columnas.length; i++) {
            panelCamposInterno.add(crearEtiqueta(columnas[i] + ":"));
            camposTexto[i] = crearCampoRetro(); 
            panelCamposInterno.add(camposTexto[i]);
        }
        JScrollPane scrollCampos = new JScrollPane(panelCamposInterno);
        scrollCampos.setPreferredSize(new Dimension(380, 0));
        scrollCampos.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        scrollCampos.getVerticalScrollBar().setUnitIncrement(16); 
        
        JPanel panelWrapperForm = new JPanel(new BorderLayout());
        panelWrapperForm.setBackground(AZUL_PASTEL);
        panelWrapperForm.setBorder(new EmptyBorder(0, 20, 0, 10));
        
        JLabel lblDatos = new JLabel("DATOS DE REGISTRO", SwingConstants.CENTER);
        lblDatos.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblDatos.setForeground(AZUL_OSCURO);
        lblDatos.setBorder(new EmptyBorder(0,0,10,0));
        
        panelWrapperForm.add(lblDatos, BorderLayout.NORTH);
        panelWrapperForm.add(scrollCampos, BorderLayout.CENTER);

        add(panelWrapperForm, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setBackground(AZUL_PASTEL);

        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");
        

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);
        panelBotones.add(Box.createHorizontalStrut(20));
      

        add(panelBotones, BorderLayout.SOUTH);

        tablaAnalfabetismo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaAnalfabetismo.getSelectedRow();
                if (fila >= 0) {
                    for (int i = 0; i < columnas.length; i++) {
                        Object v = modelo.getValueAt(fila, i);
                        camposTexto[i].setText(v == null ? "" : v.toString());
                    }
                }
            }
        });
    }

    public void mostrarAnalfabetismos(java.util.List<Analfabetismo> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Analfabetismo a : lista) {
                Object[] fila = new Object[] {
                        a.getENTIDAD(), a.getMUN(), a.getLOC(),
                        a.getP3A5_NOA(), a.getP3A5_NOA_F(), a.getP3A5_NOA_M(),
                        a.getP6A11_NOA(), a.getP6A11_NOAF(), a.getP6A11_NOAM(),
                        a.getP12A14NOA(), a.getP12A14NOAF(), a.getP12A14NOAM(),
                        a.getP8A14AN(), a.getP8A14AN_F(), a.getP8A14AN_M(),
                        a.getP15YM_AN(), a.getP15YM_AN_F(), a.getP15YM_AN_M(),
                        a.getP15YM_SE(), a.getP15YM_SE_F(), a.getP15YM_SE_M()
                };
                modelo.addRow(fila);
            }
        });
    }

    public Analfabetismo getAnalfabetismoFromForm() {
        try {
            int[] values = new int[columnas.length];
            for (int i = 0; i < columnas.length; i++) {
                String txt = camposTexto[i].getText().trim();
                values[i] = txt.isEmpty() ? 0 : Integer.parseInt(txt);
            }
            return new Analfabetismo(
                    values[0], values[1], values[2],
                    values[3], values[4], values[5],
                    values[6], values[7], values[8],
                    values[9], values[10], values[11],
                    values[12], values[13], values[14],
                    values[15], values[16], values[17],
                    values[18], values[19], values[20]
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números en los campos numéricos.", "Formato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    public void llenarFormulario(Analfabetismo a) {
        if (a == null) return;
        camposTexto[0].setText(String.valueOf(a.getENTIDAD()));
        camposTexto[1].setText(String.valueOf(a.getMUN()));
        camposTexto[2].setText(String.valueOf(a.getLOC()));
        camposTexto[3].setText(String.valueOf(a.getP3A5_NOA()));
        camposTexto[4].setText(String.valueOf(a.getP3A5_NOA_F()));
        camposTexto[5].setText(String.valueOf(a.getP3A5_NOA_M()));
        camposTexto[6].setText(String.valueOf(a.getP6A11_NOA()));
        camposTexto[7].setText(String.valueOf(a.getP6A11_NOAF()));
        camposTexto[8].setText(String.valueOf(a.getP6A11_NOAM()));
        camposTexto[9].setText(String.valueOf(a.getP12A14NOA()));
        camposTexto[10].setText(String.valueOf(a.getP12A14NOAF()));
        camposTexto[11].setText(String.valueOf(a.getP12A14NOAM()));
        camposTexto[12].setText(String.valueOf(a.getP8A14AN()));
        camposTexto[13].setText(String.valueOf(a.getP8A14AN_F()));
        camposTexto[14].setText(String.valueOf(a.getP8A14AN_M()));
        camposTexto[15].setText(String.valueOf(a.getP15YM_AN()));
        camposTexto[16].setText(String.valueOf(a.getP15YM_AN_F()));
        camposTexto[17].setText(String.valueOf(a.getP15YM_AN_M()));
        camposTexto[18].setText(String.valueOf(a.getP15YM_SE()));
        camposTexto[19].setText(String.valueOf(a.getP15YM_SE_F()));
        camposTexto[20].setText(String.valueOf(a.getP15YM_SE_M()));
    }

    public void limpiarCampos() {
        for (JTextField t : camposTexto) t.setText("");
    }

    public Analfabetismo getSelectedFromTable() {
        int fila = tablaAnalfabetismo.getSelectedRow();
        if (fila < 0) return null;
        try {
            int[] values = new int[columnas.length];
            for (int i = 0; i < columnas.length; i++) {
                Object v = modelo.getValueAt(fila, i);
                values[i] = v == null ? 0 : Integer.parseInt(v.toString());
            }
            return new Analfabetismo(
                    values[0], values[1], values[2],
                    values[3], values[4], values[5],
                    values[6], values[7], values[8],
                    values[9], values[10], values[11],
                    values[12], values[13], values[14],
                    values[15], values[16], values[17],
                    values[18], values[19], values[20]
            );
        } catch (Exception ex) {
            return null;
        }
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Monospaced", Font.BOLD, 12));
        label.setForeground(AZUL_OSCURO);
        return label;
    }

    private JTextField crearCampoRetro() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt.setBackground(BLANCO_HUESO);
        txt.setForeground(Color.BLACK);
        txt.setCaretColor(AZUL_OSCURO);
        txt.setBorder(new CompoundBorder(
            new LineBorder(AZUL_OSCURO, 2), 
            new EmptyBorder(4, 4, 4, 4)
        ));
        return txt;
    }

    private void estilizarTablaRetro(JTable tabla) {
        tabla.setBackground(BLANCO_HUESO);
        tabla.setForeground(AZUL_OSCURO);
        tabla.setFont(new Font("Monospaced", Font.PLAIN, 12));
        tabla.setRowHeight(25); 
        tabla.setGridColor(AZUL_OSCURO);
        tabla.setShowGrid(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(100);
        }
        
        JTableHeader header = tabla.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                lbl.setBackground(AZUL_OSCURO);
                lbl.setForeground(BLANCO_HUESO);
                lbl.setFont(new Font("Courier New", Font.BOLD, 12));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createLineBorder(BLANCO_HUESO, 1));
                return lbl;
            }
        });
    }

    class RetroButton extends JButton {
        private boolean isHovered = false;

        public RetroButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(AZUL_OSCURO);
            setFont(new Font("Monospaced", Font.BOLD, 14));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(130, 45));

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int arc = 20; 
            int shadowOffset = 4;

            g2.setColor(SOMBRA_RETRO);
            g2.fillRoundRect(shadowOffset, shadowOffset, width - shadowOffset, height - shadowOffset, arc, arc);

            if (isHovered) {
                g2.setColor(Color.WHITE);
                g2.translate(1, 1);
            } else {
                g2.setColor(BLANCO_HUESO);
            }
            
            g2.fillRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            g2.setColor(AZUL_OSCURO);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            super.paintComponent(g2);
        }
    }
}