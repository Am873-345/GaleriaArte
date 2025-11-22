package controlador;

import modelo.*;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ServletUsuario", urlPatterns = {"/ServletUsuario"})
public class ServletUsuario extends HttpServlet {
    private GestionarUsuario gestionarUsuario = new GestionarUsuario();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        try {
            switch (accion) {
                case "listar":
                    listar(request, response);
                    break;
                case "agregar":
                    agregar(request, response);
                    break;
                case "editar":
                    editar(request, response);
                    break;
                case "actualizar":
                    actualizar(request, response);
                    break;
                case "eliminar":
                    eliminar(request, response);
                    break;
                case "filtrar":
                    filtrar(request, response);
                    break;
                default:
                    listar(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("listUsers.jsp").forward(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("usuarios", gestionarUsuario.listarTodos());
        request.getRequestDispatcher("listUsers.jsp").forward(request, response);
    }

    private void agregar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String rol = request.getParameter("rol");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        Usuario usuario = new Usuario(codigo, nombre, apellido, email, 
                                      password, rol, telefono, direccion);
        gestionarUsuario.agregar(usuario);
        
        request.setAttribute("mensaje", "Usuario agregado exitosamente");
        listar(request, response);
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("codigo");
        Usuario usuario = gestionarUsuario.buscarPorCodigo(codigo);
        request.setAttribute("usuario", usuario);
        request.getRequestDispatcher("addUsers.jsp").forward(request, response);
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String rol = request.getParameter("rol");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        Usuario usuario = new Usuario(codigo, nombre, apellido, email, 
                                      password, rol, telefono, direccion);
        gestionarUsuario.actualizar(usuario);
        
        request.setAttribute("mensaje", "Usuario actualizado exitosamente");
        listar(request, response);
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigo = request.getParameter("codigo");
        gestionarUsuario.eliminar(codigo);
        
        request.setAttribute("mensaje", "Usuario eliminado exitosamente");
        listar(request, response);
    }

    private void filtrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String rol = request.getParameter("rol");
        request.setAttribute("usuarios", gestionarUsuario.filtrarPorRol(rol));
        request.getRequestDispatcher("listUsers.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}