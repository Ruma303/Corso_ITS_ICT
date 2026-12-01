# Contenuto del repository

Questo è un progetto Java con diversi package che dividono gli argomenti di studio per gli esami di Java 1 e 2 (Standard Edition).

NB: Per gli esami di Java 3 e 4 saranno necessari nuovi progetti.

---

## Installazione

Il progetto è stato creato con IntelliJ e può essere facilmente importato e aperto con il medesimo IDE. 
Qualsiasi altro IDE va bene lo stesso ma dev'essere configurato.

---

## Consigli

Nel caso si apra il progetto con IntelliJ è consigliato installare l'estensione **Better Comments**. Impostazioni > Plugins / Estensioni.
In questo modo alcuni commenti risulteranno evidenziati a seguito di alcuni caratteri che trovate nella documentazione del plugin.

---

## Struttura

Struttura dei package interni:

- `java1` ha package numerati che seguono il PDF delle dispense del modulo di Java. Sono presenti solo gli argomenti più importanti affrontati in Java 1 e 2 e commentati.
- `java2`contiene esercitazioni per l'esame i Java2. 
- `warehouse` è un progetto di studio completo per la gestione di un magazzino. La classe di test è `java1`.

---

# TODOs esercitazione Warehouse

>Ogni punto va testato in una classe apposita, di solito presente nei package 

## Java 1

- [x] Creazione classe astratta Prodotto
- [x] Creazione sottoclassi ProdottoFisico e ProdottoDigitale e implementazione ereditarietà
- [x] Creazione array polimorfico di prodotti
- [x] Utilizzare il down-casting per accesso sicuro sulle istanze specifiche in un unico for-each
- [x] Aggiunta di hashing e check degli elementi
- [x] Ridefinizione di uguaglianza tra oggetti
- [x] Definizione use-cases nel package apposito

## Java 2

- [x] Definizione di interfacce con metodi statici, default e normali
- [x] Ridefinizione di uguaglianza con l'interfaccia Comparable
- [x] Utilizzo di JCF per creare collezioni di tipo List, Set e Map
- [ ] Utilizzo di altre collections meno utilizzate
- [ ] Aggiunta enumerazioni dello stato dei prodotti
- [x] Utilizzo di Stream API, lambda
- [ ] Functional interfaces di base
- [x] Comparator sia implementati nella classe che esterni usando le stream
- [ ] Aggiunta Generics con wildcard
- [ ] Optional
- [ ] Eccezioni personalizzate
- [ ] Accesso file system
- [ ] Eccezioni
    - [x] Custom Exceptions
    - [ ] try-with-resources
    - [ ] Classi con AutoClosable
- [ ] OOP
    - [ ] Classi anonime e altri tipi
    - [ ] Classi annidate
    - [ ] Enums con e senza campi e metodi
    - [ ] Record
    - [ ] Composizione
- [ ] Optional
- [ ] Collections
    - [ ] Deque e altre più specifiche
    - [ ] Map
- [ ] Iteratori
    - [ ] Iterator
- [ ] Interfacce
    - [ ] Metodi static e default
    - [ ] Lambda e confronti con classi anonime
    - [ ] Method reference
    - [ ] Interfacce funzionali standard
    - [ ] Stream API
- [ ] Ordinamento con Comparator e Comparable
- [ ] Generics e confronto con casting esplicito
- [ ] Accesso a risorse esterne IO
    - [ ] File system
    - [ ] Database
    - [ ] Network
- [ ] Organizzazione progetto
    - [x]  Package e visibilità
    - [ ] Moduli
- [ ] Concorrenza
- [ ] Design Pattern qualche domanda teorica
    - [ ] Strategy
    - [ ] Factory
    - [ ] Builder