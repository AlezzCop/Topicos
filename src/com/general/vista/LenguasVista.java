/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author kimye
 */
import com.general.modelo.Lenguas;
import com.general.controlador.LenguasController;
import com.general.modelo.LenguasDAO;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class LenguasVista extends JFrame {
    // PALETA DE COLORES
    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    public JTable tabla;
    public DefaultTableModel modelo;
    public JTextField txtENTIDAD, txtMUN, txtLOC,
            txtP3YM_HLI, txtP3YM_HLI_F, txtP3YM_HLI_M,
            txtP3HLINHE, txtP3HLINHE_F, txtP3HLINHE_M,
            txtP3HLI_HE, txtP3HLI_HE_F, txtP3HLI_HE_M,
            txtP5_HLI, txtP5_HLI_NHE, txtP5_HLI_HE,
            txtPHOG_IND,
            txtPOB_AFRO, txtPOB_AFRO_F, txtPOB_AFRO_M;

    public JButton btnInsertar, btnActualizar, btnBorrar;

    private final String[] columnas = {
            "ENTIDAD", "MUN", "LOC",
            "P3YM_HLI", "P3YM_HLI_F", "P3YM_HLI_M",
            "P3HLINHE", "P3HLINHE_F", "P3HLINHE_M",
            "P3HLI_HE", "P3HLI_HE_F", "P3HLI_HE_M",
            "P5_HLI", "P5_HLI_NHE", "P5_HLI_HE",
            "PHOG_IND",
            "POB_AFRO", "POB_AFRO_F", "POB_AFRO_M"
    };

    public LenguasVista() {
        setTitle("INEGI - Catálogo de Lenguas");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // 1. ENCABEZADO
        JLabel lblTitulo = new JLabel("CATÁLOGO: LENGUAS INDÍGENAS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 28));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. TABLA
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        estilizarTablaRetro(tabla); // estilo

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        // Panel contenedor para márgenes
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int f = tabla.getSelectedRow();
                if (f >= 0) {

                    for (int i = 0; i < columnas.length; i++) {
                        Object v = modelo.getValueAt(f, i);
                        String val = (v == null) ? "" : v.toString();

                        switch (i) {
                            case 0:
                                txtENTIDAD.setText(val);
                                break;
                            case 1:
                                txtMUN.setText(val);
                                break;
                            case 2:
                                txtLOC.setText(val);
                                break;
                            case 3:
                                txtP3YM_HLI.setText(val);
                                break;
                            case 4:
                                txtP3YM_HLI_F.setText(val);
                                break;
                            case 5:
                                txtP3YM_HLI_M.setText(val);
                                break;
                            case 6:
                                txtP3HLINHE.setText(val);
                                break;
                            case 7:
                                txtP3HLINHE_F.setText(val);
                                break;
                            case 8:
                                txtP3HLINHE_M.setText(val);
                                break;
                            case 9:
                                txtP3HLI_HE.setText(val);
                                break;
                            case 10:
                                txtP3HLI_HE_F.setText(val);
                                break;
                            case 11:
                                txtP3HLI_HE_M.setText(val);
                                break;
                            case 12:
                                txtP5_HLI.setText(val);
                                break;
                            case 13:
                                txtP5_HLI_NHE.setText(val);
                                break;
                            case 14:
                                txtP5_HLI_HE.setText(val);
                                break;
                            case 15:
                                txtPHOG_IND.setText(val);
                                break;
                            case 16:
                                txtPOB_AFRO.setText(val);
                                break;
                            case 17:
                                txtPOB_AFRO_F.setText(val);
                                break;
                            case 18:
                                txtPOB_AFRO_M.setText(val);
                                break;
                        }
                    }

                    // Claves no editables
                    txtENTIDAD.setEditable(false);
                    txtMUN.setEditable(false);
                    txtLOC.setEditable(false);
                }
            }
        });
        // 3. PANEL DE CAMPOS
        JPanel panelCamposInterno = new JPanel(new GridLayout(columnas.length, 2, 8, 8));
        panelCamposInterno.setBackground(AZUL_PASTEL);
        panelCamposInterno.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Inicialización usando Helper
        txtENTIDAD = agregarCampoRetro(panelCamposInterno, "ENTIDAD:");
        txtMUN = agregarCampoRetro(panelCamposInterno, "MUN:");
        txtLOC = agregarCampoRetro(panelCamposInterno, "LOC:");

        txtP3YM_HLI = agregarCampoRetro(panelCamposInterno, "P3YM_HLI:");
        txtP3YM_HLI_F = agregarCampoRetro(panelCamposInterno, "P3YM_HLI_F:");
        txtP3YM_HLI_M = agregarCampoRetro(panelCamposInterno, "P3YM_HLI_M:");

        txtP3HLINHE = agregarCampoRetro(panelCamposInterno, "P3HLINHE:");
        txtP3HLINHE_F = agregarCampoRetro(panelCamposInterno, "P3HLINHE_F:");
        txtP3HLINHE_M = agregarCampoRetro(panelCamposInterno, "P3HLINHE_M:");

        txtP3HLI_HE = agregarCampoRetro(panelCamposInterno, "P3HLI_HE:");
        txtP3HLI_HE_F = agregarCampoRetro(panelCamposInterno, "P3HLI_HE_F:");
        txtP3HLI_HE_M = agregarCampoRetro(panelCamposInterno, "P3HLI_HE_M:");

        txtP5_HLI = agregarCampoRetro(panelCamposInterno, "P5_HLI:");
        txtP5_HLI_NHE = agregarCampoRetro(panelCamposInterno, "P5_HLI_NHE:");
        txtP5_HLI_HE = agregarCampoRetro(panelCamposInterno, "P5_HLI_HE:");

        txtPHOG_IND = agregarCampoRetro(panelCamposInterno, "PHOG_IND:");

        txtPOB_AFRO = agregarCampoRetro(panelCamposInterno, "POB_AFRO:");
        txtPOB_AFRO_F = agregarCampoRetro(panelCamposInterno, "POB_AFRO_F:");
        txtPOB_AFRO_M = agregarCampoRetro(panelCamposInterno, "POB_AFRO_M:");

        JScrollPane leftScroll = new JScrollPane(panelCamposInterno);
        leftScroll.setPreferredSize(new Dimension(380, 0));
        leftScroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        leftScroll.getVerticalScrollBar().setUnitIncrement(16);

        // Wrapper para el título del formulario
        JPanel panelFormWrapper = new JPanel(new BorderLayout());
        panelFormWrapper.setBackground(AZUL_PASTEL);
        panelFormWrapper.setBorder(new EmptyBorder(0, 20, 0, 10));

        JLabel lblDatos = new JLabel("DATOS DEMOGRÁFICOS", SwingConstants.CENTER);
        lblDatos.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblDatos.setForeground(AZUL_OSCURO);
        lblDatos.setBorder(new EmptyBorder(0, 0, 10, 0));

        panelFormWrapper.add(lblDatos, BorderLayout.NORTH);
        panelFormWrapper.add(leftScroll, BorderLayout.CENTER);

        add(panelFormWrapper, BorderLayout.WEST);

        // 4. PANEL DE BOTONES
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBtns.setBackground(AZUL_PASTEL);

        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");

        panelBtns.add(btnInsertar);
        panelBtns.add(btnActualizar);
        panelBtns.add(btnBorrar);
        panelBtns.add(Box.createHorizontalStrut(20));

        add(panelBtns, BorderLayout.SOUTH);

        LenguasDAO dao = new LenguasDAO();
        new LenguasController(this, dao);
        // EVENTOS
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int f = tabla.getSelectedRow();
                if (f >= 0) {
                    for (int i = 0; i < columnas.length; i++) {
                        Object v = modelo.getValueAt(f, i);
                        String val = (v == null) ? "" : v.toString();

                        switch (i) {
                            case 0:
                                txtENTIDAD.setText(val);
                                break;
                            case 1:
                                txtMUN.setText(val);
                                break;
                            case 2:
                                txtLOC.setText(val);
                                break;
                            case 3:
                                txtP3YM_HLI.setText(val);
                                break;
                            case 4:
                                txtP3YM_HLI_F.setText(val);
                                break;
                            case 5:
                                txtP3YM_HLI_M.setText(val);
                                break;
                            case 6:
                                txtP3HLINHE.setText(val);
                                break;
                            case 7:
                                txtP3HLINHE_F.setText(val);
                                break;
                            case 8:
                                txtP3HLINHE_M.setText(val);
                                break;
                            case 9:
                                txtP3HLI_HE.setText(val);
                                break;
                            case 10:
                                txtP3HLI_HE_F.setText(val);
                                break;
                            case 11:
                                txtP3HLI_HE_M.setText(val);
                                break;
                            case 12:
                                txtP5_HLI.setText(val);
                                break;
                            case 13:
                                txtP5_HLI_NHE.setText(val);
                                break;
                            case 14:
                                txtP5_HLI_HE.setText(val);
                                break;
                            case 15:
                                txtPHOG_IND.setText(val);
                                break;
                            case 16:
                                txtPOB_AFRO.setText(val);
                                break;
                            case 17:
                                txtPOB_AFRO_F.setText(val);
                                break;
                            case 18:
                                txtPOB_AFRO_M.setText(val);
                                break;
                        }
                    }
                }
            }
        });
    }

    // HELPERS VISUALES
    private JTextField agregarCampoRetro(JPanel p, String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Monospaced", Font.BOLD, 12));
        l.setForeground(AZUL_OSCURO);

        JTextField t = new JTextField();
        t.setFont(new Font("Monospaced", Font.PLAIN, 12));
        t.setBackground(BLANCO_HUESO);
        t.setForeground(Color.BLACK);
        t.setCaretColor(AZUL_OSCURO);
        t.setBorder(new CompoundBorder(
                new LineBorder(AZUL_OSCURO, 2),
                new EmptyBorder(4, 4, 4, 4)));

        p.add(l);
        p.add(t);
        return t;
    }

    private void estilizarTablaRetro(JTable tabla) {
        tabla.setBackground(BLANCO_HUESO);
        tabla.setForeground(AZUL_OSCURO);
        tabla.setFont(new Font("Monospaced", Font.PLAIN, 12));
        tabla.setRowHeight(25);
        tabla.setGridColor(AZUL_OSCURO);
        tabla.setShowGrid(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Importante por las 19 columnas

        // Ancho base para las columnas
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(100);
        }

        JTableHeader header = tabla.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row,
                        column);
                lbl.setBackground(AZUL_OSCURO);
                lbl.setForeground(BLANCO_HUESO);
                lbl.setFont(new Font("Courier New", Font.BOLD, 12));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createLineBorder(BLANCO_HUESO, 1));
                return lbl;
            }
        });
    }

    // MÉTODOS
    // Mostrar lista (llamado desde controller)
    public void mostrarLenguas(List<Lenguas> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Lenguas l : lista) {
                Object[] fila = new Object[] {
                        l.getENTIDAD(), l.getMUN(), l.getLOC(),
                        l.getP3YM_HLI(), l.getP3YM_HLI_F(), l.getP3YM_HLI_M(),
                        l.getP3HLINHE(), l.getP3HLINHE_F(), l.getP3HLINHE_M(),
                        l.getP3HLI_HE(), l.getP3HLI_HE_F(), l.getP3HLI_HE_M(),
                        l.getP5_HLI(), l.getP5_HLI_NHE(), l.getP5_HLI_HE(),
                        l.getPHOG_IND(),
                        l.getPOB_AFRO(), l.getPOB_AFRO_F(), l.getPOB_AFRO_M()
                };
                modelo.addRow(fila);
            }
        });
    }

    // Crea objeto Lenguas desde el formulario (valida enteros)
    public Lenguas getLenguasFromForm() {
        try {
            Lenguas l = new Lenguas();
            l.setENTIDAD(parseIntOr0(txtENTIDAD.getText()));
            l.setMUN(parseIntOr0(txtMUN.getText()));
            l.setLOC(parseIntOr0(txtLOC.getText()));

            l.setP3YM_HLI(parseIntOr0(txtP3YM_HLI.getText()));
            l.setP3YM_HLI_F(parseIntOr0(txtP3YM_HLI_F.getText()));
            l.setP3YM_HLI_M(parseIntOr0(txtP3YM_HLI_M.getText()));

            l.setP3HLINHE(parseIntOr0(txtP3HLINHE.getText()));
            l.setP3HLINHE_F(parseIntOr0(txtP3HLINHE_F.getText()));
            l.setP3HLINHE_M(parseIntOr0(txtP3HLINHE_M.getText()));

            l.setP3HLI_HE(parseIntOr0(txtP3HLI_HE.getText()));
            l.setP3HLI_HE_F(parseIntOr0(txtP3HLI_HE_F.getText()));
            l.setP3HLI_HE_M(parseIntOr0(txtP3HLI_HE_M.getText()));

            l.setP5_HLI(parseIntOr0(txtP5_HLI.getText()));
            l.setP5_HLI_NHE(parseIntOr0(txtP5_HLI_NHE.getText()));
            l.setP5_HLI_HE(parseIntOr0(txtP5_HLI_HE.getText()));

            l.setPHOG_IND(parseIntOr0(txtPHOG_IND.getText()));

            l.setPOB_AFRO(parseIntOr0(txtPOB_AFRO.getText()));
            l.setPOB_AFRO_F(parseIntOr0(txtPOB_AFRO_F.getText()));
            l.setPOB_AFRO_M(parseIntOr0(txtPOB_AFRO_M.getText()));
            return l;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.", "Formato",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    private int parseIntOr0(String s) {
        s = s == null ? "" : s.trim();
        if (s.isEmpty())
            return 0;
        return Integer.parseInt(s);
    }

    // Obtener seleccionado como objeto
    public Lenguas getSelectedFromTable() {
        int f = tabla.getSelectedRow();
        if (f < 0)
            return null;
        try {
            Lenguas l = new Lenguas();
            l.setENTIDAD(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 0))));
            l.setMUN(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 1))));
            l.setLOC(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 2))));
            l.setP3YM_HLI(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 3))));
            l.setP3YM_HLI_F(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 4))));
            l.setP3YM_HLI_M(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 5))));
            l.setP3HLINHE(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 6))));
            l.setP3HLINHE_F(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 7))));
            l.setP3HLINHE_M(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 8))));
            l.setP3HLI_HE(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 9))));
            l.setP3HLI_HE_F(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 10))));
            l.setP3HLI_HE_M(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 11))));
            l.setP5_HLI(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 12))));
            l.setP5_HLI_NHE(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 13))));
            l.setP5_HLI_HE(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 14))));
            l.setPHOG_IND(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 15))));
            l.setPOB_AFRO(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 16))));
            l.setPOB_AFRO_F(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 17))));
            l.setPOB_AFRO_M(Integer.parseInt(String.valueOf(modelo.getValueAt(f, 18))));
            return l;
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtENTIDAD.setText("");
        txtMUN.setText("");
        txtLOC.setText("");

        txtP3YM_HLI.setText("");
        txtP3YM_HLI_F.setText("");
        txtP3YM_HLI_M.setText("");

        txtP3HLINHE.setText("");
        txtP3HLINHE_F.setText("");
        txtP3HLINHE_M.setText("");

        txtP3HLI_HE.setText("");
        txtP3HLI_HE_F.setText("");
        txtP3HLI_HE_M.setText("");

        txtP5_HLI.setText("");
        txtP5_HLI_NHE.setText("");
        txtP5_HLI_HE.setText("");

        txtPHOG_IND.setText("");

        txtPOB_AFRO.setText("");
        txtPOB_AFRO_F.setText("");
        txtPOB_AFRO_M.setText("");

        // Rehabilitar claves para que puedas insertar un nuevo registro
        txtENTIDAD.setEditable(true);
        txtMUN.setEditable(true);
        txtLOC.setEditable(true);
    }

    // BOTÓN PERSONALIZADO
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
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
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