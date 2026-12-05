package com.saucedemo.core;

public enum SortOption {
    NAME_AZ("Name (A to Z)"),
    NAME_ZA("Name (Z to A)"),
    PRICE_LOW_HIGH("Price (low to high)"),
    PRICE_HIGH_LOW("Price (high to low)");

    private final String label;

    SortOption(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /** Finds the option whose dropdown text equals the label, for example "Name (A to Z)". */
    public static SortOption fromLabel(String label) {
        for (SortOption option : values()) {
            if (option.label.equals(label)) {
                return option;
            }
        }
        throw new IllegalArgumentException("Unknown sort option: " + label);
    }
}