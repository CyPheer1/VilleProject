package com.example.appiagi2_26;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity6 extends AppCompatActivity {

    CheckBox checkPizza, checkDrink;
    EditText frais;
    Button btnCalcul;
    TextView textRes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_6);

        checkPizza = findViewById(R.id.check_pizza);
        checkDrink = findViewById(R.id.check_drink);
        frais = findViewById(R.id.edit_frais);
        btnCalcul = findViewById(R.id.btn_calcul);
        textRes = findViewById(R.id.text_resultat);

        btnCalcul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int v1 = 0;
                if (checkPizza.isChecked()) {
                    v1 = v1 + 50;
                }
                if (checkDrink.isChecked()) {
                    v1 = v1 + 10;
                }

                String v2_string = frais.getText().toString();
                int v2 = 0;

                if (!v2_string.isEmpty()) {

                    v2 = Integer.parseInt(v2_string);
                }

                int v3 = v1 + v2;

                textRes.setText("Total : " + String.valueOf(v3) + " DH");
            }
        });
    }
}