package utils;
public final class PriceReader { private PriceReader(){} public static double read(String text){int i=text.indexOf('$');if(i<0)throw new IllegalArgumentException("No dollar price in: "+text);return Double.parseDouble(text.substring(i+1).replaceAll("[^0-9.]", ""));} public static double round2(double value){return Math.round(value*100)/100.0;} }
