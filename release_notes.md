# Le modifiche apportate durante gli aggiornamenti: 
## AGGIORNAMENTO v1.1:
- Eliminazione del "metodo getLibri()";
- Implementare del meotodo di ricerca libro per titolo "getLibrobyTitolo()".

## AGGIORNAMENTO v1.2: 
- Creazione della classe "Utente" con attributi: 
    - *Nome*;
    - *Id*.
- Introduzione della funzione di prestito:
    - Metodo prenotaLibro() che controlla, tramite una variabile booleana, se il libro è stato prenotato e in caso negativo lo prenota in caso positivo non lo prenota;
    - Metodo restituisciLibro() che controlla, tramite una variabile booleana, se il libro è stato prenotato e in caso positivo lo restituisce in caso negativo non lo restituisce.
- Implementazione della visualizzazione solo dei libri disponibili.

## AGGIORNAMENTO v2.0:
- Riorganizzazione della struttura del progetto in caretelle:
    - *Model* contenente le classi "Libro" e "Utente";
    - *Service* contenente la classe BibliotecaService con le logiche applicative di: 
        - *Aggiunta*;
        - *Prestiti*;
        - *Visualizzazione libri*;
        - *Restituzione*.
- Rimozione della ricerca per titolo (regressione intenzionale causa : bugfix non completato, quindi funzionalità in sospeso).

## AGGIORNAMENTO v2.1:
- Reintroduzione del metodo di ricerca libro per titolo, che aveva già prima il controllo case-insensitive.- - La funzione di restituzione libro c'era già.