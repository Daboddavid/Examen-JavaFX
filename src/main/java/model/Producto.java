package model;

public abstract class Producto implements Vendible{

    protected int id;
    protected String nombre;
    protected String especie;
    protected  int precio;
    protected int stock;

    public Producto() {
    }

    public Producto(int id, String nombre, String especie, int precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }

    public abstract String getCategoria();

    @Override
    public int calcularTotal(int cantidad){
        return precio * cantidad;
    }
    @Override
    public boolean verificarStock(int cantidad){
        return cantidad > 0 && cantidad <= stock;
    }
}
