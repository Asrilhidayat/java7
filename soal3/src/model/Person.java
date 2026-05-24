package model;

// ============================================================
// ABSTRACT CLASS - konsep Abstract & Encapsulation
// Tidak bisa diinstansiasi langsung, harus di-extends
// ============================================================
public abstract class Person {

    // Encapsulation: field private, akses via getter/setter
    private String id;
    private String name;
    private String email;

    public Person(String id, String name, String email) {
        this.id    = id;
        this.name  = name;
        this.email = email;
    }

    // Getter & Setter (Encapsulation)
    public String getId()            { return id;    }
    public String getName()          { return name;  }
    public String getEmail()         { return email; }
    public void setId(String id)     { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email){ this.email = email; }

    // Abstract method - wajib di-override oleh subclass (Polymorphism)
    public abstract String getRole();
    public abstract String getInfo();

    @Override
    public String toString() {
        return "[" + getRole() + "] " + name + " | ID: " + id + " | Email: " + email;
    }
}
