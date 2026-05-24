// ============================================================
// SOAL 1 - Generic Class
// Class Mahasiswa dengan 3 type parameter: T1=NIM, T2=Nama, T3=Kelas
// ============================================================

public class Mahasiswa<T1, T2, T3> {

    private T1 nim;
    private T2 name;
    private T3 clas;

    // Constructor kosong
    public Mahasiswa() {}

    // Constructor dengan parameter
    public Mahasiswa(T1 nim, T2 name, T3 clas) {
        this.nim  = nim;
        this.name = name;
        this.clas = clas;
    }

    // Setter
    public void setNim(T1 nim)   { this.nim  = nim;  }
    public void setName(T2 name) { this.name = name; }
    public void setClas(T3 clas) { this.clas = clas; }

    // Getter
    public T1 getNim()  { return nim;  }
    public T2 getName() { return name; }
    public T3 getClas() { return clas; }

    @Override
    public String toString() {
        return "Mahasiswa{NIM=" + nim + ", Nama=" + name + ", Kelas=" + clas + "}";
    }
}
