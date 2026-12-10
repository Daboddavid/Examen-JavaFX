package model;

public class Accesorio extends Producto{

    private String tamano;

    public Accesorio() {
    }


    public Accesorio(int id, String nombre, String especie, int precio, int stock, String tamano) {
        super(id, nombre, especie, precio, stock);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public String toString() {
        return super.toString() +
                "tamano='" + tamano + '\'' +
                '}';
    }

    @Override
    public String getCategoria(){
        return "Accesorio";
    }
}
