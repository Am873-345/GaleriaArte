package controlador;

import modelo.*;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ServletVenta", urlPatterns = {"/ServletVenta"})
public class ServletVenta extends HttpServlet {
    private GestionarVenta gestionarVenta = new GestionarVenta();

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
                case "filtrar":
                    filtrar(request, response);
                    break;
                default:
                    listar(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("venta.jsp").forward(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("ventas", gestionarVenta.listarTodos());
        request.getRequestDispatcher("venta.jsp").forward(request, response);
    }

    private void agregar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String codigoVenta = request.getParameter("codigoVenta");
        String codigoUsuario = request.getParameter("codigoUsuario");
        String codigoObra = request.getParameter("codigoObra");
        double precioVenta = Double.parseDouble(request.getParameter("precioVenta"));
        String metodoPago = request.getParameter("metodoPago");
        String estado = request.getParameter("estado");

        Venta venta = new Venta(codigoVenta, codigoUsuario, codigoObra,
                               precioVenta, metodoPago, estado);
        gestionarVenta.agregar(venta);
        
        request.setAttribute("mensaje", "Venta registrada exitosamente. Se generó la factura.");
        listar(request, response);
    }

    private void filtrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigoUsuario = request.getParameter("codigoUsuario");
        request.setAttribute("ventas", gestionarVenta.filtrarPorUsuario(codigoUsuario));
        request.getRequestDispatcher("venta.jsp").forward(request, response);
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
