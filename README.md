# Guida Drenas – Guida e qytetit tim

Aplikacion Android për qytetin **Drenas** (Kosovë), i bërë si projekt shkollor me **Kotlin** dhe **Jetpack Compose**.

Autori: **Ermond Bujupi** dhe **Ben Cakiqi**

## Çka bën aplikacioni

- **Hyrja dhe regjistrimi** – llogaria ruhet vetëm në telefon (SharedPreferences), fjalëkalimi ruhet si hash SHA-256. Mund të vazhdohet edhe si mysafir.
- **Lista me 8 vende** të Drenasit, me foto, kategori dhe përshkrim të shkurtër.
- **Kërkimi** dhe **filtri sipas kategorisë**.
- **Ekrani i detajeve** – foto, përshkrim, adresë, orar, telefon, butonat *Hap në hartë* dhe *Telefono*, shpërndarja dhe vende të tjera poshtë.
- **Të preferuarat** – vendet me zemër ruhen në telefon për secilën llogari.
- **Profili** – statistika, zgjedhja e temës (automatike / e çelët / e errët) dhe dalja nga llogaria.
- **Dark mode**, animacion kur hapen detajet, logo dhe ikonë e vetë aplikacionit.

Të dhënat janë të shkruara direkt në kod, kështu që aplikacioni punon pa internet.

## Vendet

| Nr. | Vendi | Kategoria |
|---|---|---|
| 01 | Sheshi i Drenasit | Qendra e qytetit |
| 02 | Stadiumi "Rexhep Rexhepi" | Sport |
| 03 | Liqeni i Vasilevës | Natyrë |
| 04 | Guri i Plakës | Monument natyror |
| 05 | Kalaja e Vuçakut | Monument arkeologjik |
| 06 | Kalaja e Vërbocit | Monument arkeologjik |
| 07 | Lumi Drenica | Natyrë |
| 08 | Stacioni i trenit | Transport |

## Struktura e kodit

| Skedari | Çka përmban |
|---|---|
| `MainActivity.kt` | Fillimi i aplikacionit, tema, skedat poshtë dhe kalimi mes ekraneve |
| `Vendi.kt` | Klasa `Vendi` dhe lista me 8 vendet |
| `Llogaria.kt` | Regjistrimi, hyrja, të preferuarat dhe tema (ruhen në telefon) |
| `HyrjaEkrani.kt` | Ekrani i hyrjes / regjistrimit |
| `ListaEkrani.kt` | Lista, kërkimi dhe filtri |
| `DetajetEkrani.kt` | Ekrani i detajeve |
| `PreferuaratEkrani.kt` | Vendet e preferuara |
| `ProfiliEkrani.kt` | Profili dhe tema |
| `Perbashket.kt` | Pjesë që përdoren në disa ekrane (karta, fusha teksti, butona) |
| `ui/theme/` | Ngjyrat, fontet dhe tema |

## Si ekzekutohet

1. Hapeni projektin në Android Studio.
2. Prisni derisa të përfundojë Gradle sync.
3. Klikoni **Run** (emulator ose telefon me USB debugging).

## Burimet

**Fotot** janë nga Wikimedia Commons, me licenca të lira:

| Foto | Autori | Licenca |
|---|---|---|
| Sheshi i Drenasit | Edukatori | CC BY 4.0 |
| Stadiumi "Rexhep Rexhepi" | Itsb010 | CC0 |
| Liqeni i Vasilevës | Kosovare Ramadani Mehmeti | CC0 |
| Guri i Plakës | Arben Llapashtica | CC BY-SA 4.0 |
| Kalaja e Vuçakut | KullaAzemGalices | CC BY-SA 4.0 |
| Kalaja e Vërbocit | SinaniAlbert | CC BY-SA 4.0 |
| Lumi Drenica | Drenisa | CC BY-SA 4.0 |
| Stacioni i trenit | Jan Pešula | CC0 |
| Guri i Plakës dhe lumi Drenica (foto e madhe lart) | SUHEJLO | CC BY 4.0 |

Fotot janë prerë dhe zvogëluar për aplikacionin.

**Fontet:** Young Serif dhe Karla, nga Google Fonts (SIL Open Font License).

**Informatat** për vendet janë marrë nga Wikipedia dhe faqja e Komunës së Drenasit. Numri i telefonit është linja informuese e Komunës (0800 13 050).
