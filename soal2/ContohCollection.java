// ============================================================
// SOAL 2 - Collection: ArrayList dan ArrayDeque
// ============================================================

import java.util.ArrayList;
import java.util.ArrayDeque;

public class ContohCollection {

    public static void main(String[] args) {

        // ==================================================
        // *** BAGIAN 1: ArrayList ***
        // ArrayList = List yang bisa bertambah ukurannya,
        // urutan data terjaga, boleh duplikat, boleh null.
        // ==================================================
        System.out.println("========== ARRAYLIST ==========");

        ArrayList<String> mataKuliah = new ArrayList<>();

        // 1. Menambah elemen - add()
        mataKuliah.add("Pemrograman Berorientasi Objek");
        mataKuliah.add("Struktur Data");
        mataKuliah.add("Basis Data");
        mataKuliah.add("Jaringan Komputer");
        mataKuliah.add("Kecerdasan Buatan");
        System.out.println("Data awal   : " + mataKuliah);

        // 2. Menambah di posisi tertentu - add(index, value)
        mataKuliah.add(2, "Algoritma & Pemrograman");
        System.out.println("Setelah add : " + mataKuliah);

        // 3. Mengambil elemen - get(index)
        System.out.println("Index ke-0  : " + mataKuliah.get(0));

        // 4. Mengubah elemen - set(index, value)
        mataKuliah.set(0, "PBO (Pemrograman Berorientasi Objek)");
        System.out.println("Setelah set : " + mataKuliah.get(0));

        // 5. Menghapus elemen - remove(index) atau remove(object)
        mataKuliah.remove("Jaringan Komputer");
        System.out.println("Setelah remove: " + mataKuliah);

        // 6. Ukuran list - size()
        System.out.println("Jumlah data : " + mataKuliah.size());

        // 7. Cek apakah elemen ada - contains()
        System.out.println("Ada 'Basis Data'? : " + mataKuliah.contains("Basis Data"));

        // 8. Iterasi dengan for-each
        System.out.println("\nDaftar Mata Kuliah:");
        for (String mk : mataKuliah) {
            System.out.println("  - " + mk);
        }

        // 9. ArrayList of Object (Integer)
        ArrayList<Integer> nilaiMahasiswa = new ArrayList<>();
        nilaiMahasiswa.add(85);
        nilaiMahasiswa.add(90);
        nilaiMahasiswa.add(78);
        nilaiMahasiswa.add(92);
        System.out.println("\nNilai Mahasiswa : " + nilaiMahasiswa);

        // Hitung rata-rata menggunakan ArrayList
        int total = 0;
        for (int nilai : nilaiMahasiswa) {
            total += nilai;
        }
        double rataRata = (double) total / nilaiMahasiswa.size();
        System.out.println("Rata-rata Nilai : " + rataRata);

        // ==================================================
        // *** BAGIAN 2: ArrayDeque ***
        // ArrayDeque = Double-Ended Queue (antrian dua arah)
        // Bisa dipakai sebagai Stack (LIFO) atau Queue (FIFO)
        // Lebih cepat dari LinkedList untuk operasi antrian.
        // ==================================================
        System.out.println("\n========== ARRAYDEQUE ==========");

        ArrayDeque<String> antrian = new ArrayDeque<>();

        // --- Penggunaan sebagai QUEUE (FIFO = First In First Out) ---
        System.out.println("\n-- Sebagai Queue (FIFO) --");

        // Menambah elemen di akhir - offer() / add()
        antrian.offer("Mahasiswa A");
        antrian.offer("Mahasiswa B");
        antrian.offer("Mahasiswa C");
        antrian.offer("Mahasiswa D");
        System.out.println("Antrian     : " + antrian);

        // Melihat elemen terdepan tanpa menghapus - peek()
        System.out.println("Yang paling depan (peek): " + antrian.peek());

        // Mengambil & menghapus dari depan - poll()
        System.out.println("Diambil (poll): " + antrian.poll());
        System.out.println("Antrian setelah poll: " + antrian);

        // --- Penggunaan sebagai STACK (LIFO = Last In First Out) ---
        System.out.println("\n-- Sebagai Stack (LIFO) --");
        ArrayDeque<String> stack = new ArrayDeque<>();

        // push() = menaruh di atas stack
        stack.push("Halaman 1");
        stack.push("Halaman 2");
        stack.push("Halaman 3");
        System.out.println("Stack       : " + stack);

        // Melihat paling atas tanpa menghapus - peek()
        System.out.println("Paling atas (peek): " + stack.peek());

        // pop() = mengambil dari atas stack
        System.out.println("Diambil (pop): " + stack.pop());
        System.out.println("Stack setelah pop: " + stack);

        // --- Operasi kedua ujung (Double-Ended) ---
        System.out.println("\n-- Operasi Double-Ended --");
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        // Tambah di depan - addFirst() / offerFirst()
        deque.addFirst(10);
        deque.addFirst(5);

        // Tambah di belakang - addLast() / offerLast()
        deque.addLast(20);
        deque.addLast(30);

        System.out.println("Deque       : " + deque);
        System.out.println("Elemen pertama: " + deque.peekFirst());
        System.out.println("Elemen terakhir: " + deque.peekLast());

        // Hapus dari depan dan belakang
        deque.pollFirst();
        deque.pollLast();
        System.out.println("Setelah pollFirst & pollLast: " + deque);

        // Ukuran
        System.out.println("Ukuran deque: " + deque.size());
    }
}
