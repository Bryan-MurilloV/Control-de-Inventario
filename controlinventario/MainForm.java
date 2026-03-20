package controlinventario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainForm {
    private JPanel mainPanel;
    private JLabel jlabel_cabecera;
    private JTextField jtextFieldBusqueda;
    private JTextField jtextFieldSKU;
    private JTextField jTextFieldCat;
    private JTextField jTextFieldName;
    private JTextField jTextFieldPrice;
    private JTextField jTextFieldStock;
    private JTextField jTextFieldLoc;
    private JRadioButton DISCRadioButton;
    private JButton buttonEliminar;
    private JButton buttonAdd;
    private JTable tableProductos;
    private JButton buttonMostrar;
    private JComboBox<String> comboBoxCat;

    /** Ruta del archivo donde se almacena el inventario.*/
    String ruta = "src/controlinventario/inventario.dat";
    /** Modelo de datos utilizado para gestionar la información mostrada en la tabla. */
    DefaultTableModel dtm = new DefaultTableModel();
    /** Permite ordenar y filtrar las filas del modelo de la tabla. */
    TableRowSorter<DefaultTableModel> sorter;
    /**
     * Lista de productos que representa el inventario cargado en memoria.
     * Se utiliza para gestionar y mostrar los datos en la aplicación.
     */
    ArrayList<Producto> inventario = new ArrayList<>();

    /**
     * Carga el inventario desde un archivo de texto ubicado en la ruta especificada.
     *
     * <p>Este método lee el archivo línea por línea, convierte cada línea en un objeto
     * {@code Producto} mediante el método {@code getProducts}, y almacena los resultados
     * en la lista {@code inventario}.</p>
     *
     * <p>En caso de error durante la lectura del archivo, se muestra un mensaje
     * al usuario mediante un cuadro de diálogo.</p>
     *
     */
    public void cargarInventario() {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                Producto p = getProducts(linea);
                inventario.add(p);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Ocurrio un Error al leer el Archivo",
                    "Error De Lectura",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Convierte una línea de texto en un objeto {@code Producto}
     *
     * <p>La línea debe contener los datos del producto en un formato específico </p>
     *
     * @param linea Cadena de texto {@code String} que representa cada producto
     * @return Un objeto de tipo {@code Producto}
     */
    private static Producto getProducts(String linea) {
        String[] partes = linea.split("#");

        String sku = partes[0].split(":")[1];
        String cat = partes[1].split(":")[1];
        String name = partes[2].split(":")[1];
        double price = Double.parseDouble(partes[3].split(":")[1]);
        int stock = Integer.parseInt(partes[4].split(":")[1]);
        String ubi = partes[5].split(":")[1];
        boolean disc = partes[6].split(":")[1].equals("YES");

        return new Producto(sku, cat, name, price, stock, ubi, disc);
    }

    public MainForm() {
        tableProductos.setModel(dtm);
        dtm.addColumn("SKU");
        dtm.addColumn("CAT");
        dtm.addColumn("NAME");
        dtm.addColumn("PRICE");
        dtm.addColumn("STOCK");
        dtm.addColumn("LOC");
        dtm.addColumn("DISC");

        sorter = new TableRowSorter<>(dtm);
        tableProductos.setRowSorter(sorter);

        List<RowSorter.SortKey> sortKeys = new ArrayList<>();
        sortKeys.add(new RowSorter.SortKey(0, SortOrder.ASCENDING));
        sorter.setSortKeys(sortKeys);
        sorter.sort();

        cargarInventario();

        buttonAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                Producto product = new Producto(
                        jtextFieldSKU.getText(),
                        jTextFieldCat.getText(),
                        jTextFieldName.getText(),
                        Double.parseDouble(jTextFieldPrice.getText()),
                        Integer.parseInt(jTextFieldStock.getText()),
                        jTextFieldLoc.getText(),
                        DISCRadioButton.isSelected()
                );
                inventario.add(product);

                Object[] rowData = {
                        product.sku,
                        product.cat,
                        product.name, product.price,
                        product.stock, product.location,
                        product.discount
                };

                dtm.addRow(rowData);

            }
        });

        buttonMostrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);

                dtm.setRowCount(0);

                for (Producto product : inventario) {
                    Object[] rowData = {product.sku,
                            product.cat,
                            product.name,
                            product.price,
                            product.stock,
                            product.location,
                            product.discount};
                    dtm.addRow(rowData);
                }
            }
        });

        jtextFieldBusqueda.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);

                dtm.setRowCount(0);

                for (Producto product : inventario) {
                    Object[] rowData = {product.sku, product.cat, product.name, product.price, product.stock, product.location, product.discount};

                    if (!jtextFieldBusqueda.getText().isEmpty()) {
                        switch (comboBoxCat.getSelectedIndex()) {
                            case 0:
                                if (product.sku.contains(jtextFieldBusqueda.getText()))
                                    dtm.addRow(rowData);
                                break;
                            case 1:
                                if (product.cat.contains(jtextFieldBusqueda.getText()))
                                    dtm.addRow(rowData);
                                break;
                            case 2:
                                if (product.name.contains(jtextFieldBusqueda.getText()))
                                    dtm.addRow(rowData);
                                break;
                        }
                    }
                }

            }
        });

        buttonEliminar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);

                ArrayList<Producto> eliminados = new ArrayList<>();

                for (Producto p : inventario) {
                    if (!jtextFieldBusqueda.getText().isEmpty()) {
                        switch (comboBoxCat.getSelectedIndex()) {
                            case 0:
                                if (p.sku.contains(jtextFieldBusqueda.getText()))
                                    eliminados.add(p);
                                break;
                            case 1:
                                if (p.cat.contains(jtextFieldBusqueda.getText()))
                                    eliminados.add(p);
                                break;
                            case 2:
                                if (p.name.contains(jtextFieldBusqueda.getText()))
                                    eliminados.add(p);
                                break;
                        }
                    }
                }
                inventario.removeAll(eliminados);

                dtm.setRowCount(0);
                for (Producto p : inventario) {
                    Object[] row = {p.sku, p.cat, p.name, p.price, p.stock, p.location, p.discount};
                    dtm.addRow(row);
                }
            }
        });

        comboBoxCat.addItemListener(_ -> {
            List<RowSorter.SortKey> sortKeys1 = new ArrayList<>();
            sortKeys1.add(new RowSorter.SortKey(comboBoxCat.getSelectedIndex(), SortOrder.ASCENDING));
            sorter.setSortKeys(sortKeys1);
            sorter.sort();
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Control Inventario");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}
