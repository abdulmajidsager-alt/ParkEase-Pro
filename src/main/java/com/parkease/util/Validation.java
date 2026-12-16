package com.parkease.util;
import java.util.Locale;
import java.util.regex.Pattern;
public final class Validation {
 private static final Pattern PLATE=Pattern.compile("^[A-Za-z0-9 -]{3,16}$"), SPACE=Pattern.compile("^[A-Za-z0-9-]{1,10}$");
 private Validation(){}
 public static String plate(String v){if(v==null||!PLATE.matcher(v.trim()).matches())throw new IllegalArgumentException("Plate must be 3–16 letters, digits, spaces or hyphens.");return v.trim().replaceAll("\\s+"," ").toUpperCase(Locale.ROOT);}
 public static String owner(String v){if(v==null||v.trim().length()<2||v.trim().length()>80)throw new IllegalArgumentException("Owner name must be 2–80 characters.");return v.trim();}
 public static String space(String v){if(v==null||!SPACE.matcher(v.trim()).matches())throw new IllegalArgumentException("Space ID must be 1–10 letters, digits or hyphens.");return v.trim().toUpperCase(Locale.ROOT);}
}
