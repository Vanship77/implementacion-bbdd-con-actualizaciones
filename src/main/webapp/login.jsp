<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #6f42c1; /* Color morado claro */
            color: white; /* Texto blanco para contraste */
        }
        .alert {
            background-color: #5a3182; /* Color morado oscuro para el mensaje */
            color: white; /* Texto blanco para el mensaje */
        }
        .form-control {
            background-color: #7a4db0; /* Color morado para los campos de entrada */
            color: white; /* Texto blanco en los campos de entrada */
            border: 1px solid #8a5bc5; /* Borde morado */
        }
        .form-control::placeholder {
            color: #e0e0e0; /* Color gris claro para el placeholder */
        }
        .form-control:focus {
            background-color: #8a5bc5; /* Color más claro al enfocar */
            color: white;
            border-color: #9d6de0;
            box-shadow: 0 0 0 0.2rem rgba(111, 66, 193, 0.25);
        }
        .btn-primary {
            background-color: #5a3182; /* Color morado oscuro para el botón */
            border: none; /* Sin borde */
        }
        .btn-primary:hover {
            background-color: #6f42c1; /* Color morado claro al pasar el mouse */
        }
        .form-group label {
            font-weight: bold;
            color: #f8f9fa;
        }
    </style>
    <title>FORMULARIO DE INGRESO</title>
</head>
<body>
<div class="container mt-5">
    <h1 class="text-center">FORMULARIO DE INGRESO</h1>

    <!-- Mostrar mensajes de error si existen -->
    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
    <div class="alert alert-danger mt-3">
        <%= error %>
    </div>
    <%
        }
    %>

    <form action="login" method="post" class="mt-4">
        <div class="form-group">
            <label for="username">Usuario</label>
            <input type="text" name="username" id="username" class="form-control" placeholder="Introduce tu usuario" required>
        </div>
        <div class="form-group">
            <label for="password">Contraseña</label>
            <input type="password" name="password" id="password" class="form-control" placeholder="Introduce tu contraseña" required>
        </div>
        <div class="form-group">
            <input type="submit" value="Iniciar Sesión" class="btn btn-primary btn-block">
        </div>
    </form>

    <!-- Enlace para volver al inicio -->
    <div class="text-center mt-3">
        <a href="index.html" style="color: #f8f9fa; text-decoration: underline;">Volver al Inicio</a>
    </div>
</div>

<!-- Bootstrap JS and dependencies -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.0.7/dist/umd/popper.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>