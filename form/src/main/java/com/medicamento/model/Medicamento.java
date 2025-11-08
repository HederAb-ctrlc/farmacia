package com.medicamento.model;

public class Medicamento {

    private String nombre;
    private int clave;
    private double precio;
    private String existencia;

    public Medicamento() {
    }

    public Medicamento(String nombre, int clave, double precio, String existencia) {
        this.nombre = nombre;
        this.clave = clave;
        this.precio = precio;
        this.existencia = existencia;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getClave() { return clave; }
    public void setClave(int clave) { this.clave = clave; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getExistencia() { return existencia; }
    public void setExistencia(String existencia) { this.existencia = existencia; }
}


