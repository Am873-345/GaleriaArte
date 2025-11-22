package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarUsuario {
    private static final String ARCHIVO = "usuarios.txt";
    private List<Usuario> usuarios;

    public GestionarUsuario() {
        usuarios = new ArrayList<>();
        cargarUsuarios();
        
        // CREAR USUARIO ADMIN AUTOMÁTICAMENTE SI NO EXISTE
        if (usuarios.isEmpty()) {
            try {
                Usuario admin = new Usuario("ADMIN001", "Admin", "Sistema", 
                    "admin@galeria.com", "admin123", "Admin", "1234567890", "Oficina Principal");
                usuarios.add(admin);
                guardarUsuarios();
                System.out.println("✅ Usuario admin creado automáticamente");
            } catch (Exception e) {
                System.err.println("❌ Error al crear usuario admin: " + e.getMessage());
            }
        }
    }

    private void cargarUsuarios() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length == 8) {
                    Usuario u = new Usuario(datos[0], datos[1], datos[2], datos[3],
                                           datos[4], datos[5], datos[6], datos[7]);
                    usuarios.add(u);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("⚠️ Archivo no encontrado. Se creará uno nuevo.");
        } catch (IOException e) {
            System.err.println("❌ Error al cargar usuarios: " + e.getMessage());
        }
    }

    public void guardarUsuarios() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Usuario u : usuarios) {
                bw.write(u.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar usuarios: " + e.getMessage());
        }
    }

    public boolean agregar(Usuario usuario) throws Exception {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        if (buscarPorCodigo(usuario.getCodigo()) != null) {
            throw new Exception("Ya existe un usuario con ese código");
        }
        if (buscarPorEmail(usuario.getEmail()) != null) {
            throw new Exception("Ya existe un usuario con ese email");
        }
        usuarios.add(usuario);
        guardarUsuarios();
        return true;
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }

    public Usuario buscarPorCodigo(String codigo) {
        for (Usuario u : usuarios) {
            if (u.getCodigo().equals(codigo)) {
                return u;
            }
        }
        return null;
    }

    public Usuario buscarPorEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    public List<Usuario> filtrarPorRol(String rol) {
        List<Usuario> resultado = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getRol().equalsIgnoreCase(rol)) {
                resultado.add(u);
            }
        }
        return resultado;
    }

    public boolean actualizar(Usuario usuario) throws Exception {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getCodigo().equals(usuario.getCodigo())) {
                usuarios.set(i, usuario);
                guardarUsuarios();
                return true;
            }
        }
        throw new Exception("Usuario no encontrado");
    }

    public boolean eliminar(String codigo) throws Exception {
        Usuario usuario = buscarPorCodigo(codigo);
        if (usuario == null) {
            throw new Exception("Usuario no encontrado");
        }
        usuarios.remove(usuario);
        guardarUsuarios();
        return true;
    }

    public Usuario validarLogin(String email, String password) {
        Usuario usuario = buscarPorEmail(email);
        if (usuario != null && usuario.getPassword().equals(password)) {
            return usuario;
        }
        return null;
    }
}