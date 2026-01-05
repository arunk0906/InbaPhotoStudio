package com.example.iphotostudio.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PackageType {
    BASIC,
    STANDARD,
    PREMIUM;

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PackageType forValue(String value) {
        if (value == null)
            return BASIC;
        String v = value.trim();
        if (v.isEmpty())
            return BASIC;
        try {
            return PackageType.valueOf(v.toUpperCase());
        } catch (IllegalArgumentException ex) {
            return BASIC;
        }
    }

    @JsonValue
    public String toValue() {
        return this == null ? null : this.name();
    }
}
