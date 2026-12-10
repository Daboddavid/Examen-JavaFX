package model;

public class Alimento extends Producto{

    private double pesoKg;

    public Alimento() {
    }


    public Alimento(int id, String nombre, String especie, int precio, int stock, double pesoKg) {
        super(id, nombre, especie, precio, stock);
        this.pesoKg = pesoKg;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    @Override
    public String toString() {
        return super.toString() +
                "pesoKg=" + pesoKg +
                '}';
    }

    @Override
    public String getCategoria(){
        return "Alimento";
    }
}
