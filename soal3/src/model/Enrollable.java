package model;

// ============================================================
// INTERFACE - untuk entitas yang bisa didaftarkan ke kursus
// ============================================================
public interface Enrollable {
    void enrollCourse(String courseName);
    void dropCourse(String courseName);
    java.util.List<String> getEnrolledCourses();
}
