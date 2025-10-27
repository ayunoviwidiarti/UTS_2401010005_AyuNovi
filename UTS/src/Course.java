public class Course {
    private String courseName;
    private int credit;
    private String instructorName;

    // Constructor
    public Course(String courseName, int credit, String instructorName) {
        this.courseName = courseName;
        setCredit(credit);
        this.instructorName = instructorName;
    }

    // Setter dengan validasi
    public void setCredit(int credit) {
        if (credit < 0) {
            System.out.println("Credit tidak boleh negatif! Diset ke 0 otomatis.");
            this.credit = 0;
        } else {
            this.credit = credit;
        }
    }

    // Getter
    public int getCredit() {
        return credit;
    }

    public void displayInfo() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Credit: " + credit);
        System.out.println("Instructor: " + instructorName);
    }
}


// Jelaskan perbedaan antara class dan object dengan contoh "Course"
// ============================================================
// Class adalah blueprint atau cetakan untuk membuat object.
// Class mendefinisikan atribut dan perilaku (method) dari suatu objek.
// Object adalah hasil nyata (instance) dari sebuah class.
// Object dibuat berdasarkan class dan memiliki data sendiri.
// ➤ Contoh
//  Class  → Course (berisi struktur: nama, SKS, dosen).
//  Object → Course oop = new Course("Pemrograman OOP", 3, "Bu Ayu");
//  Di sini 'oop' adalah object dari class Course.


// Tambahkan validasi pada setter dan jelaskan mengapa encapsulation penting
// ============================================================
// Encapsulation adalah konsep menyembunyikan data agar tidak bisa
// diakses langsung dari luar class. Data hanya bisa diubah lewat method
// (getter dan setter) sehingga lebih aman.
// ➤ Dengan encapsulation, kita bisa menambahkan VALIDASI pada setter
//   supaya nilai yang diberikan ke atribut tidak sembarangan.


// Jelaskan kapan baiknya menggunakan abstract class dan kapan interface
// ============================================================
// Abstract class digunakan ketika kita ingin membuat class dasar
// yang memiliki *beberapa method umum* dan *beberapa method abstrak (belum diimplementasi)*.
// Biasanya digunakan ketika ada hubungan “is-a”.
// Contoh: class Person → class Student, class Lecturer.
//
// Interface digunakan ketika kita ingin menentukan perilaku (method)
// yang harus dimiliki oleh class tanpa mengatur implementasinya.
// Cocok digunakan untuk *kontrak perilaku* antar class yang tidak berhubungan.
// Contoh: interface Gradable → class Exam, Assignment mengimplementasikannya.
//
// Perbedaan utama:
// - Abstract class: bisa punya atribut dan method dengan isi.
// - Interface: hanya punya deklarasi method (tanpa isi).
