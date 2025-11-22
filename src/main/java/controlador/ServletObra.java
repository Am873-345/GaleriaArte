package controlador;

import modelo.*;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ServletObra", urlPatterns = {"/ServletObra"})
public class ServletObra extends HttpServlet {
    private GestionarObra gestionarObra = new GestionarObra();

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
            request.getRequestDispatcher("listItems.jsp").forward(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("obras", gestionarObra.listarTodos());
        request.getRequestDispatcher("listItems.jsp").forward(request, response);
    }

    private void agregar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigo = request.getParameter("codigo");
        String titulo = request.getParameter("titulo");
        String artista = request.getParameter("artista");
        String tecnica = request.getParameter("tecnica");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int anio = Integer.parseInt(request.getParameter("anio"));
        String estado = request.getParameter("estado");
        String categoria = request.getParameter("categoria");

        Obra obra = new Obra(codigo, titulo, artista, tecnica, 
                            precio, anio, estado, categoria);
        gestionarObra.agregar(obra);
        
        request.setAttribute("mensaje", "Obra agregada exitosamente");
        listar(request, response);
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("codigo");
        Obra obra = gestionarObra.buscarPorCodigo(codigo);
        request.setAttribute("obra", obra);
        request.getRequestDispatcher("addItems.jsp").forward(request, response);
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigo = request.getParameter("codigo");
        String titulo = request.getParameter("titulo");
        String artista = request.getParameter("artista");
        String tecnica = request.getParameter("tecnica");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int anio = Integer.parseInt(request.getParameter("anio"));
        String estado = request.getParameter("estado");
        String categoria = request.getParameter("categoria");

        Obra obra = new Obra(codigo, titulo, artista, tecnica, 
                            precio, anio, estado, categoria);
        gestionarObra.actualizar(obra);
        
        request.setAttribute("mensaje", "Obra actualizada exitosamente");
        listar(request, response);
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigo = request.getParameter("codigo");
        gestionarObra.eliminar(codigo);
        
        request.setAttribute("mensaje", "Obra eliminada exitosamente");
        listar(request, response);
    }

    private void filtrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String criterio = request.getParameter("criterio");
        String valor = request.getParameter("valor");
        
        if (criterio.equals("categoria")) {
            request.setAttribute("obras", gestionarObra.filtrarPorCategoria(valor));
        } else if (criterio.equals("estado")) {
            request.setAttribute("obras", gestionarObra.filtrarPorEstado(valor));
        } else if (criterio.equals("artista")) {
            request.setAttribute("obras", gestionarObra.filtrarPorArtista(valor));
        }
        
        request.getRequestDispatcher("listItems.jsp").forward(request, response);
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