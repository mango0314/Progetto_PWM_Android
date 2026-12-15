package it.unirc.pwm.biblioteca.model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import android.util.Log;

public class LibroJSONDAOImpl implements LibroJSONDAO {

    protected LibroJSONDAOImpl() {}
    private static final String TAG = "JSON Activity";

    public ArrayList<Libro> getLibri(String jsonString) {
        ArrayList<Libro> libroList = new ArrayList<Libro>();

        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                int id = jsonObject.optInt(LibroJSONContract.LibroObject.id, 0);
                String titolo = jsonObject.optString(LibroJSONContract.LibroObject.titolo, "");
                String descrizione = jsonObject.optString(LibroJSONContract.LibroObject.descrizione, "");
                String dataPubblicazione = jsonObject.optString(LibroJSONContract.LibroObject.dataPubblicazione, "");
                int numeroPagine = jsonObject.optInt(LibroJSONContract.LibroObject.numeroPagine, 0);
                boolean disponibilita = jsonObject.optBoolean(LibroJSONContract.LibroObject.disponibilita, false);
                String isbn = jsonObject.optString(LibroJSONContract.LibroObject.isbn, "");
                String lingua = jsonObject.optString(LibroJSONContract.LibroObject.lingua, "");
                String editore = jsonObject.optString(LibroJSONContract.LibroObject.editore, "");
                String categoria = jsonObject.optString(LibroJSONContract.LibroObject.categoria, "");

                ArrayList<String> autori = new ArrayList<String>();
                JSONArray autoriArray = jsonObject.optJSONArray(LibroJSONContract.LibroObject.autori);
                if (autoriArray != null) {
                    for (int j = 0; j < autoriArray.length(); j++) {
                        autori.add(autoriArray.getString(j));
                    }
                }

                libroList.add(new Libro(id, titolo, descrizione, dataPubblicazione,
                        numeroPagine, disponibilita, isbn, lingua, editore, categoria, autori));
            }
        } catch (JSONException e) {
            Log.e(TAG, "Errore parsing JSON: " + e.getMessage(), e);
        }
        return libroList;
    }
}
