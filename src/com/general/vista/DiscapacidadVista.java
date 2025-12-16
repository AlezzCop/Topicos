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
import com.general.modelo.Discapacidad;

public class DiscapacidadVista extends JPanel {

    private final Color AZUL_PASTEL = new Color(167, 211, 243); 
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    public JTable tablaDiscapacidades;
    public DefaultTableModel modelo;

    public JTextField txtEntidad, txtMun, txtLoc, txtPconDisc, txtPcdiscMot, txtPcdiscVis,
            txtPcdiscLeng, txtPcdiscAud, txtPcdiscMot2, txtPcdiscMen, txtPconLimi, txtPclimCsb,
            txtPclimVis, txtPclimHaco, txtPclimOaud, txtPclimMot2, txtPclimReCo, txtPclimPmen, txtPsindLim;

    public JButton btnInsertar, btnActualizar, btnBorrar;

    private final String[] columnas = {
            "ENTIDAD", "MUN", "LOC", "PCON_DISC", "PCDISC_MOT", "PCDISC_VIS",
            "PCDISC_LENG", "PCDISC_AUD", "PCDISC_MOT2", "PCDISC_MEN", "PCON_LIMI",
            "PCLIM_CSB", "PCLIM_VIS", "PCLIM_HACO", "PCLIM_OAUD", "PCLIM_MOT2",
            "PCLIM_RE_CO", "PCLIM_PMEN", "PSIND_LIM"
    };

    public DiscapacidadVista() {
        setLayout(new BorderLayout(15, 15));
        setBackground(AZUL_PASTEL);

        JLabel lblTitulo = new JLabel("GESTIÓN DE DISCAPACIDADES", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 30));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        this.add(lblTitulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        tablaDiscapacidades = new JTable(modelo);
        estilizarTablaRetro(tablaDiscapacidades);

        JScrollPane scroll = new JScrollPane(tablaDiscapacidades);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);
        
        this.add(panelTabla, BorderLayout.CENTER);

        JPanel panelCamposInterno = new JPanel(new GridLayout(columnas.length, 2, 10, 8));
        panelCamposInterno.setBackground(AZUL_PASTEL);
        panelCamposInterno.setBorder(new EmptyBorder(10, 10, 10, 10));

        txtEntidad    = agregarCampoRetro(panelCamposInterno, "ENTIDAD:");
        txtMun        = agregarCampoRetro(panelCamposInterno, "MUN:");
        txtLoc        = agregarCampoRetro(panelCamposInterno, "LOC:");
        txtPconDisc   = agregarCampoRetro(panelCamposInterno, "PCON_DISC:");
        txtPcdiscMot  = agregarCampoRetro(panelCamposInterno, "PCDISC_MOT:");
        txtPcdiscVis  = agregarCampoRetro(panelCamposInterno, "PCDISC_VIS:");
        txtPcdiscLeng = agregarCampoRetro(panelCamposInterno, "PCDISC_LENG:");
        txtPcdiscAud  = agregarCampoRetro(panelCamposInterno, "PCDISC_AUD:");
        txtPcdiscMot2 = agregarCampoRetro(panelCamposInterno, "PCDISC_MOT2:");
        txtPcdiscMen  = agregarCampoRetro(panelCamposInterno, "PCDISC_MEN:");
        txtPconLimi   = agregarCampoRetro(panelCamposInterno, "PCON_LIMI:");
        txtPclimCsb   = agregarCampoRetro(panelCamposInterno, "PCLIM_CSB:");
        txtPclimVis   = agregarCampoRetro(panelCamposInterno, "PCLIM_VIS:");
        txtPclimHaco  = agregarCampoRetro(panelCamposInterno, "PCLIM_HACO:");
        txtPclimOaud  = agregarCampoRetro(panelCamposInterno, "PCLIM_OAUD:");
        txtPclimMot2  = agregarCampoRetro(panelCamposInterno, "PCLIM_MOT2:");
        txtPclimReCo  = agregarCampoRetro(panelCamposInterno, "PCLIM_RE_CO:");
        txtPclimPmen  = agregarCampoRetro(panelCamposInterno, "PCLIM_PMEN:");
        txtPsindLim   = agregarCampoRetro(panelCamposInterno, "PSIND_LIM:");

        JScrollPane scrollCampos = new JScrollPane(panelCamposInterno);
        scrollCampos.setPreferredSize(new Dimension(380, 0));
        scrollCampos.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        
        JPanel panelWrapperForm = new JPanel(new BorderLayout());
        panelWrapperForm.setBackground(AZUL_PASTEL);
        panelWrapperForm.setBorder(new EmptyBorder(0, 20, 0, 10));
        
        JLabel lblDatos = new JLabel("DATOS DEL REGISTRO", SwingConstants.CENTER);
        lblDatos.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblDatos.setForeground(AZUL_OSCURO);
        lblDatos.setBorder(new EmptyBorder(0,0,10,0));
        
        panelWrapperForm.add(lblDatos, BorderLayout.NORTH);
        panelWrapperForm.add(scrollCampos, BorderLayout.CENTER);

        add(panelWrapperForm, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setBackground(AZUL_PASTEL);

        btnInsertar   = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar     = new RetroButton("BORRAR");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);

        add(panelBotones, BorderLayout.SOUTH);

        tablaDiscapacidades.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int fila = tablaDiscapacidades.getSelectedRow();
                if (fila >= 0) {
                    txtEntidad.setText(modelo.getValueAt(fila, 0).toString());
                    txtMun.setText(modelo.getValueAt(fila, 1).toString());
                    txtLoc.setText(modelo.getValueAt(fila, 2).toString());
                    txtPconDisc.setText(modelo.getValueAt(fila, 3).toString());
                    txtPcdiscMot.setText(modelo.getValueAt(fila, 4).toString());
                    txtPcdiscVis.setText(modelo.getValueAt(fila, 5).toString());
                    txtPcdiscLeng.setText(modelo.getValueAt(fila, 6).toString());
                    txtPcdiscAud.setText(modelo.getValueAt(fila, 7).toString());
                    txtPcdiscMot2.setText(modelo.getValueAt(fila, 8).toString());
                    txtPcdiscMen.setText(modelo.getValueAt(fila, 9).toString());
                    txtPconLimi.setText(modelo.getValueAt(fila, 10).toString());
                    txtPclimCsb.setText(modelo.getValueAt(fila, 11).toString());
                    txtPclimVis.setText(modelo.getValueAt(fila, 12).toString());
                    txtPclimHaco.setText(modelo.getValueAt(fila, 13).toString());
                    txtPclimOaud.setText(modelo.getValueAt(fila, 14).toString());
                    txtPclimMot2.setText(modelo.getValueAt(fila, 15).toString());
                    txtPclimReCo.setText(modelo.getValueAt(fila, 16).toString());
                    txtPclimPmen.setText(modelo.getValueAt(fila, 17).toString());
                    txtPsindLim.setText(modelo.getValueAt(fila, 18).toString());
                }
            }
        });
    }

    private JTextField agregarCampoRetro(JPanel panel, String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Monospaced", Font.BOLD, 12));
        label.setForeground(AZUL_OSCURO);
        
        JTextField campo = new JTextField();
        campo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        campo.setBackground(BLANCO_HUESO);
        campo.setForeground(Color.BLACK);
        campo.setCaretColor(AZUL_OSCURO);
        campo.setBorder(new CompoundBorder(
            new LineBorder(AZUL_OSCURO, 2), 
            new EmptyBorder(4, 4, 4, 4)
        ));
        
        panel.add(label);
        panel.add(campo);
        return campo;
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

    public void mostrarDiscapacidades(List<Discapacidad> lista) {
        modelo.setRowCount(0);
        for (Discapacidad d : lista) {
            modelo.addRow(new Object[] {
                    d.getENTIDAD(), d.getMUN(), d.getLOC(),
                    d.getPCON_DISC(), d.getPCDISC_MOT(), d.getPCDISC_VIS(),
                    d.getPCDISC_LENG(), d.getPCDISC_AUD(), d.getPCDISC_MOT2(),
                    d.getPCDISC_MEN(), d.getPCON_LIMI(), d.getPCLIM_CSB(),
                    d.getPCLIM_VIS(), d.getPCLIM_HACO(), d.getPCLIM_OAUD(),
                    d.getPCLIM_MOT2(), d.getPCLIM_RE_CO(), d.getPCLIM_PMEN(),
                    d.getPSIND_LIM()
            });
        }
    }

    public Discapacidad getDiscapacidadesFromForm() {
        try {
            int[] vals = new int[19];
            JTextField[] fields = {
                    txtEntidad, txtMun, txtLoc, txtPconDisc, txtPcdiscMot, txtPcdiscVis,
                    txtPcdiscLeng, txtPcdiscAud, txtPcdiscMot2, txtPcdiscMen, txtPconLimi,
                    txtPclimCsb, txtPclimVis, txtPclimHaco, txtPclimOaud, txtPclimMot2,
                    txtPclimReCo, txtPclimPmen, txtPsindLim
            };

            for (int i = 0; i < fields.length; i++) {
                vals[i] = fields[i].getText().trim().isEmpty() ?
                          0 : Integer.parseInt(fields[i].getText().trim());
            }

            return new Discapacidad(
                    vals[0], vals[1], vals[2],
                    vals[3], vals[4], vals[5],
                    vals[6], vals[7], vals[8],
                    vals[9], vals[10], vals[11],
                    vals[12], vals[13], vals[14],
                    vals[15], vals[16], vals[17],
                    vals[18]
            );
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Los campos deben contener solo números.",
                    "Error de datos",
                    JOptionPane.WARNING_MESSAGE
            );
            return null;
        }
    }

    public Discapacidad getSelectedFromTable() {
        int fila = tablaDiscapacidades.getSelectedRow();
        if (fila < 0) return null;

        try {
            int[] vals = new int[19];

            for (int i = 0; i < vals.length; i++) {
                vals[i] = Integer.parseInt(modelo.getValueAt(fila, i).toString());
            }

            return new Discapacidad(
                    vals[0], vals[1], vals[2],
                    vals[3], vals[4], vals[5],
                    vals[6], vals[7], vals[8],
                    vals[9], vals[10], vals[11],
                    vals[12], vals[13], vals[14],
                    vals[15], vals[16], vals[17],
                    vals[18]
            );
        } catch (Exception e) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtEntidad.setText("");
        txtMun.setText("");
        txtLoc.setText("");
        txtPconDisc.setText("");
        txtPcdiscMot.setText("");
        txtPcdiscVis.setText("");
        txtPcdiscLeng.setText("");
        txtPcdiscAud.setText("");
        txtPcdiscMot2.setText("");
        txtPcdiscMen.setText("");
        txtPconLimi.setText("");
        txtPclimCsb.setText("");
        txtPclimVis.setText("");
        txtPclimHaco.setText("");
        txtPclimOaud.setText("");
        txtPclimMot2.setText("");
        txtPclimReCo.setText("");
        txtPclimPmen.setText("");
        txtPsindLim.setText("");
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

            g2.setColor(isHovered ? Color.WHITE : BLANCO_HUESO);
            if (isHovered) g2.translate(1, 1);

            g2.fillRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            g2.setColor(AZUL_OSCURO);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            super.paintComponent(g2);
        }
    }
}
