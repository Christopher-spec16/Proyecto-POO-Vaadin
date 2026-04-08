package com.example.application.views.empty;

public abstract class PlanGym {

    private String nombre;
    private double precioMensual;

    public PlanGym(String nombre, double precioMensual) {
        setNombre(nombre);
        setPrecioMensual(precioMensual);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public double getPrecioMensual() {
        return precioMensual;
    }

    public void setPrecioMensual(double precioMensual) {
        if (precioMensual <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        this.precioMensual = precioMensual;
    }

    public String descripcion() {
        return "Plan: " + nombre + " - Precio mensual: $" + precioMensual;
    }

}
