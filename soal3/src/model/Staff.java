package model;

// ============================================================
// CLASS Staff - Inheritance dari Person, implements Payable
// Subclass ke-3 untuk demo Polymorphism lebih kaya
// ============================================================
public class Staff extends Person implements Payable {

    private String division;
    private double baseSalary;
    private int yearsOfService;

    public Staff(String id, String name, String email,
                 String division, double baseSalary, int yearsOfService) {
        super(id, name, email);
        this.division       = division;
        this.baseSalary     = baseSalary;
        this.yearsOfService = yearsOfService;
    }

    @Override
    public String getRole() {
        return "Staf";
    }

    @Override
    public String getInfo() {
        return String.format(
            "Nama: %s | Divisi: %s | Masa Kerja: %d tahun | Gaji: Rp%.0f",
            getName(), division, yearsOfService, calculateSalary()
        );
    }

    // Payable: gaji pokok + tunjangan masa kerja 5% per tahun (max 50%)
    @Override
    public double calculateSalary() {
        double persen = Math.min(yearsOfService * 0.05, 0.50);
        return baseSalary + (baseSalary * persen);
    }

    @Override
    public String getPaymentInfo() {
        double persen = Math.min(yearsOfService * 0.05, 0.50);
        return String.format(
            "Staf: %s | Gaji Pokok: Rp%.0f | Tunjangan (%.0f%%): Rp%.0f | Total: Rp%.0f",
            getName(), baseSalary, persen * 100,
            baseSalary * persen, calculateSalary()
        );
    }

    public String getDivision()      { return division;       }
    public int getYearsOfService()   { return yearsOfService; }
}
