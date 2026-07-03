package com.smartDashboard.model;

public class MedicineData {

        private String name;
        private double weight;
        private int amount;
        private String lastUpdated;

        public MedicineData(){}

    public void setWeight(double weight) {this.weight = weight;}
    public double getWeight() { return weight;}

    public void setAmount(int amount) {this.amount = amount;}
    public int getAmount() { return amount;}

    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) {this.lastUpdated = lastUpdated;}

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

}