Sistem za evidenciju muzicke skole

Projekat je radjen u Javi koriscenjem Spring Boot framework-a. Za rad sa bazom je koriscen Spring Data JPA, baza je MySQL, a za front je koriscen Thymeleaf.

Baza podataka je muzicka_skola_db. Sastoji se od tabela ucenika, profesora, instrumenata i casova. Jedan ucenik moze imati vise casova, jedan profesor moze imati vise casova, a jedan instrument moze biti takodje povezan sa vise casova. Jedan cas pripada jednom uceniku, jednom profesoru i jednom instrumentu.

Poslovna logika se nalazi u servisnom sloju. Cas se ne moze zakazati za neaktivnog ucenika. Profesor ne moze imati dva casa u istom terminu. Otkazivanjem casa status se menja u "OTKAZAN", a kad se cas zavrsi status mu se menja u "ODRZAN". 

U projektu postoji i baza.sql fajl koji kreira bazu, tabele i dodaje test podatke. Ta skripta se moze pokrenuti u MySQL-u ili u DBeaver-u. Nakon toga proveriti i podesavanja za bazu u "application.properties" fajlu.

Aplikacija se pokrece iz klase rs.ac.singidunum.muzickaskola.App. Nakon pokretanja, bice dostupna na adresi http://localhost:8080.