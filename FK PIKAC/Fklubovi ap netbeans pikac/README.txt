==================================================
FUDbALSKI KLUBOVI - NetBeans Project
==================================================

Sadrzaj:
--------
1. Uputstvo za uvoz u NetBeans
2. Uputstvo za pokretanje
3. Struktura projekta
4. Resavanje problema


==================================================
1. UVOD U NetBeans
==================================================

Nacin A: Uvoz kao Maven projekat (preporuceno)
---------------------------------------------
1. Otvori Apache NetBeans
2. File -> Open Project
3. Izaberi folder: fudbalski-klubovi
4. Klikni Open Project
5. NetBeans ce automatski preuzeti MySQL dependency

Nacin B: Rucno dodavanje JAR-a
------------------------------
Ako Maven ne radi:
1. Napravi novi Java Application projekat
2. Kopiraj src/main/java/* u src/ novog projekta
3. Desni klik na Libraries -> Add JAR/Folder
4. Izaberi mysql-connector-j-8.0.33.jar


==================================================
2. POKRETANJE APLIKACIJE
==================================================

Korak 1: Pokreni XAMPP
----------------------
1. Otvori XAMPP Control Panel
2. Startuj Apache i MySQL

Korak 2: Kreiraj bazu
---------------------
1. Otvori browser: http://localhost/phpmyadmin
2. Klikni SQL tab
3. Otvori fajl: src/main/resources/sql/kreiraj_bazu.sql
4. Kopiraj sav sadrzaj i nalepi u phpMyAdmin
5. Klikni GO

Korak 3: Napravi folder za slike
---------------------------------
1. U File Exploreru, idi u folder projekta
2. Napravi folder: klubovi
3. Staviti sliku: no_image.jpg (obavezno!)
4. (Opciono) Staviti slike klubova: realmadrid.png, barcelona.png, itd.

Korak 4: Pokreni aplikaciju
---------------------------
1. U NetBeans, desni klik na gui.MainFrame
2. Run File (Shift+F6)
3. Ako radi, u Output prozoru pise:
   "Konekcija uspesna! Baza: fudbalski_klubovi"


==================================================
3. STRUKTURA PROJEKTA
==================================================

fudbalski-klubovi/
├── pom.xml                          <- Maven konfiguracija
├── README.txt                       <- Ovo uputstvo
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── db/
│   │   │   │   └── DatabaseConnection.java
│   │   │   ├── model/
│   │   │   │   ├── Drzava.java
│   │   │   │   ├── Grad.java
│   │   │   │   ├── Klub.java
│   │   │   │   ├── Stadion.java
│   │   │   │   └── Utakmica.java
│   │   │   ├── dao/
│   │   │   │   ├── DrzavaDAO.java
│   │   │   │   ├── GradDAO.java
│   │   │   │   ├── KlubDAO.java
│   │   │   │   ├── StadionDAO.java
│   │   │   │   └── UtakmicaDAO.java
│   │   │   └── gui/
│   │   │       └── MainFrame.java
│   │   └── resources/
│   │       └── sql/
│   │           └── kreiraj_bazu.sql
│   └── (nakon builda)
└── klubovi/                         <- Napravi rucno!
    ├── no_image.jpg                 <- OBAVEZNO
    ├── realmadrid.png               <- Opciono
    ├── barcelona.png                <- Opciono
    └── ...


==================================================
4. RESAVANJE PROBLEMA
==================================================

Problem: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
Resenje: MySQL JAR nije dodat. Proveri pom.xml ili Libraries.

Problem: "Access denied for user 'root'"
Resenje: U DatabaseConnection.java, promeni PASSWORD ako imas sifru.

Problem: "Communications link failure"
Resenje: MySQL nije pokrenut u XAMPP-u. Startuj ga.

Problem: Slike se ne prikazuju
Resenje: Folder "klubovi" mora biti u istom folderu kao projekat.

Problem: Nema utakmica u tabeli
Resenje: Proveri datum u spinneru. Baza ima podatke za 28.05.2026 i 29.05.2026.


==================================================
5. BRZI PODSETNIK ZA ISPIT
==================================================

Pre ispita proveri:
[x] XAMPP instaliran i radi
[x] Baza kreirana i ima podatke
[x] NetBeans otvara projekat
[x] Aplikacija se pokrece
[x] Sve 3 taba rade
[x] Folder "klubovi" postoji sa no_image.jpg

Srecno na prijemnom!
==================================================
