package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarVenta {

    private static final String ARCHIVO = "ventas.txt";
    private static final String ARCHIVO_REPORTE = "reporte.txt";
    private List<Venta> ventas;
    private GestionarUsuario gestionarUsuario;
    private GestionarObra gestionarObra;

    public GestionarVenta() {
        ventas = new ArrayList<>();
        gestionarUsuario = new GestionarUsuario();
        gestionarObra = new GestionarObra();
        cargarVentas();
    }

    private void cargarVentas() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length == 7) {
                    Venta v = new Venta(datos[0], datos[1], datos[2],
                            Double.parseDouble(datos[4]), datos[5], datos[6]);
                    v.setFechaVenta(datos[3]);
                    ventas.add(v);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado. Se creará uno nuevo.");
        } catch (IOException e) {
            System.err.println("Error al cargar ventas: " + e.getMessage());
        }
    }

    private void guardarVentas() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Venta v : ventas) {
                bw.write(v.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar ventas: " + e.getMessage());
        }
    }

    public boolean agregar(Venta venta) throws Exception {
        if (venta == null) {
            throw new IllegalArgumentException("La venta no puede ser nula");
        }

        Usuario usuario = gestionarUsuario.buscarPorCodigo(venta.getCodigoUsuario());
        if (usuario == null) {
            throw new Exception("Usuario no encontrado");
        }

        Obra obra = gestionarObra.buscarPorCodigo(venta.getCodigoObra());
        if (obra == null) {
            throw new Exception("Obra no encontrada");
        }
        if (!obra.getEstado().equals("Disponible")) {
            throw new Exception("La obra no está disponible para venta");
        }

        obra.setEstado("Vendida");
        gestionarObra.actualizar(obra);

        ventas.add(venta);
        guardarVentas();

        generarFactura(venta, usuario, obra);

        return true;
    }

    public List<Venta> listarTodos() {
        return new ArrayList<>(ventas);
    }

    public Venta buscarPorCodigo(String codigo) {
        for (Venta v : ventas) {
            if (v.getCodigoVenta().equals(codigo)) {
                return v;
            }
        }
        return null;
    }

    public List<Venta> filtrarPorUsuario(String codigoUsuario) {
        List<Venta> resultado = new ArrayList<>();
        for (Venta v : ventas) {
            if (v.getCodigoUsuario().equals(codigoUsuario)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public void generarFactura(Venta venta, Usuario usuario, Obra obra) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_REPORTE, true))) {
            bw.write("========================================");
            bw.newLine();
            bw.write("         GALERÍA DE ARTE - FACTURA");
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
            bw.write("Código de Venta: " + venta.getCodigoVenta());
            bw.newLine();
            bw.write("Fecha: " + venta.getFechaVenta());
            bw.newLine();
            bw.write("----------------------------------------");
            bw.newLine();
            bw.write("DATOS DEL CLIENTE:");
            bw.newLine();
            bw.write("Código: " + usuario.getCodigo());
            bw.newLine();
            bw.write("Nombre: " + usuario.getNombre() + " " + usuario.getApellido());
            bw.newLine();
            bw.write("Email: " + usuario.getEmail());
            bw.newLine();
            bw.write("Teléfono: " + usuario.getTelefono());
            bw.newLine();
            bw.write("----------------------------------------");
            bw.newLine();
            bw.write("DATOS DE LA OBRA:");
            bw.newLine();
            bw.write("Código: " + obra.getCodigo());
            bw.newLine();
            bw.write("Título: " + obra.getTitulo());
            bw.newLine();
            bw.write("Artista: " + obra.getArtista());
            bw.newLine();
            bw.write("Técnica: " + obra.getTecnica());
            bw.newLine();
            bw.write("Año: " + obra.getAnio());
            bw.newLine();
            bw.write("Categoría: " + obra.getCategoria());
            bw.newLine();
            bw.write("----------------------------------------");
            bw.newLine();
            bw.write("Precio: $" + String.format("%.2f", venta.getPrecioVenta()));
            bw.newLine();
            bw.write("Método de Pago: " + venta.getMetodoPago());
            bw.newLine();
            bw.write("Estado: " + venta.getEstado());
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
            bw.newLine();
        } catch (IOException e) {
            throw new IOException("Error al generar factura: " + e.getMessage());
        }
    }
}
