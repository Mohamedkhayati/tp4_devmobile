package com.mohamed.tp4_intent;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class DerniereActivity extends AppCompatActivity {
    TextView Tel, Site;
    Button btnApp, btnCon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_derniere);

        Tel=findViewById(R.id.tell);
        Site=findViewById(R.id.sitee);
        btnApp=findViewById(R.id.btnapp);
        btnCon=findViewById(R.id.btnCon);

        Intent i = getIntent();
        String tel = i.getStringExtra("tel");
        String site = i.getStringExtra("site");

        Tel.setText("Telephone : " + tel);
        Site.setText("Site : " + site);

        btnApp.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + tel));
            startActivity(callIntent);
        });

        btnCon.setOnClickListener(v -> {
            Intent webIntent = new Intent(Intent.ACTION_VIEW);
            webIntent.setData(Uri.parse(site));
            startActivity(webIntent);
        });
    }
}
