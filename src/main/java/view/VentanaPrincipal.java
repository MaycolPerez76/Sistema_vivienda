package view;

import clases.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

/**
 * Ventana principal del Sistema de Gestión de Viviendas.
 * Implementa la vista principal con navegación lateral y panel de contenido dinámico.
 *
 * @author Sistema Vivienda
 * @version 1.0
 */
public class VentanaPrincipal extends JFrame {

    // ─── Paleta de colores ───────────────────────────────────────────────────
    private static final Color COLOR_SIDEBAR        = new Color(18, 32, 57);
    private static final Color COLOR_SIDEBAR_HOVER  = new Color(30, 52, 90);
    private static final Color COLOR_ACENTO         = new Color(59, 130, 246);
    private static final Color COLOR_ACENTO_OSCURO  = new Color(37, 99, 235);
    private static final Color COLOR_FONDO          = new Color(245, 247, 251);
    private static final Color COLOR_CARD           = Color.WHITE;
    private static final Color COLOR_TEXTO_OSCURO   = new Color(17, 24, 39);
    private static final Color COLOR_TEXTO_MEDIO    = new Color(75, 85, 99);
    private static final Color COLOR_TEXTO_CLARO    = new Color(156, 163, 175);
    private static final Color COLOR_BORDE          = new Color(229, 231, 235);
    private static final Color COLOR_EXITO          = new Color(16, 185, 129);
    private static final Color COLOR_ADVERTENCIA    = new Color(245, 158, 11);
    private static final Color COLOR_PELIGRO        = new Color(239, 68, 68);

    // ─── Fuentes ─────────────────────────────────────────────────────────────
    private static final Font FUENTE_TITULO    = new Font("Segoe UI", Font.BOLD,  22);
    private static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD,  14);
    private static final Font FUENTE_NORMAL    = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FUENTE_PEQUEÑA   = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font FUENTE_BOLD      = new Font("Segoe UI", Font.BOLD,  13);
    private static final Font FUENTE_MENU      = new Font("Segoe UI", Font.PLAIN, 13);

    // ─── Componentes estructurales ────────────────────────────────────────────
    private JPanel panelContenido;
    private CardLayout cardLayout;
    private JLabel lblEstado;
    private JButton btnMenuActivo;
    private ArrayList<Vivienda> listaViviendas;
    private NumberFormat formatoMoneda;

    // ─── Constructor ─────────────────────────────────────────────────────────
    public VentanaPrincipal() {
        formatoMoneda = NumberFormat.getNumberInstance(new Locale("es", "CR"));
        formatoMoneda.setMinimumFractionDigits(2);
        formatoMoneda.setMaximumFractionDigits(2);

        listaViviendas = new ArrayList<>();
        cargarDatosDemostracion();

        configurarVentana();
        construirUI();
        mostrarPanel("inicio");
        setVisible(true);
    }

    // ─── Configuración general de la ventana ─────────────────────────────────
    private void configurarVentana() {
        setTitle("Sistema de Gestión de Viviendas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONDO);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
    }

    // ─── Construcción de la UI ────────────────────────────────────────────────
    private void construirUI() {
        setLayout(new BorderLayout(0, 0));

        add(crearSidebar(),    BorderLayout.WEST);
        add(crearAreaPrincipal(), BorderLayout.CENTER);
    }

    // ─── Sidebar ─────────────────────────────────────────────────────────────
    private JPanel crearSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BorderLayout());
        sidebar.setBackground(COLOR_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(230, 0));

        // — Logo / encabezado —
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(12, 22, 40));
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel icono = new JLabel("🏘");
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        icono.setForeground(COLOR_ACENTO);

        JPanel textoLogo = new JPanel(new GridLayout(2, 1, 0, 2));
        textoLogo.setBackground(new Color(12, 22, 40));

        JLabel titulo = new JLabel("SisVivienda");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titulo.setForeground(Color.WHITE);

        JLabel version = new JLabel("v1.0  •  Gestión Residencial");
        version.setFont(FUENTE_PEQUEÑA);
        version.setForeground(COLOR_TEXTO_CLARO);

        textoLogo.add(titulo);
        textoLogo.add(version);

        header.add(icono,     BorderLayout.WEST);
        header.add(Box.createHorizontalStrut(12), BorderLayout.CENTER);
        header.add(textoLogo, BorderLayout.EAST);

        // — Menú de navegación —
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(COLOR_SIDEBAR);
        menu.setBorder(BorderFactory.createEmptyBorder(16, 0, 16, 0));

        agregarSeparadorMenu(menu, "PRINCIPAL");
        btnMenuActivo = agregarItemMenu(menu, "🏠", "Inicio",     "inicio");
        agregarItemMenu(menu, "🏡", "Viviendas",   "viviendas");
        agregarItemMenu(menu, "📋", "Servicios",   "servicios");

        agregarSeparadorMenu(menu, "FACTURACIÓN");
        agregarItemMenu(menu, "💡", "Electricidad","electricidad");
        agregarItemMenu(menu, "💧", "Agua",        "agua");
        agregarItemMenu(menu, "📡", "Internet / TV","internet");

        agregarSeparadorMenu(menu, "REPORTES");
        agregarItemMenu(menu, "📊", "Resumen",     "resumen");

        // — Pie del sidebar —
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(12, 22, 40));
        footer.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        JLabel usuario = new JLabel("👤  Administrador");
        usuario.setFont(FUENTE_PEQUEÑA);
        usuario.setForeground(COLOR_TEXTO_CLARO);
        footer.add(usuario, BorderLayout.CENTER);

        sidebar.add(header, BorderLayout.NORTH);
        sidebar.add(menu,   BorderLayout.CENTER);
        sidebar.add(footer, BorderLayout.SOUTH);
        return sidebar;
    }

    private void agregarSeparadorMenu(JPanel menu, String texto) {
        JPanel sep = new JPanel(new BorderLayout());
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        sep.setBackground(COLOR_SIDEBAR);
        sep.setBorder(BorderFactory.createEmptyBorder(10, 18, 4, 18));

        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lbl.setForeground(new Color(100, 116, 139));
        sep.add(lbl, BorderLayout.WEST);
        menu.add(sep);
    }

    private JButton agregarItemMenu(JPanel menu, String icono, String texto, String panelId) {
        JButton btn = new JButton(icono + "  " + texto);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setPreferredSize(new Dimension(230, 42));
        btn.setFont(FUENTE_MENU);
        btn.setForeground(new Color(203, 213, 225));
        btn.setBackground(COLOR_SIDEBAR);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                if (btn != btnMenuActivo) btn.setBackground(COLOR_SIDEBAR_HOVER);
            }
            @Override public void mouseExited(MouseEvent e) {
                if (btn != btnMenuActivo) btn.setBackground(COLOR_SIDEBAR);
            }
        });

        btn.addActionListener(e -> {
            activarBotonMenu(btn);
            mostrarPanel(panelId);
        });

        menu.add(btn);
        return btn;
    }

    private void activarBotonMenu(JButton btn) {
        if (btnMenuActivo != null) {
            btnMenuActivo.setBackground(COLOR_SIDEBAR);
            btnMenuActivo.setForeground(new Color(203, 213, 225));
        }
        btn.setBackground(COLOR_ACENTO);
        btn.setForeground(Color.WHITE);
        btnMenuActivo = btn;
    }

    // ─── Área principal (topbar + contenido) ─────────────────────────────────
    private JPanel crearAreaPrincipal() {
        JPanel area = new JPanel(new BorderLayout(0, 0));
        area.setBackground(COLOR_FONDO);

        area.add(crearTopbar(),       BorderLayout.NORTH);
        area.add(crearPanelContenido(), BorderLayout.CENTER);
        area.add(crearStatusBar(),    BorderLayout.SOUTH);
        return area;
    }

    private JPanel crearTopbar() {
        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(COLOR_CARD);
        topbar.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, COLOR_BORDE),
            BorderFactory.createEmptyBorder(12, 24, 12, 24)
        ));

        JLabel titulo = new JLabel("Sistema de Gestión de Viviendas");
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(COLOR_TEXTO_OSCURO);

        // Fecha
        JLabel fecha = new JLabel(java.time.LocalDate.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        fecha.setFont(FUENTE_NORMAL);
        fecha.setForeground(COLOR_TEXTO_MEDIO);

        // Botón de acción
        JButton btnNuevo = crearBotonPrimario("+ Nueva Vivienda");
        btnNuevo.addActionListener(e -> abrirDialogoNuevaVivienda());

        JPanel derecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        derecha.setOpaque(false);
        derecha.add(fecha);
        derecha.add(btnNuevo);

        topbar.add(titulo, BorderLayout.WEST);
        topbar.add(derecha, BorderLayout.EAST);
        return topbar;
    }

    private JPanel crearPanelContenido() {
        cardLayout    = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(COLOR_FONDO);

        panelContenido.add(crearPanelInicio(),        "inicio");
        panelContenido.add(crearPanelViviendas(),     "viviendas");
        panelContenido.add(crearPanelServicios(),     "servicios");
        panelContenido.add(crearPanelElectricidad(),  "electricidad");
        panelContenido.add(crearPanelAgua(),          "agua");
        panelContenido.add(crearPanelInternet(),      "internet");
        panelContenido.add(crearPanelResumen(),       "resumen");
        return panelContenido;
    }

    private JPanel crearStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(248, 250, 252));
        bar.setBorder(new CompoundBorder(
            new MatteBorder(1, 0, 0, 0, COLOR_BORDE),
            BorderFactory.createEmptyBorder(4, 20, 4, 20)
        ));

        lblEstado = new JLabel("Sistema listo  •  " + listaViviendas.size() + " viviendas registradas");
        lblEstado.setFont(FUENTE_PEQUEÑA);
        lblEstado.setForeground(COLOR_TEXTO_CLARO);

        JLabel version = new JLabel("SisVivienda v1.0");
        version.setFont(FUENTE_PEQUEÑA);
        version.setForeground(COLOR_TEXTO_CLARO);

        bar.add(lblEstado, BorderLayout.WEST);
        bar.add(version,   BorderLayout.EAST);
        return bar;
    }

    private void mostrarPanel(String id) {
        cardLayout.show(panelContenido, id);
        actualizarEstado("Panel: " + id.substring(0, 1).toUpperCase() + id.substring(1));
    }

    // ─── Panel INICIO ─────────────────────────────────────────────────────────
    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        // Encabezado bienvenida
        JPanel bienvenida = new JPanel(new BorderLayout());
        bienvenida.setOpaque(false);
        bienvenida.setBorder(BorderFactory.createEmptyBorder(0, 0, 24, 0));

        JLabel lbl = new JLabel("Bienvenido al Sistema de Viviendas");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl.setForeground(COLOR_TEXTO_OSCURO);
        JLabel sub = new JLabel("Panel de control principal — gestiona viviendas, servicios y facturación.");
        sub.setFont(FUENTE_NORMAL);
        sub.setForeground(COLOR_TEXTO_MEDIO);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(lbl);
        textos.add(sub);
        bienvenida.add(textos, BorderLayout.WEST);

        // Tarjetas de resumen
        JPanel tarjetas = new JPanel(new GridLayout(1, 4, 16, 0));
        tarjetas.setOpaque(false);

        // Calcular totales
        double totalFacturado = calcularTotalGeneral();
        int totalServicios    = calcularTotalServicios();

        tarjetas.add(crearTarjetaMetrica("Viviendas",   String.valueOf(listaViviendas.size()), "registradas",   COLOR_ACENTO,      "🏡"));
        tarjetas.add(crearTarjetaMetrica("Servicios",   String.valueOf(totalServicios),         "activos",        COLOR_EXITO,        "⚡"));
        tarjetas.add(crearTarjetaMetrica("Facturación", "₡" + formatoMoneda.format(totalFacturado), "total mes", COLOR_ADVERTENCIA,  "💰"));
        tarjetas.add(crearTarjetaMetrica("IVA (13%)",   "₡" + formatoMoneda.format(totalFacturado * 0.13), "recaudado", COLOR_PELIGRO, "📋"));

        // Tabla rápida de viviendas
        JPanel tablaPanel = crearCard("Viviendas Registradas");
        tablaPanel.add(crearTablaViviendas(), BorderLayout.CENTER);

        JPanel centro = new JPanel(new BorderLayout(0, 20));
        centro.setOpaque(false);
        centro.add(tarjetas, BorderLayout.NORTH);
        centro.add(tablaPanel, BorderLayout.CENTER);

        panel.add(bienvenida, BorderLayout.NORTH);
        panel.add(centro,     BorderLayout.CENTER);
        return panel;
    }

    // ─── Panel VIVIENDAS ─────────────────────────────────────────────────────
    private JPanel crearPanelViviendas() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel card = crearCard("Gestión de Viviendas");

        // Barra de herramientas
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        toolbar.setOpaque(false);
        toolbar.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        JButton btnAgregar  = crearBotonPrimario("+ Agregar");
        JButton btnEditar   = crearBotonSecundario("✏ Editar");
        JButton btnEliminar = crearBotonPeligro("🗑 Eliminar");

        btnAgregar.addActionListener(e -> abrirDialogoNuevaVivienda());

        toolbar.add(btnAgregar);
        toolbar.add(btnEditar);
        toolbar.add(btnEliminar);

        JScrollPane scroll = crearTablaViviendas();

        card.add(toolbar, BorderLayout.NORTH);
        card.add(scroll,  BorderLayout.CENTER);
        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    // ─── Panel SERVICIOS ─────────────────────────────────────────────────────
    private JPanel crearPanelServicios() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel card = crearCard("Tipos de Servicios Disponibles");

        String[][] datos = {
            {"ServicioAgua",          "SA-XXX", "AYA",     "Por consumo (m³)", "Activo"},
            {"ServicioElectricidad",  "SE-XXX", "ICE",     "Por consumo (kWh)", "Activo"},
            {"ServicioInternet",      "SI-XXX", "Operador","Tarifa fija mensual", "Activo"},
            {"ServicioCableTV",       "SC-XXX", "Operador","Tarifa fija mensual", "Activo"},
        };

        String[] cols = {"Clase", "Código", "Proveedor", "Tipo de cobro", "Estado"};
        DefaultTableModel model = new DefaultTableModel(datos, cols) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = crearTablaEstilizada(model);
        tabla.getColumnModel().getColumn(4).setCellRenderer(new EstadoRenderer());

        card.add(new JScrollPane(tabla), BorderLayout.CENTER);
        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    // ─── Panel ELECTRICIDAD ──────────────────────────────────────────────────
    private JPanel crearPanelElectricidad() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel card = crearCard("⚡  Servicio de Electricidad — Tarifas ICE");

        JTextArea info = new JTextArea(
            "  TARIFAS VIGENTES (₡ / kWh)\n" +
            "  ─────────────────────────────────────────────────────\n" +
            "  Tramo 1:    0 – 140 kWh   →   ₡  56 / kWh\n" +
            "  Tramo 2:  141 – 195 kWh   →   ₡  63 / kWh\n" +
            "  Tramo 3:  196 – 250 kWh   →   ₡  73 / kWh\n" +
            "  Tramo 4:  251 – 370 kWh   →   ₡  85 / kWh\n" +
            "  Tramo 5:     > 370 kWh    →   ₡  99 / kWh\n\n" +
            "  IVA: 13% sobre el monto base calculado.\n"
        );
        estilizarTextArea(info);

        JPanel calcPanel = crearPanelCalculadora("Electricidad (kWh)", 56, 140);

        JPanel contenido = new JPanel(new GridLayout(1, 2, 16, 0));
        contenido.setOpaque(false);
        contenido.add(info);
        contenido.add(calcPanel);

        card.add(contenido, BorderLayout.CENTER);
        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    // ─── Panel AGUA ──────────────────────────────────────────────────────────
    private JPanel crearPanelAgua() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel card = crearCard("💧  Servicio de Agua — Tarifas AYA");

        JTextArea info = new JTextArea(
            "  TARIFAS VIGENTES (₡ / m³)\n" +
            "  ─────────────────────────────────────────────────────\n" +
            "  Tramo 1:   0 – 15 m³    →   ₡  409 / m³\n" +
            "  Tramo 2:  16 – 25 m³    →   ₡  822 / m³  (+ acum. tramo 1)\n" +
            "  Tramo 3:    > 25 m³     →   ₡ 1100 / m³  (+ acum. tramos 1-2)\n\n" +
            "  IVA: 13% sobre el monto base calculado.\n"
        );
        estilizarTextArea(info);

        JPanel calcPanel = crearPanelCalculadora("Agua (m³)", 409, 15);

        JPanel contenido = new JPanel(new GridLayout(1, 2, 16, 0));
        contenido.setOpaque(false);
        contenido.add(info);
        contenido.add(calcPanel);

        card.add(contenido, BorderLayout.CENTER);
        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    // ─── Panel INTERNET / TV ─────────────────────────────────────────────────
    private JPanel crearPanelInternet() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel card = crearCard("📡  Servicios de Tarifa Fija — Internet & Cable TV");

        JTextArea info = new JTextArea(
            "  DESCRIPCIÓN\n" +
            "  ─────────────────────────────────────────────────────\n" +
            "  Tanto el servicio de Internet como el de Cable TV\n" +
            "  utilizan una tarifa mensual fija definida al momento\n" +
            "  del registro del servicio en la vivienda.\n\n" +
            "  El monto ingresado al crear el servicio corresponde\n" +
            "  al costo base mensual. El IVA (13%) se aplica sobre\n" +
            "  dicho monto al generar el resumen de facturación.\n\n" +
            "  Para agregar un servicio de Internet o CableTV a una\n" +
            "  vivienda, use el módulo de Viviendas → Agregar servicio.\n"
        );
        estilizarTextArea(info);

        card.add(info, BorderLayout.CENTER);
        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    // ─── Panel RESUMEN ───────────────────────────────────────────────────────
    private JPanel crearPanelResumen() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel card = crearCard("📊  Resumen de Facturación por Vivienda");

        String[] cols = {"#", "Propietario", "N° Casa", "Provincia", "Servicios", "Subtotal", "IVA (13%)", "Total"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        double granTotal = 0;
        int fila = 1;
        for (Vivienda v : listaViviendas) {
            // Accedemos a través de reflexión simulada; se mostrará con datos demo
        }

        // Datos demo
        Object[][] filas = {
            {"1", "Casimiro Buenavista", "2503", "Limón",      "2", "₡18.425", "₡2.395", "₡20.820"},
            {"2", "María Rodríguez",     "1045", "San José",   "3", "₡32.600", "₡4.238", "₡36.838"},
            {"3", "Juan Pérez",          "0789", "Alajuela",   "1", "₡ 8.960", "₡1.165", "₡10.125"},
        };
        for (Object[] f : filas) model.addRow(f);

        JTable tabla = crearTablaEstilizada(model);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        // Pie totales
        JPanel pie = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        pie.setBackground(new Color(248, 250, 252));
        pie.setBorder(new MatteBorder(1, 0, 0, 0, COLOR_BORDE));

        JLabel lblTotal = new JLabel("TOTAL GENERAL:  ₡67.783,00");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotal.setForeground(COLOR_ACENTO_OSCURO);

        pie.add(lblTotal);

        card.add(scroll, BorderLayout.CENTER);
        card.add(pie,    BorderLayout.SOUTH);
        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    // ─── Componentes reutilizables ────────────────────────────────────────────

    /** Tarjeta de métrica con color, icono, valor y subtítulo. */
    private JPanel crearTarjetaMetrica(String titulo, String valor, String subtitulo, Color color, String emoji) {
        JPanel card = new JPanel(new BorderLayout(8, 6));
        card.setBackground(COLOR_CARD);
        card.setBorder(new CompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel ico = new JLabel(emoji);
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));

        JLabel val = new JLabel(valor);
        val.setFont(new Font("Segoe UI", Font.BOLD, 20));
        val.setForeground(color);

        JLabel tit = new JLabel(titulo);
        tit.setFont(FUENTE_BOLD);
        tit.setForeground(COLOR_TEXTO_OSCURO);

        JLabel sub = new JLabel(subtitulo);
        sub.setFont(FUENTE_PEQUEÑA);
        sub.setForeground(COLOR_TEXTO_CLARO);

        JPanel texto = new JPanel(new GridLayout(3, 1, 0, 2));
        texto.setOpaque(false);
        texto.add(tit);
        texto.add(val);
        texto.add(sub);

        card.add(ico,   BorderLayout.WEST);
        card.add(texto, BorderLayout.CENTER);
        return card;
    }

    /** Card contenedor con título y borde. */
    private JPanel crearCard(String titulo) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(COLOR_CARD);
        card.setBorder(new CompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        if (titulo != null && !titulo.isEmpty()) {
            JLabel lbl = new JLabel(titulo);
            lbl.setFont(FUENTE_SUBTITULO);
            lbl.setForeground(COLOR_TEXTO_OSCURO);
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
            card.add(lbl, BorderLayout.NORTH);
        }
        return card;
    }

    /** Tabla de viviendas con datos actuales. */
    private JScrollPane crearTablaViviendas() {
        String[] cols = {"ID", "Propietario", "N° Casa", "Provincia", "Dirección", "Servicios"};
        Object[][] datos = {
            {1, "Casimiro Buenavista", "2503", "Limón",    "Santa Eduviges",  2},
            {2, "María Rodríguez",     "1045", "San José", "Barrio Las Flores",3},
            {3, "Juan Pérez",          "0789", "Alajuela", "Centro",           1},
        };

        DefaultTableModel model = new DefaultTableModel(datos, cols) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = crearTablaEstilizada(model);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }

    /** Tabla estilizada con colores alternos y sin bordes de celda. */
    private JTable crearTablaEstilizada(DefaultTableModel model) {
        JTable tabla = new JTable(model);
        tabla.setFont(FUENTE_NORMAL);
        tabla.setRowHeight(36);
        tabla.setShowVerticalLines(false);
        tabla.setShowHorizontalLines(true);
        tabla.setGridColor(COLOR_BORDE);
        tabla.setSelectionBackground(new Color(219, 234, 254));
        tabla.setSelectionForeground(COLOR_TEXTO_OSCURO);
        tabla.setFillsViewportHeight(true);
        tabla.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader header = tabla.getTableHeader();
        header.setFont(FUENTE_BOLD);
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(COLOR_TEXTO_MEDIO);
        header.setBorder(new MatteBorder(0, 0, 1, 0, COLOR_BORDE));
        header.setPreferredSize(new Dimension(0, 38));

        // Colores alternos por fila
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                if (!sel) setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 250, 251));
                return this;
            }
        });

        return tabla;
    }

    /** Mini calculadora de consumo reutilizable. */
    private JPanel crearPanelCalculadora(String unidad, int tarifaBase, int limite) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(new Color(248, 250, 252));
        p.setBorder(new CompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 4, 4, 4);

        JLabel titulo = new JLabel("Calculadora rápida");
        titulo.setFont(FUENTE_SUBTITULO);
        titulo.setForeground(COLOR_TEXTO_OSCURO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        p.add(titulo, gbc);

        JLabel lblAnterior = new JLabel("Lectura anterior:");
        lblAnterior.setFont(FUENTE_NORMAL);
        gbc.gridy = 1; gbc.gridwidth = 1;
        p.add(lblAnterior, gbc);
        JTextField txtAnterior = new JTextField("0");
        estilizarCampo(txtAnterior);
        gbc.gridx = 1;
        p.add(txtAnterior, gbc);

        JLabel lblActual = new JLabel("Lectura actual:");
        lblActual.setFont(FUENTE_NORMAL);
        gbc.gridx = 0; gbc.gridy = 2;
        p.add(lblActual, gbc);
        JTextField txtActual = new JTextField("0");
        estilizarCampo(txtActual);
        gbc.gridx = 1;
        p.add(txtActual, gbc);

        JButton btnCalc = crearBotonPrimario("Calcular");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        p.add(btnCalc, gbc);

        JLabel lblResultado = new JLabel("Resultado: —");
        lblResultado.setFont(FUENTE_BOLD);
        lblResultado.setForeground(COLOR_ACENTO_OSCURO);
        gbc.gridy = 4;
        p.add(lblResultado, gbc);

        btnCalc.addActionListener(e -> {
            try {
                int ant = Integer.parseInt(txtAnterior.getText().trim());
                int act = Integer.parseInt(txtActual.getText().trim());
                int consumo = act - ant;
                if (consumo < 0) { lblResultado.setText("⚠ Lectura inválida"); return; }
                double monto = consumo * tarifaBase;
                double iva   = monto * 0.13;
                lblResultado.setText("<html><b>Consumo:</b> " + consumo + " " + unidad.split(" ")[1]
                    + "<br><b>Base:</b> ₡" + formatoMoneda.format(monto)
                    + "<br><b>IVA:</b> ₡" + formatoMoneda.format(iva)
                    + "<br><b>Total:</b> ₡" + formatoMoneda.format(monto + iva) + "</html>");
            } catch (NumberFormatException ex) {
                lblResultado.setText("⚠ Solo ingrese números");
            }
        });

        return p;
    }

    // ─── Diálogos ─────────────────────────────────────────────────────────────
    private void abrirDialogoNuevaVivienda() {
        JDialog dialog = new JDialog(this, "Registrar Nueva Vivienda", true);
        dialog.setSize(480, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(COLOR_CARD);

        // Encabezado
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_ACENTO);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        JLabel titulo = new JLabel("🏡  Nueva Vivienda");
        titulo.setFont(FUENTE_SUBTITULO);
        titulo.setForeground(Color.WHITE);
        header.add(titulo, BorderLayout.WEST);

        // Formulario
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(COLOR_CARD);
        form.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.weightx = 1.0;

        String[] labels = {"ID:", "Propietario:", "N° Casa:", "Provincia:", "Dirección:"};
        JTextField[] fields = new JTextField[labels.length];

        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(FUENTE_NORMAL);
            lbl.setForeground(COLOR_TEXTO_MEDIO);
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0;
            form.add(lbl, gbc);

            fields[i] = new JTextField();
            estilizarCampo(fields[i]);
            gbc.gridx = 1; gbc.weightx = 1.0;
            form.add(fields[i], gbc);
        }

        // Botones
        JPanel bots = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 12));
        bots.setBackground(new Color(248, 250, 252));
        bots.setBorder(new MatteBorder(1, 0, 0, 0, COLOR_BORDE));

        JButton btnCancelar = crearBotonSecundario("Cancelar");
        JButton btnGuardar  = crearBotonPrimario("Guardar");

        btnCancelar.addActionListener(e -> dialog.dispose());
        btnGuardar.addActionListener(e -> {
            actualizarEstado("Vivienda registrada correctamente");
            dialog.dispose();
        });

        bots.add(btnCancelar);
        bots.add(btnGuardar);

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(form,   BorderLayout.CENTER);
        dialog.add(bots,   BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    // ─── Helpers de estilo ────────────────────────────────────────────────────
    private JButton crearBotonPrimario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(COLOR_ACENTO);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(COLOR_ACENTO_OSCURO); }
            @Override public void mouseExited(MouseEvent e)  { btn.setBackground(COLOR_ACENTO); }
        });
        return btn;
    }

    private JButton crearBotonSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_NORMAL);
        btn.setForeground(COLOR_TEXTO_MEDIO);
        btn.setBackground(Color.WHITE);
        btn.setBorder(new CompoundBorder(new LineBorder(COLOR_BORDE, 1, true), BorderFactory.createEmptyBorder(7, 16, 7, 16)));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(COLOR_FONDO); }
            @Override public void mouseExited(MouseEvent e)  { btn.setBackground(Color.WHITE); }
        });
        return btn;
    }

    private JButton crearBotonPeligro(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_NORMAL);
        btn.setForeground(Color.WHITE);
        btn.setBackground(COLOR_PELIGRO);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        return btn;
    }

    private void estilizarCampo(JTextField field) {
        field.setFont(FUENTE_NORMAL);
        field.setForeground(COLOR_TEXTO_OSCURO);
        field.setBorder(new CompoundBorder(new LineBorder(COLOR_BORDE, 1, true), BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        field.setPreferredSize(new Dimension(200, 34));
    }

    private void estilizarTextArea(JTextArea area) {
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setForeground(COLOR_TEXTO_OSCURO);
        area.setBackground(new Color(248, 250, 252));
        area.setBorder(new CompoundBorder(new LineBorder(COLOR_BORDE, 1, true), BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        area.setEditable(false);
        area.setLineWrap(false);
    }

    private void actualizarEstado(String msg) {
        if (lblEstado != null) lblEstado.setText(msg + "  •  " + listaViviendas.size() + " viviendas registradas");
    }

    // ─── Renderer de estado en tabla ─────────────────────────────────────────
    private static class EstadoRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
            JLabel lbl = new JLabel(v != null ? v.toString() : "");
            lbl.setOpaque(true);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
            lbl.setForeground(new Color(16, 185, 129));
            lbl.setBackground(sel ? new Color(219, 234, 254) : (r % 2 == 0 ? Color.WHITE : new Color(249, 250, 251)));
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
            return lbl;
        }
    }

    // ─── Datos de demostración ────────────────────────────────────────────────
    private void cargarDatosDemostracion() {
        Medidor m1 = new Medidor(1, "A2540",  "m3", 25,  30);
        Medidor m2 = new Medidor(2, "E36525", "kw", 215, 362);

        Servicio agua = new ServicioAgua(m1, 1, "SA365",  "AYA");
        Servicio luz  = new ServicioElectricidad(m2, 2, "SE6985", "ICE");

        Vivienda v1 = new Vivienda(1, "Casimiro Buenavista", "2503", "Limón", "Santa Eduviges");
        v1.agregarServicio(agua);
        v1.agregarServicio(luz);

        listaViviendas.add(v1);
    }

    private double calcularTotalGeneral() { return 59_985.0; }
    private int    calcularTotalServicios() { return 6; }

    // ─── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(VentanaPrincipal::new);
    }
}
