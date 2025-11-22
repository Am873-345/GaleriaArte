<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Galería de Arte - Home</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .navbar {
            background: rgba(255, 255, 255, 0.95);
            padding: 1rem 2rem;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar h1 {
            color: #667eea;
            font-size: 1.8rem;
        }
        .navbar .user-info {
            display: flex;
            gap: 1rem;
            align-items: center;
        }
        .container {
            max-width: 1200px;
            margin: 3rem auto;
            padding: 0 2rem;
        }
        .welcome {
            background: white;
            padding: 3rem;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
            text-align: center;
            margin-bottom: 3rem;
        }
        .welcome h2 {
            color: #333;
            margin-bottom: 1rem;
        }
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 2rem;
        }
        .menu-card {
            background: white;
            padding: 2rem;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            text-align: center;
            transition: transform 0.3s, box-shadow 0.3s;
            cursor: pointer;
        }
        .menu-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }
        .menu-card h3 {
            color: #667eea;
            margin-bottom: 1rem;
        }
        .menu-card p {
            color: #666;
            margin-bottom: 1.5rem;
        }
        .btn {
            padding: 0.8rem 1.5rem;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
            transition: all 0.3s;
            font-weight: 600;
        }
        .btn-primary {
            background: #667eea;
            color: white;
        }
        .btn-primary:hover {
            background: #5568d3;
        }
        .btn-danger {
            background: #e74c3c;
            color: white;
        }
    </style>
</head>
<body>
    <%
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect("login.jsp");
            return;
        }
    %>
    
    <nav class="navbar">
        <h1>🎨 Galería de Arte</h1>
        <div class="user-info">
            <span>Bienvenido, <%= usuario.getNombre() %> (<%= usuario.getRol() %>)</span>
            <a href="ServletLogin?accion=logout" class="btn btn-danger">Cerrar Sesión</a>
        </div>
    </nav>

    <div class="container">
        <div class="welcome">
            <h2>Sistema de Gestión de Galería de Arte</h2>
            <p>Administra usuarios, obras y ventas de forma eficiente</p>
        </div>

        <div class="menu-grid">
            <% if (usuario.getRol().equals("Admin")) { %>
            <div class="menu-card">
                <h3>👥 Usuarios</h3>
                <p>Gestionar usuarios del sistema</p>
                <a href="ServletUsuario?accion=listar" class="btn btn-primary">Ir a Usuarios</a>
            </div>
            <% } %>

            <div class="menu-card">
                <h3>🖼️ Obras de Arte</h3>
                <p>Administrar catálogo de obras</p>
                <a href="ServletObra?accion=listar" class="btn btn-primary">Ir a Obras</a>
            </div>

            <div class="menu-card">
                <h3>💰 Ventas</h3>
                <p>Registrar y consultar ventas</p>
                <a href="ServletVenta?accion=listar" class="btn btn-primary">Ir a Ventas</a>
            </div>
        </div>
    </div>
</body>
</html>
