package com.phonecomparison;

import java.util.ArrayList;

public class PhoneStore {

    private ArrayList<Phone> phoneList;

    public PhoneStore() {

        phoneList = new ArrayList<>();

        // Sample phones

        phoneList.add(
                new Phone(
                        "Samsung",
                        "Galaxy S24",
                         85000,
                        "12GB RAM, 256GB Storage"));

        phoneList.add(
                new Phone(
                        "Apple",
                        "iPhone 15",
                         95000,
                        "8GB RAM, 256GB Storage"));

        phoneList.add(
                new Phone(
                        "OnePlus",
                        "OnePlus 12",
                         65000,
                        "16GB RAM, 512GB Storage"));
        phoneList.add(
                new Phone(
                        "Oppo",
                        "Oppo K13",
                         34000,
                        "8GB RAM, 128GB Storage"));
    }

    // Find phone by model

    public Phone findPhone(String model) {

        for (Phone p : phoneList) {

            if (p.getModel()
                    .equalsIgnoreCase(model)) {

                return p;
            }
        }

        return null;
    }
}