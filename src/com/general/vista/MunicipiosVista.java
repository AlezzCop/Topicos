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
import com.general.modelo.Municipio;
import com.general.modelo.MunicipiosDAO;
import com.general.controlador.MunicipiosController;

public class MunicipiosVista extends JFrame {
    // PALETA DE COLORES
    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);
    public int identidadOriginal = -1;
    public int idMunicipioOriginal = -1;

    public JTable tablaMunicipios;
    public DefaultTableModel modelo;
    public JTextField txtIdEntidad, txtIdMunicipio, txtNomMunicipio;
    public JButton btnInsertar, btnActualizar, btnBorrar;

    private final String[] columnas = { "IDENTIDAD", "IDMUNICIPIO", "NOM_MUNICIPIO" };

    public MunicipiosVista() {
        setTitle("INEGI - Municipios");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // 1. ENCABEZADO
        JLabel lblTitulo = new JLabel("MUNICIPIOS", JLabel.CENTER);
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
        tablaMunicipios = new JTable(modelo);
        estilizarTablaRetro(tablaMunicipios); // Estilo

        JScrollPane scroll = new JScrollPane(tablaMunicipios);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        // Panel contenedor para márgenes
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        // 3. PANEL DE CAMPOS
        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new BoxLayout(panelCampos, BoxLayout.Y_AXIS));
        panelCampos.setBackground(AZUL_PASTEL);
        panelCampos.setBorder(new EmptyBorder(10, 20, 10, 10));
        panelCampos.setPreferredSize(new Dimension(300, 0));

        // Campos
        txtIdEntidad = crearCampoRetro();
        txtIdMunicipio = crearCampoRetro();
        txtNomMunicipio = crearCampoRetro();

        agregarCampoAlPanel(panelCampos, "ID ENTIDAD:", txtIdEntidad);
        agregarCampoAlPanel(panelCampos, "ID MUNICIPIO:", txtIdMunicipio);
        agregarCampoAlPanel(panelCampos, "NOMBRE MUNICIPIO:", txtNomMunicipio);

        // Título pequeño para la sección
        JPanel wrapperIzq = new JPanel(new BorderLayout());
        wrapperIzq.setBackground(AZUL_PASTEL);
        JLabel lblForm = new JLabel("DATOS DEL MUNICIPIO", SwingConstants.CENTER);
        lblForm.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblForm.setForeground(AZUL_OSCURO);
        lblForm.setBorder(new EmptyBorder(0, 0, 10, 0));

        wrapperIzq.add(lblForm, BorderLayout.NORTH);
        wrapperIzq.add(panelCampos, BorderLayout.CENTER);

        add(wrapperIzq, BorderLayout.WEST);

        // 4. PANEL DE BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panelBotones.setBackground(AZUL_PASTEL);

        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);
        panelBotones.add(Box.createHorizontalStrut(20));

        add(panelBotones, BorderLayout.SOUTH);

        MunicipiosDAO dao = new MunicipiosDAO();
        new MunicipiosController(this, dao);

        // Evento
        tablaMunicipios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaMunicipios.getSelectedRow();
                if (fila >= 0) {
                    txtIdEntidad.setText(valueAt(fila, 0));
                    txtIdMunicipio.setText(valueAt(fila, 1));
                    txtNomMunicipio.setText(valueAt(fila, 2));
                    identidadOriginal = Integer.parseInt(valueAt(fila, 0));
                    idMunicipioOriginal = Integer.parseInt(valueAt(fila, 1));
                }
            }
        });
    }

    public Municipio getMunicipioConPKOriginal() {
        try {
            int nuevaEnt = Integer.parseInt(txtIdEntidad.getText().trim());
            int nuevoMun = Integer.parseInt(txtIdMunicipio.getText().trim());
            String nombre = txtNomMunicipio.getText().trim();

            Municipio m = new Municipio(nuevaEnt, nuevoMun, nombre);
            return m;

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique los datos numéricos.");
            return null;
        }
    }

    // HELPERS
    private void agregarCampoAlPanel(JPanel panel, String labelText, JTextField campo) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Monospaced", Font.BOLD, 14));
        label.setForeground(AZUL_OSCURO);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(campo);
        panel.add(Box.createVerticalStrut(20));
    }

    private JTextField crearCampoRetro() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txt.setBackground(BLANCO_HUESO);
        txt.setForeground(Color.BLACK);
        txt.setCaretColor(AZUL_OSCURO);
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

    private String valueAt(int row, int col) {
        Object v = modelo.getValueAt(row, col);
        return v == null ? "" : v.toString();
    }

    // MÉTODOS
    public void mostrarMunicipios(List<Municipio> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Municipio m : lista) {
                modelo.addRow(new Object[] {
                        m.getIDENTIDAD(),
                        m.getIDMUNICIPIO(),
                        m.getNOM_MUNICIPIO()
                });
            }
        });
    }

    public Municipio getMunicipioFromForm() {
        try {
            int idEnt = Integer.parseInt(txtIdEntidad.getText().trim());
            int idMun = Integer.parseInt(txtIdMunicipio.getText().trim());
            String nombre = txtNomMunicipio.getText().trim();
            return new Municipio(idEnt, idMun, nombre);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "IDENTIDAD e IDMUNICIPIO deben ser números.", "Formato inválido",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    public Municipio getSelectedFromTable() {
        int fila = tablaMunicipios.getSelectedRow();
        if (fila < 0)
            return null;
        try {
            int idEnt = Integer.parseInt(valueAt(fila, 0));
            int idMun = Integer.parseInt(valueAt(fila, 1));
            String nombre = valueAt(fila, 2);
            return new Municipio(idEnt, idMun, nombre);
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtIdEntidad.setText("");
        txtIdMunicipio.setText("");
        txtNomMunicipio.setText("");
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