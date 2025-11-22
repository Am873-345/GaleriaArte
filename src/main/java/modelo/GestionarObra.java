package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarObra {

    private static final String ARCHIVO = "obras.txt";
    private List<Obra> obras;

    public GestionarObra() {
        obras = new ArrayList<>();
        cargarObras();
    }

    private void cargarObras() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length == 8) {
                    Obra o = new Obra(datos[0], datos[1], datos[2], datos[3],
                            Double.parseDouble(datos[4]),
                            Integer.parseInt(datos[5]),
                            datos[6], datos[7]);
                    obras.add(o);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado. Se creará uno nuevo.");
        } catch (IOException e) {
            System.err.println("Error al cargar obras: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error en formato de datos: " + e.getMessage());
        }
    }

    private void guardarObras() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Obra o : obras) {
                bw.write(o.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar obras: " + e.getMessage());
        }
    }

    public boolean agregar(Obra obra) throws Exception {
        if (obra == null) {
            throw new IllegalArgumentException("La obra no puede ser nula");
        }
        if (buscarPorCodigo(obra.getCodigo()) != null) {
            throw new Exception("Ya existe una obra con ese código");
        }
        if (obra.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        obras.add(obra);
        guardarObras();
        return true;
    }

    public List<Obra> listarTodos() {
        return new ArrayList<>(obras);
    }

    public Obra buscarPorCodigo(String codigo) {
        for (Obra o : obras) {
            if (o.getCodigo().equals(codigo)) {
                return o;
            }
        }
        return null;
    }

    public List<Obra> filtrarPorCategoria(String categoria) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public List<Obra> filtrarPorEstado(String estado) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public List<Obra> filtrarPorArtista(String artista) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o.getArtista().toLowerCase().contains(artista.toLowerCase())) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public boolean actualizar(Obra obra) throws Exception {
        if (obra == null) {
            throw new IllegalArgumentException("La obra no puede ser nula");
        }
        for (int i = 0; i < obras.size(); i++) {
            if (obras.get(i).getCodigo().equals(obra.getCodigo())) {
                obras.set(i, obra);
                guardarObras();
                return true;
            }
        }
        throw new Exception("Obra no encontrada");
    }

    public boolean eliminar(String codigo) throws Exception {
        Obra obra = buscarPorCodigo(codigo);
        if (obra == null) {
            throw new Exception("Obra no encontrada");
        }
        obras.remove(obra);
        guardarObras();
        return true;
    }

    public List<Obra> obtenerObrasDisponibles() {
        return filtrarPorEstado("Disponible");
    }
}
