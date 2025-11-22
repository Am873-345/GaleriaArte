<%@page import="java.io.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Obras de Arte</title>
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
                background-color: #2196F3;
                color: white;
            }
            .disponible {
                background-color: #90EE90;
            }
            .vendido {
                background-color: #FFB6C1;
            }
            .reservado {
                background-color: #FFD700;
            }
        </style>
    </head>
    <body>
        <h1>Lista de Obras de Arte</h1>

        <table>
            <tr>
                <th>ID</th>
                <th>Título</th>
                <th>Artista</th>
                <th>Año</th>
                <th>Técnica</th>
                <th>Dimensiones</th>
                <th>Precio</th>
                <th>Estado</th>
            </tr>

            <%
                try {
                    String ruta = application.getRealPath("/") + "obras.txt";
                    File archivo = new File(ruta);

                    if (archivo.exists()) {
                        FileReader fr = new FileReader(archivo);
                        BufferedReader br = new BufferedReader(fr);
                        String linea;

                        while ((linea = br.readLine()) != null) {
                            String[] datos = linea.split("\\|");
                            if (datos.length >= 8) {
                                String claseEstado = "";
                                if (datos[7].equals("Disponible"))
                                    claseEstado = "disponible";
                                else if (datos[7].equals("Vendido"))
                                    claseEstado = "vendido";
                                else if (datos[7].equals("Reservado"))
                                    claseEstado = "reservado";
            %>
            <tr class="<%= claseEstado%>">
                <td><%= datos[0]%></td>
                <td><%= datos[1]%></td>
                <td><%= datos[2]%></td>
                <td><%= datos[3]%></td>
                <td><%= datos[4]%></td>
                <td><%= datos[5]%></td>
                <td>$<%= datos[6]%></td>
                <td><%= datos[7]%></td>
            </tr>
            <%
                            }
                        }
                        br.close();
                    } else {
                        out.println("<tr><td colspan='8'>No se encontró el archivo de obras. Crea el archivo obras.txt en la raíz del proyecto.</td></tr>");
                    }
                } catch (Exception e) {
                    out.println("<tr><td colspan='8' style='color:red;'>Error: " + e.getMessage() + "</td></tr>");
                }
            %>
        </table>

        <br>
        <a href="addItems.jsp">Agregar Nueva Obra</a> | 
        <a href="venta.jsp">Registrar Venta</a>
    </body>
</html>