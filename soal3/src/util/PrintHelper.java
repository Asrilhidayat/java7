package util;

// ============================================================
// UTILITY CLASS - PrintHelper
// Package util untuk helper method cetak output
// ============================================================
public class PrintHelper {

    private PrintHelper() {} // Utility class, tidak perlu instansiasi

    public static void printHeader(String title) {
        String line = "=".repeat(60);
        System.out.println("\n" + line);
        System.out.println("  " + title.toUpperCase());
        System.out.println(line);
    }

    public static void printSubHeader(String title) {
        System.out.println("\n  --- " + title + " ---");
    }

    public static void printSeparator() {
        System.out.println("  " + "-".repeat(58));
    }

    public static void printSuccess(String msg) {
        System.out.println("  [OK] " + msg);
    }

    public static void printInfo(String msg) {
        System.out.println("  [INFO] " + msg);
    }
}
