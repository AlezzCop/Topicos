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
import com.general.modelo.Vivienda;
import com.general.modelo.ViviendaDAO;
import com.general.controlador.ViviendaController;

public class ViviendaVista extends JFrame {

    // PALETA DE COLORES
    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    // COMPONENTES PÚBLICOS

    public JTable tablaVivienda;
    public DefaultTableModel modelo;
    public JTextField txtEntidad, txtMun, txtLoc, txtVivtot, txtTvivhab, txtTvivpar,
            txtVivparHab, txtVivparhCv, txtTvivparhab, txtVivparDes, txtVivparUt, txtOcupvivpar;

    public JButton btnInsertar, btnActualizar, btnBorrar;

    private final String[] columnas = {
            "ENTIDAD", "MUN", "LOC", "VIVTOT", "TVIVHAB", "TVIVPAR",
            "VIVPAR_HAB", "VIVPARH_CV", "TVIVPARHAB", "VIVPAR_DES", "VIVPAR_UT", "OCUPVIVPAR"
    };

    public ViviendaVista() {
        setTitle("INEGI -Vivienda");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // 1. ENCABEZADO

        JLabel lblTitulo = new JLabel("VIVIENDA", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 30));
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
        tablaVivienda = new JTable(modelo);
        estilizarTablaRetro(tablaVivienda); // Estilo visual

        JScrollPane scroll = new JScrollPane(tablaVivienda);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        // Panel contenedor para márgenes
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        // 3. PANEL DE CAMPOS
        JPanel panelCamposInterno = new JPanel(new GridLayout(12, 2, 8, 8));
        panelCamposInterno.setBackground(AZUL_PASTEL);
        panelCamposInterno.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Inicializar campos con Helper
        txtEntidad = agregarCampoRetro(panelCamposInterno, "ENTIDAD:");
        txtMun = agregarCampoRetro(panelCamposInterno, "MUN:");
        txtLoc = agregarCampoRetro(panelCamposInterno, "LOC:");
        txtVivtot = agregarCampoRetro(panelCamposInterno, "VIVTOT:");
        txtTvivhab = agregarCampoRetro(panelCamposInterno, "TVIVHAB:");
        txtTvivpar = agregarCampoRetro(panelCamposInterno, "TVIVPAR:");
        txtVivparHab = agregarCampoRetro(panelCamposInterno, "VIVPAR_HAB:");
        txtVivparhCv = agregarCampoRetro(panelCamposInterno, "VIVPARH_CV:");
        txtTvivparhab = agregarCampoRetro(panelCamposInterno, "TVIVPARHAB:");
        txtVivparDes = agregarCampoRetro(panelCamposInterno, "VIVPAR_DES:");
        txtVivparUt = agregarCampoRetro(panelCamposInterno, "VIVPAR_UT:");
        txtOcupvivpar = agregarCampoRetro(panelCamposInterno, "OCUPVIVPAR:");

        // Scroll para el formulario
        JScrollPane scrollCampos = new JScrollPane(panelCamposInterno);
        scrollCampos.setPreferredSize(new Dimension(380, 0));
        scrollCampos.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        scrollCampos.getVerticalScrollBar().setUnitIncrement(16);

        // Wrapper con título
        JPanel panelFormWrapper = new JPanel(new BorderLayout());
        panelFormWrapper.setBackground(AZUL_PASTEL);
        panelFormWrapper.setBorder(new EmptyBorder(0, 20, 0, 10));

        JLabel lblDatos = new JLabel("DATOS DEL CENSO", SwingConstants.CENTER);
        lblDatos.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblDatos.setForeground(AZUL_OSCURO);
        lblDatos.setBorder(new EmptyBorder(0, 0, 10, 0));

        panelFormWrapper.add(lblDatos, BorderLayout.NORTH);
        panelFormWrapper.add(scrollCampos, BorderLayout.CENTER);

        add(panelFormWrapper, BorderLayout.WEST);

        // 4. PANEL DE BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setBackground(AZUL_PASTEL);

        // Instanciar botones
        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);
        panelBotones.add(Box.createHorizontalStrut(20));

        add(panelBotones, BorderLayout.SOUTH);

        ViviendaDAO dao = new ViviendaDAO();
        new ViviendaController(this, dao);

        // EVENTOS

        tablaVivienda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaVivienda.getSelectedRow();
                if (fila >= 0) {
                    txtEntidad.setText(valueAt(fila, 0));
                    txtMun.setText(valueAt(fila, 1));
                    txtLoc.setText(valueAt(fila, 2));
                    txtVivtot.setText(valueAt(fila, 3));
                    txtTvivhab.setText(valueAt(fila, 4));
                    txtTvivpar.setText(valueAt(fila, 5));
                    txtVivparHab.setText(valueAt(fila, 6));
                    txtVivparhCv.setText(valueAt(fila, 7));
                    txtTvivparhab.setText(valueAt(fila, 8));
                    txtVivparDes.setText(valueAt(fila, 9));
                    txtVivparUt.setText(valueAt(fila, 10));
                    txtOcupvivpar.setText(valueAt(fila, 11));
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
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Importante por 12 columnas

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

    private String valueAt(int row, int col) {
        Object v = modelo.getValueAt(row, col);
        return v == null ? "" : v.toString();
    }

    // MÉTODOS

    public void mostrarViviendas(List<Vivienda> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Vivienda v : lista) {
                Object[] fila = new Object[] {
                        v.getENTIDAD(), v.getMUN(), v.getLOC(),
                        v.getVIVTOT(), v.getTVIVHAB(), v.getTVIVPAR(),
                        v.getVIVPAR_HAB(), v.getVIVPARH_CV(), v.getTVIVPARHAB(),
                        v.getVIVPAR_DES(), v.getVIVPAR_UT(), v.getOCUPVIVPAR()
                };
                modelo.addRow(fila);
            }
        });
    }

    public Vivienda getViviendaFromForm() {
        try {
            int e = txtEntidad.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtEntidad.getText().trim());
            int m = txtMun.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtMun.getText().trim());
            int l = txtLoc.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtLoc.getText().trim());
            int vivtot = txtVivtot.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtVivtot.getText().trim());
            int tvivhab = txtTvivhab.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtTvivhab.getText().trim());
            int tvivpar = txtTvivpar.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtTvivpar.getText().trim());
            int vivpar_hab = txtVivparHab.getText().trim().isEmpty() ? 0
                    : Integer.parseInt(txtVivparHab.getText().trim());
            int vivparh_cv = txtVivparhCv.getText().trim().isEmpty() ? 0
                    : Integer.parseInt(txtVivparhCv.getText().trim());
            int tvivparhab = txtTvivparhab.getText().trim().isEmpty() ? 0
                    : Integer.parseInt(txtTvivparhab.getText().trim());
            int vivpar_des = txtVivparDes.getText().trim().isEmpty() ? 0
                    : Integer.parseInt(txtVivparDes.getText().trim());
            int vivpar_ut = txtVivparUt.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtVivparUt.getText().trim());
            int ocupvivpar = txtOcupvivpar.getText().trim().isEmpty() ? 0
                    : Integer.parseInt(txtOcupvivpar.getText().trim());

            return new Vivienda(e, m, l, vivtot, tvivhab, tvivpar, vivpar_hab, vivparh_cv,
                    tvivparhab, vivpar_des, vivpar_ut, ocupvivpar);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números en campos numéricos.", "Formato inválido",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    public Vivienda getSelectedFromTable() {
        int fila = tablaVivienda.getSelectedRow();
        if (fila < 0)
            return null;
        try {
            int e = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
            int m = Integer.parseInt(modelo.getValueAt(fila, 1).toString());
            int l = Integer.parseInt(modelo.getValueAt(fila, 2).toString());
            int vivtot = Integer.parseInt(modelo.getValueAt(fila, 3).toString());
            int tvivhab = Integer.parseInt(modelo.getValueAt(fila, 4).toString());
            int tvivpar = Integer.parseInt(modelo.getValueAt(fila, 5).toString());
            int vivpar_hab = Integer.parseInt(modelo.getValueAt(fila, 6).toString());
            int vivparh_cv = Integer.parseInt(modelo.getValueAt(fila, 7).toString());
            int tvivparhab = Integer.parseInt(modelo.getValueAt(fila, 8).toString());
            int vivpar_des = Integer.parseInt(modelo.getValueAt(fila, 9).toString());
            int vivpar_ut = Integer.parseInt(modelo.getValueAt(fila, 10).toString());
            int ocupvivpar = Integer.parseInt(modelo.getValueAt(fila, 11).toString());

            return new Vivienda(e, m, l, vivtot, tvivhab, tvivpar, vivpar_hab, vivparh_cv,
                    tvivparhab, vivpar_des, vivpar_ut, ocupvivpar);
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtEntidad.setText("");
        txtMun.setText("");
        txtLoc.setText("");
        txtVivtot.setText("");
        txtTvivhab.setText("");
        txtTvivpar.setText("");
        txtVivparHab.setText("");
        txtVivparhCv.setText("");
        txtTvivparhab.setText("");
        txtVivparDes.setText("");
        txtVivparUt.setText("");
        txtOcupvivpar.setText("");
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