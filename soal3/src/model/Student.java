package model;

import java.util.ArrayList;
import java.util.List;

// ============================================================
// CLASS Student - Inheritance dari Person, implements Enrollable
// Demonstrasi: Inheritance, Polymorphism, Generic, Collection
// ============================================================
public class Student extends Person implements Enrollable {

    // Encapsulation: field private
    private String major;
    private double gpa;
    private int semester;

    // Collection - ArrayList menyimpan daftar mata kuliah
    private ArrayList<String> enrolledCourses;

    // Generic container untuk nilai (menggunakan generic class DataContainer)
    private DataContainer<String, Double> gradeRecord;

    public Student(String id, String name, String email, String major, int semester) {
        super(id, name, email);  // Inheritance: panggil constructor parent
        this.major           = major;
        this.semester        = semester;
        this.gpa             = 0.0;
        this.enrolledCourses = new ArrayList<>();
        this.gradeRecord     = new DataContainer<>("GPA", 0.0);
    }

    // ---- Override dari abstract class (Polymorphism) ----
    @Override
    public String getRole() {
        return "Mahasiswa";
    }

    @Override
    public String getInfo() {
        return String.format(
            "Nama: %s | NIM: %s | Prodi: %s | Semester: %d | IPK: %.2f",
            getName(), getId(), major, semester, gpa
        );
    }

    // ---- Implements Enrollable ----
    @Override
    public void enrollCourse(String courseName) {
        if (!enrolledCourses.contains(courseName)) {
            enrolledCourses.add(courseName);
            System.out.println("  ✓ " + getName() + " berhasil mendaftar: " + courseName);
        } else {
            System.out.println("  ✗ " + getName() + " sudah terdaftar di: " + courseName);
        }
    }

    @Override
    public void dropCourse(String courseName) {
        if (enrolledCourses.remove(courseName)) {
            System.out.println("  ✓ " + getName() + " berhasil drop: " + courseName);
        } else {
            System.out.println("  ✗ Mata kuliah tidak ditemukan: " + courseName);
        }
    }

    @Override
    public List<String> getEnrolledCourses() {
        return enrolledCourses;
    }

    // ---- Getter & Setter ----
    public String getMajor()         { return major;    }
    public double getGpa()           { return gpa;      }
    public int getSemester()         { return semester; }
    public void setGpa(double gpa)   { 
        this.gpa = gpa;
        gradeRecord.setValue(gpa);  // update generic container
    }
    public void setSemester(int sem) { this.semester = sem; }
    public DataContainer<String, Double> getGradeRecord() { return gradeRecord; }
}
