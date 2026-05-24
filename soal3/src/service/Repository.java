package service;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.List;

// ============================================================
// GENERIC SERVICE CLASS - Repository<T>
// Menyimpan & mengelola koleksi data bertipe generik
// Menggunakan ArrayList (penyimpanan) & ArrayDeque (antrian)
// ============================================================
public class Repository<T> {

    private String repoName;
    private ArrayList<T> dataList;       // ArrayList sebagai storage utama
    private ArrayDeque<T> pendingQueue;  // ArrayDeque sebagai antrian pending

    public Repository(String repoName) {
        this.repoName     = repoName;
        this.dataList     = new ArrayList<>();
        this.pendingQueue = new ArrayDeque<>();
    }

    // Tambah data langsung ke list
    public void add(T item) {
        dataList.add(item);
    }

    // Tambah ke antrian pending (belum diproses)
    public void addToPending(T item) {
        pendingQueue.offer(item);
        System.out.println("  → Masuk antrian: " + item);
    }

    // Proses semua item dari antrian ke list utama
    public void processQueue() {
        System.out.println("  Memproses " + pendingQueue.size() + " item dari antrian...");
        while (!pendingQueue.isEmpty()) {
            T item = pendingQueue.poll();
            dataList.add(item);
            System.out.println("  ✓ Diproses & disimpan: " + item);
        }
    }

    // Hapus data
    public boolean remove(T item) {
        return dataList.remove(item);
    }

    // Ambil semua data
    public List<T> getAll() {
        return new ArrayList<>(dataList);
    }

    // Cek apakah ada data
    public boolean contains(T item) {
        return dataList.contains(item);
    }

    // Jumlah data
    public int size() {
        return dataList.size();
    }

    // Jumlah pending
    public int pendingSize() {
        return pendingQueue.size();
    }

    public String getRepoName() {
        return repoName;
    }

    // Tampilkan semua isi repository
    public void displayAll() {
        System.out.println("\n  === " + repoName + " (" + dataList.size() + " data) ===");
        if (dataList.isEmpty()) {
            System.out.println("  (kosong)");
        } else {
            for (int i = 0; i < dataList.size(); i++) {
                System.out.println("  [" + (i + 1) + "] " + dataList.get(i));
            }
        }
    }
}
