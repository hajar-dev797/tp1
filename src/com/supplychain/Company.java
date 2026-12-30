package com.supplychain;

import java.util.ArrayList;
import java.util.List;

public class Company {

    private String ceo;
    private List<Factory> factories;

    public Company(String ceo, List<Factory> factories) {
        this.ceo = ceo;
        this.factories = new ArrayList<>(factories);
    }

    public int currentProductionCapacity() {
        int total = 0;

        for (Factory factory : factories) {
            total += factory.getProductionCapacity();
        }

        return total;
    }

    public String report() {
        String result = "";

        result += ceo.replace(" ", "") + ":|";

        for (int i = 0; i < factories.size(); i++) {

            Factory factory = factories.get(i);

            String initiale = factory.getPays().equalsIgnoreCase("Maroc") ? "M" : "S";

            result += initiale + ":<";
            result += factory.report();
            result += ">";

            if (i < factories.size() - 1) {
                result += ", ";
            }
        }

        result += "|";

        return result;
    }

    public static CompanyBuilder builder() {
        return new CompanyBuilder();
    }
}