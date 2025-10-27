package com.mohamed.tp4_intent;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class AffichageActivity extends AppCompatActivity {
    TextView Infos;
    Button btnOk, btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affichage);

        Infos = findViewById(R.id.info);
        btnOk = findViewById(R.id.btnOk);
        btnRetour = findViewById(R.id.btnRet);

        Intent i = getIntent();
        String nom = i.getStringExtra("nom");
        String age = i.getStringExtra("age");
        String site = i.getStringExtra("site");
        String tel = i.getStringExtra("tel");

        Infos.setText("Nom : " + nom + "\nÂge : " + age + "\nSite : " + site + "\nTéléphone : " + tel);

        btnOk.setOnClickListener(v -> {
            Intent intent = new Intent(AffichageActivity.this, DerniereActivity.class);
            intent.putExtra("site", site);
            intent.putExtra("tel", tel);
            startActivity(intent);
        });

        btnRetour.setOnClickListener(v -> finish());
    }
}
