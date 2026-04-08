package com.example.application.views.empty;

public class PlanBasico extends PlanGym implements IPlanGym {

    private double descuento;

    public PlanBasico() {
        super("Plan Básico", 80000);
        this.descuento = 0.05;
    }

    @Override
    public String nombre() {
        return getNombre();
    }

    @Override
    public String categoria() {
        return "Básico";
    }

    @Override
    public double calcular(double meses) {
        double total = getPrecioMensual() * meses;
        return total - (total * descuento);
    }

}
