package com.example.application.views.empty;

public interface IPlanGym {

    String nombre();

    String categoria();

    double calcular(double meses);

    default String etiqueta() {
        return nombre() + " - " + categoria();
    }

}
