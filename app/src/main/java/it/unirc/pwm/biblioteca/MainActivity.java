package it.unirc.pwm.biblioteca;

import it.unirc.pwm.biblioteca.model.Libro;
import it.unirc.pwm.biblioteca.model.LibroJSONDAOFactory;
import it.unirc.pwm.biblioteca.util.AsyncReq;
import it.unirc.pwm.biblioteca.util.InternetConnection;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;



public class MainActivity extends Activity {
    private static final String TAG = "Ricerca Libro Activity";

    private static final String TAG_MENU = "Action Bar";

    public final static String EXTRA_LIBRI = "it.unirc.pwm.biblioteca.Libri";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        notify("onCreate");
    }

    private void notify(String text) {
        Log.d(TAG,text);
        Toast.makeText(this, TAG+text, Toast.LENGTH_SHORT).show();


    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle presses on the action bar items
        Log.d(TAG_MENU,"item "+item.getItemId());

        int id = item.getItemId();

        if (id == R.id.action_settings) {
            openSettings();
            return true;
        }

        //Aggiungere un blocco if per ogni caso presente

        return super.onOptionsItemSelected(item);
    }

    private void openSettings() {
        Toast.makeText(this, "Option setting", Toast.LENGTH_LONG).show();
    }


    public void go(View view) {
        EditText editText = (EditText) findViewById(R.id.editText1);
        String message = editText.getText().toString().trim();

        String urlStr = getString(R.string.url);
        if (!message.isEmpty()) {
            try {
                urlStr += "?titolo=" + URLEncoder.encode(message, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                Log.e(TAG, e.toString());
            }
        }

        InternetConnection internetConnection = new InternetConnection(urlStr);
        AsyncReq asyncReq = new AsyncReq(this, getString(R.string.running), getString(R.string.conser), urlStr);
        asyncReq.execute(internetConnection);
    }

    public void setResult(String jsonString) {
        ArrayList<Libro> libroList = LibroJSONDAOFactory.getDAO().getLibri(jsonString);

        String[] libroListString;
        if (libroList.isEmpty()) {
            libroListString = new String[1];
            libroListString[0] = getString(R.string.nodata);
        } else {
            libroListString = new String[libroList.size()];
            for (int i = 0; i < libroList.size(); i++) {
                libroListString[i] = libroList.get(i).toString();
                Log.d(TAG, libroListString[i]);
            }
        }

        Intent intent = new Intent(this, ViewActivity.class);
        intent.putExtra(EXTRA_LIBRI, libroListString);
        startActivity(intent);
    }
}
