/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author kimye
 */
import com.general.modelo.Edades;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

import com.general.modelo.EdadesDAO;
import com.general.controlador.EdadesController;

public class EdadesVista extends JFrame {

    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    public JTable tabla;
    public DefaultTableModel modelo;
    public JButton btnInsertar, btnActualizar, btnBorrar;

    private JTextField txtENTIDAD, txtMUN, txtLOC;
    private JTextField[] ageFields; // 54 campos (18 grupos * 3)

    public EdadesVista() {
        setTitle("INEGI - Distribución por Edades");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // ENCABEZADO
        JLabel titulo = new JLabel("DISTRIBUCIÓN POR EDADES", JLabel.CENTER);
        titulo.setFont(new Font("Courier New", Font.BOLD, 30));
        titulo.setForeground(AZUL_OSCURO);
        titulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        add(titulo, BorderLayout.NORTH);

        // TABLA
        String[] columnas = {
                "ENTIDAD", "MUN", "LOC",
                "P_0A4", "P_0A4_F", "P_0A4_M",
                "P_5A9", "P_5A9_F", "P_5A9_M",
                "P_10A14", "P_10A14_F", "P_10A14_M",
                "P_15A19", "P_15A19_F", "P_15A19_M",
                "P_20A24", "P_20A24_F", "P_20A24_M",
                "P_25A29", "P_25A29_F", "P_25A29_M",
                "P_30A34", "P_30A34_F", "P_30A34_M",
                "P_35A39", "P_35A39_F", "P_35A39_M",
                "P_40A44", "P_40A44_F", "P_40A44_M",
                "P_45A49", "P_45A49_F", "P_45A49_M",
                "P_50A54", "P_50A54_F", "P_50A54_M",
                "P_55A59", "P_55A59_F", "P_55A59_M",
                "P_60A64", "P_60A64_F", "P_60A64_M",
                "P_65A69", "P_65A69_F", "P_65A69_M",
                "P_70A74", "P_70A74_F", "P_70A74_M",
                "P_75A79", "P_75A79_F", "P_75A79_M",
                "P_80A84", "P_80A84_F", "P_80A84_M",
                "P_85YMAS", "P_85YMAS_F", "P_85YMAS_M"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        estilizarTablaRetro(tabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);
        add(panelTabla, BorderLayout.CENTER);

        // PANEL LATERAL (campos)
        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBackground(AZUL_PASTEL);
        side.setBorder(new EmptyBorder(10, 10, 10, 10));

        // IDENTIFICADORES
        JPanel idPanel = new JPanel(new GridLayout(3, 2, 6, 6));
        idPanel.setBackground(AZUL_PASTEL);
        idPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        txtENTIDAD = crearCampoRetro();
        txtMUN = crearCampoRetro();
        txtLOC = crearCampoRetro();

        idPanel.add(crearLabel("ENTIDAD:"));
        idPanel.add(txtENTIDAD);
        idPanel.add(crearLabel("MUNICIPIO:"));
        idPanel.add(txtMUN);
        idPanel.add(crearLabel("LOCALIDAD:"));
        idPanel.add(txtLOC);

        side.add(makeCollapsible("IDENTIFICADORES", idPanel));
        side.add(Box.createVerticalStrut(10));

        // Grupos de edad dinámicos
        String[] groups = { "0-4", "5-9", "10-14", "15-19", "20-24", "25-29", "30-34", "35-39",
                "40-44", "45-49", "50-54", "55-59", "60-64", "65-69", "70-74",
                "75-79", "80-84", "85+" };

        ageFields = new JTextField[groups.length * 3];
        int idx = 0;
        for (String g : groups) {
            JPanel gp = new JPanel(new GridLayout(3, 2, 6, 6));
            gp.setBackground(AZUL_PASTEL);
            gp.setBorder(new EmptyBorder(10, 10, 10, 10));

            JTextField tTot = crearCampoRetro();
            JTextField tF = crearCampoRetro();
            JTextField tM = crearCampoRetro();

            ageFields[idx++] = tTot;
            ageFields[idx++] = tF;
            ageFields[idx++] = tM;

            gp.add(crearLabel("Total " + g + ":"));
            gp.add(tTot);
            gp.add(crearLabel("Fem " + g + ":"));
            gp.add(tF);
            gp.add(crearLabel("Masc " + g + ":"));
            gp.add(tM);

            side.add(makeCollapsible("RANGO " + g, gp));
            side.add(Box.createVerticalStrut(5));
        }

        // BOTONES
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botones.setBackground(AZUL_PASTEL);

        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");

        Dimension dimBoton = new Dimension(140, 40);
        btnInsertar.setPreferredSize(dimBoton);
        btnActualizar.setPreferredSize(dimBoton);
        btnBorrar.setPreferredSize(dimBoton);

        botones.add(btnInsertar);
        botones.add(btnActualizar);
        botones.add(btnBorrar);

        side.add(Box.createVerticalStrut(20));
        side.add(botones);

        JScrollPane sideScroll = new JScrollPane(side);
        sideScroll.setPreferredSize(new Dimension(380, 0));
        sideScroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        sideScroll.getVerticalScrollBar().setUnitIncrement(20);

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBackground(AZUL_PASTEL);
        panelIzquierdo.setBorder(new EmptyBorder(0, 20, 0, 10));
        panelIzquierdo.add(sideScroll, BorderLayout.CENTER);
        add(panelIzquierdo, BorderLayout.WEST);

        // Conectar controlador
        EdadesDAO dao = new EdadesDAO();
        new EdadesController(this, dao);

        // Evento de selección - llenar formulario (asegura correspondencia)
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tabla.getSelectedRow();
                if (r < 0)
                    return;
                txtENTIDAD.setText(valueAt(r, 0));
                txtMUN.setText(valueAt(r, 1));
                txtLOC.setText(valueAt(r, 2));
                // cargar ageFields
                for (int i = 0; i < ageFields.length; i++) {
                    ageFields[i].setText(valueAt(r, 3 + i));
                }
            }
        });
    }

    // helpers visuales
    private JPanel makeCollapsible(String title, JComponent content) {
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BorderLayout());
        wrapper.setBackground(AZUL_PASTEL);

        JButton header = new JButton(title + "  [+]");
        header.setFont(new Font("Monospaced", Font.BOLD, 14));
        header.setForeground(AZUL_OSCURO);
        header.setBackground(BLANCO_HUESO);
        header.setFocusPainted(false);
        header.setHorizontalAlignment(SwingConstants.LEFT);
        header.setBorder(new LineBorder(AZUL_OSCURO, 2));
        header.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel contWrap = new JPanel(new BorderLayout());
        contWrap.add(content, BorderLayout.CENTER);
        contWrap.setBorder(new LineBorder(AZUL_OSCURO, 2));
        contWrap.setVisible(false);

        header.addActionListener(e -> {
            boolean visible = !contWrap.isVisible();
            contWrap.setVisible(visible);
            header.setText(title + (visible ? "  [-]" : "  [+]"));
            header.setBackground(visible ? new Color(230, 230, 220) : BLANCO_HUESO);
            SwingUtilities.getWindowAncestor(wrapper).validate();
        });

        header.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                header.setBackground(Color.WHITE);
            }

            public void mouseExited(MouseEvent e) {
                header.setBackground(contWrap.isVisible() ? new Color(230, 230, 220) : BLANCO_HUESO);
            }
        });

        wrapper.add(header, BorderLayout.NORTH);
        wrapper.add(contWrap, BorderLayout.CENTER);
        return wrapper;
    }

    private JLabel crearLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Monospaced", Font.BOLD, 12));
        lbl.setForeground(AZUL_OSCURO);
        return lbl;
    }

    private JTextField crearCampoRetro() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt.setBackground(BLANCO_HUESO);
        txt.setForeground(Color.BLACK);
        txt.setCaretColor(AZUL_OSCURO);
        txt.setBorder(new CompoundBorder(
                new LineBorder(AZUL_OSCURO, 1),
                new EmptyBorder(2, 4, 2, 4)));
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
            tabla.getColumnModel().getColumn(i).setPreferredWidth(80);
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

    // Lógica pública usada por el controller
    public void mostrarEdades(List<Edades> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Edades e : lista) {
                Object[] fila = new Object[57];
                fila[0] = e.getENTIDAD();
                fila[1] = e.getMUN();
                fila[2] = e.getLOC();
                int k = 3;
                fila[k++] = e.getP_0A4();
                fila[k++] = e.getP_0A4_F();
                fila[k++] = e.getP_0A4_M();
                fila[k++] = e.getP_5A9();
                fila[k++] = e.getP_5A9_F();
                fila[k++] = e.getP_5A9_M();
                fila[k++] = e.getP_10A14();
                fila[k++] = e.getP_10A14_F();
                fila[k++] = e.getP_10A14_M();
                fila[k++] = e.getP_15A19();
                fila[k++] = e.getP_15A19_F();
                fila[k++] = e.getP_15A19_M();
                fila[k++] = e.getP_20A24();
                fila[k++] = e.getP_20A24_F();
                fila[k++] = e.getP_20A24_M();
                fila[k++] = e.getP_25A29();
                fila[k++] = e.getP_25A29_F();
                fila[k++] = e.getP_25A29_M();
                fila[k++] = e.getP_30A34();
                fila[k++] = e.getP_30A34_F();
                fila[k++] = e.getP_30A34_M();
                fila[k++] = e.getP_35A39();
                fila[k++] = e.getP_35A39_F();
                fila[k++] = e.getP_35A39_M();
                fila[k++] = e.getP_40A44();
                fila[k++] = e.getP_40A44_F();
                fila[k++] = e.getP_40A44_M();
                fila[k++] = e.getP_45A49();
                fila[k++] = e.getP_45A49_F();
                fila[k++] = e.getP_45A49_M();
                fila[k++] = e.getP_50A54();
                fila[k++] = e.getP_50A54_F();
                fila[k++] = e.getP_50A54_M();
                fila[k++] = e.getP_55A59();
                fila[k++] = e.getP_55A59_F();
                fila[k++] = e.getP_55A59_M();
                fila[k++] = e.getP_60A64();
                fila[k++] = e.getP_60A64_F();
                fila[k++] = e.getP_60A64_M();
                fila[k++] = e.getP_65A69();
                fila[k++] = e.getP_65A69_F();
                fila[k++] = e.getP_65A69_M();
                fila[k++] = e.getP_70A74();
                fila[k++] = e.getP_70A74_F();
                fila[k++] = e.getP_70A74_M();
                fila[k++] = e.getP_75A79();
                fila[k++] = e.getP_75A79_F();
                fila[k++] = e.getP_75A79_M();
                fila[k++] = e.getP_80A84();
                fila[k++] = e.getP_80A84_F();
                fila[k++] = e.getP_80A84_M();
                fila[k++] = e.getP_85YMAS();
                fila[k++] = e.getP_85YMAS_F();
                fila[k++] = e.getP_85YMAS_M();
                modelo.addRow(fila);
            }
        });
    }

    public Edades getEdadesFromForm() {
        try {
            Edades e = new Edades();
            e.setENTIDAD(parse(txtENTIDAD.getText()));
            e.setMUN(parse(txtMUN.getText()));
            e.setLOC(parse(txtLOC.getText()));
            int k = 0;
            e.setP_0A4(parse(ageFields[k++].getText()));
            e.setP_0A4_F(parse(ageFields[k++].getText()));
            e.setP_0A4_M(parse(ageFields[k++].getText()));
            e.setP_5A9(parse(ageFields[k++].getText()));
            e.setP_5A9_F(parse(ageFields[k++].getText()));
            e.setP_5A9_M(parse(ageFields[k++].getText()));
            e.setP_10A14(parse(ageFields[k++].getText()));
            e.setP_10A14_F(parse(ageFields[k++].getText()));
            e.setP_10A14_M(parse(ageFields[k++].getText()));
            e.setP_15A19(parse(ageFields[k++].getText()));
            e.setP_15A19_F(parse(ageFields[k++].getText()));
            e.setP_15A19_M(parse(ageFields[k++].getText()));
            e.setP_20A24(parse(ageFields[k++].getText()));
            e.setP_20A24_F(parse(ageFields[k++].getText()));
            e.setP_20A24_M(parse(ageFields[k++].getText()));
            e.setP_25A29(parse(ageFields[k++].getText()));
            e.setP_25A29_F(parse(ageFields[k++].getText()));
            e.setP_25A29_M(parse(ageFields[k++].getText()));
            e.setP_30A34(parse(ageFields[k++].getText()));
            e.setP_30A34_F(parse(ageFields[k++].getText()));
            e.setP_30A34_M(parse(ageFields[k++].getText()));
            e.setP_35A39(parse(ageFields[k++].getText()));
            e.setP_35A39_F(parse(ageFields[k++].getText()));
            e.setP_35A39_M(parse(ageFields[k++].getText()));
            e.setP_40A44(parse(ageFields[k++].getText()));
            e.setP_40A44_F(parse(ageFields[k++].getText()));
            e.setP_40A44_M(parse(ageFields[k++].getText()));
            e.setP_45A49(parse(ageFields[k++].getText()));
            e.setP_45A49_F(parse(ageFields[k++].getText()));
            e.setP_45A49_M(parse(ageFields[k++].getText()));
            e.setP_50A54(parse(ageFields[k++].getText()));
            e.setP_50A54_F(parse(ageFields[k++].getText()));
            e.setP_50A54_M(parse(ageFields[k++].getText()));
            e.setP_55A59(parse(ageFields[k++].getText()));
            e.setP_55A59_F(parse(ageFields[k++].getText()));
            e.setP_55A59_M(parse(ageFields[k++].getText()));
            e.setP_60A64(parse(ageFields[k++].getText()));
            e.setP_60A64_F(parse(ageFields[k++].getText()));
            e.setP_60A64_M(parse(ageFields[k++].getText()));
            e.setP_65A69(parse(ageFields[k++].getText()));
            e.setP_65A69_F(parse(ageFields[k++].getText()));
            e.setP_65A69_M(parse(ageFields[k++].getText()));
            e.setP_70A74(parse(ageFields[k++].getText()));
            e.setP_70A74_F(parse(ageFields[k++].getText()));
            e.setP_70A74_M(parse(ageFields[k++].getText()));
            e.setP_75A79(parse(ageFields[k++].getText()));
            e.setP_75A79_F(parse(ageFields[k++].getText()));
            e.setP_75A79_M(parse(ageFields[k++].getText()));
            e.setP_80A84(parse(ageFields[k++].getText()));
            e.setP_80A84_F(parse(ageFields[k++].getText()));
            e.setP_80A84_M(parse(ageFields[k++].getText()));
            e.setP_85YMAS(parse(ageFields[k++].getText()));
            e.setP_85YMAS_F(parse(ageFields[k++].getText()));
            e.setP_85YMAS_M(parse(ageFields[k++].getText()));
            return e;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números en los campos numéricos.", "Formato inválido",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    private int parse(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? 0 : Integer.parseInt(s);
    }

    public Edades getSelectedFromTable() {
        int r = tabla.getSelectedRow();
        if (r < 0)
            return null;
        try {
            Edades e = new Edades();
            e.setENTIDAD(Integer.parseInt(valueAt(r, 0)));
            e.setMUN(Integer.parseInt(valueAt(r, 1)));
            e.setLOC(Integer.parseInt(valueAt(r, 2)));
            int k = 3;
            e.setP_0A4(Integer.parseInt(valueAt(r, k++)));
            e.setP_0A4_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_0A4_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_5A9(Integer.parseInt(valueAt(r, k++)));
            e.setP_5A9_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_5A9_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_10A14(Integer.parseInt(valueAt(r, k++)));
            e.setP_10A14_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_10A14_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_15A19(Integer.parseInt(valueAt(r, k++)));
            e.setP_15A19_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_15A19_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_20A24(Integer.parseInt(valueAt(r, k++)));
            e.setP_20A24_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_20A24_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_25A29(Integer.parseInt(valueAt(r, k++)));
            e.setP_25A29_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_25A29_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_30A34(Integer.parseInt(valueAt(r, k++)));
            e.setP_30A34_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_30A34_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_35A39(Integer.parseInt(valueAt(r, k++)));
            e.setP_35A39_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_35A39_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_40A44(Integer.parseInt(valueAt(r, k++)));
            e.setP_40A44_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_40A44_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_45A49(Integer.parseInt(valueAt(r, k++)));
            e.setP_45A49_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_45A49_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_50A54(Integer.parseInt(valueAt(r, k++)));
            e.setP_50A54_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_50A54_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_55A59(Integer.parseInt(valueAt(r, k++)));
            e.setP_55A59_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_55A59_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_60A64(Integer.parseInt(valueAt(r, k++)));
            e.setP_60A64_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_60A64_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_65A69(Integer.parseInt(valueAt(r, k++)));
            e.setP_65A69_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_65A69_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_70A74(Integer.parseInt(valueAt(r, k++)));
            e.setP_70A74_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_70A74_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_75A79(Integer.parseInt(valueAt(r, k++)));
            e.setP_75A79_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_75A79_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_80A84(Integer.parseInt(valueAt(r, k++)));
            e.setP_80A84_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_80A84_M(Integer.parseInt(valueAt(r, k++)));
            e.setP_85YMAS(Integer.parseInt(valueAt(r, k++)));
            e.setP_85YMAS_F(Integer.parseInt(valueAt(r, k++)));
            e.setP_85YMAS_M(Integer.parseInt(valueAt(r, k++)));
            return e;
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtENTIDAD.setText("");
        txtMUN.setText("");
        txtLOC.setText("");
        for (JTextField t : ageFields)
            t.setText("");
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
            int width = getWidth(), height = getHeight(), arc = 20, shadowOffset = 4;
            g2.setColor(SOMBRA_RETRO);
            g2.fillRoundRect(shadowOffset, shadowOffset, width - shadowOffset, height - shadowOffset, arc, arc);
            g2.setColor(isHovered ? Color.WHITE : BLANCO_HUESO);
            if (isHovered)
                g2.translate(1, 1);
            g2.fillRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);
            g2.setColor(AZUL_OSCURO);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);
            super.paintComponent(g2);
        }
    }
}
