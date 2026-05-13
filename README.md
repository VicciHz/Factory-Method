Detta är en exempelapplikation för designmönstret **Factory Method**
---

# Factory Method (Fabriksmetod)

## Introduktion

Factory Method är ett **skapande mönster** som definierar ett gränssnitt för att skapa objekt, men låter underklasser bestämma *vilken* klass som ska instansieras. Factory Method skjuter upp instansieringen till underklasserna.

---

## Problem

Du bygger ett logistiksystem. I den första versionen hanterar appen bara **lastbilstransporter**, och koden är full av `new Truck()`-anrop överallt.

När kunden sen vill lägga till **sjöfrakt** inser du att du måste gå igenom hela kodbasen och ändra varje `new Truck()` till ett villkorsuttryck. Och när flygtransport tillkommer? Du måste göra samma sak igen.

## Lösning

Factory Method-mönstret ersätter direkta konstruktoranrop med ett anrop till en *fabriksmetod*. Underklassen bestämmer vilken konkret klass som skapas. Klientkoden ser bara gränssnittet — den vet inte och behöver inte veta vilken konkret klass den faktiskt arbetar med.

## När ska Factory Method användas?

- När du inte vet i förväg exakt vilka klasser din kod ska arbeta med.
- När du vill ge användare av ditt bibliotek eller ramverk möjlighet att utöka dess interna komponenter.
- När du vill spara systemresurser genom att återanvända befintliga objekt istället för att alltid skapa nya.

## Struktur

| Roll | Ansvar |
|------|--------|
| **Creator** | Deklarerar fabriksmetoden; kan ha en default-implementation. |
| **Concrete Creator** | Överskuggar fabriksmetoden och returnerar en specifik produkt. |
| **Product Interface** | Definierar gränssnittet för alla produkter. |
| **Concrete Product** | En specifik implementation av produktgränssnittet. |

---

## Exempel — Logistiksystem (Java)

Scenariot: Ett logistiksystem som skapar transportobjekt via en fabriksmetod. Klientkoden arbetar mot `Transport`-gränssnittet och bryr sig inte om det är en lastbil eller ett fartyg.
