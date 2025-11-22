<%@page import="java.io.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agregar Usuario</title>
    </head>
    <body>
        <h1>Agregar Nuevo Usuario</h1>

        <form method="post">
            ID Usuario: <input type="text" name="id" required><br><br>
            Nombre: <input type="text" name="nombre" required><br><br>
            Apellido: <input type="text" name="apellido" required><br><br>
            Email: <input type="email" name="email" required><br><br>
            Contraseña: <input type="password" name="password" required><br><br>
            Rol: <input type="text" name="rol" required><br><br>
            Teléfono: <input type="text" name="telefono" required><br><br>
            Dirección: <input type="text" name="direccion" required><br><br>
            <input type="submit" value="Agregar Usuario">
        </form>

        <%
            if (request.getMethod().equals("POST")) {
                String id = request.getParameter("id");
                String nombre = request.getParameter("nombre");
                String apellido = request.getParameter("apellido");
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String rol = request.getParameter("rol");
                String telefono = request.getParameter("telefono");
                String direccion = request.getParameter("direccion");

                try {
                    String ruta = application.getRealPath("/") + "usuarios.txt";
                    FileWriter fw = new FileWriter(ruta, true);
                    BufferedWriter bw = new BufferedWriter(fw);
                    PrintWriter pw = new PrintWriter(bw);

                    String linea = id + "|" + nombre + "|" + apellido + "|" + email + "|"
                            + password + "|" + rol + "|" + telefono + "|" + direccion;
                    pw.println(linea);
                    pw.close();

                    out.println("<p style='color:green;'>Usuario agregado exitosamente!</p>");
                } catch (Exception e) {
                    out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
                }
            }
        %>

        <br>
        <a href="listUsers.jsp">Ver Lista de Usuarios</a>
    </body>
</html>