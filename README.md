📚 SmartLibraryPlus

Hibernate ORM Tabanlı Akıllı Kütüphane Sistemi

👤 Öğrenci Bilgileri

Ad Soyad: Ceyhun Emre Şener

Öğrenci Numarası: 20230108065

Ders: Nesneye Dayalı Programlama II

🎯 Projenin Amacı

Bu projenin amacı:

Nesneye Yönelik Programlama (OOP) prensiplerini uygulamak

ORM (Object Relational Mapping) mantığını kavramak

Hibernate kullanarak veritabanı işlemleri gerçekleştirmek

Entity–Relationship yapılarını doğru şekilde kurmak

CRUD (Create, Read, Update, Delete) operasyonlarını uygulamaktır

🌍 Proje Senaryosu

SmartLibraryPlus, üniversiteler için geliştirilmiş konsol tabanlı bir kütüphane yönetim sistemidir.
Sistem, Hibernate ORM kullanarak SQLite veritabanı ile çalışır ve JDBC kodları doğrudan kullanılmaz.

🛠️ Kullanılan Teknolojiler

Java

Hibernate ORM

SQLite

Maven

Annotation tabanlı mapping (@Entity)

📁 Proje Yapısı
SmartLibraryPlus/
│
├── src/
│   ├── entity/
│   │   ├── Book.java
│   │   ├── Student.java
│   │   └── Loan.java
│   │
│   ├── dao/
│   │   ├── BookDao.java
│   │   ├── StudentDao.java
│   │   └── LoanDao.java
│   │
│   ├── util/
│   │   └── HibernateUtil.java
│   │
│   └── app/
│       └── Main.java
│
├── hibernate.cfg.xml
├── pom.xml
└── README.md

🧱 Entity Sınıfları
📘 Book

id

title

author

year

status (AVAILABLE / BORROWED)

@Entity
@Table(name="books")

🎓 Student

id

name

department

Bir öğrencinin birden fazla ödünç alma kaydı olabilir.

@OneToMany

📄 Loan

id

borrowDate

returnDate

İlişkiler:

Student → Loan : OneToMany

Loan → Book : OneToOne

@ManyToOne
@OneToOne

🔗 Nesne İlişkileri
İlişki	Tür
Student – Loan	OneToMany
Loan – Book	OneToOne
🗄️ Veritabanı

SQLite kullanılmıştır

Tablolar Hibernate tarafından otomatik oluşturulur

hbm2ddl.auto = update aktif olarak kullanılmıştır

🧰 DAO Katmanı

Her entity için ayrı DAO sınıfı bulunmaktadır:

BookDao

StudentDao

LoanDao

Her DAO sınıfında aşağıdaki metotlar yer almaktadır:

save()

update()

delete()

getById()

getAll()

Hibernate Session ve Transaction kullanımı zorunlu olarak uygulanmıştır.

🖥️ Konsol Menü

Uygulama çalıştığında kullanıcıya aşağıdaki menü sunulur:

1 - Kitap Ekle
2 - Kitapları Listele
3 - Öğrenci Ekle
4 - Öğrencileri Listele
5 - Kitap Ödünç Ver
6 - Ödünç Listesini Görüntüle
7 - Kitap Geri Teslim Al
0 - Çıkış

🧩 Uygulama İşlevleri
1️⃣ Kitap Ekle

title

author

year

status → AVAILABLE

2️⃣ Kitapları Listele

Tüm kitaplar listelenir

Kitapların durumu (AVAILABLE / BORROWED) görüntülenir

3️⃣ Öğrenci Ekle

name

department

4️⃣ Öğrencileri Listele

Sistemde kayıtlı tüm öğrenciler görüntülenir

5️⃣ Kitap Ödünç Ver

Student ID

Book ID

borrowDate

📌 Eğer kitap BORROWED durumundaysa işlem yapılmaz.

6️⃣ Ödünç Listesini Görüntüle

Öğrenci adı

Kitap adı

Alış tarihi

İade tarihi (null olabilir)

7️⃣ Kitap Geri Teslim Al

returnDate güncellenir

Kitap durumu AVAILABLE yapılır

🚫 Yasaklar (Kurallara Uygunluk)

✔ JDBC ile SQL yazılmamıştır
✔ Statement / PreparedStatement kullanılmamıştır
✔ Spring / Spring Boot kullanılmamıştır
✔ GUI (Swing / JavaFX) yoktur
✔ Tüm kodlar tek sınıfta yazılmamıştır