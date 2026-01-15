# Esercizio: Streams II

## Esercizi da Svolgere

### Esercizio #1 - Raggruppamento Ordini per Cliente
**Obiettivo**: Raggruppare gli ordini per cliente utilizzando Stream e Lambda Expressions.

**Consegna**:
- Creare una mappa in cui la chiave è il cliente e il valore è una lista di ordini effettuati da quel cliente
- Utilizzare Stream API e Lambda Expressions per implementare la soluzione
- La struttura dati deve essere: `Map<Customer, List<Order>>`

**Tecnologie**: Stream, Lambda Expressions, Map, Collectors.groupingBy()

---

### Esercizio #2 - Calcolo Totale Vendite per Cliente
**Obiettivo**: Calcolare il totale delle vendite per ogni cliente.

**Consegna**:
- Dato un elenco di ordini, calcolare l'importo totale venduto a ogni cliente
- Utilizzare Stream e Lambda Expressions per la soluzione
- La struttura dati deve essere: `Map<Customer, Double>` (o BigDecimal)
- Il totale deve essere la somma di tutti i prezzi dei prodotti in ogni ordine del cliente

**Tecnologie**: Stream, Lambda Expressions, Map, Collectors.groupingBy(), Collectors.summingDouble()

---

### Esercizio #3 - Ricerca Prodotto Più Costoso
**Obiettivo**: Trovare i prodotti più costosi in un elenco di prodotti.

**Consegna**:
- Dato un elenco di prodotti, identificare il prodotto (o i prodotti) con il prezzo più alto
- Utilizzare Stream e Lambda Expressions
- Gestire i casi edge (lista vuota, valori nulli)
- Ritornare il prodotto più costoso oppure una lista di prodotti con lo stesso prezzo massimo

**Tecnologie**: Stream, Lambda Expressions, Comparator, Optional, max()

---

### Esercizio #4 - Media degli Importi degli Ordini
**Obiettivo**: Calcolare la media degli importi dei singoli ordini.

**Consegna**:
- Dato un elenco di ordini, calcolare l'importo medio degli ordini
- Utilizzare Stream e Lambda Expressions
- L'importo di un ordine è la somma dei prezzi dei prodotti contenuti in esso
- Gestire i casi edge (lista vuota, ordini senza prodotti)
- Ritornare la media in formato Double oppure Optional<Double>

**Tecnologie**: Stream, Lambda Expressions, Collectors.averagingDouble(), Optional

---

### Esercizio #5 - Raggruppamento Prodotti per Categoria e Calcolo Somma Importi
**Obiettivo**: Raggruppare i prodotti per categoria e calcolare la somma degli importi per ogni categoria.

**Consegna**:
- Dato un elenco di prodotti, raggruppare i prodotti per categoria
- Per ogni categoria, calcolare la somma totale dei prezzi dei prodotti
- Utilizzare Stream e Lambda Expressions
- La struttura dati deve essere: `Map<String, Double>` (categoria -> somma prezzi)
- Gestire i casi edge (prodotti senza categoria, prezzi nulli)

**Tecnologie**: Stream, Lambda Expressions, Map, Collectors.groupingBy(), Collectors.summingDouble()
