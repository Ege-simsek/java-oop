# Java OOP — Taşıt Hiyerarşisi

NetBeans (Ant) ile geliştirilmiş, Nesne Yönelimli Programlama (OOP) temellerini gösteren Java projesi.

## Kapsanan OOP Kavramları
- **Abstraction (`abstract`):** `Tasit` sınıfı soyut tanımlanmış; `Hizlan()` ve `Yavasla()` metotları alt sınıflara zorunlu bırakılmıştır.
- **Inheritance:** `Araba` ve `Bisiklet` sınıfları `Tasit` sınıfından türetilmiştir (`super(...)` ile kurucu aktarımı).
- **Encapsulation:** Alanlar `private` tutulmuş, erişim ve güncelleme işlemleri getter/setter metotlarıyla sağlanmıştır.
- **Polymorphism & Overriding:** `Main` içinde `ArrayList<Tasit>` üzerinden `BilgiGoster()`, `Hizlan()` ve `Yavasla()` çağrıları dinamik olarak çalışır.

## Proje Yapısı
- `src/main/Tasit.java` — Temel soyut sınıf ve ortak alanlar/metotlar
- `src/main/Araba.java` — `Tasit` türevi; `arabayaOzel`, `DriftYap()` ve hızlanma/yavaşlama ezimleri
- `src/main/Bisiklet.java` — `Tasit` türevi; `bisikletOzel`, `OnKaldir()` ve hızlanma/yavaşlama ezimleri
- `src/main/Main.java` — Nesne oluşturma, `ArrayList<Tasit>` ve polimorfik döngü
- `nbproject/` — NetBeans proje yapılandırması
- `manifest.mf` — JAR manifest dosyası

## Çalıştırma
1. Projeyi **Apache NetBeans** içinde aç (`main` klasörü).
2. **Clean and Build** (veya `Shift + F11`) ile derle.
3. `Main.java` dosyasını çalıştır.
