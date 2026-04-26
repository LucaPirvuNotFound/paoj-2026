# Proiect Etapa I — Platforma E-Ticketing

**Tema:** Platforma e-ticketing (evenimente, locatii, bilete, clienti)
**Pachet:** `com.pao.proiect.eticket`

---

## 1.1 — 10 Actiuni / Interogari posibile in sistem

1. Adauga un eveniment nou in platforma (concert, spectacol etc.)
2. Inregistreaza un client nou in sistem
3. Cumpara un bilet pentru un eveniment
4. Verifica disponibilitatea biletelor la un eveniment
5. Listeaza toate evenimentele sortate cronologic
6. Cauta evenimente dupa un cuvant din titlu
7. Afiseaza istoricul biletelor unui client
8. Anuleaza un bilet cumparat
9. Afiseaza evenimentele grupate pe categorii
10. Afiseaza clientii sortati alfabetic si topul dupa cumparaturi

---

## 1.2 — 8+ Tipuri de obiecte din domeniu

| Clasa         | Descriere                                             |
|---------------|-------------------------------------------------------|
| `Persoana`    | Clasa abstracta de baza (rol, date contact)           |
| `Client`      | Persoana care cumpara bilete                          |
| `Organizator` | Persoana care organizeaza evenimente                  |
| `Eveniment`   | Clasa abstracta de baza pentru evenimente             |
| `Concert`     | Eveniment de tip concert (artist, gen muzical)        |
| `Spectacol`   | Eveniment de tip spectacol (regizor, trupa, durata)   |
| `Locatie`     | Locul de desfasurare a evenimentului                  |
| `Bilet`       | Biletul cumparat (cod, eveniment, client, pret)       |
| `CodBilet`    | Clasa imutabila — identificatorul unic al biletului   |


