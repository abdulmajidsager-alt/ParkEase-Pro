package com.parkease.util;

public final class Validation {
    private Validation(){}
    public static String required(String value,String label){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(label+" is required.");if(value.trim().length()>80)throw new IllegalArgumentException(label+" must be 80 characters or fewer.");return value.trim();}
    public static String plate(String value){String v=required(value,"Plate number").toUpperCase();if(!v.matches("[A-Z0-9][A-Z0-9 -]{1,14}[A-Z0-9]"))throw new IllegalArgumentException("Invalid plate. Use 3–16 letters, digits, spaces or hyphens.");return v;}
    public static String spot(String value){String v=required(value,"Parking spot").toUpperCase();if(!v.matches("[A-Z0-9-]{1,10}"))throw new IllegalArgumentException("Spot must contain only letters, digits or hyphens.");return v;}
}