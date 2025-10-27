package com.mohamed.tp4_intent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText Nom, Age, Site, Tel;
    Button btnVal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Nom = findViewById(R.id.nom);
        Age = findViewById(R.id.age);
        Site = findViewById(R.id.site);
        Tel = findViewById(R.id.tel);
        btnVal = findViewById(R.id.btval);

        btnVal.setOnClickListener(v -> {
            boolean valid = true;

            Nom.setBackgroundColor(Color.TRANSPARENT);
            Age.setBackgroundColor(Color.TRANSPARENT);
            Site.setBackgroundColor(Color.TRANSPARENT);
            Tel.setBackgroundColor(Color.TRANSPARENT);

            if (Nom.getText().toString().trim().isEmpty() || !Nom.getText().toString().matches("[a-zA-Z ]+")) {
                Nom.setBackgroundColor(Color.RED);
                valid = false;
            }

            if (Age.getText().toString().trim().isEmpty() || !Age.getText().toString().matches("\\d+")) {
                Age.setBackgroundColor(Color.RED);
                valid = false;
            }

            if (Site.getText().toString().trim().isEmpty() || !Patterns.WEB_URL.matcher(Site.getText().toString()).matches()) {
                Site.setBackgroundColor(Color.RED);
                valid = false;
            }

            if (Tel.getText().toString().trim().isEmpty() || !Tel.getText().toString().matches("\\d{8,15}")) {
                Tel.setBackgroundColor(Color.RED);
                valid = false;
            }

            if (!valid) {
                Toast.makeText(MainActivity.this, "Veuillez corriger les champs en rouge", Toast.LENGTH_SHORT).show();
            } else {
                Nom.setBackgroundColor(Color.GREEN);
                Age.setBackgroundColor(Color.GREEN);
                Site.setBackgroundColor(Color.GREEN);
                Tel.setBackgroundColor(Color.GREEN);

                Intent i = new Intent(MainActivity.this, AffichageActivity.class);
                i.putExtra("nom", Nom.getText().toString());
                i.putExtra("age", Age.getText().toString());
                i.putExtra("site", Site.getText().toString());
                i.putExtra("tel", Tel.getText().toString());
                startActivity(i);
            }
        });
    }
}
