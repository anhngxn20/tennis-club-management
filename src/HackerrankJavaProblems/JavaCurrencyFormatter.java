package HackerrankJavaProblems;

import java.io.*;
import java.util.*;
import java.lang.*;
import java.text.*;

public class JavaCurrencyFormatter {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner input = new Scanner(System.in);
        double payment = input.nextDouble();

        NumberFormat us = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println("US: " + us.format(payment));

        Locale india = new Locale("en", "IN");
        NumberFormat nf2 = NumberFormat.getCurrencyInstance(india);
        DecimalFormatSymbols symbol = ((DecimalFormat) nf2).getDecimalFormatSymbols();
        symbol.setCurrencySymbol("Rs.");
        ((DecimalFormat) nf2).setDecimalFormatSymbols(symbol);
        System.out.println("India: " + nf2.format(payment));

        NumberFormat nf3 = NumberFormat.getCurrencyInstance(Locale.CHINA);
        System.out.println("China: " + nf3.format(payment));

        NumberFormat nf4 = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        System.out.println("France: " + nf4.format(payment));
    }
}
