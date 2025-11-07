package models;

import java.time.LocalDate;

/**
 *
 * AUTOR: GABRIEL QUIJIJE PAZMIÑO
 * FECHA: 18/11/2025
 * DESCRIPCIÓN:
 * Clase que representa un producto dentro del sistema.
 *
 */

public class Producto {

    // ============================
    //   Atributos / Propiedades
    // ============================

    private Long idProducto;   // Identificador único
    private String nombre;     // Nombre del producto
    private String categoria;  // Categoría
    private double precio;     // Precio
    private int stock;
    private String descripcion;
    private LocalDate fechaElaboracion;
    private LocalDate fechaCaducidad;
    private int condicion;     // 1 = Activo, 0 = Inactivo


    // ============================
    //   Constructores
    // ============================

    /** Constructor vacío */
    public Producto() {
    }

    /**
     * Constructor con parámetros básicos
     */
    public Producto(Long idProducto, String nombre, String categoria, double precio) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.condicion = 1; // Activo por defecto
    }

    /**
     * Constructor con condición
     */
    public Producto(Long idProducto, String nombre, String categoria, double precio, int condicion) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.condicion = condicion;
    }

    /**
     * Constructor completo con todos los parámetros
     */
    public Producto(Long idProducto, String nombre, String categoria, double precio, int stock,
                    String descripcion, LocalDate fechaElaboracion, LocalDate fechaCaducidad, int condicion) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.fechaElaboracion = fechaElaboracion;
        this.fechaCaducidad = fechaCaducidad;
        this.condicion = condicion;
    }


    // ============================
    //   Getters y Setters
    // ============================

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaElaboracion() {
        return fechaElaboracion;
    }

    public void setFechaElaboracion(LocalDate fechaElaboracion) {
        this.fechaElaboracion = fechaElaboracion;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getCondicion() {
        return condicion;
    }

    public void setCondicion(int condicion) {
        this.condicion = condicion;
    }

    // ============================
    //   Métodos adicionales
    // ============================

    /**
     * Método para verificar si el producto está activo
     */
    public boolean estaActivo() {
        return this.condicion == 1;
    }

    /**
     * Método para verificar si el producto tiene stock disponible
     */
    public boolean tieneStock() {
        return this.stock > 0;
    }

    /**
     * Método para verificar si el producto está caducado
     */
    public boolean estaCaducado() {
        return this.fechaCaducidad != null &&
                LocalDate.now().isAfter(this.fechaCaducidad);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", descripcion='" + descripcion + '\'' +
                ", fechaElaboracion=" + fechaElaboracion +
                ", fechaCaducidad=" + fechaCaducidad +
                ", condicion=" + condicion +
                '}';
    }
}