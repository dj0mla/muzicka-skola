# Sistem za evidenciju muzičke škole

Projekat iz predmeta **Internet softverske arhitekture**

## Opis projekta

Aplikacija predstavlja jednostavan informacioni sistem za evidenciju rada muzičke škole. Sistem omogućava vođenje evidencije o učenicima, profesorima, instrumentima i časovima.
Kroz aplikaciju je moguće dodavati, pregledati, menjati i brisati podatke, kao i zakazivati časove uz osnovnu poslovnu logiku vezanu za raspored profesora i status učenika.

## Korišćene tehnologije

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Thymeleaf
* Maven

## Struktura aplikacije

Aplikacija je organizovana po slojevima:

* `model`
* `repository` 
* `service` 
* `controller` 
* `controller.web` 

## Model baze podataka

Baza podataka sadrži sledeće tabele:

* `ucenici`
* `profesori`
* `instrumenti`
* `casovi`

## Relacije

Jedan učenik može imati više časova.

Jedan profesor može imati više časova.

Jedan instrument može biti povezan sa više časova.

Jedan čas pripada jednom učeniku, jednom profesoru i jednom instrumentu.

## Glavne funkcionalnosti

Aplikacija omogućava:

* unos, pregled, izmenu i brisanje učenika
* unos, pregled, izmenu i brisanje profesora
* unos, pregled, izmenu i brisanje instrumenata
* zakazivanje časova
* izmenu i brisanje časova
* otkazivanje časova
* označavanje časa kao održanog
* prikaz časova po učeniku
* prikaz časova po profesoru
* prikaz časova po statusu
* prikaz časova po datumu
* izračunavanje ukupne cene časova za izabranog učenika

## Poslovna logika

U servisnom sloju implementirana su sledeća poslovna pravila:

* čas se ne može zakazati za neaktivnog učenika
* profesor ne može imati dva časa u istom datumu i vremenu
* otkazivanje časa menja status časa u `OTKAZAN`
* održan čas menja status časa u `ODRZAN`
* ukupna cena časova za učenika računa se samo za časove koji nisu otkazani

## Pokretanje aplikacije

Pre pokretanja aplikacije potrebno je napraviti MySQL bazu podataka:

```sql
CREATE DATABASE IF NOT EXISTS muzicka_skola_db;
```

Zatim je potrebno podesiti pristup bazi u fajlu:

```text
src/main/resources/application.properties
```

Aplikacija se pokreće iz klase:

```text
rs.ac.singidunum.muzickaskola.App
```

Nakon pokretanja, aplikacija je dostupna na adresi:

```text
http://localhost:8080/
```

## Test podaci

U projektu se može dodati fajl `dummy-podaci.sql` sa primerima podataka za testiranje aplikacije.
