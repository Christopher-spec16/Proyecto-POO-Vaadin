package com.example.application.views.empty;

public class PlanPremium extends PlanGym implements IPlanGym {

    private double descuento;

    public PlanPremium() {
        super("Plan Premium", 120000);
        this.descuento = 0.10;
    }

    @Override
    public String nombre() {
        return getNombre();
    }

    @Override
    public String categoria() {
        return "Premium";
    }

    @Override
    public double calcular(double meses) {
        double total = getPrecioMensual() * meses;
        return total - (total * descuento);
    }

}
