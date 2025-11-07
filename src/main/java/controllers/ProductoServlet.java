package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import models.Producto;
import services.LoginServices;
import services.LoginServicesSesionImplement;
import services.ProductoService;
import services.ProductoServiceJdbcImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ================================
        // 1. Obtener conexión desde filtro
        // ================================
        Connection conn = (Connection) req.getAttribute("conn");

        // ================================
        // 2. Instanciar el servicio correcto
        // ================================
        ProductoService service = new ProductoServiceJdbcImplement(conn);
        List<Producto> productos = service.listar();

        // ================================
        // 3. Login opcional
        // ================================
        LoginServices auth = new LoginServicesSesionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("    <meta charset=\"UTF-8\">");
            out.println("    <title>Listado de Productos</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("    <h1>Listado de Productos!</h1>");

            // Mensaje de bienvenida si está logueado
            if (usernameOptional.isPresent()) {
                out.println("    <div style='color: blue;'>Hola "
                        + usernameOptional.get()
                        + " Bienvenido!</div>");
            }

            // ================================
            // TABLA DE PRODUCTOS
            // ================================
            out.println("    <table>");
            out.println("        <tr>");
            out.println("            <th>id</th>");
            out.println("            <th>nombre</th>");
            out.println("            <th>categoria</th>");
            out.println("            <th>precio</th>");

            if (usernameOptional.isPresent()) {
                out.println("            <th>opciones</th>");
            }

            out.println("        </tr>");

            productos.forEach(p -> {
                out.println("        <tr>");
                out.println("            <td>" + p.getIdProducto() + "</td>");
                out.println("            <td>" + p.getNombre() + "</td>");
                out.println("            <td>" + p.getCategoria() + "</td>");
                out.println("            <td>" + p.getPrecio() + "</td>");

                if (usernameOptional.isPresent()) {
                    out.println("            <td>");
                    out.println("                <a href=\""
                            + req.getContextPath()
                            + "/agregar-carro?id="
                            + p.getIdProducto()
                            + "\">Agregar Producto al carro</a>");
                    out.println("            </td>");
                }

                out.println("        </tr>");
            });

            out.println("    </table>");

            // ================================
            // LINKS INFERIORES
            // ================================
            out.println("    <p><a href='" + req.getContextPath() + "/index.html'>volver</a></p>");

            if (usernameOptional.isPresent()) {
                out.println("    <p><a href='" + req.getContextPath() + "/ver-carro'>Ver Carrito</a></p>");
                out.println("    <p><a href='" + req.getContextPath() + "/logout'>Cerrar Sesión</a></p>");
            } else {
                out.println("    <p style='color:red;'>Inicia sesión para ver precios y agregar productos</p>");
            }

            out.println("</body>");
            out.println("</html>");
        }
    }
}
