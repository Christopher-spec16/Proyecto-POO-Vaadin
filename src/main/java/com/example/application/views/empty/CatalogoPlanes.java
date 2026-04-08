package com.example.application.views.empty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CatalogoPlanes {

    public static List<IPlanGym> obtenerPlanes() {
        List<IPlanGym> planes = new ArrayList<>();

        planes.add(new PlanBasico());
        planes.add(new PlanPremium());
        planes.add(new PlanVIP());

        return Collections.unmodifiableList(planes);
    }

}
