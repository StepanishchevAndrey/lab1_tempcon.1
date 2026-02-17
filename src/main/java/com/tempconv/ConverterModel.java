package com.tempconv;

public class ConverterModel {

    public double convert(double value, String from, String to) {
        double baseValue;

        switch (from) {
            case "C": baseValue = value; break;
            case "F": baseValue = (value - 32) * 5.0 / 9.0; break;
            case "K": baseValue = value - 273.15; break;

            case "J": baseValue = value; break;
            case "kJ": baseValue = value * 1000; break;
            case "kWh": baseValue = value * 3_600_000; break;
            case "cal": baseValue = value * 4.184; break;

            case "W": baseValue = value; break;
            case "kW": baseValue = value * 1000; break;
            case "hp": baseValue = value * 745.7; break;
            case "MW": baseValue = value * 1_000_000; break;

            default: throw new IllegalArgumentException("Неизвестная единица: " + from);
        }

        switch (to) {
            case "C": return baseValue;
            case "F": return (baseValue * 9.0 / 5.0) + 32;
            case "K": return baseValue + 273.15;

            case "J": return baseValue;
            case "kJ": return baseValue / 1000;
            case "kWh": return baseValue / 3_600_000;
            case "cal": return baseValue / 4.184;

            case "W": return baseValue;
            case "kW": return baseValue / 1000;
            case "hp": return baseValue / 745.7;
            case "MW": return baseValue / 1_000_000;

            default: throw new IllegalArgumentException("Неизвестная единица: " + to);
        }
    }
}