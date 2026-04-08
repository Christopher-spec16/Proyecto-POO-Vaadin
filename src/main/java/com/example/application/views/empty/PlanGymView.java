package com.example.application.views.empty;

import java.util.List;

import org.vaadin.lineawesome.LineAwesomeIconUrl;

import com.example.application.views.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Planes Gym")
@Route(value = "planes-gym", layout = MainLayout.class)
@Menu(order = 2, icon = LineAwesomeIconUrl.DUMBBELL_SOLID)
public class PlanGymView extends VerticalLayout {

    public PlanGymView() {

        H2 titulo = new H2("Simulador de Planes de Gimnasio");

        Paragraph texto = new Paragraph("Selecciona un plan y escribe la cantidad de meses.");

        ComboBox<IPlanGym> comboPlanes = new ComboBox<>("Tipo de plan");
        NumberField meses = new NumberField("Cantidad de meses");

        Span ayuda = new Span("Selecciona un plan para ver la información.");
        Span resultado = new Span();

        List<IPlanGym> planes = CatalogoPlanes.obtenerPlanes();

        comboPlanes.setItems(planes);
        comboPlanes.setItemLabelGenerator(IPlanGym::etiqueta);

        comboPlanes.addValueChangeListener(event -> {
            IPlanGym plan = event.getValue();

            if (plan != null) {
                ayuda.setText("Has seleccionado: " + plan.nombre() + " - Categoría: " + plan.categoria());
            }
        });

        Button calcular = new Button("Calcular", event -> {

            IPlanGym planSeleccionado = comboPlanes.getValue();
            Double cantidadMeses = meses.getValue();

            if (planSeleccionado == null) {
                Notification.show("Debes seleccionar un plan");
                return;
            }

            if (cantidadMeses == null || cantidadMeses <= 0) {
                Notification.show("Debes ingresar una cantidad válida de meses");
                return;
            }

            double total = planSeleccionado.calcular(cantidadMeses);

            resultado.setText("Total a pagar: $" + total);
        });

        add(titulo, texto, comboPlanes, meses, ayuda, calcular, resultado);

        setSpacing(true);
        setPadding(true);
    }
}
