<%@page import="java.io.*"%>
<%@page import="java.util.*"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registrar Venta</title>
        <style>
            .success {
                color: green;
                font-weight: bold;
            }
            .error {
                color: red;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <h1>Registrar Venta de Obra</h1>

        <form method="post">
            ID de Venta: <input type="text" name="idVenta" required><br><br>
            ID de Obra: <input type="text" name="idObra" required><br><br>
            ID de Usuario (Comprador): <input type="text" name="idUsuario" required><br><br>
            Método de Pago: 
            <select name="metodoPago" required>
                <option value="Efectivo">Efectivo</option>
                <option value="Tarjeta">Tarjeta</option>
                <option value="Transferencia">Transferencia</option>
            </select><br><br>
            <input type="submit" value="Registrar Venta">
        </form>

        <%
            if (request.getMethod().equals("POST")) {
                String idVenta = request.getParameter("idVenta");
                String idObra = request.getParameter("idObra");
                String idUsuario = request.getParameter("idUsuario");
                String metodoPago = request.getParameter("metodoPago");

                try {
                    // Leer archivo de obras
                    String rutaObras = application.getRealPath("/") + "obras.txt";
                    File archivoObras = new File(rutaObras);

                    if (!archivoObras.exists()) {
                        out.println("<p class='error'>Error: El archivo obras.txt no existe.</p>");
                    } else {
                        // Leer todas las líneas
                        ArrayList<String> lineas = new ArrayList<String>();
                        FileReader fr = new FileReader(archivoObras);
                        BufferedReader br = new BufferedReader(fr);
                        String linea;
                        boolean obraEncontrada = false;
                        String precioObra = "0";

                        while ((linea = br.readLine()) != null) {
                            String[] datos = linea.split("\\|");
                            if (datos[0].equals(idObra)) {
                                // Verificar si está disponible
                                if (datos[7].equals("Disponible")) {
                                    obraEncontrada = true;
                                    precioObra = datos[6];
                                    // Cambiar estado a Vendido
                                    lineas.add(datos[0] + "|" + datos[1] + "|" + datos[2] + "|"
                                            + datos[3] + "|" + datos[4] + "|" + datos[5] + "|"
                                            + datos[6] + "|Vendido");
                                } else {
                                    out.println("<p class='error'>Error: La obra ya fue vendida o no está disponible.</p>");
                                    br.close();
                                    return;
                                }
                            } else {
                                lineas.add(linea);
                            }
                        }
                        br.close();

                        if (!obraEncontrada) {
                            out.println("<p class='error'>Error: No se encontró la obra con ID: " + idObra + "</p>");
                        } else {
                            // Reescribir archivo de obras
                            FileWriter fw = new FileWriter(rutaObras);
                            BufferedWriter bw = new BufferedWriter(fw);
                            PrintWriter pw = new PrintWriter(bw);

                            for (String l : lineas) {
                                pw.println(l);
                            }
                            pw.close();

                            // Registrar venta
                            String rutaVentas = application.getRealPath("/") + "ventas.txt";
                            FileWriter fwv = new FileWriter(rutaVentas, true);
                            BufferedWriter bwv = new BufferedWriter(fwv);
                            PrintWriter pwv = new PrintWriter(bwv);

                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            String fecha = sdf.format(new Date());

                            String lineaVenta = idVenta + "|" + idObra + "|" + idUsuario + "|"
                                    + precioObra + "|" + metodoPago + "|" + fecha;
                            pwv.println(lineaVenta);
                            pwv.close();

                            out.println("<p class='success'>¡Venta registrada exitosamente!</p>");
                            out.println("<p>Precio de venta: $" + precioObra + "</p>");
                            out.println("<p>Fecha: " + fecha + "</p>");
                        }
                    }
                } catch (Exception e) {
                    out.println("<p class='error'>Error: " + e.getMessage() + "</p>");
                }
            }
        %>

        <br>
        <a href="listItems.jsp">Ver Obras Disponibles</a> | 
        <a href="addItems.jsp">Agregar Nueva Obra</a>
    </body>
</html>