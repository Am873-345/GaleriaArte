<%@page import="java.io.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agregar Obra de Arte</title>
    </head>
    <body>
        <h1>Agregar Nueva Obra de Arte</h1>

        <form method="post">
            ID Obra: <input type="text" name="id" required><br><br>
            Título: <input type="text" name="titulo" required><br><br>
            Artista: <input type="text" name="artista" required><br><br>
            Año: <input type="number" name="anio" required><br><br>
            Técnica: <input type="text" name="tecnica" required><br><br>
            Dimensiones: <input type="text" name="dimensiones" required><br><br>
            Precio: <input type="number" step="0.01" name="precio" required><br><br>
            Estado: 
            <select name="estado" required>
                <option value="Disponible">Disponible</option>
                <option value="Vendido">Vendido</option>
                <option value="Reservado">Reservado</option>
            </select><br><br>
            <input type="submit" value="Agregar Obra">
        </form>

        <%
            if (request.getMethod().equals("POST")) {
                String id = request.getParameter("id");
                String titulo = request.getParameter("titulo");
                String artista = request.getParameter("artista");
                String anio = request.getParameter("anio");
                String tecnica = request.getParameter("tecnica");
                String dimensiones = request.getParameter("dimensiones");
                String precio = request.getParameter("precio");
                String estado = request.getParameter("estado");

                try {
                    String ruta = application.getRealPath("/") + "obras.txt";
                    FileWriter fw = new FileWriter(ruta, true);
                    BufferedWriter bw = new BufferedWriter(fw);
                    PrintWriter pw = new PrintWriter(bw);

                    String linea = id + "|" + titulo + "|" + artista + "|" + anio + "|"
                            + tecnica + "|" + dimensiones + "|" + precio + "|" + estado;
                    pw.println(linea);
                    pw.close();

                    out.println("<p style='color:green;'>Obra agregada exitosamente!</p>");
                } catch (Exception e) {
                    out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
                }
            }
        %>

        <br>
        <a href="listItems.jsp">Ver Lista de Obras</a>
    </body>
</html>