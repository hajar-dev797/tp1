package com.supplychain;

import java.util.ArrayList;
import java.util.List;

public  class CompanyBuilder {

    private String ceo;
    private List<Factory> factories = new ArrayList<>();

    public CompanyBuilder ceo(String ceo) {
        this.ceo = ceo;
        return this;
    }

    public CompanyBuilder factory(String pays, String... informations) {

        Factory factory = new Factory(pays);

        for (int i = 0; i < informations.length; i += 2) {

            int stock = Integer.parseInt(informations[i]);
            int employe = Integer.parseInt(informations[i + 1]);

            factory.addWarehouse(
                    new NormalWarehouse(stock, employe)
            );
        }

        factories.add(factory);

        return this;
    }

    public Company build() {
        return new Company(ceo, factories);
    }
}
