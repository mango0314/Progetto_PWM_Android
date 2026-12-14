package it.unirc.pwm.biblioteca.util;

import android.app.ProgressDialog;
import android.os.AsyncTask;

import it.unirc.pwm.biblioteca.MainActivity;


public class AsyncReq extends AsyncTask<InternetConnection, Void , String> {
	// il primo generics in ingresso è il tipo di dato che userà per eseguire il task, l'ultimo
	// rappresenta l'output, in questo caso una stringa json. Il parametro in mezzo rappresenta
	// la tipologia di dati per motrare il tuo progresso, ad esempio se è una percentuale
	// metto un int, se è un messaggio allora è una stringa, se invece è un colore come per la
	// batteria allora avrà un file immagine
	private ProgressDialog progressDialog;
	private MainActivity mainActivity;

	// i seguenti sono i tre parametri che vengono mostrai durante l'esecuzione del task,
	// durante il running di caricamento (progressDialog)
	private String dtitle;
	private String dcontent;
	private String url;

	public AsyncReq(MainActivity a, String dtitle, String dcontent, String url)
	{
		this.mainActivity=a;
		this.dtitle=dtitle;
		this.dcontent=dcontent;
		this.url=url;
	}



	protected void onPreExecute() {
		// TODO Auto-generated method stub
		super.onPreExecute();
		mainActivity.runOnUiThread(new Runnable()
		{
			public void run()
			{
				progressDialog = ProgressDialog.show(mainActivity, dtitle, dcontent+"\n"+url, true);
			}
		});
	}

	@Override
	protected void onPostExecute(String jsonString) {
		// TODO Auto-generated method stub
		super.onPostExecute(jsonString);
		
		if(mainActivity!=null) // senza questo check verrei ucciso come worker thread se nell'attesa
			// l'utente ha chiuso l'applicazione
			mainActivity.setResult(jsonString);
		if(progressDialog!=null) // qui anche stesso check per evitare di commettere violazioni come working thread
			progressDialog.dismiss();
	}



	@Override
	protected String doInBackground(InternetConnection... params) { // i puntini indica che riceverò
		// un numero indefinito di oggetti InternetConnection uno dietro l'altro, non proprio un'array

		InternetConnection internetConnection=params[0];
		String jsonString=internetConnection.getHttpSource();

		return jsonString;
	}




}
