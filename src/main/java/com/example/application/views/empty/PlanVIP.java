package com.example.application.views.empty;

public class PlanVIP extends PlanGym implements IPlanGym {

    private double penalizacion;

    public PlanVIP() {
        super("Plan VIP", 200000);
        this.penalizacion = 50000;
    }

    @Override
    public String nombre() {
        return getNombre();
    }

    @Override
    public String categoria() {
        return "VIP";
    }

    @Override
    public double calcular(double meses) {
        double total = getPrecioMensual() * meses;

        if (meses < 3) {
            total += penalizacion;
        }

        return total;
    }

}
