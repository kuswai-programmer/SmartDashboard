package com.smartDashboard.model;

public class MedicineData {

        private final double weight;
        private final int amount;

        MedicineData(double weight, int amount) {
            this.weight = weight;
            this.amount = amount;
        }


        public double getWeight() {
            return weight;
        }

        public int getAmount() {
            return amount;
        }
    }