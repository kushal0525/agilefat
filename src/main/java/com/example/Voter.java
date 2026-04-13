package com.example;

public class Voter {
    String name;
    int age;
    String citizenship;
    String voterId;
    boolean validId;

    public Voter(String name, int age, String citizenship, String voterId, boolean validId) {
        this.name = name;
        this.age = age;
        this.citizenship = citizenship;
        this.voterId = voterId;
        this.validId = validId;
    }

    public String checkEligibility() {
        if (age < 18)
            return name + " is NOT eligible (Underage)";
        if (!citizenship.equalsIgnoreCase("Indian"))
            return name + " is NOT eligible (Not a citizen)";
        if (!validId)
            return name + " is NOT eligible (Invalid ID)";
        return name + " is eligible to vote";
    }
}