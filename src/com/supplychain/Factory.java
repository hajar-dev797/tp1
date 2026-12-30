package com.supplychain;

import java.util.ArrayList;
import java.util.List;

public class Factory {

    private String pays;
    private List<Warehouse> warehouses;

    public Factory(String pays) {
        this.pays = pays;
        this.warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public int getProductionCapacity() {
        int total = 0;

        for (Warehouse warehouse : warehouses) {
            total += warehouse.getProductionCapacity();
        }

        return total;
    }

    public String report() {
        String result = "";

        String initiale = pays.equalsIgnoreCase("Maroc") ? "M" : "S";

        for (int i = 0; i < warehouses.size(); i++) {

            Warehouse warehouse = warehouses.get(i);

            result += initiale + "e" + (i + 1) + ":" + warehouse.report();

            if (i < warehouses.size() - 1) {
                result += ",";
            }
        }

        return result;
    }

    public String getPays() {
        return pays;
    }
}