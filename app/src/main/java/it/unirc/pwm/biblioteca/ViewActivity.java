package it.unirc.pwm.biblioteca;



import android.app.ListActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;


public class ViewActivity extends ListActivity {



	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_view);
		
		Intent intent = getIntent();
		String[] userListString = intent.getStringArrayExtra(MainActivity.EXTRA_LIBRI);
	    
		setListAdapter(new ArrayAdapter<String>(this, R.layout.activity_view, R.id.textView, userListString));
	}

}
