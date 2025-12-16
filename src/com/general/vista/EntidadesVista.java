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
import com.general.modelo.Entidades;
import com.general.modelo.EntidadesDAO;
import com.general.controlador.EntidadesController;

public class EntidadesVista extends JFrame {

    // PALETA DE COLORES
    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);
    public int identidadOriginal = -1;
    public JTable tablaEntidades;
    public DefaultTableModel modelo;
    public JTextField txtIDENTIDAD, txtNomEntidad, txtPobTot, txtPobFem, txtPobMas;
    public JButton btnInsertar, btnActualizar, btnBorrar;

    // Columnas
    private final String[] columnas = { "IDENTIDAD", "NOM_ENTIDAD", "POBTOT", "POBFEM", "POBMAS" };

    public EntidadesVista() {
        setTitle("INEGI - Gestión de Entidades");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // 1. ENCABEZADO
        JLabel lblTitulo = new JLabel("REGISTRO DE ENTIDADES", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 32));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. TABLA
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEntidades = new JTable(modelo);
        estilizarTablaRetro(tablaEntidades);

        JScrollPane scroll = new JScrollPane(tablaEntidades);
        scroll.getViewport().setBackground(BLANCO_HUESO);

        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        // Panel contenedor para dar margenes a la tabla
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20)); // Margen derecho
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        // 3. PANEL DE CAMPOS
        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new BoxLayout(panelCampos, BoxLayout.Y_AXIS)); // Layout vertical
        panelCampos.setBackground(AZUL_PASTEL);
        panelCampos.setBorder(new EmptyBorder(0, 20, 0, 10));
        panelCampos.setPreferredSize(new Dimension(280, 0));

        // Inicialización de campos
        txtIDENTIDAD = crearCampoRetro();
        txtNomEntidad = crearCampoRetro();
        txtPobTot = crearCampoRetro();
        txtPobFem = crearCampoRetro();
        txtPobMas = crearCampoRetro();

        // panel con etiquetas y espacios
        agregarCampoAlPanel(panelCampos, "IDENTIDAD:", txtIDENTIDAD);
        agregarCampoAlPanel(panelCampos, "NOMBRE ENTIDAD:", txtNomEntidad);
        agregarCampoAlPanel(panelCampos, "POB. TOTAL:", txtPobTot);
        agregarCampoAlPanel(panelCampos, "POB. FEMENINA:", txtPobFem);
        agregarCampoAlPanel(panelCampos, "POB. MASCULINA:", txtPobMas);

        add(panelCampos, BorderLayout.WEST);

        // 4. PANEL DE BOTONEs
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panelBotones.setBackground(AZUL_PASTEL);

        // clase interna RetroButton
        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);
        panelBotones.add(Box.createHorizontalStrut(20)); // Separador

        add(panelBotones, BorderLayout.SOUTH);

        EntidadesDAO dao = new EntidadesDAO();
        new EntidadesController(this, dao);

        // Listener de selección
        tablaEntidades.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaEntidades.getSelectedRow();
                if (fila >= 0) {
                    txtIDENTIDAD.setText(valueAt(fila, 0));
                    txtNomEntidad.setText(valueAt(fila, 1));
                    txtPobTot.setText(valueAt(fila, 2));
                    txtPobFem.setText(valueAt(fila, 3));
                    txtPobMas.setText(valueAt(fila, 4));
                    try {
                        identidadOriginal = Integer.parseInt(valueAt(fila, 0));
                    } catch (NumberFormatException ex) {
                        identidadOriginal = -1;
                    }
                }
            }
        });
    }

    // MÉTODOS
    public void mostrarEntidades(List<Entidades> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Entidades e : lista) {
                Object[] fila = new Object[] {
                        e.getIDENTIDAD(), e.getNOM_ENTIDAD(), e.getPOBTOT(), e.getPOBFEM(), e.getPOBMAS()
                };
                modelo.addRow(fila);
            }
        });
    }

    public Entidades getEntidadesFromForm() {
        try {
            int id = txtIDENTIDAD.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtIDENTIDAD.getText().trim());
            String nombre = txtNomEntidad.getText().trim();
            int pobtot = txtPobTot.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPobTot.getText().trim());
            int pobfem = txtPobFem.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPobFem.getText().trim());
            int pobmas = txtPobMas.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPobMas.getText().trim());

            return new Entidades(id, nombre, pobtot, pobfem, pobmas);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese números válidos en los campos de población.",
                    "Formato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    public Entidades getSelectedFromTable() {
        int fila = tablaEntidades.getSelectedRow();
        if (fila < 0)
            return null;
        try {
            Entidades e = new Entidades();
            e.setIDENTIDAD(Integer.parseInt(valueAt(fila, 0)));
            e.setNOM_ENTIDAD(valueAt(fila, 1));
            e.setPOBTOT(Integer.parseInt(valueAt(fila, 2)));
            e.setPOBFEM(Integer.parseInt(valueAt(fila, 3)));
            e.setPOBMAS(Integer.parseInt(valueAt(fila, 4)));
            return e;
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtIDENTIDAD.setText("");
        txtNomEntidad.setText("");
        txtPobTot.setText("");
        txtPobFem.setText("");
        txtPobMas.setText("");
        identidadOriginal = -1;
    }

    // HELPERS VISUALEs
    private String valueAt(int row, int col) {
        Object v = modelo.getValueAt(row, col);
        return v == null ? "" : v.toString();
    }

    private void agregarCampoAlPanel(JPanel panel, String labelText, JTextField campo) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Monospaced", Font.BOLD, 14));
        label.setForeground(AZUL_OSCURO);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(campo);
        panel.add(Box.createVerticalStrut(15));
    }

    private JTextField crearCampoRetro() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txt.setBackground(BLANCO_HUESO);
        txt.setForeground(Color.BLACK);
        txt.setCaretColor(AZUL_OSCURO);
        // Borde grueso + padding interno
        txt.setBorder(new CompoundBorder(
                new LineBorder(AZUL_OSCURO, 2),
                new EmptyBorder(5, 5, 5, 5)));
        txt.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txt.setAlignmentX(Component.LEFT_ALIGNMENT);
        return txt;
    }

    private void estilizarTablaRetro(JTable tabla) {
        tabla.setBackground(BLANCO_HUESO);
        tabla.setForeground(AZUL_OSCURO);
        tabla.setFont(new Font("Monospaced", Font.PLAIN, 13));
        tabla.setRowHeight(28);
        tabla.setGridColor(AZUL_OSCURO);
        tabla.setShowGrid(true);

        JTableHeader header = tabla.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row,
                        column);
                lbl.setBackground(AZUL_OSCURO);
                lbl.setForeground(BLANCO_HUESO);
                lbl.setFont(new Font("Courier New", Font.BOLD, 14));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createLineBorder(BLANCO_HUESO, 1));
                return lbl;
            }
        });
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
            setPreferredSize(new Dimension(130, 45)); // Tamaño estándar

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

            // Sombra
            g2.setColor(SOMBRA_RETRO);
            g2.fillRoundRect(shadowOffset, shadowOffset, width - shadowOffset, height - shadowOffset, arc, arc);

            // Botón
            if (isHovered) {
                g2.setColor(Color.WHITE);
                g2.translate(1, 1);
            } else {
                g2.setColor(BLANCO_HUESO);
            }

            g2.fillRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            // Borde
            g2.setColor(AZUL_OSCURO);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            super.paintComponent(g2);
        }
    }
}