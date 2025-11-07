package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;
import models.Producto;
import services.ProductoService;
import services.ProductoServiceJdbcImplement;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/agregarAlCarrito")
public class AgregarAlCarritoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Se recibe el parámetro: ?id=#
        Long id = Long.parseLong(req.getParameter("id"));

        // Traemos la conexión que está guardada en el filtro o listener
        var conn = (java.sql.Connection) req.getAttribute("conn");

        // Instanciamos el servicio JDBC que usa esa conexión
        ProductoService service = new ProductoServiceJdbcImplement(conn);

        // Buscar producto por ID
        Optional<Producto> producto = service.porId(id);

        if (producto.isPresent()) {

            // Crear item de carrito con cantidad 1
            ItemCarro item = new ItemCarro(1, producto.get());

            // Obtener sesión
            HttpSession session = req.getSession();

            DetalleCarro detalleCarro;

            // Si no existe el carrito, lo creamos
            if (session.getAttribute("carro") == null) {
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }

            // Agregar item al carrito
            detalleCarro.addItemCarro(item);
        }

        // Redirigir al carrito
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}
