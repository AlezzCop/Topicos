/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author kimye
 */
import com.general.modelo.Salud;
import com.general.modelo.SaludDAO;
import com.general.controlador.SaludController;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class SaludVista extends JFrame {

    // PALETA DE COLORES
    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    private JTable tablaSalud;
    private DefaultTableModel modelo;
    private JTextField txtENTIDAD, txtMUN, txtLOC, txtPSINDER, txtPDER_SS, txtPDER_IMSS, txtPDER_ISTE,
            txtPDER_ISTEE, txtPAFIL_PDOM, txtPDER_SEGP, txtPDER_IMSSB, txtPAFIL_IPRIV, txtPAFIL_OTRAI;

    public JButton btnInsertar, btnActualizar, btnBorrar;

    private final String[] columnas = {
            "ENTIDAD", "MUN", "LOC", "PSINDER", "PDER_SS", "PDER_IMSS",
            "PDER_ISTE", "PDER_ISTEE", "PAFIL_PDOM", "PDER_SEGP", "PDER_IMSSB",
            "PAFIL_IPRIV", "PAFIL_OTRAI"
    };

    public SaludVista() {
        setTitle("INEGI -Salud");
        setSize(1200, 720);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // 1. ENCABEZADO

        JLabel lblTitulo = new JLabel("SALUD", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 30));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. TABLA
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tablaSalud = new JTable(modelo);
        estilizarTablaRetro(tablaSalud); // estilo

        JScrollPane scroll = new JScrollPane(tablaSalud);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        // Panel contenedor para márgenes
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        // 3. PANEL DE CAMPOS
        JPanel panelCamposInterno = new JPanel(new GridLayout(13, 2, 8, 8));
        panelCamposInterno.setBackground(AZUL_PASTEL);
        panelCamposInterno.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Inicializar campos con Helper
        txtENTIDAD = agregarCampoRetro(panelCamposInterno, "ENTIDAD:");
        txtMUN = agregarCampoRetro(panelCamposInterno, "MUN:");
        txtLOC = agregarCampoRetro(panelCamposInterno, "LOC:");
        txtPSINDER = agregarCampoRetro(panelCamposInterno, "PSINDER:");
        txtPDER_SS = agregarCampoRetro(panelCamposInterno, "PDER_SS:");
        txtPDER_IMSS = agregarCampoRetro(panelCamposInterno, "PDER_IMSS:");
        txtPDER_ISTE = agregarCampoRetro(panelCamposInterno, "PDER_ISTE:");
        txtPDER_ISTEE = agregarCampoRetro(panelCamposInterno, "PDER_ISTEE:");
        txtPAFIL_PDOM = agregarCampoRetro(panelCamposInterno, "PAFIL_PDOM:");
        txtPDER_SEGP = agregarCampoRetro(panelCamposInterno, "PDER_SEGP:");
        txtPDER_IMSSB = agregarCampoRetro(panelCamposInterno, "PDER_IMSSB:");
        txtPAFIL_IPRIV = agregarCampoRetro(panelCamposInterno, "PAFIL_IPRIV:");
        txtPAFIL_OTRAI = agregarCampoRetro(panelCamposInterno, "PAFIL_OTRAI:");

        // Scroll para el formulario
        JScrollPane camposScroll = new JScrollPane(panelCamposInterno);
        camposScroll.setPreferredSize(new Dimension(380, 0));
        camposScroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        camposScroll.getVerticalScrollBar().setUnitIncrement(16);

        // Wrapper con título
        JPanel panelFormWrapper = new JPanel(new BorderLayout());
        panelFormWrapper.setBackground(AZUL_PASTEL);
        panelFormWrapper.setBorder(new EmptyBorder(0, 20, 0, 10));

        JLabel lblDatos = new JLabel("DATOS DEL REGISTRO", SwingConstants.CENTER);
        lblDatos.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblDatos.setForeground(AZUL_OSCURO);
        lblDatos.setBorder(new EmptyBorder(0, 0, 10, 0));

        panelFormWrapper.add(lblDatos, BorderLayout.NORTH);
        panelFormWrapper.add(camposScroll, BorderLayout.CENTER);

        add(panelFormWrapper, BorderLayout.WEST);

        // 4. PANEL DE BOTONES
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

        SaludDAO dao = new SaludDAO();
        new SaludController(this, dao);

        // EVENTOS
        tablaSalud.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaSalud.getSelectedRow();
                if (fila >= 0) {
                    JTextField[] campos = getCampos();
                    for (int i = 0; i < columnas.length; i++) {
                        Object v = modelo.getValueAt(fila, i);
                        String txt = v == null ? "" : v.toString();
                        if (i < campos.length) {
                            campos[i].setText(txt);
                        }
                    }
                }
            }
        });
    }

    // HELPERS VISUALES
    private JTextField agregarCampoRetro(JPanel panel, String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Monospaced", Font.BOLD, 12));
        label.setForeground(AZUL_OSCURO);

        JTextField campo = new JTextField();
        campo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        campo.setBackground(BLANCO_HUESO);
        campo.setForeground(Color.BLACK);
        campo.setCaretColor(AZUL_OSCURO);
        // Borde grueso + padding
        campo.setBorder(new CompoundBorder(
                new LineBorder(AZUL_OSCURO, 2),
                new EmptyBorder(4, 4, 4, 4)));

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
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Importante por 13 columnas

        // Ancho base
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
    public void mostrarSaluds(List<Salud> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Salud s : lista) {
                Object[] fila = new Object[] {
                        s.getENTIDAD(), s.getMUN(), s.getLOC(),
                        s.getPSINDER(), s.getPDER_SS(), s.getPDER_IMSS(),
                        s.getPDER_ISTE(), s.getPDER_ISTEE(), s.getPAFIL_PDOM(),
                        s.getPDER_SEGP(), s.getPDER_IMSSB(), s.getPAFIL_IPRIV(),
                        s.getPAFIL_OTRAI()
                };
                modelo.addRow(fila);
            }
        });
    }

    public Salud getSaludFromForm() {
        try {
            int[] vals = new int[13];
            JTextField[] campos = getCampos();
            for (int i = 0; i < vals.length; i++) {
                String t = campos[i].getText().trim();
                vals[i] = t.isEmpty() ? 0 : Integer.parseInt(t);
            }
            return new Salud(
                    vals[0], vals[1], vals[2],
                    vals[3], vals[4], vals[5],
                    vals[6], vals[7], vals[8],
                    vals[9], vals[10], vals[11],
                    vals[12]);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números en los campos numéricos.", "Formato inválido",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    public Salud getSelectedFromTable() {
        int fila = tablaSalud.getSelectedRow();
        if (fila < 0)
            return null;
        try {
            Object[] vals = new Object[columnas.length];
            for (int i = 0; i < columnas.length; i++)
                vals[i] = modelo.getValueAt(fila, i);
            return new Salud(
                    Integer.parseInt(vals[0].toString()),
                    Integer.parseInt(vals[1].toString()),
                    Integer.parseInt(vals[2].toString()),
                    Integer.parseInt(vals[3].toString()),
                    Integer.parseInt(vals[4].toString()),
                    Integer.parseInt(vals[5].toString()),
                    Integer.parseInt(vals[6].toString()),
                    Integer.parseInt(vals[7].toString()),
                    Integer.parseInt(vals[8].toString()),
                    Integer.parseInt(vals[9].toString()),
                    Integer.parseInt(vals[10].toString()),
                    Integer.parseInt(vals[11].toString()),
                    Integer.parseInt(vals[12].toString()));
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        for (JTextField t : getCampos())
            t.setText("");
    }

    // Helper público
    public JTextField[] getCampos() {
        return new JTextField[] {
                txtENTIDAD, txtMUN, txtLOC, txtPSINDER, txtPDER_SS, txtPDER_IMSS,
                txtPDER_ISTE, txtPDER_ISTEE, txtPAFIL_PDOM, txtPDER_SEGP, txtPDER_IMSSB,
                txtPAFIL_IPRIV, txtPAFIL_OTRAI
        };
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