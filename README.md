# Prenotazioni laboratori scolastici in Java

Applicazione Java da console per gestire le prenotazioni dei laboratori di una scuola, con controllo dei conflitti, verifica delle postazioni, calcolo dell'occupazione settimanale e salvataggio su file CSV.

Demo visiva e interattiva su GitHub Pages: https://pakotocci-ux.github.io/prenotazioni-laboratori-java/

## Funzionalità

- Registrazione di laboratori di informatica, elettronica e chimica.
- Prenotazione di un laboratorio per data, ora scolastica, docente e classe.
- Controllo dell'ora: sono ammesse soltanto le ore dalla 1 alla 8.
- Scuola chiusa la domenica.
- Blocco delle prenotazioni sovrapposte nello stesso laboratorio, giorno e ora.
- Per i laboratori di informatica, controllo che il numero di alunni non superi le postazioni disponibili.
- Elenco giornaliero delle prenotazioni di un laboratorio, ordinato per ora.
- Calcolo percentuale dell'occupazione settimanale, considerando 6 giorni e 8 ore al giorno.
- Salvataggio e ricaricamento delle prenotazioni tramite file CSV separato da punto e virgola.

## Struttura del progetto

```text
prenotazioni-laboratori-java/
├── README.md
├── output-esempio.txt
├── .gitignore
├── docs/
│   └── index.md
└── src/
    └── Main.java
```

Il file `src/Main.java` contiene la classe principale e le classi di supporto:

- `TipoLab`
- `PrenotazioneException`
- `Laboratorio`
- `Classe`
- `Prenotazione`
- `GestorePrenotazioni`

## Requisiti

- Java Development Kit (JDK) 8 o successivo.

## Compilazione ed esecuzione

Dalla cartella principale del progetto:

```bash
javac -d out src/Main.java
java -cp out Main
```

Durante l'esecuzione il programma crea il file `prenotazioni.csv`, lo ricarica e verifica che le prenotazioni siano state ripristinate.

## Scenario di prova

Il `Main` crea due laboratori:

- `INF1`: laboratorio di informatica con 24 postazioni.
- `ELE1`: laboratorio di elettronica con 15 postazioni.

Vengono poi provate prenotazioni valide, un conflitto di orario, una classe con più alunni delle postazioni informatiche disponibili e un'ora non valida. L'output atteso è riportato in `output-esempio.txt`.

## Formato CSV

Ogni riga salvata contiene:

```text
codiceLaboratorio;data;ora;docente;classe;numeroAlunni
```

Esempio:

```text
INF1;2027-01-11;2;Rossi;4AI;22
```

## Concetti Java utilizzati

- Programmazione orientata agli oggetti
- Enum
- Eccezioni personalizzate
- `LocalDate` e `DayOfWeek`
- Collezioni `Map`, `List`, `HashMap`, `ArrayList` e `TreeMap`
- Stream API e lambda expression
- Lettura e scrittura di file con `java.nio.file.Files`

## Copyright e utilizzo

© 2026 Pasquale Tocci. Tutti i diritti riservati. Il codice è pubblicato esclusivamente per consultazione e presentazione del portfolio; copia, modifica, distribuzione e riutilizzo richiedono autorizzazione scritta. Vedi il file LICENSE.
