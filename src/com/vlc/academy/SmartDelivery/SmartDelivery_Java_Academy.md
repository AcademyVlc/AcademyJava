# Java Academy – SmartDelivery

## Sistema di gestione e monitoraggio delle spedizioni

### Introduzione

L'azienda SmartDelivery, operante nel settore della logistica, richiede lo sviluppo di un'applicazione Java per creare, gestire e monitorare le spedizioni dei propri clienti.

Il progetto è suddiviso in tre livelli di difficoltà progressiva:

| Richiesta | Difficoltà | Obiettivo |
| --- | --- | --- |
| R1 | Facile | Modellazione e gestione delle spedizioni |
| R2 | Intermedia | Astrazione, ereditarietà e polimorfismo |
| R3 | Difficile | Validazioni, eccezioni e regole di business |

Ogni richiesta estende quella precedente. Il codice già sviluppato dovrà essere riutilizzato e, ove necessario, riorganizzato per soddisfare i nuovi requisiti.

### Indicazioni generali

- Utilizzare Java senza framework esterni, database o interfacce grafiche.
- Conservare i dati in memoria utilizzando le Collection Java.
- Utilizzare una classe `Main` per dimostrare il funzionamento dell'applicazione.
- Rispettare i principi di incapsulamento, separazione delle responsabilità e riutilizzo del codice.
- Utilizzare nomi significativi e rispettare le convenzioni Java.
- Salvo dove espressamente indicato, la scelta delle firme dei metodi e delle strutture dati è lasciata allo sviluppatore.
- Al termine di ogni livello, verificare il funzionamento delle funzionalità richieste

---

# Parte 1 – Livello facile

## R1 – Creazione e gestione delle spedizioni
SmartDelivery necessita di un sistema che consenta di registrare i clienti e creare spedizioni.
### R1.1 – Cliente

Creare una classe `Cliente` contenente:

- Identificativo univoco;
- Nome;
- Cognome;
- Indirizzo email;
- Indirizzo di residenza.

Gli attributi devono essere incapsulati. Il cliente deve poter essere inizializzato mediante un costruttore e le sue informazioni devono essere accessibili attraverso opportuni metodi.

Il sistema deve consentire la registrazione di un cliente e la sua ricerca tramite identificativo.

### R1.2 – Spedizione

Creare una classe `Spedizione` contenente:

- Codice di tracciamento univoco;
- Cliente mittente;
- Indirizzo di destinazione;
- Peso del pacco in chilogrammi;
- Stato della spedizione.

Gli stati ammessi devono essere rappresentati mediante un enum denominato `StatoSpedizione`:

- `CREATA`
- `IN_PREPARAZIONE`
- `IN_TRANSITO`
- `CONSEGNATA`

Ogni nuova spedizione deve essere inizializzata automaticamente nello stato `CREATA`.

Il sistema deve assegnare un codice di tracciamento univoco a ogni spedizione. La modalità di generazione del codice è lasciata allo sviluppatore.

### R1.3 – Gestione delle spedizioni

Creare una classe `SpedizioneService` responsabile della gestione delle spedizioni.

La classe deve consentire di:

- Creare e registrare una spedizione associata a un cliente registrato;
- Ricercare una spedizione tramite il codice di tracciamento;
- Ottenere tutte le spedizioni registrate;
- Ottenere tutte le spedizioni appartenenti a un determinato cliente;
- Calcolare il costo di una spedizione.

La tariffa iniziale è pari a 2,50 € per chilogrammo e deve essere rappresentata mediante una costante `static final`.

Formula: `costo = peso × tariffa`

### R1.4 – Overload

Il sistema deve consentire di creare una spedizione attraverso due modalità:

```java
creaSpedizione(Cliente cliente, String destinazione, double peso);
creaSpedizione(Cliente cliente, String destinazione);
```

Le firme sopra indicano nome e parametri dei metodi; il tipo di ritorno deve essere definito dallo sviluppatore.

Nel secondo caso il peso deve essere impostato automaticamente a 1 kg. È obbligatorio utilizzare l'overload, evitando di duplicare la logica di creazione.

### R1.5 – Verifica del funzionamento

Nella classe `Main`, registrare almeno due clienti, creare almeno tre spedizioni utilizzando entrambe le modalità di creazione e verificare la ricerca per codice e per cliente.

Esempio indicativo di output:

```text
Spedizione: SPD001
Mittente: Mario Rossi
Destinazione: Torino
Peso: 3.0 kg
Stato: CREATA
Costo: 7.50 EUR

Spedizione: SPD002
Mittente: Mario Rossi
Destinazione: Milano
Peso: 1.0 kg
Stato: CREATA
Costo: 2.50 EUR
```

### Requisiti tecnici obbligatori – R1

- Classi, oggetti e costruttori;
- Incapsulamento e modificatori di accesso;
- Enum e costanti `static final`;
- Overload;
- Collection Java;
- Organizzazione coerente dei package e naming convention.

---

# Parte 2 – Livello intermedio

## R2 – Nuove tipologie di spedizione

SmartDelivery decide di introdurre nuove modalità di consegna, ciascuna caratterizzata da una tariffa differente. Il sistema sviluppato in R1 deve essere esteso mantenendo le funzionalità già disponibili.

### R2.1 – Classi astratte ed ereditarietà

Trasformare `Spedizione` in una classe astratta e introdurre tre classi concrete:

- `SpedizioneStandard`;
- `SpedizioneExpress`;
- `SpedizioneInternazionale`.

Le informazioni e i comportamenti comuni devono rimanere nella classe padre. Le sottoclassi devono utilizzare `super` per inizializzare correttamente gli attributi comuni.

La classe astratta deve dichiarare un metodo astratto `calcolaCosto()` che restituisca il costo della spedizione. Ogni sottoclasse deve implementarlo mediante override, utilizzando l'annotazione `@Override`.

| Tipologia | Tariffa al kg | Supplemento fisso |
| --- | ---: | ---: |
| Standard | 2,50 € | 0,00 € |
| Express | 4,00 € | 5,00 € |
| Internazionale | 6,00 € | 10,00 € |

Formula: `costo base = peso × tariffa + supplemento`

Le tariffe e i supplementi devono essere rappresentati mediante costanti.

### R2.2 – Interfacce e assicurazione

SmartDelivery offre la possibilità di assicurare il contenuto di alcune spedizioni.

Creare un'interfaccia `Assicurabile` che esponga i seguenti comportamenti:

```java
void attivaAssicurazione(double valoreDichiarato);
double calcolaCostoAssicurazione();
boolean isAssicurata();
```

Solamente `SpedizioneExpress` e `SpedizioneInternazionale` devono implementare tale interfaccia. La spedizione Standard non può essere assicurata.

L'assicurazione è facoltativa e costa il 2% del valore dichiarato del contenuto. Se non è attiva, il costo assicurativo è zero. Se è attiva, il relativo costo deve essere incluso nel risultato di `calcolaCosto()`.

La percentuale deve essere rappresentata mediante una costante.

### R2.3 – Polimorfismo

Aggiornare `SpedizioneService` affinché possa creare e gestire tutte le tipologie di spedizione.

- Mantenere un'unica Collection di spedizioni, in grado di contenere oggetti delle diverse sottoclassi.
- Preservare le funzionalità di ricerca e di creazione di R1; le modalità di creazione originarie devono creare spedizioni Standard.
- Introdurre una modalità per creare spedizioni Express e Internazionali.
- Consentire il calcolo del costo complessivo di tutte le spedizioni registrate.

Non è consentito utilizzare catene di `if/else` o `switch` per selezionare la formula di calcolo del costo in base alla tipologia. Il calcolo deve sfruttare il polimorfismo. Eventuali controlli sulla tipologia durante la creazione degli oggetti sono ammessi.

### R2.4 – Verifica del funzionamento

Creare almeno una spedizione per tipologia e verificare il costo con e senza assicurazione, ove disponibile.

Esempi di risultati attesi:

| Tipologia | Peso | Valore assicurato | Costo totale |
| --- | ---: | ---: | ---: |
| Standard | 3 kg | — | 7,50 € |
| Express | 3 kg | Non assicurata | 17,00 € |
| Express | 3 kg | 200 € | 21,00 € |
| Internazionale | 3 kg | 200 € | 32,00 € |

Verificare inoltre che il costo complessivo delle quattro spedizioni dell'esempio sia pari a 77,50 €.

### Requisiti tecnici obbligatori – R2

- Classe astratta e almeno un metodo astratto;
- Ereditarietà e utilizzo di `super`;
- Override e annotazione `@Override`;
- Interfacce;
- Polimorfismo;
- Riutilizzo del codice sviluppato in R1;
- Riduzione della duplicazione del codice.

---

# Parte 3 – Livello difficile

## R3 – Validazioni, eccezioni e ciclo di vita

SmartDelivery ha riscontrato che alcuni operatori inseriscono dati non validi o modificano erroneamente lo stato delle spedizioni. È necessario rendere il sistema più robusto introducendo regole di business e una corretta gestione delle eccezioni.

### R3.1 – Eccezioni personalizzate

Il sistema deve gestire almeno le seguenti situazioni mediante eccezioni personalizzate:

| Situazione | Nome suggerito |
| --- | --- |
| Spedizione non trovata | `SpedizioneNonTrovataException` |
| Codice di tracciamento duplicato | `SpedizioneDuplicataException` |
| Peso non valido o superiore al limite | `PesoNonValidoException` |
| Transizione di stato non consentita | `StatoNonValidoException` |
| Operazione assicurativa non valida | `AssicurazioneNonValidaException` |

Le eccezioni devono essere collocate in un package dedicato e contenere messaggi significativi.

Lo sviluppatore deve scegliere autonomamente se utilizzare eccezioni checked o unchecked, motivando le proprie scelte. La registrazione deve impedire l'inserimento di una spedizione con codice già presente; deve essere possibile verificare tale comportamento nella `Main`, anche tentando di registrare due volte la stessa spedizione.

### R3.2 – Gestione degli stati

Aggiungere all'enum `StatoSpedizione` il valore `ANNULLATA`.

Non deve essere possibile modificare liberamente lo stato di una spedizione. Sono consentite esclusivamente le seguenti transizioni:

| Stato attuale | Stati successivi ammessi |
| --- | --- |
| `CREATA` | `IN_PREPARAZIONE`, `ANNULLATA` |
| `IN_PREPARAZIONE` | `IN_TRANSITO`, `ANNULLATA` |
| `IN_TRANSITO` | `CONSEGNATA` |
| `CONSEGNATA` | Nessuno |
| `ANNULLATA` | Nessuno |

Gli stati `CONSEGNATA` e `ANNULLATA` sono terminali.

Qualsiasi altra transizione, compresa la richiesta di impostare lo stato corrente, deve generare un'eccezione e lasciare invariato lo stato della spedizione.

Individuare autonomamente la classe più adatta a contenere questa logica, assicurandosi che non sia possibile aggirare le regole attraverso un setter pubblico non validato.

### R3.3 – Limiti e assicurazione

Ogni tipologia di spedizione deve rispettare un limite massimo di peso:

| Tipologia | Peso massimo |
| --- | ---: |
| Standard | 30 kg |
| Express | 15 kg |
| Internazionale | 20 kg |

Il peso deve essere un numero finito, strettamente maggiore di zero e non superiore al limite della tipologia. I limiti devono essere rappresentati mediante costanti.

Una spedizione non valida non deve essere registrata.

L'assicurazione può essere attivata solamente negli stati `CREATA` e `IN_PREPARAZIONE`. Il valore dichiarato deve essere finito e maggiore di zero. Una seconda attivazione su una spedizione già assicurata deve essere rifiutata. Un'operazione non valida non deve modificare i dati esistenti.

### R3.4 – Report delle spedizioni

Estendere il sistema affinché consenta di ottenere:

- Numero totale delle spedizioni registrate, incluse quelle annullate;
- Numero di spedizioni per tipologia;
- Numero di spedizioni per stato;
- Totale dei ricavi delle sole spedizioni consegnate, assicurazione inclusa;
- Spedizione non annullata con il costo maggiore;
- Elenco delle spedizioni assicurate non annullate.

Il report deve funzionare anche in assenza di spedizioni. In caso di parità sul costo massimo, è sufficiente restituire una delle spedizioni interessate.

È possibile utilizzare le Collection e, se conosciute, le Stream API. L'utilizzo degli Stream non è obbligatorio.

### R3.5 – Verifica del funzionamento e gestione degli errori

Nella classe `Main`, simulare almeno i seguenti scenari:

- Creazione di una spedizione valida e completamento del suo ciclo di vita;
- Ricerca di una spedizione inesistente;
- Tentativo di registrazione di un codice duplicato;
- Creazione con peso pari a zero o negativo;
- Creazione con peso superiore al limite;
- Tentativo di consegna diretta di una spedizione appena creata;
- Tentativo di annullamento di una spedizione in transito;
- Attivazione dell'assicurazione con valore non valido;
- Tentativo di attivazione dell'assicurazione su una spedizione già in transito;
- Generazione del report.

Le eccezioni previste devono essere gestite opportunamente, senza interrompere l'esecuzione degli scenari successivi. Non utilizzare blocchi `catch` vuoti.

Esempio indicativo di output:

```text
Spedizione SPD001 creata correttamente.
Spedizione SPD001 in preparazione.
Spedizione SPD001 in transito.

ERRORE: impossibile annullare una spedizione IN_TRANSITO.

Spedizione SPD001 consegnata correttamente.

ERRORE: il peso massimo per una spedizione Express è di 15 kg.
ERRORE: spedizione SPD999 non trovata.
```

### Requisiti tecnici obbligatori – R3

- Eccezioni personalizzate e gestione mediante `try/catch`;
- Validazione dei dati e protezione dello stato degli oggetti;
- Applicazione delle regole di business;
- Utilizzo delle Collection per elaborare i dati;
- Mantenimento delle funzionalità sviluppate in R1 e R2.

---

# Organizzazione del progetto e convenzioni Java

La struttura seguente è indicativa e può essere estesa o modificata in modo coerente con le responsabilità delle classi. Creare i package quando diventano necessari.

```text
src/main/java/
└── org/academy/smartdelivery/
    ├── model/       # Classi di dominio
    ├── enums/       # Enumerazioni
    ├── service/     # Classi di servizio
    ├── contract/    # Interfacce di comportamento
    ├── exception/   # Eccezioni personalizzate
    ├── util/        # Eventuali classi di utilità
    └── Main.java
```

| Elemento | Convenzione | Esempio |
| --- | --- | --- |
| Classi | PascalCase | `SpedizioneExpress` |
| Interfacce | PascalCase | `Assicurabile` |
| Metodi e variabili | camelCase | `calcolaCosto`, `pesoMassimo` |
| Costanti | UPPER_SNAKE_CASE | `MAX_PESO` |
| Package | Minuscolo | `service` |
| Classi di servizio | Suffisso Service | `SpedizioneService` |
| Eccezioni personalizzate | Suffisso Exception | `PesoNonValidoException` |
| Enum | PascalCase | `StatoSpedizione` |
| Valori enum | UPPER_SNAKE_CASE | `IN_TRANSITO` |

I nomi dei file delle classi pubbliche devono corrispondere ai nomi delle classi. Evitare nomi generici come `Classe1`, `Manager2` o `var1`, package inutilizzati e classi prive di una responsabilità concreta. I suffissi indicati sono convenzioni del progetto, non vincoli imposti dal linguaggio Java.

# Consegna

Consegnare il codice sorgente completo del livello raggiunto, con una classe `Main` eseguibile e scenari dimostrativi. 

Durante la revisione sarà richiesto di spiegare le scelte implementative e progettuali adottate, con particolare attenzione all'utilizzo delle classi astratte, delle interfacce, del polimorfismo, delle eccezioni e dei modificatori di accesso.

Non è richiesta una particolare soluzione architetturale oltre ai vincoli espliciti della traccia. 
