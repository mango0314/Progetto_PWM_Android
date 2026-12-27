# 📱 Biblioteca Digitale – App Android

Client Android per consultare il catalogo della biblioteca. Interroga il backend web ([Biblioteca Digitale – Web](https://github.com/mango0314/Libreria_Digitale)) via HTTP, riceve i dati in **JSON** e li mostra in una lista.

**Stack:** Java · Android SDK · `HttpURLConnection` · `AsyncTask` · `org.json`

---

## 🔄 Flusso dell'applicazione
MainActivity ──► AsyncReq (thread in background)
└─► InternetConnection ──► GET <url>?titolo=<titolo> ──► Backend web
│
MainActivity.setResult() ◄── stringa JSON ◄─────────────────────────────┘
└─► LibroJSONDAOImpl (parsing) ──► Intent ──► ViewActivity (ListActivity)


1. L'utente inserisce un titolo e avvia la ricerca.
2. `AsyncReq` esegue la richiesta HTTP fuori dal thread UI, con un `ProgressDialog` durante l'attesa.
3. La risposta JSON viene convertita in oggetti `Libro` tramite il DAO.
4. `ViewActivity` mostra i risultati in una `ListActivity`.

---

## 🏗️ Scelte tecniche

| Scelta | Motivazione |
|---|---|
| **`AsyncTask` per la rete** | Le richieste di rete non possono girare sul thread UI (Android lancia `NetworkOnMainThreadException`). Il task esegue la chiamata in `doInBackground` e aggiorna l'interfaccia in `onPostExecute` |
| **Classe `InternetConnection` dedicata** | Isola la logica HTTP (`HttpURLConnection`, timeout di 15 s, controllo del codice di risposta 200, chiusura dello stream nel `finally`) dalle Activity |
| **Pattern DAO e Factory per il JSON** (`LibroJSONDAO` + `LibroJSONDAOFactory` + `LibroJSONDAOImpl`) | L'Activity non sa come sono codificati i dati: il formato si può cambiare modificando solo l'implementazione |
| **Classe `LibroJSONContract`** | Raccoglie in un solo punto i nomi dei campi JSON (`result`, `titolo`, `autori`, …), evitando stringhe sparse nel codice. È lo stesso approccio del *contract* usato nelle API Android |
| **Parsing tollerante** | Uso di `optString`, `optInt`, `optBoolean` con valori di default: un campo mancante nella risposta non blocca l'app |
| **Controllo di nullità in `onPostExecute`** | Evita crash se l'utente chiude l'app mentre la richiesta è in corso |
| **Passaggio dati con `Intent` extra** | Comunicazione tra `MainActivity` e `ViewActivity` senza dipendenze condivise |
| **URL e testi in `res/values/strings.xml`** | Nessun valore fisso nel codice, indirizzo del server modificabile in un punto solo |

---

## 🧪 Competenze dimostrate

- Programmazione asincrona su Android e gestione del thread UI
- Comunicazione client-server su HTTP e consumo di dati JSON
- Applicazione dei pattern DAO, Factory e *Contract* nel mobile
- Gestione di errori di rete, timeout e dati incompleti
- Navigazione tra Activity con `Intent`

---

## 🚧 Limiti noti e sviluppi

- [ ] Migrare da `AsyncTask` (deprecato da Android 11) a `Executor`/Coroutines o a una libreria come Retrofit
- [ ] Sostituire il `ProgressDialog` (deprecato) con un indicatore di progresso nel layout
- [ ] Ricerca per autore e categoria oltre che per titolo

---

## 👤 Autore
- **Andrea Marengo** – Università Mediterranea di Reggio Calabria
- **Marco Serrano** – Università Mediterranea di Reggio Calabria
