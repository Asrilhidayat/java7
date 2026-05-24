package model;

import java.util.ArrayList;
import java.util.List;

// ============================================================
// CLASS Lecturer - Inheritance dari Person, implements Payable
// ============================================================
public class Lecturer extends Person implements Payable {

    private String nip;
    private String specialization;
    private double baseSalary;

    // Collection - daftar mata kuliah yang diajarkan
    private ArrayList<String> taughtCourses;

    public Lecturer(String id, String name, String email,
                    String nip, String specialization, double baseSalary) {
        super(id, name, email);
        this.nip            = nip;
        this.specialization = specialization;
        this.baseSalary     = baseSalary;
        this.taughtCourses  = new ArrayList<>();
    }

    // ---- Override dari abstract class (Polymorphism) ----
    @Override
    public String getRole() {
        return "Dosen";
    }

    @Override
    public String getInfo() {
        return String.format(
            "Nama: %s | NIP: %s | Bidang: %s | Gaji: Rp%.0f",
            getName(), nip, specialization, calculateSalary()
        );
    }

    // ---- Implements Payable ----
    @Override
    public double calculateSalary() {
        // Tunjangan 20% per mata kuliah yang diajarkan
        return baseSalary + (taughtCourses.size() * baseSalary * 0.20);
    }

    @Override
    public String getPaymentInfo() {
        return String.format(
            "Dosen: %s | Gaji Pokok: Rp%.0f | Tunjangan MK: Rp%.0f | Total: Rp%.0f",
            getName(), baseSalary,
            (taughtCourses.size() * baseSalary * 0.20),
            calculateSalary()
        );
    }

    // Menambah mata kuliah yang diajarkan
    public void addCourse(String courseName) {
        if (!taughtCourses.contains(courseName)) {
            taughtCourses.add(courseName);
            System.out.println("  ✓ " + getName() + " mengajar: " + courseName);
        }
    }

    public List<String> getTaughtCourses() { return taughtCourses; }
    public String getNip()                 { return nip;            }
    public String getSpecialization()      { return specialization; }
    public double getBaseSalary()          { return baseSalary;     }
}
