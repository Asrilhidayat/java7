package model;

// ============================================================
// GENERIC CLASS - DataContainer<K, V>
// Menyimpan pasangan key-value dengan type parameter bebas
// ============================================================
public class DataContainer<K, V> {

    private K key;
    private V value;

    public DataContainer(K key, V value) {
        this.key   = key;
        this.value = value;
    }

    public K getKey()         { return key;   }
    public V getValue()       { return value; }
    public void setKey(K key) { this.key = key; }
    public void setValue(V value) { this.value = value; }

    @Override
    public String toString() {
        return key + " = " + value;
    }
}
