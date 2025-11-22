<%@page import="java.io.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Usuarios</title>
        <style>
            table {
                border-collapse: collapse;
                width: 100%;
            }
            th, td {
                border: 1px solid black;
                padding: 8px;
                text-align: left;
            }
            th {
                background-color: #4CAF50;
                color: white;
            }
        </style>
    </head>
    <body>
        <h1>Lista de Usuarios</h1>

        <table>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Apellido</th>
                <th>Email</th>
                <th>Rol</th>
                <th>Teléfono</th>
                <th>Dirección</th>
            </tr>

            <%
                try {
                    String ruta = application.getRealPath("/") + "usuarios.txt";
                    File archivo = new File(ruta);

                    if (archivo.exists()) {
                        FileReader fr = new FileReader(archivo);
                        BufferedReader br = new BufferedReader(fr);
                        String linea;

                        while ((linea = br.readLine()) != null) {
                            String[] datos = linea.split("\\|");
                            if (datos.length >= 8) {
            %>
            <tr>
                <td><%= datos[0]%></td>
                <td><%= datos[1]%></td>
                <td><%= datos[2]%></td>
                <td><%= datos[3]%></td>
                <td><%= datos[5]%></td>
                <td><%= datos[6]%></td>
                <td><%= datos[7]%></td>
            </tr>
            <%
                            }
                        }
                        br.close();
                    } else {
                        out.println("<tr><td colspan='7'>No se encontró el archivo de usuarios</td></tr>");
                    }
                } catch (Exception e) {
                    out.println("<tr><td colspan='7' style='color:red;'>Error: " + e.getMessage() + "</td></tr>");
                }
            %>
        </table>

        <br>
        <a href="addUsers.jsp">Agregar Nuevo Usuario</a>
    </body>
</html>