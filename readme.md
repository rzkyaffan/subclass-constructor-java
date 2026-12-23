# Belajar Java OOP: Subclass Constructor

Materi ini membahas cara kerja **Constructor** pada kelas turunan (*subclass*) dalam konsep *Inheritance* (Pewarisan) di Java.

---

## 1. Apa itu Subclass Constructor?
Saat sebuah kelas turunan (*subclass*) mewarisi sifat dari kelas induknya (*superclass*), *subclass* tersebut **tidak otomatis mewarisi constructor** dari *superclass*. 

Namun, ketika objek dari *subclass* dibuat, *constructor* milik *superclass* akan selalu dipanggil terlebih dahulu sebelum *constructor* milik *subclass* dijalankan.

## 2. Penggunaan Keyword `super()`
Untuk memanggil *constructor* milik *superclass* dari dalam *constructor* *subclass*, kita menggunakan kata kunci **`super()`**.

### Aturan Penting `super()`:
1. **Harus di baris pertama:** Pemanggilan `super(...)` wajib ditulis di baris paling pertama di dalam *constructor* *subclass*.
2. **Otomatis untuk default constructor:** Jika *superclass* memiliki *constructor* tanpa parameter (*default constructor*), Java akan memanggil `super()` secara otomatis meski tidak kita tulis.
3. **Wajib jika ada parameter:** Jika *superclass* hanya memiliki *constructor* berparameter, maka *subclass* **wajib** memanggil `super(parameter...)` dengan argumen yang sesuai, jika tidak akan terjadi *error*.

---

## 3. Contoh Kode (`package com.subcon`)

### A. Superclass: `Hero.java`
```java
package com.subcon;

public class Hero {
    // Atribut
    String name;
    double defencePower;

    // Constructor berparameter
    Hero(String name, double defencePower) {
        this.name = name;
        this.defencePower = defencePower;
    }

    // Overloading constructor (hanya name)
    Hero(String name) {
        this.name = name;
    }

    // Method
    void display() {
        System.out.println("Hero name: " + this.name);
        System.out.println("Defence Power: " + this.defencePower);
    }
}