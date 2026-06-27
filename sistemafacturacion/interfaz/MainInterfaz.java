package sistemafacturacion.interfaz;

import sistemafacturacion.negocio.Cliente;
import sistemafacturacion.negocio.Factura;
import sistemafacturacion.negocio.Producto;
import sistemafacturacion.util.SistemaVenta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainInterfaz extends JFrame {
    private SistemaVenta sv;

    // Componentes cliente
    private JTextField tfCedula, tfNombre, tfDireccion, tfTelefono;
    private JTextArea taClientes;

    // Componentes producto
    private JTextField tfCodigo, tfNombreProd, tfStock, tfPrecio;
    private JTextArea taProductos;

    // Componentes factura
    private JTextField tfCedulaFactura, tfCantidadFactura;
    private JComboBox<String> cbProductos;
    private JTextArea taFactura;
    private Factura facturaActual = null;

    public MainInterfaz(){
        super("Sistema de Facturación - Interfaz");
        sv = new SistemaVenta();
        // intentar cargar datos iniciales si el sistema los provee
        try{
            sv.cargarClientes();
            sv.cargarProductos();
        }catch(Exception e){
            // si la clase SistemaVenta no está disponible o tiene distinto paquete,
            // continuamos con listas vacías para no impedir la interfaz
        }

        initComponents();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800,600);
        setLocationRelativeTo(null);
    }

    private void initComponents(){
        JTabbedPane tabs = new JTabbedPane();

        // --- Pestaña Cliente ---
        JPanel panelCliente = new JPanel(new BorderLayout());
        JPanel formCliente = new JPanel(new GridLayout(5,2,5,5));
        tfCedula = new JTextField();
        tfNombre = new JTextField();
        tfDireccion = new JTextField();
        tfTelefono = new JTextField();
        formCliente.add(new JLabel("Cédula:")); formCliente.add(tfCedula);
        formCliente.add(new JLabel("Nombre:")); formCliente.add(tfNombre);
        formCliente.add(new JLabel("Dirección:")); formCliente.add(tfDireccion);
        formCliente.add(new JLabel("Teléfono:")); formCliente.add(tfTelefono);
        JButton btnAgregarCliente = new JButton("Agregar cliente");
        JButton btnListarClientes = new JButton("Mostrar clientes");
        formCliente.add(btnAgregarCliente); formCliente.add(btnListarClientes);
        panelCliente.add(formCliente, BorderLayout.NORTH);
        taClientes = new JTextArea(); taClientes.setEditable(false);
        panelCliente.add(new JScrollPane(taClientes), BorderLayout.CENTER);

        btnAgregarCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ced = tfCedula.getText().trim();
                String nom = tfNombre.getText().trim();
                String dir = tfDireccion.getText().trim();
                String tel = tfTelefono.getText().trim();
                if(ced.isEmpty() || nom.isEmpty()){
                    JOptionPane.showMessageDialog(MainInterfaz.this, "Cédula y nombre requeridos", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                sv.agregarCliente(ced,nom,dir,tel);
                JOptionPane.showMessageDialog(MainInterfaz.this, "Cliente agregado (si no existía)");
                tfCedula.setText(""); tfNombre.setText(""); tfDireccion.setText(""); tfTelefono.setText("");
            }
        });

        btnListarClientes.addActionListener(e -> {
            taClientes.setText(sv.mostrarClientes());
        });

        // --- Pestaña Producto ---
        JPanel panelProducto = new JPanel(new BorderLayout());
        JPanel formProd = new JPanel(new GridLayout(5,2,5,5));
        tfCodigo = new JTextField();
        tfNombreProd = new JTextField();
        tfStock = new JTextField();
        tfPrecio = new JTextField();
        formProd.add(new JLabel("Código:")); formProd.add(tfCodigo);
        formProd.add(new JLabel("Nombre:")); formProd.add(tfNombreProd);
        formProd.add(new JLabel("Stock:")); formProd.add(tfStock);
        formProd.add(new JLabel("Precio:")); formProd.add(tfPrecio);
        JButton btnAgregarProd = new JButton("Agregar producto");
        JButton btnListarProd = new JButton("Mostrar productos");
        formProd.add(btnAgregarProd); formProd.add(btnListarProd);
        panelProducto.add(formProd, BorderLayout.NORTH);
        taProductos = new JTextArea(); taProductos.setEditable(false);
        panelProducto.add(new JScrollPane(taProductos), BorderLayout.CENTER);

        btnAgregarProd.addActionListener(e -> {
            String codigo = tfCodigo.getText().trim();
            String nombre = tfNombreProd.getText().trim();
            int stock = 0; double precio = 0;
            try{
                stock = Integer.parseInt(tfStock.getText().trim());
                precio = Double.parseDouble(tfPrecio.getText().trim());
            }catch(Exception ex){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Stock y precio deben ser numéricos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(codigo.isEmpty() || nombre.isEmpty()){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Código y nombre requeridos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            sv.agregarProducto(codigo,nombre,stock,precio);
            JOptionPane.showMessageDialog(MainInterfaz.this, "Producto agregado (si no existía)");
            actualizarComboProductos();
            tfCodigo.setText(""); tfNombreProd.setText(""); tfStock.setText(""); tfPrecio.setText("");
        });

        btnListarProd.addActionListener(e -> {
            taProductos.setText(sv.mostrarProductos());
        });

        // --- Pestaña Factura ---
        JPanel panelFactura = new JPanel(new BorderLayout());
        JPanel topFactura = new JPanel(new GridLayout(3,2,5,5));
        tfCedulaFactura = new JTextField();
        topFactura.add(new JLabel("Cédula cliente:")); topFactura.add(tfCedulaFactura);
        JButton btnIniciarFactura = new JButton("Iniciar factura");
        topFactura.add(btnIniciarFactura);
        topFactura.add(new JLabel());

        cbProductos = new JComboBox<>();
        actualizarComboProductos();
        tfCantidadFactura = new JTextField();
        topFactura.add(new JLabel("Producto:")); topFactura.add(cbProductos);
        topFactura.add(new JLabel("Cantidad:")); topFactura.add(tfCantidadFactura);
        panelFactura.add(topFactura, BorderLayout.NORTH);

        JPanel midFactura = new JPanel();
        JButton btnAgregarAFactura = new JButton("Agregar a factura");
        JButton btnFinalizar = new JButton("Finalizar factura");
        midFactura.add(btnAgregarAFactura); midFactura.add(btnFinalizar);
        panelFactura.add(midFactura, BorderLayout.CENTER);

        taFactura = new JTextArea(); taFactura.setEditable(false);
        panelFactura.add(new JScrollPane(taFactura), BorderLayout.SOUTH);

        btnIniciarFactura.addActionListener(e -> {
            String ced = tfCedulaFactura.getText().trim();
            if(ced.isEmpty()){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Ingrese cédula del cliente", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Cliente c = sv.buscarCliente(ced);
            if(c == null){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Cliente no registrado", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            facturaActual = new Factura(c);
            sv.agregarFactura(facturaActual);
            taFactura.setText("Factura iniciada para: " + c.getNombre() + "\n");
        });

        btnAgregarAFactura.addActionListener(e -> {
            if(facturaActual == null){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Inicie una factura primero", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String seleccionado = (String) cbProductos.getSelectedItem();
            if(seleccionado == null) return;
            String codigo = seleccionado.split(" - ")[0];
            Producto p = sv.buscarProducto(codigo);
            if(p == null){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Producto no encontrado en inventario", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int cantidad;
            try{
                cantidad = Integer.parseInt(tfCantidadFactura.getText().trim());
            }catch(Exception ex){
                JOptionPane.showMessageDialog(MainInterfaz.this, "Cantidad inválida", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int vendidos = p.venderInventario(cantidad);
            if(vendidos > 0){
                facturaActual.agregarProducto(new Producto(p.getCodigo(),p.getNombre(),cantidad,p.getPrecio()));
                taFactura.append(String.format("Agregado: %s x %d\n", p.getNombre(), cantidad));
            }else{
                JOptionPane.showMessageDialog(MainInterfaz.this, "No hay suficiente stock", "Error", JOptionPane.ERROR_MESSAGE);
            }
            actualizarComboProductos();
        });

        btnFinalizar.addActionListener(e -> {
            if(facturaActual == null){
                JOptionPane.showMessageDialog(MainInterfaz.this, "No hay factura en curso", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            facturaActual.calcularTotal();
            taFactura.append(String.format("Total factura: %.2f\n", facturaActual.getTotal()));
            facturaActual = null;
        });

        // Agregar pestañas
        tabs.addTab("Cliente", panelCliente);
        tabs.addTab("Producto", panelProducto);
        tabs.addTab("Factura", panelFactura);

        getContentPane().add(tabs, BorderLayout.CENTER);
    }

    private void actualizarComboProductos(){
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        try{
            for(Producto p: sv.getProductos()){
                model.addElement(p.getCodigo() + " - " + p.getNombre() + " (stock:" + p.getStock() + ")");
            }
        }catch(Exception e){
            // si sv no está disponible o falla, dejamos el combo vacío
        }
        cbProductos.setModel(model);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new MainInterfaz().setVisible(true);
        });
    }
}

