package main;

import model.*;
import service.Repository;
import util.PrintHelper;

import java.util.ArrayList;
import java.util.List;

// ============================================================
// MAIN CLASS - Aplikasi Manajemen Kampus Sederhana
// Mendemonstrasikan semua konsep OOP:
// Class & Object, Inheritance, Polymorphism, Encapsulation,
// Package, Abstract, Interface, Generic & Collection
// ============================================================
public class Main {

    public static void main(String[] args) {

        // ==========================================================
        // 1. CLASS & OBJECT + ENCAPSULATION
        //    Membuat objek dari masing-masing class
        // ==========================================================
        PrintHelper.printHeader("1. CLASS & OBJECT + ENCAPSULATION");

        // Membuat objek Student (data di-encapsulate, akses via setter)
        Student s1 = new Student("2021001", "Budi Santoso",   "budi@kampus.ac.id",   "Teknik Informatika", 5);
        Student s2 = new Student("2021002", "Siti Rahayu",    "siti@kampus.ac.id",   "Sistem Informasi",   3);
        Student s3 = new Student("2022001", "Ahmad Fauzi",    "ahmad@kampus.ac.id",  "Teknik Informatika", 1);

        s1.setGpa(3.75);
        s2.setGpa(3.90);
        s3.setGpa(3.50);

        // Membuat objek Lecturer
        Lecturer l1 = new Lecturer("D001", "Dr. Yulhan Wahyudin", "yulhan@kampus.ac.id",
                                   "198501012010011001", "Pemrograman", 8_000_000);
        Lecturer l2 = new Lecturer("D002", "Dr. Rina Kurniawati",  "rina@kampus.ac.id",
                                   "199001012015012002", "Basis Data",  7_500_000);

        // Membuat objek Staff
        Staff st1 = new Staff("S001", "Pak Joko",  "joko@kampus.ac.id",  "Administrasi", 4_000_000, 10);
        Staff st2 = new Staff("S002", "Bu Dewi",   "dewi@kampus.ac.id",  "Keuangan",     4_500_000,  5);

        PrintHelper.printSuccess("Semua objek berhasil dibuat!");

        // Menampilkan info menggunakan encapsulated getter
        PrintHelper.printSubHeader("Data Mahasiswa");
        System.out.println("  " + s1.getInfo());
        System.out.println("  " + s2.getInfo());
        System.out.println("  " + s3.getInfo());

        // ==========================================================
        // 2. INHERITANCE
        //    Student, Lecturer, Staff semuanya adalah Person
        // ==========================================================
        PrintHelper.printHeader("2. INHERITANCE");
        PrintHelper.printSubHeader("Semua entitas adalah turunan Person");

        // Semua bisa diperlakukan sebagai Person (Upcasting)
        Person[] semuaOrang = {s1, s2, s3, l1, l2, st1, st2};
        for (Person p : semuaOrang) {
            System.out.println("  " + p.toString());
        }

        // ==========================================================
        // 3. POLYMORPHISM
        //    getRole() dan getInfo() dipanggil beda hasil per class
        // ==========================================================
        PrintHelper.printHeader("3. POLYMORPHISM");
        PrintHelper.printSubHeader("Metode getRole() & getInfo() berbeda tiap subclass");

        for (Person p : semuaOrang) {
            System.out.println("  Peran  : " + p.getRole());   // Polymorphic call
            System.out.println("  Detail : " + p.getInfo());   // Polymorphic call
            PrintHelper.printSeparator();
        }

        // Polymorphism via Interface Payable
        PrintHelper.printSubHeader("Polymorphism via Interface Payable");
        Payable[] payableList = {l1, l2, st1, st2};
        for (Payable p : payableList) {
            System.out.println("  " + p.getPaymentInfo());
        }

        // ==========================================================
        // 4. ABSTRACT CLASS & INTERFACE
        //    Sudah ditunjukkan di atas; ini klarifikasi konsepnya
        // ==========================================================
        PrintHelper.printHeader("4. ABSTRACT CLASS & INTERFACE");
        PrintHelper.printSubHeader("Interface Enrollable - Mahasiswa daftar matkul");

        l1.addCourse("Pemrograman Berorientasi Objek");
        l1.addCourse("Algoritma & Struktur Data");
        l2.addCourse("Basis Data");
        l2.addCourse("Sistem Informasi");

        s1.enrollCourse("Pemrograman Berorientasi Objek");
        s1.enrollCourse("Basis Data");
        s1.enrollCourse("Jaringan Komputer");
        s1.dropCourse("Jaringan Komputer");

        s2.enrollCourse("Sistem Informasi");
        s2.enrollCourse("Basis Data");

        PrintHelper.printSubHeader("Daftar kuliah mahasiswa (via Interface Enrollable)");
        Enrollable[] enrollableList = {s1, s2, s3};
        for (Enrollable e : enrollableList) {
            // Downcast untuk dapatkan nama
            Student st = (Student) e;
            System.out.println("  " + st.getName() + " → " + e.getEnrolledCourses());
        }

        // ==========================================================
        // 5. GENERIC CLASS - DataContainer<K, V>
        // ==========================================================
        PrintHelper.printHeader("5. GENERIC CLASS");
        PrintHelper.printSubHeader("DataContainer<K, V> menyimpan berbagai tipe data");

        DataContainer<String, Double> ipkData = s1.getGradeRecord();
        System.out.println("  Generic container IPK " + s1.getName() + ": " + ipkData);

        DataContainer<String, String> infoProdi = new DataContainer<>("Prodi", "Teknik Informatika");
        System.out.println("  Generic container Info: " + infoProdi);

        DataContainer<Integer, Boolean> statusAktif = new DataContainer<>(s1.getId().hashCode(), true);
        System.out.println("  Generic container Status: " + statusAktif);

        // Generic class dengan batas wildcard - hitung total nilai
        ArrayList<DataContainer<String, Double>> nilaiList = new ArrayList<>();
        nilaiList.add(new DataContainer<>("PBO",        85.5));
        nilaiList.add(new DataContainer<>("Basis Data", 90.0));
        nilaiList.add(new DataContainer<>("Algoritma",  78.5));

        PrintHelper.printSubHeader("Daftar Nilai Mahasiswa (Generic Collection)");
        double total = 0;
        for (DataContainer<String, Double> dc : nilaiList) {
            System.out.println("  " + dc.getKey() + " → " + dc.getValue());
            total += dc.getValue();
        }
        System.out.printf("  Rata-rata Nilai: %.2f%n", total / nilaiList.size());

        // ==========================================================
        // 6. COLLECTION - Generic Repository (ArrayList + ArrayDeque)
        // ==========================================================
        PrintHelper.printHeader("6. GENERIC COLLECTION (ArrayList & ArrayDeque)");

        // Repository generic untuk Student
        Repository<Student> studentRepo = new Repository<>("Repository Mahasiswa");
        studentRepo.add(s1);
        studentRepo.add(s2);

        PrintHelper.printSubHeader("Registrasi mahasiswa baru via antrian (ArrayDeque)");
        studentRepo.addToPending(s3);

        // Proses antrian ke storage utama
        studentRepo.processQueue();
        studentRepo.displayAll();

        // Repository generic untuk Lecturer
        Repository<Lecturer> lecturerRepo = new Repository<>("Repository Dosen");
        lecturerRepo.add(l1);
        lecturerRepo.add(l2);
        lecturerRepo.displayAll();

        // Repository generic untuk Person (menampung semua tipe)
        PrintHelper.printSubHeader("Repository<Person> menampung Student & Lecturer");
        Repository<Person> personRepo = new Repository<>("Repository Semua Sivitas");
        for (Person p : semuaOrang) {
            personRepo.add(p);
        }
        personRepo.displayAll();

        // ==========================================================
        // 7. RANGKUMAN
        // ==========================================================
        PrintHelper.printHeader("RANGKUMAN APLIKASI");
        System.out.println("  Total Mahasiswa  : " + studentRepo.size());
        System.out.println("  Total Dosen      : " + lecturerRepo.size());
        System.out.println("  Total Sivitas    : " + personRepo.size());
        System.out.println();
        System.out.println("  Konsep yang diimplementasikan:");
        System.out.println("  ✓ Class & Object      - Student, Lecturer, Staff, DataContainer");
        System.out.println("  ✓ Inheritance         - Student/Lecturer/Staff extends Person");
        System.out.println("  ✓ Polymorphism        - getRole(), getInfo(), calculateSalary()");
        System.out.println("  ✓ Encapsulation       - private fields + getter/setter");
        System.out.println("  ✓ Package             - model, service, util, main");
        System.out.println("  ✓ Abstract Class      - Person (abstract getRole, getInfo)");
        System.out.println("  ✓ Interface           - Payable, Enrollable");
        System.out.println("  ✓ Generic             - DataContainer<K,V>, Repository<T>");
        System.out.println("  ✓ Collection          - ArrayList & ArrayDeque di Repository");
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println("  Selesai! Aplikasi Manajemen Kampus berjalan sukses.");
        System.out.println("=".repeat(60));
    }
}
