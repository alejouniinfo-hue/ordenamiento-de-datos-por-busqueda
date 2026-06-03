import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

import servicios.DocumentosServicio;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

public class FrmOrdenamiento extends JFrame {

    private JToolBar tbOrdenamiento;

    private JComboBox<String> cmbCriterio;

    private JTextField txtTiempo;

    private JButton btnBuscar;
    private JTextField txtBuscar;

    private JTable tblDocumentos;

    public FrmOrdenamiento() {

        tbOrdenamiento = new JToolBar();

        cmbCriterio = new JComboBox<>();

        txtTiempo = new JTextField();

        btnBuscar = new JButton();
        txtBuscar = new JTextField();

        tblDocumentos = new JTable();

        var dtm = new DefaultTableModel(
                null,
                DocumentosServicio.getEncabezados());

        tblDocumentos.setModel(dtm);

        JScrollPane spDocumentos =
                new JScrollPane(tblDocumentos);

        setSize(900, 500);

        setTitle("Gestión de Predios");

        setDefaultCloseOperation(
                WindowConstants.EXIT_ON_CLOSE);

        // COMBO CRITERIO

        cmbCriterio.setModel(
                new DefaultComboBoxModel<>(
                        new String[] {
                                "NPN",
                                "Municipio",
                                "Dirección",
                                "Ficha"
                        }));

        tbOrdenamiento.add(cmbCriterio);

        // TIEMPO

        txtTiempo.setEditable(false);
        txtTiempo.setColumns(12);

        tbOrdenamiento.add(txtTiempo);

        // BOTÓN BUSCAR

        btnBuscar.setIcon(
                new ImageIcon(
                        getClass().getResource(
                                "/iconos/Buscar.png")));

        btnBuscar.setToolTipText("Buscar");

        btnBuscar.addActionListener(evt -> {
            btnBuscar(evt);
        });

        tbOrdenamiento.add(btnBuscar);

        // CAJA DE BÚSQUEDA

        txtBuscar.setColumns(20);

        tbOrdenamiento.add(txtBuscar);

        // AGREGAR COMPONENTES

        getContentPane().add(
                tbOrdenamiento,
                BorderLayout.NORTH);

        getContentPane().add(
                spDocumentos,
                BorderLayout.CENTER);

        cargarDatos();
    }

    // ==========================================
    // CARGAR DATOS
    // ==========================================

    private void cargarDatos() {

        String nombreArchivo =
                System.getProperty("user.dir")
                        + "/datos/predios.csv";

        DocumentosServicio.cargar(nombreArchivo);

        DocumentosServicio.mostrar(tblDocumentos);
    }

    // ==========================================
    // BUSCAR
    // ==========================================

    private void btnBuscar(ActionEvent evt) {

    int criterio =
            cmbCriterio.getSelectedIndex();

    String texto =
            txtBuscar.getText().trim();

    if (texto.isEmpty()) {
        return;
    }

    long inicio =
            System.nanoTime();

    

    var resultado =
            DocumentosServicio.buscar(
                    texto,
                    criterio);

    long fin =
            System.nanoTime();

    txtTiempo.setText(
            String.format(
                    "%.3f ms",
                    (fin - inicio) / 1_000_000.0));

    DocumentosServicio.mostrarBusqueda(
            tblDocumentos,
            resultado);
        }
}
